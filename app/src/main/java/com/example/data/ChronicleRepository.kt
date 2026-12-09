package com.example.data

import com.example.data.cloud.CloudSyncDataSource
import com.example.data.curriculum.ContentPackLoader
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.LoadedContentPack
import com.example.data.local.BookmarkedSourceEntity
import com.example.data.local.CausalLinkEntity
import com.example.data.local.ChronicleDao
import com.example.data.local.CodexMemoryEntity
import com.example.data.local.FsrsRating
import com.example.data.local.FsrsScheduler
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MasteryTelemetryEntity
import com.example.data.local.SourceAnnotationEntity
import com.example.data.local.ThesisDefenseEntity
import com.example.data.local.UserStatsEntity
import com.example.model.ThemePolarity
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlin.math.max

data class SyncSummary(
    val syncedLessonCount: Int,
    val totalXp: Int,
    val syncedAtEpochMs: Long
)

data class ThesisDefenseResult(
    val xpAwarded: Int,
    val isFirstDefense: Boolean,
    val previousBestScore: Int,
    val newBestScore: Int,
    val isPreviewMode: Boolean
)

class ChronicleRepository(
    private val dao: ChronicleDao,
    private val cloudSync: CloudSyncDataSource,
    val contentPack: LoadedContentPack = ContentPackLoader.getPack(),
    private val packsByCourseId: Map<String, LoadedContentPack> = mapOf(
        CourseRegistry.COURSE_WORLD_HISTORY to contentPack
    ),
    private val auth: FirebaseAuth? = runCatching { Firebase.auth }.getOrNull()
) {
    private val backgroundSyncScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun packForCourse(courseId: String): LoadedContentPack =
        packsByCourseId[courseId] ?: contentPack

    fun enrichmentForLesson(lessonId: String): com.example.model.LessonEnrichment? {
        val courseId = CourseRegistry.courseIdForLesson(lessonId)
        return packsByCourseId[courseId]?.enrichmentsByLessonId?.get(lessonId)
            ?: packsByCourseId.values.firstNotNullOfOrNull { it.enrichmentsByLessonId[lessonId] }
            ?: contentPack.enrichmentsByLessonId[lessonId]
    }

    fun thesisForEra(eraId: String): com.example.model.SocraticThesisData? {
        val courseId = CourseRegistry.courseIdForEra(eraId)
        return packsByCourseId[courseId]?.thesisByEraId?.get(eraId)
            ?: packsByCourseId.values.firstNotNullOfOrNull { it.thesisByEraId[eraId] }
            ?: contentPack.thesisByEraId[eraId]
    }

    private fun triggerOpportunisticCloudSync() {
        val signedInUid = auth?.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            backgroundSyncScope.launch {
                runCatching { syncWithCloud(signedInUid) }
            }
        }
    }

    val allProgressFlow: Flow<Map<String, LessonProgressEntity>> =
        dao.observeAllProgress().map { list -> list.associateBy { it.lessonId } }

    val userStatsFlow: Flow<UserStatsEntity> =
        dao.observeUserStats().map { it ?: UserStatsEntity() }

    val bookmarksFlow: Flow<List<BookmarkedSourceEntity>> =
        dao.observeBookmarkedSources()

    val codexMemoriesFlow: Flow<List<CodexMemoryEntity>> =
        dao.observeCodexMemories()

    val causalLinksFlow: Flow<List<CausalLinkEntity>> =
        dao.observeCausalLinks()

    val sourceAnnotationsFlow: Flow<List<SourceAnnotationEntity>> =
        dao.observeSourceAnnotations()

    val masteryTelemetryFlow: Flow<MasteryTelemetryEntity> =
        dao.observeMasteryTelemetry().map { it ?: MasteryTelemetryEntity() }

    val thesisDefensesFlow: Flow<Map<String, ThesisDefenseEntity>> =
        dao.observeAllThesisDefenses().map { list -> list.associateBy { it.eraId } }

    suspend fun recordLessonCompletion(
        lessonId: String,
        accuracyPercent: Int,
        baseXpReward: Int,
        completedCausalLab: Boolean = false,
        completedForensicLab: Boolean = false,
        completedDilemmaOrRashomon: Boolean = false
    ): Int {
        val nowMs = System.currentTimeMillis()
        val todayEpochDay = (nowMs / 86_400_000L).toInt()
        val existingProgress = dao.getProgressById(lessonId)
        val isFirstCompletion = existingProgress == null || !existingProgress.completed

        val bonusXp = if (accuracyPercent >= 100) 20 else if (accuracyPercent >= 66) 10 else 0
        val awardedXp = if (isFirstCompletion) baseXpReward + bonusXp else 25

        dao.upsertProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                completed = true,
                bestAccuracyPercent = max(existingProgress?.bestAccuracyPercent ?: 0, accuracyPercent),
                xpEarned = max(existingProgress?.xpEarned ?: 0, awardedXp),
                completedAtEpochMs = nowMs,
                needsCloudSync = true
            )
        )

        val currentStats = dao.getUserStatsOnce() ?: UserStatsEntity()
        val nextStreak = when {
            currentStats.lastActivityEpochDay == 0 -> 1
            currentStats.lastActivityEpochDay == todayEpochDay -> max(1, currentStats.currentStreakDays)
            currentStats.lastActivityEpochDay == todayEpochDay - 1 -> currentStats.currentStreakDays + 1
            else -> 1
        }
        val nextLongest = max(currentStats.longestStreakDays, nextStreak)

        dao.upsertUserStats(
            currentStats.copy(
                totalXp = currentStats.totalXp + awardedXp,
                currentStreakDays = nextStreak,
                longestStreakDays = nextLongest,
                lastActivityEpochDay = todayEpochDay
            )
        )

        // Seed FSRS Personal Codex concept (reps = 0) & Causal Links for this lesson
        seedCodexAndCausalForLesson(lessonId, todayEpochDay, nowMs)

        // Update 5-Axis Mastery Telemetry
        val telemetry = dao.getMasteryTelemetryOnce() ?: MasteryTelemetryEntity()
        val chronoGain = if (isFirstCompletion) 18 else 6
        val geoGain = if (isFirstCompletion) 14 else 4
        val causalGain = if (completedCausalLab) 24 else if (isFirstCompletion) 10 else 4
        val forensicGain = if (completedForensicLab) 26 else if (isFirstCompletion) 8 else 3
        val synthGain = if (completedDilemmaOrRashomon) 22 else if (isFirstCompletion) 8 else 3

        val updatedTelemetry = telemetry.copy(
            chronologyScore = (telemetry.chronologyScore + chronoGain).coerceAtMost(10_000),
            causalityScore = (telemetry.causalityScore + causalGain).coerceAtMost(10_000),
            geographyScore = (telemetry.geographyScore + geoGain).coerceAtMost(10_000),
            sourceAnalysisScore = (telemetry.sourceAnalysisScore + forensicGain).coerceAtMost(10_000),
            synthesisScore = (telemetry.synthesisScore + synthGain).coerceAtMost(10_000),
            updatedAtEpochMs = nowMs
        )
        dao.upsertMasteryTelemetry(
            updatedTelemetry.copy(activeTier = computeActiveTier(updatedTelemetry))
        )

        val signedInUid = auth?.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }

        return awardedXp
    }

    private suspend fun seedCodexAndCausalForLesson(
        lessonId: String,
        todayEpochDay: Int,
        nowMs: Long
    ) {
        val lesson = CourseRegistry.findLesson(lessonId) ?: return
        val enrichment = enrichmentForLesson(lessonId)
        val conceptId = "codex_$lessonId"
        val existingCodex = dao.getCodexMemoryById(conceptId)

        if (existingCodex == null) {
            // Seed with reps = 0 so the first review cleanly runs FSRS-4.5 initial learning branch
            dao.upsertCodexMemory(
                CodexMemoryEntity(
                    conceptId = conceptId,
                    lessonId = lesson.id,
                    eraId = lesson.eraId,
                    title = enrichment?.codexConceptTitle?.ifBlank { lesson.title } ?: lesson.title,
                    summary = enrichment?.codexConceptSummary?.ifBlank { lesson.overviewSummary }
                        ?: lesson.overviewSummary,
                    stability = FsrsScheduler.initialStability(FsrsRating.GOOD),
                    difficulty = FsrsScheduler.initialDifficulty(FsrsRating.GOOD),
                    elapsedDays = 0,
                    lastReviewEpochDay = todayEpochDay,
                    nextReviewEpochDay = todayEpochDay,
                    lapses = 0,
                    reps = 0,
                    updatedAtEpochMs = nowMs
                )
            )
        } else {
            val elapsed = max(0, todayEpochDay - existingCodex.lastReviewEpochDay)
            val result = FsrsScheduler.review(
                currentStability = existingCodex.stability,
                currentDifficulty = existingCodex.difficulty,
                elapsedDays = elapsed,
                currentLapses = existingCodex.lapses,
                currentReps = existingCodex.reps,
                rating = FsrsRating.GOOD,
                todayEpochDay = todayEpochDay
            )
            dao.upsertCodexMemory(
                existingCodex.copy(
                    stability = result.newStability,
                    difficulty = result.newDifficulty,
                    elapsedDays = 0,
                    lastReviewEpochDay = todayEpochDay,
                    nextReviewEpochDay = result.nextReviewEpochDay,
                    lapses = result.lapses,
                    reps = result.reps,
                    updatedAtEpochMs = nowMs
                )
            )
        }

        // Seed Causal Domino links if present, plus Living Legacy causal edge so every lesson enriches Causal Web
        val linksToInsert = mutableListOf<CausalLinkEntity>()
        val domino = enrichment?.causalDomino
        if (domino != null && domino.orderedChain.size >= 2) {
            domino.orderedChain.zipWithNext().forEachIndexed { idx, (fromCard, toCard) ->
                linksToInsert.add(
                    CausalLinkEntity(
                        linkId = "${domino.id}_edge_$idx",
                        eraId = lesson.eraId,
                        fromLessonId = lesson.id,
                        fromTitle = fromCard.title,
                        toTitle = toCard.title,
                        roleLabel = "${fromCard.role.label} -> ${toCard.role.label}",
                        explanation = toCard.explanation,
                        unlockedAtEpochMs = nowMs
                    )
                )
            }
        }
        val bridge = enrichment?.modernBridge
        if (bridge != null) {
            linksToInsert.add(
                CausalLinkEntity(
                    linkId = "legacy_${lesson.id}",
                    eraId = lesson.eraId,
                    fromLessonId = lesson.id,
                    fromTitle = enrichment.codexConceptTitle.ifBlank { lesson.title },
                    toTitle = bridge.headline,
                    roleLabel = "Long-Term Ripple -> Living Legacy",
                    explanation = bridge.modernConnection,
                    unlockedAtEpochMs = nowMs
                )
            )
        }
        if (linksToInsert.isNotEmpty()) {
            dao.upsertCausalLinks(linksToInsert)
        }
    }

    suspend fun reviewCodexConcept(conceptId: String, rating: FsrsRating) {
        val current = dao.getCodexMemoryById(conceptId) ?: return
        val nowMs = System.currentTimeMillis()
        val todayEpochDay = (nowMs / 86_400_000L).toInt()
        val elapsed = max(0, todayEpochDay - current.lastReviewEpochDay)

        val result = FsrsScheduler.review(
            currentStability = current.stability,
            currentDifficulty = current.difficulty,
            elapsedDays = elapsed,
            currentLapses = current.lapses,
            currentReps = current.reps,
            rating = rating,
            todayEpochDay = todayEpochDay
        )

        dao.upsertCodexMemory(
            current.copy(
                stability = result.newStability,
                difficulty = result.newDifficulty,
                elapsedDays = elapsed,
                lastReviewEpochDay = todayEpochDay,
                nextReviewEpochDay = result.nextReviewEpochDay,
                lapses = result.lapses,
                reps = result.reps,
                updatedAtEpochMs = nowMs
            )
        )

        val telemetry = dao.getMasteryTelemetryOnce() ?: MasteryTelemetryEntity()
        val boost = if (rating == FsrsRating.AGAIN) 2 else 6
        val updated = telemetry.copy(
            chronologyScore = (telemetry.chronologyScore + boost).coerceAtMost(10_000),
            causalityScore = (telemetry.causalityScore + boost).coerceAtMost(10_000),
            updatedAtEpochMs = nowMs
        )
        dao.upsertMasteryTelemetry(updated.copy(activeTier = computeActiveTier(updated)))
        triggerOpportunisticCloudSync()
    }

    suspend fun saveSourceAnnotation(
        lessonId: String,
        lessonTitle: String,
        sourceTitle: String,
        excerpt: String,
        tagType: String,
        note: String
    ) {
        val nowMs = System.currentTimeMillis()
        val annotationId = "ann_${lessonId}_${excerpt.hashCode().toUInt()}"
        dao.upsertSourceAnnotation(
            SourceAnnotationEntity(
                annotationId = annotationId,
                lessonId = lessonId,
                lessonTitle = lessonTitle,
                sourceTitle = sourceTitle,
                excerpt = excerpt.trim(),
                tagType = tagType,
                note = note.trim(),
                createdAtEpochMs = nowMs,
                updatedAtEpochMs = nowMs
            )
        )

        val telemetry = dao.getMasteryTelemetryOnce() ?: MasteryTelemetryEntity()
        val updated = telemetry.copy(
            sourceAnalysisScore = (telemetry.sourceAnalysisScore + 8).coerceAtMost(10_000),
            updatedAtEpochMs = nowMs
        )
        dao.upsertMasteryTelemetry(updated.copy(activeTier = computeActiveTier(updated)))
        triggerOpportunisticCloudSync()
    }

    suspend fun deleteSourceAnnotation(annotationId: String) {
        dao.deleteSourceAnnotation(annotationId)
        val signedInUid = auth?.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            cloudSync.deleteAnnotation(signedInUid, annotationId)
        }
    }

    suspend fun recordChronoAtlasSliceExplored() {
        val nowMs = System.currentTimeMillis()
        val telemetry = dao.getMasteryTelemetryOnce() ?: MasteryTelemetryEntity()
        val updated = telemetry.copy(
            geographyScore = (telemetry.geographyScore + 5).coerceAtMost(10_000),
            chronologyScore = (telemetry.chronologyScore + 3).coerceAtMost(10_000),
            updatedAtEpochMs = nowMs
        )
        dao.upsertMasteryTelemetry(updated.copy(activeTier = computeActiveTier(updated)))
    }

    /**
     * Records a Tier 5 Socratic Thesis Defense with strict anti-farming rules:
     * - Preview mode grants 0 XP and makes no persistent telemetry mutations.
     * - First defense for an era awards full XP, synthesis boost, and increments thesesDefendedCount once.
     * - Subsequent replays award XP/synthesis delta ONLY if rigorScore improves over bestRigorScore,
     *   and NEVER increment thesesDefendedCount again for the same era.
     */
    suspend fun recordThesisDefense(
        eraId: String,
        rigorScore: Int,
        selectedClaimId: String = "",
        selectedEvidenceId: String = "",
        selectedRebuttalId: String = "",
        isPreviewMode: Boolean = false
    ): ThesisDefenseResult {
        val safeScore = rigorScore.coerceIn(0, 100)
        val existing = dao.getThesisDefenseByEra(eraId)
        if (isPreviewMode) {
            return ThesisDefenseResult(
                xpAwarded = 0,
                isFirstDefense = false,
                previousBestScore = existing?.bestRigorScore ?: 0,
                newBestScore = existing?.bestRigorScore ?: 0,
                isPreviewMode = true
            )
        }

        val nowMs = System.currentTimeMillis()
        val isFirst = existing == null
        val prevBest = existing?.bestRigorScore ?: 0
        val improvement = (safeScore - prevBest).coerceAtLeast(0)
        val newBest = max(prevBest, safeScore)

        val defenseEntity = ThesisDefenseEntity(
            eraId = eraId,
            bestRigorScore = newBest,
            attempts = (existing?.attempts ?: 0) + 1,
            completedAtEpochMs = nowMs,
            selectedClaimId = if (isFirst || improvement > 0) selectedClaimId else existing.selectedClaimId,
            selectedEvidenceId = if (isFirst || improvement > 0) selectedEvidenceId else existing.selectedEvidenceId,
            selectedRebuttalId = if (isFirst || improvement > 0) selectedRebuttalId else existing.selectedRebuttalId
        )
        dao.upsertThesisDefense(defenseEntity)

        val xpAwarded: Int
        val synthGain: Int
        val forensicGain: Int
        val causalGain: Int
        val defendedIncrement: Int

        if (isFirst) {
            xpAwarded = if (safeScore >= 85) 140 else if (safeScore >= 65) 100 else 60
            synthGain = (safeScore / 2).coerceIn(15, 55)
            forensicGain = 15
            causalGain = 15
            defendedIncrement = 1
        } else if (improvement > 0) {
            xpAwarded = (improvement * 1.4).toInt().coerceIn(5, 80)
            synthGain = (improvement / 2).coerceIn(3, 35)
            forensicGain = 0
            causalGain = 0
            defendedIncrement = 0
        } else {
            xpAwarded = 0
            synthGain = 0
            forensicGain = 0
            causalGain = 0
            defendedIncrement = 0
        }

        if (xpAwarded > 0) {
            val currentStats = dao.getUserStatsOnce() ?: UserStatsEntity()
            dao.upsertUserStats(currentStats.copy(totalXp = currentStats.totalXp + xpAwarded))
        }

        if (synthGain > 0 || defendedIncrement > 0) {
            val telemetry = dao.getMasteryTelemetryOnce() ?: MasteryTelemetryEntity()
            val updated = telemetry.copy(
                synthesisScore = (telemetry.synthesisScore + synthGain).coerceAtMost(10_000),
                sourceAnalysisScore = (telemetry.sourceAnalysisScore + forensicGain).coerceAtMost(10_000),
                causalityScore = (telemetry.causalityScore + causalGain).coerceAtMost(10_000),
                thesesDefendedCount = telemetry.thesesDefendedCount + defendedIncrement,
                updatedAtEpochMs = nowMs
            )
            dao.upsertMasteryTelemetry(updated.copy(activeTier = computeActiveTier(updated)))
        }

        val signedInUid = auth?.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }

        return ThesisDefenseResult(
            xpAwarded = xpAwarded,
            isFirstDefense = isFirst,
            previousBestScore = prevBest,
            newBestScore = newBest,
            isPreviewMode = false
        )
    }

    private fun computeActiveTier(t: MasteryTelemetryEntity): Int {
        val total = t.chronologyScore + t.causalityScore + t.geographyScore +
            t.sourceAnalysisScore + t.synthesisScore
        return when {
            t.thesesDefendedCount >= 1 && total >= 280 -> 5
            total >= 210 || t.sourceAnalysisScore >= 55 -> 4
            total >= 130 || t.geographyScore >= 40 -> 3
            total >= 60 || t.causalityScore >= 25 -> 2
            else -> 1
        }
    }

    suspend fun toggleBookmark(
        sourceCardId: String,
        lessonId: String,
        lessonTitle: String,
        dateStamp: String,
        quote: String,
        attribution: String
    ): Boolean {
        val existing = dao.getBookmarkedSourcesOnce().any { it.sourceCardId == sourceCardId }
        if (existing) {
            dao.deleteBookmark(sourceCardId)
        } else {
            dao.upsertBookmark(
                BookmarkedSourceEntity(
                    sourceCardId = sourceCardId,
                    lessonId = lessonId,
                    lessonTitle = lessonTitle,
                    dateStamp = dateStamp,
                    quote = quote,
                    attribution = attribution,
                    savedAtEpochMs = System.currentTimeMillis()
                )
            )
        }
        val signedInUid = auth?.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }
        return !existing
    }

    suspend fun removeBookmark(sourceCardId: String) {
        dao.deleteBookmark(sourceCardId)
        val signedInUid = auth?.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }
    }

    suspend fun setThemePolarity(polarity: ThemePolarity) {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(current.copy(themePolarity = polarity.name))
    }

    suspend fun syncWithCloud(userId: String): Result<SyncSummary> {
        val localProgress = dao.getAllProgressOnce()
        val localStats = dao.getUserStatsOnce() ?: UserStatsEntity()
        val localBookmarks = dao.getBookmarkedSourcesOnce()
        val localTelemetry = dao.getMasteryTelemetryOnce() ?: MasteryTelemetryEntity()
        val localAnnotations = dao.getAllSourceAnnotationsOnce()
        val localDefenses = dao.getAllThesisDefensesOnce()

        val cloudResult = cloudSync.fetchUserProgress(userId)
        if (cloudResult.isFailure) {
            return Result.failure(cloudResult.exceptionOrNull() ?: Exception("Cloud sync unavailable"))
        }
        val cloud = cloudResult.getOrNull()

        val localCompletedIds = localProgress.filter { it.completed }.map { it.lessonId }.toSet()
        val cloudCompletedIds = cloud?.completedLessonIds?.toSet().orEmpty()
        val mergedCompletedIds = (localCompletedIds + cloudCompletedIds).sorted()

        val nowMs = System.currentTimeMillis()
        val todayEpochDay = (nowMs / 86_400_000L).toInt()

        val missingLocally = (cloudCompletedIds - localCompletedIds).mapNotNull { lessonId ->
            val lesson = CourseRegistry.findLesson(lessonId) ?: return@mapNotNull null
            LessonProgressEntity(
                lessonId = lessonId,
                completed = true,
                bestAccuracyPercent = 100,
                xpEarned = lesson.xpReward,
                completedAtEpochMs = nowMs,
                needsCloudSync = false
            )
        }
        if (missingLocally.isNotEmpty()) {
            dao.upsertAllProgress(missingLocally)
            missingLocally.forEach { seedCodexAndCausalForLesson(it.lessonId, todayEpochDay, nowMs) }
        }

        // Re-read local Codex memories after seeding missingLocally so newly seeded entries upload on the first pass
        val localCodex = dao.getAllCodexMemoriesOnce()

        // Sync subcollection 1: Codex FSRS memory (last-write-wins by updatedAtEpochMs)
        val cloudCodex = cloudSync.fetchCodexMemories(userId).getOrDefault(emptyList())
        val mergedCodexById = mutableMapOf<String, CodexMemoryEntity>()
        localCodex.forEach { mergedCodexById[it.conceptId] = it }
        cloudCodex.forEach { remote ->
            val remoteEntity = remote.toEntity()
            val local = mergedCodexById[remoteEntity.conceptId]
            if (local == null || remoteEntity.updatedAtEpochMs > local.updatedAtEpochMs) {
                mergedCodexById[remoteEntity.conceptId] = remoteEntity
            }
        }
        val mergedCodexList = mergedCodexById.values.toList()
        if (mergedCodexList.isNotEmpty()) {
            dao.upsertAllCodexMemories(mergedCodexList)
            cloudSync.upsertCodexMemories(userId, mergedCodexList)
        }

        // Sync subcollection 2: Source Annotations (last-write-wins by updatedAtEpochMs)
        val cloudAnnotations = cloudSync.fetchAnnotations(userId).getOrDefault(emptyList())
        val mergedAnnById = mutableMapOf<String, SourceAnnotationEntity>()
        localAnnotations.forEach { mergedAnnById[it.annotationId] = it }
        cloudAnnotations.forEach { remote ->
            val remoteEntity = remote.toEntity()
            val local = mergedAnnById[remoteEntity.annotationId]
            if (local == null || remoteEntity.updatedAtEpochMs > local.updatedAtEpochMs) {
                mergedAnnById[remoteEntity.annotationId] = remoteEntity
            }
        }
        val mergedAnnList = mergedAnnById.values.toList()
        if (mergedAnnList.isNotEmpty()) {
            dao.upsertAllSourceAnnotations(mergedAnnList)
            cloudSync.upsertAnnotations(userId, mergedAnnList)
        }

        // Sync subcollection 3: Thesis Defenses (keep best score & max attempts per era)
        val cloudDefenses = cloudSync.fetchThesisDefenses(userId).getOrDefault(emptyList())
        val mergedDefensesByEra = mutableMapOf<String, ThesisDefenseEntity>()
        localDefenses.forEach { mergedDefensesByEra[it.eraId] = it }
        cloudDefenses.forEach { remote ->
            val remoteEntity = remote.toEntity()
            val local = mergedDefensesByEra[remoteEntity.eraId]
            if (local == null) {
                mergedDefensesByEra[remoteEntity.eraId] = remoteEntity
            } else {
                val winner = if (remoteEntity.bestRigorScore > local.bestRigorScore) remoteEntity else local
                mergedDefensesByEra[remoteEntity.eraId] = winner.copy(
                    attempts = max(local.attempts, remoteEntity.attempts),
                    completedAtEpochMs = max(local.completedAtEpochMs, remoteEntity.completedAtEpochMs)
                )
            }
        }
        val mergedDefensesList = mergedDefensesByEra.values.toList()
        if (mergedDefensesList.isNotEmpty()) {
            dao.upsertAllThesisDefenses(mergedDefensesList)
            cloudSync.upsertThesisDefenses(userId, mergedDefensesList)
        }

        val localBookmarkIds = localBookmarks.map { it.sourceCardId }.toSet()
        val cloudBookmarkIds = cloud?.bookmarkedSourceIds?.toSet().orEmpty()
        val mergedBookmarkIds = (localBookmarkIds + cloudBookmarkIds).sorted()

        (cloudBookmarkIds - localBookmarkIds).forEach { cardId ->
            val found = CourseRegistry.findStoryCardWithLesson(cardId) ?: return@forEach
            val (lesson, card) = found
            val quote = card.primarySourceQuote ?: return@forEach
            dao.upsertBookmark(
                BookmarkedSourceEntity(
                    sourceCardId = card.id,
                    lessonId = lesson.id,
                    lessonTitle = lesson.title,
                    dateStamp = card.dateStamp,
                    quote = quote,
                    attribution = card.primarySourceAuthor ?: lesson.region,
                    savedAtEpochMs = nowMs
                )
            )
        }

        val mergedTotalXp = max(localStats.totalXp, (cloud?.totalXp ?: 0L).toInt())
        val mergedLongestStreak = max(localStats.longestStreakDays, (cloud?.longestStreakDays ?: 0L).toInt())
        val cloudDay = (cloud?.lastActivityEpochDay ?: 0L).toInt()
        val mergedLastDay = max(localStats.lastActivityEpochDay, cloudDay)
        val mergedCurrentStreak = when {
            cloudDay > localStats.lastActivityEpochDay -> (cloud?.currentStreakDays ?: 0L).toInt()
            cloudDay == localStats.lastActivityEpochDay -> max(
                localStats.currentStreakDays,
                (cloud?.currentStreakDays ?: 0L).toInt()
            )
            else -> localStats.currentStreakDays
        }

        val mergedChrono = max(localTelemetry.chronologyScore, (cloud?.chronologyScore ?: 0L).toInt())
        val mergedCausal = max(localTelemetry.causalityScore, (cloud?.causalityScore ?: 0L).toInt())
        val mergedGeo = max(localTelemetry.geographyScore, (cloud?.geographyScore ?: 0L).toInt())
        val mergedForensic = max(localTelemetry.sourceAnalysisScore, (cloud?.sourceAnalysisScore ?: 0L).toInt())
        val mergedSynth = max(localTelemetry.synthesisScore, (cloud?.synthesisScore ?: 0L).toInt())
        val mergedThesesCount = max(
            max(localTelemetry.thesesDefendedCount, (cloud?.thesesDefendedCount ?: 0L).toInt()),
            mergedDefensesList.size
        )
        val mergedTelemetry = localTelemetry.copy(
            chronologyScore = mergedChrono,
            causalityScore = mergedCausal,
            geographyScore = mergedGeo,
            sourceAnalysisScore = mergedForensic,
            synthesisScore = mergedSynth,
            thesesDefendedCount = mergedThesesCount,
            updatedAtEpochMs = nowMs
        )
        val mergedTier = max(
            computeActiveTier(mergedTelemetry),
            (cloud?.activeTier ?: 1L).toInt().coerceIn(1, 5)
        )

        val saveResult = cloudSync.saveUserProgress(
            userId = userId,
            completedLessonIds = mergedCompletedIds,
            bookmarkedSourceIds = mergedBookmarkIds,
            totalXp = mergedTotalXp,
            currentStreakDays = mergedCurrentStreak,
            longestStreakDays = mergedLongestStreak,
            lastActivityEpochDay = mergedLastDay,
            chronologyScore = mergedChrono,
            causalityScore = mergedCausal,
            geographyScore = mergedGeo,
            sourceAnalysisScore = mergedForensic,
            synthesisScore = mergedSynth,
            activeTier = mergedTier,
            thesesDefendedCount = mergedThesesCount
        )
        if (saveResult.isFailure) {
            return Result.failure(saveResult.exceptionOrNull() ?: Exception("Failed to upload progress"))
        }

        val syncedAt = System.currentTimeMillis()
        dao.markAllSynced()
        dao.upsertUserStats(
            localStats.copy(
                totalXp = mergedTotalXp,
                currentStreakDays = mergedCurrentStreak,
                longestStreakDays = mergedLongestStreak,
                lastActivityEpochDay = mergedLastDay,
                lastSyncedEpochMs = syncedAt
            )
        )
        dao.upsertMasteryTelemetry(mergedTelemetry.copy(activeTier = mergedTier))

        return Result.success(
            SyncSummary(
                syncedLessonCount = mergedCompletedIds.size,
                totalXp = mergedTotalXp,
                syncedAtEpochMs = syncedAt
            )
        )
    }
}

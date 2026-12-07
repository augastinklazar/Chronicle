package com.example.data

import com.example.data.cloud.CloudSyncDataSource
import com.example.data.curriculum.ContentPackLoader
import com.example.data.curriculum.LoadedContentPack
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.data.local.BookmarkedSourceEntity
import com.example.data.local.CausalLinkEntity
import com.example.data.local.ChronicleDao
import com.example.data.local.CodexMemoryEntity
import com.example.data.local.FsrsRating
import com.example.data.local.FsrsScheduler
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MasteryTelemetryEntity
import com.example.data.local.SourceAnnotationEntity
import com.example.data.local.UserStatsEntity
import com.example.model.ThemePolarity
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.math.max

data class SyncSummary(
    val syncedLessonCount: Int,
    val totalXp: Int,
    val syncedAtEpochMs: Long
)

class ChronicleRepository(
    private val dao: ChronicleDao,
    private val cloudSync: CloudSyncDataSource,
    val contentPack: LoadedContentPack = ContentPackLoader.getPack(),
    private val auth: FirebaseAuth = Firebase.auth
) {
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

        // Seed FSRS Personal Codex concept & Causal Links for this lesson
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

        val signedInUid = auth.currentUser?.uid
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
        val lesson = WorldHistoryCatalog.findLesson(lessonId) ?: return
        val enrichment = contentPack.enrichmentsByLessonId[lessonId]
        val conceptId = "codex_$lessonId"
        val existingCodex = dao.getCodexMemoryById(conceptId)

        if (existingCodex == null) {
            dao.upsertCodexMemory(
                CodexMemoryEntity(
                    conceptId = conceptId,
                    lessonId = lesson.id,
                    eraId = lesson.eraId,
                    title = enrichment?.codexConceptTitle?.ifBlank { lesson.title } ?: lesson.title,
                    summary = enrichment?.codexConceptSummary?.ifBlank { lesson.overviewSummary }
                        ?: lesson.overviewSummary,
                    stability = 1.8,
                    difficulty = 5.0,
                    elapsedDays = 0,
                    lastReviewEpochDay = todayEpochDay,
                    nextReviewEpochDay = todayEpochDay, // Ready for first Chronicle Briefing immediately
                    lapses = 0,
                    reps = 1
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
                    reps = result.reps
                )
            )
        }

        // Seed Causal Domino links if present
        val domino = enrichment?.causalDomino
        if (domino != null && domino.orderedChain.size >= 2) {
            val links = domino.orderedChain.zipWithNext().mapIndexed { idx, (fromCard, toCard) ->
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
            }
            dao.upsertCausalLinks(links)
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
                reps = result.reps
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
                createdAtEpochMs = nowMs
            )
        )

        val telemetry = dao.getMasteryTelemetryOnce() ?: MasteryTelemetryEntity()
        val updated = telemetry.copy(
            sourceAnalysisScore = (telemetry.sourceAnalysisScore + 8).coerceAtMost(10_000),
            updatedAtEpochMs = nowMs
        )
        dao.upsertMasteryTelemetry(updated.copy(activeTier = computeActiveTier(updated)))
    }

    suspend fun deleteSourceAnnotation(annotationId: String) {
        dao.deleteSourceAnnotation(annotationId)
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

    suspend fun recordThesisDefense(eraId: String, rigorScore: Int): Int {
        val nowMs = System.currentTimeMillis()
        val xpAwarded = if (rigorScore >= 85) 140 else if (rigorScore >= 65) 100 else 60
        val currentStats = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(
            currentStats.copy(
                totalXp = currentStats.totalXp + xpAwarded
            )
        )

        val telemetry = dao.getMasteryTelemetryOnce() ?: MasteryTelemetryEntity()
        val synthGain = (rigorScore / 2).coerceIn(15, 55)
        val updated = telemetry.copy(
            synthesisScore = (telemetry.synthesisScore + synthGain).coerceAtMost(10_000),
            sourceAnalysisScore = (telemetry.sourceAnalysisScore + 15).coerceAtMost(10_000),
            causalityScore = (telemetry.causalityScore + 15).coerceAtMost(10_000),
            thesesDefendedCount = telemetry.thesesDefendedCount + 1,
            updatedAtEpochMs = nowMs
        )
        dao.upsertMasteryTelemetry(updated.copy(activeTier = computeActiveTier(updated)))

        val signedInUid = auth.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }
        return xpAwarded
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
        val signedInUid = auth.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }
        return !existing
    }

    suspend fun removeBookmark(sourceCardId: String) {
        dao.deleteBookmark(sourceCardId)
        val signedInUid = auth.currentUser?.uid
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
            val lesson = WorldHistoryCatalog.findLesson(lessonId) ?: return@mapNotNull null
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

        val localBookmarkIds = localBookmarks.map { it.sourceCardId }.toSet()
        val cloudBookmarkIds = cloud?.bookmarkedSourceIds?.toSet().orEmpty()
        val mergedBookmarkIds = (localBookmarkIds + cloudBookmarkIds).sorted()

        (cloudBookmarkIds - localBookmarkIds).forEach { cardId ->
            val found = WorldHistoryCatalog.findStoryCardWithLesson(cardId) ?: return@forEach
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
        val mergedTelemetry = localTelemetry.copy(
            chronologyScore = mergedChrono,
            causalityScore = mergedCausal,
            geographyScore = mergedGeo,
            sourceAnalysisScore = mergedForensic,
            synthesisScore = mergedSynth,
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
            activeTier = mergedTier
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

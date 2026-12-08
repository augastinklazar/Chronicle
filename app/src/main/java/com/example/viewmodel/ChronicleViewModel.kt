package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ChronicleRepository
import com.example.data.ThesisDefenseResult
import com.example.data.curriculum.LoadedContentPack
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.data.local.BookmarkedSourceEntity
import com.example.data.local.CausalLinkEntity
import com.example.data.local.CodexMemoryEntity
import com.example.data.local.FsrsRating
import com.example.data.local.FsrsScheduler
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MasteryTelemetryEntity
import com.example.data.local.SourceAnnotationEntity
import com.example.data.local.ThesisDefenseEntity
import com.example.data.local.UserStatsEntity
import com.example.model.ChronoRegionTrack
import com.example.model.EraProgressState
import com.example.model.GlobalTimeSlice
import com.example.model.HistoricalEra
import com.example.model.MasteryTier
import com.example.model.ThemePolarity
import com.example.model.TimelineMilestone
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.max

enum class CloudSyncStatus {
    OFFLINE_LOCAL,
    SYNCING,
    SYNCED,
    ERROR
}

data class CloudAccountUiState(
    val signedInUid: String? = null,
    val displayName: String? = null,
    val email: String? = null,
    val syncStatus: CloudSyncStatus = CloudSyncStatus.OFFLINE_LOCAL,
    val syncMessage: String? = null
)

data class CodexReviewItem(
    val entity: CodexMemoryEntity,
    val retrievabilityPercent: Int,
    val isDue: Boolean
)

data class ChronicleUiState(
    val eras: List<EraProgressState> = emptyList(),
    val progressByLessonId: Map<String, LessonProgressEntity> = emptyMap(),
    val stats: UserStatsEntity = UserStatsEntity(),
    val bookmarks: List<BookmarkedSourceEntity> = emptyList(),
    val unlockedArtifacts: List<HistoricalEra> = emptyList(),
    val nextRecommendedLessonId: String? = null,
    val totalCompletedLessons: Int = 0,
    val totalLessonsCount: Int = WorldHistoryCatalog.allLessons.size,
    val themePolarity: ThemePolarity = ThemePolarity.SYSTEM,
    // Chronicle 10x additions
    val codexItems: List<CodexReviewItem> = emptyList(),
    val dueCodexCount: Int = 0,
    val causalLinks: List<CausalLinkEntity> = emptyList(),
    val sourceAnnotations: List<SourceAnnotationEntity> = emptyList(),
    val masteryTelemetry: MasteryTelemetryEntity = MasteryTelemetryEntity(),
    val thesisDefensesByEra: Map<String, ThesisDefenseEntity> = emptyMap(),
    val activeTier: MasteryTier = MasteryTier.ORIENTATION,
    val contentPackVersion: String = "2.0.0"
)

data class TimelineUiState(
    val isMultiTrackAtlas: Boolean = true,
    val pinnedTracks: Set<ChronoRegionTrack> = ChronoRegionTrack.entries.toSet(),
    val globalTimeSlices: List<GlobalTimeSlice> = emptyList(),
    val selectedEraId: String? = null,
    val selectedRegion: String = "All Regions",
    val searchQuery: String = "",
    val milestones: List<TimelineMilestone> = WorldHistoryCatalog.timelineMilestones
)

private data class CoreLocalBundle(
    val progressMap: Map<String, LessonProgressEntity>,
    val stats: UserStatsEntity,
    val bookmarks: List<BookmarkedSourceEntity>
)

private data class CodexLocalBundle(
    val codex: List<CodexMemoryEntity>,
    val causalLinks: List<CausalLinkEntity>,
    val annotations: List<SourceAnnotationEntity>,
    val telemetry: MasteryTelemetryEntity,
    val thesisDefenses: Map<String, ThesisDefenseEntity>
)

class ChronicleViewModel(
    private val repository: ChronicleRepository
) : ViewModel() {

    val contentPack: LoadedContentPack
        get() = repository.contentPack

    private val coreBundleFlow = combine(
        repository.allProgressFlow,
        repository.userStatsFlow,
        repository.bookmarksFlow
    ) { progressMap, stats, bookmarks ->
        CoreLocalBundle(progressMap, stats, bookmarks)
    }

    private val codexBundleFlow = combine(
        repository.codexMemoriesFlow,
        repository.causalLinksFlow,
        repository.sourceAnnotationsFlow,
        repository.masteryTelemetryFlow,
        repository.thesisDefensesFlow
    ) { codex, links, annotations, telemetry, defenses ->
        CodexLocalBundle(codex, links, annotations, telemetry, defenses)
    }

    val chronicleState: StateFlow<ChronicleUiState> = combine(
        coreBundleFlow,
        codexBundleFlow
    ) { core, codexBundle ->
        val progressMap = core.progressMap
        val stats = core.stats
        val erasWithStatus = mutableListOf<EraProgressState>()
        var previousEraCompleted = true

        for (era in WorldHistoryCatalog.eras) {
            val completedCount = era.lessons.count { progressMap[it.id]?.completed == true }
            val firstLessonCompleted = era.lessons.firstOrNull()?.let { progressMap[it.id]?.completed == true } ?: false
            // Non-linear exploration: Era 1 is unlocked, prior mastered eras unlock the next,
            // AND completing an era's open-entry Lesson 1 unlocks the rest of that era immediately.
            val isUnlocked = era.orderIndex == 1 || previousEraCompleted || firstLessonCompleted
            val isMastered = completedCount == era.lessons.size && era.lessons.isNotEmpty()
            val requirement = if (!isUnlocked) {
                val prevEra = WorldHistoryCatalog.eras.firstOrNull { it.orderIndex == era.orderIndex - 1 }
                "Begin Lesson 1 of Era ${era.romanNumeral} (Open Entry) or master Era ${prevEra?.romanNumeral ?: ""} to unlock all lessons"
            } else {
                null
            }
            erasWithStatus.add(
                EraProgressState(
                    era = era,
                    isUnlocked = isUnlocked,
                    completedLessons = completedCount,
                    totalLessons = era.lessons.size,
                    isMastered = isMastered,
                    unlockRequirementText = requirement
                )
            )
            previousEraCompleted = isMastered
        }

        // Guided "Recommended Path" always points to the next sequential uncompleted lesson
        val nextLessonId = WorldHistoryCatalog.eras
            .flatMap { it.lessons }
            .firstOrNull { progressMap[it.id]?.completed != true }
            ?.id
            ?: WorldHistoryCatalog.allLessons.firstOrNull()?.id

        val todayEpochDay = (System.currentTimeMillis() / 86_400_000L).toInt()
        val codexItems = codexBundle.codex.map { entity ->
            val elapsed = max(0, todayEpochDay - entity.lastReviewEpochDay).toDouble()
            val r = FsrsScheduler.retrievability(elapsed, entity.stability)
            val pct = (r * 100.0).toInt().coerceIn(0, 100)
            val due = entity.reps == 0 || entity.nextReviewEpochDay <= todayEpochDay || pct < 92
            CodexReviewItem(
                entity = entity,
                retrievabilityPercent = pct,
                isDue = due
            )
        }

        ChronicleUiState(
            eras = erasWithStatus,
            progressByLessonId = progressMap,
            stats = stats,
            bookmarks = core.bookmarks,
            unlockedArtifacts = erasWithStatus.filter { it.isMastered }.map { it.era },
            nextRecommendedLessonId = nextLessonId,
            totalCompletedLessons = progressMap.values.count { it.completed },
            totalLessonsCount = WorldHistoryCatalog.allLessons.size,
            themePolarity = ThemePolarity.fromStored(stats.themePolarity),
            codexItems = codexItems,
            dueCodexCount = codexItems.count { it.isDue },
            causalLinks = codexBundle.causalLinks,
            sourceAnnotations = codexBundle.annotations,
            masteryTelemetry = codexBundle.telemetry,
            thesisDefensesByEra = codexBundle.thesisDefenses,
            activeTier = MasteryTier.fromLevel(codexBundle.telemetry.activeTier),
            contentPackVersion = repository.contentPack.packVersion
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = ChronicleUiState(contentPackVersion = repository.contentPack.packVersion)
    )

    private val _timelineFilter = MutableStateFlow(
        TimelineUiState(globalTimeSlices = repository.contentPack.globalTimeSlices)
    )
    val timelineState: StateFlow<TimelineUiState> = _timelineFilter.asStateFlow()

    private val _cloudState = MutableStateFlow(CloudAccountUiState())
    val cloudState: StateFlow<CloudAccountUiState> = _cloudState.asStateFlow()

    private val _lastThesisResult = MutableStateFlow<ThesisDefenseResult?>(null)
    val lastThesisResult: StateFlow<ThesisDefenseResult?> = _lastThesisResult.asStateFlow()

    fun clearLastThesisResult() {
        _lastThesisResult.value = null
    }

    fun setTimelineAtlasMode(isAtlas: Boolean) {
        _timelineFilter.update { it.copy(isMultiTrackAtlas = isAtlas) }
    }

    fun togglePinnedTrack(track: ChronoRegionTrack) {
        _timelineFilter.update { current ->
            val next = if (track in current.pinnedTracks) {
                if (current.pinnedTracks.size > 1) current.pinnedTracks - track else current.pinnedTracks
            } else {
                current.pinnedTracks + track
            }
            current.copy(pinnedTracks = next)
        }
    }

    fun onTimeSliceExplored() {
        viewModelScope.launch {
            repository.recordChronoAtlasSliceExplored()
        }
    }

    fun selectTimelineEra(eraId: String?) {
        _timelineFilter.update { current ->
            val updated = current.copy(selectedEraId = eraId)
            updated.copy(milestones = applyTimelineFilters(updated))
        }
    }

    fun selectTimelineRegion(region: String) {
        _timelineFilter.update { current ->
            val updated = current.copy(selectedRegion = region)
            updated.copy(milestones = applyTimelineFilters(updated))
        }
    }

    fun updateTimelineSearch(query: String) {
        _timelineFilter.update { current ->
            val updated = current.copy(searchQuery = query)
            updated.copy(milestones = applyTimelineFilters(updated))
        }
    }

    private fun applyTimelineFilters(state: TimelineUiState): List<TimelineMilestone> {
        val q = state.searchQuery.trim().lowercase()
        return WorldHistoryCatalog.timelineMilestones.filter { m ->
            val matchesEra = state.selectedEraId == null || m.eraId == state.selectedEraId
            val matchesRegion = state.selectedRegion == "All Regions" || m.region == state.selectedRegion
            val matchesQuery = q.isEmpty() ||
                m.title.lowercase().contains(q) ||
                m.summary.lowercase().contains(q) ||
                m.yearLabel.lowercase().contains(q) ||
                m.region.lowercase().contains(q)
            matchesEra && matchesRegion && matchesQuery
        }
    }

    fun reviewCodexConcept(conceptId: String, rating: FsrsRating) {
        viewModelScope.launch {
            repository.reviewCodexConcept(conceptId, rating)
        }
    }

    fun deleteSourceAnnotation(annotationId: String) {
        viewModelScope.launch {
            repository.deleteSourceAnnotation(annotationId)
        }
    }

    fun submitThesisDefense(
        eraId: String,
        rigorScore: Int,
        selectedClaimId: String,
        selectedEvidenceId: String,
        selectedRebuttalId: String,
        isPreviewMode: Boolean
    ) {
        viewModelScope.launch {
            val result = repository.recordThesisDefense(
                eraId = eraId,
                rigorScore = rigorScore,
                selectedClaimId = selectedClaimId,
                selectedEvidenceId = selectedEvidenceId,
                selectedRebuttalId = selectedRebuttalId,
                isPreviewMode = isPreviewMode
            )
            _lastThesisResult.value = result
        }
    }

    fun setThemePolarity(polarity: ThemePolarity) {
        viewModelScope.launch {
            repository.setThemePolarity(polarity)
        }
    }

    fun removeBookmark(sourceCardId: String) {
        viewModelScope.launch {
            repository.removeBookmark(sourceCardId)
        }
    }

    fun onAuthUserChanged(uid: String?, displayName: String?, email: String?) {
        val previousUid = _cloudState.value.signedInUid
        if (uid.isNullOrBlank()) {
            _cloudState.value = CloudAccountUiState(
                signedInUid = null,
                displayName = null,
                email = null,
                syncStatus = CloudSyncStatus.OFFLINE_LOCAL,
                syncMessage = null
            )
        } else {
            _cloudState.update {
                it.copy(
                    signedInUid = uid,
                    displayName = displayName,
                    email = email
                )
            }
            if (previousUid != uid) {
                triggerManualCloudSync(uid)
            }
        }
    }

    fun triggerManualCloudSync(explicitUid: String? = null) {
        val uid = explicitUid ?: _cloudState.value.signedInUid
        if (uid.isNullOrBlank()) return

        viewModelScope.launch {
            _cloudState.update {
                it.copy(syncStatus = CloudSyncStatus.SYNCING, syncMessage = "Merging local & cloud archive...")
            }
            val result = repository.syncWithCloud(uid)
            result.fold(
                onSuccess = { summary ->
                    _cloudState.update {
                        it.copy(
                            syncStatus = CloudSyncStatus.SYNCED,
                            syncMessage = "Synced ${summary.syncedLessonCount} lessons · ${summary.totalXp} XP"
                        )
                    }
                },
                onFailure = { error ->
                    _cloudState.update {
                        it.copy(
                            syncStatus = CloudSyncStatus.ERROR,
                            syncMessage = error.localizedMessage
                                ?: "Offline or unavailable — local progress remains safely saved."
                        )
                    }
                }
            )
        }
    }

    fun reportAuthError(message: String) {
        _cloudState.update {
            it.copy(syncStatus = CloudSyncStatus.ERROR, syncMessage = message)
        }
    }
}

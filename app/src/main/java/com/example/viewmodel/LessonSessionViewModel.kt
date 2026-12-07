package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ChronicleRepository
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface LessonStage {
    data object Prologue : LessonStage
    data class Story(val cardIndex: Int) : LessonStage
    data class Checkpoint(val challengeIndex: Int) : LessonStage
    data class Celebration(
        val xpAwarded: Int,
        val accuracyPercent: Int,
        val unlockedEra: HistoricalEra?,
        val earnedArtifactEra: HistoricalEra?
    ) : LessonStage
}

data class LessonSessionUiState(
    val lesson: HistoryLesson,
    val era: HistoricalEra,
    val stage: LessonStage = LessonStage.Prologue,
    // ChronologyOrder challenge state
    val selectedOrderIds: List<String> = emptyList(),
    // ConceptMatch challenge state
    val selectedLeftId: String? = null,
    val matchedPairIds: Set<String> = emptySet(),
    val wrongMatchFlash: Boolean = false,
    // SourceQuestion challenge state
    val selectedOptionIndex: Int? = null,
    // Shared checkpoint evaluation state
    val isCurrentEvaluated: Boolean = false,
    val isCurrentCorrect: Boolean = false,
    val firstTryCorrectCount: Int = 0,
    val attemptedChallengeIds: Set<String> = emptySet(),
    val shuffledOrderItems: List<String> = emptyList(),
    val shuffledRightMatchIds: List<String> = emptyList()
)

class LessonSessionViewModel(
    lessonId: String,
    private val repository: ChronicleRepository
) : ViewModel() {

    private val lesson: HistoryLesson = WorldHistoryCatalog.findLesson(lessonId)
        ?: WorldHistoryCatalog.allLessons.first()
    private val era: HistoricalEra = WorldHistoryCatalog.findEra(lesson.eraId)
        ?: WorldHistoryCatalog.eras.first()

    private val _uiState = MutableStateFlow(
        LessonSessionUiState(lesson = lesson, era = era)
    )
    val uiState: StateFlow<LessonSessionUiState> = _uiState.asStateFlow()

    val bookmarkedCardIds: StateFlow<Set<String>> = repository.bookmarksFlow
        .map { list -> list.map { it.sourceCardId }.toSet() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptySet()
        )

    fun startStory() {
        _uiState.update { it.copy(stage = LessonStage.Story(cardIndex = 0)) }
    }

    fun nextStoryCard() {
        val stage = _uiState.value.stage
        if (stage !is LessonStage.Story) return
        val nextIndex = stage.cardIndex + 1
        if (nextIndex < lesson.storyCards.size) {
            _uiState.update { it.copy(stage = LessonStage.Story(cardIndex = nextIndex)) }
        } else {
            enterChallenge(0)
        }
    }

    fun previousStoryCard() {
        val stage = _uiState.value.stage
        if (stage !is LessonStage.Story) return
        if (stage.cardIndex > 0) {
            _uiState.update { it.copy(stage = LessonStage.Story(cardIndex = stage.cardIndex - 1)) }
        } else {
            _uiState.update { it.copy(stage = LessonStage.Prologue) }
        }
    }

    fun toggleBookmarkForCurrentCard() {
        val stage = _uiState.value.stage as? LessonStage.Story ?: return
        val card = lesson.storyCards.getOrNull(stage.cardIndex) ?: return
        val quote = card.primarySourceQuote ?: return
        viewModelScope.launch {
            repository.toggleBookmark(
                sourceCardId = card.id,
                lessonId = lesson.id,
                lessonTitle = lesson.title,
                dateStamp = card.dateStamp,
                quote = quote,
                attribution = card.primarySourceAuthor ?: lesson.region
            )
        }
    }

    private fun enterChallenge(index: Int) {
        val challenge = lesson.challenges.getOrNull(index)
        if (challenge == null) {
            completeLesson()
            return
        }
        val shuffledOrder = if (challenge is HistoryChallenge.ChronologyOrder) {
            val ids = challenge.eventsInCorrectOrder.map { it.id }
            // Deterministic non-sorted shuffle so user always orders events
            if (ids.size >= 3) listOf(ids[2], ids[0], ids[1]) + ids.drop(3) else ids.reversed()
        } else emptyList()

        val shuffledRight = if (challenge is HistoryChallenge.ConceptMatch) {
            val ids = challenge.pairs.map { it.id }
            if (ids.size >= 3) listOf(ids[1], ids[2], ids[0]) + ids.drop(3) else ids.reversed()
        } else emptyList()

        _uiState.update {
            it.copy(
                stage = LessonStage.Checkpoint(challengeIndex = index),
                selectedOrderIds = emptyList(),
                selectedLeftId = null,
                matchedPairIds = emptySet(),
                wrongMatchFlash = false,
                selectedOptionIndex = null,
                isCurrentEvaluated = false,
                isCurrentCorrect = false,
                shuffledOrderItems = shuffledOrder,
                shuffledRightMatchIds = shuffledRight
            )
        }
    }

    // ChronologyOrder interaction
    fun toggleChronologyItem(itemId: String) {
        val state = _uiState.value
        if (state.isCurrentEvaluated && state.isCurrentCorrect) return
        val next = if (itemId in state.selectedOrderIds) {
            state.selectedOrderIds - itemId
        } else {
            state.selectedOrderIds + itemId
        }
        _uiState.update {
            it.copy(
                selectedOrderIds = next,
                isCurrentEvaluated = false,
                isCurrentCorrect = false
            )
        }
    }

    fun submitChronologyOrder() {
        val state = _uiState.value
        val stage = state.stage as? LessonStage.Checkpoint ?: return
        val challenge = lesson.challenges.getOrNull(stage.challengeIndex) as? HistoryChallenge.ChronologyOrder ?: return
        val expectedIds = challenge.eventsInCorrectOrder.map { it.id }
        val isCorrect = state.selectedOrderIds == expectedIds
        recordEvaluation(challenge.id, isCorrect)
    }

    // ConceptMatch interaction
    fun selectMatchLeft(pairId: String) {
        val state = _uiState.value
        if (pairId in state.matchedPairIds || (state.isCurrentEvaluated && state.isCurrentCorrect)) return
        _uiState.update { it.copy(selectedLeftId = pairId, wrongMatchFlash = false) }
    }

    fun selectMatchRight(pairId: String) {
        val state = _uiState.value
        val stage = state.stage as? LessonStage.Checkpoint ?: return
        val challenge = lesson.challenges.getOrNull(stage.challengeIndex) as? HistoryChallenge.ConceptMatch ?: return
        val leftId = state.selectedLeftId ?: return
        if (pairId in state.matchedPairIds) return

        if (leftId == pairId) {
            val updatedMatches = state.matchedPairIds + pairId
            val allMatched = updatedMatches.size == challenge.pairs.size
            _uiState.update {
                it.copy(
                    matchedPairIds = updatedMatches,
                    selectedLeftId = null,
                    wrongMatchFlash = false
                )
            }
            if (allMatched) {
                recordEvaluation(challenge.id, isCorrect = true)
            }
        } else {
            _uiState.update {
                it.copy(
                    selectedLeftId = null,
                    wrongMatchFlash = true,
                    attemptedChallengeIds = it.attemptedChallengeIds + challenge.id
                )
            }
        }
    }

    // SourceQuestion interaction
    fun selectOption(index: Int) {
        val state = _uiState.value
        if (state.isCurrentEvaluated && state.isCurrentCorrect) return
        _uiState.update {
            it.copy(
                selectedOptionIndex = index,
                isCurrentEvaluated = false,
                isCurrentCorrect = false
            )
        }
    }

    fun submitSourceQuestion() {
        val state = _uiState.value
        val stage = state.stage as? LessonStage.Checkpoint ?: return
        val challenge = lesson.challenges.getOrNull(stage.challengeIndex) as? HistoryChallenge.SourceQuestion ?: return
        val chosen = state.selectedOptionIndex ?: return
        recordEvaluation(challenge.id, isCorrect = chosen == challenge.correctIndex)
    }

    fun retryCurrentChallenge() {
        _uiState.update {
            it.copy(
                selectedOrderIds = emptyList(),
                selectedOptionIndex = null,
                isCurrentEvaluated = false,
                isCurrentCorrect = false
            )
        }
    }

    fun advanceToNextChallenge() {
        val stage = _uiState.value.stage as? LessonStage.Checkpoint ?: return
        enterChallenge(stage.challengeIndex + 1)
    }

    private fun recordEvaluation(challengeId: String, isCorrect: Boolean) {
        _uiState.update { state ->
            val wasFirstTry = challengeId !in state.attemptedChallengeIds
            val nextFirstTryCount = if (isCorrect && wasFirstTry) {
                state.firstTryCorrectCount + 1
            } else {
                state.firstTryCorrectCount
            }
            state.copy(
                isCurrentEvaluated = true,
                isCurrentCorrect = isCorrect,
                firstTryCorrectCount = nextFirstTryCount,
                attemptedChallengeIds = state.attemptedChallengeIds + challengeId
            )
        }
    }

    private fun completeLesson() {
        val state = _uiState.value
        val total = lesson.challenges.size.coerceAtLeast(1)
        val accuracy = ((state.firstTryCorrectCount * 100) / total).coerceIn(0, 100)

        viewModelScope.launch {
            val awardedXp = repository.recordLessonCompletion(
                lessonId = lesson.id,
                accuracyPercent = accuracy,
                baseXpReward = lesson.xpReward
            )

            val updatedProgress = repository.allProgressFlow.first()
            val allInEraCompleted = era.lessons.all { updatedProgress[it.id]?.completed == true }
            val unlockedNextEra = if (allInEraCompleted) {
                WorldHistoryCatalog.eras.firstOrNull { it.orderIndex == era.orderIndex + 1 }
            } else null

            val earnedArtifact = if (allInEraCompleted) era else null

            _uiState.update {
                it.copy(
                    stage = LessonStage.Celebration(
                        xpAwarded = awardedXp,
                        accuracyPercent = accuracy,
                        unlockedEra = unlockedNextEra,
                        earnedArtifactEra = earnedArtifact
                    )
                )
            }
        }
    }
}

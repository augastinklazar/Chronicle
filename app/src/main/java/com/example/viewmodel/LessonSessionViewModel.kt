package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ChronicleRepository
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.model.CausalDominoData
import com.example.model.ConstraintDilemmaData
import com.example.model.ForensicSourceLabData
import com.example.model.ForensicTagType
import com.example.model.HistoricalEra
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.LessonEnrichment
import com.example.model.LivingLegacyBridge
import com.example.model.MasteryTier
import com.example.model.RashomonBriefingData
import com.example.model.StoryCard
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface LessonBlock {
    val blockTag: String

    data object Prologue : LessonBlock {
        override val blockTag: String = "TOPIC PROLOGUE"
    }

    data class Narrative(val cardIndex: Int, val totalCards: Int, val card: StoryCard) : LessonBlock {
        override val blockTag: String = "STORY · ${cardIndex + 1} OF $totalCards"
    }

    data class Rashomon(val data: RashomonBriefingData) : LessonBlock {
        override val blockTag: String = "RASHOMON PERSPECTIVES"
    }

    data class LivingLegacy(val bridge: LivingLegacyBridge) : LessonBlock {
        override val blockTag: String = "BRIDGE TO TODAY"
    }

    data class CausalDomino(val data: CausalDominoData) : LessonBlock {
        override val blockTag: String = "CAUSAL DOMINO LAB"
    }

    data class ForensicLab(val data: ForensicSourceLabData) : LessonBlock {
        override val blockTag: String = "PRIMARY SOURCE FORENSICS"
    }

    data class ConstraintDilemma(val data: ConstraintDilemmaData) : LessonBlock {
        override val blockTag: String = "HISTORICAL DILEMMA"
    }

    data class ClassicCheckpoint(
        val challengeIndex: Int,
        val totalChallenges: Int,
        val challenge: HistoryChallenge
    ) : LessonBlock {
        override val blockTag: String = "CHECKPOINT · ${challengeIndex + 1} OF $totalChallenges"
    }

    data class Celebration(
        val xpAwarded: Int,
        val accuracyPercent: Int,
        val unlockedEra: HistoricalEra?,
        val earnedArtifactEra: HistoricalEra?,
        val codexConceptTitle: String,
        val completedProLabs: List<String>
    ) : LessonBlock {
        override val blockTag: String = "CHRONICLE SEALED"
    }
}

data class LessonSessionUiState(
    val lesson: HistoryLesson,
    val era: HistoricalEra,
    val enrichment: LessonEnrichment?,
    val masteryTier: MasteryTier,
    val blocks: List<LessonBlock>,
    val currentBlockIndex: Int = 0,
    val celebrationBlock: LessonBlock.Celebration? = null,
    // ChronologyOrder & CausalDomino shared ordering state
    val selectedOrderIds: List<String> = emptyList(),
    val shuffledOrderIds: List<String> = emptyList(),
    val socraticMismatchHint: String? = null,
    // ConceptMatch state
    val selectedLeftId: String? = null,
    val matchedPairIds: Set<String> = emptySet(),
    val wrongMatchFlash: Boolean = false,
    val shuffledRightMatchIds: List<String> = emptyList(),
    // SourceQuestion & Rashomon option state
    val selectedOptionIndex: Int? = null,
    val activeRashomonAccountIndex: Int = 0,
    // ForensicLab state
    val activeForensicPhraseId: String? = null,
    val taggedForensicPhrases: Map<String, ForensicTagType> = emptyMap(),
    val forensicFeedbackNote: String? = null,
    // Dilemma state
    val selectedDilemmaOptionId: String? = null,
    val dilemmaCommitted: Boolean = false,
    // Shared evaluation state
    val isCurrentEvaluated: Boolean = false,
    val isCurrentCorrect: Boolean = false,
    val firstTryCorrectCount: Int = 0,
    val totalInteractiveGraded: Int = 0,
    val attemptedBlockIds: Set<String> = emptySet(),
    val completedCausalLab: Boolean = false,
    val completedForensicLab: Boolean = false,
    val completedDilemmaOrRashomon: Boolean = false,
    val annotationSavedBanner: String? = null
) {
    val activeBlock: LessonBlock
        get() = celebrationBlock ?: blocks.getOrElse(currentBlockIndex) { LessonBlock.Prologue }
}

class LessonSessionViewModel(
    lessonId: String,
    private val repository: ChronicleRepository
) : ViewModel() {

    private val catalog = CourseRegistry.catalogForLesson(lessonId)
    private val lesson: HistoryLesson = CourseRegistry.findLesson(lessonId)
        ?: WorldHistoryCatalog.allLessons.first()
    private val era: HistoricalEra = CourseRegistry.findEra(lesson.eraId)
        ?: catalog.eras.first()
    private val enrichment: LessonEnrichment? = repository.enrichmentForLesson(lesson.id)

    private val blockDeck: List<LessonBlock> = buildBlockDeck()

    private val _uiState = MutableStateFlow(
        LessonSessionUiState(
            lesson = lesson,
            era = era,
            enrichment = enrichment,
            masteryTier = MasteryTier.fromLevel(enrichment?.masteryTier ?: 1),
            blocks = blockDeck
        )
    )
    val uiState: StateFlow<LessonSessionUiState> = _uiState.asStateFlow()

    val bookmarkedCardIds: StateFlow<Set<String>> = repository.bookmarksFlow
        .map { list -> list.map { it.sourceCardId }.toSet() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptySet()
        )

    private fun buildBlockDeck(): List<LessonBlock> = buildList {
        add(LessonBlock.Prologue)
        lesson.storyCards.forEachIndexed { idx, card ->
            add(LessonBlock.Narrative(idx, lesson.storyCards.size, card))
        }
        enrichment?.rashomon?.let { add(LessonBlock.Rashomon(it)) }
        enrichment?.modernBridge?.let { add(LessonBlock.LivingLegacy(it)) }
        enrichment?.causalDomino?.let { add(LessonBlock.CausalDomino(it)) }
        enrichment?.forensicLab?.let { add(LessonBlock.ForensicLab(it)) }
        enrichment?.dilemma?.let { add(LessonBlock.ConstraintDilemma(it)) }
        lesson.challenges.forEachIndexed { idx, challenge ->
            add(LessonBlock.ClassicCheckpoint(idx, lesson.challenges.size, challenge))
        }
    }

    fun advanceBlock() {
        val state = _uiState.value
        val nextIndex = state.currentBlockIndex + 1
        if (nextIndex >= state.blocks.size) {
            completeLesson()
            return
        }
        enterBlock(nextIndex)
    }

    fun previousBlock(): Boolean {
        val state = _uiState.value
        if (state.celebrationBlock != null) return false
        if (state.currentBlockIndex <= 0) return false
        val target = state.currentBlockIndex - 1
        val targetBlock = state.blocks[target]
        // Allow stepping freely back across Prologue, Story cards, and Living Legacy
        if (targetBlock is LessonBlock.Prologue ||
            targetBlock is LessonBlock.Narrative ||
            targetBlock is LessonBlock.LivingLegacy
        ) {
            enterBlock(target)
            return true
        }
        return false
    }

    private fun enterBlock(index: Int) {
        val block = blockDeck[index]
        val shuffledOrder = when (block) {
            is LessonBlock.CausalDomino -> deterministicShuffle(block.data.orderedChain.map { it.id })
            is LessonBlock.ClassicCheckpoint -> {
                val c = block.challenge
                if (c is HistoryChallenge.ChronologyOrder) {
                    deterministicShuffle(c.eventsInCorrectOrder.map { it.id })
                } else emptyList()
            }
            else -> emptyList()
        }
        val shuffledRight = when (block) {
            is LessonBlock.ClassicCheckpoint -> {
                val c = block.challenge
                if (c is HistoryChallenge.ConceptMatch) {
                    deterministicShuffle(c.pairs.map { it.id })
                } else emptyList()
            }
            else -> emptyList()
        }
        val initialForensicPhrase = if (block is LessonBlock.ForensicLab) {
            block.data.phrases.firstOrNull()?.id
        } else null

        _uiState.update {
            it.copy(
                currentBlockIndex = index,
                selectedOrderIds = emptyList(),
                shuffledOrderIds = shuffledOrder,
                socraticMismatchHint = null,
                selectedLeftId = null,
                matchedPairIds = emptySet(),
                wrongMatchFlash = false,
                shuffledRightMatchIds = shuffledRight,
                selectedOptionIndex = null,
                activeRashomonAccountIndex = 0,
                activeForensicPhraseId = initialForensicPhrase,
                taggedForensicPhrases = emptyMap(),
                forensicFeedbackNote = null,
                selectedDilemmaOptionId = null,
                dilemmaCommitted = false,
                isCurrentEvaluated = false,
                isCurrentCorrect = false,
                annotationSavedBanner = null
            )
        }
    }

    private fun deterministicShuffle(ids: List<String>): List<String> = when {
        ids.size >= 3 -> listOf(ids[2], ids[0], ids[1]) + ids.drop(3)
        ids.size == 2 -> ids.reversed()
        else -> ids
    }

    // --- Bookmarks & Scholar Annotations ---
    fun toggleBookmarkForCurrentCard() {
        val block = _uiState.value.activeBlock as? LessonBlock.Narrative ?: return
        val quote = block.card.primarySourceQuote ?: return
        viewModelScope.launch {
            repository.toggleBookmark(
                sourceCardId = block.card.id,
                lessonId = lesson.id,
                lessonTitle = lesson.title,
                dateStamp = block.card.dateStamp,
                quote = quote,
                attribution = block.card.primarySourceAuthor ?: lesson.region
            )
        }
    }

    fun saveScholarNoteForCurrentCard(noteText: String) {
        val trimmed = noteText.trim()
        if (trimmed.isBlank()) return
        val block = _uiState.value.activeBlock as? LessonBlock.Narrative ?: return
        val excerpt = block.card.primarySourceQuote ?: block.card.heading
        viewModelScope.launch {
            repository.saveSourceAnnotation(
                lessonId = lesson.id,
                lessonTitle = lesson.title,
                sourceTitle = block.card.primarySourceAuthor ?: block.card.chapterLabel,
                excerpt = excerpt,
                tagType = "Scholar Synthesis",
                note = trimmed
            )
            _uiState.update { it.copy(annotationSavedBanner = "Saved to Forensic Scholar Notebook") }
        }
    }

    // --- Causal Domino Engine ---
    fun toggleOrderItem(itemId: String) {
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
                isCurrentCorrect = false,
                socraticMismatchHint = null
            )
        }
    }

    fun submitCausalDomino() {
        val state = _uiState.value
        val block = state.activeBlock as? LessonBlock.CausalDomino ?: return
        val expected = block.data.orderedChain.map { it.id }
        val isCorrect = state.selectedOrderIds == expected
        val hint = if (!isCorrect) {
            val mismatchIdx = expected.indices.firstOrNull { i ->
                state.selectedOrderIds.getOrNull(i) != expected[i]
            } ?: 0
            val expectedCard = block.data.orderedChain[mismatchIdx]
            "Socratic check: Position ${mismatchIdx + 1} requires the ${expectedCard.role.label.lowercase()} — ask what structural condition had to exist before downstream ripples could fire."
        } else null

        recordEvaluation(block.data.id, isCorrect, isCausal = true, mismatchHint = hint)
    }

    // --- Primary Source Forensic Lab ---
    fun selectForensicPhrase(phraseId: String) {
        _uiState.update { it.copy(activeForensicPhraseId = phraseId) }
    }

    fun applyForensicTag(tag: ForensicTagType) {
        val state = _uiState.value
        val block = state.activeBlock as? LessonBlock.ForensicLab ?: return
        val activeId = state.activeForensicPhraseId ?: return
        val phrase = block.data.phrases.firstOrNull { it.id == activeId } ?: return

        val isRightTag = phrase.correctTag == tag
        if (isRightTag) {
            val updatedTags = state.taggedForensicPhrases + (phrase.id to tag)
            val allCorroborated = updatedTags.size == block.data.phrases.size
            val nextUntagged = block.data.phrases.firstOrNull { it.id !in updatedTags }?.id

            // Persist corroborated forensic highlight directly to Room Scholar Notebook
            viewModelScope.launch {
                repository.saveSourceAnnotation(
                    lessonId = lesson.id,
                    lessonTitle = lesson.title,
                    sourceTitle = block.data.documentTitle,
                    excerpt = phrase.phrase,
                    tagType = tag.label,
                    note = phrase.explanation
                )
            }

            _uiState.update {
                it.copy(
                    taggedForensicPhrases = updatedTags,
                    activeForensicPhraseId = nextUntagged ?: activeId,
                    forensicFeedbackNote = "Corroborated (${tag.label}): ${phrase.explanation}"
                )
            }
            if (allCorroborated) {
                recordEvaluation(block.data.id, isCorrect = true, isForensic = true)
            }
        } else {
            _uiState.update {
                it.copy(
                    forensicFeedbackNote = "Re-examine this clause: \"${phrase.phrase}\" is not primarily ${tag.label}. Hint: ${phrase.correctTag.hint}.",
                    attemptedBlockIds = it.attemptedBlockIds + block.data.id
                )
            }
        }
    }

    // --- Constraint-Based Historical Dilemma ---
    fun selectDilemmaOption(optionId: String) {
        if (_uiState.value.dilemmaCommitted) return
        _uiState.update { it.copy(selectedDilemmaOptionId = optionId) }
    }

    fun commitDilemmaChoice() {
        val state = _uiState.value
        val block = state.activeBlock as? LessonBlock.ConstraintDilemma ?: return
        if (state.selectedDilemmaOptionId == null) return
        _uiState.update {
            it.copy(
                dilemmaCommitted = true,
                isCurrentEvaluated = true,
                isCurrentCorrect = true,
                completedDilemmaOrRashomon = true
            )
        }
        // Dilemmas always count as active reasoning exploration without punitive penalty
        val wasNew = block.data.id !in state.attemptedBlockIds
        if (wasNew) {
            _uiState.update {
                it.copy(
                    totalInteractiveGraded = it.totalInteractiveGraded + 1,
                    firstTryCorrectCount = it.firstTryCorrectCount + 1,
                    attemptedBlockIds = it.attemptedBlockIds + block.data.id
                )
            }
        }
    }

    // --- Multi-Perspective Rashomon Mode ---
    fun selectRashomonAccount(index: Int) {
        _uiState.update { it.copy(activeRashomonAccountIndex = index) }
    }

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

    fun submitRashomonDivergence() {
        val state = _uiState.value
        val block = state.activeBlock as? LessonBlock.Rashomon ?: return
        val chosen = state.selectedOptionIndex ?: return
        val isCorrect = chosen == block.data.correctDivergenceIndex
        recordEvaluation(block.data.id, isCorrect, isDilemmaOrRashomon = true)
    }

    // --- Classic Checkpoints ---
    fun submitChronologyOrder() {
        val state = _uiState.value
        val block = state.activeBlock as? LessonBlock.ClassicCheckpoint ?: return
        val challenge = block.challenge as? HistoryChallenge.ChronologyOrder ?: return
        val expected = challenge.eventsInCorrectOrder.map { it.id }
        recordEvaluation(challenge.id, state.selectedOrderIds == expected)
    }

    fun selectMatchLeft(pairId: String) {
        val state = _uiState.value
        if (pairId in state.matchedPairIds || (state.isCurrentEvaluated && state.isCurrentCorrect)) return
        _uiState.update { it.copy(selectedLeftId = pairId, wrongMatchFlash = false) }
    }

    fun selectMatchRight(pairId: String) {
        val state = _uiState.value
        val block = state.activeBlock as? LessonBlock.ClassicCheckpoint ?: return
        val challenge = block.challenge as? HistoryChallenge.ConceptMatch ?: return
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
                    attemptedBlockIds = it.attemptedBlockIds + challenge.id
                )
            }
        }
    }

    fun submitSourceQuestion() {
        val state = _uiState.value
        val block = state.activeBlock as? LessonBlock.ClassicCheckpoint ?: return
        val challenge = block.challenge as? HistoryChallenge.SourceQuestion ?: return
        val chosen = state.selectedOptionIndex ?: return
        recordEvaluation(challenge.id, chosen == challenge.correctIndex)
    }

    fun retryCurrentBlock() {
        _uiState.update {
            it.copy(
                selectedOrderIds = emptyList(),
                selectedOptionIndex = null,
                isCurrentEvaluated = false,
                isCurrentCorrect = false,
                socraticMismatchHint = null
            )
        }
    }

    private fun recordEvaluation(
        blockId: String,
        isCorrect: Boolean,
        isCausal: Boolean = false,
        isForensic: Boolean = false,
        isDilemmaOrRashomon: Boolean = false,
        mismatchHint: String? = null
    ) {
        _uiState.update { state ->
            val wasFirstAttempt = blockId !in state.attemptedBlockIds
            val nextTotal = if (wasFirstAttempt) state.totalInteractiveGraded + 1 else state.totalInteractiveGraded
            val nextFirstTry = if (isCorrect && wasFirstAttempt) {
                state.firstTryCorrectCount + 1
            } else {
                state.firstTryCorrectCount
            }
            state.copy(
                isCurrentEvaluated = true,
                isCurrentCorrect = isCorrect,
                socraticMismatchHint = mismatchHint,
                totalInteractiveGraded = nextTotal,
                firstTryCorrectCount = nextFirstTry,
                attemptedBlockIds = state.attemptedBlockIds + blockId,
                completedCausalLab = state.completedCausalLab || (isCausal && isCorrect),
                completedForensicLab = state.completedForensicLab || (isForensic && isCorrect),
                completedDilemmaOrRashomon = state.completedDilemmaOrRashomon || (isDilemmaOrRashomon && isCorrect)
            )
        }
    }

    private fun completeLesson() {
        val state = _uiState.value
        val total = state.totalInteractiveGraded.coerceAtLeast(lesson.challenges.size).coerceAtLeast(1)
        val accuracy = ((state.firstTryCorrectCount * 100) / total).coerceIn(0, 100)

        val labsCompleted = buildList {
            if (state.completedCausalLab) add("Causal Domino Chain")
            if (state.completedForensicLab) add("Primary Source Forensics")
            if (state.completedDilemmaOrRashomon) add("Perspective / Dilemma Simulation")
            if (enrichment?.modernBridge != null) add("Living Legacy Bridge")
        }

        viewModelScope.launch {
            val awardedXp = repository.recordLessonCompletion(
                lessonId = lesson.id,
                accuracyPercent = accuracy,
                baseXpReward = lesson.xpReward,
                completedCausalLab = state.completedCausalLab,
                completedForensicLab = state.completedForensicLab,
                completedDilemmaOrRashomon = state.completedDilemmaOrRashomon
            )

            val updatedProgress = repository.allProgressFlow.first()
            val allInEraCompleted = era.lessons.all { updatedProgress[it.id]?.completed == true }
            val unlockedNextEra = if (allInEraCompleted) {
                catalog.eras.firstOrNull { it.orderIndex == era.orderIndex + 1 }
            } else null

            val earnedArtifact = if (allInEraCompleted) era else null

            _uiState.update {
                it.copy(
                    celebrationBlock = LessonBlock.Celebration(
                        xpAwarded = awardedXp,
                        accuracyPercent = accuracy,
                        unlockedEra = unlockedNextEra,
                        earnedArtifactEra = earnedArtifact,
                        codexConceptTitle = enrichment?.codexConceptTitle?.ifBlank { lesson.title } ?: lesson.title,
                        completedProLabs = labsCompleted
                    )
                )
            }
        }
    }
}

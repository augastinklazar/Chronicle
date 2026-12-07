package com.example.model

import androidx.annotation.DrawableRes

enum class ThemePolarity {
    SYSTEM,
    LIGHT,
    DARK;

    companion object {
        fun fromStored(raw: String?): ThemePolarity =
            entries.firstOrNull { it.name == raw } ?: SYSTEM
    }
}

data class HistoricalEra(
    val id: String,
    val romanNumeral: String,
    val orderIndex: Int,
    val title: String,
    val subtitle: String,
    val dateRange: String,
    @DrawableRes val bannerResId: Int?, // null for Era V bespoke orbital canvas engraving
    val artifactName: String,
    val artifactOrigin: String,
    val artifactDescription: String,
    val lessons: List<HistoryLesson>
)

data class HistoryLesson(
    val id: String,
    val eraId: String,
    val orderInEra: Int,
    val title: String,
    val subtitle: String,
    val region: String,
    val dateLabel: String,
    val readMinutes: Int,
    val xpReward: Int,
    val hookQuestion: String,
    val overviewSummary: String,
    val storyCards: List<StoryCard>,
    val challenges: List<HistoryChallenge>,
    val sources: List<HistorianSource>
)

data class StoryCard(
    val id: String,
    val chapterLabel: String,
    val heading: String,
    val dateStamp: String,
    val narrative: String,
    val primarySourceQuote: String? = null,
    val primarySourceAuthor: String? = null,
    val globalContextNote: String
)

sealed interface HistoryChallenge {
    val id: String
    val prompt: String
    val historianExplanation: String

    data class ChronologyOrder(
        override val id: String,
        override val prompt: String,
        val eventsInCorrectOrder: List<ChronologyEventItem>,
        override val historianExplanation: String
    ) : HistoryChallenge

    data class ConceptMatch(
        override val id: String,
        override val prompt: String,
        val pairs: List<ConceptPair>,
        override val historianExplanation: String
    ) : HistoryChallenge

    data class SourceQuestion(
        override val id: String,
        override val prompt: String,
        val excerpt: String?,
        val options: List<String>,
        val correctIndex: Int,
        override val historianExplanation: String
    ) : HistoryChallenge
}

data class ChronologyEventItem(
    val id: String,
    val label: String,
    val dateHint: String
)

data class ConceptPair(
    val id: String,
    val leftLabel: String,
    val rightLabel: String
)

data class HistorianSource(
    val title: String,
    val authorOrInstitution: String,
    val note: String
)

data class TimelineMilestone(
    val id: String,
    val yearNumeric: Int, // negative for BCE
    val yearLabel: String,
    val eraId: String,
    val eraTitle: String,
    val region: String,
    val title: String,
    val summary: String,
    val parallelContext: String,
    val linkedLessonId: String
)

data class EraProgressState(
    val era: HistoricalEra,
    val isUnlocked: Boolean,
    val completedLessons: Int,
    val totalLessons: Int,
    val isMastered: Boolean,
    val unlockRequirementText: String?
)

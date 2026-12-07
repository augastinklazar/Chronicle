package com.example.data.curriculum

import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object WorldHistoryCatalog {

    val eras: List<HistoricalEra> = listOf(
        CurriculumEra1And2.era1,
        CurriculumEra1And2.era2,
        CurriculumEra3And4.era3,
        CurriculumEra3And4.era4,
        CurriculumEra5AndTimeline.era5
    )

    val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    val timelineMilestones: List<TimelineMilestone> =
        CurriculumEra5AndTimeline.timelineMilestones.sortedBy { it.yearNumeric }

    val distinctRegions: List<String> = listOf("All Regions") +
        timelineMilestones.map { it.region }.distinct().sorted()

    private val lessonsById: Map<String, HistoryLesson> = allLessons.associateBy { it.id }
    private val erasById: Map<String, HistoricalEra> = eras.associateBy { it.id }

    fun findLesson(lessonId: String): HistoryLesson? = lessonsById[lessonId]

    fun findEra(eraId: String): HistoricalEra? = erasById[eraId]

    fun findStoryCardWithLesson(cardId: String): Pair<HistoryLesson, StoryCard>? {
        for (lesson in allLessons) {
            val card = lesson.storyCards.firstOrNull { it.id == cardId }
            if (card != null) return lesson to card
        }
        return null
    }
}

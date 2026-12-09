package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object WorldHistoryCatalog : CourseCatalog {

    override val courseId: String = "world_history"
    override val title: String = "World History"
    override val subtitle: String = "Five global eras from the Neolithic dawn to the orbital century."
    override val spanLabel: String = "70,000 YEARS"

    override val eras: List<HistoricalEra> = listOf(
        CurriculumEra1And2.era1,
        CurriculumEra1And2.era2,
        CurriculumEra3And4.era3,
        CurriculumEra3And4.era4,
        CurriculumEra5AndTimeline.era5
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> =
        CurriculumEra5AndTimeline.timelineMilestones.sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.worldTracks

    override val distinctRegions: List<String> = listOf("All Regions") +
        timelineMilestones.map { it.region }.distinct().sorted()

    private val lessonsById: Map<String, HistoryLesson> = allLessons.associateBy { it.id }
    private val erasById: Map<String, HistoricalEra> = eras.associateBy { it.id }

    override fun lessonById(id: String): HistoryLesson? = lessonsById[id]

    override fun eraById(id: String): HistoricalEra? = erasById[id]

    override fun storyCardWithLesson(cardId: String): Pair<HistoryLesson, StoryCard>? {
        for (lesson in allLessons) {
            val card = lesson.storyCards.firstOrNull { it.id == cardId }
            if (card != null) return lesson to card
        }
        return null
    }

    fun findLesson(lessonId: String): HistoryLesson? = lessonById(lessonId)

    fun findEra(eraId: String): HistoricalEra? = eraById(eraId)

    fun findStoryCardWithLesson(cardId: String): Pair<HistoryLesson, StoryCard>? =
        storyCardWithLesson(cardId)
}

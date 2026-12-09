package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object IndianHistoryCatalog : CourseCatalog {

    override val courseId: String = "indian_history"
    override val title: String = "Indian History"
    override val subtitle: String = "Six subcontinental eras from Bhimbetka and Harappa to the modern Republic."
    override val spanLabel: String = "30,000+ YEARS"

    override val eras: List<HistoricalEra> = listOf(
        IndianHistoryEra1To3.era1,
        IndianHistoryEra1To3.era2,
        IndianHistoryEra1To3.era3,
        IndianHistoryEra4To6.era4,
        IndianHistoryEra4To6.era5,
        IndianHistoryEra4To6.era6
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> =
        IndianHistoryMilestones.milestones.sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.indianTracks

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
}

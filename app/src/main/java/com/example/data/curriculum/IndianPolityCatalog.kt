package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object IndianPolityCatalog : CourseCatalog {

    override val courseId: String = "indian_polity"
    override val title: String = "Indian Polity & Constitution"
    override val subtitle: String = "From the Constituent Assembly compact to Fundamental Rights, Writs, and the Basic Structure."
    override val spanLabel: String = "1946 – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        IndianPolityModules1And2.module1,
        IndianPolityModules1And2.module2
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "pol_tm_assembly_open",
            yearNumeric = 1946,
            yearLabel = "Dec 1946",
            eraId = "pol_mod1",
            eraTitle = "The Constitutional Compact",
            region = "Constituent Assembly & Parliament",
            title = "Constituent Assembly Convenes & Objectives Resolution",
            summary = "299 delegates begin nearly three years of open, consensus-based deliberation guided by Nehru's Objectives Resolution.",
            parallelContext = "Japan adopts its postwar pacifist constitution; the newly founded UN drafts the Universal Declaration of Human Rights.",
            linkedLessonId = "pol_m1_assembly"
        ),
        TimelineMilestone(
            id = "pol_tm_drafting_committee",
            yearNumeric = 1947,
            yearLabel = "Aug 1947",
            eraId = "pol_mod1",
            eraTitle = "The Constitutional Compact",
            region = "Constitutional Architecture",
            title = "Dr. B. R. Ambedkar Chairs Drafting Committee",
            summary = "Seven jurists refine Sir B. N. Rau's comparative draft into an entrenched charter marrying parliamentary democracy with judicial review.",
            parallelContext = "Partition and the integration of 565 princely states test India's territorial integrity simultaneously.",
            linkedLessonId = "pol_m1_constitutionalism"
        ),
        TimelineMilestone(
            id = "pol_tm_adoption",
            yearNumeric = 1949,
            yearLabel = "26 Nov 1949",
            eraId = "pol_mod1",
            eraTitle = "The Constitutional Compact",
            region = "Preamble & Philosophy",
            title = "Adoption of the Constitution & Preamble",
            summary = "'We, the People of India' adopt a Sovereign Democratic Republic anchored in Justice, Liberty, Equality, and Fraternity.",
            parallelContext = "West Germany adopts its Basic Law (Grundgesetz) in May 1949 with an unamendable human-dignity 'eternity clause.'",
            linkedLessonId = "pol_m1_preamble"
        ),
        TimelineMilestone(
            id = "pol_tm_republic_day",
            yearNumeric = 1950,
            yearLabel = "26–28 Jan 1950",
            eraId = "pol_mod2",
            eraTitle = "Rights, Writs & Constitutional Conscience",
            region = "Supreme Court & Writs",
            title = "Republic Begins & Supreme Court Inaugurates Art. 32",
            summary = "The Constitution enters into force with universal adult suffrage, single citizenship, and direct Supreme Court writ remedies.",
            parallelContext = "A. K. Gopalan (May 1950) and Romesh Thappar (May 1950) immediately test the boundaries of liberty and press freedom.",
            linkedLessonId = "pol_m2_writs_remedies"
        ),
        TimelineMilestone(
            id = "pol_tm_first_amendment",
            yearNumeric = 1951,
            yearLabel = "Jun 1951",
            eraId = "pol_mod2",
            eraTitle = "Rights, Writs & Constitutional Conscience",
            region = "Fundamental Rights & Courts",
            title = "Champakam Dorairajan & First Constitutional Amendment",
            summary = "Following early rights clashes, Parliament adds 'reasonable' restrictions to Art. 19(2), Art. 15(4) uplift, and the Ninth Schedule.",
            parallelContext = "India prepares for its first universal-suffrage general election of 173 million citizens (1951–52).",
            linkedLessonId = "pol_m2_equality_freedom"
        ),
        TimelineMilestone(
            id = "pol_tm_states_reorg",
            yearNumeric = 1956,
            yearLabel = "Nov 1956",
            eraId = "pol_mod1",
            eraTitle = "The Constitutional Compact",
            region = "Union, States & Citizenship",
            title = "States Reorganisation Act via Article 3",
            summary = "Using Article 3's internal map-making flexibility, Parliament reorganizes India along linguistic lines, strengthening federal unity.",
            parallelContext = "Follows the Citizenship Act of 1955 unifying national citizenship across all reorganized states.",
            linkedLessonId = "pol_m1_citizenship_union"
        ),
        TimelineMilestone(
            id = "pol_tm_berubari",
            yearNumeric = 1960,
            yearLabel = "Mar 1960",
            eraId = "pol_mod1",
            eraTitle = "The Constitutional Compact",
            region = "Federal Structure & States",
            title = "In Re Berubari Union Advisory Opinion",
            summary = "The Supreme Court holds that ceding territory abroad requires an Article 368 amendment—not simple-majority Article 3—and treats the Preamble as an interpretive key.",
            parallelContext = "Decolonization accelerates across Africa as 17 new nations draft their founding constitutions.",
            linkedLessonId = "pol_m1_citizenship_union"
        ),
        TimelineMilestone(
            id = "pol_tm_kesavananda",
            yearNumeric = 1973,
            yearLabel = "24 Apr 1973",
            eraId = "pol_mod1",
            eraTitle = "The Constitutional Compact",
            region = "Preamble & Philosophy",
            title = "Kesavananda Bharati & The Basic Structure Doctrine",
            summary = "A 13-judge bench rules the Preamble is an integral part of the Constitution and Parliament cannot alter the Constitution's Basic Structure.",
            parallelContext = "Becomes one of the most influential constitutional doctrines worldwide across Asia, Africa, and Latin America.",
            linkedLessonId = "pol_m1_preamble"
        ),
        TimelineMilestone(
            id = "pol_tm_42nd_amendment",
            yearNumeric = 1976,
            yearLabel = "Nov 1976",
            eraId = "pol_mod2",
            eraTitle = "Rights, Writs & Constitutional Conscience",
            region = "Rights & Directive Principles",
            title = "42nd Amendment: Preamble Words, Duties & Part IV Push",
            summary = "Adds 'Socialist', 'Secular', 'Integrity' and Article 51A Fundamental Duties, while attempting to place all Directives above Articles 14 and 19.",
            parallelContext = "Passed during the 1975–77 Emergency alongside the infamous ADM Jabalpur Habeas Corpus ruling.",
            linkedLessonId = "pol_m2_dpsp_tension"
        ),
        TimelineMilestone(
            id = "pol_tm_maneka_gandhi",
            yearNumeric = 1978,
            yearLabel = "25 Jan 1978",
            eraId = "pol_mod2",
            eraTitle = "Rights, Writs & Constitutional Conscience",
            region = "Supreme Court & Writs",
            title = "Maneka Gandhi & The Golden Triangle Revolution",
            summary = "Overturning Gopalan's literalism, the Court unites Articles 14, 19, and 21—demanding every liberty-limiting procedure be 'fair, just, and reasonable.'",
            parallelContext = "Coincides with the 44th Amendment (1978) making future Emergencies harder to invoke and insulating Articles 20–21.",
            linkedLessonId = "pol_m2_life_liberty"
        ),
        TimelineMilestone(
            id = "pol_tm_minerva_mills",
            yearNumeric = 1980,
            yearLabel = "31 Jul 1980",
            eraId = "pol_mod2",
            eraTitle = "Rights, Writs & Constitutional Conscience",
            region = "Rights & Directive Principles",
            title = "Minerva Mills Seals Rights–Directives Harmony",
            summary = "Strikes down the 42nd Amendment's blanket override of Fundamental Rights, locking limited amending power and Part III–IV balance into Basic Structure.",
            parallelContext = "Opens the era of Public Interest Litigation (PIL), widening courtroom access for marginalized citizens.",
            linkedLessonId = "pol_m2_dpsp_tension"
        ),
        TimelineMilestone(
            id = "pol_tm_puttaswamy",
            yearNumeric = 2017,
            yearLabel = "24 Aug 2017",
            eraId = "pol_mod2",
            eraTitle = "Rights, Writs & Constitutional Conscience",
            region = "Fundamental Rights & Courts",
            title = "Puttaswamy Affirms Privacy & Proportionality",
            summary = "A unanimous 9-judge bench anchors Privacy inside Article 21 dignity, formally buries ADM Jabalpur, and adopts the four-step Proportionality Test.",
            parallelContext = "Follows Shreya Singhal (2015) protecting digital free speech and precedes global data-protection frameworks like GDPR.",
            linkedLessonId = "pol_m2_life_liberty"
        )
    ).sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.polityTracks

    override val distinctRegions: List<String> = listOf("All Tracks") +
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

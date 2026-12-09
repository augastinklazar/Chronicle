package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object ComparativePolityCatalog : CourseCatalog {

    override val courseId: String = "comparative_political_systems"
    override val title: String = "Comparative Political Systems"
    override val subtitle: String = "States, Polyarchy, Majoritarian vs. Consensus Democracies, Executives, Electoral Math & Veto Players."
    override val spanLabel: String = "1648 – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        ComparativePolityModules1And2.module1,
        ComparativePolityModules1And2.module2
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "comp_tm_westphalia",
            yearNumeric = 1648,
            yearLabel = "Oct 1648",
            eraId = "comp_mod1",
            eraTitle = "States, Democracies & How Regimes Work",
            region = "States & Legitimacy",
            title = "Peace of Westphalia & Territorial Sovereignty",
            summary = "Ends Europe's Thirty Years' War by anchoring political authority in bounded territorial states—laying the legal bedrock for Max Weber's modern state model.",
            parallelContext = "Charles Tilly shows early modern European fiscal-military wars simultaneously forge permanent tax bureaus and standing administrations.",
            linkedLessonId = "comp_m1_state_legitimacy"
        ),
        TimelineMilestone(
            id = "comp_tm_us_1787",
            yearNumeric = 1787,
            yearLabel = "Sep 1787",
            eraId = "comp_mod2",
            eraTitle = "Presidentialism, Parliamentarism & Voting Systems",
            region = "Presidential & Parliamentary",
            title = "US Constitution Pioneers Modern Presidentialism",
            summary = "Separates executive and legislative elections and fixed terms—creating institutional checks and balances alongside latent dual-legitimacy tensions.",
            parallelContext = "James Madison's Federalist No. 51 defends 'ambition counteracting ambition' across multiple institutional veto players.",
            linkedLessonId = "comp_m2_presidential_parliamentary"
        ),
        TimelineMilestone(
            id = "comp_tm_uk_1832",
            yearNumeric = 1832,
            yearLabel = "Jun 1832",
            eraId = "comp_mod1",
            eraTitle = "States, Democracies & How Regimes Work",
            region = "Regime Architecture",
            title = "UK Great Reform Act & Westminster Evolution",
            summary = "Abolishes 'rotten boroughs' and begins Britain's gradual transition from a competitive oligarchy toward mass-suffrage Westminster parliamentary democracy.",
            parallelContext = "Exemplifies Robert Dahl's historical path where parliamentary contestation matures prior to full adult inclusion.",
            linkedLessonId = "comp_m1_polyarchy_dahl"
        ),
        TimelineMilestone(
            id = "comp_tm_weimar_1919",
            yearNumeric = 1919,
            yearLabel = "Aug 1919",
            eraId = "comp_mod2",
            eraTitle = "Presidentialism, Parliamentarism & Voting Systems",
            region = "Electoral Engineering",
            title = "Weimar Pure PR & Weber's State Lecture",
            summary = "Germany's Weimar Constitution adopts ultra-pure PR without a high entry threshold—demonstrating fragmentation risks—the same year Max Weber defines the state in Munich.",
            parallelContext = "Weimar's fractured multi-party cabinets directly inspire postwar Germany's 5% threshold and constructive vote of no confidence.",
            linkedLessonId = "comp_m2_proportional_mixed"
        ),
        TimelineMilestone(
            id = "comp_tm_germany_1949",
            yearNumeric = 1949,
            yearLabel = "May 1949",
            eraId = "comp_mod2",
            eraTitle = "Presidentialism, Parliamentarism & Voting Systems",
            region = "Electoral Engineering",
            title = "German Basic Law: MMP & Constructive No-Confidence",
            summary = "Pairs a two-vote Mixed-Member Proportional ballot and 5% threshold with Article 67's constructive vote of no confidence, stabilizing postwar European governance.",
            parallelContext = "Two years later, Maurice Duverger publishes Political Parties (1951), codifying Duverger's Law for single-member plurality districts.",
            linkedLessonId = "comp_m2_proportional_mixed"
        ),
        TimelineMilestone(
            id = "comp_tm_france_1958",
            yearNumeric = 1958,
            yearLabel = "Oct 1958",
            eraId = "comp_mod2",
            eraTitle = "Presidentialism, Parliamentarism & Voting Systems",
            region = "Presidential & Parliamentary",
            title = "French Fifth Republic & Semi-Presidentialism",
            summary = "Charles de Gaulle combines a strong directly elected President with a Parliament-responsible Prime Minister—creating the dual-executive template later tested in cohabitation.",
            parallelContext = "One year later, Switzerland formalizes its four-party 'magic formula' Federal Council, anchoring consensus democracy.",
            linkedLessonId = "comp_m2_presidential_parliamentary"
        ),
        TimelineMilestone(
            id = "comp_tm_dahl_1971",
            yearNumeric = 1971,
            yearLabel = "1971",
            eraId = "comp_mod1",
            eraTitle = "States, Democracies & How Regimes Work",
            region = "Regime Architecture",
            title = "Robert Dahl Publishes Polyarchy",
            summary = "Establishes the gold-standard empirical benchmark for democracy—combining public contestation, inclusive participation, free media, and associational autonomy.",
            parallelContext = "Followed by William Riker's coalition math (1962) and Charles Tilly's fiscal-military state synthesis (1975).",
            linkedLessonId = "comp_m1_polyarchy_dahl"
        ),
        TimelineMilestone(
            id = "comp_tm_linz_1990",
            yearNumeric = 1990,
            yearLabel = "1990",
            eraId = "comp_mod2",
            eraTitle = "Presidentialism, Parliamentarism & Voting Systems",
            region = "Voting & Party Systems",
            title = "Juan Linz's Perils of Presidentialism & Post-Cold War Hybrids",
            summary = "Linz's landmark essay sparks global constitutional debates during third-wave transitions, as New Zealand prepares its 1996 shift from FPTP to MMP.",
            parallelContext = "Sets the stage for Levitsky & Way's study of post-Cold War competitive authoritarianism and Fareed Zakaria's 1997 illiberal democracy thesis.",
            linkedLessonId = "comp_m2_fptp_duverger"
        ),
        TimelineMilestone(
            id = "comp_tm_lijphart_1999",
            yearNumeric = 1999,
            yearLabel = "1999 – 2002",
            eraId = "comp_mod1",
            eraTitle = "States, Democracies & How Regimes Work",
            region = "Coalitions & Veto Players",
            title = "Lijphart's Patterns of Democracy & Tsebelis's Veto Players",
            summary = "Arend Lijphart maps 36 democracies across Majoritarian and Consensus axes (1999), followed by George Tsebelis unifying regime analysis through Veto Player Theory (2002).",
            parallelContext = "Bueno de Mesquita's Selectorate Theory (2003) and Levitsky & Way (2010) complete the modern comparative toolkit.",
            linkedLessonId = "comp_m1_majoritarian_consensus"
        )
    ).sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.comparativePolityTracks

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

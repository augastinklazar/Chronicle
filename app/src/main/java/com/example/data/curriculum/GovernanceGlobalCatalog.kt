package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object GovernanceGlobalCatalog : CourseCatalog {

    override val courseId: String = "governance_global_order"
    override val title: String = "Governance & Global Institutions"
    override val subtitle: String = "State Capacity, Public Policy Cycles, Independent Regulators, Digital Public Infrastructure, Budgets, Anti-Corruption & Civic Voice."
    override val spanLabel: String = "1854 – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        GovernanceGlobalModules1And2.module1,
        GovernanceGlobalModules1And2.module2
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "gov_tm_northcote_1854",
            yearNumeric = 1854,
            yearLabel = "Feb 1854",
            eraId = "gov_mod1",
            eraTitle = "State Capacity & Policy",
            region = "State Capacity & Bureaucracy",
            title = "Northcote–Trevelyan Civil Service Reform Report",
            summary = "Pioneers open competitive exams and permanent professional civil service recruitment—replacing aristocratic patronage with merit-based administrative state capacity.",
            parallelContext = "Directly shapes India's modern UPSC merit bureaucracy and Max Weber's rational-legal state administration model.",
            linkedLessonId = "gov_m1_state_capacity"
        ),
        TimelineMilestone(
            id = "gov_tm_acworth_1921",
            yearNumeric = 1921,
            yearLabel = "1921",
            eraId = "gov_mod2",
            eraTitle = "Budgets & Accountability",
            region = "Public Finance & Budgets",
            title = "Acworth Committee & Modern Public Budget Reform",
            summary = "Separates commercial railway finances from general revenue accounts to sharpen parliamentary oversight, capital depreciation accounting, and transparent public budgeting.",
            parallelContext = "Establishes lasting fiscal-accountability norms later complemented by India's 2003 FRBM Act and 2017 unified multimodal budget.",
            linkedLessonId = "gov_m2_follow_the_budget"
        ),
        TimelineMilestone(
            id = "gov_tm_cpib_1952",
            yearNumeric = 1952,
            yearLabel = "Oct 1952",
            eraId = "gov_mod2",
            eraTitle = "Budgets & Accountability",
            region = "Anti-Corruption & Oversight",
            title = "Singapore Founds the Corrupt Practices Investigation Bureau (CPIB)",
            summary = "Establishes an independent anti-corruption watchdog reporting outside police control—laying the institutional groundwork for Singapore's rapid transformation into a clean administrative hub.",
            parallelContext = "Pairs with the 1946 US Administrative Procedure Act's notice-and-comment transparency revolution.",
            linkedLessonId = "gov_m2_corruption_transparency"
        ),
        TimelineMilestone(
            id = "gov_tm_hirschman_1970",
            yearNumeric = 1970,
            yearLabel = "1970",
            eraId = "gov_mod2",
            eraTitle = "Budgets & Accountability",
            region = "Social Audits & Citizen Voice",
            title = "Albert Hirschman Publishes Exit, Voice, and Loyalty",
            summary = "Articulates how economic 'Exit' and political 'Voice' repair failing institutions—revealing why public services deteriorate when elites exit instead of strengthening civic voice.",
            parallelContext = "Followed one year later by George Stigler's 1971 Nobel-winning diagnosis of 'regulatory capture.'",
            linkedLessonId = "gov_m2_social_audits_citizens"
        ),
        TimelineMilestone(
            id = "gov_tm_icac_1974",
            yearNumeric = 1974,
            yearLabel = "Feb 1974",
            eraId = "gov_mod2",
            eraTitle = "Budgets & Accountability",
            region = "Anti-Corruption & Oversight",
            title = "Hong Kong Launches the Independent Commission Against Corruption (ICAC)",
            summary = "Breaks entrenched syndicate bribery through a celebrated three-pronged strategy uniting fearless independent investigation, systemic workflow prevention, and public civic education.",
            parallelContext = "Inspires Robert Klitgaard's C = M + D − A formula (1988) and anti-corruption watchdogs across Asia and Africa.",
            linkedLessonId = "gov_m2_corruption_transparency"
        ),
        TimelineMilestone(
            id = "gov_tm_mkss_1994",
            yearNumeric = 1994,
            yearLabel = "Dec 1994",
            eraId = "gov_mod2",
            eraTitle = "Budgets & Accountability",
            region = "Social Audits & Citizen Voice",
            title = "Rajasthan's MKSS Pioneers Public Jan Sunwai Social Audits",
            summary = "Rural workers read official public-works muster rolls and bills aloud in open village hearings—exposing ghost payrolls and catalyzing India's 2005 RTI Act and MGNREGA audits.",
            parallelContext = "One year after Robert Putnam publishes Making Democracy Work (1993) proving how civic social capital improves governance.",
            linkedLessonId = "gov_m2_social_audits_citizens"
        ),
        TimelineMilestone(
            id = "gov_tm_xroad_2001",
            yearNumeric = 2001,
            yearLabel = "Dec 2001",
            eraId = "gov_mod1",
            eraTitle = "State Capacity & Policy",
            region = "Digital Public Infrastructure",
            title = "Estonia Launches X-Road Interoperable Data Exchange",
            summary = "Pioneers decentralized, cryptographically logged digital public infrastructure—letting citizens access 99% of public services online while auditing every official who accesses their file.",
            parallelContext = "Sets the global privacy-by-design benchmark for modern e-governance alongside India Stack's open APIs.",
            linkedLessonId = "gov_m1_digital_public_infra"
        ),
        TimelineMilestone(
            id = "gov_tm_frbm_2003",
            yearNumeric = 2003,
            yearLabel = "Aug 2003",
            eraId = "gov_mod2",
            eraTitle = "Budgets & Accountability",
            region = "Public Finance & Budgets",
            title = "India Enacts the Fiscal Responsibility and Budget Management (FRBM) Act",
            summary = "Introduces statutory fiscal-deficit ceilings, medium-term macro statements, and transparent crisis escape clauses to anchor inter-generational fiscal equity.",
            parallelContext = "Part of a global wave of statutory fiscal rules alongside the EU's Stability Pact and the UK's Office for Budget Responsibility.",
            linkedLessonId = "gov_m2_follow_the_budget"
        ),
        TimelineMilestone(
            id = "gov_tm_upi_2016",
            yearNumeric = 2016,
            yearLabel = "Apr 2016",
            eraId = "gov_mod1",
            eraTitle = "State Capacity & Policy",
            region = "Digital Public Infrastructure",
            title = "India Launches UPI & Open-Protocol Digital Public Infrastructure",
            summary = "Deploys real-time, interoperable, zero-friction public payment rails at billion-person scale—slashing transaction friction while highlighting the vital need for offline inclusion safeguards.",
            parallelContext = "Three years before Banerjee, Duflo, and Kremer win the 2019 Nobel Prize for evidence-based RCT policy evaluation.",
            linkedLessonId = "gov_m1_digital_public_infra"
        )
    ).sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.governanceGlobalTracks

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

package com.example.data.curriculum

import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.MainTopic
import com.example.model.StoryCard
import com.example.model.SubtopicCourse

object CourseRegistry {

    const val COURSE_WORLD_HISTORY = "world_history"
    const val COURSE_INDIAN_HISTORY = "indian_history"
    const val COURSE_INDIAN_POLITY = "indian_polity"
    const val COURSE_COMPARATIVE_POLITY = "comparative_political_systems"
    const val COURSE_CONSTITUTIONAL_THEORY = "constitutional_theory"
    const val COURSE_GOVERNANCE_GLOBAL = "governance_global_order"
    const val COURSE_LOGIC_EPISTEMOLOGY = "logic_epistemology"
    const val COURSE_ETHICS_MORAL = "ethics_moral_philosophy"
    const val COURSE_METAPHYSICS_MIND = "metaphysics_mind"
    const val COURSE_GLOBAL_PHILOSOPHY = "global_philosophy"

    val mainTopics: List<MainTopic> = listOf(
        MainTopic(
            id = "history",
            title = "History",
            subtitle = "Civilizations, trade webs, primary sources & historiographical debates.",
            iconKey = "history",
            isAvailable = true,
            subtopics = listOf(
                SubtopicCourse(
                    id = COURSE_WORLD_HISTORY,
                    mainTopicId = "history",
                    title = "World History",
                    subtitle = "5 Global Eras · Neolithic Dawn to the Orbital Century",
                    eraCount = WorldHistoryCatalog.eras.size,
                    lessonCount = WorldHistoryCatalog.allLessons.size,
                    packAssetPath = "packs/core_pack_v2.json",
                    isAvailable = true,
                    accentHex = 0xFF0B57D0
                ),
                SubtopicCourse(
                    id = COURSE_INDIAN_HISTORY,
                    mainTopicId = "history",
                    title = "Indian History",
                    subtitle = "6 Subcontinental Eras · Bhimbetka & Harappa to Digital India",
                    eraCount = IndianHistoryCatalog.eras.size,
                    lessonCount = IndianHistoryCatalog.allLessons.size,
                    packAssetPath = "packs/indian_history_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFFB06000
                )
            )
        ),
        MainTopic(
            id = "polity",
            title = "Polity",
            subtitle = "Constitutions, power checks, courts, federalism & how democracies actually work.",
            iconKey = "polity",
            isAvailable = true,
            subtopics = listOf(
                SubtopicCourse(
                    id = COURSE_INDIAN_POLITY,
                    mainTopicId = "polity",
                    title = "Indian Polity & Constitution",
                    subtitle = "Founding Compact to Basic Structure · Rights, Parliament, Courts & Federalism",
                    eraCount = IndianPolityCatalog.eras.size,
                    lessonCount = IndianPolityCatalog.allLessons.size,
                    packAssetPath = "packs/indian_polity_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFF4F46E5
                ),
                SubtopicCourse(
                    id = COURSE_COMPARATIVE_POLITY,
                    mainTopicId = "polity",
                    title = "Comparative Political Systems",
                    subtitle = "States, Polyarchy, Majoritarian vs. Consensus & Electoral Math",
                    eraCount = ComparativePolityCatalog.eras.size,
                    lessonCount = ComparativePolityCatalog.allLessons.size,
                    packAssetPath = "packs/comparative_polity_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFF0284C7
                ),
                SubtopicCourse(
                    id = COURSE_CONSTITUTIONAL_THEORY,
                    mainTopicId = "polity",
                    title = "Constitutionalism & Rule of Law",
                    subtitle = "Limited Government, Social Contract, Originalism, Proportionality & Rights",
                    eraCount = ConstitutionalTheoryCatalog.eras.size,
                    lessonCount = ConstitutionalTheoryCatalog.allLessons.size,
                    packAssetPath = "packs/constitutional_theory_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFF9F1239
                ),
                SubtopicCourse(
                    id = COURSE_GOVERNANCE_GLOBAL,
                    mainTopicId = "polity",
                    title = "Governance & Global Institutions",
                    subtitle = "State Capacity, Budgets, UN Charter, Global Courts, Climate & AI Order",
                    eraCount = GovernanceGlobalCatalog.eras.size,
                    lessonCount = GovernanceGlobalCatalog.allLessons.size,
                    packAssetPath = "packs/governance_global_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFF0F766E
                )
            )
        ),
        MainTopic(
            id = "philosophy",
            title = "Philosophy",
            subtitle = "Logic, knowledge, ethics, mind & the great philosophical traditions of the world.",
            iconKey = "philosophy",
            isAvailable = true,
            subtopics = listOf(
                SubtopicCourse(
                    id = COURSE_LOGIC_EPISTEMOLOGY,
                    mainTopicId = "philosophy",
                    title = "Logic, Reason & Epistemology",
                    subtitle = "Validity, Gettier, Popper, Kuhn, Indian Pramāṇas, Bayes, Language & AI",
                    eraCount = LogicEpistemologyCatalog.eras.size,
                    lessonCount = LogicEpistemologyCatalog.allLessons.size,
                    packAssetPath = "packs/logic_epistemology_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFF6D28D9
                ),
                SubtopicCourse(
                    id = COURSE_ETHICS_MORAL,
                    mainTopicId = "philosophy",
                    title = "Ethics & Moral Philosophy",
                    subtitle = "Virtue, Duty, Utility, Metaethics, Global Traditions, Bioethics, Climate & AI",
                    eraCount = EthicsMoralCatalog.eras.size,
                    lessonCount = EthicsMoralCatalog.allLessons.size,
                    packAssetPath = "packs/ethics_moral_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFF9A5B13
                ),
                SubtopicCourse(
                    id = COURSE_METAPHYSICS_MIND,
                    mainTopicId = "philosophy",
                    title = "Metaphysics, Mind & Reality",
                    subtitle = "Ontology, Identity, Time, Consciousness, Free Will, Phenomenology & Meaning",
                    eraCount = MetaphysicsMindCatalog.eras.size,
                    lessonCount = MetaphysicsMindCatalog.allLessons.size,
                    packAssetPath = "packs/metaphysics_mind_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFF0E7490
                ),
                SubtopicCourse(
                    id = COURSE_GLOBAL_PHILOSOPHY,
                    mainTopicId = "philosophy",
                    title = "Global Philosophical Traditions",
                    subtitle = "Indian Darśanas, East Asian Thought, Islamic Falsafa, African, Latin American & Indigenous",
                    eraCount = GlobalPhilosophyCatalog.eras.size,
                    lessonCount = GlobalPhilosophyCatalog.allLessons.size,
                    packAssetPath = "packs/global_philosophy_pack_v1.json",
                    isAvailable = true,
                    accentHex = 0xFF047857
                )
            )
        ),
        MainTopic(
            id = "economics",
            title = "Economics & Geopolitics",
            subtitle = "How money, trade corridors, central banks & strategic alliances move nations.",
            iconKey = "economics",
            isAvailable = false,
            subtopics = listOf(
                SubtopicCourse(
                    id = "global_macroeconomics",
                    mainTopicId = "economics",
                    title = "Global Macroeconomics",
                    subtitle = "Gold Standards, Central Banks, Trade & Inflation",
                    eraCount = 4,
                    lessonCount = 20,
                    packAssetPath = "",
                    isAvailable = false,
                    accentHex = 0xFF9C4654
                ),
                SubtopicCourse(
                    id = "modern_geopolitics",
                    mainTopicId = "economics",
                    title = "Modern Geopolitics",
                    subtitle = "Chokepoints, Energy Corridors & Multipolar Order",
                    eraCount = 4,
                    lessonCount = 20,
                    packAssetPath = "",
                    isAvailable = false,
                    accentHex = 0xFF2D4573
                )
            )
        ),
        MainTopic(
            id = "science",
            title = "Science & Discovery",
            subtitle = "From ancient astronomy and decimal zero to quantum physics and molecular biology.",
            iconKey = "science",
            isAvailable = false,
            subtopics = listOf(
                SubtopicCourse(
                    id = "history_of_science",
                    mainTopicId = "science",
                    title = "History of Science",
                    subtitle = "Experiments, Paradigms & Paradigm Shifts",
                    eraCount = 5,
                    lessonCount = 25,
                    packAssetPath = "",
                    isAvailable = false,
                    accentHex = 0xFF245C50
                ),
                SubtopicCourse(
                    id = "space_computing",
                    mainTopicId = "science",
                    title = "Space & Computing",
                    subtitle = "From Mechanical Looms & Rockets to Neural Networks",
                    eraCount = 4,
                    lessonCount = 20,
                    packAssetPath = "",
                    isAvailable = false,
                    accentHex = 0xFF2B4C59
                )
            )
        )
    )

    val allCatalogs: List<CourseCatalog> = listOf(
        WorldHistoryCatalog,
        IndianHistoryCatalog,
        IndianPolityCatalog,
        ComparativePolityCatalog,
        ConstitutionalTheoryCatalog,
        GovernanceGlobalCatalog,
        LogicEpistemologyCatalog,
        EthicsMoralCatalog,
        MetaphysicsMindCatalog,
        GlobalPhilosophyCatalog
    )

    val liveCourses: List<SubtopicCourse> = mainTopics
        .flatMap { it.subtopics }
        .filter { it.isAvailable }

    private val catalogsById: Map<String, CourseCatalog> =
        allCatalogs.associateBy { it.courseId }

    fun catalogById(courseId: String): CourseCatalog =
        catalogsById[courseId] ?: WorldHistoryCatalog

    fun subtopicById(courseId: String): SubtopicCourse? =
        mainTopics.flatMap { it.subtopics }.firstOrNull { it.id == courseId }

    fun findLesson(lessonId: String): HistoryLesson? {
        for (catalog in allCatalogs) {
            catalog.lessonById(lessonId)?.let { return it }
        }
        return null
    }

    fun findEra(eraId: String): HistoricalEra? {
        for (catalog in allCatalogs) {
            catalog.eraById(eraId)?.let { return it }
        }
        return null
    }

    fun findStoryCardWithLesson(cardId: String): Pair<HistoryLesson, StoryCard>? {
        for (catalog in allCatalogs) {
            catalog.storyCardWithLesson(cardId)?.let { return it }
        }
        return null
    }

    fun catalogForLesson(lessonId: String): CourseCatalog =
        allCatalogs.firstOrNull { it.lessonById(lessonId) != null } ?: WorldHistoryCatalog

    fun catalogForEra(eraId: String): CourseCatalog =
        allCatalogs.firstOrNull { it.eraById(eraId) != null } ?: WorldHistoryCatalog

    fun courseIdForLesson(lessonId: String): String =
        catalogForLesson(lessonId).courseId

    fun courseIdForEra(eraId: String): String =
        catalogForEra(eraId).courseId
}

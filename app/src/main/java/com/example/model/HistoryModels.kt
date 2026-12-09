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

enum class MasteryTier(
    val level: Int,
    val title: String,
    val identity: String,
    val focusSummary: String
) {
    ORIENTATION(1, "Tier 1 · Orientation", "The Explorer", "Anchor dates, human stories & Bridge to Today"),
    CAUSALITY(2, "Tier 2 · Causality", "The Apprentice", "Causal Domino chains & constraint dilemmas"),
    SYNCHRONICITY(3, "Tier 3 · Synchronicity", "The Systems Thinker", "Parallel civilizations & global trade webs"),
    FORENSICS(4, "Tier 4 · Forensics", "The Analyst", "Primary-source dissection & Rashomon viewpoints"),
    HISTORIOGRAPHY(5, "Tier 5 · Historiography", "The Historian", "Socratic Thesis Defense & competing schools");

    companion object {
        fun fromLevel(level: Int): MasteryTier =
            entries.firstOrNull { it.level == level } ?: ORIENTATION
    }
}

enum class ForensicTagType(val label: String, val hint: String) {
    AUTHOR_BIAS("Author Bias", "Loaded framing or self-serving claim by the writer"),
    TARGET_AUDIENCE("Target Audience", "Who the author is explicitly trying to persuade"),
    ECONOMIC_MOTIVE("Economic Motive", "Material, trade, tax, or resource incentive"),
    FACTUAL_CLAIM("Factual Claim", "Concrete date, measurement, or verifiable observation")
}

data class ForensicPhrase(
    val id: String,
    val phrase: String,
    val correctTag: ForensicTagType,
    val explanation: String
)

data class ForensicSourceLabData(
    val id: String,
    val documentTitle: String,
    val documentOrigin: String,
    val fullExcerpt: String,
    val phrases: List<ForensicPhrase>,
    val historianTakeaway: String
)

enum class CausalRole(val label: String) {
    PRECONDITION("Structural Precondition"),
    TRIGGER("Immediate Trigger"),
    RIPPLE("Long-Term Ripple")
}

data class CausalDominoCard(
    val id: String,
    val title: String,
    val role: CausalRole,
    val explanation: String
)

data class CausalDominoData(
    val id: String,
    val catalystTitle: String,
    val catalystDate: String,
    val orderedChain: List<CausalDominoCard>,
    val socraticSynthesis: String
)

data class DilemmaOption(
    val id: String,
    val label: String,
    val tradeOffSummary: String,
    val consequence: String,
    val matchedHistoricalChoice: Boolean
)

data class ConstraintDilemmaData(
    val id: String,
    val roleTitle: String,
    val setting: String,
    val scenario: String,
    val constraints: List<String>,
    val options: List<DilemmaOption>,
    val historicalOutcome: String
)

data class RashomonAccount(
    val id: String,
    val speakerRole: String,
    val vantagePoint: String,
    val accountText: String
)

data class RashomonBriefingData(
    val id: String,
    val eventTitle: String,
    val dateLabel: String,
    val accounts: List<RashomonAccount>,
    val factualConsensus: String,
    val valueDivergencePrompt: String,
    val divergenceOptions: List<String>,
    val correctDivergenceIndex: Int,
    val historianSynthesis: String
)

data class ThesisArgumentPiece(
    val id: String,
    val slot: String, // "CLAIM", "EVIDENCE", "REBUTTAL"
    val label: String,
    val rigorPoints: Int,
    val feedback: String,
    val linkedLessonId: String? = null
)

data class SocraticThesisData(
    val eraId: String,
    val debatePrompt: String,
    val schoolsContext: String,
    val claims: List<ThesisArgumentPiece>,
    val evidenceOptions: List<ThesisArgumentPiece>,
    val rebuttalOptions: List<ThesisArgumentPiece>
)

data class LivingLegacyBridge(
    val headline: String,
    val modernConnection: String,
    val everydayExample: String
)

data class LessonEnrichment(
    val lessonId: String,
    val masteryTier: Int,
    val themeTags: List<String>,
    val yearStart: Int,
    val yearEnd: Int,
    val modernBridge: LivingLegacyBridge,
    val audioBriefingScript: String,
    val causalDomino: CausalDominoData? = null,
    val forensicLab: ForensicSourceLabData? = null,
    val dilemma: ConstraintDilemmaData? = null,
    val rashomon: RashomonBriefingData? = null,
    val codexConceptTitle: String,
    val codexConceptSummary: String
)

data class GlobalTimeSlice(
    val id: String,
    val yearNumeric: Int,
    val yearLabel: String,
    val sliceTitle: String,
    val populationCenters: String,
    val dominantTechnologies: String,
    val activeTradeCorridors: String,
    val trackEvents: Map<String, String> // RegionTrackId -> short summary
)

data class MainTopic(
    val id: String,
    val title: String,
    val subtitle: String,
    val iconKey: String,
    val isAvailable: Boolean,
    val subtopics: List<SubtopicCourse>
)

data class SubtopicCourse(
    val id: String,
    val mainTopicId: String,
    val title: String,
    val subtitle: String,
    val eraCount: Int,
    val lessonCount: Int,
    val packAssetPath: String,
    val isAvailable: Boolean,
    val accentHex: Long
)

interface CourseCatalog {
    val courseId: String
    val title: String
    val subtitle: String
    val spanLabel: String
    val eras: List<HistoricalEra>
    val allLessons: List<HistoryLesson>
    val timelineMilestones: List<TimelineMilestone>
    val regionTracks: List<ChronoRegionTrack>
    val distinctRegions: List<String>
    fun lessonById(id: String): HistoryLesson?
    fun eraById(id: String): HistoricalEra?
    fun storyCardWithLesson(cardId: String): Pair<HistoryLesson, StoryCard>?
}

data class ChronoRegionTrack(
    val id: String,
    val shortLabel: String,
    val regions: Set<String>
) {
    companion object {
        val MEDITERRANEAN_EUROPE = ChronoRegionTrack(
            id = "med_europe",
            shortLabel = "Med & Europe",
            regions = setOf(
                "Mediterranean",
                "Mediterranean & Europe",
                "Europe & East Asia",
                "Atlantic World",
                "Europe, Asia & Global"
            )
        )
        val ASIA_MIDDLE_EAST = ChronoRegionTrack(
            id = "asia_mena",
            shortLabel = "Asia & West Asia",
            regions = setOf(
                "Mesopotamia",
                "South Asia",
                "East Asia",
                "East & Central Asia",
                "West Asia & North Africa",
                "East & Southeast Asia",
                "Asia & Africa",
                "Eurasian Steppe"
            )
        )
        val AFRICA_AMERICAS_GLOBAL = ChronoRegionTrack(
            id = "africa_americas",
            shortLabel = "Africa, Americas & Global",
            regions = setOf(
                "East Africa & Fertile Crescent",
                "Northeast Africa",
                "West Africa",
                "The Americas",
                "Mesoamerica",
                "Global / Atlantic & Pacific",
                "Global / Britain to Japan",
                "Global",
                "Global & Orbital"
            )
        )

        val worldTracks: List<ChronoRegionTrack> = listOf(
            MEDITERRANEAN_EUROPE,
            ASIA_MIDDLE_EAST,
            AFRICA_AMERICAS_GLOBAL
        )

        // Preserves backwards compatibility with existing references to ChronoRegionTrack.entries
        val entries: List<ChronoRegionTrack> = worldTracks

        val IND_INDO_GANGETIC = ChronoRegionTrack(
            id = "ind_indo_gangetic",
            shortLabel = "Indo-Gangetic & NW",
            regions = setOf(
                "Indus & Northwest",
                "Indo-Gangetic Plains",
                "Magadha & Ganga Basin",
                "Delhi & North India",
                "Punjab & Northwest",
                "Pan-Indian / New Delhi"
            )
        )
        val IND_DECCAN_SOUTH = ChronoRegionTrack(
            id = "ind_deccan_south",
            shortLabel = "Deccan & South",
            regions = setOf(
                "Central India & Deccan",
                "Deccan Plateau",
                "Tamilakam & Peninsular South",
                "Deccan & Karnataka",
                "Western Deccan & Maharashtra",
                "South India & Mysore"
            )
        )
        val IND_EAST_OCEAN = ChronoRegionTrack(
            id = "ind_east_ocean",
            shortLabel = "East, NE & Ocean",
            regions = setOf(
                "Bengal & Bihar",
                "Kalinga & Odisha",
                "Assam & Northeast",
                "Indian Ocean & Maritime",
                "Bengal, East & Maritime"
            )
        )

        val indianTracks: List<ChronoRegionTrack> = listOf(
            IND_INDO_GANGETIC,
            IND_DECCAN_SOUTH,
            IND_EAST_OCEAN
        )

        val POL_CONSTITUENT = ChronoRegionTrack(
            id = "pol_constituent",
            shortLabel = "Founding & Parliament",
            regions = setOf(
                "Constituent Assembly & Parliament",
                "Constitutional Architecture",
                "Preamble & Philosophy"
            )
        )
        val POL_JUDICIARY = ChronoRegionTrack(
            id = "pol_judiciary",
            shortLabel = "Courts & Rights",
            regions = setOf(
                "Fundamental Rights & Courts",
                "Supreme Court & Writs",
                "Rights & Directive Principles"
            )
        )
        val POL_FEDERALISM = ChronoRegionTrack(
            id = "pol_federalism",
            shortLabel = "Union & Federalism",
            regions = setOf(
                "Union, States & Citizenship",
                "Federal Structure & States"
            )
        )

        val polityTracks: List<ChronoRegionTrack> = listOf(
            POL_CONSTITUENT,
            POL_JUDICIARY,
            POL_FEDERALISM
        )

        val COMP_REGIMES = ChronoRegionTrack(
            id = "comp_regimes",
            shortLabel = "States & Regimes",
            regions = setOf(
                "States & Legitimacy",
                "Regime Architecture",
                "Hybrid & Autocratic Regimes"
            )
        )
        val COMP_EXECUTIVES = ChronoRegionTrack(
            id = "comp_executives",
            shortLabel = "Executives & Power",
            regions = setOf(
                "Presidential & Parliamentary",
                "Coalitions & Veto Players"
            )
        )
        val COMP_ELECTORAL = ChronoRegionTrack(
            id = "comp_electoral",
            shortLabel = "Electoral Systems",
            regions = setOf(
                "Electoral Engineering",
                "Voting & Party Systems"
            )
        )

        val comparativePolityTracks: List<ChronoRegionTrack> = listOf(
            COMP_REGIMES,
            COMP_EXECUTIVES,
            COMP_ELECTORAL
        )

        val CTH_RESTRAINT = ChronoRegionTrack(
            id = "cth_restraint",
            shortLabel = "Rule of Law & Checks",
            regions = setOf(
                "Rule of Law & Legality",
                "Social Contract & Restraint",
                "Separation & Entrenchment"
            )
        )
        val CTH_INTERPRETATION = ChronoRegionTrack(
            id = "cth_interpretation",
            shortLabel = "Interpretation & Courts",
            regions = setOf(
                "Constitutional Interpretation",
                "Proportionality & Balancing"
            )
        )
        val CTH_RIGHTS = ChronoRegionTrack(
            id = "cth_rights",
            shortLabel = "Rights & Jurisprudence",
            regions = setOf(
                "Rights & Liberty Theory",
                "Positivism & Natural Law"
            )
        )

        val constitutionalTheoryTracks: List<ChronoRegionTrack> = listOf(
            CTH_RESTRAINT,
            CTH_INTERPRETATION,
            CTH_RIGHTS
        )

        val GOV_CAPACITY = ChronoRegionTrack(
            id = "gov_capacity",
            shortLabel = "State Capacity & DPI",
            regions = setOf(
                "State Capacity & Bureaucracy",
                "Policy Design & Regulation",
                "Digital Public Infrastructure"
            )
        )
        val GOV_FINANCE = ChronoRegionTrack(
            id = "gov_finance",
            shortLabel = "Budgets & Integrity",
            regions = setOf(
                "Public Finance & Budgets",
                "Anti-Corruption & Oversight"
            )
        )
        val GOV_CIVIC = ChronoRegionTrack(
            id = "gov_civic",
            shortLabel = "Civic Voice & Global",
            regions = setOf(
                "Social Audits & Citizen Voice",
                "Civil Society & Fourth Estate",
                "Global Order & Institutions"
            )
        )

        val governanceGlobalTracks: List<ChronoRegionTrack> = listOf(
            GOV_CAPACITY,
            GOV_FINANCE,
            GOV_CIVIC
        )

        val PHIL_LE_LOGIC = ChronoRegionTrack(
            id = "phil_le_logic",
            shortLabel = "Logic & Reason",
            regions = setOf(
                "Formal & Deductive Logic",
                "Induction & Informal Reasoning",
                "Argumentation & Method"
            )
        )
        val PHIL_LE_KNOWLEDGE = ChronoRegionTrack(
            id = "phil_le_knowledge",
            shortLabel = "Knowledge & Doubt",
            regions = setOf(
                "Epistemology & Justification",
                "Skepticism & Rationalism",
                "Empiricism & Synthesis"
            )
        )
        val PHIL_LE_GLOBAL = ChronoRegionTrack(
            id = "phil_le_global",
            shortLabel = "Science, Pramāṇa & AI",
            regions = setOf(
                "Philosophy of Science",
                "Indian & Global Epistemology",
                "Social & AI Epistemology"
            )
        )

        val logicEpistemologyTracks: List<ChronoRegionTrack> = listOf(
            PHIL_LE_LOGIC,
            PHIL_LE_KNOWLEDGE,
            PHIL_LE_GLOBAL
        )

        val PHIL_ETH_NORMATIVE = ChronoRegionTrack(
            id = "phil_eth_normative",
            shortLabel = "Normative Theories",
            regions = setOf(
                "Virtue & Character",
                "Duty & Contractualism",
                "Consequentialism & Care"
            )
        )
        val PHIL_ETH_META = ChronoRegionTrack(
            id = "phil_eth_meta",
            shortLabel = "Metaethics & Mind",
            regions = setOf(
                "Moral Reality & Language",
                "Relativism & Pluralism",
                "Moral Psychology"
            )
        )
        val PHIL_ETH_GLOBAL = ChronoRegionTrack(
            id = "phil_eth_global",
            shortLabel = "Global & Applied",
            regions = setOf(
                "Global Moral Traditions",
                "Bioethics & Climate",
                "AI & Future Generations"
            )
        )

        val ethicsMoralTracks: List<ChronoRegionTrack> = listOf(
            PHIL_ETH_NORMATIVE,
            PHIL_ETH_META,
            PHIL_ETH_GLOBAL
        )

        val PHIL_MM_ONTOLOGY = ChronoRegionTrack(
            id = "phil_mm_ontology",
            shortLabel = "Being & Reality",
            regions = setOf(
                "Ontology & Universals",
                "Identity & Time",
                "Causation & Cosmology"
            )
        )
        val PHIL_MM_MIND = ChronoRegionTrack(
            id = "phil_mm_mind",
            shortLabel = "Mind & Consciousness",
            regions = setOf(
                "Dualism & Physicalism",
                "Qualia & Hard Problem",
                "Embodied & Extended Mind"
            )
        )
        val PHIL_MM_EXISTENCE = ChronoRegionTrack(
            id = "phil_mm_existence",
            shortLabel = "Freedom & Meaning",
            regions = setOf(
                "Free Will & Determinism",
                "Phenomenology & Dasein",
                "Existentialism & Absurd"
            )
        )

        val metaphysicsMindTracks: List<ChronoRegionTrack> = listOf(
            PHIL_MM_ONTOLOGY,
            PHIL_MM_MIND,
            PHIL_MM_EXISTENCE
        )

        val PHIL_GP_SOUTH_ASIA = ChronoRegionTrack(
            id = "phil_gp_south_asia",
            shortLabel = "Indian Darśanas",
            regions = setOf(
                "Vedānta & Upaniṣads",
                "Orthodox Systems",
                "Śramaṇa & Buddhist Schools"
            )
        )
        val PHIL_GP_EAST_ASIA = ChronoRegionTrack(
            id = "phil_gp_east_asia",
            shortLabel = "East Asian Thought",
            regions = setOf(
                "Confucianism & Legalism",
                "Daoism & Naturalism",
                "Zen & Kyoto School"
            )
        )
        val PHIL_GP_WORLD = ChronoRegionTrack(
            id = "phil_gp_world",
            shortLabel = "Islamic, African & Global",
            regions = setOf(
                "Islamic & Persian Falsafa",
                "African & Africana Thought",
                "Latin American & Indigenous"
            )
        )

        val globalPhilosophyTracks: List<ChronoRegionTrack> = listOf(
            PHIL_GP_SOUTH_ASIA,
            PHIL_GP_EAST_ASIA,
            PHIL_GP_WORLD
        )
    }
}

data class HistoricalEra(
    val id: String,
    val romanNumeral: String,
    val orderIndex: Int,
    val title: String,
    val subtitle: String,
    val dateRange: String,
    @DrawableRes val bannerResId: Int?, // null for bespoke editorial canvas engraving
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

enum class StoryVisualKind {
    MIGRATION_TRADE_ARC,
    CAUSAL_RIPPLE,
    TIMELINE_SCALE,
    CIVILIZATION_COMPARISON,
    PRIMARY_ARTIFACT,
    INSTITUTIONAL_BALANCE
}

data class StoryCard(
    val id: String,
    val chapterLabel: String,
    val heading: String,
    val dateStamp: String,
    val narrative: String,
    val primarySourceQuote: String? = null,
    val primarySourceAuthor: String? = null,
    val globalContextNote: String,
    val proScholarNote: String? = null,
    val visualKind: StoryVisualKind? = null,
    val mythBust: Pair<String, String>? = null,
    val plainEnglishTakeaway: String? = null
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
        override val historianExplanation: String,
        val distractorNudges: Map<Int, String> = emptyMap()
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

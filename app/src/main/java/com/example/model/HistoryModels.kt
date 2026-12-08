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

enum class ChronoRegionTrack(val id: String, val shortLabel: String, val regions: Set<String>) {
    MEDITERRANEAN_EUROPE(
        "med_europe",
        "Med & Europe",
        setOf(
            "Mediterranean",
            "Mediterranean & Europe",
            "Europe & East Asia",
            "Atlantic World",
            "Europe, Asia & Global"
        )
    ),
    ASIA_MIDDLE_EAST(
        "asia_mena",
        "Asia & West Asia",
        setOf(
            "Mesopotamia",
            "South Asia",
            "East Asia",
            "East & Central Asia",
            "West Asia & North Africa",
            "East & Southeast Asia",
            "Asia & Africa",
            "Eurasian Steppe"
        )
    ),
    AFRICA_AMERICAS_GLOBAL(
        "africa_americas",
        "Africa, Americas & Global",
        setOf(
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

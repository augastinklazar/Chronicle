package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object ConstitutionalTheoryCatalog : CourseCatalog {

    override val courseId: String = "constitutional_theory"
    override val title: String = "Constitutionalism & Rule of Law"
    override val subtitle: String = "Limited Government, Social Contract, Separation of Powers, Entrenchment, Interpretation, Proportionality & Legal Philosophy."
    override val spanLabel: String = "1215 – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        ConstitutionalTheoryModules1And2.module1,
        ConstitutionalTheoryModules1And2.module2
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "cth_tm_magna_carta_1215",
            yearNumeric = 1215,
            yearLabel = "Jun 1215",
            eraId = "cth_mod1",
            eraTitle = "Foundations of Restraint",
            region = "Rule of Law & Legality",
            title = "Magna Carta Clause 39 & Law Above the Crown",
            summary = "King John seals Runnymede's charter subjecting royal arrest and property seizure to 'the law of the land'—forging the bedrock constitutional principle that rulers stand beneath law.",
            parallelContext = "Centuries later, A. V. Dicey and Lord Bingham invoke Clause 39 as the living ancestor of Habeas Corpus and due process.",
            linkedLessonId = "cth_m1_rule_of_law"
        ),
        TimelineMilestone(
            id = "cth_tm_locke_1689",
            yearNumeric = 1689,
            yearLabel = "Dec 1689",
            eraId = "cth_mod1",
            eraTitle = "Foundations of Restraint",
            region = "Social Contract & Restraint",
            title = "Locke's Two Treatises & Fiduciary Consent",
            summary = "John Locke reframes government as a revocable fiduciary trust bound by natural rights—directly countering Thomas Hobbes's 1651 Leviathan and shaping England's 1689 Bill of Rights.",
            parallelContext = "Separates civil society from temporary rulers, making lawful constitutional restraint and accountable change philosophically coherent.",
            linkedLessonId = "cth_m1_social_contract"
        ),
        TimelineMilestone(
            id = "cth_tm_montesquieu_1748",
            yearNumeric = 1748,
            yearLabel = "1748",
            eraId = "cth_mod1",
            eraTitle = "Foundations of Restraint",
            region = "Separation & Entrenchment",
            title = "Montesquieu Publishes The Spirit of the Laws",
            summary = "Formulates the tripartite separation of legislative, executive, and judicial authority—declaring liberty impossible wherever judicial power is fused with lawmakers or rulers.",
            parallelContext = "Fourteen years later, Jean-Jacques Rousseau publishes The Social Contract (1762), elevating popular self-legislation.",
            linkedLessonId = "cth_m1_separation_checks"
        ),
        TimelineMilestone(
            id = "cth_tm_federalist51_1788",
            yearNumeric = 1788,
            yearLabel = "Feb 1788",
            eraId = "cth_mod1",
            eraTitle = "Foundations of Restraint",
            region = "Separation & Entrenchment",
            title = "Madison's Federalist No. 51 & Checks and Balances",
            summary = "James Madison turns separation into dynamic engineering—'ambition must be made to counteract ambition'—defending calibrated overlapping checks over fragile parchment barriers.",
            parallelContext = "One year later (1789), Thomas Jefferson writes to Madison from Paris challenging constitutional rigidity with 'the earth belongs to the living.'",
            linkedLessonId = "cth_m1_separation_checks"
        ),
        TimelineMilestone(
            id = "cth_tm_dicey_1885",
            yearNumeric = 1885,
            yearLabel = "1885",
            eraId = "cth_mod1",
            eraTitle = "Foundations of Restraint",
            region = "Rule of Law & Legality",
            title = "A. V. Dicey Codifies the Three Pillars of Rule of Law",
            summary = "Oxford jurist Albert Venn Dicey defines modern Rule of Law through supremacy of regular law, equality of officials and citizens before ordinary courts, and judge-enforced remedies.",
            parallelContext = "Becomes the classic benchmark later refined by Lon Fuller's eight canons (1964) and Lord Tom Bingham's thick Rule of Law (2010).",
            linkedLessonId = "cth_m1_rule_of_law"
        ),
        TimelineMilestone(
            id = "cth_tm_edwards_1929",
            yearNumeric = 1929,
            yearLabel = "Oct 1929",
            eraId = "cth_mod2",
            eraTitle = "Interpretation & Rights",
            region = "Constitutional Interpretation",
            title = "Edwards v. Canada & The Living Tree Doctrine",
            summary = "Lord Sankey reverses Canada's exclusion of women from the Senate, describing a constitution as 'a living tree capable of growth and expansion within its natural limits.'",
            parallelContext = "Launches modern purposive constitutional interpretation later contrasted against Antonin Scalia's original public meaning textualism.",
            linkedLessonId = "cth_m2_originalism_living"
        ),
        TimelineMilestone(
            id = "cth_tm_radbruch_1946",
            yearNumeric = 1946,
            yearLabel = "Aug 1946",
            eraId = "cth_mod2",
            eraTitle = "Interpretation & Rights",
            region = "Positivism & Natural Law",
            title = "Gustav Radbruch Formulates Statutory Lawlessness",
            summary = "Confronting Nazi statutory atrocities, Radbruch argues that while legal certainty ordinarily prevails, extreme and intolerable statutory injustice forfeits the very nature of law.",
            parallelContext = "Later applied by Germany's Constitutional Court in both postwar Nazi informer trials and 1996 Berlin Wall border-guard rulings.",
            linkedLessonId = "cth_m2_natural_positivism"
        ),
        TimelineMilestone(
            id = "cth_tm_hart_fuller_1958",
            yearNumeric = 1958,
            yearLabel = "1958",
            eraId = "cth_mod2",
            eraTitle = "Interpretation & Rights",
            region = "Positivism & Natural Law",
            title = "The Hart–Fuller Debate & Berlin's Two Concepts of Liberty",
            summary = "H. L. A. Hart and Lon Fuller clash in the Harvard Law Review over positivism and wicked laws—the exact year Isaiah Berlin distinguishes negative and positive liberty at Oxford.",
            parallelContext = "Same year Germany's Constitutional Court decides Lüth (1958), launching modern objective-value rights balancing.",
            linkedLessonId = "cth_m2_natural_positivism"
        ),
        TimelineMilestone(
            id = "cth_tm_bickel_1962",
            yearNumeric = 1962,
            yearLabel = "1962",
            eraId = "cth_mod1",
            eraTitle = "Foundations of Restraint",
            region = "Separation & Entrenchment",
            title = "Alexander Bickel Coins the Counter-Majoritarian Difficulty",
            summary = "In The Least Dangerous Branch, Bickel names the central tension of judicial review: unelected judges invalidating laws passed by living electoral majorities.",
            parallelContext = "Sparks decades of responses—from Dworkin's Rights as Trumps (1977) and Elster's Ulysses precommitment (1979) to Ely's representation-reinforcement (1980).",
            linkedLessonId = "cth_m1_entrenchment_paradox"
        ),
        TimelineMilestone(
            id = "cth_tm_oakes_1986",
            yearNumeric = 1986,
            yearLabel = "Feb 1986",
            eraId = "cth_mod2",
            eraTitle = "Interpretation & Rights",
            region = "Proportionality & Balancing",
            title = "R. v. Oakes Formalizes Modern Proportionality Review",
            summary = "Canada's Supreme Court codifies the structured four-step Proportionality test—legitimate aim, rational connection, minimal impairment, and proportionate effects—for free and democratic societies.",
            parallelContext = "Pairs with Robert Alexy's 1985 theory and shapes South Africa's Grootboom (2000) and India's nine-judge Puttaswamy (2017) privacy judgment.",
            linkedLessonId = "cth_m2_proportionality_test"
        )
    ).sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.constitutionalTheoryTracks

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

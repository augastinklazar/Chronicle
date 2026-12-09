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
        ComparativePolityModules1And2.module2,
        ComparativePolityModules3And4.module3,
        ComparativePolityModules3And4.module4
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
            id = "comp_tm_marbury_1803",
            yearNumeric = 1803,
            yearLabel = "Feb 1803",
            eraId = "comp_mod3",
            eraTitle = "Federalism, Courts & Global Constitutional Models",
            region = "Regime Architecture",
            title = "Marbury v. Madison & American Diffuse Judicial Review",
            summary = "Chief Justice John Marshall asserts courts' duty 'to say what the law is'—pioneering decentralized constitutional review across generalist courts.",
            parallelContext = "Later adapted across India, Japan, Canada, and Australia while sparking Alexander Bickel's 'counter-majoritarian difficulty' debate.",
            linkedLessonId = "comp_m3_judicial_models"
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
            parallelContext = "Weimar's fractured multi-party cabinets and Article 48 emergency abuse directly inspire postwar Germany's 5% threshold and eternity clause.",
            linkedLessonId = "comp_m2_proportional_mixed"
        ),
        TimelineMilestone(
            id = "comp_tm_kelsen_1920",
            yearNumeric = 1920,
            yearLabel = "Oct 1920",
            eraId = "comp_mod3",
            eraTitle = "Federalism, Courts & Global Constitutional Models",
            region = "Regime Architecture",
            title = "Austria Establishes Hans Kelsen's Constitutional Court",
            summary = "Creates the world's first specialized concentrated Constitutional Court sitting outside ordinary courts—launching the dominant European judicial-review blueprint.",
            parallelContext = "Later adopted by West Germany (1949), Italy, Spain, South Korea, and post-apartheid South Africa.",
            linkedLessonId = "comp_m3_judicial_models"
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
            id = "comp_tm_eternity_1949",
            yearNumeric = 1949,
            yearLabel = "23 May 1949",
            eraId = "comp_mod4",
            eraTitle = "Democratic Backsliding, Polarization & Survival",
            region = "Hybrid & Autocratic Regimes",
            title = "Bonn Basic Law Locks Article 79(3) Eternity Clause",
            summary = "Translates Karl Loewenstein's militant democracy into law by making human dignity, federalism, and democracy unamendable—paired with Karlsruhe's party-ban monopoly.",
            parallelContext = "Inspires explicit eternity clauses across 40% of modern constitutions and India's implicit 1973 Basic Structure Doctrine.",
            linkedLessonId = "comp_m4_militant_democracy"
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
            id = "comp_tm_porto_alegre_1989",
            yearNumeric = 1989,
            yearLabel = "1989",
            eraId = "comp_mod4",
            eraTitle = "Democratic Backsliding, Polarization & Survival",
            region = "Voting & Party Systems",
            title = "Porto Alegre Launches Participatory Budgeting",
            summary = "Municipal neighborhood assemblies directly deliberate and allocate capital public-works funds—expanding urban infrastructure and inspiring 7,000+ cities globally.",
            parallelContext = "Coincides with the end of the Cold War and the third wave of global democratization.",
            linkedLessonId = "comp_m4_resilience_renewal"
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
            id = "comp_tm_sa_court_1996",
            yearNumeric = 1996,
            yearLabel = "Dec 1996",
            eraId = "comp_mod3",
            eraTitle = "Federalism, Courts & Global Constitutional Models",
            region = "Regime Architecture",
            title = "South Africa Inaugurates Transformative Constitutional Court",
            summary = "Adopts a Kelsenian Constitutional Court with non-renewable 12-year terms enforcing socio-economic rights, equality, and post-apartheid constitutional supremacy.",
            parallelContext = "Same year New Zealand holds its first MMP election and one year before the Bank of England gains operational independence.",
            linkedLessonId = "comp_m3_judicial_models"
        ),
        TimelineMilestone(
            id = "comp_tm_uk_devolution_1998",
            yearNumeric = 1998,
            yearLabel = "1998",
            eraId = "comp_mod3",
            eraTitle = "Federalism, Courts & Global Constitutional Models",
            region = "Coalitions & Veto Players",
            title = "UK Devolution Acts & Human Rights Act",
            summary = "Creates the Scottish Parliament, Welsh Assembly, and weak-form Declarations of Incompatibility—softening pure Westminster while preserving formal Parliamentary Sovereignty.",
            parallelContext = "Same year the European Central Bank launches, institutionalizing independent monetary credible commitment across Europe.",
            linkedLessonId = "comp_m3_federal_unitary"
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
            parallelContext = "Alfred Stepan's holding-together federalism (1999) and Bueno de Mesquita's Selectorate Theory (2003) expand the modern comparative toolkit.",
            linkedLessonId = "comp_m1_majoritarian_consensus"
        ),
        TimelineMilestone(
            id = "comp_tm_irish_assembly_2016",
            yearNumeric = 2016,
            yearLabel = "Oct 2016",
            eraId = "comp_mod4",
            eraTitle = "Democratic Backsliding, Polarization & Survival",
            region = "Electoral Engineering",
            title = "Irish Citizens' Assembly Pioneers Deliberative Renewal",
            summary = "Ninety-nine randomly selected citizens deliberate with neutral experts outside party whips, breaking constitutional deadlocks—the same year Bermeo diagnoses executive aggrandizement.",
            parallelContext = "Pairs with Taiwan's vTaiwan/Polis bridging platform to anchor the 21st-century deliberative-democracy wave.",
            linkedLessonId = "comp_m4_resilience_renewal"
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

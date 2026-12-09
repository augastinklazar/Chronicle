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
    override val subtitle: String = "From the Constituent Assembly compact to Rights, Parliament, Courts, Federalism & Watchdogs."
    override val spanLabel: String = "1946 – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        IndianPolityModules1And2.module1,
        IndianPolityModules1And2.module2,
        IndianPolityModules3And4.module3,
        IndianPolityModules3And4.module4,
        IndianPolityModules5And6.module5,
        IndianPolityModules5And6.module6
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
            parallelContext = "Shankari Prasad (Oct 1951) initially upholds Parliament's unlimited amending power under Article 368.",
            linkedLessonId = "pol_m2_equality_freedom"
        ),
        TimelineMilestone(
            id = "pol_tm_first_finance_comm",
            yearNumeric = 1951,
            yearLabel = "Nov 1951",
            eraId = "pol_mod5",
            eraTitle = "Federalism, States & Fiscal Power",
            region = "Union, States & Citizenship",
            title = "First Finance Commission Inaugurates Article 280 Devolution",
            summary = "Chaired by K. C. Neogy, India's first independent Finance Commission establishes formula-based vertical and horizontal tax sharing between Union and States.",
            parallelContext = "Insulates statutory state fiscal rights from purely partisan central bargaining.",
            linkedLessonId = "pol_m5_fiscal_federalism"
        ),
        TimelineMilestone(
            id = "pol_tm_first_lok_sabha",
            yearNumeric = 1952,
            yearLabel = "13 May 1952",
            eraId = "pol_mod3",
            eraTitle = "Parliament, Executive & Accountability",
            region = "Constituent Assembly & Parliament",
            title = "First Elected Lok Sabha & Question Hour Tradition",
            summary = "Following the world's largest universal-suffrage election, Speaker G. V. Mavalankar institutionalizes daily parliamentary scrutiny and Cabinet accountability.",
            parallelContext = "Establishes Article 75(3) collective responsibility as a lived practice rather than mere constitutional text.",
            linkedLessonId = "pol_m3_parliamentary_choice"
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
            parallelContext = "First major test of Presidential Article 143 Advisory Jurisdiction on territorial boundaries.",
            linkedLessonId = "pol_m1_citizenship_union"
        ),
        TimelineMilestone(
            id = "pol_tm_golaknath",
            yearNumeric = 1967,
            yearLabel = "Feb 1967",
            eraId = "pol_mod4",
            eraTitle = "Courts & The Basic Structure Doctrine",
            region = "Fundamental Rights & Courts",
            title = "I. C. Golaknath & The Amendment Impasse",
            summary = "An 11-judge Supreme Court bench rules 6–5 that Parliament cannot abridge any Fundamental Right even via Article 368—igniting a six-year showdown with Parliament.",
            parallelContext = "Coincides with the 1967 'Aaya Ram Gaya Ram' wave of legislative defections across Indian state assemblies.",
            linkedLessonId = "pol_m4_basic_structure_battle"
        ),
        TimelineMilestone(
            id = "pol_tm_kesavananda",
            yearNumeric = 1973,
            yearLabel = "24 Apr 1973",
            eraId = "pol_mod4",
            eraTitle = "Courts & The Basic Structure Doctrine",
            region = "Fundamental Rights & Courts",
            title = "Kesavananda Bharati & The Basic Structure Doctrine",
            summary = "By a razor-thin 7–6 margin, a 13-judge bench holds Parliament may amend every Article—including Part III—yet can never destroy the Constitution's Basic Structure.",
            parallelContext = "Becomes one of the most influential constitutional doctrines worldwide across Asia, Africa, and Latin America.",
            linkedLessonId = "pol_m4_basic_structure_battle"
        ),
        TimelineMilestone(
            id = "pol_tm_emergency_adm",
            yearNumeric = 1975,
            yearLabel = "1975 – 1976",
            eraId = "pol_mod4",
            eraTitle = "Courts & The Basic Structure Doctrine",
            region = "Fundamental Rights & Courts",
            title = "Internal Emergency & Justice Khanna's Lone Dissent",
            summary = "Under the June 1975 Emergency, ADM Jabalpur (Apr 1976) suspends Habeas Corpus 4–1—immortalizing Justice H. R. Khanna's solitary defense of Rule of Law.",
            parallelContext = "Nine State High Courts had courageously granted liberty writs before being overruled by the majority.",
            linkedLessonId = "pol_m4_emergency_recovery"
        ),
        TimelineMilestone(
            id = "pol_tm_42nd_amendment",
            yearNumeric = 1976,
            yearLabel = "Nov 1976",
            eraId = "pol_mod2",
            eraTitle = "Rights, Writs & Constitutional Conscience",
            region = "Rights & Directive Principles",
            title = "42nd Amendment: Mini-Constitution & Part IV Push",
            summary = "Adds 'Socialist', 'Secular', 'Integrity', Article 51A Duties, and binding Art. 74 advice, while attempting to place amendments beyond judicial review.",
            parallelContext = "Enacted during the Emergency, prompting sweeping democratic rollback after the March 1977 election.",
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
            parallelContext = "Opens a new era of dignity jurisprudence alongside the first PIL cases in 1979.",
            linkedLessonId = "pol_m2_life_liberty"
        ),
        TimelineMilestone(
            id = "pol_tm_44th_amendment",
            yearNumeric = 1978,
            yearLabel = "Jun 1978",
            eraId = "pol_mod4",
            eraTitle = "Courts & The Basic Structure Doctrine",
            region = "Constitutional Architecture",
            title = "44th Amendment Locks Emergency & Cabinet Safeguards",
            summary = "Replaces 'internal disturbance' with 'armed rebellion,' requires written Cabinet advice, lets the President return advice once, and makes Articles 20–21 non-suspendable.",
            parallelContext = "Directly remedies the institutional loopholes exposed during the 1975–77 Internal Emergency.",
            linkedLessonId = "pol_m4_emergency_recovery"
        ),
        TimelineMilestone(
            id = "pol_tm_minerva_mills",
            yearNumeric = 1980,
            yearLabel = "31 Jul 1980",
            eraId = "pol_mod2",
            eraTitle = "Rights, Writs & Constitutional Conscience",
            region = "Rights & Directive Principles",
            title = "Minerva Mills Seals Rights–Directives Harmony",
            summary = "Strikes down Article 368(4)–(5) and the 42nd Amendment's blanket Part IV override, locking limited amending power and Part III–IV balance into Basic Structure.",
            parallelContext = "Coincides with Hussainara Khatoon (1979) and S. P. Gupta (1981) launching Public Interest Litigation.",
            linkedLessonId = "pol_m2_dpsp_tension"
        ),
        TimelineMilestone(
            id = "pol_tm_sarkaria",
            yearNumeric = 1983,
            yearLabel = "1983 – 1988",
            eraId = "pol_mod5",
            eraTitle = "Federalism, States & Fiscal Power",
            region = "Federal Structure & States",
            title = "Sarkaria Commission Blueprint on Centre–State Relations",
            summary = "Appointed in 1983 to diagnose federal strain, Justice Sarkaria's report urges non-partisan Governors, rare Article 356 use, and activating the Article 263 Inter-State Council.",
            parallelContext = "Directly leads to establishing the permanent Inter-State Council in 1990 and shapes S. R. Bommai (1994).",
            linkedLessonId = "pol_m5_governor_art356"
        ),
        TimelineMilestone(
            id = "pol_tm_tenth_schedule",
            yearNumeric = 1985,
            yearLabel = "Feb 1985",
            eraId = "pol_mod3",
            eraTitle = "Parliament, Executive & Accountability",
            region = "Constituent Assembly & Parliament",
            title = "52nd Amendment Enacts Anti-Defection Tenth Schedule",
            summary = "Curbs floor-crossing by disqualifying defectors and whip-defying MPs, trading legislative instability for tighter party-leadership control.",
            parallelContext = "Later tightened by the 91st Amendment (2003) removing the one-third 'split' loophole.",
            linkedLessonId = "pol_m3_antidefection_paradox"
        ),
        TimelineMilestone(
            id = "pol_tm_dc_wadhwa",
            yearNumeric = 1987,
            yearLabel = "Dec 1986 – 1987",
            eraId = "pol_mod3",
            eraTitle = "Parliament, Executive & Accountability",
            region = "Constitutional Architecture",
            title = "D. C. Wadhwa Brands Ordinance Re-Promulgation a Fraud",
            summary = "Exposing 256 repeatedly re-issued Bihar ordinances, the Supreme Court bars executives from using recess decree power to bypass elected legislatures.",
            parallelContext = "Reinforced thirty years later by a 7-judge bench in Krishna Kumar Singh (2017).",
            linkedLessonId = "pol_m3_president_pm"
        ),
        TimelineMilestone(
            id = "pol_tm_kihoto_hollohan",
            yearNumeric = 1992,
            yearLabel = "Feb 1992",
            eraId = "pol_mod3",
            eraTitle = "Parliament, Executive & Accountability",
            region = "Constituent Assembly & Parliament",
            title = "Kihoto Hollohan Brings Speaker Rulings Under Judicial Review",
            summary = "Upholds the Tenth Schedule yet strikes down Paragraph 7's court ban—classifying a Speaker deciding defection cases as a judicially reviewable tribunal.",
            parallelContext = "Followed by the 1993 Second Judges Case (Collegium) and 1993 expansion of Parliamentary Standing Committees.",
            linkedLessonId = "pol_m3_antidefection_paradox"
        ),
        TimelineMilestone(
            id = "pol_tm_73rd_74th",
            yearNumeric = 1992,
            yearLabel = "Dec 1992",
            eraId = "pol_mod6",
            eraTitle = "Watchdogs & Grassroots Democracy",
            region = "Union, States & Citizenship",
            title = "73rd & 74th Amendments Entrench Three-Tier Federalism",
            summary = "Adds Parts IX & IXA giving Panchayats, Municipalities, Gram Sabhas, and women's reservation mandatory constitutional status across India.",
            parallelContext = "Creates over 3 million elected local seats—the largest grassroots democratic expansion in world history.",
            linkedLessonId = "pol_m6_panchayati_raj"
        ),
        TimelineMilestone(
            id = "pol_tm_sr_bommai",
            yearNumeric = 1994,
            yearLabel = "11 Mar 1994",
            eraId = "pol_mod5",
            eraTitle = "Federalism, States & Fiscal Power",
            region = "Federal Structure & States",
            title = "S. R. Bommai Locks Floor Tests & Federalism into Basic Structure",
            summary = "A 9-judge bench makes Assembly floor tests mandatory, opens Article 356 President's Rule to judicial review, and affirms Federalism and Secularism as Basic Structure.",
            parallelContext = "Dramatically curtails partisan dismissals of opposition state governments nationwide.",
            linkedLessonId = "pol_m5_governor_art356"
        ),
        TimelineMilestone(
            id = "pol_tm_rti_act",
            yearNumeric = 2005,
            yearLabel = "Oct 2005",
            eraId = "pol_mod6",
            eraTitle = "Watchdogs & Grassroots Democracy",
            region = "Constitutional Architecture",
            title = "Right to Information (RTI) Act Empowers Citizen Auditors",
            summary = "Born from grassroots Rajasthan public hearings (MKSS), the RTI Act gives every citizen a 30-day statutory right to inspect public records under Article 19(1)(a).",
            parallelContext = "Becomes one of the world's most actively used transparency statutes with millions of annual filings.",
            linkedLessonId = "pol_m6_cag_upsc_rti"
        ),
        TimelineMilestone(
            id = "pol_tm_njac_verdict",
            yearNumeric = 2015,
            yearLabel = "16 Oct 2015",
            eraId = "pol_mod4",
            eraTitle = "Courts & The Basic Structure Doctrine",
            region = "Supreme Court & Writs",
            title = "NJAC Verdict Upholds Collegium & Judicial Primacy",
            summary = "A 5-judge bench strikes down the 99th Amendment's National Judicial Appointments Commission 4–1, sparking ongoing reform debates over Collegium transparency.",
            parallelContext = "Delivered the same year NITI Aayog replaces the Planning Commission and Shreya Singhal protects online free speech.",
            linkedLessonId = "pol_m4_collegium_pil"
        ),
        TimelineMilestone(
            id = "pol_tm_gst_council",
            yearNumeric = 2016,
            yearLabel = "Sep 2016",
            eraId = "pol_mod5",
            eraTitle = "Federalism, States & Fiscal Power",
            region = "Union, States & Citizenship",
            title = "101st Amendment Establishes Pooled-Sovereignty GST Council",
            summary = "Unites the Union (1/3rd vote) and States (2/3rds vote) inside Article 279A to build one unified indirect-tax market—later clarified as persuasive federalism in Mohit Minerals (2022).",
            parallelContext = "Requires ratification by over half of all state legislatures under Article 368(2)'s federal lock.",
            linkedLessonId = "pol_m5_fiscal_federalism"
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
        ),
        TimelineMilestone(
            id = "pol_tm_electoral_bonds",
            yearNumeric = 2024,
            yearLabel = "15 Feb 2024",
            eraId = "pol_mod6",
            eraTitle = "Watchdogs & Grassroots Democracy",
            region = "Constitutional Architecture",
            title = "ADR Electoral Bonds Verdict Guards Voters' Right to Know",
            summary = "A unanimous 5-judge bench strikes down anonymous Electoral Bonds under Article 19(1)(a) and Puttaswamy proportionality, reinforcing electoral transparency.",
            parallelContext = "Follows Anoop Baranwal (2023) spotlighting independent safeguards for Election Commission appointments.",
            linkedLessonId = "pol_m6_election_commission"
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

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
    override val subtitle: String = "State Capacity, Public Budgets, UN Charter, Global Courts, Trade, Climate Commons & Frontier AI Order."
    override val spanLabel: String = "1648 – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        GovernanceGlobalModules1And2.module1,
        GovernanceGlobalModules1And2.module2,
        GovernanceGlobalModules3And4.module3,
        GovernanceGlobalModules3And4.module4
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
        ),
        TimelineMilestone(
            id = "gov_tm_westphalia_1648",
            yearNumeric = 1648,
            yearLabel = "Oct 1648",
            eraId = "gov_mod3",
            eraTitle = "Sovereignty & International Law",
            region = "Global Order & Institutions",
            title = "Peace of Westphalia Codifies Territorial Sovereignty",
            summary = "Treaties of Münster and Osnabrück end Europe's Thirty Years' War, anchoring territorial sovereignty, legal state equality, and non-intervention.",
            parallelContext = "Establishes the baseline interstate grammar later challenged by 21st-century interdependence and the 2005 UN Responsibility to Protect (R2P).",
            linkedLessonId = "gov_m3_westphalia_sovereignty"
        ),
        TimelineMilestone(
            id = "gov_tm_bretton_woods_1944",
            yearNumeric = 1944,
            yearLabel = "Jul 1944",
            eraId = "gov_mod4",
            eraTitle = "Global Commons & 21st-Century Order",
            region = "Public Finance & Budgets",
            title = "Bretton Woods Conference Founds the IMF & World Bank",
            summary = "Forty-four nations create quota-weighted global monetary and development institutions to prevent 1930s-style currency crashes and tariff spirals.",
            parallelContext = "Joined by GATT (1947) and IMF Special Drawing Rights (1969) as the economic pillars of postwar multilateralism.",
            linkedLessonId = "gov_m4_bretton_woods_wto"
        ),
        TimelineMilestone(
            id = "gov_tm_un_charter_1945",
            yearNumeric = 1945,
            yearLabel = "Jun 1945",
            eraId = "gov_mod3",
            eraTitle = "Sovereignty & International Law",
            region = "Global Order & Institutions",
            title = "United Nations Charter Signed in San Francisco",
            summary = "Outlaws wars of territorial conquest under Article 2(4) while pairing a universal General Assembly with a binding Chapter VII Security Council and P5 veto.",
            parallelContext = "Establishes the International Court of Justice (ICJ) in The Hague as the UN's principal judicial organ.",
            linkedLessonId = "gov_m3_un_security_council"
        ),
        TimelineMilestone(
            id = "gov_tm_van_gend_1963",
            yearNumeric = 1963,
            yearLabel = "Feb 1963",
            eraId = "gov_mod3",
            eraTitle = "Sovereignty & International Law",
            region = "Policy Design & Regulation",
            title = "CJEU Decides Van Gend en Loos (EU Direct Effect)",
            summary = "Declares European law a 'new legal order' empowering citizens to enforce supranational treaty rights directly in domestic courts—followed by Costa v. ENEL (1964).",
            parallelContext = "Contrasts sharply with the 1967 ASEAN Way of informal consensus and non-interference across Southeast Asia.",
            linkedLessonId = "gov_m3_regional_blocs"
        ),
        TimelineMilestone(
            id = "gov_tm_ost_1967",
            yearNumeric = 1967,
            yearLabel = "Jan 1967",
            eraId = "gov_mod4",
            eraTitle = "Global Commons & 21st-Century Order",
            region = "Digital Public Infrastructure",
            title = "Outer Space Treaty Bans Orbital Weapons & Celestial Claims",
            summary = "Declares outer space the province of all mankind, forbids sovereignty claims over the Moon (Article II), and holds states liable for private launches (Article VI).",
            parallelContext = "Now tested by commercial mega-constellations, orbital debris, and competing lunar frameworks like the Artemis Accords.",
            linkedLessonId = "gov_m4_cyber_ai_governance"
        ),
        TimelineMilestone(
            id = "gov_tm_vclt_1969",
            yearNumeric = 1969,
            yearLabel = "May 1969",
            eraId = "gov_mod3",
            eraTitle = "Sovereignty & International Law",
            region = "Global Order & Institutions",
            title = "Vienna Convention on the Law of Treaties Codified",
            summary = "Enshrines pacta sunt servanda (Article 26) and supreme peremptory jus cogens norms (Article 53) voiding any treaty that authorizes genocide, slavery, or torture.",
            parallelContext = "Serves as the universal 'treaty of treaties' interpreted daily by the ICJ and national supreme courts.",
            linkedLessonId = "gov_m3_icj_icc_treaties"
        ),
        TimelineMilestone(
            id = "gov_tm_wto_1995",
            yearNumeric = 1995,
            yearLabel = "Jan 1995",
            eraId = "gov_mod4",
            eraTitle = "Global Commons & 21st-Century Order",
            region = "Public Finance & Budgets",
            title = "World Trade Organization Launches Binding Dispute Settlement",
            summary = "Institutionalizes Most-Favoured-Nation and National Treatment rules backed by a binding two-tier Appellate Body—later paralyzed by appointment deadlocks in 2019.",
            parallelContext = "Illustrates Dani Rodrik's Globalization Trilemma between open trade rules, domestic democracy, and industrial sovereignty.",
            linkedLessonId = "gov_m4_bretton_woods_wto"
        ),
        TimelineMilestone(
            id = "gov_tm_rome_statute_1998",
            yearNumeric = 1998,
            yearLabel = "Jul 1998",
            eraId = "gov_mod3",
            eraTitle = "Sovereignty & International Law",
            region = "Global Order & Institutions",
            title = "Rome Statute Creates the International Criminal Court (ICC)",
            summary = "Establishes the first permanent treaty court prosecuting individuals for genocide, war crimes, and crimes against humanity under the principle of complementarity.",
            parallelContext = "Followed by the African Union's Article 4(h) non-indifference clause (2000) and the 2005 UN R2P summit.",
            linkedLessonId = "gov_m3_icj_icc_treaties"
        ),
        TimelineMilestone(
            id = "gov_tm_paris_2015",
            yearNumeric = 2015,
            yearLabel = "Dec 2015",
            eraId = "gov_mod4",
            eraTitle = "Global Commons & 21st-Century Order",
            region = "Policy Design & Regulation",
            title = "Paris Agreement Pioneers Universal Bottom-Up Climate NDCs",
            summary = "Brings 195 nations together around CBDR-RC equity, Nationally Determined Contributions, legally binding transparency reviews, and a 5-year ambition ratchet.",
            parallelContext = "Reflects Elinor Ostrom's Nobel-winning polycentric commons governance and later COP28 Loss and Damage finance.",
            linkedLessonId = "gov_m4_climate_commons"
        ),
        TimelineMilestone(
            id = "gov_tm_ai_act_2024",
            yearNumeric = 2024,
            yearLabel = "2024",
            eraId = "gov_mod4",
            eraTitle = "Global Commons & 21st-Century Order",
            region = "Digital Public Infrastructure",
            title = "EU AI Act & Global AI Safety Summits Shape Frontier Tech Rules",
            summary = "Enacts the world's first risk-tiered AI statute alongside international AI Safety Institutes and public sovereign-compute initiatives for a multipolar digital century.",
            parallelContext = "Connects domestic constitutional rights, national capacity, and global commons into multi-level 21st-century citizenship.",
            linkedLessonId = "gov_m4_multipolar_capstone"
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

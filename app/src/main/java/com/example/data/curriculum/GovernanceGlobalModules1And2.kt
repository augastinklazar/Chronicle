package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object GovernanceGlobalModules1And2 {

    val module1 = HistoricalEra(
        id = "gov_mod1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "State Capacity & Policy",
        subtitle = "How Laws Actually Become Reality",
        dateRange = "1854 – Present",
        bannerResId = null,
        artifactName = "Public Policy Cycle & Administrative Charter",
        artifactOrigin = "New Delhi, London & Tallinn · 1854 – Present",
        artifactDescription = "From the 1854 Northcote–Trevelyan civil service blueprint to street-level implementation, Randomized Controlled Trials, independent regulators, and open Digital Public Infrastructure.",
        lessons = listOf(
            // ── LESSON 1 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m1_state_capacity",
                eraId = "gov_mod1",
                orderInEra = 1,
                title = "State Capacity: Why Good Laws Fail on the Ground",
                subtitle = "Francis Fukuyama's state-building, Lant Pritchett's 'flailing state,' Michael Lipsky's street-level bureaucrats, and balancing autonomy with accountability",
                region = "State Capacity & Bureaucracy",
                dateLabel = "1854 – Present · Northcote–Trevelyan, Lipsky & Fukuyama",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "Why can a country build Mars orbiters and conduct flawless elections for 900 million voters yet struggle to keep rural clinics staffed or municipal drains clear?",
                overviewSummary = "Diagnose the execution gap between passing laws and delivering public services: explore Francis Fukuyama's state capacity framework, Lant Pritchett's 'flailing state,' and Michael Lipsky's street-level bureaucrats.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_cap_1",
                        chapterLabel = "CHAPTER I · THE FLAILING STATE",
                        heading = "Why Passing a Statute Is Only 10% of Governance",
                        dateStamp = "Lant Pritchett (2009) & Francis Fukuyama (2013)",
                        narrative = "Walk into any national parliament and you will see inspiring statutes guaranteeing universal schools, clean air, and primary healthcare. Yet economist Lant Pritchett famously diagnosed many developing democracies as 'flailing states': their elite national agencies—central banks, space agencies, election commissions—perform at world-class standards, while the routine administrative arms connecting the capital's head to frontline villages fail to transmit commands reliably. As Francis Fukuyama emphasizes, strong governance requires pairing policy ambition with administrative state capacity—trained personnel, realistic budgets, and measurable local accountability.",
                        primarySourceQuote = "India is today a flailing state—a nation-state in which the head, that is the elite institutions at the national level, remains sound and functional, but this head is no longer reliably connected via nerves and sinews to its own limbs.",
                        primarySourceAuthor = "Lant Pritchett · Is India a Flailing State? (Harvard Kennedy School, 2009)",
                        globalContextNote = "The 1854 Northcote–Trevelyan Report in Britain pioneered open competitive civil-service exams to replace aristocratic patronage—creating the merit-recruitment backbone later adapted across the Commonwealth and India's UPSC.",
                        proScholarNote = "Fukuyama's governance matrix (Governance, 2013) plots two axes—bureaucratic capacity and bureaucratic autonomy: high-capacity agencies (like a central bank) thrive with high operational autonomy, whereas low-capacity offices need tighter procedural guardrails until professional norms mature.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "When a public service fails, the solution is always to pass a tougher new law or increase criminal penalties.",
                            "Over-legislating without frontline staffing, clear incentives, or local capacity creates 'isomorphic mimicry'—laws that look impressive on paper while failing completely in district offices."
                        ),
                        plainEnglishTakeaway = "Good legislation alone never delivers services; real governance depends on state capacity—the everyday machinery turning statutes into clinics, schools, and roads."
                    ),
                    StoryCard(
                        id = "gov_c_cap_2",
                        chapterLabel = "CHAPTER II · STREET-LEVEL BUREAUCRATS",
                        heading = "The Frontline Officials Who Actually Make Policy",
                        dateStamp = "Michael Lipsky · 1980",
                        narrative = "Who really determines what a welfare law, policing statute, or education reform means to ordinary citizens? In Street-Level Bureaucracy (1980), political scientist Michael Lipsky offered a startling truth: teachers, beat police officers, nurses, and tax clerks—not cabinet ministers—effectively 'make' public policy through thousands of daily judgment calls. Working under chronic staff shortages, ambiguous rules, and high caseloads, frontline workers inevitably ration time and triage cases—meaning any reform that ignores frontline workloads and incentives fails on arrival.",
                        primarySourceQuote = "The decisions of street-level bureaucrats, the routines they establish, and the devices they invent to cope with uncertainties and work pressures, effectively become the public policies they carry out.",
                        primarySourceAuthor = "Michael Lipsky · Street-Level Bureaucracy (1980)",
                        globalContextNote = "Compare police and municipal staffing per capita: India operates with roughly one-sixth the central-and-local public-sector workforce per citizen of Norway or the United States—magnifying street-level caseload bottlenecks.",
                        proScholarNote = "Scholars Matt Andrews, Lant Pritchett, and Michael Woolcock distinguish 'logistical tasks' (running a one-day national election or vaccination drive) from 'transaction-intensive discretionary tasks' (daily classroom teaching or policing), which cannot be solved by top-down decrees alone.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Frontline teachers, nurses, and officers translate laws into lived reality—so reforms must empower and support street-level bureaucrats rather than just writing top-down rules."
                    ),
                    StoryCard(
                        id = "gov_c_cap_3",
                        chapterLabel = "CHAPTER III · AUTONOMY VS. ACCOUNTABILITY",
                        heading = "Escaping Red Tape Without Inviting Abuse",
                        dateStamp = "Modern Public Administration",
                        narrative = "Every administrative reformer faces a classic tightrope. Give officials zero discretion and drown them in 400-page rulebooks—trying to prevent corruption—and honest officers freeze in 'procedural paralysis,' terrified of making common-sense judgment calls. Yet grant unchecked discretion without transparent outcomes, and patronage or bribery flourishes. High-performing public systems—from Singapore's civil service to South Korea's development agencies—solve this by combining clear merit recruitment and mission autonomy with transparent performance audits and swift citizen-feedback channels.",
                        globalContextNote = "New Zealand's late-1980s public-management reforms and India's Mission Karmayogi civil-service training initiative both sought to shift bureaucracies from rigid rule-checking toward citizen-centric competency and measurable delivery.",
                        proScholarNote = "Sociologist Peter Evans ('Embedded Autonomy', 1995) showed East Asian developmental states succeeded because their Weberian bureaucracies stayed insulated from partisan capture yet densely connected to real-world feedback from firms and communities.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Effective bureaucracies balance two forces: enough operational autonomy for skilled officials to solve real problems, paired with transparent outcome accountability."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_cap_1",
                        prompt = "Order these milestones in modern state capacity and public administration chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_cap_o1", "Northcote–Trevelyan Report pioneers merit-exam civil service recruitment in Britain", "1854"),
                            ChronologyEventItem("gov_cap_o2", "Michael Lipsky publishes Street-Level Bureaucracy revealing frontline policy discretion", "1980"),
                            ChronologyEventItem("gov_cap_o3", "Lant Pritchett diagnoses the gap between elite national agencies and frontline delivery as the 'flailing state'", "2009")
                        ),
                        historianExplanation = "Merit civil-service design emerged in the 19th century before modern public-policy scholars diagnosed frontline execution gaps and transaction-intensive delivery challenges."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_cap_2",
                        prompt = "Match each state-capacity concept with its precise analytical meaning.",
                        pairs = listOf(
                            ConceptPair("gov_cap_m1", "Flailing State", "Elite national agencies excel while routine frontline district delivery falters"),
                            ConceptPair("gov_cap_m2", "Street-Level Bureaucrat", "Frontline nurse, teacher, or officer whose daily triage effectively shapes lived policy"),
                            ConceptPair("gov_cap_m3", "Isomorphic Mimicry", "Copying impressive formal laws or agencies on paper without building real execution capability")
                        ),
                        historianExplanation = "These concepts let public-policy analysts look past statutory headlines to diagnose real implementation bottlenecks."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_cap_3",
                        prompt = "Why do scholars like Pritchett and Fukuyama distinguish 'logistical tasks' (e.g., running an election) from 'transaction-intensive discretionary tasks' (e.g., daily classroom teaching)?",
                        excerpt = "The decisions of street-level bureaucrats, the routines they establish, and the devices they invent to cope with uncertainties and work pressures, effectively become the public policies they carry out.",
                        options = listOf(
                            "Because democracies should privatize all elections while keeping schools under military command",
                            "Because periodic logistical missions can be managed top-down with strict checklists, whereas daily discretionary services require motivated, well-resourced frontline professionals with local accountability",
                            "Because transaction-intensive services require zero public budgets or trained staff",
                            "Because Northcote–Trevelyan abolished frontline civil servants in 1854"
                        ),
                        correctIndex = 1,
                        historianExplanation = "A top-down checklist works brilliantly for episodic missions like polling day or polio drops, but daily human-interaction services depend on frontline skills, autonomy, and community feedback.",
                        distractorNudges = mapOf(
                            0 to "No—the distinction explains why the SAME state can excel at elections yet struggle in everyday schools or clinics.",
                            2 to "Transaction-intensive delivery actually requires MORE sustained frontline staffing and coaching, not less.",
                            3 to "Northcote–Trevelyan reformed recruitment toward competitive merit; it never abolished frontline public administration."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Report on the Organisation of the Permanent Civil Service", "Stafford Northcote & Charles Trevelyan (1854)", "Landmark blueprint establishing open competitive merit recruitment."),
                    HistorianSource("Street-Level Bureaucracy", "Michael Lipsky (1980)", "Classic study of frontline public workers' daily discretion and coping routines."),
                    HistorianSource("Is India a Flailing State? & What Is Governance?", "Lant Pritchett (2009) & Francis Fukuyama (2013)", "Modern frameworks linking state capacity, autonomy, and execution.")
                )
            ),

            // ── LESSON 2 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m1_policy_cycle",
                eraId = "gov_mod1",
                orderInEra = 2,
                title = "Inside the Public Policy Cycle",
                subtitle = "Agenda setting to impact evaluation, Banerjee & Duflo's Randomized Controlled Trials, and why perverse incentives trigger the Cobra Effect",
                region = "Policy Design & Regulation",
                dateLabel = "1956 – 2019 · Lasswell, Kingdon & Nobel RCT Revolution",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "How did a colonial bounty meant to rid Delhi of venomous cobras accidentally create a booming cobra-breeding industry—and how do modern policy labs prevent similar backfires?",
                overviewSummary = "Walk step-by-step through the five-stage Public Policy Cycle, examine perverse incentives through the Cobra Effect, and discover how Nobel laureates Abhijit Banerjee, Esther Duflo, and Michael Kremer brought Randomized Controlled Trials into governance.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_pol_1",
                        chapterLabel = "CHAPTER I · FIVE STAGES OF POLICY",
                        heading = "From Public Problem to Measured Impact",
                        dateStamp = "Harold Lasswell (1956) & John Kingdon (1984)",
                        narrative = "Public policy rarely moves in a tidy straight line, yet analysts map it across five interlocking stages: (1) Agenda Setting—how an issue captures public and political attention; (2) Policy Formulation—drafting concrete options and fiscal estimates; (3) Enactment—legislative or cabinet approval; (4) Implementation—bureaucratic rollout; and (5) Impact Evaluation—testing whether outcomes actually improved. Political scientist John Kingdon showed that major reforms happen when a 'Policy Window' opens—aligning a recognized problem, a ready solution, and political will simultaneously.",
                        primarySourceQuote = "Separate streams come together at critical times. A problem is recognized, a solution is available, the political climate makes the time right for change.",
                        primarySourceAuthor = "John W. Kingdon · Agendas, Alternatives, and Public Policies (1984)",
                        globalContextNote = "Behavioral Insights Teams ('Nudge Units') pioneered in the UK (2010) and adopted by dozens of governments use small, evidence-tested form simplifications and reminders during Stage 4 implementation to boost tax compliance and vaccine uptake.",
                        proScholarNote = "Stage 5 (Evaluation) is the most neglected link in real-world politics: politicians win headlines at Stage 3 (Enactment) when signing a bold bill, leaving rigorous outcome audits years later underfunded unless institutionalized.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "The policy cycle runs from agenda setting and formulation to enactment, rollout, and evaluation—and skipping evaluation blinds governments to whether laws actually work."
                    ),
                    StoryCard(
                        id = "gov_c_pol_2",
                        chapterLabel = "CHAPTER II · PERVERSE INCENTIVES & THE COBRA EFFECT",
                        heading = "When Good Intentions Trigger Backfires",
                        dateStamp = "Horst Siebert (2001) & Goodhart's Law",
                        narrative = "Legend tells of British colonial officials in Delhi offering cash bounties for every dead cobra brought to town hall. At first, cobra numbers fell—until enterprising residents began breeding cobras at home for guaranteed income! When officials canceled the bounty, breeders released their worthless snakes, leaving Delhi with MORE cobras than before. Economists call this the 'Cobra Effect'—paired with Goodhart's Law: 'When a measure becomes a target, it ceases to be a good measure.' Poorly designed quotas invite gaming rather than solving root problems.",
                        primarySourceQuote = "Any observed statistical regularity will tend to collapse once pressure is placed upon it for control purposes.",
                        primarySourceAuthor = "Charles Goodhart · Monetary Relationships (1975)",
                        globalContextNote = "Real-world Cobra Effects abound: Mexico City's 1989 license-plate driving ban ('Hoy No Circula') led commuters to buy cheap older second cars with opposite plate numbers, temporarily WORSENING air pollution.",
                        proScholarNote = "Policy designers prevent perverse incentives by pairing quantitative metrics with qualitative audits, testing pilots at small scale first, and asking 'How would a rational, self-interested actor game this rule?' before nationwide rollout.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "If a welfare or environmental policy fails, it must be because its designers had bad intentions.",
                            "Even deeply compassionate policies routinely misfire when planners ignore human incentives, second-order behavioral responses, and local implementation constraints."
                        ),
                        plainEnglishTakeaway = "Smart policy design anticipates how real people respond to rewards and rules—preventing well-meaning quotas from backfiring via the Cobra Effect."
                    ),
                    StoryCard(
                        id = "gov_c_pol_3",
                        chapterLabel = "CHAPTER III · THE RCT EVIDENCE REVOLUTION",
                        heading = "Testing Policies Like Medicine Before Scaling Nationwide",
                        dateStamp = "Banerjee, Duflo & Kremer · 2019 Nobel Prize",
                        narrative = "For decades, governments launched multi-billion-dollar programs based largely on ideology or guesswork. Borrowing the gold standard of clinical medicine, economists Abhijit Banerjee, Esther Duflo, and Michael Kremer pioneered Randomized Controlled Trials (RCTs) in development policy—randomly assigning comparable villages or schools to a new intervention versus a control group. Their field experiments proved that 'Teaching at the Right Level' remedial tutoring boosted literacy far more effectively than buying extra textbooks alone, transforming global evidence-based policymaking.",
                        globalContextNote = "Organizations like J-PAL (Abdul Latif Jameel Poverty Action Lab) have partnered with state governments across Tamil Nadu, Kenya, Indonesia, and Chile to evaluate over 1,000 real-world education, health, and microfinance policies.",
                        proScholarNote = "Methodological rigor also knows RCTs' limits: critics like Nobel laureate Angus Deaton note that RCTs excel at measuring local micro-interventions ('internal validity'), yet macro-structural questions—like exchange rates, trade policy, or external validity across regions—still require broader institutional and historical analysis.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Randomized Controlled Trials let governments pilot and measure which programs genuinely improve lives before spending billions scaling them nationwide."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_pol_1",
                        prompt = "Sequence these foundational milestones in modern public-policy science.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_pol_o1", "Charles Goodhart warns that metrics collapse once targeted for rigid control", "1975"),
                            ChronologyEventItem("gov_pol_o2", "John Kingdon explains how 'Policy Windows' align problems, solutions, and politics", "1984"),
                            ChronologyEventItem("gov_pol_o3", "Banerjee, Duflo, and Kremer win the Economics Nobel for field RCTs in public policy", "2019")
                        ),
                        historianExplanation = "Public-policy theory evolved from warning about gaming targets and mapping agenda streams to experimental field evaluation."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_pol_2",
                        prompt = "Match each public-policy concept with its exact real-world dynamic.",
                        pairs = listOf(
                            ConceptPair("gov_pol_m1", "Cobra Effect", "A poorly designed incentive accidentally encourages the exact problem it aimed to eliminate"),
                            ConceptPair("gov_pol_m2", "Policy Window", "A brief alignment of urgent problem, ready technical solution, and favorable political momentum"),
                            ConceptPair("gov_pol_m3", "Randomized Controlled Trial", "Comparing randomly assigned treatment and control groups to isolate a program's true causal impact")
                        ),
                        historianExplanation = "Mastering policy windows, incentive traps, and causal evaluation turns policy analysis from wishful slogans into rigorous craft."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_pol_3",
                        prompt = "What key methodological caveat do economists like Angus Deaton emphasize when governments rely on Randomized Controlled Trials (RCTs)?",
                        excerpt = "Randomization delivers clean local causal estimates inside a specific pilot site, yet scaling across different states or answering macroeconomic questions requires understanding underlying institutional mechanisms.",
                        options = listOf(
                            "That RCTs are completely useless for testing school tutoring or vaccination clinics",
                            "That RCTs excel at localized causal measurement ('internal validity'), but scaling across diverse regions or tackling macro-structural reforms still requires institutional theory and contextual adaptation ('external validity')",
                            "That governments should skip Stage 5 evaluation entirely to save fiscal costs",
                            "That Goodhart's Law guarantees every public health program will trigger a Cobra Effect"
                        ),
                        correctIndex = 1,
                        historianExplanation = "PRO policy analysts respect both RCT precision and its boundaries: knowing what worked in one district pilot is powerful, but scaling nationwide still demands understanding local capacity and macro mechanisms.",
                        distractorNudges = mapOf(
                            0 to "Deaton and critics acknowledge RCTs have produced valuable insights on localized micro-interventions like remedial tutoring.",
                            2 to "Evaluating outcomes remains essential—the debate is over combining RCTs with broader institutional evidence, not skipping evaluation.",
                            3 to "Goodhart's Law warns against rigid metric gaming, not that every well-designed program backfires."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Agendas, Alternatives, and Public Policies", "John W. Kingdon (1984)", "Classic model of agenda setting and 'policy windows.'"),
                    HistorianSource("Poor Economics", "Abhijit V. Banerjee & Esther Duflo (2011)", "Accessible synthesis of the RCT revolution in education, health, and governance."),
                    HistorianSource("Instruments, Randomization, and Learning about Development", "Angus Deaton (2010)", "Nuanced critique clarifying the limits of external validity in field experiments.")
                )
            ),

            // ── LESSON 3 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m1_regulatory_state",
                eraId = "gov_mod1",
                orderInEra = 3,
                title = "The Rise of the Independent Regulatory State",
                subtitle = "Why parliaments delegate rule-making to RBI, SEBI, TRAI, FCC & EU regulators, George Stigler's regulatory capture, and fourth-branch accountability",
                region = "Policy Design & Regulation",
                dateLabel = "1934 – Present · Delegated Legislation & Regulatory Capture",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Why do elected parliaments hand sweeping power over banks, stock markets, telecom spectrum, and AI safety to unelected specialist agencies—and who watches those watchdogs?",
                overviewSummary = "Unpack the architecture of the modern Regulatory State: why technical complexity requires delegated legislation and independent regulators (RBI, SEBI, TRAI, FCC), how George Stigler's 'regulatory capture' happens, and how transparency reins regulators in.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_reg_1",
                        chapterLabel = "CHAPTER I · DELEGATED LEGISLATION",
                        heading = "Why Parliaments Delegate Technical Rule-Making",
                        dateStamp = "20th – 21st Century · The Regulatory State",
                        narrative = "Members of Parliament cannot spend six months voting on every bank capital ratio, 5G spectrum frequency band, or pharmaceutical safety tolerance. Modern states therefore rely on 'delegated legislation': Parliament passes an enabling parent Act setting broad public objectives, and delegates day-to-day technical rules, licensing, and adjudication to specialist independent regulators—such as India's RBI, SEBI, and TRAI, America's SEC and FCC, or Europe's Competition Commission. Insulating regulators from daily electoral politics reassures investors and consumers that referees will enforce rules fairly even against state-owned firms.",
                        primarySourceQuote = "The state has shifted from direct provider of goods and services to the 'regulatory state'—steering markets through independent rule-making agencies rather than rowing them directly.",
                        primarySourceAuthor = "Giandomenico Majone · From the Positive to the Regulatory State (1997)",
                        globalContextNote = "India's 1991 economic liberalization catalyzed an explosion of independent regulators—SEBI (1992), TRAI (1997), IRDAI (1999), and CCI (2002)—as private competition entered sectors previously monopolized by ministries.",
                        proScholarNote = "Constitutional courts police 'excessive delegation': in In re Delhi Laws Act (1951), India's Supreme Court held Parliament may delegate technical implementation details, but can NEVER abdicate its 'essential legislative function' of laying down core policy principles.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Specialist regulators handle fast-moving technical rules in finance, telecom, and energy that general legislatures lack the time and expertise to write line by line."
                    ),
                    StoryCard(
                        id = "gov_c_reg_2",
                        chapterLabel = "CHAPTER II · STIGLER'S REGULATORY CAPTURE",
                        heading = "When the Watchdog Starts Working for the Industry",
                        dateStamp = "George Stigler · 1971",
                        narrative = "In theory, regulators protect consumers from monopolies and fraud. Yet in a landmark 1971 paper that earned the Economics Nobel Prize, George Stigler uncovered a sobering counter-dynamic called 'Regulatory Capture.' Because concentrated giant corporations have billions at stake—while millions of ordinary consumers each lose only a few rupees per bill—industry lobbies flood agencies with technical data, hire former officials through a 'revolving door,' and quietly shape licensing rules to block smaller startups rather than protect the public.",
                        primarySourceQuote = "As a rule, regulation is acquired by the industry and is designed and operated primarily for its benefit.",
                        primarySourceAuthor = "George J. Stigler · The Theory of Economic Regulation (1971)",
                        globalContextNote = "Even more subtle than bribery is 'cultural capture' (James Kwak): regulators who share elite educational circles and technical jargon with Wall Street or Big Tech gradually adopt industry assumptions as 'common sense'—a key factor before the 2008 financial crisis.",
                        proScholarNote = "Notice Mancur Olson's Collective Action Logic (1965) operating underneath capture: small, wealthy industry associations organize cheaply and lobby relentlessly, while diffuse consumer majorities face massive coordination costs.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Regulatory capture only happens when a regulator takes an illegal cash bribe from a corporation.",
                            "Most capture is completely legal: revolving-door career incentives, asymmetric technical expertise, and relentless lobbying can tilt rules toward incumbents without a single rupee changing hands illegally."
                        ),
                        plainEnglishTakeaway = "Regulatory capture occurs when a watchdog agency gradually advances the interests of the dominant firms it supervises rather than the public it was created to protect."
                    ),
                    StoryCard(
                        id = "gov_c_reg_3",
                        chapterLabel = "CHAPTER III · TAMING THE FOURTH BRANCH",
                        heading = "How Democracies Keep Independent Regulators Accountable",
                        dateStamp = "Notice-and-Comment & Appellate Tribunals",
                        narrative = "Independent regulators pose a classic democratic puzzle: they often write rules (legislative), inspect firms (executive), and levy fines (judicial) inside one unelected agency! High-performing democracies prevent this 'fourth branch' from becoming an unaccountable technocracy through four strict guardrails: mandatory public notice-and-comment consultations before issuing regulations, cooling-off bans restricting revolving-door jobs, specialized appellate tribunals (like India's SAT and TDSAT) alongside judicial review, and regular parliamentary committee scrutiny of annual reports.",
                        globalContextNote = "The US Administrative Procedure Act (1946) pioneered formal 'notice-and-comment' rulemaking, requiring agencies to publish draft regulations publicly and give reasoned responses to citizen and consumer critiques—a model now echoed by TRAI and SEBI.",
                        proScholarNote = "India's Financial Sector Legislative Reforms Commission (FSLRC, 2013) recommended codifying uniform regulatory governance standards—including formal cost-benefit impact assessments—across all financial regulators to curb arbitrary circulars.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Public consultations, cooling-off rules, independent appellate tribunals, and parliamentary oversight keep specialist regulators accountable without sacrificing technical expertise."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_reg_1",
                        prompt = "Order these milestones in the evolution of the modern Regulatory State.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_reg_o1", "US Administrative Procedure Act formalizes public notice-and-comment rulemaking", "1946"),
                            ChronologyEventItem("gov_reg_o2", "George Stigler publishes his Nobel-winning theory of 'regulatory capture'", "1971"),
                            ChronologyEventItem("gov_reg_o3", "Post-liberalization India creates specialist statutory regulators like SEBI (1992) and TRAI (1997)", "1992 – 1997")
                        ),
                        historianExplanation = "Administrative transparency safeguards predated Stigler's capture diagnosis and the late-20th-century global rise of independent market regulators."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_reg_2",
                        prompt = "Match each regulatory-state concept with its exact institutional meaning.",
                        pairs = listOf(
                            ConceptPair("gov_reg_m1", "Delegated Legislation", "Technical rules issued by specialist agencies under broad policy authority granted by Parliament"),
                            ConceptPair("gov_reg_m2", "Regulatory Capture", "Watchdog agencies gradually writing rules that shield dominant incumbents instead of consumers"),
                            ConceptPair("gov_reg_m3", "Notice-and-Comment Rulemaking", "Requiring regulators to publish draft rules for open public critique and give reasoned replies")
                        ),
                        historianExplanation = "Understanding delegation, capture, and procedural transparency equips citizens to evaluate modern regulatory agencies critically."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_reg_3",
                        prompt = "According to George Stigler and Mancur Olson's collective-action logic, why are industry incumbents structurally more likely to capture a regulator than ordinary consumers?",
                        excerpt = "As a rule, regulation is acquired by the industry and is designed and operated primarily for its benefit.",
                        options = listOf(
                            "Because consumers are legally prohibited from submitting feedback during public consultations",
                            "Because a few giant firms have massive concentrated financial stakes and technical resources to lobby continuously, whereas millions of consumers face high coordination costs over small individual stakes",
                            "Because parliaments forbid regulators from imposing fines on corporations",
                            "Because independent regulators are directly elected by shareholders in annual corporate votes"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Concentrated benefits versus diffuse costs create asymmetric lobbying power—making open public consultations, consumer advocacy groups, and cooling-off rules vital counterweights.",
                        distractorNudges = mapOf(
                            0 to "Notice-and-comment processes explicitly invite consumers too, yet organizing diffuse citizens is far harder than organizing five giant firms.",
                            2 to "Regulators possess substantial statutory fining powers—capture shapes how aggressively or selectively those powers are drafted and enforced.",
                            3 to "Regulators are appointed by governments under statutory rules, never elected by corporate shareholders."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Theory of Economic Regulation", "George J. Stigler (1971)", "Bell Journal of Economics classic founding the modern theory of regulatory capture."),
                    HistorianSource("From the Positive to the Regulatory State", "Giandomenico Majone (1997)", "Explains the global shift from state ownership to independent regulatory agencies."),
                    HistorianSource("Regulation in India: Design, Capacity, Performance", "Devesh Kapur & Madhav Khosla, eds. (2019)", "Authoritative comparative study of India's RBI, SEBI, TRAI, and regulatory accountability.")
                )
            ),

            // ── LESSON 4 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m1_digital_public_infra",
                eraId = "gov_mod1",
                orderInEra = 4,
                title = "Digital Public Infrastructure & E-Governance",
                subtitle = "Open interoperable rails—India Stack (UPI, DigiLocker, Aadhaar) and Estonia's X-Road—balanced against exclusion errors and privacy safeguards",
                region = "Digital Public Infrastructure",
                dateLabel = "2001 – Present · Estonia X-Road & India Stack DPI",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "How did open, public digital protocols let a street vendor accept zero-fee instant payments—and what happens when a biometric glitch locks a hungry citizen out of rations?",
                overviewSummary = "Analyze the architecture of Digital Public Infrastructure (DPI): compare Estonia's decentralized X-Road and India Stack (UPI, DigiLocker, Aadhaar) against real-world exclusion errors, digital divides, and consent-first privacy design.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_dpi_1",
                        chapterLabel = "CHAPTER I · OPEN DIGITAL RAILS",
                        heading = "How DPI Differs From Private Tech Monopolies",
                        dateStamp = "Estonia X-Road (2001) & India UPI (2016)",
                        narrative = "Just as public highways and postal addresses let every private business and citizen connect without paying a private toll-monopoly, 'Digital Public Infrastructure' (DPI) builds open, interoperable digital rails for identity, instant payments, and verified data exchange. Estonia pioneered this architecture in 2001 with X-Road—a decentralized encrypted backbone letting citizens file taxes in three minutes while seeing every official who ever viewed their record. India scaled DPI to over a billion people via India Stack: Aadhaar identity, DigiLocker documents, and UPI instant payments.",
                        primarySourceQuote = "Digital Public Infrastructure treats foundational identity, payments, and data exchange as open, interoperable public rails—allowing both governments and private innovators to build inclusively on top.",
                        primarySourceAuthor = "G20 New Delhi Leaders' Declaration · DPI Framework (2023)",
                        globalContextNote = "Brazil's Pix instant-payment rail (launched 2020) and India's UPI (2016) transformed financial inclusion at continental scale, slashing remittance fees and letting street merchants build verifiable credit histories.",
                        proScholarNote = "Architecturally, UPI succeeded because it combined public governance (NPCI) with open, interoperable APIs—preventing closed 'walled gardens' where one private wallet locks users in and extracts monopoly fees.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        plainEnglishTakeaway = "Digital Public Infrastructure provides open, low-cost public digital rails—like UPI and X-Road—that expand financial inclusion without trapping citizens in private monopolies."
                    ),
                    StoryCard(
                        id = "gov_c_dpi_2",
                        chapterLabel = "CHAPTER II · SLASHING LEAKAGE VS. EXCLUSION ERRORS",
                        heading = "The Two Errors Every Welfare Designer Must Balance",
                        dateStamp = "Direct Benefit Transfers & Field Audits",
                        narrative = "Before digital direct transfers, paper welfare systems suffered severe 'inclusion errors' and leakage: ghost beneficiaries and middlemen siphoned subsidies before cash reached poor families. Digital Direct Benefit Transfers (DBT) dramatically cut ghost rolls and sped up relief during crises like COVID-19. Yet economists Jean Drèze and Reetika Khera documented an equally painful counterpart—'exclusion errors': when worn fingerprints of elderly manual laborers fail biometric scanners or rural mobile networks drop out, genuinely eligible families can be denied life-saving rations or pensions.",
                        primarySourceQuote = "Technology can reduce corruption and streamline delivery, but only when paired with robust offline fallbacks so no genuine beneficiary is ever denied food or pension by a machine error.",
                        primarySourceAuthor = "Jean Drèze & Reetika Khera · Social Protection & Biometric Field Studies (2017)",
                        globalContextNote = "In K. S. Puttaswamy (Aadhaar, 2018), India's Supreme Court upheld Aadhaar for welfare subsidies while explicitly forbidding denial of essential benefits to children or genuine citizens solely because of biometric authentication failure.",
                        proScholarNote = "Public-policy analysts frame this as Type I vs. Type II welfare errors: minimizing inclusion leakage (paying an ineligible ghost) must NEVER blindly maximize exclusion harm (starving an eligible citizen)—requiring low-friction offline overrides.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Digitizing a government service automatically eliminates corruption and guarantees universal access overnight.",
                            "Digital rails slash middleman friction, yet without offline fallbacks, grievance redressal, and connectivity for rural and elderly citizens, tech-only mandates can trade leakage for silent exclusion."
                        ),
                        plainEnglishTakeaway = "Smart e-governance uses digital rails to cut leakage while keeping mandatory offline fallbacks so a network outage or faded fingerprint never denies a citizen's rights."
                    ),
                    StoryCard(
                        id = "gov_c_dpi_3",
                        chapterLabel = "CHAPTER III · PRIVACY-BY-DESIGN & CONSENT",
                        heading = "Building Trustworthy Digital States",
                        dateStamp = "Estonia's Data Tracker & India's Account Aggregator",
                        narrative = "For citizens to trust digital public rails, convenience alone is never enough—architecture must embed 'privacy-by-design' from day one. Estonia's X-Road avoids a single centralized master database; data stays distributed across agencies, every query is cryptographically logged, and citizens can audit which doctor or police officer accessed their file and challenge unauthorized snooping. Paired with granular consent managers (like India's Account Aggregator), open-source security audits, and independent data-protection regulators, DPI can empower citizens instead of enabling mass surveillance.",
                        globalContextNote = "The UN Development Programme (UNDP) and World Bank now champion 'Safe and Inclusive DPI Safeguards,' urging adopting countries across Africa and Southeast Asia to enact data-protection laws BEFORE mandating digital IDs.",
                        proScholarNote = "Notice the structural contrast: centralized, unlogged data lakes magnify breach and surveillance risks, whereas federated, purpose-limited, citizen-auditable exchanges honor Puttaswamy's proportionality and data-minimization rules.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Trustworthy DPI pairs convenience with privacy-by-design—distributed databases, explicit citizen consent, transparent access logs, and independent data watchdogs."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_dpi_1",
                        prompt = "Order these milestones of global Digital Public Infrastructure chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_dpi_o1", "Estonia launches X-Road, pioneering decentralized encrypted e-governance", "2001"),
                            ChronologyEventItem("gov_dpi_o2", "India launches UPI open-protocol real-time payments at population scale", "2016"),
                            ChronologyEventItem("gov_dpi_o3", "G20 New Delhi Declaration endorses global Digital Public Infrastructure principles", "2023")
                        ),
                        historianExplanation = "Estonia's decentralized e-state and India's population-scale open payment protocols forged the global DPI blueprint now adopted worldwide."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_dpi_2",
                        prompt = "Match each e-governance concept with its exact design meaning.",
                        pairs = listOf(
                            ConceptPair("gov_dpi_m1", "Digital Public Infrastructure", "Open, interoperable public digital rails for identity, payments, and consent-based data"),
                            ConceptPair("gov_dpi_m2", "Exclusion Error", "A genuinely eligible citizen being wrongfully denied welfare due to biometric or network failure"),
                            ConceptPair("gov_dpi_m3", "Estonia's X-Road Audit Log", "Cryptographic transparency letting citizens see and challenge every official who viewed their data")
                        ),
                        historianExplanation = "Evaluating DPI honestly means celebrating open interoperability while designing aggressively against exclusion and surveillance."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_dpi_3",
                        prompt = "Why did India's Supreme Court (2018) and welfare scholars emphasize mandatory offline fallbacks alongside biometric Direct Benefit Transfers?",
                        excerpt = "Technology can reduce corruption and streamline delivery, but only when paired with robust offline fallbacks so no genuine beneficiary is ever denied food or pension by a machine error.",
                        options = listOf(
                            "Because digital payments always cost more in transaction fees than paper checks",
                            "Because eliminating 'inclusion leakage' (ghosts) must not come at the price of catastrophic 'exclusion errors' when elderly manual laborers face worn fingerprints or rural network outages",
                            "Because Estonia's X-Road banned all biometric authentication in Europe in 2001",
                            "Because open APIs prevent private banks from participating in public payment networks"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Balanced welfare architecture cuts middleman leakage with digital verification while guaranteeing human-backed offline overrides so technology serves vulnerable citizens rather than locking them out.",
                        distractorNudges = mapOf(
                            0 to "Open protocols like UPI and Pix dramatically LOWER transaction costs compared to cash or paper checks.",
                            2 to "Estonia uses cryptographic digital ID cards and distributed logs—its lesson is privacy-by-design, not banning digital IDs.",
                            3 to "Open interoperable APIs actively ENABLE hundreds of private banks and apps to plug in competitively."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("e-Estonia & X-Road Architecture", "Estonian Information System Authority (2001 – Present)", "Global benchmark for decentralized, citizen-auditable digital public exchange."),
                    HistorianSource("The India Stack & DPI Framework", "Nandan Nilekani & G20 DPI Task Force (2023)", "Details open interoperable public rails for identity, UPI payments, and data consent."),
                    HistorianSource("Aadhaar and Social Protection Field Evaluations", "Jean Drèze & Reetika Khera (2017)", "Empirical analysis highlighting exclusion errors and the necessity of offline welfare safeguards.")
                )
            )
        )
    )

    val module2 = HistoricalEra(
        id = "gov_mod2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Budgets & Accountability",
        subtitle = "Public Finance, Transparency & Citizen Power",
        dateRange = "1921 – Present",
        bannerResId = null,
        artifactName = "Public Purse Ledger & Jan Sunwai Social Audit Charter",
        artifactOrigin = "Public Finance & Civic Transparency · 1921 – Present",
        artifactDescription = "Following the money and empowering citizens: reading national budgets, Klitgaard's corruption equation, Singapore's CPIB and Hong Kong's ICAC, MKSS Jan Sunwais, and Putnam's social capital.",
        lessons = listOf(
            // ── LESSON 5 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m2_follow_the_budget",
                eraId = "gov_mod2",
                orderInEra = 1,
                title = "How to Read a National Budget Like a Pro",
                subtitle = "Revenue vs. capital expenditure, fiscal vs. primary deficit, Consolidated Fund, FRBM rules, and parliamentary budget scrutiny",
                region = "Public Finance & Budgets",
                dateLabel = "1921 – Present · Acworth, FRBM & Parliamentary Purse",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "When a Finance Minister unveils a trillion-dollar budget, how can you tell in five minutes whether the government is investing in future growth or borrowing just to pay yesterday's bills?",
                overviewSummary = "Decode public finance like a policy pro: distinguish revenue from capital expenditure, fiscal from primary deficit, Consolidated from Contingency Funds, FRBM fiscal rules, and the parliamentary budget guillotine.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_bud_1",
                        chapterLabel = "CHAPTER I · REVENUE VS. CAPITAL SPENDING",
                        heading = "Everyday Upkeep vs. Long-Term Asset Creation",
                        dateStamp = "Public Finance Architecture",
                        narrative = "Every national budget splits spending into two revealing buckets. 'Revenue Expenditure' covers recurring day-to-day running costs—salaries, pensions, subsidies, and interest payments—which keep the state running today without creating permanent physical assets. 'Capital Expenditure' (CapEx) builds durable productive assets—highways, metros, power grids, ports, and public research labs—or reduces public debt. Economists watch the CapEx-to-Revenue ratio closely because a rupee borrowed for high-return infrastructure generates future tax revenue, whereas borrowing solely to fund routine consumption drains future generations.",
                        primarySourceQuote = "No tax shall be levied or collected except by authority of law... no money shall be withdrawn from the Consolidated Fund except under appropriation made by law.",
                        primarySourceAuthor = "Constitution of India · Articles 265 & 114 (Public Purse Principle)",
                        globalContextNote = "The 1921 Acworth Committee separated India's Railway Budget from the General Budget to bring commercial accounting rigor to mega-infrastructure (re-merged in 2017 to unify modern multimodal transport planning).",
                        proScholarNote = "Beware a classic subtlety: hiring skilled doctors or teachers counts as 'Revenue Expenditure' in accounting ledgers, yet investments in human capital (health and education) can yield higher long-term social returns than poorly chosen concrete bridges.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Revenue spending pays routine upkeep like salaries and interest; Capital spending builds lasting assets—and healthy budgets balance human services with productive investment."
                    ),
                    StoryCard(
                        id = "gov_c_bud_2",
                        chapterLabel = "CHAPTER II · FISCAL DEFICIT, PRIMARY DEFICIT & FRBM",
                        heading = "Decoding the Two Deficit Numbers That Move Markets",
                        dateStamp = "FRBM Act · 2003 & Global Fiscal Rules",
                        narrative = "Two numbers dominate every budget broadcast. 'Fiscal Deficit' is the government's total borrowing requirement for the year—total spending minus all non-debt receipts. Subtracting interest payments on OLD debt gives the 'Primary Deficit': if Primary Deficit is zero, the government is only borrowing to pay past interest; if it is high, current policies are digging a deeper hole. To stop pre-election spending sprees from triggering debt crises, over 90 countries—including India's 2003 FRBM Act and the EU's Maastricht rules—adopted statutory fiscal-responsibility targets with crisis escape clauses.",
                        primarySourceQuote = "The Central Government shall take appropriate measures to reduce the fiscal deficit and revenue deficit so as to build up adequate revenue surplus and ensure inter-generational equity in fiscal management.",
                        primarySourceAuthor = "Fiscal Responsibility and Budget Management (FRBM) Act · Preamble (2003)",
                        globalContextNote = "The 2017 N. K. Singh FRBM Review Committee recommended anchoring fiscal policy in a transparent Debt-to-GDP glide path alongside an independent Fiscal Council—similar to the UK's Office for Budget Responsibility (OBR) and the US Congressional Budget Office (CBO).",
                        proScholarNote = "Remember Keynes's counter-cyclical insight: during a severe recession or pandemic (like 2020), temporarily widening the fiscal deficit via legal escape clauses prevents economic collapse—provided governments consolidate back once growth recovers.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "A national budget works identically to a household credit card, so any fiscal deficit is always reckless and bad.",
                            "Unlike a household, a growing sovereign nation taxes a rising GDP over decades: moderate deficits financing productive infrastructure or cushioning recessions can be sustainable, whereas chronic primary deficits funding waste spark inflation and debt traps."
                        ),
                        plainEnglishTakeaway = "Fiscal deficit shows total borrowing; Primary deficit strips out old interest to reveal whether today's budget is living within its means."
                    ),
                    StoryCard(
                        id = "gov_c_bud_3",
                        chapterLabel = "CHAPTER III · THE POWER OF THE PURSE",
                        heading = "Consolidated Fund, Demands for Grants & The Guillotine",
                        dateStamp = "Parliamentary Financial Control",
                        narrative = "Democracy began with 'no taxation without representation.' Every rupee of taxes flows into the 'Consolidated Fund,' and the executive cannot withdraw a single rupee without Parliament's statutory Appropriation Act (while a small 'Contingency Fund' handles sudden disasters pending rapid parliamentary approval). Yet in practice, parliaments often run out of debate days and apply the 'Budget Guillotine'—putting dozens of unexamined ministries' Demands for Grants to a single mass vote at 6 p.m., weakening real legislative control unless Standing Committees scrutinize line items beforehand.",
                        globalContextNote = "Sweden and the United States grant legislative budget committees independent non-partisan economists (like the US CBO) so lawmakers can audit executive revenue forecasts rather than relying solely on the Finance Ministry's numbers.",
                        proScholarNote = "Watch out for 'off-budget borrowings'—when governments instruct state-owned enterprises to borrow on their behalf so liabilities stay hidden outside the headline fiscal deficit, undermining budget transparency until auditors like the CAG expose them.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Legislative control over the Consolidated Fund is democracy's fiscal anchor—yet mass 'guillotine' votes show why rigorous pre-vote committee scrutiny matters."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_bud_1",
                        prompt = "Sequence these landmarks in Indian and comparative public-finance governance.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_bud_o1", "Acworth Committee restructures railway and general public budgeting for commercial accountability", "1921"),
                            ChronologyEventItem("gov_bud_o2", "India enacts the FRBM Act embedding statutory fiscal-deficit discipline and escape clauses", "2003"),
                            ChronologyEventItem("gov_bud_o3", "N. K. Singh FRBM Review Committee proposes a Debt-to-GDP anchor and independent Fiscal Council", "2017")
                        ),
                        historianExplanation = "Public finance evolved from separating commercial budgets to statutory fiscal targets and modern independent fiscal-monitoring councils."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_bud_2",
                        prompt = "Match each national-budget term with its precise fiscal definition.",
                        pairs = listOf(
                            ConceptPair("gov_bud_m1", "Primary Deficit", "Fiscal deficit minus interest payments on accumulated past government debt"),
                            ConceptPair("gov_bud_m2", "Capital Expenditure", "Spending that creates durable physical/productive assets or reduces public liabilities"),
                            ConceptPair("gov_bud_m3", "Budget Guillotine", "Procedural cutoff voting all remaining unexamined ministry grants together when debate time expires")
                        ),
                        historianExplanation = "Knowing these three terms lets any citizen dissect a national budget speech within minutes."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_bud_3",
                        prompt = "Why do parliamentary auditors and fiscal watchdogs criticize heavy reliance on the 'Budget Guillotine' and 'off-budget borrowings'?",
                        excerpt = "No money shall be withdrawn from the Consolidated Fund except under appropriation made by law.",
                        options = listOf(
                            "Because the Budget Guillotine illegally raises income tax rates without presidential assent",
                            "Because voting dozens of ministries' grants without floor debate and hiding state borrowing inside public enterprises hollow out genuine legislative oversight over the public purse",
                            "Because the Consolidated Fund is restricted strictly to emergency disaster relief",
                            "Because FRBM laws forbid governments from ever building capital infrastructure"
                        ),
                        correctIndex = 1,
                        historianExplanation = "True power of the purse requires both transparent accounting (no hidden off-budget debt) and genuine line-by-line scrutiny by committees and lawmakers before funds are appropriated.",
                        distractorNudges = mapOf(
                            0 to "Taxation requires the separate Finance Bill; the guillotine rushes expenditure Demands for Grants without debate.",
                            2 to "Sudden emergency advances use the Contingency Fund; the Consolidated Fund holds main national revenues and spending.",
                            3 to "FRBM actually encourages shifting spending TOWARD productive capital infrastructure while curbing revenue deficits."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Report of the East India Railway Committee (Acworth Committee)", "Sir William Acworth (1921)", "Historic milestone in public-sector commercial budgeting and accountability."),
                    HistorianSource("Fiscal Responsibility and Budget Management (FRBM) Act & 2017 Review", "Government of India / N. K. Singh Committee (2003 & 2017)", "Statutory architecture of fiscal deficits, debt anchors, and escape clauses."),
                    HistorianSource("Public Finance in Theory and Practice", "Richard A. Musgrave & Peggy B. Musgrave (1989)", "Foundational textbook on budgeting, public goods, and fiscal accountability.")
                )
            ),

            // ── LESSON 6 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m2_corruption_transparency",
                eraId = "gov_mod2",
                orderInEra = 2,
                title = "Corruption, Rent-Seeking & Institutional Antidotes",
                subtitle = "Robert Klitgaard's equation (C = M + D − A), rent-seeking & cronyism, Singapore's CPIB vs. Hong Kong's ICAC vs. Lokpal, and whistleblower shields",
                region = "Anti-Corruption & Oversight",
                dateLabel = "1952 – Present · Klitgaard, CPIB, ICAC & Lokpal",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "How did Hong Kong and Singapore transform from notoriously corrupt ports in the 1950s–70s into global benchmarks of clean governance—while dozens of other anti-corruption agencies failed?",
                overviewSummary = "Treat corruption as an institutional design problem rather than just personal morality: apply Robert Klitgaard's equation, diagnose rent-seeking, compare Singapore's CPIB, Hong Kong's ICAC, and India's Lokpal, and examine whistleblower protection.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_cor_1",
                        chapterLabel = "CHAPTER I · KLITGAARD'S EQUATION",
                        heading = "Corruption = Monopoly + Discretion − Accountability",
                        dateStamp = "Robert Klitgaard · 1988",
                        narrative = "Public-policy scholar Robert Klitgaard distilled decades of anti-corruption failures into one unforgettable institutional formula: Corruption = Monopoly + Discretion − Accountability (C = M + D − A). Whenever a single official holds a monopoly over an essential permit, exercises wide unchecked discretion over who gets approved, and faces weak transparency or slow courts, bribery becomes structurally predictable. Economists call exploiting state barriers for unearned profit 'rent-seeking'—whether a clerk charging speed-money or a crony tycoon lobbying for rigged mineral licenses.",
                        primarySourceQuote = "Corruption equals monopoly plus discretion minus accountability.",
                        primarySourceAuthor = "Robert Klitgaard · Controlling Corruption (1988)",
                        globalContextNote = "Sweden invented the world's first parliamentary 'Ombudsman' (Justitieombudsman) in 1809 to investigate citizen complaints against bureaucratic abuse—a model that later inspired India's Lokpal and Lokayuktas Act (2013).",
                        proScholarNote = "Notice how Klitgaard's formula predicts real fixes: introducing competitive online portals reduces Monopoly (M), transparent objective scoring slashes Discretion (D), and open procurement plus independent audits raises Accountability (A).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Corruption thrives structurally wherever monopoly power meets unchecked discretion and weak oversight—so fixing incentives beats merely lecturing officials to be honest."
                    ),
                    StoryCard(
                        id = "gov_c_cor_2",
                        chapterLabel = "CHAPTER II · CPIB, ICAC & LOKPAL",
                        heading = "Why Some Anti-Corruption Agencies Succeed and Others Stall",
                        dateStamp = "Singapore (1952), Hong Kong (1974) & India (2013)",
                        narrative = "In 1973, Hong Kong police corruption was so entrenched that a fugitive chief superintendent fled with millions while streets erupted in protest. Rather than creating a toothless panel under police control, Hong Kong launched the Independent Commission Against Corruption (ICAC) in 1974—paired with Singapore's CPIB (1952)—built on a famous three-pronged strategy: rigorous independent Investigation, systemic Prevention (redesigning vulnerable workflows), and public Community Education. By contrast, anti-corruption watchdogs across many countries stall when starved of independent prosecutors, investigative budgets, or political backing.",
                        primarySourceQuote = "Fighting corruption requires three equal pillars: enforcement to catch the corrupt, prevention to close systemic loopholes, and public education to shift civic norms.",
                        primarySourceAuthor = "Hong Kong Independent Commission Against Corruption (ICAC) · Founding Charter (1974)",
                        globalContextNote = "Georgia's 2004 traffic-police overhaul and Ukraine's open-source ProZorro public procurement platform (2016) similarly slashed everyday bribery by eliminating discretionary cash checkpoints and publishing every contract bid online.",
                        proScholarNote = "Political scientist Bo Rothstein explains why anti-corruption fails as a 'collective action problem': when citizens believe everyone else is bribing, honest officials feel like suckers—requiring a visible 'big bang' signal of impartial enforcement at the top to flip expectations.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Creating a new anti-corruption agency with harsh prison sentences is enough to wipe out corruption.",
                            "Without operational independence, simplified transparent rules (lowering Monopoly + Discretion), and swift impartial courts, an anti-corruption agency either sits idle or becomes a weapon used selectively against political opponents."
                        ),
                        plainEnglishTakeaway = "Successful watchdogs like ICAC and CPIB combine fearless independent investigation with redesigning opaque workflows so bribery opportunities vanish."
                    ),
                    StoryCard(
                        id = "gov_c_cor_3",
                        chapterLabel = "CHAPTER III · WHISTLEBLOWERS & OPEN CONTRACTING",
                        heading = "Protecting Insiders Who Expose Hidden Rot",
                        dateStamp = "Open Data & Whistleblower Shields",
                        narrative = "Complex procurement fraud and crony bid-rigging rarely leave footprints visible from outside a ministry—almost half of major public-sector frauds are uncovered by honest insiders known as 'whistleblowers.' Yet without ironclad identity protection, anti-retaliation remedies, and secure independent reporting channels, insiders face transfers, harassment, or worse. Modern integrity systems therefore pair strong whistleblower laws with 'Open Contracting': publishing every public tender, winning bidder, beneficial owner, and milestone disbursement online in machine-readable formats so journalists and citizens audit spending in real time.",
                        globalContextNote = "India enacted the Whistle Blowers Protection Act (2014) following the murder of NHAI highway engineer Satyendra Dubey (2003), while the EU's 2019 Whistleblower Directive mandated confidential internal and external reporting shields across all member states.",
                        proScholarNote = "Open Contracting Data Standards (OCDS) show that simply exposing 'single-bidder tenders' and beneficial company ownership registries deters crony procurement far more reliably than ex-post criminal trials years after money disappears.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Protecting courageous insiders and publishing every public contract openly online turn hidden crony deals into auditable public records."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_cor_1",
                        prompt = "Order these institutional landmarks in anti-corruption governance chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_cor_o1", "Singapore establishes the Corrupt Practices Investigation Bureau (CPIB)", "1952"),
                            ChronologyEventItem("gov_cor_o2", "Hong Kong creates the three-pronged Independent Commission Against Corruption (ICAC)", "1974"),
                            ChronologyEventItem("gov_cor_o3", "Robert Klitgaard publishes Controlling Corruption formulating C = M + D − A", "1988")
                        ),
                        historianExplanation = "Pioneering institutional breakthroughs in Singapore and Hong Kong provided the empirical bedrock for Klitgaard's structural theory of corruption."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_cor_2",
                        prompt = "Match each anti-corruption concept with its exact analytical mechanism.",
                        pairs = listOf(
                            ConceptPair("gov_cor_m1", "Rent-Seeking", "Lobbying or bribing for artificial state monopolies and rigged licenses rather than creating new value"),
                            ConceptPair("gov_cor_m2", "Ombudsman / Lokpal", "An independent statutory office empowered to investigate citizen grievances and official maladministration"),
                            ConceptPair("gov_cor_m3", "ICAC Three-Pronged Model", "Pairing independent investigation with workflow prevention and public civic education")
                        ),
                        historianExplanation = "Lasting integrity requires aligning structural workflow reform with independent oversight and public transparency."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_cor_3",
                        prompt = "Using Robert Klitgaard's equation (Corruption = Monopoly + Discretion − Accountability), why did Ukraine's open-source ProZorro procurement portal dramatically reduce bid-rigging?",
                        excerpt = "Corruption equals monopoly plus discretion minus accountability.",
                        options = listOf(
                            "Because it granted cabinet ministers wider unchecked discretion to pick favored contractors secretly",
                            "Because opening tenders to competitive bidding reduced Monopoly, standardized scoring curbed Discretion, and publishing every bid online massively raised Accountability",
                            "Because it abolished all public infrastructure contracts nationwide",
                            "Because it exempted state-owned enterprises from judicial review and audits"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Open e-procurement attacks all three variables of Klitgaard's equation simultaneously—shrinking monopoly and arbitrary discretion while multiplying public accountability.",
                        distractorNudges = mapOf(
                            0 to "Increasing secret discretion raises D in Klitgaard's equation, which INCREASES corruption rather than curbing it.",
                            2 to "ProZorro reformed how public contracts are bid and audited; it did not cancel public procurement.",
                            3 to "Transparency works by expanding public and judicial auditability, never exempting public firms."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Controlling Corruption", "Robert Klitgaard (1988)", "Classic institutional analysis introducing the C = M + D − A formula."),
                    HistorianSource("Corruption and State Politics / ICAC Institutional Model", "Jon S. T. Quah (2011)", "Comparative analysis of Singapore's CPIB, Hong Kong's ICAC, and Asian anti-corruption agencies."),
                    HistorianSource("The Quality of Government", "Bo Rothstein (2011)", "Explains impartial administration and why systemic corruption acts as a collective-action trap.")
                )
            ),

            // ── LESSON 7 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m2_social_audits_citizens",
                eraId = "gov_mod2",
                orderInEra = 3,
                title = "Bottom-Up Accountability: Social Audits & Citizen Voice",
                subtitle = "Albert Hirschman's Exit, Voice, and Loyalty, Rajasthan's MKSS Jan Sunwai movement, MGNREGA social audits, and India's RTI revolution",
                region = "Social Audits & Citizen Voice",
                dateLabel = "1970 – 2005 · Hirschman, MKSS & Right to Information",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "How did ordinary village laborers in Rajasthan—armed only with photocopied muster rolls and a village microphone—expose fake public works and spark a nationwide transparency revolution?",
                overviewSummary = "Discover how citizens hold the state accountable from below: master Albert Hirschman's Exit, Voice, and Loyalty framework, trace Rajasthan's MKSS Jan Sunwai social audits, and see how citizen voice birthed India's 2005 RTI Act and MGNREGA audits.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_soc_1",
                        chapterLabel = "CHAPTER I · EXIT, VOICE & LOYALTY",
                        heading = "Why Citizens Need 'Voice' When They Cannot 'Exit'",
                        dateStamp = "Albert O. Hirschman · 1970",
                        narrative = "When a private restaurant serves bad food, customers exercise 'Exit'—they simply walk across the street to a rival cafe. Yet what happens when your local public hospital, village school, or water utility fails? Poor families rarely have money to exit into expensive private alternatives. In his classic Exit, Voice, and Loyalty (1970), economist Albert Hirschman showed that public services improve only when citizens possess effective 'Voice'—institutional channels to complain, inspect records, and demand repair—and warned that when wealthy elites exit to private schools and clinics, public Voice collapses.",
                        primarySourceQuote = "Exit belongs to the former realm of economics, voice to the latter realm of politics... voice is any attempt at all to change, rather than to escape from, an objectionable state of affairs.",
                        primarySourceAuthor = "Albert O. Hirschman · Exit, Voice, and Loyalty (1970)",
                        globalContextNote = "World Bank's landmark 2004 World Development Report ('Making Services Work for Poor People') built directly on Hirschman, calling bottom-up citizen feedback the 'short route of accountability' compared to slow five-year election cycles.",
                        proScholarNote = "Hirschman's sharpest warning is the 'elite exit trap': once affluent middle-class families exit public schools or buses for private ones, the most articulate political voices disappear—leaving public services starved of pressure and funding.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Where citizens cannot simply switch providers ('Exit'), public services improve only through strong, protected 'Voice'—citizen inspection and feedback."
                    ),
                    StoryCard(
                        id = "gov_c_soc_2",
                        chapterLabel = "CHAPTER II · THE JAN SUNWAI BREAKTHROUGH",
                        heading = "MKSS & Reading the Ledger Out Loud in the Village Square",
                        dateStamp = "Rajasthan · Dec 1994 – 2005",
                        narrative = "In December 1994, rural workers organized by Mazdoor Kisan Shakti Sangathan (MKSS)—led by Aruna Roy, Nikhil Dey, and Shankar Singh—pioneered a disarmingly powerful democratic invention in Bhim tehsil, Rajasthan: the 'Jan Sunwai' (public hearing / social audit). After fighting for copies of official muster rolls and construction bills, villagers read every line aloud in the open square: 'Here the ledger claims a school wall was built for two lakh rupees—stand up if you worked on it!' Ghost names and non-existent bridges crumbled instantly in broad daylight.",
                        primarySourceQuote = "Hamara Paisa, Hamara Hisab! (Our Money, Our Accounts!)—The right to know is the right to live.",
                        primarySourceAuthor = "Mazdoor Kisan Shakti Sangathan (MKSS) · Rajasthan Jan Sunwai Movement (1994 – 1996)",
                        globalContextNote = "MKSS's grassroots demand for muster rolls directly catalyzed India's transformative Right to Information (RTI) Act (2005)—and inspired Section 17 of MGNREGA (2005), embedding mandatory statutory social audits by the Gram Sabha.",
                        proScholarNote = "Notice why social audits differ from traditional Comptroller General (CAG) financial audits: a remote auditor checks whether a paper receipt matches a voucher, whereas villagers standing beside the road immediately spot whether the gravel road actually exists.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Ordinary rural citizens lack the technical accounting degrees needed to audit government spending.",
                            "MKSS proved the opposite: you need zero MBA to verify whether a village handpump works, whether dead people are listed on wage rolls, or whether a promised dispensary wall was actually built."
                        ),
                        plainEnglishTakeaway = "Rajasthan's MKSS Jan Sunwais proved that reading public bills aloud before local villagers exposes ghost works faster than distant paper audits alone."
                    ),
                    StoryCard(
                        id = "gov_c_soc_3",
                        chapterLabel = "CHAPTER III · INSTITUTIONALIZING CITIZEN VOICE",
                        heading = "Scaling Social Audits Without Losing Independence",
                        dateStamp = "Andhra Pradesh SSAAT & Global Participatory Audits",
                        narrative = "Can grassroots social audits scale across tens of millions of citizens without being captured by the very local officials being audited? Andhra Pradesh and Telangana pioneered an answer: the Society for Social Audit, Accountability and Transparency (SSAAT)—an independent, state-funded unit training local rural youth as social auditors to verify MGNREGA works before public Gram Sabhas, recovering crores in siphoned wages. Across the globe—from Citizen Report Cards in Bengaluru (Samuel Paul, 1993) to Uganda's public school-grant newspaper notices—information plus organized local voice transforms public delivery.",
                        globalContextNote = "In Uganda, economists Ritva Reinikka and Jakob Svensson showed that simply publishing local school capitation grants in newspapers and posting them on school doors raised funds actually reaching classrooms from roughly 20% to over 80%.",
                        proScholarNote = "Research by Jonathan Fox ('Social Accountability: What Does the Evidence Really Say?', 2015) distinguishes 'tactical' transparency (dumping raw PDFs online) from 'strategic' accountability—pairing clear information with legal enforcement teeth and protection for citizen auditors.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Bottom-up accountability succeeds when open information is paired with independent citizen audits and real legal consequences for exposed discrepancies."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_soc_1",
                        prompt = "Sequence these milestones in bottom-up citizen accountability chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_soc_o1", "Albert Hirschman publishes Exit, Voice, and Loyalty analyzing economic exit vs. political voice", "1970"),
                            ChronologyEventItem("gov_soc_o2", "MKSS holds landmark rural Jan Sunwai public hearings in Rajasthan exposing ghost muster rolls", "1994"),
                            ChronologyEventItem("gov_soc_o3", "India enacts the Right to Information (RTI) Act and MGNREGA mandatory Gram Sabha social audits", "2005")
                        ),
                        historianExplanation = "Hirschman's conceptual framework anticipated grassroots breakthroughs like MKSS's Jan Sunwais, which directly shaped India's 2005 RTI and MGNREGA accountability architecture."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_soc_2",
                        prompt = "Match each citizen-accountability concept with its exact mechanism.",
                        pairs = listOf(
                            ConceptPair("gov_soc_m1", "Elite Exit Trap", "Wealthier citizens abandoning public schools/clinics for private options, draining political pressure for reform"),
                            ConceptPair("gov_soc_m2", "Jan Sunwai (Social Audit)", "Reading official bills and wage rolls aloud in an open community hearing to verify physical reality"),
                            ConceptPair("gov_soc_m3", "Strategic Accountability", "Pairing accessible public data with organized citizen voice and enforceable administrative follow-up")
                        ),
                        historianExplanation = "Information becomes transformative when citizens possess both the legal right to inspect records and real institutional channels to demand repair."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_soc_3",
                        prompt = "Why does a village Social Audit (Jan Sunwai) uncover fraud that a traditional centralized paper-voucher audit often misses?",
                        excerpt = "Voice is any attempt at all to change, rather than to escape from, an objectionable state of affairs.",
                        options = listOf(
                            "Because social audits replace courts and impose direct criminal prison sentences on the village square",
                            "Because a distant paper audit can confirm receipts add up mathematically, whereas local residents immediately verify whether promised workers were paid and physical assets actually exist",
                            "Because centralized auditors are legally forbidden from inspecting public works budgets",
                            "Because social audits require every villager to pass a chartered accountancy examination first"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Paper vouchers can be forged to look mathematically spotless on a capital desk; verifying them face-to-face with the community on the ground exposes phantom projects immediately.",
                        distractorNudges = mapOf(
                            0 to "Social audits expose discrepancies publicly and trigger administrative recovery or legal action—they do not substitute for criminal courts.",
                            2 to "Constitutional auditors like the CAG DO audit public works; social audits complement top-down financial audits with ground truth.",
                            3 to "MKSS's breakthrough showed ordinary workers need no formal accounting degree to verify lived village realities."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Exit, Voice, and Loyalty", "Albert O. Hirschman (1970)", "Foundational treatise contrasting market exit with political voice in organizations and states."),
                    HistorianSource("The RTI Story: Power to the People", "Aruna Roy & MKSS Collective (2018)", "Firsthand history of Rajasthan's Jan Sunwais and India's 2005 Right to Information movement."),
                    HistorianSource("Social Accountability: What Does the Evidence Really Say?", "Jonathan A. Fox (2015)", "World Development synthesis distinguishing tactical data dumps from strategic accountability.")
                )
            ),

            // ── LESSON 8 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m2_civil_society_media",
                eraId = "gov_mod2",
                orderInEra = 4,
                title = "The Fourth Estate, Civil Society & Social Capital",
                subtitle = "Tocqueville & Robert Putnam's Social Capital, investigative journalism, NGOs & think tanks, and the line between advocacy and capture",
                region = "Civil Society & Fourth Estate",
                dateLabel = "1835 – Present · Tocqueville, Putnam & The Fourth Estate",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Why do two regions operating under the exact same constitution and budget formulas often achieve wildly different schools, hospitals, and civic trust?",
                overviewSummary = "Explore the civic ecosystem sustaining governance beyond state offices: Alexis de Tocqueville's voluntary associations, Robert Putnam's bridging vs. bonding social capital, the investigative Fourth Estate, and separating public advocacy from lobbying capture.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_civ_1",
                        chapterLabel = "CHAPTER I · TOCQUEVILLE & SOCIAL CAPITAL",
                        heading = "Why Civic Trust Makes Institutions Work",
                        dateStamp = "Tocqueville (1835) & Robert Putnam (1993 – 2000)",
                        narrative = "In 1835, French observer Alexis de Tocqueville marveled that citizens in a vibrant democracy do not wait passively for officials to fix every bridge or school—they form voluntary associations, cooperatives, and civic clubs. Studying twenty Italian regional governments with identical 1970 constitutions, political scientist Robert Putnam confirmed Tocqueville's insight in Making Democracy Work (1993): regions rich in 'Social Capital'—networks of civic trust, choirs, unions, and cooperatives—governed far more honestly and efficiently than atomized regions trapped in vertical patronage.",
                        primarySourceQuote = "In democratic countries knowledge of how to combine is the mother of all other forms of knowledge; on its progress depends that of all the others.",
                        primarySourceAuthor = "Alexis de Tocqueville · Democracy in America (1835)",
                        globalContextNote = "Ashutosh Varshney's landmark study of Indian cities (Ethnic Conflict and Civic Life, 2002) proved a striking parallel: cities with integrated inter-community trade unions, business chambers, and peace committees ('bridging civic networks') resisted communal violence far better than segregated cities.",
                        proScholarNote = "Putnam (Bowling Alone, 2000) draws a crucial line between 'Bonding Social Capital' (tight solidarity inside one exclusive tribe or clique, which can breed intolerance) and 'Bridging Social Capital' (cross-cutting trust uniting diverse groups—the true fuel of democratic governance).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Bridging social capital—cross-cutting civic associations and mutual trust—makes identical laws and budgets perform dramatically better on the ground."
                    ),
                    StoryCard(
                        id = "gov_c_civ_2",
                        chapterLabel = "CHAPTER II · THE FOURTH ESTATE",
                        heading = "Investigative Journalism as Democracy's Early-Warning Radar",
                        dateStamp = "Amartya Sen (1999) & Free Press Economics",
                        narrative = "Long nicknamed the 'Fourth Estate' alongside the three branches of government, an independent press uncovers hidden corruption, policy failures, and abuses long before five-year elections arrive. Nobel laureate Amartya Sen famously noted that no functioning multiparty democracy with an uncensored free press has ever suffered a major famine—because independent reporters expose local crop failures loudly enough to force immediate state food relief. Today, however, digital ad collapse, corporate ownership concentration, and disinformation test the economic viability of public-interest investigative reporting.",
                        primarySourceQuote = "No famine has ever taken place in the history of the world in a functioning democracy... because democratic governments have to win elections and face public criticism from an independent press.",
                        primarySourceAuthor = "Amartya Sen · Development as Freedom (1999)",
                        globalContextNote = "Public-interest newsrooms worldwide—from ProPublica and The Guardian's Scott Trust to independent Indian investigative collectives—experiment with reader-funded endowments and non-profit trusts to insulate reporting from both state ad leverage and corporate pressure.",
                        proScholarNote = "Economist Timothy Besley and Robin Burgess (2002) empirically tested Sen's thesis across Indian states: states with higher local vernacular newspaper circulation received significantly faster, larger public food and calamity relief during droughts.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Social media completely replaces the need for professional investigative journalism in holding governments accountable.",
                            "Social media amplifies outrage quickly, yet verifying complex budgets, filing months of RTI audits, protecting confidential sources, and defending libel suits require funded investigative newsrooms—without them, feeds recycle rumors rather than verified facts."
                        ),
                        plainEnglishTakeaway = "An independent, economically sustainable Fourth Estate acts as governance's early-warning radar—forcing leaders to respond before quiet crises become catastrophes."
                    ),
                    StoryCard(
                        id = "gov_c_civ_3",
                        chapterLabel = "CHAPTER III · ADVOCACY, LOBBYING & CAPTURE",
                        heading = "Drawing the Line Between Civic Voice and Secret Influence",
                        dateStamp = "Civil Society, Think Tanks & Lobbying Registries",
                        narrative = "Between the citizen and the state sits a bustling ecosystem of civil society—grassroots NGOs, labor unions, environmental groups, bar associations, and policy think tanks—who aggregate citizen concerns and feed technical research into legislatures. Yet healthy pluralism also poses a transparency challenge: when does legitimate public advocacy cross into opaque corporate or partisan capture? Mature democracies answer not by banning civil society or shutting down dissent, but through strict transparency—mandatory public lobbying registries, open funding disclosures for both corporate lobbies and NGOs, and level consultation tables.",
                        globalContextNote = "The European Union's Transparency Register and Canada's Lobbying Act require every professional lobbyist meeting senior officials to log meetings, clients, and budgets publicly—illuminating who whispers in policymakers' ears.",
                        proScholarNote = "Scholars also warn of 'GONGOs' (Government-Organized NGOs) and 'astroturfing' (corporate-funded fake grassroots campaigns)—reminding analysts to check funding transparency, internal democracy, and genuine constituency links when evaluating any civil-society voice.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Vibrant civil society strengthens policy with real-world feedback—provided open lobbying registries and transparent funding keep advocacy distinct from covert capture."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_civ_1",
                        prompt = "Order these foundational works on civil society, social capital, and the free press chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_civ_o1", "Alexis de Tocqueville praises voluntary civic associations in Democracy in America", "1835"),
                            ChronologyEventItem("gov_civ_o2", "Robert Putnam demonstrates how civic social capital drives regional governance in Making Democracy Work", "1993"),
                            ChronologyEventItem("gov_civ_o3", "Amartya Sen links an independent free press and multiparty democracy to famine prevention", "1999")
                        ),
                        historianExplanation = "Across nearly two centuries, scholars progressively demonstrated empirically how civic associations and free media make formal institutions deliver."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_civ_2",
                        prompt = "Match each civil-society concept with its exact analytical meaning.",
                        pairs = listOf(
                            ConceptPair("gov_civ_m1", "Bridging Social Capital", "Cross-cutting civic networks uniting diverse communities and boosting democratic governance"),
                            ConceptPair("gov_civ_m2", "Fourth Estate", "An independent investigative press holding public and private power accountable through verified reporting"),
                            ConceptPair("gov_civ_m3", "Astroturfing", "Well-funded corporate or partisan campaigns disguised to look like spontaneous grassroots citizen movements")
                        ),
                        historianExplanation = "Distinguishing bridging civic trust and verified journalism from covert lobbying or astroturfing is vital for modern civic literacy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_civ_3",
                        prompt = "What key empirical pattern did Robert Putnam (1993) and Ashutosh Varshney (2002) uncover about 'bridging' versus 'bonding' social capital?",
                        excerpt = "In democratic countries knowledge of how to combine is the mother of all other forms of knowledge; on its progress depends that of all the others.",
                        options = listOf(
                            "That homogeneous, inward-looking exclusive cliques consistently outperform diverse civic networks in keeping peace and honesty",
                            "That cross-cutting 'bridging' associations uniting citizens across class, region, or community lines strengthen institutional accountability and civic peace far more effectively than inward-looking 'bonding' cliques alone",
                            "That written constitutions work identically everywhere regardless of civic associations or media freedom",
                            "That democracies should ban all trade unions, business chambers, and NGOs to prevent lobbying"
                        ),
                        correctIndex = 1,
                        historianExplanation = "While bonding ties offer in-group support, bridging social capital builds the shared cross-community trust that makes public administration responsive and resilient against polarization.",
                        distractorNudges = mapOf(
                            0 to "Exclusive bonding cliques without bridging ties can actually deepen patronage and inter-group hostility.",
                            2 to "Putnam's natural experiment across 20 Italian regions proved identical formal constitutions perform very differently depending on civic capital.",
                            3 to "Mature democracies regulate lobbying through transparency registries rather than banning voluntary associations."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Democracy in America", "Alexis de Tocqueville (1835)", "Classic observation of voluntary civic associations as the lifeblood of self-government."),
                    HistorianSource("Making Democracy Work & Bowling Alone", "Robert D. Putnam (1993 & 2000)", "Landmark empirical studies of bridging vs. bonding social capital and institutional performance."),
                    HistorianSource("Development as Freedom & Ethnic Conflict and Civic Life", "Amartya Sen (1999) & Ashutosh Varshney (2002)", "Demonstrate the governance power of an uncensored press and cross-cutting civic networks.")
                )
            )
        )
    )
}

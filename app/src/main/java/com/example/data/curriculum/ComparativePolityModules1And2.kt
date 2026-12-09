package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object ComparativePolityModules1And2 {

    val module1 = HistoricalEra(
        id = "comp_mod1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "States, Democracies & How Regimes Work",
        subtitle = "Weberian state capacity, Robert Dahl's polyarchy, Arend Lijphart's majoritarian vs. consensus democracies, and competitive authoritarian hybrids",
        dateRange = "Regime Architecture",
        bannerResId = null,
        artifactName = "Lijphart's 36-Democracy Conceptual Map",
        artifactOrigin = "Comparative Institutional Matrix · 1945 – Present",
        artifactDescription = "A comparative institutional matrix plotting 36 democracies across executive-parties and federal-unitary axes alongside Weberian state capacity and hybrid-regime boundaries.",
        lessons = listOf(
            // ── LESSON 1 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m1_state_legitimacy",
                eraId = "comp_mod1",
                orderInEra = 1,
                title = "What Makes a State? Monopoly, Capacity & Legitimacy",
                subtitle = "Max Weber's monopoly of legitimate force, Charles Tilly's fiscal-military states, and why state capacity precedes regime type",
                region = "States & Legitimacy",
                dateLabel = "1648 – Present · Weber & Tilly",
                readMinutes = 6,
                xpReward = 140,
                hookQuestion = "Why can a democracy with a brilliant constitution still fail to deliver clean water or safe streets, while another state enforces law reliably across every mountain valley?",
                overviewSummary = "Before asking whether a country is democratic or authoritarian, comparative political scientists ask whether it possesses a functioning state: Max Weber's monopoly over legitimate violence, Charles Tilly's tax-and-administration bargain, and the decisive difference between regime type and state capacity.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_state_1",
                        chapterLabel = "CHAPTER I · WEBER'S BENCHMARK",
                        heading = "The Monopoly on Legitimate Physical Force",
                        dateStamp = "Max Weber · 1919",
                        narrative = "Walk across any modern country and one silent fact underpins daily life: private citizens, landlords, and rival factions cannot legally maintain private armies or collect personal taxes. In his famous 1919 Munich lecture 'Politics as a Vocation,' sociologist Max Weber defined the modern state as the human community that successfully claims the monopoly on the legitimate use of physical force within a defined territory. Crucially, notice the word 'legitimate'—states endure cheaply when citizens accept their authority as rightful rather than fearing constant coercion.",
                        primarySourceQuote = "A state is a human community that (successfully) claims the monopoly of the legitimate use of physical force within a given territory.",
                        primarySourceAuthor = "Max Weber · Politics as a Vocation (1919)",
                        globalContextNote = "The 1648 Peace of Westphalia in Europe helped codify territorial sovereignty, ending overlapping feudal jurisdictions and birthing the modern state system later exported worldwide.",
                        proScholarNote = "Weber distinguished three bases of authority: traditional (hereditary monarchy), charismatic (revolutionary leaders), and rational-legal (impersonal written laws and salaried bureaucracies)—the foundation of modern constitutional states from Japan to Germany.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "A 'state' and a 'government' mean the exact same thing in political science.",
                            "Governments are temporary teams of elected or appointed leaders who come and go every few years; the state is the permanent institutional machinery—courts, police, tax bureaus, and civil service—that outlives every administration."
                        ),
                        plainEnglishTakeaway = "A state is the permanent set of institutions holding accepted authority to enforce laws and taxes across a territory."
                    ),
                    StoryCard(
                        id = "comp_c_state_2",
                        chapterLabel = "CHAPTER II · HOW STATES WERE FORGED",
                        heading = "Charles Tilly: War Made the State",
                        dateStamp = "Charles Tilly · 1975 – 1990",
                        narrative = "Modern tax agencies, national censuses, and professional civil services did not appear out of idealistic blueprints. Historical sociologist Charles Tilly famously summarized centuries of European state formation in a stark epigram: 'War made the state, and the state made war.' To fund expensive gunpowder armies and navies, early modern kings had to map populations, standardize coinage, and negotiate permanent taxes with merchants and assemblies. Over time, that fiscal-military bargain accidentally built parliaments, public courts, and civilian welfare machinery.",
                        primarySourceQuote = "War made the state, and the state made war.",
                        primarySourceAuthor = "Charles Tilly · The Formation of National States in Western Europe (1975)",
                        globalContextNote = "Jeffrey Herbst showed that postcolonial Africa followed a different path: low population densities and externally guaranteed borders meant rulers rarely faced Tilly's tax-for-representation wars, leaving rural state reach thinner.",
                        proScholarNote = "Tilly mapped three state-building trajectories in Coercion, Capital, and European States (1990): coercion-intensive (Russia), capital-intensive (Venice, Dutch Republic), and capitalized-coercion (Britain and France)—whose blend of urban credit and standing armies proved most durable.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Historical states built bureaucracies and parliaments largely to raise taxes for defense, creating durable institutions citizens later demanded accountability from."
                    ),
                    StoryCard(
                        id = "comp_c_state_3",
                        chapterLabel = "CHAPTER III · CAPACITY VS. IDEOLOGY",
                        heading = "Why State Capacity Shapes Every Citizen's Life",
                        dateStamp = "Fukuyama & Mann · Modern Comparative Politics",
                        narrative = "Compare two very different concepts: regime type (who rules and how they are chosen) versus state capacity (how effectively institutions collect taxes, enforce contracts, build roads, and curb corruption). Sociologist Michael Mann called this 'infrastructural power'—the ability to penetrate society and deliver services across every district, not merely give harsh orders from a capital palace. As Francis Fukuyama emphasizes, weak states struggle to deliver healthcare, justice, or security regardless of whether their constitution promises democracy or authoritarian efficiency.",
                        globalContextNote = "Nordic democracies (Denmark, Norway) pair high democratic accountability with high state capacity, whereas fragile states like Somalia or Haiti show how weak capacity cripples human security even when elections occur.",
                        proScholarNote = "Samuel Huntington opened Political Order in Changing Societies (1968) with a famous comparative insight: 'The most important political distinction among countries concerns not their form of government but their degree of government.'",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Good intentions and elections cannot substitute for state capacity—the practical ability to tax fairly, enforce law, and deliver public services."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_state_1",
                        prompt = "Order these foundational milestones in modern state theory and sovereignty.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_st_o1", "Peace of Westphalia codifies territorial state sovereignty across Europe", "1648"),
                            ChronologyEventItem("comp_st_o2", "Max Weber defines the state via its monopoly on legitimate physical force", "1919"),
                            ChronologyEventItem("comp_st_o3", "Charles Tilly publishes his fiscal-military thesis on war and European state formation", "1975")
                        ),
                        historianExplanation = "Territorial states emerged in early modern Europe before Weber formalized their sociological definition and Tilly analyzed their fiscal origins."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_state_2",
                        prompt = "Match each foundational concept of statehood with its exact analytical meaning.",
                        pairs = listOf(
                            ConceptPair("comp_st_m1", "Rational-Legal Authority", "Compliance anchored in impersonal written laws and salaried bureaucracies"),
                            ConceptPair("comp_st_m2", "Infrastructural Power", "A state's practical capacity to deliver services and enforce law across society"),
                            ConceptPair("comp_st_m3", "Fiscal-Military Bargain", "Rulers trading parliamentary representation and rights in exchange for reliable tax revenue")
                        ),
                        historianExplanation = "Distinguishing authority, capacity, and fiscal bargains lets comparativists diagnose why similar constitutions perform very differently."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_state_3",
                        prompt = "Why do comparative political scientists sharply separate 'state capacity' from 'regime type'?",
                        excerpt = "The most important political distinction among countries concerns not their form of government but their degree of government.",
                        options = listOf(
                            "Because authoritarian regimes automatically enjoy higher administrative capacity than constitutional democracies",
                            "Because regime type describes how rulers are selected, whereas state capacity measures whether permanent institutions can actually enforce law and deliver public goods",
                            "Because Weber's definition applies strictly to monarchies and excludes federal republics",
                            "Because high state capacity eliminates the need for independent courts or taxation"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Both democracies and autocracies vary enormously in capacity; high-capacity democracies like Denmark outperform weak autocracies and weak democracies alike.",
                        distractorNudges = mapOf(
                            0 to "Empirically false: many autocracies suffer severe corruption and weak tax reach, while high-capacity democracies like Sweden or Japan rank among the most effective states.",
                            2 to "Weber's rational-legal state model actually describes modern bureaucratic republics and constitutional democracies directly.",
                            3 to "State capacity depends directly on reliable taxation and impartial courts rather than replacing them."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Politics as a Vocation (1919)", "Max Weber", "Classic sociological definition of territorial sovereignty, legitimate force, and authority types."),
                    HistorianSource("Coercion, Capital, and European States (1990)", "Charles Tilly", "Landmark historical-sociological study linking fiscal extraction, war, and state institutions."),
                    HistorianSource("Political Order and Political Decay (2014)", "Francis Fukuyama", "Comparative analysis of state building, rule of law, and democratic accountability.")
                )
            ),

            // ── LESSON 2 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m1_polyarchy_dahl",
                eraId = "comp_mod1",
                orderInEra = 2,
                title = "Beyond Ballots: Robert Dahl's Polyarchy",
                subtitle = "Contestation + participation, Dahl's seven institutional guarantees, and Fareed Zakaria's warning on illiberal democracy",
                region = "Regime Architecture",
                dateLabel = "1971 – Present · Dahl & Zakaria",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "If a country holds regularly scheduled elections with massive voter turnout—yet jails opposition leaders and controls every television channel—is it actually a democracy?",
                overviewSummary = "Yale political scientist Robert Dahl shattered the 'elections equal democracy' fallacy by defining real-world democracy—'polyarchy'—along two axes (public contestation and inclusive participation) backed by seven concrete institutional guarantees, while Fareed Zakaria warned of 'illiberal democracy' when ballots outpace constitutional liberalism.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_dahl_1",
                        chapterLabel = "CHAPTER I · TWO DIMENSIONS OF RULE",
                        heading = "Contestation Meets Inclusion: Dahl's Polyarchy",
                        dateStamp = "Robert A. Dahl · 1971",
                        narrative = "Because no real nation achieves the abstract ideal of perfectly equal citizen rule, Robert Dahl coined the term 'polyarchy'—literally 'rule by the many'—to measure real democracies empirically. Dahl mapped political regimes across two separate dimensions: liberalization (the right to criticize rulers and contest elections openly) and inclusiveness (what share of adults may vote and run for office). Nineteenth-century Britain allowed vigorous elite contestation while excluding women and most workers; Soviet elections had 99% inclusion with zero contestation. Polyarchy demands both.",
                        primarySourceQuote = "I assume that a key characteristic of a democracy is the continuing responsiveness of the government to the preferences of its citizens, considered as political equals.",
                        primarySourceAuthor = "Robert A. Dahl · Polyarchy: Participation and Opposition (1971)",
                        globalContextNote = "Dahl noted that countries like Britain and Sweden democratized most stably when competitive parliamentary norms developed first and suffrage expanded gradually afterward—whereas rapid suffrage before institutional restraint often bred instability.",
                        proScholarNote = "Dahl's two-axis grid classifies four regime types: Closed Hegemonies (low contestation, low inclusion), Competitive Oligarchies (high contestation, low inclusion, e.g., 1832 Britain or pre-1994 South Africa), Inclusive Hegemonies (low contestation, high inclusion), and Polyarchies (high on both).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Any country that holds nationwide elections with universal adult suffrage is automatically a functioning democracy.",
                            "Political scientists call that the 'electoralist fallacy' (Terry Karl). Without free opposition organizing, independent media, and honest vote counts, ballots merely ratify an existing power monopoly."
                        ),
                        plainEnglishTakeaway = "Real democracy requires two things together: every adult gets a voice (inclusion) AND opposition can genuinely compete and win (contestation)."
                    ),
                    StoryCard(
                        id = "comp_c_dahl_2",
                        chapterLabel = "CHAPTER II · THE SEVEN GUARANTEES",
                        heading = "The Institutional Checklist Underpinning Free Choice",
                        dateStamp = "Dahl's Institutional Guarantees",
                        narrative = "To stop politicians from claiming 'we are democratic' without proof, Dahl specified concrete institutional benchmarks every polyarchy must maintain between elections. Citizens need elected officials controlling actual policy (not unelected generals behind the curtain), free and fair elections, inclusive suffrage, the right to run for office, freedom of expression, access to alternative sources of independent information, and associational autonomy—the freedom to form independent parties, unions, and civic groups. Remove independent media or opposition associations, and voting loses its meaning.",
                        globalContextNote = "Global datasets like Varieties of Democracy (V-Dem) at the University of Gothenburg directly operationalize Dahl's Electoral Democracy Index to score nearly 200 countries annually back to 1789.",
                        proScholarNote = "Scholars later added an eighth implicit requirement—stressed by Juan Linz and Alfred Stepan—that elected officials must not be vetoed by unelected 'tutelary powers' like military juntas, monarchic courts, or clerical councils.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Polyarchy isn't just election day—it depends on free speech, independent news, and the right to organize unions and rival parties every day between votes."
                    ),
                    StoryCard(
                        id = "comp_c_dahl_3",
                        chapterLabel = "CHAPTER III · BALLOTS WITHOUT RIGHTS",
                        heading = "Constitutional Liberalism & Illiberal Democracy",
                        dateStamp = "Fareed Zakaria · 1997",
                        narrative = "In a celebrated 1997 Foreign Affairs essay, journalist-scholar Fareed Zakaria highlighted a striking modern divergence: democracy (selecting leaders by popular vote) and constitutional liberalism (limiting state power through independent courts, minority rights, and rule of law) are historically separate traditions that do not always travel together. When popularly elected majorities dismantle judicial checks, muzzle dissenting press, or strip minority protections in the name of 'the people's will,' the result is 'illiberal democracy'—elected majoritarian rule stripped of constitutional guardrails.",
                        primarySourceQuote = "Democracy is flourishing; constitutional liberalism is not.",
                        primarySourceAuthor = "Fareed Zakaria · The Rise of Illiberal Democracy (Foreign Affairs, 1997)",
                        globalContextNote = "Contemporary comparativists analyze Hungary under Viktor Orbán—who openly championed 'illiberal democracy' in 2014—as a textbook case of majoritarian electoral victories paired with captured courts and media.",
                        proScholarNote = "Critics such as Jan-Werner Müller and Marc Plattner argue 'illiberal democracy' is partly a contradiction in terms: once free speech and independent courts erode, the electoral playing field itself ceases to satisfy Dahl's polyarchy.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Elections choose who governs, while constitutional liberalism limits what winners can do to minorities, courts, and critics."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_dahl_1",
                        prompt = "Arrange these historical milestones in the evolution of polyarchy and democratic measurement.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_dh_o1", "UK Great Reform Act expands elite parliamentary contestation toward broader franchise", "1832"),
                            ChronologyEventItem("comp_dh_o2", "Robert Dahl publishes Polyarchy defining contestation and inclusion benchmarks", "1971"),
                            ChronologyEventItem("comp_dh_o3", "Fareed Zakaria coins 'illiberal democracy' separating elections from constitutional liberalism", "1997")
                        ),
                        historianExplanation = "Modern democratic theory moved from nineteenth-century franchise expansion to Dahl's institutional polyarchy and late-twentieth-century warnings about illiberal majoritarianism."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_dahl_2",
                        prompt = "Match each Dahlian regime category or concept to its defining feature.",
                        pairs = listOf(
                            ConceptPair("comp_dh_m1", "Competitive Oligarchy", "Open contestation among elites paired with restricted mass suffrage"),
                            ConceptPair("comp_dh_m2", "Associational Autonomy", "Citizens' right to organize independent parties, unions, and civic groups"),
                            ConceptPair("comp_dh_m3", "Illiberal Democracy", "Competitive popular elections paired with eroded rule of law and minority checks")
                        ),
                        historianExplanation = "Separating inclusion, contestation, and constitutional restraint explains why two voting nations can feel worlds apart."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_dahl_3",
                        prompt = "Under Robert Dahl's polyarchy framework, why does a regime with 98% voter turnout and zero legal opposition fail to qualify as democratic?",
                        excerpt = "Polyarchy requires high levels on two independent dimensions: public contestation and the right to participate.",
                        options = listOf(
                            "Because Dahl argued voter turnout above 80% indicates coerced voting in every country",
                            "Because inclusive participation without genuine public contestation, alternative media, and associational autonomy constitutes an 'inclusive hegemony' rather than a polyarchy",
                            "Because polyarchy requires a written parliamentary constitution rather than a presidential one",
                            "Because Dahl excluded economic equality and taxation from all political measurement"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Participation without real competition and independent information gives citizens no authentic choice—making the regime an inclusive hegemony.",
                        distractorNudges = mapOf(
                            0 to "High turnout is normal in healthy polyarchies with compulsory voting like Australia or Belgium; the flaw is lacking genuine contestation.",
                            2 to "Polyarchy applies equally to presidential, parliamentary, and semi-presidential democracies.",
                            3 to "The core reason an opposition-free vote fails polyarchy is the absence of Dahl's contestation axis."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Polyarchy: Participation and Opposition (1971)", "Robert A. Dahl", "Foundational benchmark defining real-world democratic institutions."),
                    HistorianSource("The Rise of Illiberal Democracy (Foreign Affairs, 1997)", "Fareed Zakaria", "Classic distinction between electoral democracy and constitutional liberalism."),
                    HistorianSource("Varieties of Democracy (V-Dem) Conceptual Framework", "V-Dem Institute, University of Gothenburg", "Empirical cross-national dataset operationalizing Dahl's polyarchy globally.")
                )
            ),

            // ── LESSON 3 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m1_majoritarian_consensus",
                eraId = "comp_mod1",
                orderInEra = 3,
                title = "Majoritarian vs. Consensus Democracy",
                subtitle = "Arend Lijphart's 36-nation landmark study: Westminster winner-take-all vs. power-sharing consensus systems",
                region = "Regime Architecture",
                dateLabel = "1945 – Present · Arend Lijphart",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "Should a party winning 42% of the national vote get 100% of cabinet power to act decisively—or should rivals share executive power so nearly every group gets a seat at the table?",
                overviewSummary = "Across 36 established democracies, Arend Lijphart discovered two distinct architectural poles: Westminster Majoritarian democracy (concentrating power for clear accountability and decisive action) versus Consensus democracy (dispersing power through coalitions, federalism, and independent courts to protect diverse societies).",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_lij_1",
                        chapterLabel = "CHAPTER I · TWO DEMOCRATIC ANSWERS",
                        heading = "Who Should Govern? The Majority or As Many as Possible?",
                        dateStamp = "Arend Lijphart · 1999",
                        narrative = "Every democracy claims 'the people rule'—yet when citizens disagree sharply, whose preferences prevail? Dutch-American political scientist Arend Lijphart spent decades studying 36 stable democracies and found two sharply contrasting philosophies. The Majoritarian (Westminster) model answers: 'the bare majority governs decisively, and voters can throw them out next election.' The Consensus model answers: 'as many people as possible should share, disperse, and limit power.' Neither is universally right; each reflects a deliberate bet on speed versus inclusion.",
                        primarySourceQuote = "Who will do the governing and to whose interests should the government be responsive when the people are in disagreement and have divergent preferences?",
                        primarySourceAuthor = "Arend Lijphart · Patterns of Democracy (1999)",
                        globalContextNote = "Classic Westminster Britain (especially pre-1997) and New Zealand (before its 1996 electoral shift to MMP) epitomized pure Majoritarianism, whereas Switzerland, Belgium, and Germany anchor the Consensus pole.",
                        proScholarNote = "Lijphart measured ten institutional variables across two factor-analyzed dimensions: the Executives-Parties dimension (coalitions, party count, electoral rules, interest groups) and the Federal-Unitary dimension (federalism, bicameralism, rigid constitutions, judicial review, central bank independence).",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Consensus democracies like Switzerland or Germany are sluggish economic underperformers compared to decisive winner-take-all systems.",
                            "Lijphart's empirical data across 36 nations found consensus democracies matched or slightly outperformed majoritarian states on inflation control and macroeconomic stability—while scoring significantly higher on voter turnout, women's representation, and civic satisfaction."
                        ),
                        plainEnglishTakeaway = "Majoritarian democracies concentrate power in one winning party for speed and clear blame; consensus democracies spread power widely to protect minorities."
                    ),
                    StoryCard(
                        id = "comp_c_lij_2",
                        chapterLabel = "CHAPTER II · THE WESTMINSTER BLUEPRINT",
                        heading = "Concentrated Power & Crisp Accountability",
                        dateStamp = "United Kingdom · Westminster Model",
                        narrative = "Picture classic British Westminster governance: a single party wins a parliamentary majority through First-Past-the-Post districts, forms an all-one-party Cabinet, dominates the House of Commons, and passes its manifesto swiftly without coalition haggling or a powerful upper chamber blocking it. Advocates celebrate Westminster's clarity—if the economy falters or a policy fails, voters know with 100% precision whom to blame and can sweep them from office cleanly. The danger? In deeply divided societies, permanent minorities can feel permanently locked out of power.",
                        globalContextNote = "Even Britain softened its pure Westminster archetype after 1997 by devolving parliaments to Scotland and Wales, granting the Bank of England operational independence, and creating a separate UK Supreme Court in 2009.",
                        proScholarNote = "Lijphart warned that Westminster 'alternation in power' works smoothly only in relatively homogeneous societies with shifting centrist voters—whereas in ethnically or religiously segmented societies, winner-take-all exclusion can trigger secessionist crisis.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Westminster systems make it easy to govern decisively and easy for voters to assign blame—provided losers trust they can win next time."
                    ),
                    StoryCard(
                        id = "comp_c_lij_3",
                        chapterLabel = "CHAPTER III · POWER-SHARING ARCHITECTURE",
                        heading = "Consensus & Consociationalism in Divided Societies",
                        dateStamp = "Switzerland, Belgium & India",
                        narrative = "How do multilingual, multi-religious countries survive democratically without civil war? Consensus and 'consociational' designs deliberately disperse power across multiple arenas: proportional representation encouraging multiparty cabinets, strong federal sub-units (like Swiss cantons or Indian states), independent constitutional courts, and bicameral checks. Switzerland takes consensus furthest—its seven-member Federal Council shares executive power continuously among the four largest rival parties under a 'magic formula.' The trade-off is slower policy negotiation and murkier electoral blame when every party sits inside government.",
                        primarySourceQuote = "Consensus democracy may not be able to take root and thrive unless it is supported by a consensual political culture—but consensus institutions also help cultivate that culture over time.",
                        primarySourceAuthor = "Arend Lijphart · Patterns of Democracy (1999 / 2012)",
                        globalContextNote = "India represents a fascinating hybrid on Lijphart's map: Majoritarian FPTP elections paired with strongly consensual linguistic federalism, asymmetric autonomy, judicial review, and frequent coalition eras.",
                        proScholarNote = "Critics like Donald Horowitz counter Lijphart's consociationalism by arguing that guaranteed ethnic power-sharing (e.g., Bosnia or Lebanon) can freeze communal divisions; Horowitz instead favors 'centripetal' vote-pooling incentives that reward cross-group moderation.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Consensus systems trade away fast single-party lawmaking in exchange for broad buy-in, policy continuity, and peace in diverse nations."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_lij_1",
                        prompt = "Order these institutional shifts illustrating Majoritarian and Consensus evolution.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_lj_o1", "Switzerland establishes its power-sharing 'magic formula' coalition across major parties", "1959"),
                            ChronologyEventItem("comp_lj_o2", "New Zealand switches from pure Westminster FPTP to Mixed-Member Proportional representation", "1996"),
                            ChronologyEventItem("comp_lj_o3", "Arend Lijphart publishes Patterns of Democracy analyzing 36 democracies across two dimensions", "1999")
                        ),
                        historianExplanation = "Real-world institutional shifts—from Swiss power-sharing to New Zealand's move away from pure Westminster rules—provided the empirical backbone for Lijphart's framework."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_lij_2",
                        prompt = "Match each institutional trait to its place on Lijphart's Majoritarian–Consensus spectrum.",
                        pairs = listOf(
                            ConceptPair("comp_lj_m1", "Single-Party Cabinet & FPTP", "Core Westminster Majoritarian traits maximizing decisive rule and clear blame"),
                            ConceptPair("comp_lj_m2", "Federalism & Judicial Review", "Consensus Federal-Unitary traits dispersing authority beyond a single national majority"),
                            ConceptPair("comp_lj_m3", "Swiss Seven-Member Council", "Grand-coalition consensus executive sharing power continuously across rival parties")
                        ),
                        historianExplanation = "Lijphart showed that democracies bundle traits coherently along executive-party and federal-unitary axes."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_lij_3",
                        prompt = "Why did Arend Lijphart caution against exporting pure Westminster majoritarianism into deeply segmented multi-ethnic societies?",
                        excerpt = "In plural societies, majority rule spells majority dictatorship and civil strife rather than democracy.",
                        options = listOf(
                            "Because Westminster systems legally prohibit multi-ethnic countries from joining trade unions",
                            "Because winner-take-all cabinets can permanently lock demographic minorities out of executive power, eroding their consent to the constitutional order",
                            "Because majoritarian states cannot establish independent tax collection agencies",
                            "Because Westminster constitutions forbid regular elections every five years"
                        ),
                        correctIndex = 1,
                        historianExplanation = "When voting aligns tightly with fixed linguistic or religious identities, winner-take-all majoritarianism turns temporary electoral defeat into permanent exclusion.",
                        distractorNudges = mapOf(
                            0 to "Trade union rights are not the core mechanism of Lijphart's plural-society warning.",
                            2 to "Britain and New Zealand built high-capacity tax states under Westminster rules; the risk is political exclusion of minorities.",
                            3 to "Westminster democracies hold regular competitive elections; the problem is who gets locked out of the resulting cabinet."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Patterns of Democracy (1999, 2nd ed. 2012)", "Arend Lijphart", "Landmark quantitative comparison of 36 democracies across Majoritarian and Consensus axes."),
                    HistorianSource("Ethnic Groups in Conflict (1985)", "Donald L. Horowitz", "Influential centripetal critique of rigid consociational power-sharing.")
                )
            ),

            // ── LESSON 4 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m1_authoritarian_hybrids",
                eraId = "comp_mod1",
                orderInEra = 4,
                title = "How Modern Autocracies & Hybrid Regimes Survive",
                subtitle = "Levitsky & Way's competitive authoritarianism, personalist vs. party vs. military autocracies, and selectorate theory",
                region = "Hybrid & Autocratic Regimes",
                dateLabel = "1990 – Present · Levitsky, Way & Geddes",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Why do most twenty-first-century autocrats bother holding multiparty elections and running courts instead of banning opposition parties outright?",
                overviewSummary = "Twentieth-century dictatorships often ruled via open military coups or single-party bans; twenty-first-century autocracies more often operate as 'competitive authoritarian' hybrids that tilt the playing field legally and financially while managing elite coalitions—explained by Levitsky & Way, Barbara Geddes, and Selectorate Theory.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_auth_1",
                        chapterLabel = "CHAPTER I · THE TILTED FIELD",
                        heading = "Competitive Authoritarianism: Ballots Without Fair Odds",
                        dateStamp = "Levitsky & Way · 2002 & 2010",
                        narrative = "After the Cold War ended, outright military juntas grew costly in international trade and diplomacy. Instead, Steven Levitsky and Lucan Way identified a booming hybrid species: 'competitive authoritarianism.' In these regimes, formal democratic institutions exist—opposition parties campaign, courts sit, and elections can even produce surprises—yet incumbents systematically abuse state media, tax audits, electoral commissions, and campaign finance to skew the field heavily. Opponents are not banned on paper; they are exhausted through tilted rules and selective law enforcement.",
                        primarySourceQuote = "In competitive authoritarian regimes, formal democratic institutions are widely viewed as the principal means of obtaining and exercising political authority. Incumbents violate those rules so often and to such an extent, however, that the regime fails to meet conventional minimum standards for democracy.",
                        primarySourceAuthor = "Steven Levitsky & Lucan A. Way · Competitive Authoritarianism (2010)",
                        globalContextNote = "Levitsky and Way tracked 35 post-Cold War hybrids across Eastern Europe, Africa, and Latin America—showing that strong Western economic/social 'linkage' nudged some toward democracy while strong ruling-party cohesion kept others entrenched.",
                        proScholarNote = "Crucially, competitive authoritarianism differs from 'closed authoritarianism' (like North Korea or Saudi Arabia) because elections remain genuine arenas of struggle where united oppositions occasionally break through and oust incumbents (as in Serbia 2000 or Malaysia 2018).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Autocrats hold fake elections only to trick foreign observers; elections serve no real internal purpose for a dictatorship.",
                            "Scholars like Jennifer Gandhi and Beatriz Magaloni showed elections serve vital internal functions for autocrats: they signal overwhelming strength to deter elite coups, measure which local bosses can mobilize voters, and distribute patronage legally."
                        ),
                        plainEnglishTakeaway = "Modern hybrid regimes rarely cancel elections—instead they tilt media, money, courts, and referees so incumbents start every race miles ahead."
                    ),
                    StoryCard(
                        id = "comp_c_auth_2",
                        chapterLabel = "CHAPTER II · INSIDE THE AUTOCRAT'S TOOLKIT",
                        heading = "Single-Party, Military & Personalist Autocracies",
                        dateStamp = "Barbara Geddes · Regime Typology",
                        narrative = "Not all dictatorships work—or collapse—the same way. Political scientist Barbara Geddes classified non-democratic regimes by who actually controls access to office and spoils: military juntas, dominant-party regimes, monarchies, or personalist strongmen. Her striking empirical finding? Dominant-party autocracies (like Mexico's 71-year PRI era or China's CCP) survive longest because they share power across cadres and handle leadership succession orderly. Military juntas fracture fastest because officers value institutional unity and can retreat to the barracks; personalist dictatorships fight to the bitter end.",
                        globalContextNote = "Milan Svolik's 'The Politics of Authoritarian Rule' showed that roughly two-thirds of dictators are toppled not by mass street revolutions from below, but by insider coups from their own regime elites.",
                        proScholarNote = "Geddes, Wright, and Frantz (2014) demonstrated that personalist regimes are significantly less likely to negotiate peaceful democratic transitions than military regimes, because a personalist ruler's inner circle faces prison or exile once their patron falls.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Party-backed autocracies outlast lone strongmen and military juntas because organized parties manage elite rivalries and peaceful succession."
                    ),
                    StoryCard(
                        id = "comp_c_auth_3",
                        chapterLabel = "CHAPTER III · THE MATH OF SURVIVAL",
                        heading = "Selectorate Theory: Public Goods vs. Private Payoffs",
                        dateStamp = "Bueno de Mesquita et al. · 2003",
                        narrative = "Why do leaders in democracies pour budgets into clean highways, public schools, and healthcare, while tiny juntas build luxury palaces and enrich cronies? Bruce Bueno de Mesquita and colleagues answered with Selectorate Theory. Every ruler depends on a 'winning coalition' (W)—the minimum essential supporters needed to stay in power—drawn from the broader 'selectorate' (S). When W is tiny (a handful of generals or oligarchs), buying private loyalty with cash and monopolies is cheap. When W is millions of voters, private bribes go bankrupt—forcing leaders to deliver broad public goods.",
                        primarySourceQuote = "Good policy is good politics when the winning coalition is large; bad policy is good politics when the winning coalition is small.",
                        primarySourceAuthor = "Bruce Bueno de Mesquita et al. · The Logic of Political Survival (2003)",
                        globalContextNote = "Oil-rich states with tiny winning coalitions illustrate the 'resource curse' amplified by selectorate math: oil revenue pays off essential elites directly without needing broad citizen taxation or public-goods bargains.",
                        proScholarNote = "Selectorate Theory also explains the 'loyalty norm': when the ratio W/S is very small (many replaceable outsiders competing to enter a tiny inner circle), coalition insiders stay fiercely loyal to a failing ruler for fear a successor will purge them.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "When rulers only need a few dozen insiders to stay in power, cronyism pays; when they need millions of voters, building broad public goods is the cheapest strategy."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_auth_1",
                        prompt = "Sequence these major comparative milestones in understanding modern authoritarian survival.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_au_o1", "Barbara Geddes publishes comparative longevity findings separating party, military, and personalist regimes", "1999"),
                            ChronologyEventItem("comp_au_o2", "Bueno de Mesquita et al. formulate Selectorate Theory linking winning-coalition size to public goods", "2003"),
                            ChronologyEventItem("comp_au_o3", "Levitsky & Way publish Competitive Authoritarianism analyzing 35 post-Cold War hybrid regimes", "2010")
                        ),
                        historianExplanation = "Post-Cold War scholarship moved from treating non-democracies as a single gray box to analyzing their distinct coalition, party, and electoral mechanics."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_auth_2",
                        prompt = "Match each comparative authoritarian concept to its core behavioral prediction.",
                        pairs = listOf(
                            ConceptPair("comp_au_m1", "Competitive Authoritarianism", "Real elections occur on a heavily tilted legal, media, and financial playing field"),
                            ConceptPair("comp_au_m2", "Small Winning Coalition (W)", "Incentivizes rulers to buy elite loyalty with private patronage instead of broad public goods"),
                            ConceptPair("comp_au_m3", "Dominant-Party Autocracy", "Longest-lived authoritarian type due to institutionalized elite co-optation and succession rules")
                        ),
                        historianExplanation = "Incentives inside elite coalitions—not just personal psychology—explain how hybrid and autocratic regimes endure or crack."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_auth_3",
                        prompt = "According to Selectorate Theory, why do democracies with large winning coalitions systematically invest more in public goods like roads and schools than tiny-coalition autocracies?",
                        excerpt = "When a leader must satisfy millions of voters to retain office, distributing private cash rewards becomes prohibitively expensive compared to providing broad public goods.",
                        options = listOf(
                            "Because democratic leaders are constitutionally forbidden from spending tax revenue on defense",
                            "Because buying millions of supporters individually with private spoils is financially impossible, making broad public goods the most cost-effective survival strategy",
                            "Because small winning coalitions always lack access to natural resource or tax revenue",
                            "Because authoritarian regimes never collect taxes from domestic businesses"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Selectorate Theory explains public-goods provision through cold political math: large winning coalitions make public goods cheaper per supporter than private crony payoffs.",
                        distractorNudges = mapOf(
                            0 to "Democracies spend heavily on defense as a public good too; the distinction is private crony payoffs versus broad public benefits.",
                            2 to "Many small-coalition regimes enjoy massive oil or mineral rents—precisely allowing them to fund elite payoffs without public-goods delivery.",
                            3 to "Autocracies routinely tax trade and businesses; how they allocate those funds depends on winning-coalition size."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Competitive Authoritarianism (2010)", "Steven Levitsky & Lucan A. Way", "Definitive study of post-Cold War hybrid regimes."),
                    HistorianSource("Paradigms and Sand Castles (2003)", "Barbara Geddes", "Empirical typology comparing durability across autocratic regime types."),
                    HistorianSource("The Logic of Political Survival (2003)", "Bruce Bueno de Mesquita et al.", "Formal selectorate theory linking coalition size to governance outcomes.")
                )
            )
        )
    )

    val module2 = HistoricalEra(
        id = "comp_mod2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Presidentialism, Parliamentarism & Voting Systems",
        subtitle = "Juan Linz's perils of presidentialism, Duverger's Law & FPTP, proportional & MMP electoral engineering, and veto-player coalition math",
        dateRange = "Executives & Electoral Math",
        bannerResId = null,
        artifactName = "Duverger's Law Ballot & Sainte-Laguë Seat Ledger",
        artifactOrigin = "Electoral Engineering · 1885 – Present",
        artifactDescription = "A comparative ballot ledger contrasting single-member plurality districts, proportional Sainte-Laguë seat allocation, German two-vote MMP ballots, and executive-legislative veto architecture.",
        lessons = listOf(
            // ── LESSON 5 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m2_presidential_parliamentary",
                eraId = "comp_mod2",
                orderInEra = 1,
                title = "Presidential vs. Parliamentary vs. Semi-Presidential",
                subtitle = "Juan Linz's 'Perils of Presidentialism,' parliamentary fusion, and French Fifth Republic cohabitation",
                region = "Presidential & Parliamentary",
                dateLabel = "1787 – Present · Linz & Duverger",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "When a directly elected President and an opposition-controlled Congress both claim 'the people voted for me,' who blinks first—and why did Juan Linz warn that deadlock can break young democracies?",
                overviewSummary = "Every democratic constitution must decide how the executive relates to the legislature: Presidentialism separates their election and survival (creating fixed terms and dual legitimacy), Parliamentarism fuses them via confidence votes, and French-style Semi-Presidentialism splits power between an elected President and a Parliament-backed Prime Minister.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_exec_1",
                        chapterLabel = "CHAPTER I · DUAL LEGITIMACY",
                        heading = "Juan Linz and the Perils of Presidentialism",
                        dateStamp = "Juan J. Linz · 1990",
                        narrative = "In 1787, the United States invented modern presidentialism: voters independently elect both the President and Congress for fixed, rigid terms. Yet when Latin American and African republics copied that blueprint, breakdowns recurred far more frequently than in parliamentary democracies. Yale scholar Juan Linz diagnosed three structural perils: 'dual democratic legitimacy' (both President and Congress claim direct popular mandates during deadlock), 'temporal rigidity' (no clean way to replace a failed president mid-term short of impeachment or coup), and winner-take-all zero-sum presidential races.",
                        primarySourceQuote = "Because both the president and the legislature derive their power from the vote of the people in a free competition among well-defined alternatives, a conflict is always latent and sometimes likely to erupt dramatically; there is no democratic principle to resolve it.",
                        primarySourceAuthor = "Juan J. Linz · The Perils of Presidentialism (Journal of Democracy, 1990)",
                        globalContextNote = "The United States avoided breakdown for centuries partly thanks to loose, non-ideological catch-all parties—yet modern asymmetric polarization has exposed the exact congressional-presidential gridlock Linz analyzed.",
                        proScholarNote = "Scott Mainwaring later refined Linz's warning: presidentialism is especially perilous in 'multiparty presidential' systems (like Brazil or Chile pre-1973), where a president's own party rarely holds a congressional majority—giving rise to 'coalitional presidentialism.'",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "A Presidential system is always stronger and more decisive than a Parliamentary Prime Minister.",
                            "Often the exact opposite is true: a UK or Indian Prime Minister commanding a disciplined parliamentary majority can pass sweeping budgets and laws in weeks, whereas a US President facing a hostile Congress can be deadlocked on basic funding for years."
                        ),
                        plainEnglishTakeaway = "Presidentialism gives voters direct choice and predictable terms, but when President and legislature clash, neither can constitutionally remove the other."
                    ),
                    StoryCard(
                        id = "comp_c_exec_2",
                        chapterLabel = "CHAPTER II · FUSION & FLEXIBILITY",
                        heading = "Parliamentary Fusion & Constructive No-Confidence",
                        dateStamp = "UK, India, Japan & Germany",
                        narrative = "Parliamentary democracies take the opposite architectural bet: voters elect the legislature, and the Prime Minister and Cabinet emerge from—and remain continuously accountable to—that parliamentary majority. Because executive survival hinges on legislative confidence, crippling executive-legislative deadlock vanishes: if a Prime Minister loses majority support, Parliament replaces the leadership swiftly without a constitutional crisis. To prevent revolving-door instability like Weimar Germany or postwar Italy, Germany's 1949 Basic Law invented the 'constructive vote of no confidence'—lawmakers cannot oust a Chancellor unless they simultaneously elect a replacement.",
                        globalContextNote = "José Antonio Cheibub's empirical follow-up challenged Linz by noting that many Latin American presidential failures occurred in countries with heavy military legacies—yet parliamentary flexibility remains prized in diverse democracies from India to Japan.",
                        proScholarNote = "Germany's Article 67 constructive vote of no confidence (later adopted by Spain, Hungary, and Israel briefly) has succeeded only once since 1949—in 1982, when Helmut Kohl cleanly replaced Helmut Schmidt without a single day of vacuum.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Parliamentarism prevents executive-legislative gridlock by tying the Prime Minister's job to legislative confidence—and Germany's constructive no-confidence prevents chaos."
                    ),
                    StoryCard(
                        id = "comp_c_exec_3",
                        chapterLabel = "CHAPTER III · THE DUAL EXECUTIVE",
                        heading = "Semi-Presidentialism & French Cohabitation",
                        dateStamp = "French Fifth Republic · 1958",
                        narrative = "Faced with Fourth Republic parliamentary collapse and the Algerian crisis in 1958, Charles de Gaulle forged a hybrid third architecture—named 'semi-presidentialism' by Maurice Duverger. Voters directly elect a powerful President (steering foreign policy and defense), while a Prime Minister responsible to the National Assembly runs daily domestic legislation. When President and Assembly belong to the same party, the President dominates. When voters hand the Assembly to a rival party—a scenario called 'cohabitation'—power quietly pivots to the opposition Prime Minister, avoiding American-style shutdowns.",
                        primarySourceQuote = "A political regime is considered as semi-presidential if the constitution combines three elements: the president is elected by universal suffrage; he possesses quite considerable powers; he has opposite him, however, a prime minister and ministers who depend on parliamentary confidence.",
                        primarySourceAuthor = "Maurice Duverger · A New Political System Model: Semi-Presidential Government (1980)",
                        globalContextNote = "Semi-presidentialism spread widely after 1990 across Poland, Ukraine, Taiwan, Portugal, and Sri Lanka—often splitting into 'premier-presidential' (PM answers only to Parliament) vs. 'president-parliamentary' (President can fire PM too).",
                        proScholarNote = "In 2000, France synchronized Presidential and National Assembly terms to five years (the quinquennat) precisely to reduce cohabitation—yet President Macron's 2024 snap election restored hung-parliament power-sharing tension.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Semi-presidentialism blends a directly elected President with a Parliament-backed Prime Minister, shifting domestic power during 'cohabitation' to prevent total deadlock."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_exec_1",
                        prompt = "Order these landmark constitutional innovations in executive-legislative design.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_ex_o1", "US Constitution pioneers modern separated-powers presidentialism", "1787"),
                            ChronologyEventItem("comp_ex_o2", "West German Basic Law introduces the constructive vote of no confidence", "1949"),
                            ChronologyEventItem("comp_ex_o3", "French Fifth Republic establishes modern semi-presidentialism", "1958")
                        ),
                        historianExplanation = "Executive architectures evolved iteratively—from America's 1787 separation to postwar Germany's parliamentary stabilizer and France's 1958 hybrid."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_exec_2",
                        prompt = "Match each executive-design concept to its exact constitutional consequence.",
                        pairs = listOf(
                            ConceptPair("comp_ex_m1", "Dual Democratic Legitimacy", "Both President and legislature claim independent popular mandates during deadlock"),
                            ConceptPair("comp_ex_m2", "Constructive No-Confidence", "Parliament can remove a Chancellor only by simultaneously electing a successor"),
                            ConceptPair("comp_ex_m3", "Cohabitation", "Semi-presidential President shares power with an opposition-backed Prime Minister")
                        ),
                        historianExplanation = "Every executive system trades fixed-term stability against flexible conflict resolution."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_exec_3",
                        prompt = "What structural hazard did Juan Linz identify as the core danger of 'temporal rigidity' in presidential constitutions?",
                        excerpt = "Fixed electoral calendars protect presidents from shifting parliamentary moods—yet leave no routine constitutional exit when a deeply unpopular president loses governing capacity mid-term.",
                        options = listOf(
                            "Fixed terms forbid presidents from appointing cabinet ministers from their own party",
                            "Because neither the president nor legislature can dissolve the other during a severe crisis, deadlocks can fester for years—tempting extra-constitutional shortcuts",
                            "Temporal rigidity requires presidential elections to be held every twelve months",
                            "Fixed terms allow the Supreme Court to replace the President by simple majority vote"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Unlike parliamentarism—which can swap prime ministers or call snap elections in weeks—presidential rigidity locks lame-duck deadlocks in place until the next calendar date.",
                        distractorNudges = mapOf(
                            0 to "Presidents routinely appoint cabinet secretaries from their own party; rigidity refers to fixed, unbreakable electoral calendars.",
                            2 to "Presidential terms typically last 4 to 6 years—the rigidity comes from their immovability mid-crisis.",
                            3 to "Courts cannot replace presidents by policy vote; removal usually requires an extraordinary impeachment supermajority."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Perils of Presidentialism (Journal of Democracy, 1990)", "Juan J. Linz", "Classic structural critique of presidential dual legitimacy and rigidity."),
                    HistorianSource("A New Political System Model: Semi-Presidential Government (1980)", "Maurice Duverger", "Foundational definition of semi-presidentialism and cohabitation."),
                    HistorianSource("Presidentialism, Parliamentarism, and Democracy (2007)", "José Antonio Cheibub", "Major empirical reassessment of presidential breakdown history.")
                )
            ),

            // ── LESSON 6 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m2_fptp_duverger",
                eraId = "comp_mod2",
                orderInEra = 2,
                title = "Winner-Take-All: First-Past-the-Post & Duverger's Law",
                subtitle = "Mechanical & psychological effects, wasted votes, gerrymandering, and how India & Canada bend Duverger's Law",
                region = "Voting & Party Systems",
                dateLabel = "1885 – Present · Maurice Duverger",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "How can a party win 35% of the national vote and capture 60% of Parliament—while a third party winning 15% everywhere walks away with almost zero seats?",
                overviewSummary = "Voting rules are never neutral calculators—they actively shape how many parties survive. Under First-Past-the-Post (single-member plurality), Maurice Duverger uncovered a mathematical law compressing competition toward two parties via mechanical seat bonuses and strategic voter psychology—unless regionally concentrated parties bend the law, as in India and Canada.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_fptp_1",
                        chapterLabel = "CHAPTER I · THE TWO-PARTY MAGNET",
                        heading = "Duverger's Law: Mechanical & Psychological Effects",
                        dateStamp = "Maurice Duverger · 1951",
                        narrative = "In First-Past-the-Post (FPTP) elections—used in the US, UK, India, and Canada—each geographic district elects exactly one winner: whoever gets the most votes, even with just 34% in a crowded race. French sociologist Maurice Duverger discovered this simple rule reliably produces a two-party system through two linked forces. First, the 'mechanical effect' brutally under-represents third parties that finish second or third across hundreds of districts. Second, the 'psychological effect' kicks in: voters realize their favorite small party cannot win locally, so they vote strategically for the lesser of two frontrunners.",
                        primarySourceQuote = "The simple-majority single-ballot system favours the two-party system. Of all the hypotheses that have been defined in this book, this approaches the most nearly perhaps to a true sociological law.",
                        primarySourceAuthor = "Maurice Duverger · Political Parties (1951 / 1954)",
                        globalContextNote = "In Britain's 2024 general election, Labour won 63% of House of Commons seats on roughly 34% of the national vote, while Reform UK won over 14% of votes nationwide yet just 5 seats (under 1%)—a textbook display of FPTP's mechanical effect.",
                        proScholarNote = "Political scientist Gary Cox generalized Duverger's Law into the 'M+1 rule' in Making Votes Count (1997): in any district electing M representatives, strategic coordination tends to cap viable candidates at M + 1 (so M = 1 yields 2 viable district contenders).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Under First-Past-the-Post, a candidate must win over 50% of votes in their constituency to take the seat.",
                            "That describes Majority (runoff) systems like France. In FPTP (Plurality), winning even 28% in a five-way race beats 27%—meaning over 70% of district voters cast 'wasted' ballots that yield zero representation."
                        ),
                        plainEnglishTakeaway = "FPTP awards everything to first place in each district, squeezing out dispersed third parties mechanically and pushing voters into strategic two-horse races."
                    ),
                    StoryCard(
                        id = "comp_c_fptp_2",
                        chapterLabel = "CHAPTER II · WHEN GEOGRAPHY WINS",
                        heading = "Wasted Votes & the Art of Gerrymandering",
                        dateStamp = "1812 Massachusetts – Modern Redistricting",
                        narrative = "Because FPTP counts winners strictly district by district, WHERE your voters live matters almost as much as HOW MANY votes you win. If you draw district boundaries cleverly, you can 'pack' rival voters tightly into a handful of 85%-win districts and 'crack' the remaining opponents across surrounding districts where they consistently lose 45% to 55%. Named after Massachusetts Governor Elbridge Gerry's 1812 salamander-shaped district, partisan gerrymandering lets politicians choose their voters rather than voters choosing their politicians—unless independent boundary commissions draw lines neutrally.",
                        primarySourceQuote = "When electoral boundaries are drawn by self-interested legislative majorities, geography itself becomes a partisan weapon capable of turning a minority of votes into a durable majority of seats.",
                        primarySourceAuthor = "Comparative Electoral Integrity Consensus · Redistricting Studies",
                        globalContextNote = "India's independent Delimitation Commission, Canada's non-partisan provincial commissions, and Australia's AEC largely shield FPTP/AV districts from US-style partisan gerrymandering—though 'natural geographic clustering' of urban voters still creates seat bias.",
                        proScholarNote = "Political scientists measure partisan bias using the 'efficiency gap' (comparing each party's surplus and losing 'wasted' votes) and computational ensemble simulations (generating thousands of neutral random maps to flag extreme partisan outliers).",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Under district-based voting, drawing maps to pack or split opponents ('gerrymandering') can flip election outcomes even when vote totals stay identical."
                    ),
                    StoryCard(
                        id = "comp_c_fptp_3",
                        chapterLabel = "CHAPTER III · BENDING THE LAW",
                        heading = "Why India & Canada Defy National Two-Party Compression",
                        dateStamp = "India, Canada & Scotland",
                        narrative = "Wait—if Duverger's Law compresses FPTP nations toward two parties, why does India's Lok Sabha feature dozens of vibrant parties and Canada host four or five parliamentary factions? The secret lies in Gary Cox's district-level insight: Duverger's Law actually operates INSIDE EACH DISTRICT, not automatically across an entire country. When a regional party—like Tamil Nadu's DMK, West Bengal's TMC, Quebec's Bloc Québécois, or the Scottish National Party—concentrates all its voters inside one state or province, it wins local pluralities effortlessly and enters national parliament in force.",
                        globalContextNote = "In both India and Canada, most individual constituencies still boil down to a tight two-front local race (matching Duverger's district rule), yet different pairs of rivals compete in Punjab, Kerala, Quebec, and Alberta—producing national multiparty parliaments.",
                        proScholarNote = "Pradeep Chhibber and Ken Kollman (The Formation of National Party Systems, 2004) showed that party systems nationalize only when central fiscal authority overrides state governments; federal decentralization sustains regionally distinct FPTP party pairs.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Duverger's Law applies district by district—so geographically concentrated regional parties in India, Canada, or Scotland thrive under FPTP while dispersed small parties perish."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_fptp_1",
                        prompt = "Order these milestones in plurality district politics and electoral-system theory.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_fp_o1", "Massachusetts Governor Elbridge Gerry signs salamander-shaped redistricting map ('gerrymander')", "1812"),
                            ChronologyEventItem("comp_fp_o2", "Maurice Duverger formulates Duverger's Law linking single-member plurality to two-party systems", "1951"),
                            ChronologyEventItem("comp_fp_o3", "Gary Cox generalizes strategic district coordination into the M+1 rule in Making Votes Count", "1997")
                        ),
                        historianExplanation = "Electoral science progressed from spotting partisan map manipulation to formulating Duverger's Law and proving its exact district-level mathematics."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_fptp_2",
                        prompt = "Match each FPTP electoral mechanism to its exact political effect.",
                        pairs = listOf(
                            ConceptPair("comp_fp_m1", "Mechanical Effect", "Seat-translation math that awards big seat bonuses to plurality winners and starves dispersed third parties"),
                            ConceptPair("comp_fp_m2", "Psychological Effect", "Voters abandoning preferred small parties to cast strategic ballots for viable local frontrunners"),
                            ConceptPair("comp_fp_m3", "Packing & Cracking", "Redistricting tactics concentrating rivals into a few lopsided seats while splitting them elsewhere")
                        ),
                        historianExplanation = "FPTP's power stems from how district math, voter expectations, and boundary lines interact together."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_fptp_3",
                        prompt = "Why do regional parties like Tamil Nadu's DMK or Quebec's Bloc Québécois thrive under First-Past-the-Post while nationally dispersed small parties struggle?",
                        excerpt = "Duverger's Law compresses competition toward two viable contenders within each constituency—not necessarily the same two parties across every region of a federal nation.",
                        options = listOf(
                            "Because India and Canada legally reserve half of all FPTP seats for regional parties by quota",
                            "Because geographically concentrated voters let regional parties finish first inside their home districts, whereas a party winning 10% evenly nationwide finishes third everywhere",
                            "Because regional parties are exempt from Duverger's psychological effect during state elections",
                            "Because FPTP automatically converts regional vote shares into proportional bonus seats"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Concentration beats dispersion in FPTP: 10% of national votes packed into one state wins dozens of seats, while 10% spread evenly across 500 seats can win zero.",
                        distractorNudges = mapOf(
                            0 to "Neither India nor Canada has constitutional quotas reserving parliamentary seats for regional parties.",
                            2 to "Strategic voting still operates inside every constituency; regional parties simply ARE one of the top two local contenders in their home states.",
                            3 to "Pure FPTP has no proportional bonus seats—that belongs to Mixed-Member Proportional (MMP) systems."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Political Parties (1951)", "Maurice Duverger", "Classic formulation of mechanical and psychological effects of electoral rules."),
                    HistorianSource("Making Votes Count (1997)", "Gary W. Cox", "Rigorous strategic-coordination generalization of Duverger's Law (M+1 rule)."),
                    HistorianSource("The Formation of National Party Systems (2004)", "Pradeep Chhibber & Ken Kollman", "Explains how federalism shapes national vs. regional party systems under FPTP.")
                )
            ),

            // ── LESSON 7 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m2_proportional_mixed",
                eraId = "comp_mod2",
                orderInEra = 3,
                title = "Proportional Representation, Ranked Choice & MMP",
                subtitle = "Party-list PR, Germany's two-vote MMP, Ireland/Australia's STV ranked voting, and the 5% Weimar threshold lesson",
                region = "Electoral Engineering",
                dateLabel = "1919 – Present · PR, MMP & STV",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "Can a democracy make parliament mirror voters' exact preferences cleanly WITHOUT splintering into twenty chaotic micro-parties like 1920s Weimar Germany?",
                overviewSummary = "Most of the democratic world rejected winner-take-all districts in favor of proportional or mixed formulas: Party-List PR (Netherlands, Israel), Germany's celebrated two-vote Mixed-Member Proportional (MMP) hybrid, and ranked-choice Single Transferable Vote (Ireland, Australia)—paired with 5% thresholds to prevent Weimar-style fragmentation.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_pr_1",
                        chapterLabel = "CHAPTER I · MIRRORING THE ELECTORATE",
                        heading = "Party-List PR & the Weimar 5% Threshold Lesson",
                        dateStamp = "Weimar 1919 → Modern Europe",
                        narrative = "Proportional Representation (PR) starts from a simple fairness principle: if a party wins 18% of the national vote, it should hold roughly 18% of parliamentary seats—meaning almost zero votes are wasted. Voters choose party lists in multi-member districts, and mathematical divisors like D'Hondt or Sainte-Laguë translate vote shares into seats. Yet pure PR with no entry bar carries a famous historical warning: Germany's 1919 Weimar Republic used ultra-pure PR with virtually zero threshold, splintering the Reichstag into over a dozen fractious parties and paralyzing coalitions.",
                        primarySourceQuote = "The electoral system is the most specific manipulative instrument of politics.",
                        primarySourceAuthor = "Giovanni Sartori · Political Development and Political Engineering (1968)",
                        globalContextNote = "The Netherlands (0.67% effective threshold) and Israel (3.25% threshold) treat the entire country as one single nationwide district—delivering extraordinary proportionality alongside complex, fragile multi-party coalition talks.",
                        proScholarNote = "Open-list PR (Sweden, Finland, Brazil) lets voters pick individual candidates within a party's list, weakening party-boss control compared to closed-list PR (Spain, South Africa) where party leaders strictly fix candidate rankings.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Proportional Representation always causes chaotic government collapse and extremism.",
                            "Adding a modest 4%–5% legal threshold (as in Germany, Sweden, and New Zealand) filters out splinter micro-parties while preserving fair multi-party representation—producing some of the world's most stable, high-trust democracies."
                        ),
                        plainEnglishTakeaway = "Proportional Representation turns vote shares directly into seat shares, while a 4%–5% entry threshold prevents extreme parliamentary splintering."
                    ),
                    StoryCard(
                        id = "comp_c_pr_2",
                        chapterLabel = "CHAPTER II · BEST OF BOTH WORLDS?",
                        heading = "Germany's Two-Vote Mixed-Member Proportional (MMP)",
                        dateStamp = "Germany 1949 & New Zealand 1996",
                        narrative = "How do you keep a local constituency representative you can call about a broken bridge AND still ensure Parliament reflects national vote shares fairly? Postwar West Germany engineered an ingenious hybrid in 1949: Mixed-Member Proportional (MMP), later adopted by New Zealand in 1996 and Scotland. Every voter casts TWO ballots—a First Vote for a local district MP (winner-take-all) and a Second Vote for a national party list. Crucially, the Second Vote determines each party's total seat share (subject to a 5% threshold), topping up district wins with list seats.",
                        primarySourceQuote = "The Second Vote is the decisive vote: it ensures that the overall composition of the Bundestag mirrors the political will of the electorate while preserving personal accountability in every constituency.",
                        primarySourceAuthor = "German Bundestag Electoral Law Explainer · Federal Returning Officer",
                        globalContextNote = "Beware confusing MMP (compensatory, like Germany/New Zealand) with Mixed-Member Majoritarian/Parallel voting (non-compensatory, like Japan or South Korea), where list seats do NOT offset district disproportionality.",
                        proScholarNote = "Germany's 'overhang seats' (Überhangmandate)—when a party wins more local districts than its Second Vote share entitles—ballooned the Bundestag to 736 MPs in 2021, prompting a 2023 reform capping Parliament at 630 seats strictly by Second Vote share.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Germany's two-vote MMP system combines a local district MP with proportional national party balance—filtered through a 5% stability threshold."
                    ),
                    StoryCard(
                        id = "comp_c_pr_3",
                        chapterLabel = "CHAPTER III · RANKING YOUR CHOICES",
                        heading = "Ranked-Choice Voting: IRV & Single Transferable Vote",
                        dateStamp = "Ireland, Malta & Australia",
                        narrative = "What if voters hate picking only one party or worrying about 'spoiling' an election? Ranked-choice ballots let you number candidates 1, 2, 3 in true preference order. In single-winner races (Australia's House of Representatives or Maine/Alaska), Instant-Runoff Voting (IRV) eliminates the last-place candidate and transfers their ballots to voters' second choices until someone clears 50%. In multi-winner districts (Ireland's Dáil and Australia's Senate), Single Transferable Vote (STV) transfers BOTH surplus winner votes and eliminated ballots—delivering proportionality without rigid party lists.",
                        globalContextNote = "Ireland has used STV continuously since 1922, letting voters cross party lines freely (ranking a favorite independent #1 and a moderate party rival #2) while keeping strong local constituency service.",
                        proScholarNote = "In social choice theory, Kenneth Arrow's Impossibility Theorem (1951) proved mathematically that NO ranked voting system can simultaneously satisfy every ideal fairness axiom—meaning every electoral reform is a conscious normative trade-off.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "Ranked-choice voting (IRV and STV) lets you back your genuine first choice without wasting your vote if they get eliminated."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_pr_1",
                        prompt = "Order these landmark experiments in proportional and mixed electoral engineering.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_pr_o1", "Weimar Republic adopts pure PR without a high legal threshold, illustrating fragmentation risks", "1919"),
                            ChronologyEventItem("comp_pr_o2", "West Germany establishes two-vote MMP with a 5% Bundestag stability threshold", "1949"),
                            ChronologyEventItem("comp_pr_o3", "New Zealand voters adopt German-style MMP by referendum, replacing Westminster FPTP", "1996")
                        ),
                        historianExplanation = "Electoral designers learned directly from Weimar's hyper-fragmentation when crafting postwar Germany's threshold-guarded MMP and New Zealand's 1996 reform."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_pr_2",
                        prompt = "Match each electoral system to its exact ballot and seat-allocation logic.",
                        pairs = listOf(
                            ConceptPair("comp_pr_m1", "Mixed-Member Proportional (MMP)", "Two votes: local district MPs plus compensatory party-list seats matching national share"),
                            ConceptPair("comp_pr_m2", "Single Transferable Vote (STV)", "Multi-winner ranked-choice ballot transferring surplus and eliminated votes without party lists"),
                            ConceptPair("comp_pr_m3", "5% Electoral Threshold", "Minimum national vote share required to enter parliament, curbing micro-party splintering")
                        ),
                        historianExplanation = "Modern electoral engineering tunes proportionality, local links, and party fragmentation with mathematical precision."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_pr_3",
                        prompt = "What separates Germany's compensatory MMP system from Japan's parallel (mixed-member majoritarian) voting system?",
                        excerpt = "Both systems hand voters two ballots—one for a local district candidate and one for a party list—yet their seat outcomes diverge sharply.",
                        options = listOf(
                            "Germany's system abolishes political parties completely whereas Japan allows only two parties",
                            "In MMP, party-list seats compensate for district wins so total parliamentary seats match each party's national vote share; in parallel systems, the two tiers are tallied separately with no compensation",
                            "Parallel voting requires voters to rank every candidate from 1 to 10 on a single ballot",
                            "Germany's MMP system forbids parties with more than 5% of the vote from winning local districts"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Compensatory linkage is the magic ingredient of MMP: without it, parallel tiers still produce substantial majoritarian seat bonuses for the largest party.",
                        distractorNudges = mapOf(
                            0 to "Both Germany and Japan are vibrant multiparty democracies built around competitive political parties.",
                            2 to "Ranking candidates 1, 2, 3 describes STV or IRV, not parallel two-ballot voting.",
                            3 to "In MMP, parties above 5% regularly win local districts; their party-list top-ups simply adjust total seats to match their Second Vote share."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Comparative Constitutional Engineering (1994)", "Giovanni Sartori", "Classic comparative analysis of electoral formulas, thresholds, and party incentives."),
                    HistorianSource("Seats and Votes (1989)", "Rein Taagepera & Matthew Soberg Shugart", "Foundational quantitative study of district magnitude and electoral math."),
                    HistorianSource("Electoral System Design Handbook", "International IDEA", "Global comparative reference covering FPTP, PR, MMP, and STV.")
                )
            ),

            // ── LESSON 8 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m2_coalitions_veto",
                eraId = "comp_mod2",
                orderInEra = 4,
                title = "Coalition Math & Veto Players",
                subtitle = "Minimum winning coalitions, kingmakers, George Tsebelis's veto players, and the stability-versus-gridlock trade-off",
                region = "Coalitions & Veto Players",
                dateLabel = "1962 – Present · Riker & Tsebelis",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Why can a tiny 6% party sometimes dictate cabinet policy more effectively than a 40% giant—and why do some democracies pass bold reforms overnight while others stall for decades?",
                overviewSummary = "Once votes are counted, governance becomes a game of coalition bargaining and institutional gates: William Riker's 'minimum winning coalition,' pivotal kingmakers, and George Tsebelis's unifying 'Veto Player Theory'—which explains why the number and ideological distance of veto players predict policy stability versus gridlock across every regime type.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_veto_1",
                        chapterLabel = "CHAPTER I · COALITION BARGAINING",
                        heading = "Minimum Winning Coalitions & Pivotal Kingmakers",
                        dateStamp = "William Riker · 1962",
                        narrative = "When no single party clears 50% of parliamentary seats, post-election coalition bargaining begins. Game theorist William Riker noticed a powerful 'size principle': office-seeking parties prefer a 'minimum winning coalition'—just enough partners to cross 50%, with zero surplus members diluting cabinet ministries. Yet policy ideology matters too: 'minimal connected winning' coalitions link ideologically adjacent neighbors. That hands extraordinary leverage to a small centrist 'kingmaker' party (like Germany's FDP for decades), which can pivot left or right and extract key ministries far beyond its vote share.",
                        primarySourceQuote = "In social situations similar to n-person, zero-sum games with side-payments, participants create coalitions just as large as they believe will ensure winning and no larger.",
                        primarySourceAuthor = "William H. Riker · The Theory of Political Coalitions (1962)",
                        globalContextNote = "Scandinavian democracies (Denmark, Sweden, Norway) frequently defy Riker by governing smoothly through 'minority cabinets'—relying on issue-by-issue legislative deals with external support parties rather than formal coalition seats.",
                        proScholarNote = "Kaare Strøm's Minority Government and Majority Rule (1990) showed minority cabinets aren't signs of failure: when parliamentary committees hold strong policy influence, outside parties can shape laws effectively without taking the electoral blame of joining cabinet.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Coalition governments are always weaker, more corrupt, and shorter-lived than single-party governments.",
                            "Cross-national data across Europe and Asia shows well-institutionalized coalition contracts (like Germany's 'traffic light' or grand coalitions and India's 1999–2014 full-term UPA/NDA governments) routinely serve complete five-year terms with broader policy consensus."
                        ),
                        plainEnglishTakeaway = "Parties usually build the smallest coalition needed to clear 50%—giving pivotal centrist 'kingmakers' huge leverage over cabinet ministries and policy."
                    ),
                    StoryCard(
                        id = "comp_c_veto_2",
                        chapterLabel = "CHAPTER II · THE UNIFYING LENS",
                        heading = "George Tsebelis and Veto Player Theory",
                        dateStamp = "George Tsebelis · 2002",
                        narrative = "Tired of arguing over labels like 'presidential' versus 'parliamentary,' political scientist George Tsebelis proposed one elegant unifying metric: count the 'veto players'—every individual or collective actor whose agreement is required to change the policy status quo. Veto players come in two types: 'institutional' (created by the constitution, such as the US House, Senate, and President) and 'partisan' (created by politics, such as each party inside a Belgian or German coalition cabinet). More veto players—and wider ideological distance between them—lock in policy stability.",
                        primarySourceQuote = "To change policies—or, as we will say, to change the legislative status quo—a certain number of individual or collective actors have to agree to the proposed change. I call such actors veto players.",
                        primarySourceAuthor = "George Tsebelis · Veto Players: How Political Institutions Work (2002)",
                        globalContextNote = "Tsebelis's lens reveals surprising twins: a single-party UK parliamentary government (1 veto player) can rewrite national policy overnight, whereas Italy's five-party parliamentary coalition and the divided US federal system both behave as high-veto regimes.",
                        proScholarNote = "Tsebelis proved the 'absorption rule': if a second institutional chamber (e.g., an upper house) is controlled by the exact same cohesive party as the lower house, its ideological preferences overlap completely—so it is 'absorbed' and adds zero extra policy gridlock.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Count how many independent actors can say 'no'—and how far apart their views are—to predict whether a country changes policy fast or locks into status-quo gridlock."
                    ),
                    StoryCard(
                        id = "comp_c_veto_3",
                        chapterLabel = "CHAPTER III · THE DOUBLE-EDGED SWORD",
                        heading = "Credible Commitment vs. Legislative Gridlock",
                        dateStamp = "US, Belgium & Global Investors",
                        narrative = "Are lots of veto players good or bad? Comparative politics reveals an unavoidable double-edged sword. High-veto systems (like the United States, Switzerland, or Belgium—which once spent 541 days negotiating a federal coalition) excel at 'credible commitment' and minority protection: investors, courts, and regional minorities know no sudden bare majority can confiscate rights or overturn long-term rules overnight. Yet when urgent crises hit—climate transitions, debt ceilings, or healthcare overhauls—high ideological distance among veto players can trap a society in dangerous legislative paralysis.",
                        globalContextNote = "Independent courts and central banks act as specialized non-elected veto players: when elected partisan veto players deadlock completely, courts and bureaucrats inevitably gain greater interpretive discretion.",
                        proScholarNote = "Tsebelis predicted a striking downstream effect: in high-veto democracies where passing new statutes is extraordinarily hard, constitutional courts become far more politically powerful because legislators cannot easily coordinate to overturn a judicial interpretation.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "High veto counts protect rights and create predictable laws, but when polarization widens the gap between veto players, urgent reforms stall."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_veto_1",
                        prompt = "Sequence these foundational breakthroughs in coalition and veto-player political science.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_vt_o1", "William Riker formulates the 'minimum winning coalition' size principle", "1962"),
                            ChronologyEventItem("comp_vt_o2", "Kaare Strøm explains the rational logic of stable minority cabinets in parliamentary Europe", "1990"),
                            ChronologyEventItem("comp_vt_o3", "George Tsebelis publishes Veto Players unifying presidential, parliamentary, and coalition analysis", "2002")
                        ),
                        historianExplanation = "Comparative institutional theory evolved from counting coalition seats to explaining minority deals and unifying all regime types via veto players."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_veto_2",
                        prompt = "Match each coalition or veto-player concept to its real-world political mechanic.",
                        pairs = listOf(
                            ConceptPair("comp_vt_m1", "Minimum Winning Coalition", "A coalition containing just enough parties to clear 50% with no surplus members"),
                            ConceptPair("comp_vt_m2", "Institutional Veto Player", "A constitutionally mandated gatekeeper such as a President or independent Senate"),
                            ConceptPair("comp_vt_m3", "Partisan Veto Player", "An individual political party inside a governing coalition whose withdrawal collapses cabinet")
                        ),
                        historianExplanation = "Combining institutional and partisan veto counts predicts policy agility far better than simple regime labels."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_veto_3",
                        prompt = "Under George Tsebelis's Veto Player Theory, what happens when the number of veto players increases AND the ideological distance between them widens?",
                        excerpt = "Significant policy departures from the status quo become increasingly difficult as the winset of mutually acceptable reforms shrinks.",
                        options = listOf(
                            "Parliament passes radical constitutional overhauls much faster because more parties contribute ideas",
                            "Policy stability rises sharply—protecting existing commitments and minorities while raising the risk of legislative gridlock during crises",
                            "Constitutional courts lose all influence because lawmakers effortlessly overturn every ruling",
                            "The regime automatically converts from parliamentary to presidential governance"
                        ),
                        correctIndex = 1,
                        historianExplanation = "More veto players spaced farther apart shrink the 'winset' of bills everyone can accept—making sudden radical swings rare while heightening gridlock risk.",
                        distractorNudges = mapOf(
                            0 to "More ideologically distant actors who must ALL agree slows radical change down dramatically rather than speeding it up.",
                            2 to "Tsebelis showed the exact opposite: when legislators cannot easily pass corrective statutes, judicial and bureaucratic autonomy actually grows.",
                            3 to "Veto counts shift across election cycles within the same constitution without changing formal regime type."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Theory of Political Coalitions (1962)", "William H. Riker", "Game-theoretic classic introducing the minimum winning coalition principle."),
                    HistorianSource("Minority Government and Majority Rule (1990)", "Kaare Strøm", "Explains why minority parliamentary cabinets succeed across Europe."),
                    HistorianSource("Veto Players: How Political Institutions Work (2002)", "George Tsebelis", "Unifying institutional theory explaining policy stability and gridlock across all regimes.")
                )
            )
        )
    )
}

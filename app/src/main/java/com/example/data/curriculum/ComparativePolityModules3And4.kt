package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object ComparativePolityModules3And4 {

    val module3 = HistoricalEra(
        id = "comp_mod3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Federalism, Courts & Global Constitutional Models",
        subtitle = "Stepan's coming-together vs. holding-together federalism, bicameral chambers, diffuse vs. Kelsenian constitutional courts, and independent central banks",
        dateRange = "Territorial & Judicial Power",
        bannerResId = null,
        artifactName = "Kelsen's Constitutional Court Charter & Federal Compact",
        artifactOrigin = "Vienna, Washington & Bonn · 1787 – 1949",
        artifactDescription = "A comparative constitutional blueprint uniting territorial federal division, bicameral upper chambers, Kelsenian constitutional review, and credible-commitment institutions.",
        lessons = listOf(
            // ── LESSON 9 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m3_federal_unitary",
                eraId = "comp_mod3",
                orderInEra = 1,
                title = "Coming-Together vs. Holding-Together Federalism",
                subtitle = "Alfred Stepan's territorial typology: US/Swiss bargains, Indian/Belgian holding-together federations, and unitary devolution",
                region = "Regime Architecture",
                dateLabel = "1787 – Present · Alfred Stepan",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "Why can the UK Parliament legally rewrite Scotland's devolved powers tomorrow, while neither Washington nor New Delhi can simply abolish a state's constitutional authority?",
                overviewSummary = "Territorial power is not a simple binary between federal and unitary states. Political scientist Alfred Stepan revealed that 'coming-together' federations (US, Switzerland) pool prior sovereign units to limit central power, whereas 'holding-together' federations (India, Belgium, Spain) decentralize asymmetrically to keep diverse nations united—distinct from revocable devolution in unitary states like the UK and Japan.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_fed_1",
                        chapterLabel = "CHAPTER I · TWO ORIGINS OF FEDERALISM",
                        heading = "Alfred Stepan: Coming Together vs. Holding Together",
                        dateStamp = "Alfred Stepan · 1999",
                        narrative = "Not all federations are born for the same reason. Political scientist Alfred Stepan solved a major comparative puzzle by separating federations by their origin story. 'Coming-together' federations—like the United States (1787), Switzerland (1848), and Australia (1901)—arise when previously independent states bargain voluntarily to pool defense and trade while fiercely guarding residual sovereignty. By contrast, 'holding-together' federations—like India (1950), Belgium (1993), and Spain's regional system—begin as unitary states that deliberately devolve constitutional autonomy downward to preserve unity across deeply diverse linguistic or cultural regions.",
                        primarySourceQuote = "Almost all democratic federal systems fall along a continuum between 'coming-together' federalism—designed to constrain the center—and 'holding-together' federalism—crafted to hold a multicultural polity together democratically.",
                        primarySourceAuthor = "Alfred Stepan · Federalism and Democracy (Journal of Democracy, 1999)",
                        globalContextNote = "Stepan also noted a third coerced type—'putting-together' federalism (the USSR)—which held republics together by single-party force rather than democratic consent and shattered the instant coercion lifted in 1991.",
                        proScholarNote = "William Riker's classic 1964 theory assumed all federations were military 'coming-together' bargains; Stepan proved that multinational postcolonial and European democracies instead invent asymmetric 'holding-together' federalism.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "In every federal country, all states or provinces hold identical powers and equal representation.",
                            "Only symmetrical coming-together federations (like the US) insist on identical status. Holding-together federations like India (Art. 371A–J), Canada (Quebec), and Spain (Basque/Catalan charters) rely on asymmetric federalism to accommodate distinct historical communities."
                        ),
                        plainEnglishTakeaway = "Coming-together federations unite separate states to check the center; holding-together federations share power downward to keep diverse nations united."
                    ),
                    StoryCard(
                        id = "comp_c_fed_2",
                        chapterLabel = "CHAPTER II · DEVOLUTION VS. CONSTITUTIONAL RIGHT",
                        heading = "Unitary States & Asymmetric Devolution",
                        dateStamp = "UK 1998, France & Japan",
                        narrative = "In a unitary state—such as France, Japan, or the United Kingdom—constitutional sovereignty rests exclusively in one national parliament. Yet unitary does not mean every village is micromanaged from the capital! Through 'devolution,' central parliaments can delegate sweeping budgets and regional assemblies downward. In 1998, Britain's Devolution Acts established the Scottish Parliament, Welsh Senedd, and Northern Ireland Assembly. The crucial legal line separating devolution from true federalism? Under British parliamentary sovereignty, Westminster retains formal constitutional authority to amend or claw back devolved powers unilaterally.",
                        primarySourceQuote = "Power devolved is power retained.",
                        primarySourceAuthor = "Enoch Powell · House of Commons Debate on Devolution (1977)",
                        globalContextNote = "France's 1982 Defferre decentralization laws and Japan's 1999 Omnibus Decentralization Act granted prefectures and municipalities wide administrative authority while keeping single unitary constitutional sovereignty.",
                        proScholarNote = "Although Westminster legally retains authority under the Scotland Act 1998, the Sewel Convention states Parliament will 'not normally' legislate on devolved Scottish matters without Holyrood's consent—though the UK Supreme Court ruled in Miller (2017) that Sewel is a political norm, not a judicially enforceable federal lock.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Federalism locks regional powers inside an entrenched constitution; unitary devolution delegates power downward while keeping final legal supremacy at the center."
                    ),
                    StoryCard(
                        id = "comp_c_fed_3",
                        chapterLabel = "CHAPTER III · THE FISCAL ENGINE",
                        heading = "Laboratories of Democracy vs. Regional Inequality",
                        dateStamp = "US, Germany & Fiscal Equalization",
                        narrative = "Why do economists and political scientists debate territorial power so fiercely? On the upside, federalism turns regions into what US Justice Louis Brandeis called 'laboratories of democracy'—letting one state test universal health coverage, digital governance, or school reforms before the whole country adopts them. Yet decentralization carries a sharp trade-off: wealthy regions can fund gleaming hospitals while poorer regions fall behind. Germany's Basic Law counters this through strict horizontal fiscal equalization ('uniform living conditions'), whereas America tolerates wide interstate disparities in schools and taxes.",
                        globalContextNote = "Canada's Constitution Act (Section 36) explicitly commits Ottawa to 'equalization payments' so every province can deliver comparable public services at roughly comparable tax rates—mirroring India's Finance Commission transfers.",
                        proScholarNote = "Barry Weingast's 'market-preserving federalism' argues subnational fiscal competition curbs predatory taxation and spurs innovation—while critics like Jonathan Rodden show poorly designed federal bailouts (e.g., 1990s Argentina/Brazil) can trigger national debt crises.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Federalism sparks local policy innovation and regional self-rule, but requires fiscal equalization mechanisms so poorer regions aren't left behind."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_fed_1",
                        prompt = "Order these milestones in the global evolution of federal and devolved territorial power.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_fd_o1", "US Constitution establishes the classic 'coming-together' symmetrical federation", "1787"),
                            ChronologyEventItem("comp_fd_o2", "Belgium transforms formally from a unitary monarchy into a linguistic 'holding-together' federation", "1993"),
                            ChronologyEventItem("comp_fd_o3", "UK Devolution Acts create the Scottish Parliament and Welsh Assembly within a unitary state", "1998")
                        ),
                        historianExplanation = "Territorial architectures evolved from 18th-century coming-together compacts to late-20th-century linguistic federations and unitary devolution."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_fed_2",
                        prompt = "Match each territorial governance model to its defining constitutional rule.",
                        pairs = listOf(
                            ConceptPair("comp_fd_m1", "Coming-Together Federalism", "Formerly sovereign states pool defense and trade while constitutionally constraining the center"),
                            ConceptPair("comp_fd_m2", "Holding-Together Federalism", "A diverse state decentralizes entrenched asymmetric autonomy to preserve democratic unity"),
                            ConceptPair("comp_fd_m3", "Unitary Devolution", "Central parliament delegates regional assemblies whose legal scope remains statutorily revocable")
                        ),
                        historianExplanation = "Separating constitutional entrenchment from statutory delegation distinguishes true federations from devolved unitary states."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_fed_3",
                        prompt = "What is the decisive legal distinction between UK devolution to Scotland and federal state autonomy in India or Germany?",
                        excerpt = "Under unitary devolution, regional parliaments exercise sweeping daily governance—yet owe their statutory existence and scope to an Act of the sovereign central Parliament.",
                        options = listOf(
                            "Devolved unitary assemblies are prohibited from collecting any taxes or funding schools",
                            "In true federations, subnational powers are entrenched in a higher constitution that the central legislature cannot unilaterally repeal, whereas UK devolution rests on ordinary Westminster statutes",
                            "Federal systems forbid regional languages inside state parliaments while unitary devolution mandates them",
                            "Unitary states cannot hold competitive multiparty regional elections"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Entrenchment is the bright line: federal states hold constitutionally protected jurisdictions, whereas Westminster's statutory devolution legally remains revocable by Parliament.",
                        distractorNudges = mapOf(
                            0 to "The Scottish Parliament runs healthcare, education, and partial income taxation; the difference is constitutional entrenchment, not policy scope.",
                            2 to "Federations like Switzerland, Belgium, Canada, and India thrive precisely by protecting regional languages constitutionally.",
                            3 to "Scotland, Wales, and Japan hold vibrant multiparty regional elections inside unitary constitutional frameworks."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Federalism and Democracy: Beyond the U.S. Model (1999)", "Alfred Stepan", "Introduced the landmark coming-together vs. holding-together federal typology."),
                    HistorianSource("Federalism: Origin, Operation, Significance (1964)", "William H. Riker", "Classic bargain theory of federal formation and stability."),
                    HistorianSource("Hamilton's Paradox: The Promise and Peril of Fiscal Federalism (2006)", "Jonathan Rodden", "Comparative analysis of federal fiscal bailouts and decentralization.")
                )
            ),

            // ── LESSON 10 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m3_bicameral_chambers",
                eraId = "comp_mod3",
                orderInEra = 2,
                title = "Upper Houses & Territorial Representation",
                subtitle = "Symmetric vs. asymmetric bicameralism, US Senate & German Bundesrat vs. UK Lords/Rajya Sabha, and malapportionment",
                region = "Coalitions & Veto Players",
                dateLabel = "1787 – Present · Bicameral Design",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "Should a tiny state of 580,000 people get the exact same voting power in an upper legislative chamber as a megastate of 39 million—and why did Sweden and New Zealand abolish their upper houses altogether?",
                overviewSummary = "Nearly forty percent of world legislatures split into two chambers, yet upper houses behave radically differently depending on two axes—power symmetry and membership incongruence: veto-wielding federal chambers (US Senate, German Bundesrat), revising chambers (UK Lords, Indian Rajya Sabha), and unicameral parliaments (Sweden, New Zealand).",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_bic_1",
                        chapterLabel = "CHAPTER I · TWO AXES OF BICAMERALISM",
                        heading = "Symmetric Veto Chambers vs. Revising Chambers",
                        dateStamp = "Arend Lijphart · Bicameral Typology",
                        narrative = "Why have two legislative chambers instead of one? Historically, upper houses either represented aristocratic estates or gave federal states a territorial voice. Comparativists classify bicameral legislatures along two axes: 'symmetry' (does the upper house have equal veto power over bills and budgets?) and 'incongruence' (is it elected differently so its political makeup differs from the lower house?). Strong bicameralism—like the US Senate, Swiss Council of States, or Australian Senate—combines BOTH equal veto power and distinct territorial composition, turning the upper house into a formidable institutional veto player.",
                        primarySourceQuote = "A strong bicameral system requires two conditions: the two chambers must have roughly equal formal constitutional powers, and they must be selected by different methods so their compositions differ.",
                        primarySourceAuthor = "Arend Lijphart · Patterns of Democracy (1999)",
                        globalContextNote = "Germany's Bundesrat offers a unique 'executive-federal' twist: its members are not separately elected senators, but sitting State Cabinet ministers instructed to cast each Land's block vote on laws affecting state administration.",
                        proScholarNote = "When two chambers have identical powers AND nearly identical partisan majorities (like postwar Italy's 'perfect bicameralism'), scholars call it 'redundant bicameralism'—adding delay without bringing distinct territorial perspectives.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Every democracy needs an upper house to protect human rights and prevent hasty legislation.",
                            "Highly stable, high-rights democracies including Sweden (abolished its upper house in 1971), Denmark (1953), New Zealand (1950), and South Korea operate smoothly as unicameral parliaments—relying instead on proportional voting, strong committees, and judicial review."
                        ),
                        plainEnglishTakeaway = "Upper houses matter most when they hold real veto power AND represent citizens differently from the lower house."
                    ),
                    StoryCard(
                        id = "comp_c_bic_2",
                        chapterLabel = "CHAPTER II · ASYMMETRIC REVISING CHAMBERS",
                        heading = "Sober Second Thought: UK Lords & Indian Rajya Sabha",
                        dateStamp = "UK 1911 & India 1950",
                        narrative = "When an unelected or indirectly elected upper chamber tries to block the people's directly elected lower house on taxes and budgets, democratic crises erupt—as happened when Britain's House of Lords rejected the 1909 'People's Budget.' Britain's 1911 Parliament Act answered by engineering 'asymmetric bicameralism': the House of Commons holds final supremacy over money bills and can override Lords delays after one year. India's Rajya Sabha adopts a tailored middle ground: subordinate on Article 110 Money Bills (14-day review), yet an equal co-veto player on Constitutional Amendments and ordinary laws.",
                        globalContextNote = "Canada's appointed Senate similarly practices asymmetric deference—routinely improving technical legislation and conducting deep policy inquiries while rarely vetoing major bills passed by the elected House of Commons.",
                        proScholarNote = "Even weak or revising chambers add measurable legislative value: Meg Russell's research on the UK House of Lords shows crossbench experts and former judges force hundreds of technical government amendments without triggering American-style budget shutdowns.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Asymmetric upper houses act as 'chambers of sober second thought'—refining bills and safeguarding federalism without paralyzing elected budgets."
                    ),
                    StoryCard(
                        id = "comp_c_bic_3",
                        chapterLabel = "CHAPTER III · THE ARITHMETIC OF FAIRNESS",
                        heading = "Territorial Equality vs. Malapportionment",
                        dateStamp = "Samuels & Snyder · Global Malapportionment",
                        narrative = "Giving every federal state equal seats in an upper chamber solves one democratic fear (big states bullying small states) by creating another: severe 'malapportionment,' where one voter's ballot weighs dramatically more than another's. In the US Senate, Wyoming (under 600,000 residents) and California (39 million) each hold two seats—a 66-to-1 voting weight ratio. Brazil and Argentina show similarly steep Senate malapportionment. Germany and India deliberately soften this tension by using 'degressive proportionality'—granting populous states more upper-house seats than tiny states, yet still padding smaller states above pure population math.",
                        primarySourceQuote = "Upper-chamber malapportionment is the constitutional price many coming-together federations paid to persuade small regions to join—and it persistently tilts fiscal transfers toward over-represented rural states.",
                        primarySourceAuthor = "David Samuels & Richard Snyder · The Value of a Vote (British Journal of Political Science, 2001)",
                        globalContextNote = "The European Parliament uses degressive proportionality across EU member states too—giving tiny Malta 6 MEPs and populous Germany 96 MEPs rather than equal seats or pure 1-to-1 population shares.",
                        proScholarNote = "Samuels and Snyder's landmark global index found that malapportioned upper houses in federal Latin America and the US measurably steer disproportionate infrastructure funds and tax breaks toward sparsely populated, over-represented states.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Equal-per-state Senates protect small regions at the cost of unequal individual votes; Germany and India soften that gap using weighted population tiers."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_bic_1",
                        prompt = "Order these defining milestones in modern bicameral and unicameral institutional evolution.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_bc_o1", "UK Parliament Act strips the House of Lords of its absolute veto over Money Bills", "1911"),
                            ChronologyEventItem("comp_bc_o2", "West Germany creates the Bundesrat composed directly of sitting State Cabinet delegations", "1949"),
                            ChronologyEventItem("comp_bc_o3", "Sweden abolishes its bicameral upper chamber to operate a proportional unicameral Riksdag", "1971")
                        ),
                        historianExplanation = "Modern democracies diverged deliberately across three paths: asymmetric revising chambers (UK), executive-federal chambers (Germany), and proportional unicameralism (Sweden)."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_bic_2",
                        prompt = "Match each legislative chamber model to its exact institutional mechanics.",
                        pairs = listOf(
                            ConceptPair("comp_bc_m1", "German Bundesrat", "Sitting state ministers casting block votes on laws impacting regional administration"),
                            ConceptPair("comp_bc_m2", "Asymmetric Bicameralism", "Directly elected lower house controls budgets while upper house revises and delays bills"),
                            ConceptPair("comp_bc_m3", "Malapportionment", "Sharp divergence in voter-to-seat ratios favoring sparsely populated territories")
                        ),
                        historianExplanation = "Understanding symmetry, territorial weighting, and ministerial representation explains why upper chambers vary from mighty veto gates to technical reviewers."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_bic_3",
                        prompt = "How do Germany's Bundesrat and India's Rajya Sabha reduce the severe individual-vote inequality found in the US and Brazilian Senates?",
                        excerpt = "Pure territorial equality grants tiny states identical upper-house weight to megastates, whereas weighted territorial chambers balance regional voice with population size.",
                        options = listOf(
                            "By banning states with fewer than five million people from sending any delegates",
                            "By allocating seats through weighted/degressive population tiers—giving larger states more seats than tiny states while still ensuring small states retain meaningful representation",
                            "By choosing all upper-house senators exclusively by random citizen lottery",
                            "By preventing their upper houses from voting on any constitutional amendments"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Weighted allocation (e.g., 3 to 6 Bundesrat votes per German Land; population-scaled Rajya Sabha seats) tempers extreme malapportionment while preserving territorial voice.",
                        distractorNudges = mapOf(
                            0 to "Every German Land (even tiny Bremen) and every Indian state retains guaranteed upper-house seats.",
                            2 to "Neither the Bundesrat nor the Rajya Sabha uses lottery selection; Bundesrat delegates are state cabinet ministers and Rajya Sabha MPs are elected by State Assemblies.",
                            3 to "Both the Bundesrat (two-thirds vote) and the Rajya Sabha hold decisive constitutional-amendment vetoes."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Patterns of Democracy (1999)", "Arend Lijphart", "Foundational symmetry-and-incongruence typology of bicameral chambers."),
                    HistorianSource("The Value of a Vote: Malapportionment in Comparative Perspective (2001)", "David Samuels & Richard Snyder", "Global quantitative measurement of legislative malapportionment and fiscal effects."),
                    HistorianSource("The Contemporary House of Lords (2013)", "Meg Russell", "Empirical study of how asymmetric revising chambers improve legislation.")
                )
            ),

            // ── LESSON 11 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m3_judicial_models",
                eraId = "comp_mod3",
                orderInEra = 3,
                title = "Diffuse vs. Concentrated Judicial Review",
                subtitle = "American Marbury v. Madison diffuse review vs. Hans Kelsen's European Constitutional Courts vs. UK/NZ weak-form review",
                region = "Regime Architecture",
                dateLabel = "1803 – Present · Marshall & Kelsen",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "If a parliament passes an unconstitutional law, should ANY ordinary trial judge be allowed to strike it down—or only one specialized Constitutional Court—or should Parliament itself always have the final word?",
                overviewSummary = "Across democracies, judicial power follows three distinct global architectures: American 'diffuse' review (Marbury v. Madison, 1803), Hans Kelsen's European 'concentrated' Constitutional Courts (Austria 1920, Germany 1949, South Africa 1996), and Commonwealth 'weak-form' parliamentary review (UK, New Zealand, Canada).",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_jud_1",
                        chapterLabel = "CHAPTER I · THE AMERICAN MODEL",
                        heading = "Diffuse Judicial Review: Marbury v. Madison",
                        dateStamp = "Washington · 24 Feb 1803",
                        narrative = "In 1803, Chief Justice John Marshall transformed global constitutional law in Marbury v. Madison. Faced with a statutory clash against the US Constitution, Marshall declared that whenever an ordinary Act of Congress contradicts the higher written Constitution, judges are duty-bound to enforce the Constitution and strike down the statute. America pioneered 'diffuse' (decentralized) review: ANY ordinary court—from a federal trial judge in Texas to the Supreme Court—can declare a law unconstitutional inside a real concrete lawsuit, with appeals climbing upward through a single generalist judiciary.",
                        primarySourceQuote = "It is emphatically the province and duty of the judicial department to say what the law is.",
                        primarySourceAuthor = "Chief Justice John Marshall · Marbury v. Madison (1803)",
                        globalContextNote = "India, Japan, Canada, Australia, and Argentina all operate variations of diffuse review within generalist court hierarchies—requiring real legal disputes ('concrete review') rather than hypothetical political debates.",
                        proScholarNote = "Constitutional scholar Alexander Bickel named the core tension of strong judicial review the 'counter-majoritarian difficulty': why should unelected life-tenured judges overturn laws enacted by millions of voters' elected representatives?",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Every country with a strong Supreme Court lets ordinary lower-court judges strike down unconstitutional national laws.",
                            "False! Across most of continental Europe (Germany, France, Italy, Spain) and South Africa, ordinary trial and appellate judges CANNOT strike down parliamentary statutes—they must refer constitutional questions up to a single specialized Constitutional Court."
                        ),
                        plainEnglishTakeaway = "In American-style diffuse review, any regular court can strike down an unconstitutional law while deciding a real lawsuit."
                    ),
                    StoryCard(
                        id = "comp_c_jud_2",
                        chapterLabel = "CHAPTER II · THE EUROPEAN MODEL",
                        heading = "Hans Kelsen & Concentrated Constitutional Courts",
                        dateStamp = "Austria 1920, Germany 1949 & South Africa 1996",
                        narrative = "Why did Europe reject the American model? Civil-law jurists distrusted conservative career trial judges striking down social legislation. In 1920, Austrian legal philosopher Hans Kelsen invented a bold alternative: a single, specialized 'Constitutional Court' sitting outside the ordinary judiciary with an exclusive monopoly on invalidating statutes. Adopted after World War II by West Germany's mighty Bundesverfassungsgericht in Karlsruhe, Italy, Spain, South Korea, and post-apartheid South Africa (1996), Kelsenian courts even perform 'abstract review'—checking a statute's constitutionality at an opposition party's request before anyone suffers harm.",
                        primarySourceQuote = "A constitution in which the guarantee of annulment of unconstitutional acts is lacking is not, in the full technical sense, an obligatory legal norm.",
                        primarySourceAuthor = "Hans Kelsen · Judicial Review of Legislation (1942)",
                        globalContextNote = "Notice how Kelsenian appointment rules guard democratic legitimacy: instead of life tenure, judges on Germany's and South Africa's Constitutional Courts serve a single non-renewable 12-year term, chosen by cross-party legislative supermajorities.",
                        proScholarNote = "Tom Ginsburg's 'insurance theory of judicial review' explains why Kelsenian constitutional courts exploded globally after 1989: uncertain politicians facing competitive elections voluntarily create strong independent courts as insurance protecting them when they inevitably become the opposition.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Kelsen's European model concentrates constitutional review in one specialized court with fixed non-renewable terms and cross-party supermajority appointments."
                    ),
                    StoryCard(
                        id = "comp_c_jud_3",
                        chapterLabel = "CHAPTER III · THE COMMONWEALTH MIDDLE WAY",
                        heading = "Parliamentary Sovereignty & Weak-Form Dialogue",
                        dateStamp = "UK, New Zealand & Canada",
                        narrative = "What if a democracy believes elected lawmakers—not robed judges—should hold final authority over contested rights? Under classic British Parliamentary Sovereignty (A. V. Dicey), no court can strike down an Act of Parliament. Yet late-twentieth-century Commonwealth democracies invented an ingenious middle way called 'weak-form' or 'dialogic' judicial review. Under the UK Human Rights Act (1998) and New Zealand's Bill of Rights, courts can issue a formal 'Declaration of Incompatibility' shaming a rights-violating law—prompting political debate while leaving Parliament legally free to amend or retain it.",
                        globalContextNote = "Canada's 1982 Charter of Rights innovated Section 33 (the 'Notwithstanding Clause'), permitting federal or provincial parliaments to override certain court rights rulings temporarily for five years—forcing transparent democratic accountability.",
                        proScholarNote = "Stephen Gardbaum's The New Commonwealth Model of Constitutionalism (2013) argues weak-form review dissolves Bickel's counter-majoritarian difficulty by giving courts an alerting voice without giving them an unreviewable last word.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Weak-form Commonwealth review lets judges flag rights violations publicly while preserving elected Parliament's ultimate legal say."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_jud_1",
                        prompt = "Order these foundational milestones across the world's three judicial-review architectures.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_jd_o1", "US Supreme Court establishes diffuse judicial review in Marbury v. Madison", "1803"),
                            ChronologyEventItem("comp_jd_o2", "Austria establishes the world's first concentrated Constitutional Court designed by Hans Kelsen", "1920"),
                            ChronologyEventItem("comp_jd_o3", "UK Human Rights Act introduces weak-form Declarations of Incompatibility", "1998")
                        ),
                        historianExplanation = "Global constitutionalism expanded from American diffuse review to Kelsen's specialized European courts and modern Commonwealth dialogic review."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_jud_2",
                        prompt = "Match each judicial review model to its exact operational signature.",
                        pairs = listOf(
                            ConceptPair("comp_jd_m1", "Diffuse Concrete Review", "Any generalist court may invalidate an unconstitutional statute inside a live lawsuit"),
                            ConceptPair("comp_jd_m2", "Kelsenian Concentrated Review", "One specialized Constitutional Court holds exclusive authority, including abstract review"),
                            ConceptPair("comp_jd_m3", "Weak-Form Dialogic Review", "Courts flag incompatibility publicly while elected Parliament retains final legislative override")
                        ),
                        historianExplanation = "Choosing who checks legislation—generalist judges, specialized constitutional jurists, or Parliament—shapes every rights controversy in a democracy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_jud_3",
                        prompt = "How does a Kelsenian Constitutional Court (as in Germany or South Africa) differ structurally from the US Supreme Court?",
                        excerpt = "Hans Kelsen placed constitutional adjudication outside ordinary civil and criminal courts—staffing a single specialized tribunal with fixed non-renewable terms.",
                        options = listOf(
                            "Kelsenian courts are barred from reading written constitutions and apply only medieval common law",
                            "Only the specialized Constitutional Court may invalidate parliamentary statutes—often via abstract review requested by opposition lawmakers—whereas ordinary trial courts cannot strike down laws",
                            "Kelsenian judges serve for life without retirement age and are appointed unilaterally by the Prime Minister",
                            "Kelsenian courts can issue non-binding press statements but can never annul an unconstitutional Act"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Concentrated monopoly over annulment, abstract review capacity, and cross-party fixed non-renewable terms define the Kelsenian European/South African model.",
                        distractorNudges = mapOf(
                            0 to "Kelsenian courts operate strictly inside written civil-law constitutions, not common law.",
                            2 to "Life tenure describes the US Supreme Court; Kelsenian courts deliberately use fixed non-renewable 9- to 12-year terms with supermajority consensus appointments.",
                            3 to "Non-binding declarations describe UK weak-form review; Kelsenian courts like Germany's Karlsruhe bench wield binding annulment power."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Judicial Review of Legislation (Journal of Politics, 1942)", "Hans Kelsen", "Foundational defense of concentrated European constitutional courts."),
                    HistorianSource("Judicial Review in New Democracies (2003)", "Tom Ginsburg", "Developed the influential 'insurance theory' explaining global constitutional court adoption."),
                    HistorianSource("The New Commonwealth Model of Constitutionalism (2013)", "Stephen Gardbaum", "Comparative study of UK, New Zealand, and Canadian weak-form review.")
                )
            ),

            // ── LESSON 12 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m3_bureaucracy_capacity",
                eraId = "comp_mod3",
                orderInEra = 4,
                title = "Bureaucracy, Central Banks & Credible Commitment",
                subtitle = "Weberian merit bureaucracy vs. patronage, independent central banks (Fed, ECB, RBI), and technocracy vs. accountability",
                region = "States & Legitimacy",
                dateLabel = "1883 – Present · Weber & Credible Commitment",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "If democracy means voters control public policy, why do modern democracies deliberately insulate central bankers, civil servants, and food-safety regulators from politicians' direct orders?",
                overviewSummary = "Paradoxically, healthy democracies tie elected politicians' own hands inside critical technical domains: merit-recruited Weberian bureaucracies defeat patronage spoils, while independent central banks (Federal Reserve, ECB, Reserve Bank of India) solve the 'time-inconsistency' problem through credible commitment—igniting ongoing debates over technocratic democratic deficits.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_bur_1",
                        chapterLabel = "CHAPTER I · MERIT VS. SPOILS",
                        heading = "Weberian Merit Bureaucracy & State Autonomy",
                        dateStamp = "1854 Northcote-Trevelyan & 1883 Pendleton Act",
                        narrative = "In nineteenth-century America's 'spoils system,' every incoming President fired tens of thousands of postal clerks and customs officers to reward loyal party donors—breeding staggering corruption and incompetence. Britain's 1854 Northcote-Trevelyan reforms, America's 1883 Pendleton Act, and India's UPSC replaced patronage with Max Weber's 'merit bureaucracy': open competitive exams, career tenure insulated from partisan firing, and clear written rules. Sociologist Peter Evans showed that East Asian developmental breakthroughs (Japan, South Korea, Taiwan) depended on 'embedded autonomy'—meritocratic civil servants insulated from cronies yet informed by industry.",
                        primarySourceQuote = "Precision, speed, unambiguity, knowledge of the files, continuity, discretion, unity, strict subordination, reduction of friction—these are raised to the optimum point in the strictly bureaucratic administration.",
                        primarySourceAuthor = "Max Weber · Economy and Society (1922)",
                        globalContextNote = "Comparative indices (Evans & Rauch's Weberianness Scale across 35 developing nations) demonstrated that meritocratic civil-service recruitment correlates powerfully with faster long-term economic growth and sharply lower corruption.",
                        proScholarNote = "Even merit bureaucracies face a classic 'principal-agent problem': when career officials hold permanent tenure and technical expertise, elected ministers struggle to ensure agencies faithfully implement new democratic mandates rather than stalling them.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "A powerful permanent bureaucracy is automatically anti-democratic because voters didn't elect civil servants.",
                            "Without a non-partisan, merit-hired civil service, incoming governments would use tax audits, policing, and welfare checks as partisan weapons—destroying the neutral state infrastructure democracy relies upon."
                        ),
                        plainEnglishTakeaway = "Merit-based civil services replace political favoritism with professional skill and neutral rule enforcement across changing governments."
                    ),
                    StoryCard(
                        id = "comp_c_bur_2",
                        chapterLabel = "CHAPTER II · TYING ULYSSES TO THE MAST",
                        heading = "Independent Central Banks & Credible Commitment",
                        dateStamp = "Kydland & Prescott 1977 · Fed, ECB & RBI",
                        narrative = "Imagine a Prime Minister facing a tight re-election in six months. The temptation is overwhelming: slash interest rates, print cheap money to trigger a pre-election boom, and leave runaway inflation for whoever wins later. Economists Finn Kydland and Edward Prescott called this 'time inconsistency.' Because markets expect politicians to cave, inflation expectations surge immediately. The institutional cure? 'Credible commitment'—delegating monetary policy to an independent central bank (the US Federal Reserve, European Central Bank, Bank of England, or Reserve Bank of India) with fixed statutory mandates and insulated governors.",
                        primarySourceQuote = "Because discretionary short-term policy suffers from time inconsistency, delegating monetary rules to an independent institution anchors expectations and lowers inflation without sacrificing long-term output.",
                        primarySourceAuthor = "Comparative Monetary Institutions Consensus · Post-Kydland & Prescott (1977)",
                        globalContextNote = "West Germany's postwar Bundesbank became the global gold standard of anti-inflation credibility—directly inspiring both the European Central Bank (1998) and the Bank of England's 1997 operational independence.",
                        proScholarNote = "Political scientists distinguish 'goal independence' (central bank picks its own target, like the Fed's dual mandate flexibility) from 'instrument independence' (elected government sets the inflation target, e.g., 2% in the UK or 4% ± 2% in India's 2016 MPC framework, while the bank sets interest rates freely).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Independent central banks work like Ulysses tying himself to the mast—stopping pre-election money-printing booms so citizens don't pay the price in runaway inflation."
                    ),
                    StoryCard(
                        id = "comp_c_bur_3",
                        chapterLabel = "CHAPTER III · THE DEMOCRATIC DEFICIT DEBATE",
                        heading = "Technocratic Credibility vs. Democratic Accountability",
                        dateStamp = "Modern Regulatory State · 2008 – Present",
                        narrative = "Insulating unelected central banks, competition watchdogs, and supranational regulators solves short-term political bias—yet triggers a sharp counter-question: who watches the technocrats? After the 2008 financial crisis and Eurozone austerity standoffs, critics warned of a 'democratic deficit.' Interest-rate hikes or bank bailouts are never purely mathematical; they redistribute wealth sharply between borrowers, savers, and workers. Modern comparative governance answers not by politicizing central banks, but by pairing operational independence with parliamentary transparency—public voting minutes, legislative testimony, and clear statutory mandates.",
                        globalContextNote = "The European Union represents the world's largest live laboratory of this tension: supranational market credibility via the European Commission and ECB balanced continuously against national parliaments and the directly elected European Parliament.",
                        proScholarNote = "Paul Tucker's Unelected Power (2018) proposes a strict constitutional test for delegating authority to independent agencies: insulate ONLY when clear statutory goals exist, technical expertise matters, and short-term electoral incentives predictably fail—while barring agencies from making core fiscal-redistribution choices.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Independent agencies earn democratic legitimacy only when their narrow goals are set by elected lawmakers and their decisions stay transparent and accountable."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_bur_1",
                        prompt = "Order these landmark reforms in meritocratic bureaucracy and central-bank credible commitment.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_br_o1", "US Pendleton Civil Service Reform Act replaces federal spoils patronage with merit exams", "1883"),
                            ChronologyEventItem("comp_br_o2", "Kydland and Prescott formalize the time-inconsistency problem in monetary policy", "1977"),
                            ChronologyEventItem("comp_br_o3", "Bank of England gains operational independence and European Central Bank launches", "1997 – 1998")
                        ),
                        historianExplanation = "Modern states first insulated civil administration from spoils patronage before insulating monetary policy from pre-election inflation cycles."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_bur_2",
                        prompt = "Match each institutional-credibility concept to its exact governance logic.",
                        pairs = listOf(
                            ConceptPair("comp_br_m1", "Time Inconsistency", "Short-term pre-election incentives tempting rulers to break long-term anti-inflation promises"),
                            ConceptPair("comp_br_m2", "Instrument Independence", "Elected government sets the inflation target while the central bank sets interest rates freely"),
                            ConceptPair("comp_br_m3", "Principal-Agent Problem", "Risk that tenured technical bureaucrats pursue agency preferences over elected policy mandates")
                        ),
                        historianExplanation = "Institutional delegation constantly balances credible long-term rules against democratic responsiveness."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_bur_3",
                        prompt = "Why do democracies grant 'instrument independence' to central banks like the Bank of England or Reserve Bank of India rather than letting Finance Ministers set interest rates directly?",
                        excerpt = "Delegating operational interest-rate authority creates credible commitment against pre-election monetary booms that fuel inflation.",
                        options = listOf(
                            "Because elected parliaments are constitutionally banned from passing any national tax budgets",
                            "Because insulating rate decisions from short-term electoral calendars anchors low inflation expectations while preserving democratic control over the broader inflation target",
                            "Because central bankers are forbidden from publishing meeting minutes or testifying before parliament",
                            "Because independent central banks eliminate business cycles and unemployment permanently"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Instrument independence separates long-term democratic goal-setting (parliament/cabinet sets the inflation band) from day-to-day rate setting insulated from election-eve temptation.",
                        distractorNudges = mapOf(
                            0 to "Elected parliaments always retain full control over fiscal taxation and budgets; delegation applies strictly to monetary policy tools.",
                            2 to "Modern independent central banks like the Fed, ECB, BoE, and RBI publish detailed minutes and testify regularly before legislative committees.",
                            3 to "Independent central banks anchor inflation credibility—they cannot abolish recessions or structural unemployment completely."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Economy and Society (1922)", "Max Weber", "Classic comparative framework of rational-legal merit bureaucracy."),
                    HistorianSource("Embedded Autonomy: States and Industrial Transformation (1995)", "Peter Evans", "Demonstrates how meritocratic state capacity drove East Asian development."),
                    HistorianSource("Unelected Power: The Quest for Legitimacy in Central Banking (2018)", "Paul Tucker", "Definitive study balancing independent regulatory credibility with democratic accountability.")
                )
            )
        )
    )

    val module4 = HistoricalEra(
        id = "comp_mod4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "Democratic Backsliding, Polarization & Survival",
        subtitle = "Executive aggrandizement, affective polarization & unwritten norms, militant democracy & eternity clauses, and deliberative renewal",
        dateRange = "Resilience & Erosion",
        bannerResId = null,
        artifactName = "Bonn Basic Law Eternity Clause (Article 79(3))",
        artifactOrigin = "Bonn, Germany · 23 May 1949",
        artifactDescription = "The postwar constitutional lock placing human dignity, federalism, and democratic rule of law permanently beyond even supermajority repeal.",
        lessons = listOf(
            // ── LESSON 13 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m4_executive_aggrandizement",
                eraId = "comp_mod4",
                orderInEra = 1,
                title = "How Democracies Erode Today: Executive Aggrandizement",
                subtitle = "Nancy Bermeo & Levitsky/Ziblatt on legalistic democratic backsliding: capturing referees, courts, and media step by step",
                region = "Hybrid & Autocratic Regimes",
                dateLabel = "1990 – Present · Bermeo, Levitsky & Ziblatt",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "If modern democracies almost never die in midnight military coups anymore, how can an elected government dismantle democracy while following seemingly legal procedures?",
                overviewSummary = "Oxford scholar Nancy Bermeo and Harvard's Steven Levitsky & Daniel Ziblatt documented a historic shift: twenty-first-century democracies rarely collapse via sudden military coups. Instead, 'executive aggrandizement' erodes democracy gradually from within—using legalistic court-packing, media capture, and neutralized referees while keeping ballots formally open.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_back_1",
                        chapterLabel = "CHAPTER I · SLOW-MOTION EROSION",
                        heading = "Nancy Bermeo: From Military Coups to Executive Aggrandizement",
                        dateStamp = "Nancy Bermeo · 2016",
                        narrative = "During the Cold War, three out of four democratic breakdowns looked unmistakable: generals seized the presidential palace, shut down parliament, and imposed martial law. In a landmark 2016 study, Nancy Bermeo revealed that classic coups and blatant ballot-box stuffing have plunged dramatically. Today's dominant threat is 'executive aggrandizement': freely elected leaders slowly weaken horizontal checks—courts, anti-corruption agencies, audit bureaus, and independent media—through legal statutes passed by compliant parliamentary majorities. Because no single decree cancels elections overnight, citizens often notice too late.",
                        primarySourceQuote = "Democratic backsliding today begins at the ballot box—and unfolds through a series of incremental institutional changes that are often framed as democratic mandates.",
                        primarySourceAuthor = "Nancy Bermeo · On Democratic Backsliding (Journal of Democracy, 2016)",
                        globalContextNote = "Comparative scholars trace executive aggrandizement across diverse ideological stripes—from Hugo Chávez's Venezuela on the left to Viktor Orbán's Hungary and Recep Tayyip Erdoğan's Turkey on the right.",
                        proScholarNote = "Kim Lane Scheppele coined 'autocratic legalism' for this playbook: lawyers borrow discrete institutional rules from reputable democracies (like lowering judicial retirement ages or restructuring media boards) and combine them into a single partisan monopoly.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "As long as opposition parties are still allowed on the ballot and votes are counted accurately on election day, a democracy is completely safe.",
                            "Bermeo and Levitsky/Ziblatt show backsliding rarely relies on election-day fraud; instead it happens months earlier by capturing courts, starving independent journalism, and changing electoral rules to tilt the race decisively."
                        ),
                        plainEnglishTakeaway = "Modern democratic backsliding rarely arrives with tanks—it advances step by step through legal statutes that hollow out courts, media, and watchdogs."
                    ),
                    StoryCard(
                        id = "comp_c_back_2",
                        chapterLabel = "CHAPTER II · THE THREE-STEP PLAYBOOK",
                        heading = "Capturing the Referees, Sidelining Rivals & Rewriting Rules",
                        dateStamp = "Levitsky & Ziblatt · 2018",
                        narrative = "In How Democracies Die (2018), Steven Levitsky and Daniel Ziblatt distilled how elected would-be autocrats tilt the playing field using a sports metaphor. Step one: capture the referees—pack constitutional courts, replace independent prosecutors, and politicize tax and intelligence agencies so allies enjoy immunity while critics face relentless audits. Step two: sideline key players—buy up or squeeze independent newspapers and co-opt business elites via state contracts. Step three: rewrite the rules of the game—gerrymander districts, tighten voter ID selectively, or abolish term limits.",
                        primarySourceQuote = "Democracies may die at the hands not of generals but of elected leaders—presidents or prime ministers who subvert the very process that brought them to power.",
                        primarySourceAuthor = "Steven Levitsky & Daniel Ziblatt · How Democracies Die (2018)",
                        globalContextNote = "Poland's 2015–2023 constitutional-tribunal conflict with the European Union became a textbook real-time case of legalistic referee-capture—and later of democratic reversal when opposition voters mobilized record 74% turnout in October 2023.",
                        proScholarNote = "Milan Svolik's experimental research shows why voters tolerate aggrandizement: in deeply polarized electorates, many citizens are willing to trade away democratic norms rather than let a detested rival party win office.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "The modern backsliding playbook targets referees (courts, prosecutors), megaphones (media), and scoreboards (electoral rules) while keeping formal elections alive."
                    ),
                    StoryCard(
                        id = "comp_c_back_3",
                        chapterLabel = "CHAPTER III · WHY WEIMAR STILL HAUNTS",
                        heading = "Emergency Powers as the Legal Backdoor",
                        dateStamp = "Weimar Article 48 · 1930 – 1933",
                        narrative = "Executive aggrandizement is not brand new—its starkest historical ancestor was the collapse of Germany's Weimar Republic. Article 48 of the 1919 Weimar Constitution allowed the President to rule by emergency decree whenever public order was threatened. Between 1930 and 1933, paralyzed parliaments normalized routine Article 48 decrees, paving the legal highway for the 1933 Reichstag Fire Decree and Enabling Act—passed with formal legislative votes—to extinguish Weimar democracy legally. That exact trauma drove postwar constitutionalists worldwide to lock emergency powers under tight judicial and legislative guardrails.",
                        globalContextNote = "India's 44th Amendment (1978)—enacted directly after the 1975–77 Internal Emergency—mirrors postwar Germany's lesson by replacing vague 'internal disturbance' with 'armed rebellion' and shielding Articles 20–21 permanently.",
                        proScholarNote = "Comparative constitutional scholars (Ginsburg & Huq, How to Save a Constitutional Democracy, 2018) emphasize that unchecked emergency powers and politicized security services remain the fastest legal accelerator of democratic erosion.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "History from Weimar's Article 48 onward proves overly broad emergency decrees can dissolve a democracy using its own constitutional clauses."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_back_1",
                        prompt = "Order these historical and scholarly milestones in diagnosing legalistic democratic erosion.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_bk_o1", "Weimar's Article 48 emergency decrees and 1933 Enabling Act dissolve democracy via formal legal steps", "1930 – 1933"),
                            ChronologyEventItem("comp_bk_o2", "Nancy Bermeo documents the global shift from military coups to 'executive aggrandizement'", "2016"),
                            ChronologyEventItem("comp_bk_o3", "Levitsky & Ziblatt publish How Democracies Die mapping referee capture and unwritten norms", "2018")
                        ),
                        historianExplanation = "Comparative scholars drew directly from twentieth-century legalistic collapses to diagnose twenty-first-century executive aggrandizement."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_back_2",
                        prompt = "Match each backsliding concept to its concrete political mechanism.",
                        pairs = listOf(
                            ConceptPair("comp_bk_m1", "Executive Aggrandizement", "Elected leaders incrementally dismantle courts, watchdogs, and media through formal statutes"),
                            ConceptPair("comp_bk_m2", "Autocratic Legalism", "Combining borrowed legal rules (e.g., judicial retirement changes) to achieve partisan monopoly"),
                            ConceptPair("comp_bk_m3", "Capturing the Referees", "Politicizing courts, prosecutors, tax bureaus, and electoral commissions to shield allies")
                        ),
                        historianExplanation = "Spotting legalistic erosion requires watching institutional referees long before election day arrives."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_back_3",
                        prompt = "Why does Nancy Bermeo argue that 'executive aggrandizement' is often harder for citizens and allies to resist than a traditional military coup?",
                        excerpt = "Incremental statutory changes—each defended as legal and backed by an electoral mandate—leave no single unmistakable trigger moment like tanks surrounding parliament.",
                        options = listOf(
                            "Because executive aggrandizement immediately outlaws all political parties and cancels every future election on day one",
                            "Because it unfolds gradually through formal legislative votes and borrowed legal procedures, blurring the boundary between routine reform and democratic subversion",
                            "Because military coups are constitutionally protected under the United Nations Charter",
                            "Because citizens in backsliding countries never have access to television or ballots"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Gradualism and legalistic cover split the public—each isolated law looks arguable on its own while their cumulative effect cripples checks and balances.",
                        distractorNudges = mapOf(
                            0 to "Canceling elections and banning parties on day one describes an open coup or self-coup, not gradual executive aggrandizement.",
                            2 to "The UN and regional charters actively condemn unconstitutional coups; legalistic aggrandizement evades those clear red lines.",
                            3 to "Backsliding regimes routinely keep elections and media operating—just heavily tilted toward incumbents."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("On Democratic Backsliding (Journal of Democracy, 2016)", "Nancy Bermeo", "Seminal typology tracing the decline of coups and rise of executive aggrandizement."),
                    HistorianSource("How Democracies Die (2018)", "Steven Levitsky & Daniel Ziblatt", "Comparative study of referee capture, polarization, and unwritten democratic guardrails."),
                    HistorianSource("Autocratic Legalism (University of Chicago Law Review, 2018)", "Kim Lane Scheppele", "Explains how elected autocrats repurpose legalistic constitutional rules.")
                )
            ),

            // ── LESSON 14 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m4_polarization_norms",
                eraId = "comp_mod4",
                orderInEra = 2,
                title = "Affective Polarization & Unwritten Guardrails",
                subtitle = "Mutual toleration, institutional forbearance, constitutional hardball, and why parchment rules alone cannot save democracy",
                region = "Presidential & Parliamentary",
                dateLabel = "1990 – Present · Iyengar, Tushnet & Ziblatt",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "If a President or parliamentary majority stays strictly inside the literal wording of the Constitution—yet uses every loophole to crush rivals—why does the democracy still break down?",
                overviewSummary = "No written constitution is complete enough to regulate every loophole. Comparative scholars show that parchment rules survive only when cushioned by two unwritten norms—mutual toleration and institutional forbearance—which collapse under 'affective polarization' into 'constitutional hardball.'",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_norm_1",
                        chapterLabel = "CHAPTER I · BEYOND POLICY DISAGREEMENT",
                        heading = "Ideological vs. Affective Polarization",
                        dateStamp = "Shanto Iyengar et al. · 2012 – 2019",
                        narrative = "Healthy democracies NEED sharp policy arguments—over tax rates, healthcare, or trade. What threatens democratic survival is a deeper shift political psychologist Shanto Iyengar named 'affective polarization': when partisan identity stops being a policy opinion and morphs into tribal hostility, where rival voters are viewed not as fellow citizens who disagree, but as existential enemies threatening the nation. Jennifer McCoy and Murat Somer call its extreme stage 'pernicious polarization'—sorting society into two hostile 'Us vs. Them' camps across neighborhoods, media ecosystems, and even marriage choices.",
                        primarySourceQuote = "Affective polarization reflects the extent to which partisans view each other as a disliked out-group—turning ordinary political competition into existential social warfare.",
                        primarySourceAuthor = "Shanto Iyengar et al. · The Origins and Consequences of Affective Polarization (Annual Review of Political Science, 2019)",
                        globalContextNote = "Comparative survey work (Boxell, Gentzkow & Shapiro, 2024) showed affective polarization surged fastest in the United States, Switzerland, and Canada—while declining or staying moderate in Germany, Sweden, and Norway.",
                        proScholarNote = "Lilliana Mason's Uncivil Agreement (2018) proved 'social sorting'—when religious, racial, geographic, and cultural identities all stack neatly behind the same party label—supercharges affective anger even when voters' actual policy views haven't changed.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Intense disagreement over tax policy or healthcare automatically destroys democracy.",
                            "Robust policy disagreement is democracy's lifeblood; danger erupts only when 'affective polarization' convinces partisans that letting the rival party govern legally is worse than bending democratic rules."
                        ),
                        plainEnglishTakeaway = "Democracies thrive on fierce policy debate, yet fray dangerously when citizens treat political rivals as existential enemies rather than legitimate opponents."
                    ),
                    StoryCard(
                        id = "comp_c_norm_2",
                        chapterLabel = "CHAPTER II · THE TWO SOFT GUARDRAILS",
                        heading = "Mutual Toleration & Institutional Forbearance",
                        dateStamp = "Levitsky & Ziblatt · Soft Guardrails",
                        narrative = "Why did the US Constitution endure peacefully for generations while identical Latin American constitutions collapsed repeatedly? Levitsky and Ziblatt pinpointed two unwritten norms acting as democracy's shock absorbers. First, 'mutual toleration': accepting that your political rivals are legitimate competitors with an equal right to govern when they win fairly. Second, 'institutional forbearance': deliberately exercising restraint in deploying your full legal powers—like refusing to pack courts, launch retaliatory impeachments, shut down budgets, or abuse recess decrees simply because the letter of the law technically permits it.",
                        primarySourceQuote = "Institutional forbearance can be thought of as avoiding actions that, while respecting the letter of the law, obviously violate its spirit. Where norms of forbearance are strong, politicians do not use their institutional prerogatives to the hilt.",
                        primarySourceAuthor = "Steven Levitsky & Daniel Ziblatt · How Democracies Die (2018)",
                        globalContextNote = "For 150 years, US Presidents voluntarily honored George Washington's two-term unwritten norm of forbearance—until Franklin Roosevelt broke it in 1940, prompting the 22nd Amendment (1951) to turn the norm into hard law.",
                        proScholarNote = "Constitutional theorist Mark Tushnet coined 'constitutional hardball' (2004) for the exact opposite of forbearance: playing strictly within technical legal clauses while shattering long-standing conventions to lock rivals out of power permanently.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Constitutions survive on two unwritten habits: accepting rivals as legitimate (mutual toleration) and not weaponizing every legal loophole (forbearance)."
                    ),
                    StoryCard(
                        id = "comp_c_norm_3",
                        chapterLabel = "CHAPTER III · THE HARDBALL SPIRAL",
                        heading = "When Constitutional Hardball Triggers Tit-for-Tat Decay",
                        dateStamp = "Mark Tushnet · 2004 & Comparative Cases",
                        narrative = "Once mutual toleration cracks under affective polarization, forbearance feels like unilateral disarmament. If Party A views Party B as an existential threat, Party A plays 'constitutional hardball'—blocking judicial confirmations, redrawing maps mid-decade, or weaponizing parliamentary speakers. Party B then retaliates harder once it returns to office, escalating an institutional arms race. As Dr. B. R. Ambedkar warned India's Constituent Assembly in 1948, even the finest legal draft collapses unless political actors internalize 'constitutional morality'—restraining partisan victory to keep the shared game alive.",
                        globalContextNote = "Chile's tragic 1973 democratic collapse illustrates the hardball spiral vividly: once left and right abandoned decades of congressional forbearance—using executive decrees and legislative blockades to the hilt—civilian moderation vanished.",
                        proScholarNote = "Comparative research shows proportional multiparty systems with cross-cutting coalitions often buffer affective polarization better than strict two-party winner-take-all systems, because today's rival may be tomorrow's coalition partner.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "When both sides treat every legal loophole as a weapon ('constitutional hardball'), written rules alone cannot stop a tit-for-tat institutional spiral."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_norm_1",
                        prompt = "Sequence these milestones connecting unwritten constitutional restraint to modern polarization research.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_nm_o1", "US 22nd Amendment codifies the broken two-term presidential forbearance norm into hard law", "1951"),
                            ChronologyEventItem("comp_nm_o2", "Mark Tushnet coins 'constitutional hardball' for exploiting legal clauses against democratic spirit", "2004"),
                            ChronologyEventItem("comp_nm_o3", "Shanto Iyengar et al. formalize 'affective polarization' measuring partisan out-group hostility", "2012 – 2019")
                        ),
                        historianExplanation = "Scholars moved from observing informal conventions to diagnosing constitutional hardball and the psychological fuel of affective polarization."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_norm_2",
                        prompt = "Match each democratic-norm concept to its precise real-world behavior.",
                        pairs = listOf(
                            ConceptPair("comp_nm_m1", "Mutual Toleration", "Accepting defeated or victorious rivals as legitimate constitutional competitors, not traitors"),
                            ConceptPair("comp_nm_m2", "Institutional Forbearance", "Refraining from deploying extreme legal prerogatives to the hilt even when technically allowed"),
                            ConceptPair("comp_nm_m3", "Constitutional Hardball", "Weaponizing technical legal loopholes while violating long-standing conventions to lock out rivals")
                        ),
                        historianExplanation = "Written clauses set the walls of a constitutional house, while toleration and forbearance keep the roof from collapsing."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_norm_3",
                        prompt = "Why do comparative political scientists treat 'institutional forbearance' as indispensable even in countries with detailed written constitutions?",
                        excerpt = "Every written constitution contains ambiguous clauses and nuclear options—like unlimited court expansion, blanket vetoes, or serial ordinance decrees—whose restraint rests on norms.",
                        options = listOf(
                            "Because written constitutions cannot legally list fundamental rights or election dates",
                            "Because no parchment text can anticipate every tactical loophole; if rivals deploy every technically legal weapon to the hilt, governance deadlocks or tips into partisan capture",
                            "Because institutional forbearance forbids opposition parties from ever criticizing cabinet policy",
                            "Because forbearance allows prime ministers to suspend elections whenever polls decline"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Forbearance fills the inevitable gaps in written law, preventing legalistic 'constitutional hardball' from paralyzing or subverting the shared constitutional game.",
                        distractorNudges = mapOf(
                            0 to "Written constitutions easily specify rights and dates; what they cannot fully specify is good-faith restraint inside discretionary powers.",
                            2 to "Vigorous criticism and loyal opposition are core democratic duties—forbearance governs restraint in institutional retaliation, not policy speech.",
                            3 to "Suspending elections violates both written constitutional law and forbearance."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Origins and Consequences of Affective Polarization (2019)", "Shanto Iyengar et al.", "Authoritative synthesis of partisan out-group hostility across democracies."),
                    HistorianSource("Constitutional Hardball (John Marshall Law Review, 2004)", "Mark Tushnet", "Coined and analyzed the mechanics of playing hardball within legal text."),
                    HistorianSource("Uncivil Agreement: How Politics Became Our Identity (2018)", "Lilliana Mason", "Demonstrates how social identity sorting amplifies affective polarization.")
                )
            ),

            // ── LESSON 15 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m4_militant_democracy",
                eraId = "comp_mod4",
                orderInEra = 3,
                title = "Militant Democracy & Eternity Clauses",
                subtitle = "Karl Loewenstein's post-Weimar doctrine, Germany's Article 79(3) Eternity Clause, party bans vs. US First Amendment & India's Basic Structure",
                region = "Regime Architecture",
                dateLabel = "1937 – Present · Loewenstein & Basic Law",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Should a democracy allow an anti-democratic party to run freely in elections—or should constitutional courts ban parties and lock core democratic values permanently out of reach?",
                overviewSummary = "Haunted by the Weimar Republic's legal self-destruction, German refugee jurist Karl Loewenstein coined 'militant democracy': democracies must defend themselves proactively through unamendable 'eternity clauses' (Germany's Article 79(3)), constitutional party bans (Article 21), and India's Basic Structure Doctrine—contrasting sharply with America's permissive First Amendment tradition.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_mil_1",
                        chapterLabel = "CHAPTER I · DEMOCRACY THAT DEFENDS ITSELF",
                        heading = "Karl Loewenstein & the Paradox of Militant Democracy",
                        dateStamp = "Karl Loewenstein · 1937",
                        narrative = "Writing in exile in 1937 as European democracies fell one by one to fascist movements exploiting free speech and ballots, German legal scholar Karl Loewenstein posed an agonizing question: must a democracy commit 'democratic suicide' by granting full constitutional liberties to movements openly sworn to abolish democracy once elected? Loewenstein answered 'no,' coining 'militant democracy' (streitbare Demokratie). Under this doctrine, constitutional democracies have a positive duty to deploy pre-emptive legal shields—restricting extremist militias, banning anti-constitutional parties via independent courts, and locking core democratic principles beyond amendment.",
                        primarySourceQuote = "Democracy and democratic tolerance have been used for their own destruction. Fire is fought with fire: democracy must become militant.",
                        primarySourceAuthor = "Karl Loewenstein · Militant Democracy and Fundamental Rights (APSR, 1937)",
                        globalContextNote = "The European Court of Human Rights endorsed a bounded form of militant democracy in Refah Partisi v. Turkey (2003), ruling that a democracy need not wait until an anti-constitutional party seizes power before acting lawfully.",
                        proScholarNote = "Political theorists like Jan-Werner Müller warn of militant democracy's built-in knife-edge: give executives unchecked power to label rivals 'anti-democratic,' and autocrats immediately hijack party bans to crush legitimate opposition.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Every liberal democracy handles extremist parties identically under universal free-speech absolutism.",
                            "Democracies divide sharply: Germany, South Korea, and Israel empower independent courts to ban anti-constitutional parties under strict thresholds, whereas the United States First Amendment (Brandenburg v. Ohio, 1969) protects even radical political advocacy unless it incites imminent lawless action."
                        ),
                        plainEnglishTakeaway = "Militant democracy argues a free society need not hand the keys to movements sworn to destroy elections—provided independent courts, never ruling parties, hold the shield."
                    ),
                    StoryCard(
                        id = "comp_c_mil_2",
                        chapterLabel = "CHAPTER II · THE UNTOUCHABLE LOCK",
                        heading = "Germany's Article 79(3) Eternity Clause & Party Bans",
                        dateStamp = "Bonn Basic Law · 23 May 1949",
                        narrative = "Postwar West Germany etched Loewenstein's lesson directly into its 1949 Basic Law (Grundgesetz). Article 79(3)—famous globally as the 'Eternity Clause' (Ewigkeitsklausel)—explicitly declares any constitutional amendment affecting Germany's federal division, human dignity (Article 1), or democratic social rule of law (Article 20) strictly 'inadmissible,' even with a 100% unanimous Bundestag vote. Alongside it, Article 21(2) empowers ONLY the independent Federal Constitutional Court in Karlsruhe—never the Cabinet—to ban parties seeking to abolish the free democratic basic order, used in 1952 (neo-Nazi SRP) and 1956 (Communist KPD).",
                        primarySourceQuote = "Amendments to this Basic Law affecting the division of the Federation into Länder, their participation in principle in the legislative process, or the principles laid down in Articles 1 and 20 shall be inadmissible.",
                        primarySourceAuthor = "Basic Law for the Federal Republic of Germany · Article 79(3) (23 May 1949)",
                        globalContextNote = "In 2017, Karlsruhe declined to ban the far-right NPD despite ruling its ideology anti-constitutional—setting a demanding modern 'potentiality' standard: a party must pose a realistic threat of achieving its anti-democratic goals, not merely hold offensive views.",
                        proScholarNote = "Comparative constitutional scholar Yaniv Roznai (Unconstitutional Constitutional Amendments, 2017) found over 40% of modern national constitutions now contain explicit eternity clauses—including Brazil, Czechia, France (republican form), and Italy.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Germany's Article 79(3) locks human dignity, federalism, and democracy permanently beyond repeal, while giving ONLY Karlsruhe's court strict party-ban authority."
                    ),
                    StoryCard(
                        id = "comp_c_mil_3",
                        chapterLabel = "CHAPTER III · THREE GLOBAL MODELS COMPARED",
                        heading = "Bonn, Washington & New Delhi's Basic Structure",
                        dateStamp = "Comparative Constitutional Entrenchment",
                        narrative = "Compare how three constitutional giants guard their democratic core. Germany uses an EXPLICIT textual Eternity Clause (Article 79(3)) plus judicial party bans. The United States relies on procedural supermajority difficulty (Article V) paired with near-absolutist First Amendment speech tolerance—betting on open debate rather than party bans. India forged a historic third path: even though its 1950 text lacked an explicit eternity clause, the Supreme Court in Kesavananda Bharati (1973) derived an IMPLICIT 'Basic Structure Doctrine,' striking down amendments that destroy democracy, secularism, federalism, or judicial review.",
                        globalContextNote = "Inspired by both Germany's Eternity Clause and India's Kesavananda Bharati, courts in Bangladesh, Kenya, Colombia, and Taiwan have adopted Basic Structure reasoning to block presidential term-limit abolitions.",
                        proScholarNote = "Constitutional theorists note that India's Basic Structure Doctrine directly drew intellectual inspiration from German jurist Dietrich Conrad's 1965 lecture in Banaras introducing Article 79(3)'s implied-limits philosophy to Indian lawyers.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Germany locks core values explicitly in text, India locks them via judge-built Basic Structure, and the US relies on high amendment bars and open speech."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_mil_1",
                        prompt = "Order these defining landmarks in militant democracy and unamendable constitutional locks.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_ml_o1", "Karl Loewenstein coins 'militant democracy' analyzing interwar European democratic collapse", "1937"),
                            ChronologyEventItem("comp_ml_o2", "West Germany enacts Article 79(3) Eternity Clause and Article 21 judicial party-ban shield", "1949"),
                            ChronologyEventItem("comp_ml_o3", "India's Supreme Court establishes implicit Basic Structure limits in Kesavananda Bharati", "1973")
                        ),
                        historianExplanation = "Militant-democracy theory inspired Germany's explicit 1949 eternity clause and later cross-pollinated India's implicit 1973 Basic Structure Doctrine."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_mil_2",
                        prompt = "Match each constitutional-defense model to its exact institutional guardrails.",
                        pairs = listOf(
                            ConceptPair("comp_ml_m1", "Germany's Article 79(3)", "Explicit textual Eternity Clause placing dignity, federalism, and democracy beyond any amendment"),
                            ConceptPair("comp_ml_m2", "US First Amendment Model", "Protects radical political advocacy unless inciting imminent lawless action, rejecting party bans"),
                            ConceptPair("comp_ml_m3", "Karlsruhe 2017 'Potentiality' Rule", "Requires a realistic threat to democracy—not mere odious ideology—before banning a party")
                        ),
                        historianExplanation = "Every liberal democracy draws its own careful boundary between protecting open speech and stopping anti-constitutional takeovers."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_mil_3",
                        prompt = "Why did West Germany's 1949 Basic Law give exclusive power to ban anti-constitutional parties solely to the Federal Constitutional Court rather than the Chancellor or Interior Ministry?",
                        excerpt = "Militant democracy carries an acute danger of abuse if incumbent governments can declare their electoral rivals 'enemies of the state.'",
                        options = listOf(
                            "Because Germany's Chancellor is constitutionally barred from belonging to any political party",
                            "To prevent incumbent cabinets from weaponizing party bans against legitimate democratic opposition—insulating the decision inside an independent court with strict legal thresholds",
                            "Because Germany's Constitutional Court can ban parties instantly by secret executive order without a hearing",
                            "Because the US Supreme Court required Germany to ban all opposition parties in 1949"
                        ),
                        correctIndex = 1,
                        historianExplanation = "The 'monopoly of decision' (Entscheidungsmonopol) inside an independent court ensures militant democracy guards constitutional order rather than serving incumbent partisanship.",
                        distractorNudges = mapOf(
                            0 to "German Chancellors are leaders of major political parties; precisely because they are partisan actors, they cannot ban rival parties.",
                            2 to "Karlsruhe conducts exhaustive public trials—and rejected banning the far-right NPD in 2017 because it failed the strict 'potentiality' threat test.",
                            3 to "Postwar Germany built a vigorous multiparty democracy and reserved Article 21 bans exclusively for rare extreme threats."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Militant Democracy and Fundamental Rights (APSR, 1937)", "Karl Loewenstein", "Coined militant democracy after witnessing Weimar's legalistic collapse."),
                    HistorianSource("Unconstitutional Constitutional Amendments (2017)", "Yaniv Roznai", "Comprehensive global study of explicit eternity clauses and Basic Structure doctrines."),
                    HistorianSource("Constitutional Jurisprudence of the Federal Republic of Germany", "Donald P. Kommers & Russell A. Miller", "Definitive analysis of Article 79(3) and Karlsruhe's party-ban decisions.")
                )
            ),

            // ── LESSON 16 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "comp_m4_resilience_renewal",
                eraId = "comp_mod4",
                orderInEra = 4,
                title = "Democratic Resilience & Deliberative Innovations",
                subtitle = "Why democracies bounce back (courts, federal counterweights, civic mobilization) plus Citizens' Assemblies, vTaiwan & Participatory Budgeting",
                region = "Voting & Party Systems",
                dateLabel = "1989 – Present · Renewal & Deliberation",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When democracies wobble—or when citizens feel ignored between elections—what actually enables a country to bounce back, and what brand-new democratic tools are cities and nations inventing today?",
                overviewSummary = "Democracy is never static—it survives through active resilience and institutional invention. Comparative evidence shows backsliding stalls when independent courts, federal subnational governments, and broad civic coalitions align, while twenty-first-century innovators expand democracy beyond five-year ballots through Ireland's Citizens' Assemblies, Taiwan's vTaiwan, and Porto Alegre's participatory budgeting.",
                storyCards = listOf(
                    StoryCard(
                        id = "comp_c_ren_1",
                        chapterLabel = "CHAPTER I · WHY DEMOCRACIES BOUNCE BACK",
                        heading = "The Anatomy of Democratic Resilience",
                        dateStamp = "Boese et al. & Global Reversals · 2015 – 2024",
                        narrative = "Headlines often treat democratic decline as irreversible—yet global data tells a far more dynamic story. Political scientists studying democratic 'near-misses' and U-turns (such as South Korea 2016–17 and 2024, Colombia's 2010 Constitutional Court blocking a third presidential term, or Poland's record-turnout 2023 election) find three interlocking pillars of resilience. First, independent constitutional courts and professional election officials who hold the line early. Second, federal/subnational opposition strongholds (cities and states) offering visible alternative governance. Third, cross-cutting civil society and voters willing to put constitutional rules ahead of narrow partisan grievance.",
                        primarySourceQuote = "Democratic resilience is not the absence of stress; it is the institutional and civic capacity to absorb shocks, resist executive overreach, and self-correct through lawful channels.",
                        primarySourceAuthor = "Vanessa A. Boese et al. · How Democracies Prevail (Democratization, 2021)",
                        globalContextNote = "In 2010, Colombia's Constitutional Court applied Basic Structure reasoning to block popular President Álvaro Uribe from altering term limits for a third term—and Uribe accepted the verdict peacefully, preserving Colombian democracy.",
                        proScholarNote = "Laura Gamboa's Resisting Backsliding (2022) demonstrated that opposition strategies matter enormously: moderate institutional resistance (courts, elections, broad coalitions) succeeds far more often than radical extra-constitutional boycotts, which hand incumbents excuses to crack down.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Once a country begins experiencing democratic backsliding, its slide into permanent dictatorship is mathematically inevitable.",
                            "Empirical V-Dem tracking shows dozens of episodes where courts, federal checks, independent journalists, and energized voters halted or reversed backsliding peacefully—from South Korea and Colombia to Poland, Zambia, and Brazil."
                        ),
                        plainEnglishTakeaway = "Democracies bounce back when independent courts, local counterweights, free press, and broad citizen coalitions defend shared rules early."
                    ),
                    StoryCard(
                        id = "comp_c_ren_2",
                        chapterLabel = "CHAPTER II · REVIVING ANCIENT SORTITION",
                        heading = "Ireland's Citizens' Assemblies & Deliberative Mini-Publics",
                        dateStamp = "Ireland · 2016 – Present",
                        narrative = "What if partisan politicians are too terrified of outrage cycles to tackle polarizing constitutional issues? Drawing on ancient Athenian sortition, Ireland pioneered one of the twenty-first century's most celebrated democratic upgrades: the 2016 Irish Citizens' Assembly. Ninety-nine randomly selected everyday citizens—statistically mirroring Ireland's exact age, gender, and regional demographics—spent weekends hearing neutral experts, questioning advocates, and deliberating calmly across deep divides. Their consensus recommendations broke decades-long parliamentary deadlocks on marriage equality, reproductive rights, and climate policy, subsequently ratified by nationwide referendums.",
                        primarySourceQuote = "When ordinary citizens are selected randomly, given balanced evidence, and invited to deliberate outside party whips, partisan shouting gives way to remarkably thoughtful public judgment.",
                        primarySourceAuthor = "David M. Farrell & Jane Suiter · Reimagining Democracy: Lessons in Deliberative Democracy from the Irish Front Line (2019)",
                        globalContextNote = "Following Ireland's success, France's Citizens' Convention for Climate (2019–20), Belgium's permanent Ostbelgien Citizens' Council (2019), and OECD's 'Deliberative Wave' spread sortition mini-publics across over 30 countries.",
                        proScholarNote = "Deliberative theorists (James Fishkin, Hélène Landemore) stress that Citizens' Assemblies do NOT replace elected parliaments—instead they act as trusted agenda-setters and consensus builders that reconnect voters to constitutional politics.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Randomly chosen Citizens' Assemblies let ordinary people hear experts and craft thoughtful compromises on tough issues that paralyze partisan legislatures."
                    ),
                    StoryCard(
                        id = "comp_c_ren_3",
                        chapterLabel = "CHAPTER III · BUDGETS & DIGITAL CONSENSUS",
                        heading = "Porto Alegre Participatory Budgeting & Taiwan's vTaiwan",
                        dateStamp = "Brazil 1989 & Taiwan 2014 – Present",
                        narrative = "Democratic renewal is also flourishing at municipal and digital frontiers. In 1989, Porto Alegre in Brazil launched 'participatory budgeting': neighborhood assemblies directly debated and voted on real municipal capital-investment priorities—dramatically expanding clean water, paving, and schools in poorer districts and inspiring over 7,000 cities worldwide from Paris to Bengaluru. Meanwhile, Taiwan's civic-tech platform 'vTaiwan' (powered by the Polis algorithm) flips social media's outrage incentives on their head: instead of rewarding angry viral attacks, it visually surfaces 'bridging statements' that win agreement across rival camps, turning online consensus into real tech statutes.",
                        globalContextNote = "From Kerala's People's Plan local budgeting in India to Paris's multi-hundred-million-euro Budget Participatif and Taiwan's digital consensus laws on ride-sharing and fintech, democracy continues evolving far beyond 18th-century parchment.",
                        proScholarNote = "Comparative evaluations (Brian Wampler, Participatory Budgeting in Brazil) show participatory tools succeed only when tied to REAL discretionary budgets and strong Weberian municipal capacity—otherwise 'toothless consultations' breed cynicism.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Participatory budgeting and consensus-finding digital platforms like vTaiwan let citizens shape real local budgets and laws between election cycles."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "comp_ch_ren_1",
                        prompt = "Order these global milestones in twenty-first-century democratic innovation and resilience.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("comp_rn_o1", "Porto Alegre launches municipal Participatory Budgeting across neighborhood assemblies", "1989"),
                            ChronologyEventItem("comp_rn_o2", "Taiwan launches the vTaiwan civic-tech platform surfacing cross-camp consensus via Polis", "2014 – 2015"),
                            ChronologyEventItem("comp_rn_o3", "Ireland convenes its 99-citizen randomly selected Citizens' Assembly to break constitutional deadlock", "2016")
                        ),
                        historianExplanation = "Modern democracies keep inventing fresh tools—combining local budgetary democracy, digital consensus tech, and ancient Athenian sortition."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "comp_ch_ren_2",
                        prompt = "Match each modern democratic innovation to its exact institutional mechanism.",
                        pairs = listOf(
                            ConceptPair("comp_rn_m1", "Citizens' Assembly", "Randomly selected demographic mini-public deliberating with experts outside party whips"),
                            ConceptPair("comp_rn_m2", "Participatory Budgeting", "Neighborhood residents directly prioritizing and voting on real municipal public-investment funds"),
                            ConceptPair("comp_rn_m3", "vTaiwan / Polis Platform", "Civic-tech algorithm surfacing bridging statements that earn consensus across rival groups")
                        ),
                        historianExplanation = "Each innovation repairs a distinct blind spot of traditional five-year representative elections."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "comp_ch_ren_3",
                        prompt = "What makes Taiwan's vTaiwan/Polis approach fundamentally different from commercial social-media feeds in democratic policymaking?",
                        excerpt = "Standard engagement algorithms maximize clicks by amplifying polarizing outrage, whereas bridging algorithms elevate proposals that earn agreement across opposing opinion clusters.",
                        options = listOf(
                            "vTaiwan replaces Taiwan's elected parliament permanently with automated AI decree-making",
                            "Instead of rewarding viral partisan outrage, Polis maps opinion clusters and highlights consensus 'bridging' proposals—which lawmakers then translate into binding regulations",
                            "vTaiwan restricts online participation exclusively to sitting cabinet ministers and Supreme Court judges",
                            "Polis bans citizens from submitting policy proposals on technology or public transport"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Bridging-based civic tech redesigns digital incentives to reward common ground while keeping final legislative legitimacy inside elected parliament.",
                        distractorNudges = mapOf(
                            0 to "vTaiwan advises and drafts consensus inputs for Taiwan's elected ministries and legislature—it never replaces democratic representation.",
                            2 to "vTaiwan is openly participatory, inviting everyday citizens, drivers, businesses, and experts into structured consultation.",
                            3 to "Ride-sharing regulation (Uber) and fintech rules were among vTaiwan's most celebrated early breakthroughs."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("How Democracies Prevail: Democratic Resilience as a Two-Stage Process (2021)", "Vanessa A. Boese et al.", "Cross-national V-Dem study identifying why democracies resist or reverse backsliding."),
                    HistorianSource("Reimagining Democracy: Lessons from the Irish Front Line (2019)", "David M. Farrell & Jane Suiter", "Authoritative analysis of Ireland's randomly selected Citizens' Assemblies."),
                    HistorianSource("Participatory Budgeting in Brazil (2007)", "Brian Wampler", "Comparative study of Porto Alegre's participatory budgeting and state-capacity prerequisites.")
                )
            )
        )
    )
}

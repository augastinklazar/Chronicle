package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object IndianPolityModules5And6 {

    val module5 = HistoricalEra(
        id = "pol_mod5",
        romanNumeral = "V",
        orderIndex = 5,
        title = "Federalism, States & Fiscal Power",
        subtitle = "Seventh Schedule & asymmetric federalism, Governors & S. R. Bommai, Finance Commission & GST Council, and river councils",
        dateRange = "Articles 245 – 300 & 356",
        bannerResId = null,
        artifactName = "Seventh Schedule Legislative Ledger & GST Council Charter",
        artifactOrigin = "New Delhi · 1950 & 2016",
        artifactDescription = "The constitutional ledger dividing lawmaking across Union, State, and Concurrent Lists alongside the 101st Amendment's pooled-sovereignty fiscal council.",
        lessons = listOf(
            // ── LESSON 17 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m5_asymmetric_federalism",
                eraId = "pol_mod5",
                orderInEra = 1,
                title = "Quasi-Federalism & The Seventh Schedule",
                subtitle = "Wheare vs. Austin, Union/State/Concurrent Lists (Art. 246), residuary powers (Art. 248), and asymmetric autonomy",
                region = "Federal Structure & States",
                dateLabel = "1950 – Present · Art. 246 & 371",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "Why does Nagaland have special constitutional protection over customary land and law that Uttar Pradesh does not—and is treating different states differently unfair, or the secret to India's unity?",
                overviewSummary = "Constitutionalist K. C. Wheare called India 'quasi-federal,' yet Granville Austin saw 'cooperative federalism': Article 246 divides subjects across three Seventh Schedule Lists with residuary powers at the Centre (Art. 248), while Articles 371A–J and the Fifth/Sixth Schedules tailor asymmetric autonomy to hold a continental republic together.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_fed_1",
                        chapterLabel = "CHAPTER I · QUASI-FEDERAL OR COOPERATIVE?",
                        heading = "How the Seventh Schedule Splits Power",
                        dateStamp = "Article 246 · 1950",
                        narrative = "Governing 1.4 billion citizens across 28 states requires a crystal-clear rulebook of who legislates what. Under Article 246, the Seventh Schedule sorts lawmaking into three lists: the Union List (defense, foreign affairs, railways, currency), the State List (police, public health, agriculture), and the shared Concurrent List (education, forests, criminal law) where central statutes prevail during conflict under Article 254. Because emergency clauses and strong central powers tilt toward New Delhi, British jurist K. C. Wheare famously labeled India 'quasi-federal'—whereas Granville Austin saw pragmatic 'cooperative federalism.'",
                        primarySourceQuote = "The Constitution of India establishes indeed a system of government which is at the most quasi-federal, almost devolutionary in character; a unitary State with subsidiary federal features.",
                        primarySourceAuthor = "K. C. Wheare · Federal Government (1951)",
                        globalContextNote = "Unlike the US Constitution—which enumerates federal powers and leaves every remaining subject to states—India copied Canada's 1867 model by listing three domains explicitly and tilting emergency cohesion toward the Union.",
                        proScholarNote = "During the 1976 Emergency, the 42nd Amendment shifted five major subjects—including Education, Forests, and Weights & Measures—from the State List to the Concurrent List, permanently expanding Parliament's legislative footprint.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "India's states are merely subordinate districts that can be ordered around by Parliament on any topic.",
                            "In S. R. Bommai (1994), the Supreme Court affirmed that federalism is part of the Basic Structure: states hold independent, constitutionally sovereign authority inside their own Seventh Schedule domain."
                        ),
                        plainEnglishTakeaway = "The Seventh Schedule splits national security to New Delhi, daily policing and farming to states, and shared priorities like education to both."
                    ),
                    StoryCard(
                        id = "pol_c_fed_2",
                        chapterLabel = "CHAPTER II · UNFORESEEN FUTURES",
                        heading = "Residuary Powers Under Article 248",
                        dateStamp = "Article 248 vs. US 10th Amendment",
                        narrative = "In 1950, nobody in the Constituent Assembly could draft a clause about artificial intelligence, cybersecurity, or commercial space rockets. Whenever a brand-new legislative subject emerges that appears in NONE of the Seventh Schedule's three lists, who gets to regulate it? Under Article 248, India vests all 'residuary powers' exclusively in Parliament—following Canada's federal model rather than America's Tenth Amendment or Australia's Section 107, which leave unlisted powers to the states. That design keeps emerging national technologies governed by uniform nationwide standards.",
                        globalContextNote = "The US Tenth Amendment reserves all unlisted powers to the states or the people, whereas Canada (Section 91) and India (Article 248) assign residuary powers to the federal Parliament.",
                        proScholarNote = "In Union of India v. H. S. Dhillon (1971), a 7-judge Constitution Bench upheld Parliament's wealth tax on agricultural land under Entry 97 (Union List) and Article 248, affirming broad central residuary competence whenever a tax is not expressly listed in the State List.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "When brand-new issues like cyber law arise that 1950 framers couldn't imagine, Article 248 assigns lawmaking authority to Parliament."
                    ),
                    StoryCard(
                        id = "pol_c_fed_3",
                        chapterLabel = "CHAPTER III · UNITY THROUGH DIFFERENCE",
                        heading = "Asymmetric Federalism: Articles 371A–J & Fifth/Sixth Schedules",
                        dateStamp = "Articles 371A–J · 1950 – 2012",
                        narrative = "American federalism is strictly symmetrical: tiny Wyoming and huge California hold identical constitutional status. India realized a one-size-fits-all template would fracture its extraordinary cultural diversity, so it pioneered 'asymmetric federalism.' Articles 371A through 371J tailor bespoke safeguards—protecting Nagaland and Mizoram's customary laws and tribal land ownership, Gujarat and Maharashtra's regional development boards, and Karnataka's Kalyana-Karnataka region. Meanwhile, the Fifth Schedule creates Tribes Advisory Councils across central India, while the Sixth Schedule empowers Autonomous District Councils in Assam, Meghalaya, Tripura, and Mizoram.",
                        primarySourceQuote = "Federalism is not a uniform mold; accommodating deep cultural and historical diversity through asymmetric guarantees is how a multinational democracy holds together voluntarily.",
                        primarySourceAuthor = "Louise Tillin · Indian Federalism (Oxford University Press)",
                        globalContextNote = "Canada (Quebec's distinct civil law and language protections) and Spain (Catalonia and Basque autonomy statutes) share India's asymmetric federal toolkit for uniting diverse historical regions peacefully.",
                        proScholarNote = "Under Article 371A (inserted by the 13th Amendment, 1962), no Act of Parliament touching Naga religious practices, customary law, or ownership of land and resources applies to Nagaland unless the State Legislative Assembly resolves so.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Asymmetric federalism tailors special protections for tribal and regional communities so unity never requires erasing local identity."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_fed_1",
                        prompt = "Order these milestones shaping India's Seventh Schedule and asymmetric federal structure.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_fed_o1", "Constitution adopts Seventh Schedule lists, Art. 248 residuary powers, and Fifth/Sixth Schedules", "Jan 1950"),
                            ChronologyEventItem("pol_fed_o2", "13th Amendment inserts Article 371A shielding Naga customary law and land", "1962"),
                            ChronologyEventItem("pol_fed_o3", "42nd Amendment moves Education and Forests from State List to Concurrent List", "1976")
                        ),
                        historianExplanation = "India's federal balance evolved simultaneously toward customized regional autonomy (Art. 371A–J) and wider Concurrent List overlap."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_fed_2",
                        prompt = "Match each federal provision with its exact constitutional mechanism.",
                        pairs = listOf(
                            ConceptPair("pol_fed_m1", "Article 248 Residuary Power", "Assigns unlisted future subjects like cyber regulation to Parliament"),
                            ConceptPair("pol_fed_m2", "Articles 371A–J", "Provides asymmetric cultural, land, and regional safeguards for specific states"),
                            ConceptPair("pol_fed_m3", "Sixth Schedule", "Creates Autonomous District Councils in Assam, Meghalaya, Tripura, and Mizoram")
                        ),
                        historianExplanation = "Each tool solves a different scale problem: national uniformity for new tech and customized self-rule for distinct regions."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_fed_3",
                        prompt = "How does India's constitutional allocation of residuary powers under Article 248 differ fundamentally from the United States Constitution?",
                        excerpt = "Parliament has exclusive power to make any law with respect to any matter not enumerated in the Concurrent List or State List—following the Canadian model of centripetal federalism.",
                        options = listOf(
                            "India grants residuary powers exclusively to State Legislative Assemblies while the US gives them to Congress",
                            "India vests unlisted residuary subjects in the Union Parliament, whereas the US Tenth Amendment reserves unlisted powers to the states or the people",
                            "Both India and the United States prohibit any level of government from legislating on unlisted subjects without a referendum",
                            "India vests residuary powers exclusively in the Supreme Court under Article 142"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Because India's Union was engineered as a holding-together federation rather than a compact of sovereign states, residuary authority rests with Parliament.",
                        distractorNudges = mapOf(
                            0 to "That reverses the two countries: the US Tenth Amendment gives residuary powers to the states, while India's Article 248 vests them in Parliament.",
                            2 to "Neither constitution freezes future lawmaking; both assign residuary subjects clearly so new technologies can be regulated without referendums.",
                            3 to "Courts interpret laws under Articles 13 and 142; residuary legislative power belongs strictly to Parliament under Article 248."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Indian Federalism", "Louise Tillin", "Lucid modern analysis of India's asymmetric federal bargains, linguistic states, and Union–State power."),
                    HistorianSource("Federal Government", "K. C. Wheare", "Classic comparative framework introducing the famous 'quasi-federal' characterization of India's 1950 charter.")
                )
            ),

            // ── LESSON 18 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m5_governor_art356",
                eraId = "pol_mod5",
                orderInEra = 2,
                title = "Governors & President's Rule (Article 356)",
                subtitle = "Ambedkar's 'dead letter' hope, S. R. Bommai (1994) floor tests, Sarkaria/Punchhi reforms, and Art. 200 tensions",
                region = "Federal Structure & States",
                dateLabel = "1949 – Present · Art. 200 & 356",
                readMinutes = 7,
                xpReward = 150,
                hookQuestion = "Dr. Ambedkar hoped Article 356 would remain a 'dead letter'—so why was President's Rule used over 100 times to dismiss elected state governments before one 1994 Supreme Court verdict changed everything?",
                overviewSummary = "Article 356 allowed the Union to take over a state upon 'failure of constitutional machinery,' yet partisan Governors turned it into a political weapon until S. R. Bommai (1994) made legislative floor tests mandatory and subjected President's Rule to judicial review—while Sarkaria, Punchhi, and modern Article 200 disputes highlight ongoing Governor friction.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_gov_1",
                        chapterLabel = "CHAPTER I · THE BROKEN 'DEAD LETTER'",
                        heading = "How Article 356 Became a Partisan Weapon",
                        dateStamp = "1949 – 1993 · Over 100 Proclamations",
                        narrative = "When critics in the Constituent Assembly warned that Article 356 let New Delhi crush opposition state governments, Dr. Ambedkar replied in August 1949 that he hoped the clause would remain a 'dead letter,' invoked only in extreme breakdown. Reality proved far harsher. Because State Governors are appointed by the Union President and hold office at central pleasure (Art. 156), ruling parties in New Delhi repeatedly used partisan Governor reports to dismiss rival Chief Ministers—imposing President's Rule over 90 times between 1950 and 1993, including wholesale dismissals of nine opposition states in 1977 and 1980.",
                        primarySourceQuote = "I hope that the first thing the President will do would be to issue a mere warning to a province that has erred... Such articles will never be called into operation and they would remain a dead letter.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. IX (4 Aug 1949)",
                        globalContextNote = "The US Constitution's Guarantee Clause (Art. IV, Sec. 4) has never been used to dismiss an elected state governor or dissolve a state legislature—highlighting how extraordinary India's Article 356 power was.",
                        proScholarNote = "Constitutional historian Granville Austin traced how Article 356 shifted from an anti-secession safety net into routine partisan retaliation—beginning with the controversial 1959 dismissal of Kerala's elected Communist government despite its intact assembly majority.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "The Governor of a State is a subordinate employee of the Central Government.",
                            "In Hargovind Pant (1979) and B. P. Singhal (2010), the Supreme Court held that a Governor occupies an independent constitutional office—not an agent or employee of New Delhi."
                        ),
                        plainEnglishTakeaway = "Meant for rare constitutional breakdown, Article 356 was abused for decades to topple rival state governments—until the courts stepped in."
                    ),
                    StoryCard(
                        id = "pol_c_gov_2",
                        chapterLabel = "CHAPTER II · THE 1994 FLOOR-TEST FIREWALL",
                        heading = "S. R. Bommai v. Union of India (1994)",
                        dateStamp = "11 Mar 1994 · 9-Judge Bench",
                        narrative = "Everything transformed in March 1994 when a 9-judge Constitution Bench decided S. R. Bommai v. Union of India—triggered after Karnataka's Governor dismissed Chief Minister Bommai without letting him prove his majority in the Assembly. The Court forged four ironclad guardrails: first, a Chief Minister's majority MUST be tested exclusively on the Assembly floor, NEVER in the Governor's drawing room; second, Presidential satisfaction under Article 356 is open to judicial review for mala fides; third, the State Assembly cannot be dissolved until BOTH Houses of Parliament approve the proclamation; and fourth, courts can revive an unlawfully dismissed government.",
                        primarySourceQuote = "The question whether the Council of Ministers has lost the confidence of the House is not a matter to be determined by the subjective assessment of the Governor—the only constitutionally ordained forum is the floor of the House.",
                        primarySourceAuthor = "9-Judge Constitution Bench · S. R. Bommai v. Union of India (1994)",
                        globalContextNote = "Bommai also declared Secularism and Federalism unamendable features of the Basic Structure—creating one of comparative constitutional law's strongest judicial shields against federal abuse.",
                        proScholarNote = "Empirical proof of Bommai's impact is striking: the frequency of Article 356 proclamations plummeted dramatically after 1994, and in 2016 the Supreme Court actually restored dismissed governments in Uttarakhand and Arunachal Pradesh.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "S. R. Bommai broke Article 356 abuse by making Assembly floor tests mandatory and empowering courts to undo unlawful dismissals."
                    ),
                    StoryCard(
                        id = "pol_c_gov_3",
                        chapterLabel = "CHAPTER III · THE NEW FLASHPOINT",
                        heading = "Sarkaria, Punchhi & Article 200 Bill-Assent Friction",
                        dateStamp = "1988 · 2010 · 2023 – Present",
                        narrative = "Even after Bommai curbed President's Rule, Governor–Chief Minister friction shifted to a new arena: Article 200 bill assent. Both the Sarkaria Commission (1988) and the Punchhi Commission (2010) recommended appointing eminent, non-partisan outsiders as Governors after consulting the Chief Minister, granting them a fixed five-year tenure, and barring them from sitting indefinitely on state laws. In 2023–25, after several Governors delayed bills passed by elected assemblies for months or years, the Supreme Court emphasized Article 200's words 'as soon as possible'—warning that unelected Governors cannot wield a pocket veto to stall democratic legislation.",
                        globalContextNote = "In Canada, Lieutenant Governors represent the Crown purely ceremonially and have not withheld royal assent to a provincial bill since 1945—underscoring how unusually contentious India's Article 200 delays have become.",
                        proScholarNote = "In State of Punjab v. Principal Secretary to Governor (Nov 2023), the Supreme Court held that if a Governor withholds assent to a bill under Article 200, they MUST return it to the Assembly with a message 'as soon as possible,' and if the Assembly re-passes it, the Governor is constitutionally bound to grant assent.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "Today's Governor battles center less on dismissing cabinets and more on delaying state bills—pushing courts to enforce 'as soon as possible' under Article 200."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_gov_1",
                        prompt = "Arrange the milestones that curbed partisan misuse of Governors and Article 356.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_gov_o1", "Dr. Ambedkar expresses hope in CAD Vol. IX that Art. 356 stays a 'dead letter'", "1949"),
                            ChronologyEventItem("pol_gov_o2", "Sarkaria Commission recommends appointing non-partisan Governors and rare Art. 356 use", "1988"),
                            ChronologyEventItem("pol_gov_o3", "S. R. Bommai makes Assembly floor tests mandatory and Art. 356 judicially reviewable", "1994"),
                            ChronologyEventItem("pol_gov_o4", "Punchhi Commission urges fixed five-year Governor tenure and impeachment safeguards", "2010")
                        ),
                        historianExplanation = "Commission blueprints and landmark 9-judge jurisprudence gradually fenced in executive abuse of Article 356."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_gov_2",
                        prompt = "Match each federal safeguard with the constitutional problem it addresses.",
                        pairs = listOf(
                            ConceptPair("pol_gov_m1", "Bommai Floor Test Rule", "Bars Governors from judging majority strength subjectively outside the Assembly"),
                            ConceptPair("pol_gov_m2", "Sarkaria & Punchhi Reports", "Propose non-partisan Governor selection and Chief Minister consultation"),
                            ConceptPair("pol_gov_m3", "Article 200 'As Soon As Possible'", "Checks Governors from indefinitely shelving bills passed by elected state legislatures")
                        ),
                        historianExplanation = "Together these checks protect elected state majorities from unelected interference."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_gov_3",
                        prompt = "Under the 9-judge S. R. Bommai (1994) ruling, why is the President forbidden from immediately dissolving a State Legislative Assembly upon issuing an Article 356 proclamation?",
                        excerpt = "The State Assembly should be kept only in suspended animation until both Houses of Parliament approve the proclamation—otherwise judicial review would become a dead letter.",
                        options = listOf(
                            "Because the Constitution forbids Parliament from ever approving President's Rule in any state",
                            "Because immediate dissolution would make the dismissal irreversible before Parliament debates it or courts review whether the proclamation was mala fide",
                            "Because only the Chief Minister has legal power to summon a floor test after an Article 356 proclamation",
                            "Because S. R. Bommai repealed Article 356 completely from the text of the Constitution"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Keeping the Assembly in suspended animation until Parliamentary approval preserves real reversibility if Parliament rejects or courts strike down the proclamation.",
                        distractorNudges = mapOf(
                            0 to "Parliament can approve an Article 356 proclamation within two months by simple majority in both Houses.",
                            2 to "During President's Rule, executive control shifts temporarily to the Union; the safeguard specifically protects the Assembly's survival pending approval.",
                            3 to "Article 356 remains in the Constitution; S. R. Bommai subjected its exercise to strict procedural and judicial guardrails."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Commission on Centre-State Relations Report", "Justice R. S. Sarkaria (1988)", "Foundational institutional blueprint on Governors, Article 356, and cooperative Union–State relations."),
                    HistorianSource("Working a Democratic Constitution", "Granville Austin", "Detailed narrative tracing Article 356 misuse from 1959 Kerala through S. R. Bommai.")
                )
            ),

            // ── LESSON 19 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m5_fiscal_federalism",
                eraId = "pol_mod5",
                orderInEra = 3,
                title = "Follow the Money: Finance Commission & GST Council",
                subtitle = "Vertical & horizontal devolution (Art. 280), statutory grants, and the 101st Amendment's GST Council (Mohit Minerals)",
                region = "Union, States & Citizenship",
                dateLabel = "1951 – 2022 · Art. 279A & 280",
                readMinutes = 7,
                xpReward = 150,
                hookQuestion = "States build most of India's schools, hospitals, and local roads—yet New Delhi collects the biggest taxes. How does the Constitution prevent states from becoming helpless beggars?",
                overviewSummary = "India's fiscal architecture balances central tax efficiency with state spending needs through two signature institutions: the independent quinquennial Finance Commission (Art. 280) setting vertical and horizontal tax devolution, and the 101st Amendment's GST Council (Art. 279A)—defined as 'pooled sovereignty' in Mohit Minerals (2022).",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_fis_1",
                        chapterLabel = "CHAPTER I · THE FISCAL IMBALANCE",
                        heading = "Vertical & Horizontal Devolution Under Article 280",
                        dateStamp = "1951 – Present · Finance Commission",
                        narrative = "Every federation faces a 'vertical fiscal imbalance': broad taxes like income and corporate tax are easiest to collect centrally, while expensive human services—schools, policing, clinics—are delivered locally by states. To stop the Centre from politicizing state money, Article 280 mandates an independent Finance Commission every five years (starting with K. C. Neogy's First Commission in 1951). It decides two numbers that move trillions of rupees: 'vertical devolution' (what share of the central tax pool goes to all states—currently 41%) and 'horizontal devolution' (the formula dividing that pool fairly among 28 unequal states).",
                        primarySourceQuote = "The Finance Commission was designed as the institutional balancing wheel of Indian fiscal federalism, insulating statutory tax sharing from partisan bargaining.",
                        primarySourceAuthor = "15th Finance Commission Report · Constitutional Architecture Overview",
                        globalContextNote = "Australia's Commonwealth Grants Commission inspired India's formula-based equalization, whereas the US has no independent constitutional Finance Commission—relying instead on congressional grants-in-aid.",
                        proScholarNote = "Horizontal devolution sparks intense North–South debate: weighting 'income distance' (equity for poorer states) against 'demographic performance' and 'tax effort' (rewarding states that stabilized population and grew revenue) tests national solidarity every five years.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Money transferred from New Delhi to states is a generous political favor from the Union government.",
                            "Tax devolution under Article 270 and statutory grants under Article 275 are a STATE'S CONSTITUTIONAL RIGHT—decided by an independent Article 280 Commission, though central 'cesses and surcharges' remain outside the divisible pool."
                        ),
                        plainEnglishTakeaway = "Every five years, an independent Finance Commission splits national tax revenues across states by formula so states aren't at New Delhi's political mercy."
                    ),
                    StoryCard(
                        id = "pol_c_fis_2",
                        chapterLabel = "CHAPTER II · POOLED SOVEREIGNTY",
                        heading = "The 101st Amendment (2016) and the GST Council",
                        dateStamp = "Article 279A · 2016",
                        narrative = "For 66 years, Indian goods paid a chaotic cascade of central excise duties, state VATs, and border octroi—turning interstate highways into truck-gridlock bottlenecks. In 2016, Parliament and more than half the state assemblies ratified the historic 101st Constitutional Amendment, creating a unified national Goods and Services Tax (GST) governed by the GST Council under Article 279A. Both the Union and states voluntarily surrendered solo indirect-tax autonomy into a shared constitutional body: the Union holds one-third of votes, states collectively hold two-thirds, and decisions require a three-fourths supermajority—meaning NEITHER side can dictate rates alone.",
                        globalContextNote = "Canada and Brazil struggled for decades with fragmented sub-national VAT regimes; India's GST Council created the world's largest multi-tier federal fiscal parliament uniting 28 states, 3 UTs, and the Union.",
                        proScholarNote = "Because states gave up independent VAT rate control, friction emerged over the expiration of the 5-year GST Compensation Guarantee in June 2022 and rising non-shareable Union cesses—highlighting the ongoing contest over fiscal autonomy.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "The GST Council requires both the Union (1/3rd vote) and states (2/3rds vote) to reach a 75% consensus—neither side can tax unilaterally."
                    ),
                    StoryCard(
                        id = "pol_c_fis_3",
                        chapterLabel = "CHAPTER III · PERSUASIVE FEDERALISM",
                        heading = "Union of India v. Mohit Minerals (2022)",
                        dateStamp = "19 May 2022 · Supreme Court",
                        narrative = "Did joining the GST Council legally turn state legislatures into rubber stamps bound to obey every Council resolution? In Union of India v. Mohit Minerals (2022), the Supreme Court delivered a landmark clarification on fiscal federalism. Reading Article 246A (simultaneous GST lawmaking power) alongside Article 279A, the Court held that GST Council recommendations carry deep 'persuasive value' for harmonious national taxation—yet are NOT constitutionally binding on Parliament or State Legislatures. True cooperative federalism, the bench noted, includes room for 'uncooperative federalism'—meaning states retain genuine constitutional dignity even inside shared institutions.",
                        primarySourceQuote = "Indian federalism is a dialogue between cooperative and uncooperative federalism where the federal units are at liberty to use different means of persuasion ranging from collaboration to contestation.",
                        primarySourceAuthor = "Justice D. Y. Chandrachud · Union of India v. Mohit Minerals (2022)",
                        globalContextNote = "Mohit Minerals echoes European Union subsidiarity debates: unified single markets thrive best when shared fiscal councils persuade constituent legislatures rather than extinguishing democratic sovereignty.",
                        proScholarNote = "Crucially, Mohit Minerals did not dismantle GST's uniform structure—because existing central and state GST statutes themselves make Council recommendations binding on executive notifications—while affirming that constituent legislatures retain ultimate constitutional sovereignty under Article 246A.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Mohit Minerals clarified that the GST Council works through democratic consensus and pooled sovereignty—not by erasing state legislative dignity."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_fis_1",
                        prompt = "Sequence the three landmark stages of Indian fiscal federalism.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_fis_o1", "First Finance Commission appointed under Article 280 to structure tax sharing", "1951"),
                            ChronologyEventItem("pol_fis_o2", "101st Constitutional Amendment inserts Art. 246A & 279A creating the GST Council", "2016"),
                            ChronologyEventItem("pol_fis_o3", "Mohit Minerals clarifies GST Council recommendations as persuasive pooled sovereignty", "2022")
                        ),
                        historianExplanation = "Indian fiscal federalism matured from quinquennial formula sharing to real-time pooled tax governance balanced by judicial protection of state legislatures."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_fis_2",
                        prompt = "Match each fiscal federalism instrument with its exact constitutional rule.",
                        pairs = listOf(
                            ConceptPair("pol_fis_m1", "Horizontal Devolution (Art. 280)", "Formula dividing the states' tax pool across 28 states balancing equity and performance"),
                            ConceptPair("pol_fis_m2", "GST Council Voting (Art. 279A)", "1/3rd Union + 2/3rds States weightage with a 3/4ths supermajority requirement"),
                            ConceptPair("pol_fis_m3", "Mohit Minerals (2022)", "Holds GST Council advice persuasive—preserving Parliament and State legislative sovereignty")
                        ),
                        historianExplanation = "Mastering these three mechanics decodes virtually every Union–State budget dispute in modern India."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_fis_3",
                        prompt = "Why do state finance ministers frequently criticize rising Union 'cesses and surcharges' even when the Finance Commission raises vertical tax devolution to 41%?",
                        excerpt = "Under Articles 270 and 271, proceeds of earmarked cesses and surcharges levied by Parliament do not form part of the divisible pool shared with the states.",
                        options = listOf(
                            "Because cesses and surcharges can only be collected by State Governments and transferred to New Delhi",
                            "Because cesses and surcharges sit outside the Article 270 divisible pool, effectively shrinking the share of gross central tax revenue devolved to states",
                            "Because the GST Council automatically abolishes all state income taxes whenever a central cess is introduced",
                            "Because Article 280 forbids the Finance Commission from submitting any report when surcharges exist"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Since Articles 270–271 exclude cesses and surcharges from the divisible pool, relying heavily on them reduces states' effective share of total central taxes.",
                        distractorNudges = mapOf(
                            0 to "Cesses and surcharges under Article 271 are levied and retained exclusively by the Union government.",
                            2 to "States do not levy general personal income tax, and the GST Council governs indirect GST rates—not Union surcharges.",
                            3 to "The Finance Commission continues recommending devolution ratios every five years, though it frequently notes the growing share of cesses."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Fiscal Federalism in India", "Y. V. Reddy & G. R. Reddy", "Authoritative insider analysis by the 14th Finance Commission Chair on devolution, cesses, and GST."),
                    HistorianSource("Union of India v. Mohit Minerals (2022)", "Supreme Court of India", "Landmark constitutional opinion theorizing cooperative, uncooperative, and pooled-sovereignty federalism.")
                )
            ),

            // ── LESSON 20 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m5_interstate_coop",
                eraId = "pol_mod5",
                orderInEra = 4,
                title = "Rivers, Councils & Cooperative Disputes",
                subtitle = "Inter-State Council (Art. 263), River Water Disputes (Art. 262), Zonal Councils, and Planning Commission to NITI Aayog",
                region = "Federal Structure & States",
                dateLabel = "1956 – Present · Art. 262 & 263",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "India's great rivers ignore state borders—so when Karnataka and Tamil Nadu clash over Cauvery water during a dry monsoon, why can't a state simply sue in the Supreme Court like an ordinary lawsuit?",
                overviewSummary = "Beyond courts and budgets, India relies on specialized cooperative machinery: Article 262 empowers Parliament to resolve river-water clashes through tribunals (like Cauvery and Krishna), Article 263 creates the Inter-State Council, statutory Zonal Councils coordinate neighbors, and NITI Aayog replaced centralized Planning Commission funding.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_int_1",
                        chapterLabel = "CHAPTER I · SHARED RIVERS, DIVIDED STATES",
                        heading = "Article 262 and Inter-State River Water Tribunals",
                        dateStamp = "1956 Act · Cauvery & Krishna",
                        narrative = "Water triggers some of the fiercest interstate passions in Indian politics. Anticipating endless legal warfare over rivers crossing multiple states, the framers inserted Article 262—a striking exception to the Supreme Court's Article 131 federal jurisdiction. Article 262 empowers Parliament to create specialized adjudication bodies AND bar even the Supreme Court from deciding river-water sharing disputes directly. Under the Inter-State River Water Disputes Act (1956), tribunals like the Cauvery and Krishna Water Disputes Tribunals assess hydrology, basin equity, and monsoon rainfall—yet multi-decade delays prompted reforms proposing a single permanent tribunal.",
                        primarySourceQuote = "Parliament may by law provide for the adjudication of any dispute or complaint with respect to the use, distribution or control of the waters of, or in, any inter-State river or river valley.",
                        primarySourceAuthor = "Article 262(1) · Constitution of India (1950)",
                        globalContextNote = "In the United States, interstate river wars (like the Colorado River) go straight to the US Supreme Court under original jurisdiction; India deliberately preferred hydrology-focused tribunals under Article 262.",
                        proScholarNote = "While Article 262 bars original Supreme Court suits over water-sharing formulas, the Court in State of Karnataka v. State of Tamil Nadu (2018) held it still holds appellate review under Article 136 over a tribunal's final award—and affirmed that inter-state rivers are a 'national asset' owned by no single state.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        mythBust = Pair(
                            "The upstream state where a river originates owns 100% of its water under the State List.",
                            "In the 2018 Cauvery judgment, the Supreme Court applied the Doctrine of Equitable Apportionment—ruling that an inter-state river is a shared national asset governed by fair basin needs, not upstream monopoly."
                        ),
                        plainEnglishTakeaway = "Article 262 sends river-water disputes to specialized tribunals so shared basins are divided by hydrological fairness, not upstream monopoly."
                    ),
                    StoryCard(
                        id = "pol_c_int_2",
                        chapterLabel = "CHAPTER II · FORUMS OF DIALOGUE",
                        heading = "The Inter-State Council (Art. 263) & Zonal Councils",
                        dateStamp = "1956 & 1990 · Cooperative Machinery",
                        narrative = "Not every interstate disagreement belongs in a courtroom. Article 263 authorized the President to establish a permanent Inter-State Council—bringing the Prime Minister and all Chief Ministers to one constitutional table to inquire into disputes and coordinate policy. Yet New Delhi waited forty years, finally establishing the Council in 1990 only after the Sarkaria Commission pressed hard for it. Alongside Article 263 sit five statutory Zonal Councils (Northern, Central, Eastern, Western, Southern—created by the 1956 States Reorganisation Act) plus the North Eastern Council (1971), chaired by the Union Home Minister to solve practical regional border, power, and policing issues.",
                        globalContextNote = "Australia's National Cabinet and Germany's Bundesrat give regional premiers continuous, scheduled institutional voice in national policy—highlighting why scholars urge India's Inter-State Council to meet far more regularly.",
                        proScholarNote = "Remember the crisp exam and doctrinal distinction: the Inter-State Council is a CONSTITUTIONAL body under Article 263, whereas the five Zonal Councils and the North Eastern Council are STATUTORY bodies created by Acts of Parliament (1956 and 1971).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "The Inter-State Council (constitutional) and Zonal Councils (statutory) give Chief Ministers and New Delhi structured rooms to settle conflicts peacefully."
                    ),
                    StoryCard(
                        id = "pol_c_int_3",
                        chapterLabel = "CHAPTER III · FROM COMMAND TO COOPERATION",
                        heading = "Planning Commission to NITI Aayog (2015)",
                        dateStamp = "1950 – 2015 · Executive Think Tank",
                        narrative = "For 64 years, the extra-constitutional Planning Commission (created by a 1950 Cabinet resolution) shaped Indian federalism almost as powerfully as the Finance Commission—allocating massive discretionary Five-Year Plan grants from New Delhi down to state capitals in a top-down 'one-size-fits-all' model. Critics like the Sarkaria Commission warned that discretionary Plan grants overshadowed Article 280's statutory formulas. In January 2015, the Union replaced the Planning Commission with NITI Aayog—an executive policy think tank stripped of discretionary fund-allocation power, housing a Governing Council of all Chief Ministers to foster bottom-up 'cooperative and competitive federalism.'",
                        primarySourceQuote = "A strong nation rests on strong states: replacing top-down central allocation with collaborative policy design restores fiscal devolution to the constitutional Finance Commission.",
                        primarySourceAuthor = "NITI Aayog Founding Charter Synthesis (1 Jan 2015)",
                        globalContextNote = "India's shift away from Soviet-inspired Five-Year central planning toward competitive state benchmarking mirrors OECD regional-innovation councils while leaving fiscal transfers strictly with Article 280.",
                        proScholarNote = "Neither the old Planning Commission nor NITI Aayog is a constitutional or statutory body—both were established via Union executive resolution, leaving the Finance Commission (Art. 280) and GST Council (Art. 279A) as India's sole constitutional fiscal anchors.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Replacing the fund-controlling Planning Commission with NITI Aayog shifted central grant power back toward constitutional Finance Commission formulas."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_int_1",
                        prompt = "Order the creation of India's key interstate coordination and river-dispute bodies.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_int_o1", "Parliament enacts Inter-State River Water Disputes Act & five statutory Zonal Councils", "1956"),
                            ChronologyEventItem("pol_int_o2", "President establishes the permanent Article 263 Inter-State Council following Sarkaria", "1990"),
                            ChronologyEventItem("pol_int_o3", "NITI Aayog replaces the Planning Commission with a Chief Ministers' Governing Council", "2015")
                        ),
                        historianExplanation = "India built layered statutory, constitutional, and policy institutions over six decades to manage interstate friction."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_int_2",
                        prompt = "Classify each interstate institution by its exact legal foundation.",
                        pairs = listOf(
                            ConceptPair("pol_int_m1", "Inter-State Council (Art. 263)", "Constitutional body created by Presidential order for Union–State coordination"),
                            ConceptPair("pol_int_m2", "Zonal Councils (1956 Act)", "Statutory regional bodies created by Parliament under the States Reorganisation Act"),
                            ConceptPair("pol_int_m3", "NITI Aayog (2015)", "Non-constitutional, non-statutory executive policy think tank without grant power")
                        ),
                        historianExplanation = "Distinguishing constitutional, statutory, and executive bodies is one of the sharpest markers of Polity mastery."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_int_3",
                        prompt = "What key institutional difference distinguishes NITI Aayog from the erstwhile Planning Commission in India's federal finance ecosystem?",
                        excerpt = "While the Planning Commission controlled vast discretionary Five-Year Plan grants to states alongside the Finance Commission, NITI Aayog exercises zero authority to allocate public funds.",
                        options = listOf(
                            "NITI Aayog is a constitutional court empowered to replace Article 262 river-water tribunals",
                            "NITI Aayog functions as an advisory cooperative-federalism think tank without discretionary funding power, returning statutory transfer primacy to the Finance Commission and Finance Ministry",
                            "NITI Aayog abolished all 28 State Legislative Assemblies' right to draft state budgets",
                            "NITI Aayog was inserted into the Constitution via the 101st Amendment alongside the GST Council"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Removing discretionary Plan-grant allocation ended the dual-channel distortion between the extra-constitutional Planning Commission and the constitutional Finance Commission.",
                        distractorNudges = mapOf(
                            0 to "Article 262 river-water adjudication remains governed by Parliament's statutory tribunals, not NITI Aayog.",
                            2 to "States retain full constitutional authority to present and pass their own annual state budgets under Article 202.",
                            3 to "NITI Aayog was created by an executive Cabinet resolution in January 2015; the 101st Amendment created the GST Council."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Inter-State Water Disputes in India", "Alan Richards & Nirvikar Singh", "Clear institutional and economic analysis of Article 262 tribunals and basin bargaining."),
                    HistorianSource("Indian Polity", "M. Laxmikanth", "Structured institutional reference distinguishing Article 262, Article 263, Zonal Councils, and NITI Aayog.")
                )
            )
        )
    )

    val module6 = HistoricalEra(
        id = "pol_mod6",
        romanNumeral = "VI",
        orderIndex = 6,
        title = "Watchdogs & Grassroots Democracy",
        subtitle = "Election Commission & Electoral Bonds, CAG/UPSC/RTI watchdogs, 73rd/74th Panchayati Raj, and Constitutional Morality",
        dateRange = "Articles 243, 315 & 324",
        bannerResId = null,
        artifactName = "73rd Amendment Gram Sabha Charter & ECI Seal",
        artifactOrigin = "New Delhi · 1992",
        artifactDescription = "The twin anchors of living Indian democracy—independent constitutional referees safeguarding clean ballots and public funds alongside village Gram Sabhas bringing self-rule to every doorstep.",
        lessons = listOf(
            // ── LESSON 21 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m6_election_commission",
                eraId = "pol_mod6",
                orderInEra = 1,
                title = "The Election Commission & Electoral Integrity",
                subtitle = "Article 324 superintendence, T. N. Seshan, Model Code, EVMs/VVPAT, Anoop Baranwal (2023) & Electoral Bonds (2024)",
                region = "Constitutional Architecture",
                dateLabel = "1950 – 2024 · Art. 324",
                readMinutes = 7,
                xpReward = 155,
                hookQuestion = "How does a country of nearly one billion voters run peaceful, verified national elections from Himalayan glaciers to desert hamlets—and who watches the election referee itself?",
                overviewSummary = "Article 324 vests plenary election control in an independent Election Commission—energized in the 1990s by T. N. Seshan's enforcement of the Model Code of Conduct and fortified by EVMs with VVPAT audits—while Anoop Baranwal (2023) spotlighted appointment independence and ADR (2024) struck down anonymous Electoral Bonds under Article 19(1)(a).",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_eci_1",
                        chapterLabel = "CHAPTER I · THE PLENARY REFEREE",
                        heading = "Article 324, T. N. Seshan & the Model Code of Conduct",
                        dateStamp = "1950 – 1996 · Electoral Integrity",
                        narrative = "Unlike many democracies where sitting Interior Ministers run elections, India's framers created an independent constitutional referee under Article 324—vesting 'superintendence, direction and control' of parliamentary, state, and presidential polls in the Election Commission of India (ECI). In the 1990s, Chief Election Commissioner T. N. Seshan turned Article 324 from polite supervision into feared enforcement: introducing voter photo IDs, policing campaign spending, and wielding the consensus-born Model Code of Conduct (MCC) to freeze ruling-party announcements once election dates drop. Paired with standalone Electronic Voting Machines and paper VVPAT verification trails, the ECI earned global admiration.",
                        primarySourceQuote = "Article 324 is a reservoir of power for the Election Commission to act where enacted law is silent or makes insufficient provision to deal with a given situation in the conduct of elections.",
                        primarySourceAuthor = "Supreme Court of India · Mohinder Singh Gill v. Chief Election Commissioner (1978)",
                        globalContextNote = "Whereas US elections are administered by 10,000+ county and partisan state officials—sparking gerrymandering and ballot disputes—India's unified Article 324 Commission runs one uniform, non-partisan electoral roll nationwide.",
                        proScholarNote = "Notice the subtle constitutional safeguard inside Article 324(5): the Chief Election Commissioner (CEC) can only be removed like a Supreme Court judge, whereas the other two Election Commissioners are removed on the CEC's recommendation—creating an asymmetry highlighted in Anoop Baranwal (2023).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "The Model Code of Conduct (MCC) is a strict criminal statute passed by Parliament.",
                            "The MCC has NO standalone statutory Act—it evolved from voluntary multi-party consensus starting in Kerala (1960), enforced creatively by the ECI through Article 324 directions and existing penal provisions."
                        ),
                        plainEnglishTakeaway = "Article 324 gives India's Election Commission independent authority to level the playing field between ruling parties and challengers during polls."
                    ),
                    StoryCard(
                        id = "pol_c_eci_2",
                        chapterLabel = "CHAPTER II · WHO PICKS THE UMPIRE?",
                        heading = "Anoop Baranwal (2023) & Appointment Safeguards",
                        dateStamp = "2023 · Article 324(2) Debate",
                        narrative = "An umpire who depends entirely on the home team for their job faces constant pressure. For 73 years, Parliament never enacted the appointment law contemplated by Article 324(2), leaving the Union executive to select Election Commissioners unilaterally. In March 2023, a 5-judge Constitution Bench in Anoop Baranwal v. Union of India ruled that unilateral executive appointments endangered democratic independence—ordering an interim panel of the Prime Minister, Leader of the Opposition, and Chief Justice of India until Parliament legislated. Later in 2023, Parliament passed a new statute replacing the Chief Justice with a Union Cabinet Minister—keeping umpire-selection reform hotly contested.",
                        globalContextNote = "South Africa's Electoral Commission Act requires a multi-party parliamentary supermajority shortlist vetted by the Chief Justice and Human Rights Commission—an international benchmark for referee independence.",
                        proScholarNote = "Anoop Baranwal stressed that an Election Commission must not merely BE independent—it must manifestly APPEAR independent so losing parties accept election results peacefully without delegitimizing democracy.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "Because voters must trust the referee, how Election Commissioners are appointed is just as vital as how votes are counted."
                    ),
                    StoryCard(
                        id = "pol_c_eci_3",
                        chapterLabel = "CHAPTER III · FOLLOW THE CAMPAIGN MONEY",
                        heading = "Electoral Bonds Struck Down (ADR v. Union of India, 2024)",
                        dateStamp = "15 Feb 2024 · 5-Judge Unanimous Bench",
                        narrative = "Clean ballots also require transparent campaign funding. Introduced in 2018 via Finance Act amendments, Electoral Bonds allowed corporations and individuals to donate unlimited funds to political parties anonymously—shielded from voters even while the state-run issuer bank held donor records. On February 15, 2024, a unanimous 5-judge Supreme Court bench in Association for Democratic Reforms v. Union of India struck down the Electoral Bonds Scheme as unconstitutional. Applying Puttaswamy's Proportionality Test, the Court held that secret corporate funding violates citizens' Fundamental Right to Information under Article 19(1)(a) and enables quid-pro-quo policy capture.",
                        primarySourceQuote = "Information about funding to a political party is essential for a voter to exercise their freedom to vote in an effective manner. The Electoral Bond Scheme violates the right to information under Article 19(1)(a).",
                        primarySourceAuthor = "5-Judge Unanimous Bench · Association for Democratic Reforms v. Union of India (15 Feb 2024)",
                        globalContextNote = "Germany's Basic Law (Article 21) explicitly mandates public disclosure of political party funding sources, while the US requires FEC donor reporting—aligning with India's 2024 transparency ruling.",
                        proScholarNote = "The 2024 verdict also struck down the Companies Act amendment that had removed the 7.5% net-profit cap on corporate donations—holding that treating loss-making shell companies identically to individual citizens violated Article 14's manifest arbitrariness test.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "The 2024 Electoral Bonds judgment affirmed that voters have a constitutional right to know who funds political parties before casting their ballot."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_eci_1",
                        prompt = "Order the turning points in India's constitutional electoral-integrity architecture.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_eci_o1", "Mohinder Singh Gill affirms Art. 324 as a plenary reservoir of ECI power", "1978"),
                            ChronologyEventItem("pol_eci_o2", "T. N. Seshan transforms enforcement of the Model Code of Conduct and voter IDs", "1990–1996"),
                            ChronologyEventItem("pol_eci_o3", "Anoop Baranwal mandates multi-stakeholder appointment safeguards pending a parliamentary law", "2023"),
                            ChronologyEventItem("pol_eci_o4", "ADR v. Union of India unanimously strikes down anonymous Electoral Bonds", "2024")
                        ),
                        historianExplanation = "Electoral integrity evolved from ballot administration to Model Code policing, referee appointment safeguards, and campaign-finance transparency."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_eci_2",
                        prompt = "Match each electoral safeguard with its exact constitutional or operational role.",
                        pairs = listOf(
                            ConceptPair("pol_eci_m1", "Article 324", "Grants the ECI independent superintendence over parliamentary and state polls"),
                            ConceptPair("pol_eci_m2", "VVPAT Paper Audit", "Produces a voter-verifiable paper slip confirming each electronic EVM choice"),
                            ConceptPair("pol_eci_m3", "ADR Verdict (2024)", "Invalidates anonymous Electoral Bonds under citizens' Art. 19(1)(a) right to know")
                        ),
                        historianExplanation = "Technical verifiability, neutral referees, and transparent money form the three legs of credible elections."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_eci_3",
                        prompt = "On what primary Fundamental Rights ground did the unanimous 5-judge Supreme Court bench invalidate the Electoral Bonds Scheme in February 2024?",
                        excerpt = "Economic inequality leads to differing levels of political engagement; unrestricted anonymous corporate donations risk quid-pro-quo capture while depriving voters of essential information.",
                        options = listOf(
                            "Because Article 324 completely prohibits political parties from accepting any donations of any kind",
                            "Because anonymous political funding disproportionately infringed voters' Article 19(1)(a) right to information and failed Puttaswamy's least-intrusive proportionality test",
                            "Because the Lok Sabha Speaker refused to certify the 2017 Finance Bill as a Money Bill",
                            "Because the Model Code of Conduct bans corporate taxation across Indian states"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Applying Article 19(1)(a) and Puttaswamy's proportionality ruler, the Court held that voters' right to know party financiers outweighed donor anonymity.",
                        distractorNudges = mapOf(
                            0 to "Transparent, disclosed political donations remain legal; the Court struck down secrecy and unlimited corporate cap removal.",
                            2 to "The 2017 Finance Act WAS certified as a Money Bill—the Court struck down the scheme directly on substantive Art. 19(1)(a) and Art. 14 grounds.",
                            3 to "The Model Code governs campaign conduct after poll dates are announced and has no link to corporate taxation."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("An Undocumented Wonder: The Making of the Great Indian Election", "S. Y. Quraishi", "Engaging insider account by a former Chief Election Commissioner detailing Art. 324, MCC, and EVMs."),
                    HistorianSource("Association for Democratic Reforms v. Union of India (2024)", "Supreme Court of India", "Landmark unanimous Constitution Bench ruling linking campaign-finance transparency to Article 19(1)(a).")
                )
            ),

            // ── LESSON 22 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m6_cag_upsc_rti",
                eraId = "pol_mod6",
                orderInEra = 2,
                title = "Accountability Watchdogs: CAG, UPSC & RTI",
                subtitle = "CAG (Art. 148) & Public Accounts Committee, UPSC meritocracy (Arts. 312–315), and citizen auditing via RTI (2005)",
                region = "Constitutional Architecture",
                dateLabel = "1950 – 2005 · Fourth-Branch Checks",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "Elections happen only once every five years—so who tracks every rupee spent by ministries, stops partisan hiring of bureaucrats, and lets an ordinary villager demand public files in between?",
                overviewSummary = "Modern constitutional scholars call them the 'Fourth Branch' of democracy: the CAG (Art. 148) audits every public rupee alongside Parliament's Public Accounts Committee, the UPSC (Arts. 312–315) shields civil-service recruitment from political patronage, and the Right to Information Act (2005) turns every citizen into a real-time auditor.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_wd_1",
                        chapterLabel = "CHAPTER I · GUARDIAN OF THE PUBLIC PURSE",
                        heading = "The CAG (Article 148) & Public Accounts Committee",
                        dateStamp = "Articles 148 – 151",
                        narrative = "Dr. B. R. Ambedkar called the Comptroller and Auditor General (CAG) 'probably the most important officer in the Constitution of India.' Why? Because Parliament approves budgets in theory, yet only an independent auditor checks how ministers and bureaucrats actually spent the money! Protected by Supreme Court-level removal safeguards and banned from post-retirement government jobs (Art. 148), the CAG audits BOTH Union and State accounts and submits reports to Parliament and State Assemblies. There, the CAG becomes 'friend, philosopher, and guide' to the Public Accounts Committee (PAC)—traditionally chaired by an Opposition MP—to grill secretaries over waste and irregularities.",
                        primarySourceQuote = "I am of opinion that this dignitary or officer is probably the most important officer in the Constitution of India. He is the one man who is going to see that the expenses voted by Parliament are not exceeded.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. VIII (30 May 1949)",
                        globalContextNote = "Unlike Britain's Comptroller who actually approves treasury withdrawals BEFORE money leaves the bank, India's CAG operates primarily as an ex-post auditor—checking legality, efficiency, and value-for-money after expenditure.",
                        proScholarNote = "Constitutional scholar Tarunabh Khaitan classifies institutions like the CAG, ECI, and UPSC as 'guarantor institutions'—designed outside the traditional three branches to protect democratic rules against self-dealing by ruling majorities.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "The CAG can unilaterally arrest corrupt ministers or cancel government contracts.",
                            "The CAG holds ZERO prosecutorial or cancellation power—its immense democratic strength comes from constitutionally protected, public audit reports examined by Parliament's Public Accounts Committee and voters."
                        ),
                        plainEnglishTakeaway = "The CAG audits every rupee spent by both Union and State governments, arming Parliament's Opposition-chaired PAC with hard facts."
                    ),
                    StoryCard(
                        id = "pol_c_wd_2",
                        chapterLabel = "CHAPTER II · MERIT OVER PATRONAGE",
                        heading = "UPSC & All-India Services (Articles 312 – 315)",
                        dateStamp = "Articles 311, 312 & 315",
                        narrative = "Imagine if every time a new Prime Minister took office, thousands of district collectors and police chiefs were fired and replaced with ruling-party loyalists. To prevent that 'spoils system,' Article 315 established the independent Union Public Service Commission (UPSC) as the 'watchdog of the merit system,' recruiting civil servants strictly through open competitive exams. Meanwhile, Article 312 provides for All-India Services (IAS, IPS, IFoS)—uniquely recruited by the Centre yet serving primarily under State Governments—while Article 311 shields civil servants from arbitrary partisan dismissal so they can give ministers fearless, neutral advice.",
                        globalContextNote = "The US federal civil service only broke its 19th-century political 'spoils system' via the 1883 Pendleton Act; India entrenched independent merit recruitment directly inside Part XIV of its 1950 Constitution.",
                        proScholarNote = "Under Article 312, creating any NEW All-India Service requires a special two-thirds resolution passed first by the Rajya Sabha in the 'national interest'—preserving a direct federal check because states pay and deploy those officers.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "The UPSC ensures India's civil service is hired by open merit rather than political favor, while Article 311 protects fearless, neutral advice."
                    ),
                    StoryCard(
                        id = "pol_c_wd_3",
                        chapterLabel = "CHAPTER III · EVERY CITIZEN AN AUDITOR",
                        heading = "The Right to Information Act (2005)",
                        dateStamp = "Mazdoor Kisan Shakti Sangathan → 2005",
                        narrative = "Top-down constitutional watchdogs can never inspect every village ration shop or municipal road contract alone. Born out of grassroots public hearings ('jan sunwais') led by rural workers in Rajasthan's Mazdoor Kisan Shakti Sangathan (MKSS), Parliament enacted the landmark Right to Information (RTI) Act in 2005—giving practical teeth to the Supreme Court's reading of the right to know inside Article 19(1)(a). For a nominal ₹10 fee, any citizen can demand official records from public authorities with a strict 30-day statutory deadline, backed by independent Information Commissions and personal penalties for stonewalling officers.",
                        primarySourceQuote = "The right to know is implicit in the right of free speech and expression; democracy requires an informed citizenry and transparency of information vital to its functioning.",
                        primarySourceAuthor = "Preamble Synthesis · Right to Information Act (2005) & Raj Narain (1975)",
                        globalContextNote = "Filing roughly 6 million requests annually, India's RTI regime ranks among the most heavily used transparency laws on Earth—surpassing the US Freedom of Information Act (FOIA) in sheer grassroots citizen reach.",
                        proScholarNote = "Critics note that the 2019 RTI Amendment—which allowed the Union government to determine Information Commissioners' tenure and salaries by executive rules rather than fixed statutory parity with Election Commissioners—weakened institutional insulation.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "For ₹10 and a 30-day deadline, the RTI Act turned millions of ordinary Indians into real-time democratic watchdogs."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_wd_1",
                        prompt = "Order the evolution of India's constitutional and citizen accountability watchdogs.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_wd_o1", "Constitution embeds independent CAG (Art. 148) and UPSC (Art. 315) watchdogs", "Jan 1950"),
                            ChronologyEventItem("pol_wd_o2", "State of U. P. v. Raj Narain recognizes citizens' right to know inside Article 19(1)(a)", "1975"),
                            ChronologyEventItem("pol_wd_o3", "Parliament enacts the Right to Information (RTI) Act empowering grassroots auditing", "2005")
                        ),
                        historianExplanation = "Constitutional watchdogs at the apex were later reinforced by citizen-driven transparency laws from below."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_wd_2",
                        prompt = "Pair each accountability institution with its exact constitutional or statutory safeguard.",
                        pairs = listOf(
                            ConceptPair("pol_wd_m1", "CAG (Article 148)", "Audits Union and State spending and assists Parliament's Public Accounts Committee"),
                            ConceptPair("pol_wd_m2", "UPSC & Art. 312", "Merit-based civil service recruitment; new All-India Services need Rajya Sabha 2/3rds vote"),
                            ConceptPair("pol_wd_m3", "RTI Act (2005)", "Compels public authorities to supply official records to citizens within 30 days")
                        ),
                        historianExplanation = "Fiscal auditing, non-partisan bureaucracy, and citizen transparency reinforce one another between elections."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_wd_3",
                        prompt = "Why did the framers require a special two-thirds resolution specifically in the Rajya Sabha under Article 312 before creating any new All-India Service?",
                        excerpt = "All-India Services like the IAS and IPS are recruited centrally by the UPSC yet occupy key senior administrative posts inside State Governments.",
                        options = listOf(
                            "Because the Lok Sabha is prohibited by Article 315 from debating any civil-service legislation",
                            "Because All-India Services directly affect state administrative autonomy, so the Council of States (Rajya Sabha) acts as a federal gatekeeper",
                            "Because the CAG must personally chair every UPSC interview panel for new services",
                            "Because Article 312 applies exclusively to municipal village panchayats rather than Union or State cadres"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Giving the Rajya Sabha exclusive initiating power under Article 312 ensures states collectively consent before expanding centrally recruited cadres inside state administrations.",
                        distractorNudges = mapOf(
                            0 to "Once the Rajya Sabha passes the Article 312 resolution, Parliament (both Lok Sabha and Rajya Sabha) enacts the enabling statute.",
                            2 to "The CAG audits public expenditure under Article 148 and plays no role in UPSC recruitment panels.",
                            3 to "All-India Services staff Union and State senior administration, distinct from local Panchayati Raj bodies."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Guarantor Institutions", "Tarunabh Khaitan (International Journal of Constitutional Law)", "Crisp modern theory explaining why 'Fourth Branch' bodies like ECI, CAG, and UPSC protect democracy."),
                    HistorianSource("The RTI Story: Power to the People", "Aruna Roy & MKSS Collective", "Firsthand chronicle of how Rajasthan villagers' public hearings birthed India's 2005 Right to Information Act.")
                )
            ),

            // ── LESSON 23 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m6_panchayati_raj",
                eraId = "pol_mod6",
                orderInEra = 3,
                title = "The Third Tier: 73rd & 74th Amendments",
                subtitle = "Balwant Rai Mehta (1957) to 1992 constitutional status, Gram Sabha direct democracy, women's seats, and the '3Fs'",
                region = "Union, States & Citizenship",
                dateLabel = "1957 – Present · Parts IX & IXA",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "India added over 3 million elected local representatives—including more than 1.4 million women—overnight in 1992. Why do many villages and cities still struggle to fix a broken streetlight on their own?",
                overviewSummary = "Tracing from Article 40 and the Balwant Rai Mehta Committee (1957), the 73rd and 74th Constitutional Amendments (1992) transformed India into a three-tier federal democracy anchored in village Gram Sabhas and mandatory women's reservation—yet genuine local power still depends on devolving the '3Fs': Funds, Functions, and Functionaries.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_pan_1",
                        chapterLabel = "CHAPTER I · FROM DIRECTIVE TO THIRD TIER",
                        heading = "How 1992 Made Local Self-Rule Constitutional",
                        dateStamp = "1957 · 1978 · 1992",
                        narrative = "In 1950, village self-government sat only as a non-binding Directive Principle in Article 40—a compromise between Mahatma Gandhi's dream of Gram Swaraj and Dr. Ambedkar's fear of caste-dominated villages. Following the Balwant Rai Mehta Committee (1957), Rajasthan launched India's first three-tier Panchayati Raj in Nagaur (1959), yet state governments routinely starved local bodies and postponed elections for decades. The historic 73rd (Rural Panchayats, Part IX, 11th Schedule) and 74th (Urban Municipalities, Part IXA, 12th Schedule) Amendments of 1992 solved that instability—mandating regular five-year elections supervised by State Election Commissions and independent State Finance Commissions.",
                        primarySourceQuote = "Democracy cannot be confined to Parliament and State Assemblies alone; power must belong to the people gathered in the Gram Sabha.",
                        primarySourceAuthor = "73rd Constitutional Amendment Debate Synthesis (1992)",
                        globalContextNote = "Unlike the United States—where local cities and counties are not even mentioned in the federal Constitution—India and Brazil constitutionally entrench local self-government as a mandatory third tier of federalism.",
                        proScholarNote = "To honor Ambedkar's concern about caste exclusion while fulfilling Gandhi's village-democracy vision, Article 243D mandates reserved seats and chairperson offices for Scheduled Castes, Scheduled Tribes, and at least one-third (expanded to 50% by over 20 states) for Women.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Panchayats only exist in small rural villages—big Indian cities are governed entirely by state capitals.",
                            "The companion 74th Amendment (1992) gave urban Municipal Corporations, Municipalities, and Ward Committees identical constitutional status across 18 urban subjects in the Twelfth Schedule."
                        ),
                        plainEnglishTakeaway = "The 73rd and 74th Amendments turned India from a two-tier federation into a three-tier democracy with regular elections and 1.4+ million elected women leaders."
                    ),
                    StoryCard(
                        id = "pol_c_pan_2",
                        chapterLabel = "CHAPTER II · DIRECT DEMOCRACY AT THE DOORSTEP",
                        heading = "The Gram Sabha and Women's Grassroots Revolution",
                        dateStamp = "Articles 243A & 243D",
                        narrative = "At Parliament and State Assemblies, citizens practice representative democracy—voting once every five years. Inside Article 243A sits India's boldest instrument of DIRECT democracy: the Gram Sabha, comprising EVERY registered adult voter in a village. The Gram Sabha approves local development plans, audits MGNREGA works, and selects welfare beneficiaries face to face. Equally transformative is Article 243D's mandatory reservation for women—the largest gender-inclusion experiment in democratic history. Empirical studies by economists Esther Duflo and Raghabendra Chattopadhyay proved that women-led panchayats invest significantly more in clean drinking water and local public goods.",
                        primarySourceQuote = "The Gram Sabha is the bedrock of Panchayati Raj—the only constitutional forum where every adult citizen legislates and audits governance directly.",
                        primarySourceAuthor = "Second Administrative Reforms Commission · Local Governance Report",
                        globalContextNote = "Switzerland's village Landsgemeinde and New England town meetings are celebrated icons of direct democracy; India's 250,000+ Gram Sabhas scale participatory assemblies to hundreds of millions of rural citizens.",
                        proScholarNote = "In Scheduled Tribal areas covered by the Fifth Schedule, Parliament extended even stronger Gram Sabha rights through the PESA Act (1996)—requiring prior Gram Sabha consultation on land acquisition, minor forest produce, and local mineral leases.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Every adult villager is a member of the Gram Sabha, and women's reservation transformed local priorities toward water, schools, and health."
                    ),
                    StoryCard(
                        id = "pol_c_pan_3",
                        chapterLabel = "CHAPTER III · THE UNFINISHED REVOLUTION",
                        heading = "Why Real Empowerment Hinges on the '3Fs'",
                        dateStamp = "11th & 12th Schedules · Today",
                        narrative = "If Parts IX and IXA created over three million elected local representatives, why do Indian cities still choke on broken drainage and villages wait on state bureaucrats for funds? The catch sits in a single word inside Articles 243G and 243W: state legislatures 'MAY' endow local bodies with powers across the 29 Eleventh Schedule and 18 Twelfth Schedule subjects. Many states held elections faithfully yet withheld the '3Fs': Funds (independent local taxes like property tax), Functions (real decision power without state overlap), and Functionaries (dedicated staff answering to the Mayor or Sarpanch rather than state departments).",
                        globalContextNote = "In China, Brazil, and Scandinavia, local governments spend 25%–50% of total public expenditure; in India, local tiers still spend under 5%, leaving urban mayors far weaker than counterparts in London or New York.",
                        proScholarNote = "State-level variation proves devolution works when political will aligns: Kerala's 'People's Plan' devolved nearly 35%–40% of state plan funds directly to local bodies with dedicated staff, dramatically boosting public health and schooling outcomes.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Elections alone aren't enough: local democracy only delivers when states actually transfer Funds, Functions, and Functionaries—the '3Fs.'"
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_pan_1",
                        prompt = "Trace India's journey from non-binding village directives to constitutional local self-government.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_pan_o1", "Balwant Rai Mehta Committee proposes three-tier Panchayati Raj", "1957"),
                            ChronologyEventItem("pol_pan_o2", "73rd & 74th Constitutional Amendments add Parts IX & IXA with regular elections", "1992"),
                            ChronologyEventItem("pol_pan_o3", "PESA Act extends empowered Gram Sabha rights to Fifth Schedule tribal areas", "1996")
                        ),
                        historianExplanation = "Local democracy matured from administrative recommendation to entrenched constitutional architecture and tribal self-rule."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_pan_2",
                        prompt = "Match each grassroots constitutional element with its exact democratic role.",
                        pairs = listOf(
                            ConceptPair("pol_pan_m1", "Gram Sabha (Art. 243A)", "Direct-democracy assembly of all registered adult voters in a village"),
                            ConceptPair("pol_pan_m2", "Article 243D Reservation", "Mandates SC/ST and at least one-third women's seats in Panchayats"),
                            ConceptPair("pol_pan_m3", "The '3Fs' Framework", "Funds, Functions, and Functionaries required to make local bodies genuinely effective")
                        ),
                        historianExplanation = "Representation, direct assemblies, and real resource devolution together determine whether grassroots democracy thrives."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_pan_3",
                        prompt = "Why do constitutional analysts identify the permissive wording of Articles 243G and 243W as the chief bottleneck limiting India's 73rd and 74th Amendments?",
                        excerpt = "While five-year elections and reservations are mandatory across India, Articles 243G and 243W state that a State Legislature 'may, by law, endow' Panchayats and Municipalities with Eleventh and Twelfth Schedule powers.",
                        options = listOf(
                            "Because Articles 243G and 243W forbid women and Scheduled Castes from contesting municipal elections",
                            "Because leaving actual transfer of Funds, Functions, and Functionaries ('3Fs') to state legislative discretion allows states to hold local elections while keeping real budgets and staff centralized",
                            "Because the Supreme Court struck down the 73rd Amendment in 1994 as violating the Basic Structure",
                            "Because the Eleventh Schedule applies exclusively to Union Territories and excludes all 28 states"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Mandatory elections without mandatory devolution of the 3Fs left many local bodies structurally rich in legitimacy yet fiscally and administratively dependent on state capitals.",
                        distractorNudges = mapOf(
                            0 to "Articles 243D and 243T make SC, ST, and at least one-third women's reservations constitutionally mandatory.",
                            2 to "Both the 73rd and 74th Amendments remain fully in force as foundational pillars of India's three-tier federalism.",
                            3 to "The Eleventh Schedule applies across rural Panchayats in Indian states (with special adaptations like PESA in Scheduled Areas)."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Women as Policy Makers: Evidence from a Randomized Policy Experiment in India", "Raghabendra Chattopadhyay & Esther Duflo (Econometrica)", "Nobel-linked empirical proof of how Article 243D women's reservations reshaped village public-goods priorities."),
                    HistorianSource("Local Governance: An Inspiring Journey into the Future", "Second Administrative Reforms Commission (6th Report)", "Definitive institutional analysis of the 3Fs (Funds, Functions, Functionaries) across rural and urban India.")
                )
            ),

            // ── LESSON 24 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m6_living_constitution",
                eraId = "pol_mod6",
                orderInEra = 4,
                title = "The Living Constitution: Citizens & Constitutional Morality",
                subtitle = "Capstone synthesis: Ambedkar's constitutional morality, Art. 368 adaptability, watchdogs, and active citizenship",
                region = "Preamble & Philosophy",
                dateLabel = "1949 – Future · Capstone",
                readMinutes = 6,
                xpReward = 175,
                hookQuestion = "Across Asia, Africa, and Europe, scores of post-1945 constitutions collapsed within a single generation—why is India's 1950 Constitution still alive, contested, and evolving over 75 years later?",
                overviewSummary = "Across all six modules, one truth unifies Indian Polity: no paper charter saves itself automatically. India's Constitution survives as a 'living tree' because four engines interlock—calibrated Article 368 adaptability, Basic Structure judicial review, independent watchdogs, and everyday citizens practicing Dr. Ambedkar's 'constitutional morality.'",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_liv_1",
                        chapterLabel = "CHAPTER I · LIVING TREE, NOT DEAD STONE",
                        heading = "How Flexibility and Guardrails Kept 1950 Alive",
                        dateStamp = "106+ Amendments · Living Tree",
                        narrative = "Most constitutions drafted during the mid-twentieth century lasted barely 17 years on average before coups or rewrites swept them away. India's 1950 Constitution has endured over seven decades across wars, coalitions, economic liberalization, and digital transformation because it operates as a 'living tree.' Article 368 let elected Parliaments pass over a hundred reforms—from linguistic states and Panchayati Raj to Right to Education and GST—while Kesavananda Bharati's Basic Structure Doctrine guaranteed that every adaptation respected the republic's democratic, secular, federal floor.",
                        primarySourceQuote = "A Constitution is not a dry parchment of dead rules; it is a living organism capable of growth and expansion to meet the aspirations of succeeding generations.",
                        primarySourceAuthor = "Supreme Court Constitutional Synthesis · Navtej Singh Johar & Puttaswamy",
                        globalContextNote = "Compare India's living-tree constitutionalism—shared with Canada and South Africa—against strict US 'originalism,' which often locks modern disputes into 1787 meanings.",
                        proScholarNote = "Constitutional scholar Rohit De's 'A People's Constitution' reveals that ordinary Indians—vegetable vendors, journalists, and minority citizens—immediately embraced Article 32 and 226 writs in the 1950s, weaving constitutional language directly into everyday public life.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        mythBust = Pair(
                            "Passing over 100 amendments proves India's 1950 Constitution was poorly drafted and weak.",
                            "The exact opposite is true: calibrated amendability under Article 368—paired with Basic Structure protection—let India adapt peacefully to massive change without ever discarding or replacing its founding charter."
                        ),
                        plainEnglishTakeaway = "India's Constitution survived because it bends with the times through Article 368 without breaking its core Basic Structure."
                    ),
                    StoryCard(
                        id = "pol_c_liv_2",
                        chapterLabel = "CHAPTER II · CONSTITUTIONAL MORALITY",
                        heading = "Why Social Popularity Cannot Override Equal Dignity",
                        dateStamp = "1948 → 2018 · Ambedkar to Modern Courts",
                        narrative = "Remember Dr. Ambedkar's November 1948 warning about 'constitutional morality'—that democratic institutions decay if citizens and leaders treat rules as disposable conveniences whenever popular anger swells. In the 21st century, the Supreme Court transformed Ambedkar's phrase into a razor-sharp doctrinal compass. In landmark rulings like NCT of Delhi (2018) on federal respect and Navtej Singh Johar (2018) on equal personal dignity, benches distinguished 'public morality' (shifting social majorities or prejudice) from 'constitutional morality'—the unwavering commitment to Justice, Liberty, Equality, and Fraternity for EVERY citizen, especially unpopular minorities.",
                        primarySourceQuote = "Constitutional morality means adherence to the core principles of the constitutional democracy... Social morality cannot be used to violate the fundamental rights of even a single individual.",
                        primarySourceAuthor = "Constitution Bench · Navtej Singh Johar v. Union of India (2018)",
                        globalContextNote = "From South Africa's Constitutional Court to Germany's human-dignity jurisprudence, modern constitutionalism insists that democratic majorities win the right to govern—never the right to erase minority dignity.",
                        proScholarNote = "Constitutional morality binds BOTH institutions and citizens: it requires Speakers to stay impartial, Governors to respect elected assemblies, watchdogs to resist pressure, and citizens to pursue reform through peaceful constitutional methods—what Ambedkar contrasted against the 'grammar of anarchy.'",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Constitutional morality means defending equal dignity and fair rules for everyone—especially when popular passions run the other way."
                    ),
                    StoryCard(
                        id = "pol_c_liv_3",
                        chapterLabel = "CHAPTER III · THE ULTIMATE GUARDIAN",
                        heading = "We, The People: The Four Interlocking Engines",
                        dateStamp = "1946 – Future · Civic Craft",
                        narrative = "Step back and view the complete architecture you have mastered across six modules. India's Republic rests not on one hero institution, but on four interlocking checks: elected Parliaments and Assemblies answering daily to voters; independent Courts guarding Part III liberties and Basic Structure; Fourth-Branch Watchdogs (ECI, CAG, UPSC) policing ballots, budgets, and merit; and three-tier Federalism bringing power down to 250,000 Gram Sabhas. Yet whenever one pillar stumbles—as courts did in 1976 or assemblies did during defection waves—history proves the final constitutional guardian is always an informed, vigilant citizenry.",
                        primarySourceQuote = "If things go wrong under the new Constitution, the reason will not be that we had a bad Constitution. What we will have to say is that Man was vile.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. VII (4 Nov 1948)",
                        globalContextNote = "As US Judge Learned Hand famously echoed in 1944, 'Liberty lies in the hearts of men and women; when it dies there, no constitution, no law, no court can save it.'",
                        proScholarNote = "Constitutional literacy—knowing how Article 32 writs, Standing Committees, Article 280 devolution, RTI requests, and Gram Sabhas actually operate—converts passive spectators into active participants in India's ongoing constitutional compact.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Parliaments, courts, watchdogs, and federalism all check one another—yet informed citizens remain the Republic's ultimate safeguard."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_liv_1",
                        prompt = "Connect the complete 75-year arc of India's living constitutionalism in chronological order.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_liv_o1", "Dr. Ambedkar warns the Assembly that constitutional morality must be cultivated", "Nov 1948"),
                            ChronologyEventItem("pol_liv_o2", "Kesavananda Bharati locks Basic Structure into India's living constitutional design", "Apr 1973"),
                            ChronologyEventItem("pol_liv_o3", "73rd & 74th Amendments & RTI Act widen direct grassroots and citizen auditing", "1992–2005"),
                            ChronologyEventItem("pol_liv_o4", "Modern Constitution Benches apply constitutional morality and proportionality to privacy and funding", "2017–2024")
                        ),
                        historianExplanation = "Indian constitutionalism stayed alive by pairing founding principles with democratic renewal across courts, Parliament, and citizens."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_liv_2",
                        prompt = "Synthesize the four interlocking pillars of Indian Polity into one master map.",
                        pairs = listOf(
                            ConceptPair("pol_liv_m1", "Constitutional Morality", "Prioritizing equal dignity and fair rules over shifting social prejudice"),
                            ConceptPair("pol_liv_m2", "Guarantor Watchdogs", "Independent ECI, CAG, and UPSC policing elections, funds, and merit"),
                            ConceptPair("pol_liv_m3", "Living-Tree Charter", "Adapting via Art. 368 and rights jurisprudence without erasing Basic Structure")
                        ),
                        historianExplanation = "Understanding how these engines reinforce each other is the hallmark of PRO constitutional reasoning."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_liv_3",
                        prompt = "In modern Supreme Court jurisprudence (such as Navtej Singh Johar, 2018), what crucial distinction separates 'constitutional morality' from 'public or social morality'?",
                        excerpt = "Where popular custom or majoritarian disapproval collides with equal dignity, courts must be guided strictly by constitutional morality rooted in the Preamble and Part III.",
                        options = listOf(
                            "Constitutional morality automatically adopts whichever viewpoint receives over 51% support in opinion polls",
                            "Constitutional morality anchors law in the charter's enduring values of Justice, Liberty, Equality, and Fraternity—protecting individual dignity even against majoritarian social prejudice",
                            "Constitutional morality applies solely to foreign treaties and never to domestic Fundamental Rights",
                            "Public morality overrides Article 14 and Article 21 whenever Parliament passes an ordinary statute"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Constitutional morality ensures that shifting social conventions cannot strip away Fundamental Rights guaranteed to every individual.",
                        distractorNudges = mapOf(
                            0 to "Relying purely on 51% opinion polls describes majoritarian 'public morality'—the exact trap constitutional morality guards against.",
                            2 to "Constitutional morality operates directly across domestic rights, federal respect, and institutional norms.",
                            3 to "Under Article 13 and Part III, Fundamental Rights sit above ordinary statutes and social prejudice alike."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("A People's Constitution: The Everyday Life of Law in the Indian Republic", "Rohit De", "Groundbreaking history showing how ordinary Indian citizens mobilized writs and courts from 1950 onward."),
                    HistorianSource("The Transformative Constitution", "Gautam Bhatia", "Compelling synthesis connecting Dr. Ambedkar's constitutional morality to landmark modern liberty rulings.")
                )
            )
        )
    )
}

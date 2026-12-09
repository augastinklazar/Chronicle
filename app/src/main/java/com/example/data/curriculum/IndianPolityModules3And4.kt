package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object IndianPolityModules3And4 {

    val module3 = HistoricalEra(
        id = "pol_mod3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Parliament, Executive & Accountability",
        subtitle = "Why India chose parliamentary accountability, President–PM tensions, committees, and the anti-defection paradox",
        dateRange = "Articles 52 – 123",
        bannerResId = null,
        artifactName = "Lok Sabha Mace & Parliamentary Rulebook",
        artifactOrigin = "Sansad Bhavan, New Delhi · 1952",
        artifactDescription = "Symbols of daily legislative scrutiny in India's first elected Parliament—where Question Hour, standing committees, and confidence votes bind the executive to the House.",
        lessons = listOf(
            // ── LESSON 9 ─────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m3_parliamentary_choice",
                eraId = "pol_mod3",
                orderInEra = 1,
                title = "Why Accountability Beat Stability",
                subtitle = "Ambedkar's parliamentary defense, collective responsibility (Art. 75), no-confidence motions, and Question Hour",
                region = "Constituent Assembly & Parliament",
                dateLabel = "1948 – 1952 · Art. 75",
                readMinutes = 6,
                xpReward = 140,
                hookQuestion = "An American President cannot be voted out for four full years, whereas an Indian Prime Minister can fall in a single afternoon—why did India's framers deliberately choose the riskier system?",
                overviewSummary = "In November 1948, Dr. Ambedkar explained why India favored daily Parliamentary accountability over fixed-term Presidential stability: Article 75 binds the Council of Ministers collectively to the Lok Sabha through Question Hour, debates, and no-confidence motions.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_parl_1",
                        chapterLabel = "CHAPTER I · THE GREAT EXECUTIVE CHOICE",
                        heading = "Responsibility vs. Stability in 1948",
                        dateStamp = "4 Nov 1948 · CAD Vol. VII",
                        narrative = "Every democratic constitution must decide how tightly to leash its executive. In America's Presidential model, voters elect a chief executive for a fixed four-year term, guaranteeing stability even when Congress disagrees. In Britain's Parliamentary model, the executive sits inside the legislature and survives only while commanding a majority. Presenting the Draft Constitution in November 1948, Dr. Ambedkar weighed both tradeoffs openly and declared that a diverse, newly free republic needed continuous daily accountability far more than insulated four-year stability.",
                        primarySourceQuote = "The Draft Constitution in recommending the parliamentary system of Executive has preferred more responsibility to more stability.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. VII (4 Nov 1948)",
                        globalContextNote = "France's Fifth Republic (1958) later created a hybrid semi-presidential model, while Germany's 1949 Basic Law kept parliamentary accountability but added a 'constructive vote of no confidence' to curb instability.",
                        proScholarNote = "In CAD Vol. VII, Ambedkar highlighted that the US system offers periodic assessment every four years by the electorate, whereas India's parliamentary system adds daily assessment inside Parliament through questions, resolutions, and adjournment motions.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "India copied the British Parliamentary system only out of colonial habit.",
                            "The Assembly actively debated US and Swiss executives—including K. T. Shah's presidential proposals—before choosing parliamentary accountability to keep diverse regions represented inside the Cabinet."
                        ),
                        plainEnglishTakeaway = "India picked a system where leaders face tough questions every day, not just once every five years."
                    ),
                    StoryCard(
                        id = "pol_c_parl_2",
                        chapterLabel = "CHAPTER II · SWIM OR SINK TOGETHER",
                        heading = "Article 75 and Collective Responsibility",
                        dateStamp = "Article 75(3) · 1950",
                        narrative = "The bedrock engine of India's Cabinet is Article 75(3): 'The Council of Ministers shall be collectively responsible to the House of the People.' Notice two sharp rules hidden in that sentence. First, the Cabinet answers to the directly elected Lok Sabha—not the upper house, Rajya Sabha. Second, responsibility is collective: ministers may argue fiercely behind closed Cabinet doors, yet once a decision is taken, they defend it publicly as one team. Lose a No-Confidence Motion on the Lok Sabha floor, and the entire ministry resigns together.",
                        primarySourceQuote = "The Council of Ministers shall be collectively responsible to the House of the People.",
                        primarySourceAuthor = "Article 75(3) · Constitution of India (1950)",
                        globalContextNote = "In the UK, collective ministerial responsibility remains an unwritten constitutional convention; India deliberately codified it in Article 75(3) so it carries explicit textual authority.",
                        proScholarNote = "Individual responsibility operates alongside collective responsibility: under Article 75(2), ministers hold office during the President's pleasure, meaning the Prime Minister can compel an errant minister's resignation without toppling the government.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Collective responsibility means the Prime Minister and Cabinet rise, govern, and fall as one accountable team before the Lok Sabha."
                    ),
                    StoryCard(
                        id = "pol_c_parl_3",
                        chapterLabel = "CHAPTER III · DAILY SCRUTINY IN ACTION",
                        heading = "Question Hour, Zero Hour, and No-Confidence",
                        dateStamp = "13 May 1952 · First Lok Sabha",
                        narrative = "Accountability would ring hollow if it only appeared during dramatic no-confidence showdowns. When India's first elected Lok Sabha met in May 1952, Speaker G. V. Mavalankar nurtured everyday scrutiny tools that turned Parliament into a live public audit. Every sitting normally opens with Question Hour—sixty minutes where backbenchers grill Cabinet ministers with Starred oral questions and unscripted supplementaries. India even invented 'Zero Hour' in the 1960s, letting MPs raise urgent public crises without prior notice.",
                        globalContextNote = "Unlike the US Congress—where Cabinet secretaries do not sit on the legislative floor for daily oral questioning—Westminster parliaments like India and Britain put ministers face-to-face with opponents every sitting day.",
                        proScholarNote = "Under Rule 198 of Lok Sabha Rules, a No-Confidence Motion needs support from at least 50 MPs to be admitted and requires zero stated grounds—unlike a Censure Motion, which must specify a policy failure and need not topple the government.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Question Hour and No-Confidence Motions turn Parliament from a law-passing machine into a daily public check on ministers."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_parl_1",
                        prompt = "Arrange the milestones that established India's parliamentary accountability architecture.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_parl_o1", "Dr. Ambedkar defends parliamentary responsibility over stability in CAD Vol. VII", "Nov 1948"),
                            ChronologyEventItem("pol_parl_o2", "Article 75(3) codifies collective responsibility to the Lok Sabha", "Jan 1950"),
                            ChronologyEventItem("pol_parl_o3", "First elected Lok Sabha convenes under Speaker G. V. Mavalankar", "May 1952")
                        ),
                        historianExplanation = "The framers debated, codified, and immediately institutionalized daily executive scrutiny in the first Parliament."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_parl_2",
                        prompt = "Match each parliamentary accountability tool with its precise constitutional function.",
                        pairs = listOf(
                            ConceptPair("pol_parl_m1", "Article 75(3)", "Binds the entire Council of Ministers collectively to the Lok Sabha"),
                            ConceptPair("pol_parl_m2", "Question Hour", "Daily first hour for MPs to compel direct ministerial answers and follow-ups"),
                            ConceptPair("pol_parl_m3", "No-Confidence Motion", "Lok Sabha floor test requiring 50 MPs' backing that topples the ministry if passed")
                        ),
                        historianExplanation = "Daily questioning and ultimate confidence votes work together to keep the executive continuously answerable."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_parl_3",
                        prompt = "According to Dr. Ambedkar's November 1948 reasoning, what distinctive democratic advantage did the Parliamentary system offer over the American Presidential model?",
                        excerpt = "Under the non-parliamentary system, the assessment of the responsibility of the Executive is periodic. It takes place once in two years or four years... Under the parliamentary system, assessment is both daily and periodic.",
                        options = listOf(
                            "It guarantees that the Prime Minister can never be removed for a fixed five-year term regardless of scandals",
                            "It pairs periodic elections with continuous daily scrutiny of ministers on the floor of the elected House",
                            "It empowers the Rajya Sabha to dismiss the Cabinet whenever regional parties oppose a finance bill",
                            "It eliminates any need for an independent Supreme Court because Parliament resolves all rights disputes"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Ambedkar explicitly highlighted that parliamentary government adds daily legislative assessment on top of periodic electoral accountability.",
                        distractorNudges = mapOf(
                            0 to "A fixed, non-removable term describes the Presidential model—the exact feature Ambedkar contrasted with parliamentary responsibility.",
                            2 to "Under Article 75(3), the Council of Ministers is collectively responsible only to the Lok Sabha, not the Rajya Sabha.",
                            3 to "India deliberately combined a Parliamentary executive with written Fundamental Rights and an independent Supreme Court."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Constituent Assembly Debates, Vol. VII", "Dr. B. R. Ambedkar", "Foundational November 4, 1948 speech contrasting parliamentary responsibility against presidential stability."),
                    HistorianSource("Our Parliament", "Subhash C. Kashyap", "Classic insider institutional guide to Lok Sabha procedures, Question Hour, and Cabinet accountability.")
                )
            ),

            // ── LESSON 10 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m3_president_pm",
                eraId = "pol_mod3",
                orderInEra = 2,
                title = "The President, The Prime Minister & The Cabinet",
                subtitle = "Article 74 aid and advice, 42nd vs. 44th Amendments, pocket veto, and Ordinance limits in D. C. Wadhwa",
                region = "Constitutional Architecture",
                dateLabel = "1950 – 1987 · Art. 74 & 123",
                readMinutes = 7,
                xpReward = 145,
                hookQuestion = "Every Union law, army order, and treaty is signed in the President's name—so is India's President a ceremonial rubber stamp, or a quiet constitutional brake?",
                overviewSummary = "Article 74 makes the President the constitutional head acting on the Prime Minister and Cabinet's binding 'aid and advice'—refined by the 42nd and 44th Amendments—yet real friction emerges over pocket vetoes, hung parliaments, and Article 123 Ordinances checked in D. C. Wadhwa (1987).",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_pres_1",
                        chapterLabel = "CHAPTER I · NOMINAL VS. REAL EXECUTIVE",
                        heading = "Article 74 and the 42nd–44th Amendment Pivot",
                        dateStamp = "1950 · 1976 · 1978",
                        narrative = "On paper, Article 53 vests all Union executive power in the President. In constitutional reality, the President represents the Nation while the Prime Minister and Cabinet govern it. Early Presidents like Dr. Rajendra Prasad wondered whether original Article 74 forced them to accept every Cabinet decision. Parliament settled the question in two steps: the 42nd Amendment (1976) made ministerial advice explicitly binding, and the 44th Amendment (1978) added a vital safety valve—the President may return advice ONCE for Cabinet reconsideration, after which reconsidered advice binds.",
                        primarySourceQuote = "The President occupies the same position as the King under the English Constitution. He is the head of the State but not of the Executive.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. VII (4 Nov 1948)",
                        globalContextNote = "Like Germany's Federal President and Ireland's President, India's indirectly elected head of state serves as a non-partisan constitutional guardian rather than a partisan policy rival to the Prime Minister.",
                        proScholarNote = "Even before the 42nd Amendment, a 7-judge Supreme Court bench in Shamsher Singh v. State of Punjab (1974) unanimously held that the President and Governors must act on ministerial aid and advice, except in narrow situational discretion.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Because Article 74 makes Cabinet advice binding, the President has zero constitutional influence.",
                            "The President holds crucial situational discretion during hung parliaments, can send Cabinet advice back once under the 44th Amendment, and wields a constitutional 'pocket veto' over ordinary bills."
                        ),
                        plainEnglishTakeaway = "The Prime Minister drives policy, while the President acts as a constitutional conscience who can pause reckless advice once."
                    ),
                    StoryCard(
                        id = "pol_c_pres_2",
                        chapterLabel = "CHAPTER II · VETOES & HUNG PARLIAMENTS",
                        heading = "Pocket Veto and Situational Discretion",
                        dateStamp = "Article 111 · 1986",
                        narrative = "When Parliament passes an ordinary bill, Article 111 gives the President three options: assent, withhold assent, or return it once for reconsideration. Yet Article 111 sets NO time limit for deciding. That silence creates India's famous 'pocket veto'—used dramatically in 1986 by President Zail Singh to quietly stall the controversial Indian Post Office (Amendment) Bill that threatened press privacy. Likewise, when no party wins a clear Lok Sabha majority, the President exercises genuine situational discretion to invite the leader most likely to prove floor confidence.",
                        globalContextNote = "Whereas the US President must return a bill within 10 days—giving America a tiny pocket-veto window only at session end—India's Constitution prescribes zero deadline under Article 111, making India's pocket 'deeper than the American President's.'",
                        proScholarNote = "Under Article 111, the President CANNOT return a Money Bill for reconsideration, and following the 24th Amendment (1971), the President MUST give assent to Constitutional Amendment Bills passed under Article 368.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "While the President cannot block constitutional amendments, Article 111's lack of a deadline lets a President quietly shelve an ordinary bill."
                    ),
                    StoryCard(
                        id = "pol_c_pres_3",
                        chapterLabel = "CHAPTER III · LAWMAKING BY DECREE",
                        heading = "Article 123 Ordinances and D. C. Wadhwa (1987)",
                        dateStamp = "Art. 123 · 1987 & 2017",
                        narrative = "What if an urgent crisis strikes while Parliament is in recess? Article 123 empowers the President—acting on Cabinet advice—to promulgate an Ordinance carrying the full force of an Act of Parliament. Every Ordinance is strictly temporary and lapses six weeks after Parliament reassembles unless formally approved. Yet executives grew tempted to bypass legislatures by simply re-issuing expired ordinances endlessly. In D. C. Wadhwa v. State of Bihar (1987)—after researcher Dr. Wadhwa uncovered 256 Bihar ordinances kept alive for up to 14 years—the Supreme Court branded mechanical re-promulgation a 'fraud on the Constitution.'",
                        primarySourceQuote = "The power to promulgate an Ordinance is essentially a power to be used to meet an extraordinary situation and it cannot be allowed to be perverted to serve political ends.",
                        primarySourceAuthor = "Chief Justice P. N. Bhagwati · D. C. Wadhwa v. State of Bihar (1987)",
                        globalContextNote = "Few modern democracies grant the executive unilateral ordinance-making power equal to statutes; neither the US President nor the British Prime Minister can issue temporary statutory laws during legislative recess.",
                        proScholarNote = "A 7-judge Constitution Bench in Krishna Kumar Singh v. State of Bihar (2017) went even further: placing ordinances before the legislature is mandatory, re-promulgation is a constitutional fraud, and presidential 'satisfaction' is open to judicial review for mala fides.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Ordinances are an emergency bridge when Parliament is away—never a permanent shortcut around elected lawmakers."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_pres_1",
                        prompt = "Sequence the constitutional shifts defining Presidential advice and Ordinance limits.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_pres_o1", "42nd Amendment makes Cabinet advice explicitly binding under Art. 74", "1976"),
                            ChronologyEventItem("pol_pres_o2", "44th Amendment grants President a one-time power to send advice back", "1978"),
                            ChronologyEventItem("pol_pres_o3", "D. C. Wadhwa strikes down mechanical re-promulgation of Ordinances", "1987")
                        ),
                        historianExplanation = "Parliament clarified the binding nature of Cabinet advice while adding a reconsideration brake, and courts curbed executive lawmaking by decree."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_pres_2",
                        prompt = "Connect each constitutional provision with its exact executive check or boundary.",
                        pairs = listOf(
                            ConceptPair("pol_pres_m1", "44th Amendment (Art. 74)", "Lets the President return Cabinet advice once for reconsideration"),
                            ConceptPair("pol_pres_m2", "Pocket Veto (Art. 111)", "Keeping an ordinary bill pending indefinitely because no timeframe is fixed"),
                            ConceptPair("pol_pres_m3", "D. C. Wadhwa (1987)", "Declares repeated ordinance re-promulgation without legislative votes a constitutional fraud")
                        ),
                        historianExplanation = "Together these doctrines keep executive power accountable both inside the Cabinet-President relationship and toward Parliament."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_pres_3",
                        prompt = "Why did the Supreme Court in D. C. Wadhwa (1987) and Krishna Kumar Singh (2017) condemn repeated re-promulgation of Ordinances?",
                        excerpt = "A constitutional authority cannot do indirectly what it is not permitted to do directly. Executive law-making during recess cannot usurp the legislature's primary law-making function.",
                        options = listOf(
                            "Because Article 123 completely prohibits the President from ever issuing an Ordinance even during a genuine crisis",
                            "Because bypassing parliamentary approval through serial re-issuance converts an extraordinary recess safeguard into permanent executive rule by decree",
                            "Because Ordinances can only be signed by the Chief Justice of India after Parliament approves them first",
                            "Because the 44th Amendment repealed both Article 123 and Article 213 from the Constitution"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Serial re-promulgation subverts separation of powers by allowing the executive to legislate indefinitely without parliamentary scrutiny.",
                        distractorNudges = mapOf(
                            0 to "Article 123 explicitly permits genuine emergency Ordinances when at least one House is not in session; only abusive re-promulgation is struck down.",
                            2 to "The President promulgates Union Ordinances on Cabinet advice—judges review legality afterward rather than co-signing laws.",
                            3 to "Articles 123 (Union) and 213 (States) remain active provisions; the 44th Amendment only restored judicial review over ordinance mala fides."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Re-promulgation of Ordinances: A Fraud on the Constitution of India", "D. C. Wadhwa", "Landmark empirical study of 256 Bihar ordinances that directly triggered the 1987 Supreme Court ruling."),
                    HistorianSource("Constitutional Law of India", "H. M. Seervai", "Masterwork analyzing Article 74, Shamsher Singh, and executive-presidential conventions.")
                )
            ),

            // ── LESSON 11 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m3_lawmaking_committees",
                eraId = "pol_mod3",
                orderInEra = 3,
                title = "How a Bill Actually Becomes Law",
                subtitle = "Ordinary Bills vs. Money Bills (Art. 110), Joint Sittings (Art. 108), and Parliamentary Standing Committees",
                region = "Constituent Assembly & Parliament",
                dateLabel = "Articles 107 – 117",
                readMinutes = 6,
                xpReward = 140,
                hookQuestion = "TV cameras focus on noisy floor shouting in Parliament—so where does the quiet, technical, bipartisan scrutiny of complex Indian laws actually happen?",
                overviewSummary = "Ordinary Bills require approval from both Houses (with Article 108 Joint Sittings breaking deadlocks), whereas Money Bills under Article 110 give the Lok Sabha decisive financial supremacy after 14 days—making Parliamentary Standing Committees the indispensable workshop of careful legislation.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_law_1",
                        chapterLabel = "CHAPTER I · TWO TRACKS OF LEGISLATION",
                        heading = "Ordinary Bills vs. Money Bills (Article 110)",
                        dateStamp = "Articles 107 – 110",
                        narrative = "Not all bills travel the same road through Sansad Bhavan. An Ordinary Bill may start in either the Lok Sabha or the Rajya Sabha, and both Houses hold equal power to amend or reject it. Money Bills—narrowly defined in Article 110 as bills containing ONLY taxation, Union borrowing, or Consolidated Fund spending—follow a strict fast track. Because taxation belongs to directly elected representatives, a Money Bill starts solely in the Lok Sabha, and the Rajya Sabha can only suggest non-binding recommendations within 14 days before it is deemed passed.",
                        primarySourceQuote = "If any question arises whether a Bill is a Money Bill or not, the decision of the Speaker of the House of the People thereon shall be final.",
                        primarySourceAuthor = "Article 110(3) · Constitution of India (1950)",
                        globalContextNote = "India borrowed the 14-day upper-house limit on Money Bills from Britain's Parliament Act of 1911, which barred the unelected House of Lords from blocking elected Commons budgets.",
                        proScholarNote = "Because the Speaker's Money Bill certificate bypasses Rajya Sabha vetoes, controversies over certifying non-tax laws (such as Aadhaar and Tribunal reforms) led a 5-judge bench in Rojer Mathew (2019) to refer the scope of judicial review over Article 110(3) to a 7-judge bench.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Every bill involving government spending automatically counts as a Money Bill.",
                            "Article 110 uses the strict word 'ONLY'—bills mixing spending with broader regulatory clauses are Financial Bills (Art. 117) that still require full Rajya Sabha approval."
                        ),
                        plainEnglishTakeaway = "Ordinary Bills need both Houses to agree; Money Bills let the directly elected Lok Sabha prevail on taxes and spending after 14 days."
                    ),
                    StoryCard(
                        id = "pol_c_law_2",
                        chapterLabel = "CHAPTER II · BREAKING BICAMERAL DEADLOCKS",
                        heading = "Joint Sittings Under Article 108",
                        dateStamp = "1961 · 1978 · 2002",
                        narrative = "What happens when the Lok Sabha passes a major Ordinary Bill, yet the Rajya Sabha rejects it, insists on unacceptable changes, or stalls for over six months? Rather than freezing governance indefinitely, Article 108 lets the President summon a rare Joint Sitting of both Houses presided over by the Lok Sabha Speaker. Because the Lok Sabha has more than twice as many members as the Rajya Sabha, joint votes naturally favor the lower house—yet Indian history has used Article 108 only three times: the Dowry Prohibition Bill (1961), Banking Service Commission Bill (1978), and POTA (2002).",
                        globalContextNote = "Whereas the US Senate and House must negotiate compromises through Conference Committees with zero joint floor vote, Australia's Section 57 and India's Article 108 create a constitutional pressure valve for deadlocks.",
                        proScholarNote = "Crucially, Article 108 CANNOT be summoned for Constitutional Amendment Bills (Article 368 requires independent special majorities in EACH House) or Money Bills (where Lok Sabha already holds finality).",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "Joint Sittings are a rare deadlock breaker for Ordinary Bills—never allowed for Constitutional Amendments."
                    ),
                    StoryCard(
                        id = "pol_c_law_3",
                        chapterLabel = "CHAPTER III · MINI-PARLIAMENTS BEHIND CLOSED DOORS",
                        heading = "Why Standing Committees Are the Unseen Engine",
                        dateStamp = "1993 DRSC Reform · Present",
                        narrative = "On televised floor debates, partisan grandstanding often crowds out line-by-line legal review. That is why India expanded its system of 24 Department-Related Parliamentary Standing Committees (DRSCs) in 1993, alongside ad-hoc Select and Joint Parliamentary Committees. Meeting away from TV cameras without strict party whips, MPs across rival parties summon domain experts, citizens' groups, and civil servants to dissect bills clause by clause. When governments bypass committees and rush bills straight to a voice vote, technical flaws routinely end up in court.",
                        primarySourceQuote = "The Committees are mini-Parliaments where partisanship recedes and informed, constructive scrutiny of policy and legislation takes center stage.",
                        primarySourceAuthor = "PRS Legislative Research · Parliamentary Committee Synthesis",
                        globalContextNote = "In the UK and Germany, virtually all major government bills automatically go through committee scrutiny; in India, referral remains discretionary—making committee referral rates a key barometer of legislative health.",
                        proScholarNote = "Financial Committees—especially the Public Accounts Committee (PAC, traditionally chaired by an Opposition MP since 1967) examining CAG audit reports—anchor ex-post fiscal accountability alongside legislative DRSCs.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Parliamentary Committees are the quiet, bipartisan workshops where experts and MPs fix flawed laws before they hit citizens."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_law_1",
                        prompt = "Order the three historic milestones in Indian parliamentary lawmaking and deadlock resolution.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_law_o1", "First-ever Article 108 Joint Sitting passes the Dowry Prohibition Act", "1961"),
                            ChronologyEventItem("pol_law_o2", "Parliament institutionalizes Department-Related Standing Committees (DRSCs)", "1993"),
                            ChronologyEventItem("pol_law_o3", "Rojer Mathew refers Money Bill certification scrutiny to a 7-judge bench", "2019")
                        ),
                        historianExplanation = "Indian legislative craft evolved through rare deadlock tools, structured standing committees, and modern judicial review of Money Bill procedure."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_law_2",
                        prompt = "Match each parliamentary procedure with its exact constitutional rule.",
                        pairs = listOf(
                            ConceptPair("pol_law_m1", "Money Bill (Art. 110)", "Introduced only in Lok Sabha; Rajya Sabha has 14 days to recommend changes"),
                            ConceptPair("pol_law_m2", "Joint Sitting (Art. 108)", "Resolves Ordinary Bill deadlocks; strictly barred for Art. 368 Amendments"),
                            ConceptPair("pol_law_m3", "Standing Committees (DRSCs)", "Cross-party, closed-door panels that gather expert testimony and dissect bills")
                        ),
                        historianExplanation = "Understanding which track a bill takes reveals exactly how much scrutiny and upper-house checking it undergoes."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_law_3",
                        prompt = "Why does constitutional scholarship view overbroad certification of laws as 'Money Bills' under Article 110(3) as a threat to India's bicameral design?",
                        excerpt = "Article 110 restricts Money Bills to provisions dealing 'only' with specified taxation and Consolidated Fund matters—because certifying a bill removes the Rajya Sabha's power to amend or reject it.",
                        options = listOf(
                            "Because certifying a bill as a Money Bill allows the Rajya Sabha to overrule the Lok Sabha unilaterally",
                            "Because stretching Article 110 to cover non-fiscal policy laws bypasses the Rajya Sabha's constitutional check as the Council of States",
                            "Because Money Bills are automatically sent to a Joint Sitting presided over by the Vice President",
                            "Because the Speaker must obtain unanimous approval from all 28 state Chief Ministers before certifying a Money Bill"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Mislabeling substantive non-tax statutes as Money Bills sidelines the Rajya Sabha—weakening both bicameral review and federal representation.",
                        distractorNudges = mapOf(
                            0 to "The effect is the exact opposite: Money Bill status sharply restricts the Rajya Sabha to 14 days of non-binding suggestions.",
                            2 to "Article 108 Joint Sittings are never called for Money Bills, and Joint Sittings are presided over by the Lok Sabha Speaker, not the Vice President.",
                            3 to "Under Article 110(3), certification rests solely with the Lok Sabha Speaker—not state Chief Ministers."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Vital Stats: Functioning of Parliamentary Committees", "PRS Legislative Research", "Empirical tracking of bill referrals, committee composition, and legislative quality across Lok Sabhas."),
                    HistorianSource("Practice and Procedure of Parliament", "M. N. Kaul & S. L. Shakdher", "Definitive reference treatise on Money Bills, Joint Sittings, and Indian legislative rules.")
                )
            ),

            // ── LESSON 12 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m3_antidefection_paradox",
                eraId = "pol_mod3",
                orderInEra = 4,
                title = "The Anti-Defection Paradox (Tenth Schedule)",
                subtitle = "1967 floor-crossing to the 52nd Amendment (1985), party whip dominance, mergers, and Kihoto Hollohan (1992)",
                region = "Constituent Assembly & Parliament",
                dateLabel = "1967 – 1992 · Tenth Schedule",
                readMinutes = 7,
                xpReward = 150,
                hookQuestion = "Can an Indian MP vote against their own party's bill because it harms the voters who elected them? Under the Tenth Schedule, doing so can cost them their seat overnight.",
                overviewSummary = "Born to halt the 1967 'Aaya Ram Gaya Ram' era of bribed floor-crossing, the 52nd Amendment's Tenth Schedule (1985) stabilized governments—yet created a stark paradox by letting party whips silence independent MP conscience, while Kihoto Hollohan (1992) opened partisan Speaker rulings to judicial review.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_def_1",
                        chapterLabel = "CHAPTER I · AAYA RAM GAYA RAM",
                        heading = "Why India Enacted the Tenth Schedule in 1985",
                        dateStamp = "1967 – 1985 · 52nd Amendment",
                        narrative = "After the 1967 state elections ended single-party dominance across northern India, legislatures descended into horse-trading chaos. In Haryana, MLA Gaya Lal famously switched political parties three times within a single day—coining the enduring phrase 'Aaya Ram, Gaya Ram.' Between 1967 and 1971 alone, over 1,900 defections toppled dozens of state cabinets. To stop lawmakers from auctioning off voter mandates for ministerial posts, Parliament passed the 52nd Constitutional Amendment in 1985, inserting the Tenth Schedule to disqualify legislators who defect or disobey party whips.",
                        primarySourceQuote = "The evil of political defections has been a matter of national concern. If it is not combated, it is likely to undermine the very foundations of our democracy.",
                        primarySourceAuthor = "Statement of Objects and Reasons · 52nd Constitutional Amendment Act (1985)",
                        globalContextNote = "Most mature parliamentary democracies—like the UK, Canada, and Australia—impose NO constitutional disqualification for defying a party whip; rebels may lose party membership, yet retain their elected seat.",
                        proScholarNote = "Originally the Tenth Schedule exempted a 'split' by one-third of a legislative party, which perversely encouraged wholesale group defections—prompting the 91st Amendment (2003) to delete the split loophole and retain only a two-thirds 'merger' exception.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "The Anti-Defection Law only stops MPs from secretly switching parties to topple a government.",
                            "Paragraph 2(1)(b) disqualifies an MP for defying a party whip on ANY House vote—even an ordinary bill affecting their own constituency—reducing MPs from representatives to party delegates."
                        ),
                        plainEnglishTakeaway = "The Tenth Schedule tried to stop bribed party-hopping, but ended up handing party bosses total control over how MPs vote."
                    ),
                    StoryCard(
                        id = "pol_c_def_2",
                        chapterLabel = "CHAPTER II · THE WHIP PARADOX",
                        heading = "How Stability Silenced Independent Judgment",
                        dateStamp = "Tenth Schedule · Para 2 & 4",
                        narrative = "Constitutional researchers at PRS Legislative Research point out an unintended consequence at the heart of the Tenth Schedule. Because defying a three-line party whip on any bill triggers automatic loss of one's seat, MPs lose all incentive to study bills deeply or negotiate amendments for their constituents—only party leadership's numbers matter. Ironically, while lone dissenters face instant disqualification, Paragraph 4 still permits a two-thirds bloc of legislators to 'merge' into a rival party—prompting critics to quip that retail defection is banned while wholesale defection survives.",
                        globalContextNote = "When British MPs rebelled against their own Prime Ministers during Brexit votes, they kept their seats and forced compromises—an internal parliamentary check virtually impossible under India's Tenth Schedule.",
                        proScholarNote = "Both the Dinesh Goswami Committee (1990) and Law Commission Report No. 170 (1999) recommended limiting anti-defection disqualification strictly to Confidence Motions, No-Confidence Motions, and Money Bills so ordinary legislation regains free debate.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "By punishing dissent on everyday bills, party whips weakened Parliament's ability to check the executive from within."
                    ),
                    StoryCard(
                        id = "pol_c_def_3",
                        chapterLabel = "CHAPTER III · WHO JUDGES THE DEFECTOR?",
                        heading = "Kihoto Hollohan (1992) and the Speaker's Neutrality",
                        dateStamp = "18 Feb 1992 · Supreme Court",
                        narrative = "The 52nd Amendment entrusted disqualification trials to the House Speaker—and Paragraph 7 originally tried to bar all courts from reviewing the Speaker's verdict! In Kihoto Hollohan v. Zachillhu (1992), a 5-judge Constitution Bench upheld the Tenth Schedule as a valid curb on unprincipled defections, yet struck down Paragraph 7 as unconstitutional. Ruling that a Speaker deciding defection petitions acts as a judicial 'tribunal,' the Court opened final rulings to High Court and Supreme Court review for perversity, mala fides, or violation of natural justice.",
                        primarySourceQuote = "The Speaker while exercising powers under the Tenth Schedule functions as a Tribunal, and his decision is subject to judicial review on grounds of jurisdictional error or mala fides.",
                        primarySourceAuthor = "Supreme Court of India · Kihoto Hollohan v. Zachillhu (1992)",
                        globalContextNote = "In Britain, the House of Commons Speaker permanently resigns from their political party upon election to guarantee strict impartiality; in India, Speakers usually remain party members, fueling chronic bias disputes.",
                        proScholarNote = "Because Speakers sometimes sat on disqualification petitions for years to protect ruling coalitions, the Supreme Court in Keisham Meghachandra Singh (2020) urged Speakers to decide within 3 months and recommended transferring adjudication to an independent permanent tribunal.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Kihoto Hollohan kept the Tenth Schedule alive but stopped Speakers from acting beyond the reach of courts."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_def_1",
                        prompt = "Trace the constitutional evolution of India's anti-defection framework in order.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_def_o1", "52nd Amendment introduces the Tenth Schedule to curb floor-crossing", "1985"),
                            ChronologyEventItem("pol_def_o2", "Kihoto Hollohan strikes down Paragraph 7 and brings Speakers under judicial review", "1992"),
                            ChronologyEventItem("pol_def_o3", "91st Amendment deletes the 1/3rd 'split' exception, leaving only 2/3rd mergers", "2003")
                        ),
                        historianExplanation = "Parliament and the Supreme Court repeatedly patched loopholes in the Tenth Schedule as political actors adapted to its rules."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_def_2",
                        prompt = "Match each Tenth Schedule mechanism with its real-world political effect.",
                        pairs = listOf(
                            ConceptPair("pol_def_m1", "Paragraph 2(1)(b) Whip Rule", "Disqualifies an MP for voting against party direction even on ordinary bills"),
                            ConceptPair("pol_def_m2", "Paragraph 4 Merger Rule", "Protects defections if at least two-thirds of a legislative party agrees to merge"),
                            ConceptPair("pol_def_m3", "Kihoto Hollohan (1992)", "Classifies the Speaker as a reviewable tribunal and invalidates judicial ouster")
                        ),
                        historianExplanation = "These three pillars explain both why the law curbed lone floor-crossers and why it remains fiercely debated."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_def_3",
                        prompt = "What core institutional flaw does the Dinesh Goswami Committee (1990) and PRS Legislative Research critique identify in India's Tenth Schedule?",
                        excerpt = "By extending disqualification to every single legislative vote rather than only votes that determine government survival, the Tenth Schedule breaks the accountability link between an MP and their voters.",
                        options = listOf(
                            "It makes it legally impossible for any opposition party to contest parliamentary elections",
                            "It forces MPs to obey party leadership even on routine bills, discouraging independent research, constituency advocacy, and bipartisan compromise",
                            "It requires the Supreme Court to pre-approve every speech an MP delivers during Question Hour",
                            "It automatically dissolves the Lok Sabha whenever a single independent MP joins a political party"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Universal whip enforcement prioritizes party discipline over deliberative representation on ordinary policy bills.",
                        distractorNudges = mapOf(
                            0 to "The Tenth Schedule governs elected legislators inside the House—it places no ban on parties contesting elections.",
                            2 to "Article 105 protects parliamentary speech inside the House; courts review Speaker disqualification orders only after a decision.",
                            3 to "An independent MP who joins a party faces individual disqualification under the Tenth Schedule, not dissolution of the entire House."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Anti-Defection Law: Intent and Impact", "Chakshu Roy (PRS Legislative Research)", "Crisp policy critique examining how Tenth Schedule whips reshaped legislative deliberation."),
                    HistorianSource("Report No. 170: Reform of the Electoral Laws", "Law Commission of India (1999)", "Authoritative legal blueprint recommending limiting anti-defection to confidence and money votes.")
                )
            )
        )
    )

    val module4 = HistoricalEra(
        id = "pol_mod4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "Courts & The Basic Structure Doctrine",
        subtitle = "Judicial review, the 22-year Kesavananda battle, Emergency recovery, and the Collegium vs. NJAC debate",
        dateRange = "Articles 124 – 147 & 368",
        bannerResId = null,
        artifactName = "13-Judge Kesavananda Bharati Judgment Folio",
        artifactOrigin = "Supreme Court of India · 24 Apr 1973",
        artifactDescription = "The historic 703-page constitutional verdict delivered by thirteen justices—establishing that while Parliament may amend the Constitution, it can never destroy its Basic Structure.",
        lessons = listOf(
            // ── LESSON 13 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m4_judicial_review",
                eraId = "pol_mod4",
                orderInEra = 1,
                title = "Guardians of the Constitution",
                subtitle = "Integrated single judiciary, Article 13 judicial review, High Court writ reach (Art. 226 vs. 32), and jurisdictions",
                region = "Supreme Court & Writs",
                dateLabel = "1950 – Present · Art. 124–147",
                readMinutes = 6,
                xpReward = 140,
                hookQuestion = "In the United States, federal courts and state courts run on two separate tracks—why did India instead build one single judicial pyramid topped by a Supreme Court with global clout?",
                overviewSummary = "India's framers engineered a single, integrated judicial hierarchy enforcing both Union and state laws, anchored by Article 13 judicial review, wider High Court writ jurisdiction under Article 226, and the Supreme Court's original, appellate, and advisory powers.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_jud_1",
                        chapterLabel = "CHAPTER I · ONE UNIFIED PYRAMID",
                        heading = "Why India Built an Integrated Single Judiciary",
                        dateStamp = "28 Jan 1950 · Art. 124 & 214",
                        narrative = "Even though India has a federal division of legislative powers between New Delhi and 28 states, it rejected America's dual court system. Instead, the framers built one single, unified judicial pyramid: District and Subordinate Courts at the base, State High Courts in the middle, and the Supreme Court of India at the apex. Every level enforces BOTH central statutes and state laws—eliminating jurisdictional confusion while ensuring uniform interpretation of Fundamental Rights from Srinagar to Thiruvananthapuram.",
                        primarySourceQuote = "The Indian Federation, though a Dual Polity, has no Dual Judiciary at all. The High Courts and the Supreme Court form one single integrated Judiciary.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. VII (4 Nov 1948)",
                        globalContextNote = "Whereas the US Supreme Court generally cannot overturn a state supreme court's reading of state law, India's Supreme Court under Article 136 (Special Leave Petition) can review virtually any court or tribunal judgment nationwide.",
                        proScholarNote = "Article 141 makes law declared by the Supreme Court binding on all courts within India's territory, while Article 142 empowers the Court to pass any order necessary for doing 'complete justice' in a pending cause.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "High Courts are inferior administrative branches under the Supreme Court's control.",
                            "High Courts are independent constitutional courts—and under Article 226 they actually wield BROADER writ jurisdiction than the Supreme Court does under Article 32."
                        ),
                        plainEnglishTakeaway = "One unified court ladder enforces both central and state laws, keeping rights consistent across the entire republic."
                    ),
                    StoryCard(
                        id = "pol_c_jud_2",
                        chapterLabel = "CHAPTER II · THE CONSTITUTIONAL SHIELD",
                        heading = "Article 13 Judicial Review and Art. 226 vs. Art. 32",
                        dateStamp = "Articles 13, 32 & 226",
                        narrative = "Judicial review is the power that turns a written constitution from polite advice into binding higher law. Unlike America—where Chief Justice John Marshall had to infer judicial review in Marbury v. Madison (1803)—India wrote it directly into Article 13: any law inconsistent with Fundamental Rights is void to that extent. Citizens can challenge unlawful state action either directly in the Supreme Court under Article 32 (strictly for Fundamental Rights) or in a High Court under Article 226—which protects BOTH Fundamental Rights AND ordinary statutory rights.",
                        primarySourceQuote = "The power of judicial review over legislative action vested in the High Courts under Article 226 and in this Court under Article 32 is an integral and essential feature of the Constitution, constituting part of its basic structure.",
                        primarySourceAuthor = "7-Judge Bench · L. Chandra Kumar v. Union of India (1997)",
                        globalContextNote = "Britain historically practiced Parliamentary Sovereignty with zero power to strike down Acts of Parliament; Germany's Federal Constitutional Court and India's constitutional courts instead enforce higher-law review.",
                        proScholarNote = "Because Article 32 is itself a Fundamental Right, the Supreme Court cannot refuse an admitted Art. 32 violation on purely discretionary grounds—whereas High Court relief under Article 226 is broader in scope yet discretionary when alternative remedies exist.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Article 13 voids unconstitutional laws, and High Courts under Article 226 actually cover even more legal disputes than the Supreme Court under Article 32."
                    ),
                    StoryCard(
                        id = "pol_c_jud_3",
                        chapterLabel = "CHAPTER III · FEDERAL UMPIRE & FINAL COURT",
                        heading = "Original, Appellate, and Advisory Jurisdictions",
                        dateStamp = "Articles 131 – 143",
                        narrative = "India's Supreme Court wears three distinct constitutional hats. Under Article 131 (Original Jurisdiction), it acts as the exclusive federal umpire resolving legal disputes directly between the Union and one or more states, or between states themselves. Under Articles 132–136 (Appellate & Special Leave Jurisdiction), it serves as the final court of appeal across constitutional, civil, and criminal cases. Finally, under Article 143 (Advisory Jurisdiction), the President may refer thorny public-law questions—like the 1960 Berubari border dispute—for authoritative judicial opinion.",
                        globalContextNote = "The US Supreme Court strictly refuses to issue 'advisory opinions' under its Article III 'case or controversy' rule; India adopted Article 143 advisory references from Canada's Supreme Court and Section 213 of the 1935 Act.",
                        proScholarNote = "Under Article 143(1) (public-importance questions), the Supreme Court MAY decline to give an opinion; under Article 143(2) (pre-Constitution treaty disputes), it MUST tender its opinion—though in both cases the advice is persuasive, not strictly binding.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "The Supreme Court simultaneously settles federal state-vs-center fights, hears final appeals, and advises the President on complex constitutional puzzles."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_jud_1",
                        prompt = "Order these foundational milestones in Indian judicial review and constitutional court authority.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_jud_o1", "Supreme Court of India inaugurated with Art. 13, 32, and 131 powers", "Jan 1950"),
                            ChronologyEventItem("pol_jud_o2", "President invokes Art. 143 Advisory Jurisdiction in In Re Berubari Union", "Mar 1960"),
                            ChronologyEventItem("pol_jud_o3", "L. Chandra Kumar locks Art. 32 and Art. 226 judicial review into Basic Structure", "Mar 1997")
                        ),
                        historianExplanation = "From its 1950 inauguration through 1997, India's integrated judiciary cemented judicial review as an unamendable constitutional anchor."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_jud_2",
                        prompt = "Match each Supreme Court or High Court Article with its exact constitutional domain.",
                        pairs = listOf(
                            ConceptPair("pol_jud_m1", "Article 131", "Exclusive Original Jurisdiction over federal Union–State and inter-state legal disputes"),
                            ConceptPair("pol_jud_m2", "Article 226", "High Court writ power covering both Fundamental Rights and ordinary legal rights"),
                            ConceptPair("pol_jud_m3", "Article 143", "Presidential power to seek the Supreme Court's Advisory Opinion on public law")
                        ),
                        historianExplanation = "Each jurisdiction equips India's constitutional courts to safeguard federalism, legality, and individual rights simultaneously."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_jud_3",
                        prompt = "Why is a High Court's writ power under Article 226 considered wider in subject-matter scope than the Supreme Court's writ power under Article 32?",
                        excerpt = "Article 32 empowers the Supreme Court to issue writs for the enforcement of any of the rights conferred by Part III, whereas Article 226 empowers High Courts to issue writs for Part III rights 'and for any other purpose.'",
                        options = listOf(
                            "Because High Courts can issue writs only after the Supreme Court rejects a petition first",
                            "Because High Courts can issue writs to enforce both Part III Fundamental Rights and ordinary statutory or legal rights ('any other purpose')",
                            "Because High Courts possess sole authority to amend the Seventh Schedule without parliamentary votes",
                            "Because Article 32 excludes the writs of Habeas Corpus and Certiorari from Supreme Court jurisdiction"
                        ),
                        correctIndex = 1,
                        historianExplanation = "The words 'and for any other purpose' in Article 226 let High Courts remedy ordinary statutory and administrative violations in addition to Fundamental Rights breaches.",
                        distractorNudges = mapOf(
                            0 to "Citizens can approach a High Court directly under Article 226—or go directly to the Supreme Court under Article 32 for Fundamental Rights.",
                            2 to "Amending the Seventh Schedule belongs exclusively to Parliament (plus half the states) under Article 368, never to courts.",
                            3 to "Article 32(2) explicitly empowers the Supreme Court to issue all five classic prerogative writs, including Habeas Corpus and Certiorari."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Supreme Court of India: Beginnings", "George H. Gadbois Jr.", "Landmark institutional history of India's early Supreme Court bench and judicial independence."),
                    HistorianSource("Introduction to the Constitution of India", "Durga Das Basu", "Standard doctrinal guide to Articles 13, 124–147, and 226.")
                )
            ),

            // ── LESSON 14 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m4_basic_structure_battle",
                eraId = "pol_mod4",
                orderInEra = 2,
                title = "The Battle for the Basic Structure",
                subtitle = "Shankari Prasad (1951) to Golaknath (1967), 24th/25th Amendments, and the 7–6 Kesavananda Bharati (1973) verdict",
                region = "Fundamental Rights & Courts",
                dateLabel = "1951 – 1973 · Art. 13 vs. 368",
                readMinutes = 7,
                xpReward = 155,
                hookQuestion = "If a party wins a two-thirds supermajority in Parliament, could it legally amend the Constitution to cancel future elections forever? For 22 dramatic years, nobody knew the final answer.",
                overviewSummary = "Between 1951 and 1973, Parliament and the Supreme Court collided over whether Article 368 amendments could erase Fundamental Rights—swinging from Shankari Prasad (1951) to Golaknath (1967) before 13 judges in Kesavananda Bharati (1973) forged the Basic Structure Doctrine by a razor-thin 7–6 majority.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_bsd_1",
                        chapterLabel = "CHAPTER I · THE 22-YEAR COLLISION",
                        heading = "Shankari Prasad (1951) to Golaknath (1967)",
                        dateStamp = "1951 · 1965 · 1967",
                        narrative = "The clash began over land reform and property rights in 1951. Does the word 'law' in Article 13(2)—which voids laws infringing Fundamental Rights—include a constitutional amendment passed under Article 368? In Shankari Prasad (1951) and Sajjan Singh (1965), the Supreme Court said NO, giving Parliament unlimited amending power. Then in 1967, an 11-judge bench in I. C. Golaknath v. State of Punjab flipped the rule by 6–5: Fundamental Rights hold a 'transcendental position,' so Parliament could NEVER abridge ANY Fundamental Right—not even by constitutional amendment!",
                        globalContextNote = "Post-war West Germany explicitly wrote an 'eternity clause' (Article 79(3)) into its 1949 Basic Law banning amendments that abolish federalism or human dignity; India's text had no explicit eternity clause, forcing judges to debate implied limits.",
                        proScholarNote = "German scholar Dietrich Conrad delivered a pivotal 1965 lecture at Banaras Hindu University warning how Hitler used Weimar's amendment clause legally to end democracy—an argument senior advocate Nani Palkhivala later cited decisively in Kesavananda Bharati.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Kesavananda Bharati forbade Parliament from ever amending Fundamental Rights.",
                            "Kesavananda actually OVERRULED Golaknath's total freeze—allowing Parliament to amend ANY Article, including Part III, provided it does not destroy the Constitution's Basic Structure."
                        ),
                        plainEnglishTakeaway = "Golaknath froze Fundamental Rights completely; Parliament pushed back hard, setting up the biggest courtroom showdown in Indian history."
                    ),
                    StoryCard(
                        id = "pol_c_bsd_2",
                        chapterLabel = "CHAPTER II · PARLIAMENT STRIKES BACK",
                        heading = "The 24th and 25th Amendments (1971)",
                        dateStamp = "1971 · Constitutional Showdown",
                        narrative = "Alarmed that Golaknath had frozen land redistribution, bank nationalization, and abolition of princely privy purses, Indira Gandhi won a sweeping 1971 mandate and answered with two muscular constitutional amendments. The 24th Amendment rewrote both Articles 13 and 368 to declare explicitly that Parliament held unrestricted 'constituent power' to amend any provision—and made Presidential assent mandatory. The 25th Amendment inserted Article 31C, shielding certain economic-redistribution laws even from judicial review. When Kerala mutt head Swami Kesavananda Bharati challenged land reform laws, the fate of India's constitutional design reached a record 13-judge bench.",
                        primarySourceQuote = "Parliament has the power to amend any part of the Constitution, but the word 'amend' does not include the power to abrogate or destroy the basic structure or framework of the Constitution.",
                        primarySourceAuthor = "Chief Justice S. M. Sikri · Kesavananda Bharati v. State of Kerala (24 Apr 1973)",
                        globalContextNote = "Argued for 68 grueling court days across five months, Kesavananda Bharati remains one of the most cited constitutional judgments on Earth—adopted by courts in Bangladesh, Kenya, Belize, Taiwan, and Malaysia.",
                        proScholarNote = "The 7–6 balance hinged on Justice H. R. Khanna's pivotal opinion: he rejected Golaknath's absolute property-rights block (siding with Parliament on amending Part III) yet agreed with Chief Justice Sikri's six judges that Article 368 cannot destroy the Basic Structure.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "After Parliament claimed unlimited amending power in 1971, thirteen justices met for 68 days to decide if any core rules are untouchable."
                    ),
                    StoryCard(
                        id = "pol_c_bsd_3",
                        chapterLabel = "CHAPTER III · THE 7–6 FIREWALL",
                        heading = "What Belongs to the Basic Structure?",
                        dateStamp = "24 Apr 1973 · Living Doctrine",
                        narrative = "On April 24, 1973, by a razor-thin 7–6 majority, the Supreme Court crafted a masterstroke of constitutional compromise. Parliament COULD amend every single Article—including Fundamental Rights—so democracy never stagnates. Yet the power to 'amend' is never the power to 'destroy.' Deliberately leaving the list open-ended to grow case by case, the Court has since locked core pillars into Basic Structure: constitutional supremacy, free and fair elections, secularism, federalism, judicial review, separation of powers, and the harmony of Rights and Directive Principles.",
                        primarySourceQuote = "The power of amendment under Article 368 does not include the power to alter the basic structure or framework of the Constitution so as to change its identity.",
                        primarySourceAuthor = "Justice H. R. Khanna · Kesavananda Bharati v. State of Kerala (1973)",
                        globalContextNote = "Unlike the US Supreme Court—which has never formally adopted an 'unconstitutional constitutional amendment' doctrine—India's Basic Structure Doctrine became the global archetype of militant constitutionalism.",
                        proScholarNote = "The day after the verdict, the government broke seniority convention by superseding three Kesavananda majority judges (Shelat, Hegde, and Grover) to appoint Justice A. N. Ray as Chief Justice—marking the sharpest executive–judiciary rupture before the Emergency.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Parliament can remodel rooms inside India's constitutional house, but Kesavananda Bharati forbids knocking down the load-bearing walls."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_bsd_1",
                        prompt = "Place the four turning points of the Basic Structure battle in strict chronological order.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_bsd_o1", "Shankari Prasad upholds unlimited parliamentary amending power under Art. 368", "1951"),
                            ChronologyEventItem("pol_bsd_o2", "Golaknath (6–5) bars Parliament from abridging any Fundamental Right", "1967"),
                            ChronologyEventItem("pol_bsd_o3", "24th & 25th Amendments assert unrestricted constituent amending power", "1971"),
                            ChronologyEventItem("pol_bsd_o4", "13-judge Kesavananda Bharati bench establishes Basic Structure by 7–6", "1973")
                        ),
                        historianExplanation = "Over 22 years, judicial and parliamentary action oscillated from unlimited amendment to complete freeze before settling on the Basic Structure equilibrium."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_bsd_2",
                        prompt = "Match each milestone in the Article 368 battle with its exact legal holding.",
                        pairs = listOf(
                            ConceptPair("pol_bsd_m1", "Golaknath (1967)", "Ruled Fundamental Rights 'transcendental' and beyond any Art. 368 abridgment"),
                            ConceptPair("pol_bsd_m2", "24th Amendment (1971)", "Excluded Art. 368 amendments from Art. 13 and made Presidential assent mandatory"),
                            ConceptPair("pol_bsd_m3", "Kesavananda Bharati (1973)", "Allowed amending Part III while barring destruction of constitutional identity")
                        ),
                        historianExplanation = "Distinguishing Golaknath's total ban from Kesavananda's flexible Basic Structure test is essential constitutional fluency."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_bsd_3",
                        prompt = "How did Justice H. R. Khanna's decisive swing opinion in Kesavananda Bharati (1973) resolve the deadlock between Golaknath and the 24th Amendment?",
                        excerpt = "Amendment of the Constitution necessarily contemplates that the Constitution has not been abrogated but only changes have been made in it... The old Constitution must survive without loss of its identity.",
                        options = listOf(
                            "He upheld Golaknath completely, declaring that not a single word in Part III can ever be modified by Parliament",
                            "He upheld Parliament's right to amend every Article including property rights, while ruling that Article 368 cannot destroy the Constitution's Basic Structure",
                            "He struck down the entire Article 368, transferring all future constitutional amendments exclusively to the Supreme Court",
                            "He ruled that Parliament holds unlimited constituent power to abolish democracy and secularism if passed by a two-thirds vote"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Justice Khanna's synthesis overruled Golaknath's rigid freeze while anchoring the 7–6 majority that Parliament cannot dismantle core constitutional identity.",
                        distractorNudges = mapOf(
                            0 to "Khanna explicitly disagreed with Golaknath's freeze on property and Fundamental Rights—giving Parliament room to enact socio-economic reforms.",
                            2 to "Parliament retains sole authority to amend the Constitution under Article 368; courts only review whether an amendment destroys Basic Structure.",
                            3 to "That was the losing minority view argued by the Union government; Khanna decisively rejected unlimited power to destroy the charter's identity."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Basic Structure Constitutionalism: Revisiting Kesavananda Bharati", "Sanjay S. Jain & Sathya Narayan (Eds.)", "Deep scholarly examination of the 13-judge opinions and global impact of Basic Structure."),
                    HistorianSource("Working a Democratic Constitution", "Granville Austin", "Definitive political-constitutional narrative of the 1967–1973 showdown and judicial supersession.")
                )
            ),

            // ── LESSON 15 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m4_emergency_recovery",
                eraId = "pol_mod4",
                orderInEra = 3,
                title = "The Emergency & Constitutional Recovery",
                subtitle = "1975–77 Emergency, Justice H. R. Khanna's ADM Jabalpur dissent, 42nd vs. 44th Amendments, and Minerva Mills",
                region = "Fundamental Rights & Courts",
                dateLabel = "1975 – 1980 · Art. 352 & 359",
                readMinutes = 7,
                xpReward = 155,
                hookQuestion = "In April 1976, the Attorney General told the Supreme Court that during an Emergency, a police officer could shoot a citizen dead without any court remedy—and four of five judges agreed. How did India's Constitution recover?",
                overviewSummary = "The 1975–77 Internal Emergency stress-tested every safeguard: ADM Jabalpur (1976) suspended Habeas Corpus over Justice H. R. Khanna's immortal lone dissent, and the 42nd Amendment centralized power—triggering a historic constitutional comeback via the 44th Amendment (1978) and Minerva Mills (1980).",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_emg_1",
                        chapterLabel = "CHAPTER I · THE DARKEST HOUR",
                        heading = "ADM Jabalpur (1976) and Justice Khanna's Lone Dissent",
                        dateStamp = "28 Apr 1976 · Habeas Corpus Case",
                        narrative = "On June 25, 1975, following an Allahabad High Court verdict unseating Prime Minister Indira Gandhi, President Fakhruddin Ali Ahmed proclaimed an Internal Emergency under Article 352—jailing over 100,000 opposition leaders, journalists, and citizens without trial under MISA. When nine courageous High Courts insisted detainees could still challenge illegal detention, a 5-judge Supreme Court bench overruled them 4–1 in ADM Jabalpur v. Shivkant Shukla (1976), claiming Article 21 was the sole source of life and liberty and stood suspended. Only Justice H. R. Khanna dissented—knowing it would cost him the Chief Justiceship.",
                        primarySourceQuote = "A dissent in a court of last resort is an appeal to the brooding spirit of the law, to the intelligence of a future day, when a later decision may possibly correct the error.",
                        primarySourceAuthor = "Justice H. R. Khanna (quoting Chief Justice Hughes) · ADM Jabalpur v. Shivkant Shukla (1976)",
                        globalContextNote = "Even during the Blitz of World War II, Britain's Lord Atkin delivered a famous lone dissent in Liversidge v. Anderson (1941) warning that 'amid the clash of arms, the laws are not silent'—a lineage Justice Khanna directly echoed.",
                        proScholarNote = "Justice Khanna argued that the sanctity of life and personal liberty pre-exists Article 21 as part of civilized Rule of Law; 41 years later, in K. S. Puttaswamy (2017), Justice D. Y. Chandrachud—son of one of the four majority judges—formally overruled ADM Jabalpur.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "During the 1975–77 Emergency, the entire Indian judiciary surrendered to the executive.",
                            "Nine State High Courts courageously issued Habeas Corpus relief before being overruled, and Justice H. R. Khanna's lone dissent became the moral cornerstone of post-1977 constitutional recovery."
                        ),
                        plainEnglishTakeaway = "When four Supreme Court judges surrendered Habeas Corpus in 1976, Justice Khanna's lone dissent kept India's constitutional conscience alive."
                    ),
                    StoryCard(
                        id = "pol_c_emg_2",
                        chapterLabel = "CHAPTER II · MINI-CONSTITUTION VS. RECOVERY",
                        heading = "The 42nd Amendment (1976) and 44th Amendment (1978)",
                        dateStamp = "1976 – 1978 · Constitutional Safeguards",
                        narrative = "During the Emergency, Parliament passed the sprawling 42nd Amendment—dubbed the 'Mini-Constitution'—which lengthened Lok Sabha terms to six years, curtailed High Court writ powers, and inserted Article 368(4)–(5) declaring that NO constitutional amendment could ever be questioned in any court. After voters dramatically ousted the Emergency government in March 1977, the new Parliament enacted the 44th Amendment (1978) to lock the doors against future abuse: 'internal disturbance' was replaced with strict 'armed rebellion,' written Cabinet advice became mandatory, and Articles 20 and 21 can NEVER be suspended even during a National Emergency.",
                        primarySourceQuote = "No Proclamation of Emergency shall be issued unless the decision of the Union Cabinet has been communicated to the President in writing.",
                        primarySourceAuthor = "Article 352(3) · Inserted by the 44th Constitutional Amendment Act (1978)",
                        globalContextNote = "India's 44th Amendment aligns with Article 4 of the UN International Covenant on Civil and Political Rights (ICCPR), which designates core life and fair-trial protections as strictly non-derogable even in national emergencies.",
                        proScholarNote = "The 44th Amendment also required Parliament to approve an Emergency proclamation within ONE month (down from two) by a special majority in BOTH Houses, renewable every six months—preventing an unchecked executive from ruling indefinitely by decree.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "The 44th Amendment learned directly from 1975: never again can Articles 20 and 21 be switched off or an Emergency declared on a single leader's phone call."
                    ),
                    StoryCard(
                        id = "pol_c_emg_3",
                        chapterLabel = "CHAPTER III · LOCKING THE DOORS FOREVER",
                        heading = "Minerva Mills (1980) Seals Limited Amending Power",
                        dateStamp = "31 Jul 1980 · Supreme Court",
                        narrative = "One dangerous piece of the 42nd Amendment still survived after 1978 because the opposition lacked a Rajya Sabha majority to repeal every clause: Articles 368(4) and 368(5), which claimed unlimited amending power with zero judicial review. In Minerva Mills v. Union of India (1980), a 5-judge Constitution Bench struck both clauses down unanimously. Writing with crystal clarity, Chief Justice Y. V. Chandrachud declared that Parliament cannot use a limited amending power to turn itself into an unlimited master—locking limited amending power, judicial review, and Part III–IV balance permanently into Basic Structure.",
                        globalContextNote = "Minerva Mills gave constitutional courts across the Commonwealth one of the sharpest formulations of democratic self-defense: a creature of the Constitution can never swallow its creator.",
                        proScholarNote = "Earlier in Indira Nehru Gandhi v. Raj Narain (1975), even DURING the Emergency, the Court had applied Kesavananda for the first time to strike down the 39th Amendment's Clause 4, which had tried to place the Prime Minister's election beyond all judicial review.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Minerva Mills closed the final Emergency loophole: Parliament can never amend away the limit on its own amending power."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_emg_1",
                        prompt = "Arrange the Emergency crisis and constitutional recovery milestones in sequence.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_emg_o1", "ADM Jabalpur (4–1) suspends Habeas Corpus over Justice H. R. Khanna's lone dissent", "Apr 1976"),
                            ChronologyEventItem("pol_emg_o2", "42nd Amendment inserts Art. 368(4)–(5) trying to bar judicial review of amendments", "Nov 1976"),
                            ChronologyEventItem("pol_emg_o3", "44th Amendment replaces 'internal disturbance' with 'armed rebellion' and shields Art. 20–21", "1978"),
                            ChronologyEventItem("pol_emg_o4", "Minerva Mills strikes down Art. 368(4)–(5) and cements limited amending power", "Jul 1980")
                        ),
                        historianExplanation = "Electoral backlash, the 44th Amendment, and Minerva Mills worked together to repair the constitutional damage of 1975–76."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_emg_2",
                        prompt = "Match each post-Emergency safeguard with the exact abuse it was engineered to prevent.",
                        pairs = listOf(
                            ConceptPair("pol_emg_m1", "Written Cabinet Advice (Art. 352)", "Prevents a Prime Minister from declaring Emergency without full Cabinet approval"),
                            ConceptPair("pol_emg_m2", "Non-Suspendable Art. 20 & 21", "Prevents any repeat of ADM Jabalpur's suspension of life and liberty writs"),
                            ConceptPair("pol_emg_m3", "Minerva Mills (1980)", "Prevents Parliament from using Art. 368 to abolish limits on its own amending power")
                        ),
                        historianExplanation = "Each reform directly plugged a specific vulnerability exposed between June 1975 and March 1977."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_emg_3",
                        prompt = "Why did Chief Justice Y. V. Chandrachud strike down Clauses (4) and (5) of Article 368 in Minerva Mills (1980)?",
                        excerpt = "Since the Constitution had conferred a limited amending power on the Parliament, the Parliament cannot under the exercise of that limited power enlarge that very power into an absolute power.",
                        options = listOf(
                            "Because the 44th Amendment had already banned Parliament from passing any constitutional amendments after 1978",
                            "Because a limited constitutional authority cannot use Article 368 to abolish its own limits and immunize amendments from Basic Structure judicial review",
                            "Because only the President of India has legal authority to amend Part III Fundamental Rights",
                            "Because the Supreme Court ruled that the 42nd Amendment was never signed by the Lok Sabha Speaker"
                        ),
                        correctIndex = 1,
                        historianExplanation = "A donee of limited power cannot transform that power into unlimited authority—making limited amending power itself part of the Basic Structure.",
                        distractorNudges = mapOf(
                            0 to "The 44th Amendment preserved Parliament's amending power under Article 368 while tightening Emergency safeguards.",
                            2 to "The President cannot amend the Constitution unilaterally; amendments require special parliamentary majorities under Article 368.",
                            3 to "The 42nd Amendment was validly enacted in form; Clauses (4) and (5) fell substantively for violating the Basic Structure Doctrine."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Neither Roses Nor Thorns", "Justice H. R. Khanna", "Moving memoir detailing the personal and constitutional stakes behind the 1976 ADM Jabalpur dissent."),
                    HistorianSource("Emergency Chronicles: Indira Gandhi and Democracy's Turning Point", "Gyan Prakash", "Authoritative historical account of the 1975–77 Emergency and democratic recovery.")
                )
            ),

            // ── LESSON 16 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "pol_m4_collegium_pil",
                eraId = "pol_mod4",
                orderInEra = 4,
                title = "Collegium, PIL & Judicial Activism",
                subtitle = "Postcard justice (S. P. Gupta & Hussainara Khatoon), the Three Judges Cases, and the NJAC (2015) debate",
                region = "Supreme Court & Writs",
                dateLabel = "1979 – 2015 · Art. 124 & PIL",
                readMinutes = 7,
                xpReward = 155,
                hookQuestion = "India's Supreme Court is the only major apex court in the world where senior judges effectively appoint their own successors—is the Collegium a vital shield for judicial independence, or an unaccountable closed club?",
                overviewSummary = "After 1977, the Supreme Court transformed its public legitimacy through Public Interest Litigation (PIL)—opening courts to the poor via postcards—while crafting the Collegium system across the Three Judges Cases and striking down the NJAC in 2015, fueling an enduring debate over independence versus democratic accountability.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_pil_1",
                        chapterLabel = "CHAPTER I · POSTCARD JUSTICE",
                        heading = "How PIL Broke Locus Standi Wide Open",
                        dateStamp = "1979 – 1981 · Epistolary Writs",
                        narrative = "Traditional courts enforce a strict rule called 'locus standi': only the person directly harmed may sue. Yet how could bonded laborers, undertrial prisoners, or illiterate villagers hire Supreme Court lawyers? Seeking democratic renewal after the Emergency, Justices P. N. Bhagwati and V. R. Krishna Iyer pioneered Public Interest Litigation (PIL). In Hussainara Khatoon (1979), a newspaper report freed 40,000 forgotten Bihar undertrials; in S. P. Gupta (1981), the Court formally opened 'epistolary jurisdiction,' letting any public-spirited citizen trigger an Article 32 writ with a simple letter or postcard.",
                        primarySourceQuote = "Where a legal wrong or a legal injury is caused to a person who by reason of poverty or disability is unable to approach the Court, any member of the public can maintain an application for appropriate direction.",
                        primarySourceAuthor = "Justice P. N. Bhagwati · S. P. Gupta v. Union of India (1981)",
                        globalContextNote = "India's PIL innovation directly inspired South Africa's 1996 Constitution (Section 38) and Kenya's 2010 Constitution to explicitly embed public-interest standing in their written bills of rights.",
                        proScholarNote = "PIL unlocked landmark rights—from speedy trials and clean Delhi air (M. C. Mehta) to workplace safety (Vishaka, 1997)—yet critics warn frivolous 'publicity interest litigation' and policy micromanagement can blur separation of powers.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Public Interest Litigation (PIL) is explicitly written into an Article of the 1950 Constitution.",
                            "The phrase 'PIL' appears nowhere in the Constitution—it is a creative judicial expansion of Articles 32 and 226 forged by the Supreme Court in the late 1970s and early 1980s."
                        ),
                        plainEnglishTakeaway = "PIL let any caring citizen speak for the voiceless in court—turning constitutional remedies from an elite privilege into a people's tool."
                    ),
                    StoryCard(
                        id = "pol_c_pil_2",
                        chapterLabel = "CHAPTER II · WHO APPOINTS THE JUDGES?",
                        heading = "From 'Consultation' to the Collegium (Three Judges Cases)",
                        dateStamp = "1981 · 1993 · 1998",
                        narrative = "Article 124(2) says the President appoints Supreme Court judges 'after consultation' with the Chief Justice and senior judges. Haunted by the 1973 and 1977 supersessions of independent judges, the Court struggled over what 'consultation' meant. In the First Judges Case (S. P. Gupta, 1981), the Court gave the executive the final word. Twelve years later, a 9-judge bench reversed course in the Second Judges Case (1993), ruling 'consultation' meant binding 'concurrence'—birthing the Collegium. The Third Judges Case (1998) finalized today's 5-judge Collegium (CJI plus four senior-most justices).",
                        globalContextNote = "In the US, the President nominates and the Senate confirms judges; in the UK (2005) and South Africa (1996), independent Judicial Appointments Commissions combine judges, laypersons, and political representatives.",
                        proScholarNote = "Although the Collegium's recommendations bind the executive once reiterated, governments still wield quiet leverage by delaying files ('pocket veto on appointments') or selectively returning names—creating recurring friction over transparency.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "Reacting to 1970s political interference, the Supreme Court turned 'consultation' into the judge-led Collegium so governments couldn't pack the bench."
                    ),
                    StoryCard(
                        id = "pol_c_pil_3",
                        chapterLabel = "CHAPTER III · INDEPENDENCE VS. ACCOUNTABILITY",
                        heading = "The NJAC Verdict (2015) and Judicial Activism's Edge",
                        dateStamp = "16 Oct 2015 · 99th Amendment",
                        narrative = "In 2014, backed by near-unanimous support across Parliament and 20 state assemblies, India enacted the 99th Constitutional Amendment creating a six-member National Judicial Appointments Commission (NJAC)—combining three senior judges with the Law Minister and two 'eminent persons.' Yet in October 2015, a 5-judge Constitution Bench struck down the NJAC 4–1, ruling that losing judicial primacy violated the Basic Structure of judicial independence. In a sharp lone dissent, Justice J. Chelameswar warned that an opaque Collegium lacked transparency—leaving India still searching for a system that is both fiercely independent and openly accountable.",
                        primarySourceQuote = "To wholly exclude the executive from the appointment process is not the only way to preserve judicial independence—opacity in the Collegium equally erodes public trust.",
                        primarySourceAuthor = "Justice J. Chelameswar (Dissenting Synthesis) · Supreme Court Advocates-on-Record Assn. v. Union of India (NJAC Case, 2015)",
                        globalContextNote = "Striking down a near-unanimous constitutional amendment on judicial appointments made the 2015 NJAC ruling one of the boldest assertions of judicial self-governance anywhere in the democratic world.",
                        proScholarNote = "Constitutional scholar Gautam Bhatia notes the paradox of India's modern judiciary: extraordinarily assertive in defending institutional independence and PIL creativity, yet needing principled restraint—known as judicial deference—where complex fiscal policy belongs to elected legislatures.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "The 2015 NJAC verdict protected courts from political capture, yet left open how to make judge-selecting-judge appointments transparent."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_pil_1",
                        prompt = "Order the milestones that shaped Public Interest Litigation and judicial appointments in India.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_pil_o1", "Hussainara Khatoon uses a newspaper report to free thousands of Bihar undertrials", "1979"),
                            ChronologyEventItem("pol_pil_o2", "Second Judges Case transforms 'consultation' into binding judicial 'concurrence'", "1993"),
                            ChronologyEventItem("pol_pil_o3", "Third Judges Case formalizes the 5-member Supreme Court Collegium", "1998"),
                            ChronologyEventItem("pol_pil_o4", "Supreme Court strikes down the 99th Amendment NJAC by a 4–1 majority", "2015")
                        ),
                        historianExplanation = "Across four decades, the Supreme Court simultaneously widened public access through PIL and asserted institutional primacy over appointments."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_pil_2",
                        prompt = "Match each judicial concept with its exact constitutional meaning.",
                        pairs = listOf(
                            ConceptPair("pol_pil_m1", "Locus Standi Relaxation", "Allowing public-spirited citizens to petition on behalf of marginalized groups via PIL"),
                            ConceptPair("pol_pil_m2", "Supreme Court Collegium", "5-judge panel (CJI + 4 senior-most justices) recommending apex appointments"),
                            ConceptPair("pol_pil_m3", "99th Amendment / NJAC", "Six-member commission struck down in 2015 for diluting judicial primacy")
                        ),
                        historianExplanation = "Understanding PIL, the Collegium, and NJAC illuminates why India's Supreme Court is both celebrated and fiercely debated."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_pil_3",
                        prompt = "What core constitutional reason did the 4–1 Supreme Court majority cite when striking down the National Judicial Appointments Commission (NJAC) in 2015?",
                        excerpt = "Judicial independence is part of the Basic Structure; granting the Law Minister and two non-judicial members effective veto power over judicial nominees undermines judicial primacy in appointments.",
                        options = listOf(
                            "Parliament failed to obtain a simple majority in the Lok Sabha when passing the 99th Amendment",
                            "Giving non-judicial members—including the Law Minister, whose government is the court's largest litigant—a veto compromised judicial primacy and independence under the Basic Structure",
                            "Article 124 explicitly requires the Chief Justice to be elected directly by voters every five years",
                            "High Courts had unanimously demanded that only state Governors should appoint Supreme Court judges"
                        ),
                        correctIndex = 1,
                        historianExplanation = "The majority emphasized that because the Union government is the single biggest litigant before the courts, diluting judicial primacy threatened Basic Structure independence.",
                        distractorNudges = mapOf(
                            0 to "The 99th Amendment passed Parliament with near-unanimous special majorities and ratification by 20 states; it fell on Basic Structure grounds, not procedure.",
                            2 to "Indian Supreme Court judges are appointed rather than popularly elected to insulate adjudication from partisan campaigning.",
                            3 to "State Governors do not appoint Supreme Court judges; the debate centered strictly on the Collegium versus the national NJAC."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Appointment of Judges to the Supreme Court of India: Transparency, Accountability, and Independence", "Arghya Sengupta & Ritwika Sharma (Eds.)", "Balanced comparative anthology examining the Collegium, NJAC verdict, and global appointment models."),
                    HistorianSource("Courtroom of the People: Public Interest Litigation in India", "Anuj Bhuwania", "Critical scholarly evaluation of both the emancipatory promise and procedural risks of PIL.")
                )
            )
        )
    )
}

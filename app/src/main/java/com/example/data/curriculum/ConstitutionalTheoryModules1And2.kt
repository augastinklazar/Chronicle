package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object ConstitutionalTheoryModules1And2 {

    val module1 = HistoricalEra(
        id = "cth_mod1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "Foundations of Restraint",
        subtitle = "Limited Government, Social Contract & The Rule of Law",
        dateRange = "1215 – Present",
        bannerResId = null,
        artifactName = "Magna Carta Clause 39 & Fuller's Eight Canons",
        artifactOrigin = "Runnymede & Harvard · 1215 – 1964",
        artifactDescription = "From Runnymede's royal charter restraining arbitrary arrest to A. V. Dicey's three pillars, Lon Fuller's inner morality of law, Lockean fiduciary consent, and Madisonian checks.",
        lessons = listOf(
            // ── LESSON 1 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m1_rule_of_law",
                eraId = "cth_mod1",
                orderInEra = 1,
                title = "Rule of Law vs. Rule by Law",
                subtitle = "A. V. Dicey's three pillars, Lon Fuller's eight canons of legality, and the gulf between thin procedures and thick substantive justice",
                region = "Rule of Law & Legality",
                dateLabel = "1215 – 2010 · Magna Carta, Dicey, Fuller & Bingham",
                readMinutes = 6,
                xpReward = 140,
                hookQuestion = "Every modern dictatorship prints statutes, holds trials, and cites legal codes—so what separates genuine Rule of Law from authoritarian 'Rule by Law'?",
                overviewSummary = "Explore why statutes alone never guarantee freedom: compare A. V. Dicey's three pillars of ordinary-court equality, Lon Fuller's eight formal canons of legality, and Lord Tom Bingham's thick Rule of Law requiring fundamental human rights.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_rol_1",
                        chapterLabel = "CHAPTER I · LAW ABOVE THE CROWN",
                        heading = "Why Autocrats Love 'Rule by Law'",
                        dateStamp = "1215 – 1885 · Runnymede to Oxford",
                        narrative = "Authoritarian regimes rarely govern by pure street chaos; they love publishing decrees, filing tax indictments, and jailing rivals through obedient courts. That instrumental use of statutes as a weapon of state control is called 'Rule by Law.' Genuine 'Rule of Law,' forged from Magna Carta Clause 39 (1215) to Oxford jurist A. V. Dicey (1885), reverses the arrow: the ruler is bound by the exact same regular law as the citizen, with zero arbitrary executive discretion and equal accountability before independent ordinary courts.",
                        primarySourceQuote = "No free man shall be seized or imprisoned, or stripped of his rights or possessions... except by the lawful judgment of his equals or by the law of the land.",
                        primarySourceAuthor = "Magna Carta · Clause 39 (15 June 1215)",
                        globalContextNote = "While Dicey feared France's separate administrative courts (Conseil d'État), modern European legal systems proved specialized administrative courts can aggressively restrain executive abuse when truly independent.",
                        proScholarNote = "Dicey's Introduction to the Study of the Law of the Constitution (1885) framed three pillars: (1) supremacy of regular law over arbitrary power, (2) equal subjection of all classes including officials to ordinary courts, and (3) rights rooted in judicial remedies rather than hollow declarations.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "If a government passes a statute through its legislature and enforces it strictly, it automatically obeys the Rule of Law.",
                            "That is only 'Rule by Law'—treating law as a one-way tool for rulers to command subjects. True Rule of Law constrains the lawmaker too, requiring clarity, prospectivity, independent adjudication, and equal subjection of officials."
                        ),
                        plainEnglishTakeaway = "Rule by Law uses statutes as a weapon for rulers; Rule of Law places independent law firmly above every ruler."
                    ),
                    StoryCard(
                        id = "cth_c_rol_2",
                        chapterLabel = "CHAPTER II · FULLER'S EIGHT CANONS",
                        heading = "The Inner Morality of Law",
                        dateStamp = "Lon Fuller · 1964",
                        narrative = "Suppose a fictional monarch—whom Harvard philosopher Lon Fuller called 'King Rex'—passes secret decrees, punishes yesterday's lawful acts retroactively, writes contradictory rules, and changes statutes every Tuesday. Even without mentioning human rights, Rex has failed to make law at all because citizens cannot guide their conduct by impossible commands. In The Morality of Law (1964), Fuller identified eight formal canons—generality, publicity, prospectivity, clarity, non-contradiction, possibility of compliance, constancy, and congruence between written rule and official enforcement.",
                        primarySourceQuote = "There is a kind of reciprocity between government and the citizen with respect to the observance of rules.",
                        primarySourceAuthor = "Lon L. Fuller · The Morality of Law (1964)",
                        globalContextNote = "Article 20(1) of India's Constitution and Article I, Section 9 of the US Constitution both codify Fuller's prospectivity canon by banning ex post facto criminal punishments.",
                        proScholarNote = "Fuller argued these eight principles form an 'internal morality of law': by forcing states to govern through public, general, prospective rules, legality inherently respects citizens as responsible moral agents rather than pliable objects.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "For rules to count as genuine law, citizens must be able to know them in advance, understand them, and trust officials to apply them consistently."
                    ),
                    StoryCard(
                        id = "cth_c_rol_3",
                        chapterLabel = "CHAPTER III · THIN VS. THICK RULE OF LAW",
                        heading = "Is Procedural Clarity Enough Without Justice?",
                        dateStamp = "Joseph Raz (1977) vs. Lord Bingham (2010)",
                        narrative = "Legal philosopher Joseph Raz offered a famous warning: formal ('thin') Rule of Law is like the sharpness of a knife—it makes law an effective instrument, yet a sharp knife can still slice innocent flesh. Apartheid South Africa and Jim Crow statutes were often crystal-clear, public, and prospective while institutionalizing brutal racial subordination. In response, Britain's former Senior Law Lord Tom Bingham championed a 'thick' Rule of Law uniting Fuller's procedural clarity with substantive protection for fundamental human rights, fair trials, and international legal obligations.",
                        globalContextNote = "The European Union's Article 2 treaty values and the Venice Commission Rule of Law Checklist adopt a thick conception, linking judicial independence directly to minority protection and non-discrimination.",
                        proScholarNote = "Raz warned against inflating the Rule of Law into a synonym for 'all good things' lest the concept lose analytical precision; Bingham countered that stripping human rights out leaves a 'rule of law' compatible with slavery or ethnic cleansing.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Thin Rule of Law demands clear, fair procedures; Thick Rule of Law insists those procedures must also protect fundamental human dignity."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_rol_1",
                        prompt = "Arrange these landmark milestones in Rule of Law jurisprudence from earliest to latest.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_rol_o1", "Magna Carta Clause 39 restrains arbitrary royal imprisonment under 'the law of the land'", "1215"),
                            ChronologyEventItem("cth_rol_o2", "A. V. Dicey articulates his three pillars of the Rule of Law at Oxford", "1885"),
                            ChronologyEventItem("cth_rol_o3", "Lon Fuller publishes The Morality of Law outlining his eight formal canons", "1964")
                        ),
                        historianExplanation = "Medieval restraints on royal discretion came centuries before Dicey's 19th-century constitutional synthesis and Fuller's 20th-century jurisprudence of legality."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_rol_2",
                        prompt = "Match each Rule of Law theorist with their defining analytical contribution.",
                        pairs = listOf(
                            ConceptPair("cth_rol_m1", "A. V. Dicey", "Equality of officials and citizens before ordinary courts with zero arbitrary discretion"),
                            ConceptPair("cth_rol_m2", "Lon L. Fuller", "Eight formal canons—including publicity, clarity, prospectivity, and congruence"),
                            ConceptPair("cth_rol_m3", "Lord Tom Bingham", "Thick Rule of Law integrating procedural legality with fundamental human rights")
                        ),
                        historianExplanation = "Moving from Dicey to Fuller to Bingham traces the evolution from ordinary-court equality to formal legality to substantive human-rights constitutionalism."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_rol_3",
                        prompt = "Why did Joseph Raz compare a 'thin' (purely formal) Rule of Law to the sharpness of a knife?",
                        excerpt = "A non-democratic legal system, based on the denial of human rights, on extensive poverty, on racial segregation... may, in principle, conform to the requirements of the rule of law better than any of the legal systems of the more enlightened Western democracies.",
                        options = listOf(
                            "Because he believed democratic societies should abandon written statutes altogether",
                            "Because procedural clarity and prospectivity make law functionally effective, yet cannot by themselves guarantee that the law's substantive content is morally just",
                            "Because he argued Lon Fuller's eight canons are legally impossible to enforce in common-law courts",
                            "Because he maintained that international treaties automatically override domestic criminal statutes"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Raz defended keeping the Rule of Law analytically distinct from substantive justice: formal legality prevents arbitrary rule, but separate moral and human-rights standards are required to judge whether laws are just.",
                        distractorNudges = mapOf(
                            0 to "Raz strongly valued written legal clarity—his point was conceptual precision, not anti-legalism.",
                            2 to "Raz actually accepted most of Fuller's formal principles as essential to guiding human behavior.",
                            3 to "Raz's knife analogy addresses the relationship between formal legality and morality, not treaty supremacy."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Introduction to the Study of the Law of the Constitution", "A. V. Dicey (1885)", "Classic formulation of the three pillars of the Rule of Law."),
                    HistorianSource("The Morality of Law", "Lon L. Fuller (1964)", "Articulates the eight canons of the inner morality of law through the allegory of King Rex."),
                    HistorianSource("The Rule of Law", "Tom Bingham (2010)", "Modern defense of a thick, rights-infused conception of the Rule of Law.")
                )
            ),

            // ── LESSON 2 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m1_social_contract",
                eraId = "cth_mod1",
                orderInEra = 2,
                title = "Hobbes, Locke & The Right to Limit the Sovereign",
                subtitle = "Leviathan's absolute security bargain vs. Locke's fiduciary trust and Rousseau's General Will—the philosophical birth of constitutional limits",
                region = "Social Contract & Restraint",
                dateLabel = "1651 – 1762 · Hobbes, Locke & Rousseau",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "If citizens create the state to escape violent chaos, can they ever legally restrain—or remove—the very sovereign they empowered to keep the peace?",
                overviewSummary = "Trace the great 17th- and 18th-century debate over political legitimacy: why Thomas Hobbes demanded an undivided sovereign, how John Locke transformed government into a revocable fiduciary trust, and how Rousseau reframed freedom as self-legislation.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_sc_1",
                        chapterLabel = "CHAPTER I · HOBBES'S LEVIATHAN",
                        heading = "Order First: The Case for an Undivided Sovereign",
                        dateStamp = "Thomas Hobbes · 1651",
                        narrative = "Writing amid the bloodshed of the English Civil War, Thomas Hobbes imagined human life without common authority—the 'state of nature'—as a perpetual war of all against all, 'solitary, poor, nasty, brutish, and short.' To escape mutual destruction, rational individuals surrender their natural freedom to an undivided sovereign—the Leviathan—empowered to enforce contracts and peace. Crucially, Hobbes insisted the sovereign is NOT a party to the contract and cannot be sued or constitutionally limited: dividing sovereignty, he warned, merely restarts civil war.",
                        primarySourceQuote = "Covenants, without the sword, are but words, and of no strength to secure a man at all.",
                        primarySourceAuthor = "Thomas Hobbes · Leviathan (1651)",
                        globalContextNote = "Even Hobbes's absolutism was revolutionary: he grounded royal authority in secular human consent and rational survival rather than the 'Divine Right of Kings.'",
                        proScholarNote = "Hobbes left exactly one unalienable boundary: because citizens enter the contract to preserve their lives, no subject is morally obliged to submit quietly to execution—a subtle crack through which liberal rights later grew.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Hobbes argued that citizens must accept an all-powerful sovereign because divided authority risks sliding back into violent anarchy."
                    ),
                    StoryCard(
                        id = "cth_c_sc_2",
                        chapterLabel = "CHAPTER II · LOCKE'S FIDUCIARY TRUST",
                        heading = "Government as a Revocable Trust, Not an Owner",
                        dateStamp = "John Locke · 1689",
                        narrative = "Thirty-eight years later, John Locke demolished Hobbes's logic with a razor-sharp question: why would rational people escape wild polecats and foxes in the state of nature only to hand themselves unarmed to a devouring lion? In his Two Treatises of Government (1689), Locke argued humans possess pre-political natural rights to life, liberty, and property. Citizens never surrender sovereignty permanently; they entrust limited legislative and executive power to government as a fiduciary trustee. Break that trust through arbitrary rule, and power reverts to the people.",
                        primarySourceQuote = "Where-ever law ends, tyranny begins, if the law be transgressed to another's harm.",
                        primarySourceAuthor = "John Locke · Second Treatise of Government (1689)",
                        globalContextNote = "Locke's fiduciary framework directly shaped England's 1689 Bill of Rights, the 1776 American Declaration of Independence, and modern constitutional doctrines treating state power as a public trust.",
                        proScholarNote = "Locke distinguished the social compact forming civil society from the fiduciary delegation creating government: dissolving a tyrannical government does not dissolve society back into Hobbesian anarchy—making constitutional reform peacefully thinkable.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Social contract theorists believed prehistoric tribes literally gathered in a forest to sign a written constitution.",
                            "Hobbes, Locke, and Rousseau used the social contract as a normative thought experiment—a test of legitimacy asking what institutional limits free and equal rational persons could genuinely consent to."
                        ),
                        plainEnglishTakeaway = "Locke invented modern constitutionalism by framing government as a limited trustee whose authority ends whenever it violates citizens' fundamental rights."
                    ),
                    StoryCard(
                        id = "cth_c_sc_3",
                        chapterLabel = "CHAPTER III · ROUSSEAU'S GENERAL WILL",
                        heading = "Freedom as Obeying Laws We Give Ourselves",
                        dateStamp = "Jean-Jacques Rousseau · 1762",
                        narrative = "Jean-Jacques Rousseau opened The Social Contract (1762) with thunder: 'Man is born free, and everywhere he is in chains.' Dissatisfied with merely protecting private property, Rousseau asked how citizens can remain genuinely free while obeying collective laws. His answer was democratic self-legislation through the 'General Will'—laws aimed at the shared common good rather than private factions. Yet Rousseau's insistence that dissenting citizens can be 'forced to be free' alarmed later constitutionalists, who feared unchecked majoritarianism could crush individual minorities.",
                        globalContextNote = "Modern constitutional democracies synthesize Locke and Rousseau: popular sovereignty (Rousseau) authors the laws, while entrenched individual rights and judicial review (Locke) shield minorities from majoritarian excess.",
                        proScholarNote = "Benjamin Constant's 1819 lecture on 'Ancient vs. Modern Liberty' critiqued Rousseau's unchecked popular sovereignty after the French Revolutionary Terror, arguing modern freedom requires both civic participation and inviolable personal spheres.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Rousseau elevated democratic self-rule, while constitutionalism pairs that popular voice with Lockean guardrails protecting dissenters."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_sc_1",
                        prompt = "Order the three foundational social-contract treatises chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_sc_o1", "Thomas Hobbes publishes Leviathan defending an undivided sovereign", "1651"),
                            ChronologyEventItem("cth_sc_o2", "John Locke publishes Two Treatises of Government framing power as a fiduciary trust", "1689"),
                            ChronologyEventItem("cth_sc_o3", "Jean-Jacques Rousseau publishes The Social Contract articulating the General Will", "1762")
                        ),
                        historianExplanation = "Across a century, social contract theory evolved from Hobbes's security absolutism to Locke's limited constitutional trust to Rousseau's radical democratic sovereignty."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_sc_2",
                        prompt = "Match each Enlightenment theorist to their signature constitutional argument.",
                        pairs = listOf(
                            ConceptPair("cth_sc_m1", "Thomas Hobbes", "Dividing sovereign power invites civil war; peace requires one supreme arbiter"),
                            ConceptPair("cth_sc_m2", "John Locke", "Citizens entrust limited authority to rulers; violating natural rights forfeits legitimacy"),
                            ConceptPair("cth_sc_m3", "Jean-Jacques Rousseau", "Political freedom means obeying general laws authored collectively by the sovereign people")
                        ),
                        historianExplanation = "Every modern constitutional debate still negotiates the tension among Hobbesian order, Lockean rights limits, and Rousseauian popular sovereignty."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_sc_3",
                        prompt = "What critical conceptual move allowed John Locke to justify restraining or replacing a ruler without collapsing into Hobbesian anarchy?",
                        excerpt = "The legislative being only a fiduciary power to act for certain ends, there remains still in the people a supreme power to remove or alter the legislative, when they find the legislative act contrary to the trust reposed in them.",
                        options = listOf(
                            "Claiming monarchs derive direct hereditary authority from divine right rather than consent",
                            "Separating the underlying social compact of civil society from the conditional fiduciary trust delegated to government",
                            "Abolishing private property so citizens have no economic disputes with the crown",
                            "Granting judges lifetime power to appoint members of parliament directly"
                        ),
                        correctIndex = 1,
                        historianExplanation = "By distinguishing civil society from the temporary government acting as its trustee, Locke showed that replacing an abusive regime restores constitutional trust rather than plunging citizens back into the state of nature.",
                        distractorNudges = mapOf(
                            0 to "Locke's First Treatise explicitly refuted Robert Filmer's Divine Right of Kings doctrine.",
                            2 to "Locke treated property (life, liberty, and estate) as a central natural right the state exists to protect.",
                            3 to "Locke emphasized legislative supremacy checked by impartial judges and popular trust, not judicial appointment of legislators."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Leviathan", "Thomas Hobbes (1651)", "Foundational treatise grounding sovereign authority in rational consent and peace."),
                    HistorianSource("Two Treatises of Government", "John Locke (1689)", "Establishes fiduciary government, natural rights, and the philosophical architecture of constitutionalism."),
                    HistorianSource("The Social Contract", "Jean-Jacques Rousseau (1762)", "Frames democratic freedom as collective self-legislation under the General Will.")
                )
            ),

            // ── LESSON 3 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m1_separation_checks",
                eraId = "cth_mod1",
                orderInEra = 3,
                title = "Montesquieu, Madison & Ambition Countering Ambition",
                subtitle = "The Spirit of the Laws, Federalist No. 51, and why pure separation fails without overlapping checks and balances",
                region = "Separation & Entrenchment",
                dateLabel = "1748 – 1788 · Montesquieu & Madison",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "If you cannot rely on politicians being angels, how do you engineer institutions so their own self-interest defends citizens' liberty?",
                overviewSummary = "Analyze Baron de Montesquieu's tripartite division of state power and James Madison's brilliant engineering twist in Federalist No. 51: why partial blending—checks and balances—keeps each branch in its lane.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_sep_1",
                        chapterLabel = "CHAPTER I · MONTESQUIEU'S TRIPARTITE INSIGHT",
                        heading = "Why Judicial Independence Is Liberty's Bedrock",
                        dateStamp = "Baron de Montesquieu · 1748",
                        narrative = "In The Spirit of the Laws (1748), French jurist Baron de Montesquieu diagnosed a timeless law of political physics: every person entrusted with power is tempted to push it until meeting a boundary. To prevent tyranny, 'power must check power' by dividing state authority into three distinct functions: making laws (Legislature), executing them (Executive), and adjudicating disputes (Judiciary). Above all, Montesquieu warned that there is zero liberty if the judicial power is fused with either the lawmaker or the sword-wielding executive.",
                        primarySourceQuote = "There is no liberty, if the judiciary power be not separated from the legislative and executive.",
                        primarySourceAuthor = "Baron de Montesquieu · The Spirit of the Laws, Book XI (1748)",
                        globalContextNote = "Article 50 of India's Constitution directly channels Montesquieu by directing the state to separate the judiciary from the executive in the public services.",
                        proScholarNote = "Interestingly, Montesquieu idealized 18th-century Britain's 'mixed constitution' even as Cabinet government was already fusing Parliament and executive—yet his theoretical separation of judicial power became the global blueprint for constitutional courts.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Concentrating lawmaking, enforcement, and judging in one office creates tyranny; insulating the judiciary is essential to liberty."
                    ),
                    StoryCard(
                        id = "cth_c_sep_2",
                        chapterLabel = "CHAPTER II · MADISON'S ENGINEERING",
                        heading = "Ambition Must Counteract Ambition",
                        dateStamp = "James Madison · Feb 1788",
                        narrative = "Merely drawing 'parchment barriers' on paper saying each branch must stay in its box never stops an aggressive majority or president. In Federalist No. 51 (1788), James Madison solved this puzzle with unsentimental institutional realism: 'If men were angels, no government would be necessary.' Rather than praying for virtuous leaders, Madison gave every branch distinct electoral bases, independent budgets or tenure, and constitutional tools to push back against encroachments—so each officeholder's personal pride and ambition automatically guards constitutional balance.",
                        primarySourceQuote = "Ambition must be made to counteract ambition. The interest of the man must be connected with the constitutional rights of the place.",
                        primarySourceAuthor = "James Madison · Federalist No. 51 (6 February 1788)",
                        globalContextNote = "Madison's dual security combined horizontal checks among federal branches with vertical checks between federal and state governments—a 'double security' echoed in modern Germany, Canada, and India.",
                        proScholarNote = "In Federalist No. 47 and 48, Madison explicitly refuted rigid 'hermetic' separation: Montesquieu never meant branches should have zero partial agency over one another, only that the whole power of one department must never be held by the same hands holding another.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Separation of powers means the legislature, executive, and judiciary must never interact or influence each other's actions.",
                            "Pure watertight separation actually invites runaway dominance by whichever branch controls the purse or army. Constitutional checks require calibrated overlap—vetoes, legislative confirmation, budget oversight, and judicial review—without merging whole branches."
                        ),
                        plainEnglishTakeaway = "Checks and balances work not by isolating branches completely, but by giving each branch specific tools to resist overreach by the others."
                    ),
                    StoryCard(
                        id = "cth_c_sep_3",
                        chapterLabel = "CHAPTER III · MODERN STRESS TESTS",
                        heading = "When Partisan Loyalty Bypasses Branch Rivalry",
                        dateStamp = "Levinson & Pildes · 21st Century",
                        narrative = "Madison designed Federalist No. 51 before disciplined modern political parties existed. Legal scholars Daryl Levinson and Richard Pildes uncovered a crucial 21st-century vulnerability: when one tightly whipped party controls both the executive and the legislature, legislators often act as loyal party soldiers rather than jealous defenders of parliamentary prestige—creating 'separation of parties, not powers.' That is why modern constitutional theorists add a 'fourth branch' of independent guarantor institutions—election commissions, auditors, and courts—to keep checks alive.",
                        globalContextNote = "South Africa's Chapter 9 'State Institutions Supporting Constitutional Democracy' and India's Election Commission and CAG embody this fourth-branch evolution beyond Montesquieu's classic trio.",
                        proScholarNote = "Tarunabh Khaitan's comparative scholarship on 'guarantor institutions' shows how independent fourth-branch agencies protect democratic norms—such as free elections and anti-corruption audits—that partisan legislatures have incentives to neglect.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Tightly disciplined parties can weaken classic branch rivalry, making independent courts and watchdog agencies indispensable modern checks."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_sep_1",
                        prompt = "Sequence the evolution of separation-of-powers theory from the Enlightenment to modern constitutionalism.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_sep_o1", "Montesquieu publishes The Spirit of the Laws warning against fusing judicial and legislative power", "1748"),
                            ChronologyEventItem("cth_sep_o2", "James Madison defends checks and balances in Federalist No. 51", "1788"),
                            ChronologyEventItem("cth_sep_o3", "South Africa codifies Chapter 9 fourth-branch guarantor institutions to buttress democratic checks", "1996")
                        ),
                        historianExplanation = "Institutional checks evolved from Montesquieu's tripartite model to Madison's overlapping checks to modern fourth-branch guarantor agencies."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_sep_2",
                        prompt = "Match each separation-of-powers concept with its real-world institutional logic.",
                        pairs = listOf(
                            ConceptPair("cth_sep_m1", "Parchment Barriers", "Written constitutional lines that fail without real institutional incentives to defend them"),
                            ConceptPair("cth_sep_m2", "Separation of Parties, Not Powers", "When unified party discipline blunts legislative oversight of a co-partisan executive"),
                            ConceptPair("cth_sep_m3", "Fourth-Branch Guarantors", "Non-partisan bodies like election commissions and auditors guarding core democratic rules")
                        ),
                        historianExplanation = "Modern constitutional architects pair Madisonian branch rivalry with non-partisan guarantor institutions to withstand strong party discipline."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_sep_3",
                        prompt = "Why did James Madison reject 'pure' (zero-overlap) separation in Federalist Nos. 47–51?",
                        excerpt = "In framing a government which is to be administered by men over men, the great difficulty lies in this: you must first enable the government to control the governed; and in the next place oblige it to control itself.",
                        options = listOf(
                            "Because he wanted the President to serve simultaneously as Chief Justice of the Supreme Court",
                            "Because without partial overlapping checks—like vetoes, Senate confirmation, and judicial review—paper boundaries cannot stop one branch from dominating the rest",
                            "Because he believed Montesquieu favored abolishing written constitutions in favor of parliamentary sovereignty",
                            "Because he expected political parties to eliminate all institutional conflict automatically"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Madison argued that calibrated inter-branch checks give each branch the practical constitutional means and personal motive to resist encroachments without merging entire departments.",
                        distractorNudges = mapOf(
                            0 to "Madison explicitly warned that placing the whole power of two branches in the same hands is the very definition of tyranny.",
                            2 to "Madison quoted Montesquieu extensively as the oracle of liberty to defend a written, checked federal constitution.",
                            3 to "Madison actually feared partisan factions (Federalist No. 10) and never relied on parties to restrain power."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Spirit of the Laws", "Baron de Montesquieu (1748)", "Classic tripartite theory of legislative, executive, and independent judicial power."),
                    HistorianSource("Federalist Nos. 47, 48 & 51", "James Madison (1788)", "Foundational defense of overlapping checks, balances, and institutional self-interest."),
                    HistorianSource("Separation of Parties, Not Powers", "Daryl J. Levinson & Richard H. Pildes (2006)", "Harvard Law Review analysis of how modern party discipline reshapes Madisonian checks.")
                )
            ),

            // ── LESSON 4 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m1_entrenchment_paradox",
                eraId = "cth_mod1",
                orderInEra = 4,
                title = "The Dead Hand Paradox: Entrenchment & Precommitment",
                subtitle = "Jon Elster's Ulysses and the Sirens, Thomas Jefferson's living generation critique, and Alexander Bickel's counter-majoritarian difficulty",
                region = "Separation & Entrenchment",
                dateLabel = "1789 – 2000 · Jefferson, Bickel & Elster",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Why should a constitution written by dead founders generations ago be allowed to block a democratically elected majority today?",
                overviewSummary = "Confront constitutional theory's sharpest democratic riddle: compare Thomas Jefferson's 'dead hand' objection and Alexander Bickel's counter-majoritarian difficulty against Jon Elster's Ulysses precommitment defense of constitutional entrenchment.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_ent_1",
                        chapterLabel = "CHAPTER I · JEFFERSON'S CHALLENGE",
                        heading = "The Earth Belongs to the Living",
                        dateStamp = "Thomas Jefferson · 6 Sep 1789",
                        narrative = "Writing from Paris in 1789, Thomas Jefferson posed a radical question to James Madison: by what moral right can one generation bind its grandchildren to political rules they never consented to? Using French mortality tables, Jefferson calculated that a generation turns over roughly every nineteen years—and argued every constitution should automatically expire unless freshly renewed. This 'Dead Hand Paradox' still haunts constitutional law: when supermajority amendment rules lock in 18th-century compromises, does entrenchment preserve democracy or trap the living?",
                        primarySourceQuote = "The earth belongs in usufruct to the living... every constitution, then, and every law, naturally expires at the end of 19 years.",
                        primarySourceAuthor = "Thomas Jefferson · Letter to James Madison (6 September 1789)",
                        globalContextNote = "Madison gently rejected Jefferson's 19-year sunset, warning that scheduled constitutional resets would trigger constant factional chaos and destroy long-term legal stability and investor trust.",
                        proScholarNote = "Empirical research by Zachary Elkins, Tom Ginsburg, and James Melton (The Endurance of National Constitutions, 2009) shows the average national constitution lasts 19 years—ironically matching Jefferson—yet flexible, inclusive constitutions like India's endure far longer than ultra-rigid ones.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "The Dead Hand Paradox asks why past framers' choices should outvote living majorities through tough amendment hurdles."
                    ),
                    StoryCard(
                        id = "cth_c_ent_2",
                        chapterLabel = "CHAPTER II · ULYSSES AND THE SIRENS",
                        heading = "Precommitment: Why Democracies Tie Themselves to the Mast",
                        dateStamp = "Jon Elster · 1979 – 2000",
                        narrative = "Political theorist Jon Elster offered the classic defense of constitutional entrenchment through Homer's Odyssey. Knowing the Sirens' enchanting song would drive him mad and wreck his ship, Ulysses ordered his crew to plug their ears with wax and lash him tightly to the mast—forbidding them to untie him no matter how fiercely he begged. Likewise, a sober democratic people entrenches free speech, fair trials, and supermajority amendment rules during calm moments so future panicked majorities cannot wreck liberty during a crisis.",
                        primarySourceQuote = "Binding oneself is a privileged way of resolving the problem of weakness of will.",
                        primarySourceAuthor = "Jon Elster · Ulysses and the Sirens (1979)",
                        globalContextNote = "Elster later refined his own metaphor in Ulysses Unbound (2000), noting a sharp caveat: unlike Ulysses tying himself, constitutional framers often tie OTHER people—future generations and political rivals.",
                        proScholarNote = "Stephen Holmes deepened the defense with 'enabling precommitment': just as grammar rules do not silence speakers but make rich communication possible, entrenched constitutional rules create the stable arena that makes democratic self-government possible at all.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Constitutional entrenchment is purely anti-democratic because it slows down legislative majorities.",
                            "Well-calibrated entrenchment actually enables democracy: by protecting free speech, voting rights, and fair elections from temporary 51% majorities, it ensures today's winners cannot rig the rules to silence tomorrow's voters."
                        ),
                        plainEnglishTakeaway = "Like Ulysses lashed to the mast, constitutional precommitment protects a society in calm moments against panicked or self-serving majorities later."
                    ),
                    StoryCard(
                        id = "cth_c_ent_3",
                        chapterLabel = "CHAPTER III · THE COUNTER-MAJORITARIAN DIFFICULTY",
                        heading = "Who Guards the Guardians?",
                        dateStamp = "Alexander Bickel · 1962",
                        narrative = "Even if we accept precommitment, a sharp institutional tension remains: who interprets those entrenched rules? In The Least Dangerous Branch (1962), Yale scholar Alexander Bickel coined the phrase 'the counter-majoritarian difficulty.' Whenever unelected judges strike down a statute passed by elected representatives, they exercise 'a deviant institution in the American democracy,' thwarting the immediate will of living majorities. Defending judicial review therefore requires showing why courts—as a 'forum of principle'—protect the deeper democratic process rather than substituting judges' personal preferences.",
                        globalContextNote = "Legal theorist John Hart Ely (1980) answered Bickel with 'representation-reinforcement': courts are most legitimate when they clear blocked democratic channels—protecting voting rights, free press, and vulnerable minorities.",
                        proScholarNote = "Jeremy Waldron's famous critique (The Core of the Case Against Judicial Review, 2006) challenges strong-form judicial strike-downs in well-functioning democracies, sparking the global rise of 'weak-form' or 'dialogic' review in Canada (Section 33) and the UK (1998 Human Rights Act).",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "The counter-majoritarian difficulty asks how unelected courts can legitimately overrule elected legislatures—and when judicial review actually strengthens democracy."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_ent_1",
                        prompt = "Order these key theoretical interventions in the entrenchment and judicial-review debate.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_ent_o1", "Thomas Jefferson argues 'the earth belongs to the living' in his letter to Madison", "1789"),
                            ChronologyEventItem("cth_ent_o2", "Alexander Bickel coins the 'counter-majoritarian difficulty' in The Least Dangerous Branch", "1962"),
                            ChronologyEventItem("cth_ent_o3", "Jon Elster formalizes constitutional precommitment in Ulysses and the Sirens", "1979")
                        ),
                        historianExplanation = "Jefferson's 1789 generational critique set up the modern 20th-century debates led by Bickel on judicial legitimacy and Elster on rational precommitment."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_ent_2",
                        prompt = "Match each constitutional paradox or defense with its exact theoretical definition.",
                        pairs = listOf(
                            ConceptPair("cth_ent_m1", "Dead Hand Paradox", "The tension of past framers binding future living majorities through rigid amendment hurdles"),
                            ConceptPair("cth_ent_m2", "Ulysses Precommitment", "Binding oneself in calm moments to prevent panicked or shortsighted rights violations later"),
                            ConceptPair("cth_ent_m3", "Representation-Reinforcement", "Ely's view that courts earn legitimacy by policing fair voting, free speech, and minority access")
                        ),
                        historianExplanation = "Together these concepts explain both why democracies entrench higher law and how courts justify enforcing it."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_ent_3",
                        prompt = "Why did Jon Elster later criticize his own famous 'Ulysses and the Sirens' analogy in Ulysses Unbound (2000)?",
                        excerpt = "In constitutional assembly, framers do not merely bind themselves against passion; they frequently bind future majorities and political opponents.",
                        options = listOf(
                            "Because he concluded that written constitutions have zero impact on real-world politics",
                            "Because unlike Ulysses tying himself individually, constitutional framers often bind future generations and rival groups who never consented to the original knot",
                            "Because Homer's Odyssey actually depicted an absolute monarchy rather than a republic",
                            "Because he argued all amendments should require 100% unanimous citizen approval"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Elster's self-critique is a classic PRO insight: collective constitutional precommitment differs from personal self-binding because the people who tie the knot (framers) are not the same people bound decades later.",
                        distractorNudges = mapOf(
                            0 to "Elster remained deeply engaged in studying how real constitutional constraints shape behavior.",
                            2 to "Elster's critique was about inter-generational political agency, not Homeric regime classification.",
                            3 to "Unanimity would worsen the Dead Hand Paradox rather than solving Elster's concern."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Letter to James Madison (6 September 1789)", "Thomas Jefferson (1789)", "Classic formulation of generational consent and the Dead Hand Paradox."),
                    HistorianSource("The Least Dangerous Branch", "Alexander M. Bickel (1962)", "Coins the 'counter-majoritarian difficulty' in constitutional judicial review."),
                    HistorianSource("Ulysses Unbound: Studies in Rationality, Precommitment, and Constraints", "Jon Elster (2000)", "Refines the classic Ulysses precommitment model for collective constitutional design.")
                )
            )
        )
    )

    val module2 = HistoricalEra(
        id = "cth_mod2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Interpretation & Rights",
        subtitle = "How Courts Read Constitutions & Weigh Rights",
        dateRange = "1929 – Present",
        bannerResId = null,
        artifactName = "Proportionality Scale & Living Tree Doctrinal Folio",
        artifactOrigin = "Comparative Jurisprudence · 1929 – Present",
        artifactDescription = "The modern constitutional courtroom's sharpest analytical tools: Originalism vs. Living Tree interpretation, Dworkinian rights as trumps, 4-step Proportionality balancing, and the Hart–Fuller debate.",
        lessons = listOf(
            // ── LESSON 5 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m2_originalism_living",
                eraId = "cth_mod2",
                orderInEra = 1,
                title = "Originalism vs. Living Constitutionalism",
                subtitle = "Scalia's original public meaning, Canada's Living Tree doctrine (Edwards, 1929), and Ronald Dworkin's moral reading of constitutional principles",
                region = "Constitutional Interpretation",
                dateLabel = "1929 – Present · Edwards, Scalia & Dworkin",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "When a centuries-old constitution bans 'cruel punishment' or guarantees 'equal protection,' should judges ask what those words meant when drafted—or what principle they require today?",
                overviewSummary = "Compare the great schools of constitutional interpretation: original public meaning textualism, Canada's evolutionary Living Tree doctrine from the 1929 Persons Case, and Ronald Dworkin's distinction between abstract concepts and dated conceptions.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_orig_1",
                        chapterLabel = "CHAPTER I · ORIGINAL PUBLIC MEANING",
                        heading = "Why Originalists Fear Unconstrained Judges",
                        dateStamp = "Antonin Scalia · 1989 – 2016",
                        narrative = "Suppose a constitution's meaning silently morphs every decade whenever five Supreme Court justices update it to match modern tastes. US Justice Antonin Scalia warned that such 'living' interpretation turns unelected judges into philosopher-kings and hollows out the very purpose of a written constitution: locking in stable rules until the people formally amend them. Modern 'Original Public Meaning' originalism does not psychoanalyze founders' secret diaries; instead, it asks what an informed ordinary citizen at ratification would have understood the text's words to mean.",
                        primarySourceQuote = "The Constitution that I interpret and apply is not living, but dead—or, as I prefer to call it, enduring.",
                        primarySourceAuthor = "Justice Antonin Scalia · Southern Methodist University Address (2013)",
                        globalContextNote = "Originalism is strongest in the United States, where Article V makes formal amendments extraordinarily rare; in countries like Germany or India with easier amendments and detailed modern texts, purposive interpretation dominates.",
                        proScholarNote = "Constitutional scholar Jack Balkin ('Living Originalism', 2011) bridges both camps: framers deliberately wrote crisp rules where they wanted fixity ('two Senators') and broad standards ('equal protection') where they expected future generations to build constitutional constructions.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Originalists refuse to apply constitutional rights to modern technology like smartphones or the internet because founders never saw them.",
                            "Modern originalists distinguish fixed semantic meaning from new factual applications: Justice Scalia himself applied the 1791 Fourth Amendment's ban on unreasonable 'searches' to thermal-imaging cameras and GPS trackers."
                        ),
                        plainEnglishTakeaway = "Originalism anchors judges to the text's public meaning at adoption so constitutional change happens through democratic amendments, not judicial invention."
                    ),
                    StoryCard(
                        id = "cth_c_orig_2",
                        chapterLabel = "CHAPTER II · THE LIVING TREE DOCTRINE",
                        heading = "Edwards v. Canada & Organic Growth Within Limits",
                        dateStamp = "Privy Council · 18 Oct 1929",
                        narrative = "In 1928, Canada's Supreme Court ruled that women were not 'qualified persons' eligible for the Senate because 1867 British common law had excluded women from public office. Five Alberta suffragists—the Famous Five—appealed to the Privy Council in London. Writing in Edwards v. Canada (1929), Lord Sankey overturned that cramped reading with constitutional law's most famous metaphor: a constitution is 'a living tree capable of growth and expansion within its natural limits,' not a frozen museum relic cut down to 1867 social prejudices.",
                        primarySourceQuote = "The British North America Act planted in Canada a living tree capable of growth and expansion within its natural limits.",
                        primarySourceAuthor = "Lord Sankey · Edwards v. Canada (Privy Council, 18 October 1929)",
                        globalContextNote = "India's Supreme Court adopted a kindred 'transformative constitutionalism' in Navtej Singh Johar (2018) and Puttaswamy (2017), reading constitutional dignity dynamically to dismantle colonial-era exclusions.",
                        proScholarNote = "Notice Lord Sankey's vital closing four words—'within its natural limits.' Living Tree jurisprudence is NOT an anything-goes license; growth must stay rooted in the text's structure, precedents, and overarching democratic purpose.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Living Tree constitutionalism reads broad constitutional text purposively so enduring principles can grow to meet new realities within textual boundaries."
                    ),
                    StoryCard(
                        id = "cth_c_orig_3",
                        chapterLabel = "CHAPTER III · DWORKIN'S MORAL READING",
                        heading = "Abstract Concepts vs. Dated Conceptions",
                        dateStamp = "Ronald Dworkin · 1977 – 1996",
                        narrative = "Legal philosopher Ronald Dworkin sharpened the debate with a brilliant distinction between a 'concept' and a 'conception.' When framers forbade 'cruel and unusual punishment' or demanded 'equal protection,' they enacted an enduring moral CONCEPT—not their own flawed 18th-century CONCEPTION of what counted as cruel (when public flogging was routine). Faithful judges therefore owe loyalty to the framers' moral principle, not their historical blind spots—working like authors of a 'chain novel' who must both fit past precedent and justify it in its best moral light.",
                        globalContextNote = "Germany's Federal Constitutional Court treats the Basic Law as an 'objective order of values' anchored in Article 1 Human Dignity—mirroring Dworkin's principle-driven moral reading.",
                        proScholarNote = "Critics across the spectrum challenge Dworkin's 'Judge Hercules': originalists argue moral readings invite judicial subjectivity, while critical legal scholars warn abstract principles can mask elite ideological assumptions.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Dworkin argued judges stay truest to a constitution by honoring its timeless moral principles rather than freezing framers' dated historical blind spots."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_orig_1",
                        prompt = "Order these pivotal moments in constitutional interpretation chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_orig_o1", "Lord Sankey articulates the 'Living Tree' metaphor in Edwards v. Canada", "1929"),
                            ChronologyEventItem("cth_orig_o2", "Ronald Dworkin introduces his moral reading and 'concept vs. conception' framework in Taking Rights Seriously", "1977"),
                            ChronologyEventItem("cth_orig_o3", "Justice Antonin Scalia popularizes modern 'original public meaning' textualism on the US Supreme Court", "1989")
                        ),
                        historianExplanation = "Canada's 1929 Living Tree ruling predated Dworkin's moral jurisprudence and the late-20th-century rise of modern original public meaning."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_orig_2",
                        prompt = "Match each interpretive method with its core judicial rule.",
                        pairs = listOf(
                            ConceptPair("cth_orig_m1", "Original Public Meaning", "Enforce what an informed ordinary citizen understood the text to mean at ratification"),
                            ConceptPair("cth_orig_m2", "Living Tree Doctrine", "Read constitutional text purposively to grow with society within its natural textual limits"),
                            ConceptPair("cth_orig_m3", "Concept vs. Conception", "Apply the framers' enduring moral principle rather than their dated historical applications")
                        ),
                        historianExplanation = "Every major constitutional court navigates between textual fixity, organic purposive growth, and principled moral reasoning."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_orig_3",
                        prompt = "Why are Lord Sankey's final four words—'within its natural limits'—crucial to understanding Living Tree constitutionalism?",
                        excerpt = "The British North America Act planted in Canada a living tree capable of growth and expansion within its natural limits.",
                        options = listOf(
                            "They instruct judges to ignore constitutional text whenever public opinion polls shift",
                            "They signal that evolutionary interpretation must remain anchored to the constitution's text, structure, and core principles rather than freewheeling judicial rewriting",
                            "They restrict Living Tree interpretation strictly to environmental and forestry statutes",
                            "They require every constitutional court ruling to be ratified by a national referendum first"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Living Tree jurisprudence rejects both frozen originalism and unconstrained judicial lawmaking—the tree grows organically, yet remains bounded by its trunk and roots.",
                        distractorNudges = mapOf(
                            0 to "Sankey explicitly warned against unmoored invention; 'natural limits' keeps courts tethered to constitutional text and structure.",
                            2 to "The 'living tree' is a constitutional metaphor for organic legal development, not an environmental clause.",
                            3 to "Constitutional interpretation in Edwards occurred through appellate adjudication without a referendum."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Edwards v. Attorney-General for Canada [1930] AC 124", "Judicial Committee of the Privy Council (1929)", "Landmark 'Persons Case' establishing Canada's Living Tree doctrine."),
                    HistorianSource("A Matter of Interpretation", "Antonin Scalia (1997)", "Definitive statement of textualism and original public meaning."),
                    HistorianSource("Freedom's Law: The Moral Reading of the American Constitution", "Ronald Dworkin (1996)", "Articulates the moral reading of abstract constitutional principles.")
                )
            ),

            // ── LESSON 6 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m2_rights_trumps",
                eraId = "cth_mod2",
                orderInEra = 2,
                title = "Negative Liberty, Positive Rights & Rights as Trumps",
                subtitle = "Isaiah Berlin's two concepts of liberty, Ronald Dworkin's anti-utilitarian trumps, and transformative socioeconomic rights from Grootboom to Article 21",
                region = "Rights & Liberty Theory",
                dateLabel = "1958 – 2000 · Berlin, Dworkin & Grootboom",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Does true freedom merely mean the state leaving you alone—or does constitutional dignity also require enforceable access to shelter, education, and clean water?",
                overviewSummary = "Unpack three cornerstones of modern rights jurisprudence: Isaiah Berlin's negative vs. positive liberty, Ronald Dworkin's 'rights as trumps' against majority welfare calculations, and how South Africa and India adjudicate positive socioeconomic rights.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_rig_1",
                        chapterLabel = "CHAPTER I · BERLIN'S TWO CONCEPTS",
                        heading = "Freedom From Interference vs. Freedom to Flourish",
                        dateStamp = "Isaiah Berlin · 31 Oct 1958",
                        narrative = "In his famous 1958 Oxford lecture, philosopher Isaiah Berlin divided freedom into two enduring ideas. 'Negative liberty' asks: what area am I left free to act in without state interference—free speech, no warrantless search, no arbitrary arrest? 'Positive liberty' asks: do I have the real self-mastery and material capacity to direct my own life? Berlin warned that authoritarian regimes often twisted positive liberty—claiming to liberate citizens' 'true rational selves' through coercion—yet modern welfare constitutionalists countered that starving citizens cannot meaningfully enjoy paper freedoms.",
                        primarySourceQuote = "I am normally said to be free to the degree to which no man or body of men interferes with my activity.",
                        primarySourceAuthor = "Isaiah Berlin · Two Concepts of Liberty (1958)",
                        globalContextNote = "Classic 18th-century charters like the US Bill of Rights focused almost exclusively on negative restraints ('Congress shall make no law...'), whereas post-1945 constitutions in India, Germany, and South Africa weave negative and positive duties together.",
                        proScholarNote = "Political philosopher Amartya Sen and Martha Nussbaum later reframed positive freedom through the 'Capabilities Approach,' showing that basic health, literacy, and shelter are preconditions for real agency rather than paternalistic state control.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Negative liberty shields you from state interference; positive rights ask what material foundations are needed to exercise freedom in real life."
                    ),
                    StoryCard(
                        id = "cth_c_rig_2",
                        chapterLabel = "CHAPTER II · RIGHTS AS TRUMPS",
                        heading = "Why Majorities Cannot Outvote Individual Dignity",
                        dateStamp = "Ronald Dworkin · 1977",
                        narrative = "Suppose a utilitarian government calculates that silencing one unpopular dissident—or torturing one suspect—would make 90% of citizens feel safer and happier. In Taking Rights Seriously (1977), Ronald Dworkin argued that fundamental rights exist precisely to defeat that arithmetic: 'Rights are political trumps held by individuals.' Just as a trump card in bridge beats a higher-numbered suit, an individual's core right overrides ordinary collective-welfare goals, forcing the state to show a far heavier constitutional justification before touching liberty.",
                        primarySourceQuote = "Individual rights are political trumps held by individuals. Individuals have rights when, for some reason, a collective goal is not a sufficient justification for denying them what they wish.",
                        primarySourceAuthor = "Ronald Dworkin · Taking Rights Seriously (1977)",
                        globalContextNote = "Dworkin's 'trump' model resembles US categorical free-speech protection, whereas European and Indian courts often treat rights as powerful 'optimization principles' weighed transparently through Proportionality.",
                        proScholarNote = "Notice the philosophical nuance: treating rights as trumps does not mean rights are absolute in every catastrophe; it means ordinary utilitarian convenience or popular prejudice can NEVER justify overriding them.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Negative civil liberties cost the government zero money, whereas only positive socioeconomic rights require public budgets.",
                            "Stephen Holmes and Cass Sunstein (The Cost of Rights, 1999) proved ALL rights cost money: negative rights to property, fair trials, and police restraint depend on publicly funded courts, prisons, registries, and trained officers."
                        ),
                        plainEnglishTakeaway = "Rights act as constitutional trumps so ordinary majority preferences or convenience cannot steamroll an individual's core dignity."
                    ),
                    StoryCard(
                        id = "cth_c_rig_3",
                        chapterLabel = "CHAPTER III · TRANSFORMATIVE SOCIOECONOMIC RIGHTS",
                        heading = "Grootboom & Article 21: Can Courts Enforce Housing and Health?",
                        dateStamp = "South Africa (2000) & India (1981 – Present)",
                        narrative = "Critics long argued courts lack the budget authority or technical expertise to enforce positive rights like housing or healthcare. Yet post-apartheid South Africa's Constitutional Court pioneered a disciplined middle road in Government of the Republic of South Africa v. Grootboom (2000). Reviewing Section 26's right to housing, the Court refused to hand individual houses on demand—which would distort budgets—but struck down the state's housing policy as constitutionally unreasonable because it lacked any emergency shelter plan for the most desperate.",
                        globalContextNote = "India's Supreme Court similarly expanded Article 21's 'Right to Life'—from Olga Tellis (livelihood) to Unni Krishnan (education, later codified as Article 21A)—bridging enforceable Fundamental Rights with Part IV Directive Principles.",
                        proScholarNote = "Constitutional scholar Mark Tushnet calls Grootboom's 'reasonableness review' a signature example of weak-form socioeconomic adjudication: courts enforce structural accountability and progressive realization without usurping legislative budgets.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Modern courts enforce socioeconomic rights not by writing state budgets themselves, but by requiring governments to adopt reasonable, inclusive plans for the vulnerable."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_rig_1",
                        prompt = "Order these defining milestones in modern rights theory chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_rig_o1", "Isaiah Berlin delivers Two Concepts of Liberty distinguishing negative and positive freedom", "1958"),
                            ChronologyEventItem("cth_rig_o2", "Ronald Dworkin publishes Taking Rights Seriously framing rights as political trumps", "1977"),
                            ChronologyEventItem("cth_rig_o3", "South Africa's Constitutional Court decides Grootboom enforcing reasonableness review over housing rights", "2000")
                        ),
                        historianExplanation = "Mid-century liberty debates evolved into Dworkin's anti-utilitarian rights theory and late-20th-century transformative socioeconomic jurisprudence."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_rig_2",
                        prompt = "Match each rights concept with its precise constitutional application.",
                        pairs = listOf(
                            ConceptPair("cth_rig_m1", "Negative Liberty", "Protecting an autonomous sphere free from state censorship, arrest, or coercion"),
                            ConceptPair("cth_rig_m2", "Rights as Trumps", "Blocking ordinary utilitarian majority preferences from overriding core individual dignity"),
                            ConceptPair("cth_rig_m3", "Grootboom Reasonableness Review", "Requiring a coherent state program for the most desperate without judicially drafting budgets")
                        ),
                        historianExplanation = "Understanding negative liberty, anti-utilitarian trumps, and reasonableness review clarifies how 21st-century courts balance freedom with social justice."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_rig_3",
                        prompt = "How did South Africa's Constitutional Court in Grootboom (2000) answer the classic objection that judges should not hijack legislative budgets?",
                        excerpt = "A programme that excludes a significant segment of society cannot be said to be reasonable. Those whose needs are the most urgent and whose ability to enjoy all rights therefore is most in peril must not be ignored.",
                        options = listOf(
                            "By declaring Section 26 housing rights completely non-justiciable and dismissing all future petitions",
                            "By ordering Parliament to abolish all defense spending and build immediate individual villas for every plaintiff",
                            "By declining to grant an immediate individualized house-on-demand entitlement while requiring the state's housing policy to include a reasonable emergency plan for the most destitute",
                            "By transferring all municipal tax collection authority directly to the Constitutional Court registry"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Grootboom preserved separation of powers by respecting budget trade-offs while insisting that constitutional reasonableness forbids completely abandoning people in desperate crisis.",
                        distractorNudges = mapOf(
                            0 to "Grootboom famously affirmed that socioeconomic rights in South Africa's Bill of Rights ARE directly justiciable.",
                            1 to "The Court explicitly rejected a 'minimum core' right to immediate house-on-demand delivery.",
                            3 to "The Court left fiscal allocation and program design with elected branches subject to constitutional reasonableness."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Two Concepts of Liberty", "Isaiah Berlin (1958)", "Foundational essay contrasting negative freedom from interference with positive self-mastery."),
                    HistorianSource("Taking Rights Seriously", "Ronald Dworkin (1977)", "Classic defense of individual constitutional rights as anti-utilitarian trumps."),
                    HistorianSource("Government of the Republic of South Africa v. Grootboom", "Constitutional Court of South Africa (2000)", "Global benchmark for judicial reasonableness review of socioeconomic rights.")
                )
            ),

            // ── LESSON 7 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m2_proportionality_test",
                eraId = "cth_mod2",
                orderInEra = 3,
                title = "The Proportionality Engine: Balancing Clashing Rights",
                subtitle = "Robert Alexy's 4-step structured test (Legitimate Aim, Suitability, Necessity, Balancing) from Germany and R. v. Oakes to India's Puttaswamy vs. US tiered scrutiny",
                region = "Proportionality & Balancing",
                dateLabel = "1958 – 2017 · Lüth, Oakes, Alexy & Puttaswamy",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When national security collides with digital privacy—or free speech collides with public safety—how do judges avoid making arbitrary gut-level choices?",
                overviewSummary = "Master the dominant analytical method of global constitutional law: Robert Alexy's four-stage Proportionality engine, Canada's Oakes Test, India's Puttaswamy privacy ruling, and why it differs sharply from US tiered scrutiny.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_prop_1",
                        chapterLabel = "CHAPTER I · THE FOUR-STEP ENGINE",
                        heading = "How Proportionality Disciplines Judicial Reasoning",
                        dateStamp = "Germany (1958) & Robert Alexy (1985)",
                        narrative = "Nearly every constitutional right occasionally collides with another right or an urgent public goal. Rather than pretending rights are absolute or letting judges balance by vague hunch, Germany's Federal Constitutional Court—later systematized by theorist Robert Alexy—forged a transparent four-step Proportionality engine. First, Legitimate Aim: does the law pursue a valid constitutional goal? Second, Suitability: is the measure rationally connected to that goal? Third, Necessity: is there a less rights-intrusive alternative? Fourth, Balancing stricto sensu: do the gains genuinely outweigh the harm to liberty?",
                        primarySourceQuote = "The greater the degree of non-satisfaction of, or detriment to, one principle, the greater must be the importance of satisfying the other.",
                        primarySourceAuthor = "Robert Alexy · A Theory of Constitutional Rights (1985)",
                        globalContextNote = "Adopted across the European Court of Human Rights, South Africa, Israel, Canada, Brazil, and India, Proportionality has become the shared 'lingua franca' of global constitutional adjudication.",
                        proScholarNote = "German jurisprudence calls Step 3 ('Necessity') the Least Restrictive Means test—meaning the state cannot use a sledgehammer to crack a nut when a targeted, less intrusive tool achieves the exact same public safety objective.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Proportionality forces governments to prove a rights-limiting law has a valid goal, actually works, uses the least intrusive method, and does not inflict disproportionate harm."
                    ),
                    StoryCard(
                        id = "cth_c_prop_2",
                        chapterLabel = "CHAPTER II · OAKES & PUTTASWAMY",
                        heading = "From Ottawa to New Delhi: A Culture of Justification",
                        dateStamp = "R. v. Oakes (1986) & Puttaswamy (2017)",
                        narrative = "Canada's Supreme Court gave the common-law world its crispest Proportionality template in R. v. Oakes (1986), interpreting Section 1 of the Charter's 'reasonable limits' clause to strike down a reverse-onus narcotics presumption. Three decades later, a nine-judge Indian Supreme Court bench in K. S. Puttaswamy (2017) embedded the exact four-stage Proportionality standard into India's Article 21 privacy jurisprudence—and later applied it to curb blanket Aadhaar linkage and indefinite internet shutdowns. South African scholar Etienne Mureinik hailed this shift as moving from a 'culture of authority' to a 'culture of justification.'",
                        primarySourceQuote = "The Court must be guided by the values and principles essential to a free and democratic society... respect for the inherent dignity of the human person.",
                        primarySourceAuthor = "Chief Justice Brian Dickson · R. v. Oakes (Supreme Court of Canada, 1986)",
                        globalContextNote = "In Anuradha Bhasin (2020), India's Supreme Court used Proportionality's Necessity prong to rule that indefinite telecom and internet blackouts violate constitutional freedom of speech and trade.",
                        proScholarNote = "Proportionality shifts the burden of proof onto the state: once a citizen shows a prima facie rights infringement, the government cannot hide behind bare 'national security' slogans—it must produce evidence satisfying every stage.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "From Canada's Oakes Test to India's Puttaswamy ruling, Proportionality demands hard state evidence rather than deference to official assertions."
                    ),
                    StoryCard(
                        id = "cth_c_prop_3",
                        chapterLabel = "CHAPTER III · PROPORTIONALITY VS. US TIERED SCRUTINY",
                        heading = "Categorical Rules vs. Structured Balancing",
                        dateStamp = "Comparative Constitutional Law",
                        narrative = "Unlike most democracies, the United States Supreme Court resists general Proportionality in favor of rigid 'tiered scrutiny' categories: Rational Basis (usually deferential to the state), Intermediate Scrutiny (gender), and Strict Scrutiny (race, core speech—famously 'strict in theory, fatal in fact'). Critics of Proportionality—like Justice Scalia and Jürgen Habermas—warn that balancing 'incommensurable' values risks diluting firm rights into mere policy trade-offs. Defenders reply that categorical tiers merely hide the real balancing behind rigid all-or-nothing labels.",
                        globalContextNote = "Scholars Vicki Jackson and Moshe Cohen-Eliya show that US courts actually do hidden balancing when deciding WHICH category a dispute falls into, whereas Proportionality puts the trade-off transparently on the table.",
                        proScholarNote = "Habermas's famous 'firewall' critique argues that turning rights from categorical Dworkinian trumps into weighable Alexy optimization principles threatens to collapse legal rights into utilitarian cost-benefit calculations.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Proportionality means judges simply split the difference 50-50 between the government and the citizen.",
                            "False: Proportionality is a strict sequential filter. If a law fails Step 1 (illegitimate aim), Step 2 (ineffective), or Step 3 (less intrusive option exists), the court strikes it down immediately without ever reaching Step 4 balancing."
                        ),
                        plainEnglishTakeaway = "US courts sort cases into rigid scrutiny tiers, while global Proportionality runs a transparent four-step filter—sparking debate over flexibility vs. firm firewalls."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_prop_1",
                        prompt = "Arrange these global milestones in Proportionality jurisprudence from earliest to latest.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_prop_o1", "Germany's Constitutional Court develops early proportionality balancing in Lüth and Apothekenurteil", "1958"),
                            ChronologyEventItem("cth_prop_o2", "Supreme Court of Canada codifies the common-law proportionality test in R. v. Oakes", "1986"),
                            ChronologyEventItem("cth_prop_o3", "Nine-judge Indian Supreme Court bench anchors privacy review in Proportionality in K. S. Puttaswamy", "2017")
                        ),
                        historianExplanation = "Born in postwar German administrative and constitutional law, Proportionality migrated through Canada's Oakes Test to become India's and the world's premier rights-review tool."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_prop_2",
                        prompt = "Match each stage of the four-step Proportionality test to the exact question judges ask.",
                        pairs = listOf(
                            ConceptPair("cth_prop_m1", "Suitability", "Is the challenged measure rationally capable of advancing its stated public goal?"),
                            ConceptPair("cth_prop_m2", "Necessity (Least Restrictive Means)", "Could a narrower, less rights-intrusive measure achieve the exact same public goal?"),
                            ConceptPair("cth_prop_m3", "Balancing Stricto Sensu", "Does the real-world gain to the public aim outweigh the severity of the rights infringement?")
                        ),
                        historianExplanation = "Each prong acts as an independent gate; a law that fails any earlier prong is struck down before final balancing is even needed."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_prop_3",
                        prompt = "What is Jürgen Habermas's core philosophical critique of Robert Alexy's Proportionality balancing?",
                        excerpt = "Once rights are assimilated to goods and values that must be weighed against one another, the firewall erected in legal discourse by a deontological understanding of legal norms collapses.",
                        options = listOf(
                            "That Proportionality gives courts too little power to strike down authoritarian emergency decrees",
                            "That converting firm rights into weighable optimization principles risks eroding their protective 'firewall' against utilitarian policy trade-offs",
                            "That Germany's Basic Law prohibits courts from examining legislative statutes altogether",
                            "That US Rational Basis scrutiny is identical to European Proportionality balancing"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Habermas worried that treating rights as weighable values rather than strict normative trumps could weaken absolute guarantees during periods of public panic.",
                        distractorNudges = mapOf(
                            0 to "Habermas actually feared courts might weaken rights by balancing them away, not that courts lacked review authority.",
                            2 to "Germany's Basic Law explicitly empowers the Federal Constitutional Court to exercise robust judicial review.",
                            3 to "US Rational Basis is highly deferential to legislatures, quite distinct from Proportionality's rigorous 4-step scrutiny."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("A Theory of Constitutional Rights", "Robert Alexy (1985 / trans. 2002)", "Definitive structural theory of constitutional rights as optimization principles and 4-step proportionality."),
                    HistorianSource("R. v. Oakes [1986] 1 S.C.R. 103", "Supreme Court of Canada (1986)", "Classic common-law formulation of Proportionality under Section 1 of the Canadian Charter."),
                    HistorianSource("Justice K. S. Puttaswamy (Retd.) v. Union of India", "Supreme Court of India (2017)", "Nine-judge landmark enshrining privacy and the four-prong proportionality test under Article 21.")
                )
            ),

            // ── LESSON 8 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m2_natural_positivism",
                eraId = "cth_mod2",
                orderInEra = 4,
                title = "Unjust Laws: Legal Positivism vs. Natural Law",
                subtitle = "H. L. A. Hart's Rule of Recognition, Gustav Radbruch's post-Nazi Formula, and the landmark 1958 Hart–Fuller debate on wicked statutes",
                region = "Positivism & Natural Law",
                dateLabel = "1946 – 1961 · Radbruch, Hart & Fuller",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When a tyranny passes a statute legalizing murder or persecution through valid legislative procedures, is that decree still 'law'—or does extreme injustice strip it of legal validity?",
                overviewSummary = "Enter jurisprudence's deepest moral courtroom: compare H. L. A. Hart's Legal Positivism and 'Rule of Recognition' against Gustav Radbruch's post-Nazi Formula and Lon Fuller's challenge in the famous 1958 Harvard Law Review debate.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_nat_1",
                        chapterLabel = "CHAPTER I · HART'S LEGAL POSITIVISM",
                        heading = "Separating What Law Is From What Law Ought to Be",
                        dateStamp = "H. L. A. Hart · 1958 – 1961",
                        narrative = "Legal Positivism—modernized by Oxford philosopher H. L. A. Hart in The Concept of Law (1961)—rests on a deceptively simple 'Separability Thesis': what counts as a valid law is a matter of social fact, NOT moral merit. Every legal system rests on a shared 'Rule of Recognition'—the social criteria officials use to identify valid enactments (such as 'passed by Parliament and assented to by the President'). Crucially, Hart was NOT defending blind obedience to tyranny; he argued that calling an evil statute 'valid law, yet too wicked to obey' keeps our moral judgment crystal-clear.",
                        primarySourceQuote = "The existence of law is one thing; its merit or demerit is another.",
                        primarySourceAuthor = "John Austin (1832), endorsed by H. L. A. Hart · Positivism and the Separation of Law and Morals (1958)",
                        globalContextNote = "Hart replaced 19th-century 'command theory' (law as gunman threats) with a sophisticated union of primary rules of conduct and secondary rules of recognition, change, and adjudication.",
                        proScholarNote = "Hart warned that declaring unjust statutes 'not law' risks romanticizing whatever IS labeled law—fostering dangerous complacency—whereas positivism reminds citizens that legal validity never settles our moral duty to resist injustice.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Legal positivists like H. L. A. Hart believe citizens have a moral duty to obey every validly enacted statute, even genocidal ones.",
                            "The exact opposite! Hart explicitly insisted that a law's formal validity NEVER implies moral obligation—saying 'this is law, but it is too iniquitous to be applied or obeyed' preserves sharper civic resistance."
                        ),
                        plainEnglishTakeaway = "Legal positivism identifies law by social rules of enactment—insisting citizens should openly judge and resist wicked laws rather than pretending they were never passed."
                    ),
                    StoryCard(
                        id = "cth_c_nat_2",
                        chapterLabel = "CHAPTER II · THE RADBRUCH FORMULA",
                        heading = "When Extreme Statutory Injustice Is No Law",
                        dateStamp = "Gustav Radbruch · Aug 1946",
                        narrative = "In 1946, shaken by German judges who had enforced Nazi racial decrees under the slogan 'law is law' (Gesetz ist Gesetz), former Weimar Justice Minister Gustav Radbruch published a five-page essay that reshaped global jurisprudence. Normally, Radbruch wrote, legal certainty requires applying even flawed statutes. Yet when a statute's contradiction with justice reaches an 'intolerable degree'—or deliberately denies human equality altogether—'statutory lawlessness' loses all legal nature. Germany's postwar Constitutional Court applied Radbruch's Formula both to Nazi informers and, in 1996, to East German Berlin Wall border-guard shootings.",
                        primarySourceQuote = "Where there is not even an attempt at justice, where equality, the core of justice, is deliberately betrayed in the issuance of positive law, then the statute is not merely 'flawed law', it lacks completely the very nature of law.",
                        primarySourceAuthor = "Gustav Radbruch · Statutory Lawlessness and Supra-Statutory Law (1946)",
                        globalContextNote = "The European Court of Human Rights upheld Germany's use of the Radbruch Formula in Streletz, Kessler and Krenz v. Germany (2001) to convict former East German leaders for shoot-to-kill border orders.",
                        proScholarNote = "Notice Radbruch's surgical restraint: he did NOT invite judges to nullify every mildly unfair tax statute. Only extreme, intolerable injustice ('disavowal' or 'intolerability' thresholds) overrides legal certainty.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Radbruch's Formula holds that while ordinary imperfect laws remain binding for certainty, extreme atrocities written into statutes forfeit their claim to be law at all."
                    ),
                    StoryCard(
                        id = "cth_c_nat_3",
                        chapterLabel = "CHAPTER III · THE 1958 HART–FULLER DEBATE",
                        heading = "The Grudge Informer & The Soul of Legality",
                        dateStamp = "Harvard Law Review · Feb 1958",
                        narrative = "In 1944, a German wife wishing to rid herself of her soldier husband denounced him to Nazi authorities for criticizing Hitler privately under a 1934 statute; he was sentenced to death (later sent to the front) and survived. After WWII, West German courts prosecuted her for unlawful deprivation of liberty—triggering the legendary 1958 Hart–Fuller debate. Hart argued postwar Germany should have enacted a candid, narrow retroactive statute to punish her rather than pretending the Nazi statute never existed; Fuller replied that Nazi secret decrees and retroactive terror had ALREADY destroyed law's inner morality.",
                        globalContextNote = "The Nuremberg Trials (1945–46) wrestled with the exact same legal dilemma—prosecuting 'crimes against humanity' even when perpetrators claimed full compliance with domestic Nazi statutes.",
                        proScholarNote = "Modern jurisprudence largely bridged the impasse through written bills of rights and constitutional supremacy: by incorporating human dignity directly into the Rule of Recognition (as in Germany's Art. 1 or India's Art. 13), 'inclusive legal positivism' lets courts invalidate unjust statutes as unconstitutional law.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "The Hart–Fuller debate forced modern democracies to embed human rights directly inside written constitutions so judges never again face a gulf between valid statute and basic humanity."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_nat_1",
                        prompt = "Sequence these landmark texts in the Positivism vs. Natural Law debate.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_nat_o1", "Gustav Radbruch publishes his post-Nazi Formula on 'statutory lawlessness'", "1946"),
                            ChronologyEventItem("cth_nat_o2", "H. L. A. Hart and Lon Fuller clash over the Grudge Informer case in Harvard Law Review", "1958"),
                            ChronologyEventItem("cth_nat_o3", "H. L. A. Hart publishes The Concept of Law introducing the Rule of Recognition", "1961")
                        ),
                        historianExplanation = "Postwar reckoning with Nazi statutes catalyzed Radbruch's 1946 Formula, the 1958 Hart–Fuller exchange, and Hart's 1961 masterwork."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_nat_2",
                        prompt = "Match each jurisprudential concept with its exact analytical meaning.",
                        pairs = listOf(
                            ConceptPair("cth_nat_m1", "Rule of Recognition", "The shared social standard officials use to identify which enactments count as valid law"),
                            ConceptPair("cth_nat_m2", "Radbruch Formula", "Extreme, intolerable statutory injustice forfeits legal validity despite formal enactment"),
                            ConceptPair("cth_nat_m3", "Separability Thesis", "The positivist claim that legal validity is conceptually distinct from moral merit")
                        ),
                        historianExplanation = "These three ideas anchor the modern philosophy of law and explain why postwar constitutions embed human dignity directly into supreme positive law."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_nat_3",
                        prompt = "In the 1958 Hart–Fuller debate over the Nazi-era 'Grudge Informer,' why did H. L. A. Hart prefer an openly retroactive postwar statute over declaring the 1934 Nazi law void ab initio?",
                        excerpt = "Odious as retrospective criminal legislation and punishment may be, to have pursued it openly in this case would at least have had the merits of candour.",
                        options = listOf(
                            "Because Hart believed the Grudge Informer had acted morally and deserved full acquittal",
                            "Because Hart feared that pretending validly enacted Nazi statutes were 'never law' conceals a hard moral dilemma between two evils—leaving an atrocity unpunished versus sacrificing non-retroactivity",
                            "Because Hart rejected the existence of international human rights tribunals like Nuremberg",
                            "Because Hart argued German courts lacked a Rule of Recognition after 1945"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Hart valued moral candor: facing the clash between punishing an evil act and honoring prospectivity openly via legislation forces democratic lawmakers to weigh the sacrifice transparently rather than hiding it behind natural-law fictions.",
                        distractorNudges = mapOf(
                            0 to "Hart explicitly agreed the informer's act was monstrous and recognized the compelling moral case for punishing her.",
                            2 to "Hart's argument centered on conceptual candor inside domestic legal philosophy, not rejecting accountability for Nazi crimes.",
                            3 to "Postwar West Germany had an explicit constitutional Rule of Recognition under the 1949 Basic Law."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Statutory Lawlessness and Supra-Statutory Law", "Gustav Radbruch (1946)", "Post-WWII treatise articulating the Radbruch Formula against extreme statutory injustice."),
                    HistorianSource("Positivism and the Separation of Law and Morals & Positivism and Fidelity to Law", "H. L. A. Hart & Lon L. Fuller (1958)", "The landmark 1958 Harvard Law Review exchange over Nazi statutes and legal fidelity."),
                    HistorianSource("The Concept of Law", "H. L. A. Hart (1961)", "Modern foundation of analytical legal positivism and the Rule of Recognition.")
                )
            )
        )
    )
}

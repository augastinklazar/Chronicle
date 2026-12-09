package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object ConstitutionalTheoryModules3And4 {

    val module3 = HistoricalEra(
        id = "cth_mod3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Stress Tests of Liberty",
        subtitle = "Emergency Powers, Speech, Property & Due Process",
        dateRange = "1859 – 2015",
        bannerResId = null,
        artifactName = "Schmitt–Kelsen Emergency Folio & Brandenburg Standard",
        artifactOrigin = "Berlin, Washington & New Delhi · 1931 – 1969",
        artifactDescription = "Where constitutional principles meet existential pressure: Carl Schmitt vs. Hans Kelsen on emergency decrees, Mill and Brandenburg on speech bounds, ancient natural-justice canons, and Rawls's Veil of Ignorance.",
        lessons = listOf(
            // ── LESSON 9 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m3_emergency_exception",
                eraId = "cth_mod3",
                orderInEra = 1,
                title = "States of Exception: Schmitt, Kelsen & Emergency Powers",
                subtitle = "Carl Schmitt's sovereign exception, Hans Kelsen's constitutional guardian, and Bruce Ackerman's supermajoritarian escalator",
                region = "Rule of Law & Legality",
                dateLabel = "1922 – 2004 · Schmitt, Kelsen & Ackerman",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When war, terrorism, or a sudden catastrophe strikes, can constitutional law truly bind emergency powers—or does crisis always hand ultimate sovereignty to whoever holds the sword?",
                overviewSummary = "Confront constitutional law's ultimate stress test: Carl Schmitt's famous provocation on the 'state of exception,' Hans Kelsen's defense of constitutional courts as legal guardians, and modern sunset architectures like Bruce Ackerman's supermajoritarian escalator.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_emg_1",
                        chapterLabel = "CHAPTER I · SCHMITT'S PROVOCATION",
                        heading = "Sovereign Is He Who Decides on the Exception",
                        dateStamp = "Carl Schmitt · 1922 & 1931",
                        narrative = "Opening Political Theology (1922) with the most chilling sentence in 20th-century legal theory, German jurist Carl Schmitt declared: 'Sovereign is he who decides on the exception.' Normal laws, Schmitt argued, can never predict every existential emergency—from sudden invasion to economic collapse. Therefore, whoever holds the power to declare a crisis and suspend ordinary rights reveals where true sovereignty actually lives. During Weimar Germany's collapse, Schmitt invoked Article 48 to argue that the President—not a Constitutional Court—must serve as 'Guardian of the Constitution.'",
                        primarySourceQuote = "Sovereign is he who decides on the exception.",
                        primarySourceAuthor = "Carl Schmitt · Political Theology (1922)",
                        globalContextNote = "Schmitt's later alignment with the Nazi regime became history's starkest warning: unchecked 'exception' powers routinely swallow normal constitutionalism from the inside.",
                        proScholarNote = "Constitutional scholar David Dyzenhaus calls unchecked emergency zones 'legal grey holes'—spaces that keep the outward facade of statutes and review boards while draining away real judicial restraint.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Constitutions should forbid emergency powers completely so executives can never abuse them.",
                            "Total textual silence often backfires: during real crises, leaders simply act extra-legally without boundaries. Disciplined constitutions instead bring emergencies INSIDE the law—with strict triggers, non-derogable rights, and rapid legislative expiry."
                        ),
                        plainEnglishTakeaway = "Carl Schmitt warned that crises test who really rules—making unchecked emergency decrees the fastest pathway to permanent dictatorship."
                    ),
                    StoryCard(
                        id = "cth_c_emg_2",
                        chapterLabel = "CHAPTER II · KELSEN'S GUARDIAN",
                        heading = "Taming Crises Inside Higher Constitutional Law",
                        dateStamp = "Hans Kelsen · 1931",
                        narrative = "In 1931, Austrian jurist Hans Kelsen delivered a devastating rebuttal to Schmitt: trusting the executive to police its own emergency decrees violates the oldest rule of justice—no one should be judge in their own cause. Because the executive has the strongest incentive to exaggerate threats and prolong extraordinary powers, only an independent Constitutional Court standing outside electoral command can lawfully guard constitutional boundaries. Even in grave danger, Kelsen insisted, state authority remains a creature of legal norms—never naked personal will.",
                        primarySourceQuote = "Nobody can be judge in his own cause... the political function of the constitution is to set legal limits to the exercise of power.",
                        primarySourceAuthor = "Hans Kelsen · Who Should Be the Guardian of the Constitution? (1931)",
                        globalContextNote = "Post-1945 constitutionalism overwhelmingly sided with Kelsen: India's 44th Amendment (1978) permanently barred suspending Articles 20 and 21 even during national emergencies, and South Africa's Section 37 embeds non-derogable rights tables.",
                        proScholarNote = "International law reinforces Kelsen's model via Article 4 of the International Covenant on Civil and Political Rights (ICCPR), forbidding states from ever suspending the right to life, ban on torture, or ban on retroactive criminal punishment during public emergencies.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Hans Kelsen proved an executive cannot guard the constitution against itself—independent courts and non-derogable rights must stay active even during emergencies."
                    ),
                    StoryCard(
                        id = "cth_c_emg_3",
                        chapterLabel = "CHAPTER III · THE SUPERMAJORITARIAN ESCALATOR",
                        heading = "How Sunset Clauses Stop Temporary Crises Becoming Permanent",
                        dateStamp = "Bruce Ackerman · 2004",
                        narrative = "Even with courts watching, emergency statutes tend to become permanent once fear settles into habit. Yale scholar Bruce Ackerman proposed an ingenious constitutional design inspired by South Africa's 1996 charter: the 'Supermajoritarian Escalator.' An executive may declare an emergency unilaterally for just one week; extending it to two months requires 50% of Parliament, the next renewal requires 60%, then 70%, and soon 80%. As panic cools, minority opposition parties gain an automatic veto—forcing emergency decrees to expire naturally unless genuine cross-party danger persists.",
                        globalContextNote = "South Africa's Section 37(2) already applies a real-world escalator: initial emergency declarations last 21 days, first renewals require a simple Assembly majority, and every subsequent renewal demands a 60% supermajority.",
                        proScholarNote = "Contrast Ackerman's statutory-escalator model with Oren Gross's 'Extra-Legal Measures' model (2003), which urges officials to break law openly only in ticking-bomb catastrophes and throw themselves on public ratification—sparking intense debate over keeping normal law uncontaminated.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "A supermajoritarian escalator lets states act fast in sudden crises while requiring ever-larger parliamentary majorities to keep emergency powers alive."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_emg_1",
                        prompt = "Sequence these pivotal interventions in emergency-powers constitutionalism.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_emg_o1", "Carl Schmitt publishes Political Theology arguing sovereignty lies in deciding the exception", "1922"),
                            ChronologyEventItem("cth_emg_o2", "Hans Kelsen answers Schmitt, defending an independent Constitutional Court as guardian", "1931"),
                            ChronologyEventItem("cth_emg_o3", "Bruce Ackerman proposes the 'supermajoritarian escalator' to force emergency sunsetting", "2004")
                        ),
                        historianExplanation = "Emergency constitutionalism evolved from Schmitt's Weimar challenge to Kelsen's judicial defense to modern escalating sunset designs."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_emg_2",
                        prompt = "Match each emergency-powers doctrine with its exact institutional mechanism.",
                        pairs = listOf(
                            ConceptPair("cth_emg_m1", "State of Exception", "Schmitt's claim that existential crises expose sovereign discretion beyond written norms"),
                            ConceptPair("cth_emg_m2", "Non-Derogable Rights", "Core protections—like freedom from torture and Art. 20–21—that can NEVER be suspended"),
                            ConceptPair("cth_emg_m3", "Supermajoritarian Escalator", "Rising parliamentary thresholds (50% → 60% → 70% → 80%) required for each emergency renewal")
                        ),
                        historianExplanation = "Modern democracies combine non-derogable rights floors with escalating legislative sunsets to prevent crises from normalizing autocracy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_emg_3",
                        prompt = "Why did Hans Kelsen reject Carl Schmitt's proposal to make the Weimar President the sole 'Guardian of the Constitution'?",
                        excerpt = "Nobody can be judge in his own cause... the political function of the constitution is to set legal limits to the exercise of power.",
                        options = listOf(
                            "Because Kelsen believed presidents should be chosen by hereditary monarchy rather than election",
                            "Because the executive is the branch most likely to exceed emergency authority—making self-policing a direct violation of impartiality",
                            "Because Kelsen wanted to abolish written constitutions and rely purely on common-law custom",
                            "Because Kelsen argued emergency powers should never expire once declared"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Kelsen applied the classic natural-justice principle against self-judging: because executive decrees are the very acts needing constitutional scrutiny, an independent court must serve as guardian.",
                        distractorNudges = mapOf(
                            0 to "Kelsen was a committed democratic republican who drafted Austria's 1920 parliamentary republic.",
                            2 to "Kelsen pioneered formal written constitutional supremacy enforced by specialized constitutional courts.",
                            3 to "Kelsen sought strict legal limits and restoration of normal constitutional order, not permanent exceptions."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Political Theology", "Carl Schmitt (1922)", "Classic challenge arguing that existential emergencies expose sovereign decision beyond legal norms."),
                    HistorianSource("Who Should Be the Guardian of the Constitution?", "Hans Kelsen (1931)", "Foundational defense of constitutional courts against unchecked executive emergency power."),
                    HistorianSource("The Emergency Constitution", "Bruce Ackerman (2004)", "Yale Law Journal blueprint for the supermajoritarian escalator and time-limited crisis powers.")
                )
            ),

            // ── LESSON 10 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m3_free_speech_limits",
                eraId = "cth_mod3",
                orderInEra = 2,
                title = "Free Speech, Harm & The Boundaries of Expression",
                subtitle = "John Stuart Mill's Harm Principle, Brandenburg's imminent lawless action, and Indian/European dignity bounds from Article 19(2) to Shreya Singhal",
                region = "Proportionality & Balancing",
                dateLabel = "1859 – 2015 · Mill, Brandenburg & Shreya Singhal",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Where exactly does fearless democratic speech end and punishable incitement begin—and why do the United States, Europe, and India draw that line in different places?",
                overviewSummary = "Compare the great philosophical and judicial boundaries of expression: John Stuart Mill's Harm Principle, US Brandenburg v. Ohio (1969), European dignity-based hate-speech rules, and India's landmark Shreya Singhal (2015) ruling against vague censorship.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_sp_1",
                        chapterLabel = "CHAPTER I · MILL'S HARM PRINCIPLE",
                        heading = "Why Suppressing Dissent Impoverishes Truth",
                        dateStamp = "John Stuart Mill · 1859",
                        narrative = "In On Liberty (1859), philosopher John Stuart Mill argued that silencing a minority opinion robs humanity twice: if the censored view is right, society loses truth; even if it is wrong, society loses the lively clash that keeps truth from decaying into 'dead dogma.' Mill drew a crisp liberal boundary—the 'Harm Principle': the only legitimate reason society may coerce an individual's speech or conduct is to prevent concrete harm to others, never merely to spare officials embarrassment or enforce conventional offense.",
                        primarySourceQuote = "The only purpose for which power can be rightfully exercised over any member of a civilized community, against his will, is to prevent harm to others.",
                        primarySourceAuthor = "John Stuart Mill · On Liberty (1859)",
                        globalContextNote = "Justice Oliver Wendell Holmes later translated Mill's epistemic defense into US jurisprudence in Abrams v. United States (1919), coining the famous 'free trade in ideas' marketplace metaphor.",
                        proScholarNote = "Even Mill drew an immediate-incitement boundary: printing an essay attacking corn-dealers as starvers of the poor must remain free, whereas shouting that exact claim before an angry mob outside a corn-dealer's house crosses into punishable harm.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Mill's Harm Principle protects unpopular ideas unless expression causes direct, concrete harm to others rather than mere offense."
                    ),
                    StoryCard(
                        id = "cth_c_sp_2",
                        chapterLabel = "CHAPTER II · BRANDENBURG VS. DIGNITY BOUNDS",
                        heading = "Imminent Lawless Action vs. European & Indian Limits",
                        dateStamp = "Brandenburg (1969) & Comparative Free Speech",
                        narrative = "Global democracies draw speech boundaries along two major tracks. In Brandenburg v. Ohio (1969), the US Supreme Court set the world's most speech-protective bar: even hateful or radical advocacy is protected unless directed to inciting 'imminent lawless action' and likely to produce it. By contrast, Germany's Basic Law (Art. 5), Canada, and India's Article 19(2) balance expression against human dignity, public order, and fraternity—restricting incitement to hatred or communal violence while requiring restrictions to stay narrowly proportionate.",
                        primarySourceQuote = "The constitutional guarantees of free speech and free press do not permit a State to forbid or proscribe advocacy... except where such advocacy is directed to inciting or producing imminent lawless action and is likely to incite or produce such action.",
                        primarySourceAuthor = "Supreme Court of the United States · Brandenburg v. Ohio (1969)",
                        globalContextNote = "Jeremy Waldron (The Harm in Hate Speech, 2012) defends European dignity-based restrictions as protecting vulnerable minorities' equal civic standing—not merely shielding hurt feelings.",
                        proScholarNote = "Notice how Indian jurisprudence bridges both worlds: in Ram Manohar Lohia (1960), the Supreme Court sharply separated 'law and order' (minor ripples) from 'public order' (deep community disruption), forbidding governments from using trivial disturbances to censor criticism.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Any democratic restriction on speech automatically violates free-speech constitutionalism.",
                            "Even the United States bars true threats, defamation, fraud, and imminent incitement. What defines democratic free-speech law is not zero limits, but clear, narrow, non-arbitrary standards policed by independent courts."
                        ),
                        plainEnglishTakeaway = "The US protects speech right up to imminent violence (Brandenburg), whereas Europe and India balance speech proportionately against dignity and public order."
                    ),
                    StoryCard(
                        id = "cth_c_sp_3",
                        chapterLabel = "CHAPTER III · SHREYA SINGHAL & VAGUENESS",
                        heading = "Why Vague Censorship Laws Chill Whole Democracies",
                        dateStamp = "Supreme Court of India · 24 Mar 2015",
                        narrative = "Even where a constitution permits reasonable restrictions, vague laws destroy freedom by creating a 'chilling effect': when citizens cannot tell what counts as illegal, they self-censor lawful political criticism to avoid arrest. In Shreya Singhal v. Union of India (2015), India's Supreme Court struck down Section 66A of the Information Technology Act—which criminalized 'grossly offensive' or 'annoying' online posts. Drawing a crystal-clear line between Discussion, Advocacy, and Incitement, the bench held that ONLY incitement to public disorder may be curbed under Article 19(2).",
                        globalContextNote = "Shreya Singhal also established key intermediary-liability safeguards, ruling that digital platforms need take down content only upon receiving a formal court order or lawful government directive—shielding online speech from private hecklers' vetoes.",
                        proScholarNote = "Notice how the Void-for-Vagueness doctrine connects directly back to Lon Fuller's Clarity canon (Module I): vague speech statutes hand police boundless discretion to arrest satirists and journalists selectively.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Shreya Singhal proved that vague speech bans like 'annoying' or 'offensive' fail constitutional muster because they chill lawful discussion and advocacy."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_sp_1",
                        prompt = "Order these landmark milestones in free-speech jurisprudence chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_sp_o1", "John Stuart Mill publishes On Liberty formulating the Harm Principle", "1859"),
                            ChronologyEventItem("cth_sp_o2", "US Supreme Court establishes the 'imminent lawless action' test in Brandenburg v. Ohio", "1969"),
                            ChronologyEventItem("cth_sp_o3", "India's Supreme Court strikes down Section 66A for vagueness in Shreya Singhal", "2015")
                        ),
                        historianExplanation = "Mill's 19th-century liberal defense inspired 20th-century incitement tests like Brandenburg and 21st-century digital-speech rulings like Shreya Singhal."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_sp_2",
                        prompt = "Match each free-speech doctrine with its precise constitutional rule.",
                        pairs = listOf(
                            ConceptPair("cth_sp_m1", "Harm Principle", "State coercion is justified solely to prevent concrete harm to others, not offense"),
                            ConceptPair("cth_sp_m2", "Brandenburg Standard", "Advocacy stays protected unless directed to and likely to produce imminent lawless action"),
                            ConceptPair("cth_sp_m3", "Vagueness & Chilling Effect", "Overbroad words like 'annoying' void a speech statute because citizens self-censor lawful critique")
                        ),
                        historianExplanation = "Together these three tools explain how courts separate protected dissent and advocacy from punishable incitement."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_sp_3",
                        prompt = "In Shreya Singhal v. Union of India (2015), what three-stage doctrinal distinction did the Supreme Court use to invalidate Section 66A of the IT Act?",
                        excerpt = "There are three concepts which are fundamental in understanding the reach of this most basic of human rights. The first is discussion, the second is advocacy, and the third is incitement.",
                        options = listOf(
                            "That online speech enjoys zero protection under Article 19(1)(a) compared to printed newspapers",
                            "That discussion and even unpopular advocacy remain constitutionally protected, and state restriction under Article 19(2) begins only when speech crosses into incitement",
                            "That police stations may arrest online critics whenever two citizens file a complaint of personal annoyance",
                            "That India adopted the US First Amendment verbatim and abolished Article 19(2) altogether"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Justice Rohinton Nariman's opinion held that discussion and advocacy—however unpopular or annoying—sit at the heart of Article 19(1)(a); only incitement proximately linked to Article 19(2) grounds may be restricted.",
                        distractorNudges = mapOf(
                            0 to "Shreya Singhal emphatically affirmed full Article 19(1)(a) protection for digital and internet expression.",
                            2 to "Criminalizing subjective 'annoyance' was the exact overbroad flaw that caused Section 66A to be struck down.",
                            3 to "The Court explicitly upheld Article 19(2)'s enumerated grounds while insisting statutes stay narrowly tailored and non-vague."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("On Liberty", "John Stuart Mill (1859)", "Foundational philosophical defense of free expression and the Harm Principle."),
                    HistorianSource("Brandenburg v. Ohio, 395 U.S. 444", "Supreme Court of the United States (1969)", "Establishes the modern 'imminent lawless action' constitutional standard."),
                    HistorianSource("Shreya Singhal v. Union of India (2015) 5 SCC 1", "Supreme Court of India (2015)", "Landmark digital free-speech verdict striking down Section 66A for vagueness and chilling effect.")
                )
            ),

            // ── LESSON 11 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m3_due_process_criminal",
                eraId = "cth_mod3",
                orderInEra = 3,
                title = "Natural Justice, Due Process & Criminal Restraints",
                subtitle = "Nemo judex in causa sua, audi alteram partem, procedural vs. substantive due process, presumption of innocence, and bans on retroactive punishment",
                region = "Rule of Law & Legality",
                dateLabel = "1610 – Present · Bonham's Case to Modern Due Process",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Even when prosecutors feel 100% certain a suspect is guilty, why do constitutional courts insist on strict hearings, neutral judges, and zero retroactive crimes?",
                overviewSummary = "Explore the procedural bedrock of personal liberty: the two ancient Latin pillars of Natural Justice, the distinction between procedural and substantive due process, and non-derogable criminal restraints guarding against state railroading.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_dp_1",
                        chapterLabel = "CHAPTER I · TWO PILLARS OF NATURAL JUSTICE",
                        heading = "No Bias & The Right to Be Heard",
                        dateStamp = "Dr. Bonham's Case (1610) & Common Law",
                        narrative = "Long before modern bills of rights, common-law courts distilled procedural fairness into two universal Latin rules of 'Natural Justice.' First, nemo judex in causa sua: nobody may serve as judge in their own cause—forbidding financial, personal, or institutional bias (even the appearance of bias taints justice). Second, audi alteram partem: hear the other side—meaning no state agency, university, or court may strip your liberty, livelihood, or license without giving advance notice of charges and a fair chance to respond.",
                        primarySourceQuote = "Justice should not only be done, but should manifestly and undoubtedly be seen to be done.",
                        primarySourceAuthor = "Lord Hewart CJ · R v. Sussex Justices, ex parte McCarthy (1924)",
                        globalContextNote = "In A. K. Kraipak v. Union of India (1969), India's Supreme Court dissolved the old wall between 'administrative' and 'judicial' acts, ruling that natural justice binds executive selection boards and regulators just as strictly as courts.",
                        proScholarNote = "Modern administrative law adds a third pillar—'reasoned decisions' (speaking orders): officials must record written reasons explaining why they ruled against a citizen so appellate courts can review fairness meaningfully.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Natural justice demands two basics in every state decision: an unbiased decision-maker and a genuine chance for the affected person to be heard."
                    ),
                    StoryCard(
                        id = "cth_c_dp_2",
                        chapterLabel = "CHAPTER II · PROCEDURAL VS. SUBSTANTIVE DUE PROCESS",
                        heading = "Fair Steps vs. Fair Law Itself",
                        dateStamp = "US 5th/14th Amendments & Maneka Gandhi (1978)",
                        narrative = "Constitutional jurists draw a vital line between two faces of Due Process. 'Procedural Due Process' inspects HOW the state acts: did authorities follow fair notice, legal counsel, public hearings, and neutral adjudication? 'Substantive Due Process' goes deeper and inspects WHAT the law itself commands: even if Parliament follows spotless procedures, is the underlying deprivation of liberty arbitrary, cruel, or fundamentally unfair? India's Supreme Court famously crossed this bridge in Maneka Gandhi (1978), holding Article 21 procedures must be 'fair, just, and reasonable.'",
                        primarySourceQuote = "The procedure cannot be arbitrary, unfair or unreasonable... it must answer the test of reasonableness.",
                        primarySourceAuthor = "Justice P. N. Bhagwati · Maneka Gandhi v. Union of India (1978)",
                        globalContextNote = "Compare how Germany achieves the same protection without using the phrase 'substantive due process': the Basic Law's Rechtsstaat (rule-of-law state) clause plus Proportionality directly voids arbitrary liberty deprivations.",
                        proScholarNote = "While substantive due process protected privacy and personal autonomy in rulings like Loving v. Virginia (1967) and Puttaswamy (2017), critics recall its controversial use in Lochner (1905) to strike down worker safety laws—underscoring the need for disciplined doctrinal criteria.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Criminal due-process safeguards are mere 'technical loopholes' invented to help guilty criminals escape punishment.",
                            "Due process is the exact mechanism that separates the innocent from the guilty: without presumption of innocence, impartial judges, and bans on coerced confessions, the state can railroad political dissidents and innocent citizens with zero check."
                        ),
                        plainEnglishTakeaway = "Procedural due process guarantees fair hearings and notice; substantive due process prevents the state from enacting arbitrary or oppressive laws behind neat procedures."
                    ),
                    StoryCard(
                        id = "cth_c_dp_3",
                        chapterLabel = "CHAPTER III · CRIMINAL CONSTITUTIONAL RESTRAINTS",
                        heading = "Presumption of Innocence, Ex Post Facto & Double Jeopardy",
                        dateStamp = "Beccaria (1764) to Modern Criminal Charters",
                        narrative = "Because criminal law wields the state's heaviest weapon—imprisonment and stigma—constitutions lock four iron criminal restraints beyond ordinary majority repeal. First, presumption of innocence until proven guilty beyond reasonable doubt. Second, nulla poena sine lege—banning ex post facto criminal laws that punish yesterday's lawful act retroactively. Third, banning double jeopardy so the state cannot repeatedly prosecute an acquitted citizen until winning. Fourth, the privilege against self-incrimination—stopping police from using torture or coercion to manufacture confessions.",
                        globalContextNote = "Article 20 of India's Constitution and the US Fifth Amendment codify all three structural restraints—ex post facto protection, double jeopardy, and self-incrimination—and India's 44th Amendment made Article 20 non-suspendable even in war.",
                        proScholarNote = "Cesare Beccaria's Enlightenment classic On Crimes and Punishments (1764) pioneered these principles, demonstrating that secret accusations, judicial torture, and retroactive penalties destroy both human dignity and public trust in law.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Constitutional criminal limits—no retroactive crimes, no double jeopardy, no forced confessions, and presumption of innocence—keep prosecution from becoming persecution."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_dp_1",
                        prompt = "Order these foundational milestones in due process and natural justice chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_dp_o1", "Cesare Beccaria publishes On Crimes and Punishments condemning torture and arbitrary punishment", "1764"),
                            ChronologyEventItem("cth_dp_o2", "Lord Hewart declares justice must manifestly 'be seen to be done' in Sussex Justices", "1924"),
                            ChronologyEventItem("cth_dp_o3", "India's Supreme Court infuses substantive fairness into Article 21 in Maneka Gandhi", "1978")
                        ),
                        historianExplanation = "Enlightenment criminal reform laid the groundwork for modern common-law bias rules and substantive due process."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_dp_2",
                        prompt = "Match each Latin or constitutional due-process rule with its exact protection.",
                        pairs = listOf(
                            ConceptPair("cth_dp_m1", "Nemo Judex in Causa Sua", "No person with personal, financial, or institutional bias may judge a dispute"),
                            ConceptPair("cth_dp_m2", "Audi Alteram Partem", "Every person facing adverse state action has a right to prior notice and a fair hearing"),
                            ConceptPair("cth_dp_m3", "Ban on Ex Post Facto Laws", "The state may never criminalize or increase punishment retroactively for past lawful conduct")
                        ),
                        historianExplanation = "These three rules form the non-negotiable grammar of fair adjudication across every constitutional democracy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_dp_3",
                        prompt = "Why did Lord Hewart emphasize in R v. Sussex Justices (1924) that justice must not only be done, but 'manifestly and undoubtedly be seen to be done'?",
                        excerpt = "A long line of cases shows that it is not merely of some importance but is of fundamental importance that justice should not only be done, but should manifestly and undoubtedly be seen to be done.",
                        options = listOf(
                            "Because courts must broadcast all private jury deliberations on live television",
                            "Because even a reasonable suspicion of bias destroys public confidence in judicial impartiality—so a decision is invalid if a biased party participated, even without proving actual corruption",
                            "Because judges are prohibited from writing reasoned explanations for criminal verdicts",
                            "Because natural justice applies solely to royal impeachments and never to administrative boards"
                        ),
                        correctIndex = 1,
                        historianExplanation = "The 'reasonable apprehension of bias' test protects institutional legitimacy: citizens cannot read a judge's private mind, so eliminating visible conflicts of interest is essential to nemo judex in causa sua.",
                        distractorNudges = mapOf(
                            0 to "Sussex Justices concerned a conflicted court clerk retiring with magistrates, not media broadcasts.",
                            2 to "Written reasoned orders actually strengthen visible fairness rather than violating it.",
                            3 to "Cases like Ridge v. Baldwin (1964) and A. K. Kraipak (1969) applied natural justice broadly across administrative decisions."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("On Crimes and Punishments", "Cesare Beccaria (1764)", "Enlightenment foundation of presumption of innocence, legality, and abolition of torture."),
                    HistorianSource("R v. Sussex Justices, ex parte McCarthy [1924] 1 KB 256", "King's Bench Division (1924)", "Classic articulation of the rule against apparent bias (nemo judex in causa sua)."),
                    HistorianSource("Maneka Gandhi v. Union of India (1978) 1 SCC 248", "Supreme Court of India (1978)", "Unites procedural and substantive fairness under Article 21 due process.")
                )
            ),

            // ── LESSON 12 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m3_property_equality",
                eraId = "cth_mod3",
                orderInEra = 4,
                title = "Property, Redistribution & Rawls's Veil of Ignorance",
                subtitle = "Lockean property vs. John Rawls's Difference Principle, the US Lochner era, and India's 44th Amendment shift to Article 300A",
                region = "Rights & Liberty Theory",
                dateLabel = "1689 – 1978 · Locke, Lochner, Rawls & Article 300A",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When a democratic government passes land reform, minimum-wage laws, or progressive taxation, is it honoring equal justice—or violating citizens' constitutional right to property?",
                overviewSummary = "Navigate constitutional theory's fiercest economic collision: compare John Locke's labor-mixed property rights and the US Lochner era against John Rawls's Veil of Ignorance and India's 44th Amendment balancing property under Article 300A.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_prp_1",
                        chapterLabel = "CHAPTER I · LOCKE & THE LOCHNER ERA",
                        heading = "When Property Rights Blocked Social Legislation",
                        dateStamp = "Locke (1689) & Lochner v. New York (1905)",
                        narrative = "John Locke anchored property in human labor: by mixing work with nature, individuals earn pre-political title that the state exists to protect—meaning governments cannot seize land without lawful 'eminent domain' and fair compensation. Yet taken to extremes, rigid economic rights can paralyze democratic reform. In Lochner v. New York (1905), the US Supreme Court struck down a New York law capping bakery workers' hours at 60 per week, inventing an unenumerated 'freedom of contract' under due process—triggering Justice Oliver Wendell Holmes's iconic dissent that constitutions do not enact laissez-faire economic theory.",
                        primarySourceQuote = "The Fourteenth Amendment does not enact Mr. Herbert Spencer's Social Statics... a constitution is not intended to embody a particular economic theory.",
                        primarySourceAuthor = "Justice Oliver Wendell Holmes Jr. · Dissent in Lochner v. New York (1905)",
                        globalContextNote = "The US Supreme Court finally buried the Lochner era in West Coast Hotel v. Parrish (1937), upholding minimum-wage protections and ending three decades of judicial invalidation of New Deal labor laws.",
                        proScholarNote = "Constitutional theorists use 'Lochnerism' today as cautionary shorthand for courts mistaking their own preferred economic ideology for binding constitutional mandates.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "While fair protection against arbitrary seizure secures stability, the Lochner era showed how absolutist property doctrines can block democratic worker protections."
                    ),
                    StoryCard(
                        id = "cth_c_prp_2",
                        chapterLabel = "CHAPTER II · RAWLS'S VEIL OF IGNORANCE",
                        heading = "Designing Fair Rules When You Don't Know Your Place",
                        dateStamp = "John Rawls · 1971",
                        narrative = "How can citizens agree on fair constitutional rules for wealth and opportunity without rigging them for their own class? In A Theory of Justice (1971), Harvard philosopher John Rawls proposed a brilliant thought experiment: imagine choosing society's basic structure behind a 'Veil of Ignorance'—not knowing whether you will be born wealthy or destitute, privileged or marginalized. Rawls argued rational framers behind the Veil would choose two ranked rules: first, equal basic liberties for all; second, the 'Difference Principle'—social and economic inequalities are justified ONLY if they benefit the least-advantaged members of society.",
                        primarySourceQuote = "The principles of justice are chosen behind a veil of ignorance. This ensures that no one is advantaged or disadvantaged in the choice of principles by the outcome of natural chance or social circumstances.",
                        primarySourceAuthor = "John Rawls · A Theory of Justice (1971)",
                        globalContextNote = "Libertarian philosopher Robert Nozick challenged Rawls in Anarchy, State, and Utopia (1974), arguing that voluntary market transfers create legitimate holdings that continuous redistribution infringes—framing the great 20th-century Rawls–Nozick debate.",
                        proScholarNote = "Notice Rawls's 'lexical priority': basic constitutional liberties (free speech, conscience, fair vote) can NEVER be traded away for higher GDP or economic gain—making Rawls a staunch constitutional liberal, not a utilitarian.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "John Rawls's Difference Principle demands strict equal incomes for everyone regardless of effort or innovation.",
                            "False: Rawls explicitly permits unequal rewards and incentives—provided offices remain open under fair equality of opportunity AND those inequalities genuinely lift the living standards of the least-advantaged."
                        ),
                        plainEnglishTakeaway = "Rawls's Veil of Ignorance tests whether constitutional rules are truly fair by asking if you would accept them without knowing your wealth, status, or birth."
                    ),
                    StoryCard(
                        id = "cth_c_prp_3",
                        chapterLabel = "CHAPTER III · INDIA'S PROPERTY RECKONING",
                        heading = "From Zamindari Clashes to Article 300A",
                        dateStamp = "1951 – 1978 · India's 1st & 44th Amendments",
                        narrative = "Few democracies navigated the clash between property and equality more dramatically than India. In 1950, the Right to Property sat inside Part III (Articles 19(1)(f) and 31), immediately colliding with elected state legislatures trying to abolish colonial zamindari landlordism and redistribute land to landless tenants. After nearly three decades of amendments and Supreme Court showdowns—culminating in Kesavananda Bharati (1973)—the 44th Amendment (1978) removed Property from Fundamental Rights and relocated it to Article 300A as a constitutional legal right: no person may be deprived of property save by authority of law.",
                        globalContextNote = "South Africa's Section 25 similarly protects against arbitrary deprivation of property while explicitly authorizing equitable land reform to redress apartheid dispossession—showing how postcolonial constitutions balance tenure security with redistributive justice.",
                        proScholarNote = "Even after moving Property to Article 300A, India's Supreme Court ruled in Kolkata Municipal Corporation v. Bimal Kumar Shah (2024) that 'authority of law' still requires seven procedural sub-rights—notice, hearing, reasoned public purpose, and fair compensation—keeping eminent domain under Rule of Law discipline.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Relocating Property to Article 300A enabled democratic land and welfare reform while preserving Rule of Law protection against arbitrary executive confiscation."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_prp_1",
                        prompt = "Order these defining milestones in property and distributive-justice constitutionalism.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_prp_o1", "US Supreme Court strikes down a bakery work-hours cap in Lochner v. New York", "1905"),
                            ChronologyEventItem("cth_prp_o2", "John Rawls publishes A Theory of Justice introducing the Veil of Ignorance and Difference Principle", "1971"),
                            ChronologyEventItem("cth_prp_o3", "India's 44th Amendment shifts the Right to Property from Part III to Article 300A", "1978")
                        ),
                        historianExplanation = "Lochner's laissez-faire constitutionalism gave way to mid-century social democracy, Rawls's justice framework, and postcolonial property reforms like Article 300A."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_prp_2",
                        prompt = "Match each concept of property and distributive justice with its precise meaning.",
                        pairs = listOf(
                            ConceptPair("cth_prp_m1", "Veil of Ignorance", "Choosing constitutional rules without knowing one's future class, wealth, talent, or status"),
                            ConceptPair("cth_prp_m2", "Difference Principle", "Economic inequalities are just only when they improve prospects for the least-advantaged"),
                            ConceptPair("cth_prp_m3", "Eminent Domain", "The state's lawful power to acquire private property for public purposes with fair statutory procedure")
                        ),
                        historianExplanation = "These concepts equip jurists to distinguish arbitrary confiscation from democratically legitimate social reform."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_prp_3",
                        prompt = "What core constitutional principle did Justice Oliver Wendell Holmes defend in his famous dissent in Lochner v. New York (1905)?",
                        excerpt = "The Fourteenth Amendment does not enact Mr. Herbert Spencer's Social Statics... a constitution is not intended to embody a particular economic theory.",
                        options = listOf(
                            "That states may confiscate private bakeries without any statutory authority or compensation",
                            "That courts should not strike down democratically enacted labor and welfare legislation by reading their own preferred economic philosophy into open-ended constitutional text",
                            "That the US Fourteenth Amendment abolished all state legislatures permanently",
                            "That John Rawls's Difference Principle was explicitly written into the 1787 US Constitution"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Holmes argued that a constitution is written for citizens of fundamentally differing economic views, so judges must not weaponize due process to lock in laissez-faire dogma.",
                        distractorNudges = mapOf(
                            0 to "Holmes opposed judicial overreach against workplace regulation, not arbitrary executive confiscation.",
                            2 to "Holmes was actually defending the New York State Legislature's democratic authority to regulate working hours.",
                            3 to "Rawls published A Theory of Justice in 1971—sixty-six years after Lochner."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Lochner v. New York, 198 U.S. 45", "Supreme Court of the United States (1905)", "Landmark clash over economic substantive due process and Justice Holmes's classic dissent."),
                    HistorianSource("A Theory of Justice", "John Rawls (1971)", "Introduces the Original Position, Veil of Ignorance, and Difference Principle."),
                    HistorianSource("Constitution (Forty-Fourth Amendment) Act & Article 300A", "Parliament of India (1978)", "Rebalances constitutional property protection against land reform and egalitarian welfare goals.")
                )
            )
        )
    )

    val module4 = HistoricalEra(
        id = "cth_mod4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "21st-Century Constitutionalism",
        subtitle = "Transformative, Global & Digital Constitutionalism",
        dateRange = "1991 – Present",
        bannerResId = null,
        artifactName = "South African Transformative Charter & Digital Rights Codex",
        artifactOrigin = "Johannesburg, Brussels & New Delhi · 1996 – Present",
        artifactDescription = "The cutting edge of constitutional law: Karl Klare's transformative charters and horizontal rights, global judicial borrowing, algorithmic due process for digital platforms, and Habermas's constitutional patriotism.",
        lessons = listOf(
            // ── LESSON 13 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m4_transformative_const",
                eraId = "cth_mod4",
                orderInEra = 1,
                title = "Preservative vs. Transformative Constitutionalism",
                subtitle = "Karl Klare's classic distinction, India 1950 & South Africa 1996, and horizontal application of rights against private hierarchy",
                region = "Rights & Liberty Theory",
                dateLabel = "1950 – 1998 · Ambedkar, South Africa 1996 & Karl Klare",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Should a constitution merely preserve existing freedoms from an overreaching state—or actively dismantle centuries of private caste, racial, and gender hierarchy?",
                overviewSummary = "Explore legal scholar Karl Klare's distinction between preservative and transformative constitutionalism, examining how India (1950), Colombia (1991), and South Africa (1996) extended rights horizontally against private discrimination.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_trf_1",
                        chapterLabel = "CHAPTER I · KARL KLARE'S DISTINCTION",
                        heading = "Preserving an Order vs. Transforming Society Through Law",
                        dateStamp = "Karl Klare · 1998",
                        narrative = "Classic 18th-century constitutions were largely 'preservative': they assumed a rough baseline of social liberty already existed and aimed mainly to shield private citizens from a tyrannical king or state. In a landmark 1998 essay on South Africa's post-apartheid Constitution, legal theorist Karl Klare named a bold alternative: 'Transformative Constitutionalism.' Rather than preserving an unjust colonial or feudal status quo, transformative charters—like India (1950), Colombia (1991), and South Africa (1996)—commit law itself to a peaceful, long-term project of dismantling entrenched caste, racial, and gender domination.",
                        primarySourceQuote = "Transformative constitutionalism connotes an enterprise of inducing large-scale social change through nonviolent political processes grounded in law.",
                        primarySourceAuthor = "Karl E. Klare · Legal Culture and Transformative Constitutionalism (1998)",
                        globalContextNote = "Forty-eight years before Klare coined the phrase, Dr. B. R. Ambedkar launched history's first transformative republic in India's 1950 Constitution—explicitly aiming for social and economic democracy alongside political votes.",
                        proScholarNote = "Constitutional historian Gautam Bhatia (The Transformative Constitution, 2019) argues India's founding charter marked a radical 'constitutional moment' converting colonial subjects into equal citizens by targeting both state tyranny and private social exclusion.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Preservative constitutions protect existing status quos from the state; transformative constitutions use peaceful higher law to dismantle entrenched social hierarchies."
                    ),
                    StoryCard(
                        id = "cth_c_trf_2",
                        chapterLabel = "CHAPTER II · HORIZONTAL APPLICATION OF RIGHTS",
                        heading = "When Constitutional Rights Bind Private Actors Too",
                        dateStamp = "India Art. 15(2) & 17 · South Africa Sec. 8(2)",
                        narrative = "In traditional constitutional law, bills of rights operate strictly 'vertically'—citizens invoke rights against the State, never against private landlords, shops, or corporations. Yet if private segregation bars people from water wells, restaurants, or jobs, vertical-only rights leave oppression intact. Transformative charters pioneer 'horizontal application': India's Constitution directly prohibits private untouchability (Article 17), private access discrimination in shops and wells (Article 15(2)), and private forced labor (Article 23), while South Africa's Section 8(2) binds private persons whenever a right's nature warrants it.",
                        primarySourceQuote = "A provision of the Bill of Rights binds a natural or a juristic person if, and to the extent that, it is applicable, taking into account the nature of the right and the nature of any duty imposed by the right.",
                        primarySourceAuthor = "Constitution of the Republic of South Africa · Section 8(2) (1996)",
                        globalContextNote = "Germany uses 'indirect horizontal effect' (Drittwirkung, born in the 1958 Lüth case): constitutional values radiate into private contract and tort law without turning every private disagreement into a direct constitutional lawsuit.",
                        proScholarNote = "In Kaushal Kishor v. State of Uttar Pradesh (2023), a five-judge Indian Supreme Court bench affirmed that Articles 19 and 21 can even be enforced horizontally against non-state actors in appropriate contexts—extending transformative reach into modern private power.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Constitutional rights can ONLY ever restrict governments and never apply to private companies or individuals.",
                            "That 'state-action-only' rule describes classic US doctrine, NOT global constitutionalism. India (Arts. 15(2), 17, 23), South Africa (Sec. 8(2)), and Germany (Drittwirkung) all apply constitutional norms horizontally against severe private domination."
                        ),
                        plainEnglishTakeaway = "Horizontal application stops private monopolies and social hierarchies from perpetuating the very discrimination the state is forbidden to commit."
                    ),
                    StoryCard(
                        id = "cth_c_trf_3",
                        chapterLabel = "CHAPTER III · THE RISK OF JUDICIAL OVERREACH",
                        heading = "Balancing Social Transformation With Democratic Restraint",
                        dateStamp = "Global South Comparative Debate",
                        narrative = "Transformative constitutionalism carries an unavoidable institutional tension: when judges actively reshape unequal social structures, where does faithful constitutional enforcement stop and unelected judicial policymaking begin? Critics warn that unchecked 'juristocracy' can weaken elected legislatures and overload courts with complex social engineering they lack administrative capacity to monitor. Defenders answer that transformative courts succeed best when they act as catalysts—enforcing clear constitutional dignity baselines and triggering democratic compliance, as in Colombia's tutela writ and South Africa's meaningful-engagement orders.",
                        globalContextNote = "Colombia's 1991 Constitution created the acción de tutela—a fast, lawyer-free 10-day rights petition that gave millions of working-class citizens direct access to healthcare and dignity remedies.",
                        proScholarNote = "Constitutional scholar Michaela Hailbronner highlights how Global South courts developed 'transformative activism' specifically where colonial legacies and weak state bureaucracies left formal vertical liberties hollow for the poor.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Transformative courts thrive when they catalyze democratic accountability and equal dignity without replacing elected legislatures as everyday policymakers."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_trf_1",
                        prompt = "Sequence these landmark milestones of transformative constitutionalism chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_trf_o1", "India adopts its transformative 1950 Constitution embedding horizontal bans in Articles 15(2) and 17", "1950"),
                            ChronologyEventItem("cth_trf_o2", "South Africa adopts its post-apartheid Constitution with explicit Section 8(2) horizontal rights", "1996"),
                            ChronologyEventItem("cth_trf_o3", "Karl Klare publishes his landmark essay conceptualizing 'Transformative Constitutionalism'", "1998")
                        ),
                        historianExplanation = "India (1950), Colombia (1991), and South Africa (1996) pioneered transformative practice before Klare crystallized the global theoretical concept in 1998."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_trf_2",
                        prompt = "Match each constitutional model with its defining institutional feature.",
                        pairs = listOf(
                            ConceptPair("cth_trf_m1", "Preservative Constitutionalism", "Primarily shields an existing social order and private sphere from state overreach"),
                            ConceptPair("cth_trf_m2", "Direct Horizontal Application", "Enforces specific constitutional rights directly against private discrimination or coercion"),
                            ConceptPair("cth_trf_m3", "Indirect Horizontal Effect (Drittwirkung)", "Infuses constitutional dignity values into courts' interpretation of private contract and tort law")
                        ),
                        historianExplanation = "Recognizing vertical, direct horizontal, and indirect horizontal models reveals how modern constitutions address both public and private power."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_trf_3",
                        prompt = "Why did India's 1950 framers and South Africa's 1996 framers deliberately include horizontal rights provisions like Articles 15(2), 17, and Section 8(2)?",
                        excerpt = "A provision of the Bill of Rights binds a natural or a juristic person if, and to the extent that, it is applicable, taking into account the nature of the right and the nature of any duty imposed by the right.",
                        options = listOf(
                            "Because both nations planned to abolish private businesses and courts entirely",
                            "Because deep caste and racial hierarchies operated heavily through private social and economic exclusion, which purely state-focused ('vertical') rights could never dismantle alone",
                            "Because horizontal rights forbid citizens from ever suing government ministries",
                            "Because both constitutions copied the 1791 US Bill of Rights without modification"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Where entrenched subordination is enforced by private landlords, employers, and social boycotts as much as by the state, horizontal constitutional duties are essential for genuine equal citizenship.",
                        distractorNudges = mapOf(
                            0 to "Both India and South Africa preserved market economies and strong private-law courts alongside horizontal dignity floors.",
                            2 to "Horizontal rights supplement—never replace—vertical rights enforceable directly against the State.",
                            3 to "The US Bill of Rights uses a strict 'state action' doctrine (except the 13th Amendment), unlike South Africa's explicit Section 8(2)."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Legal Culture and Transformative Constitutionalism", "Karl E. Klare (1998)", "South African Journal on Human Rights essay coining and defining transformative constitutionalism."),
                    HistorianSource("Constitution of the Republic of South Africa (1996)", "Constitutional Assembly of South Africa (1996)", "Landmark post-apartheid transformative charter codifying Section 8(2) horizontal application."),
                    HistorianSource("The Transformative Constitution", "Gautam Bhatia (2019)", "Analyzes India's 1950 Constitution as a radical charter overturning both colonial and private social hierarchy.")
                )
            ),

            // ── LESSON 14 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m4_constitutional_migration",
                eraId = "cth_mod4",
                orderInEra = 2,
                title = "Constitutional Borrowing & Global Judicial Dialogue",
                subtitle = "Sujit Choudhry's migration of constitutional ideas—Basic Structure & Proportionality traveling across continents vs. legal-transplant traps",
                region = "Constitutional Interpretation",
                dateLabel = "1973 – Present · Choudhry, Basic Structure & Proportionality",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Should a nation's Supreme Court cite rulings from Germany, Canada, or South Africa when interpreting its own constitution—or is borrowing foreign doctrines a dangerous legal transplant?",
                overviewSummary = "Trace how constitutional ideas cross borders: Sujit Choudhry's 'migration' framework, the global journey of India's Basic Structure Doctrine and German Proportionality, and the real-world pitfalls of uncritical legal transplants.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_mig_1",
                        chapterLabel = "CHAPTER I · MIGRATION OF CONSTITUTIONAL IDEAS",
                        heading = "How Basic Structure & Proportionality Went Global",
                        dateStamp = "Sujit Choudhry · 2006",
                        narrative = "Constitutions never evolve in airtight national bubbles. Comparative scholar Sujit Choudhry prefers the phrase 'migration of constitutional ideas' over simple 'borrowing' because imported doctrines adapt and mutate in every new soil. Consider two extraordinary global migrations: Germany's postwar Proportionality engine traveled through Canada (R. v. Oakes) to South Africa, Israel, and India (Puttaswamy). Equally remarkably, India's 1973 Basic Structure Doctrine—itself inspired partly by German scholar Dietrich Conrad—migrated outward to Supreme Courts in Bangladesh (1989), Belize (2012), Kenya (2021), and Taiwan.",
                        primarySourceQuote = "The migration of constitutional ideas across legal systems is rapidly emerging as one of the central features of contemporary constitutional practice.",
                        primarySourceAuthor = "Sujit Choudhry · The Migration of Constitutional Ideas (2006)",
                        globalContextNote = "Section 39(1)(c) of South Africa's 1996 Constitution explicitly authorizes judges interpreting the Bill of Rights to 'consider foreign law'—making global judicial dialogue an explicit constitutional mandate.",
                        proScholarNote = "Choudhry's 'dialogical interpretation' explains the best reason to read foreign cases: not as binding external authority, but as a mirror helping local judges spot hidden assumptions and test whether their own domestic reasoning truly holds up.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        plainEnglishTakeaway = "Constitutional doctrines like Proportionality and Basic Structure travel globally—helping judges refine local reasoning through comparative dialogue."
                    ),
                    StoryCard(
                        id = "cth_c_mig_2",
                        chapterLabel = "CHAPTER II · THE LEGAL TRANSPLANT TRAP",
                        heading = "Why Copy-Pasting Institutions Can Backfire",
                        dateStamp = "Alan Watson vs. Pierre Legrand · Comparative Law",
                        narrative = "Yet comparative borrowing carries real hazards. Legal scholar Kim Lane Scheppele coined 'Frankenstates' to show how aspiring autocrats cherry-pick pieces from respectable democracies—taking one country's electoral map, another's judicial retirement age, and a third's media regulator—so each isolated piece looks 'democratic' while the combined machine crushes opposition! Even well-intentioned 'legal transplants' can fail when ripped from local political culture, party systems, and administrative capacity: importing US presidentialism without Madisonian civic norms, for instance, repeatedly triggered executive gridlock or coups elsewhere.",
                        primarySourceQuote = "A Frankenstate is composed of various perfectly reasonable pieces, and its monstrous quality comes from the horrible way that those pieces interact when stitched together.",
                        primarySourceAuthor = "Kim Lane Scheppele · The Rule of Law and the Frankenstate (2013)",
                        globalContextNote = "In the United States, Justice Antonin Scalia fiercely opposed citing foreign court rulings in constitutional cases (Roper v. Simmons, 2005), warning judges would cherry-pick foreign precedents matching their personal policy preferences.",
                        proScholarNote = "Comparative law's famous Watson–Legrand debate pits Alan Watson's view that legal rules migrate easily across societies against Pierre Legrand's insistence that law is deeply embedded in local language and history—making contextual adaptation indispensable.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "When a Supreme Court cites a foreign constitutional ruling, it is surrendering national sovereignty to foreign judges.",
                            "Foreign rulings carry zero binding authority; courts use them strictly as persuasive comparative reasoning—much like citing a scholarly treatise—to test logical coherence before deciding under their own domestic constitution."
                        ),
                        plainEnglishTakeaway = "Borrowing constitutional ideas works only with local contextual care—blind copy-pasting or autocratic cherry-picking ('Frankenstates') distorts democratic balance."
                    ),
                    StoryCard(
                        id = "cth_c_mig_3",
                        chapterLabel = "CHAPTER III · SOUTH-TO-SOUTH CONSTITUTIONAL LEARNING",
                        heading = "Beyond One-Way Western Exports",
                        dateStamp = "21st-Century Global Constitutionalism",
                        narrative = "For decades, comparative law textbooks treated constitutional innovation as a one-way export from Washington, London, or Paris to the rest of the world. The 21st century shattered that myth. Today's most dynamic constitutional exports—India's Basic Structure Doctrine and Public Interest Litigation, South Africa's Grootboom socioeconomic review and Chapter 9 guarantor bodies, Colombia's rapid tutela writ, and Kenya's 2010 participatory constitution-making—flow South-to-South and South-to-North, proving constitutional theory is a genuinely global, multidirectional conversation.",
                        globalContextNote = "Kenya's Supreme Court in the 2021–22 Building Bridges Initiative (BBI) case engaged deeply with India's Kesavananda Bharati, Colombia's substitution doctrine, and Benin's constitutional jurisprudence before crafting a tailored Kenyan standard.",
                        proScholarNote = "Constitutional theorist Ran Hirschl (Comparative Matters, 2014) urges scholars to pair 'comparative constitutional law' with 'comparative constitutional studies,' integrating empirical political science so courts evaluate how borrowed doctrines actually work on the ground.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Modern constitutional innovation flows in every direction, with Global South courts pioneering rights and basic-structure tools now studied worldwide."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_mig_1",
                        prompt = "Order these milestones in global constitutional migration chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_mig_o1", "India's Supreme Court establishes the Basic Structure Doctrine in Kesavananda Bharati", "1973"),
                            ChronologyEventItem("cth_mig_o2", "South Africa's Constitution explicitly authorizes considering foreign law in Section 39(1)(c)", "1996"),
                            ChronologyEventItem("cth_mig_o3", "Kim Lane Scheppele warns of autocratic cherry-picking as constitutional 'Frankenstates'", "2013")
                        ),
                        historianExplanation = "As global judicial dialogue expanded from Kesavananda and South Africa's Section 39, scholars also diagnosed abusive comparative cherry-picking."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_mig_2",
                        prompt = "Match each comparative-constitutional concept with its exact analytical meaning.",
                        pairs = listOf(
                            ConceptPair("cth_mig_m1", "Dialogical Interpretation", "Using foreign jurisprudence as a reflective mirror to sharpen domestic constitutional reasoning"),
                            ConceptPair("cth_mig_m2", "Legal Transplant", "Importing a foreign legal doctrine or institution—which risks failure without local adaptation"),
                            ConceptPair("cth_mig_m3", "Frankenstate", "Stitching isolated rules from different democracies into a combined machine that dismantles checks")
                        ),
                        historianExplanation = "Distinguishing principled dialogical learning from reckless transplants and abusive Frankenstates is essential for PRO comparative jurists."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_mig_3",
                        prompt = "What is the core constitutional danger Kim Lane Scheppele diagnoses with the term 'Frankenstate'?",
                        excerpt = "A Frankenstate is composed of various perfectly reasonable pieces, and its monstrous quality comes from the horrible way that those pieces interact when stitched together.",
                        options = listOf(
                            "That federal constitutions have too many regional languages to translate foreign cases",
                            "That would-be autocrats defend anti-democratic overhauls by pointing to isolated foreign precedents for each piece while ignoring how their combined interaction destroys checks and balances",
                            "That courts in Bangladesh and Kenya illegally copied India's Constitution word for word",
                            "That proportionality review cannot be translated from German into English"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Scheppele showed that constitutional evaluation must always be systemic: an electoral rule or judicial-appointment rule that works safely inside one balanced system can become authoritarian when combined without its original counterweights.",
                        distractorNudges = mapOf(
                            0 to "Frankenstates are about systemic institutional interactions, not linguistic translation.",
                            2 to "Courts in Bangladesh and Kenya adapted Basic Structure reasoning transparently to protect constitutional supremacy, not erode it.",
                            3 to "Proportionality migrated seamlessly across languages from Germany to Canada, South Africa, and India."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Migration of Constitutional Ideas", "Sujit Choudhry, ed. (2006)", "Foundational comparative volume analyzing dialogical judicial borrowing and doctrinal migration."),
                    HistorianSource("The Rule of Law and the Frankenstate", "Kim Lane Scheppele (2013)", "Diagnoses abusive cherry-picking of isolated democratic rules to construct illiberal systems."),
                    HistorianSource("Comparative Matters: The Renaissance of Comparative Constitutional Law", "Ran Hirschl (2014)", "Calls for globally inclusive, empirically grounded comparative constitutional studies.")
                )
            ),

            // ── LESSON 15 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m4_digital_constitutionalism",
                eraId = "cth_mod4",
                orderInEra = 3,
                title = "Digital Constitutionalism: Privacy, Platforms & AI",
                subtitle = "Informational privacy in K. S. Puttaswamy (2017), EU GDPR & AI Act, algorithmic due process, and restraining quasi-state digital gatekeepers",
                region = "Proportionality & Balancing",
                dateLabel = "2017 – Present · Puttaswamy, GDPR & AI Constitutionalism",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "When a handful of private tech platforms and black-box algorithms decide whose speech reaches millions, who gets credit, or who is flagged by police, how must constitutionalism evolve?",
                overviewSummary = "Explore the newest frontier of the Rule of Law—Digital Constitutionalism: informational privacy in Puttaswamy (2017), Europe's GDPR and AI Act, algorithmic due process, and extending constitutional accountability to private digital gatekeepers.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_dig_1",
                        chapterLabel = "CHAPTER I · INFORMATIONAL PRIVACY & PUTTASWAMY",
                        heading = "Why Data Privacy Is Freedom's Precondition",
                        dateStamp = "K. S. Puttaswamy · 24 Aug 2017",
                        narrative = "For centuries, privacy meant shutting your front door against royal soldiers. In the smartphone and AI era, behavioral metadata—every search, GPS ping, and biometric scan—exposes your inner conscience more completely than any physical home raid. In Justice K. S. Puttaswamy v. Union of India (2017), a unanimous nine-judge Supreme Court bench held that informational privacy is an intrinsic pillar of human dignity under Article 21. Without privacy, Justice Chandrachud warned, citizens lose the quiet autonomous space needed to think freely, dissent, and exercise every other constitutional liberty.",
                        primarySourceQuote = "Privacy is the constitutional core of human dignity. Privacy has both a normative and descriptive function... it preserves the autonomy of the individual.",
                        primarySourceAuthor = "Justice D. Y. Chandrachud · K. S. Puttaswamy v. Union of India (2017)",
                        globalContextNote = "Germany's Constitutional Court pioneered this exact insight decades earlier in its 1983 Census Case (Volkszählungsurteil), recognizing a fundamental right to 'informational self-determination'—knowing who knows what about you and when.",
                        proScholarNote = "Puttaswamy also recognized horizontal threats explicitly: Justice Kaul's concurrence warned that non-state private data monopolies profiling citizens can threaten autonomy just as dangerously as state surveillance, calling for comprehensive statutory data-protection frameworks.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Informational privacy is not about hiding secrets—it protects the personal autonomy required for free thought, speech, and democratic citizenship."
                    ),
                    StoryCard(
                        id = "cth_c_dig_2",
                        chapterLabel = "CHAPTER II · QUASI-STATE DIGITAL GATEKEEPERS",
                        heading = "When Private Platforms Govern the Public Square",
                        dateStamp = "EU GDPR (2018), DSA & AI Act (2024)",
                        narrative = "Constitutionalism was invented to tame Leviathan—the territorial state. Yet today, a few global platforms moderate billions of daily political speeches, rank news feeds, and control digital marketplaces, acting as 'functional sovereigns' of the digital public square. Legal scholar Giovanni De Gregorio calls the emerging response 'Digital Constitutionalism': extending constitutional values—transparency, proportionality, non-discrimination, and appeal rights—onto both states and powerful private gatekeepers through landmark frameworks like the EU General Data Protection Regulation (GDPR, 2018), Digital Services Act (DSA), and risk-tiered EU AI Act (2024).",
                        primarySourceQuote = "The protection of natural persons in relation to the processing of personal data is a fundamental right.",
                        primarySourceAuthor = "European Union General Data Protection Regulation (GDPR) · Recital 1 (2018)",
                        globalContextNote = "Law professor Anu Bradford coined the 'Brussels Effect' to explain how Europe's constitutionalized digital standards—GDPR consent, data minimization, and AI risk bans—became de facto global benchmarks adopted across Brazil, India, Japan, and California.",
                        proScholarNote = "Jack Balkin's 'Free Speech Triangle' shows digital speech is no longer a two-player duel between State and Speaker: it is a triangle of State, Private Platform Infrastructure, and Speakers—creating acute 'jawboning' risks when states quietly pressure platforms to censor speech without formal law.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Because private tech platforms are not governments, constitutional Rule of Law principles have nothing to say about how they moderate speech or deploy AI.",
                            "Digital Constitutionalism shows that when private platforms control essential civic infrastructure and automated scoring, statutory duties modeled on natural justice—transparent rules, notice, reasons, and human appeal—are essential to prevent unaccountable private power."
                        ),
                        plainEnglishTakeaway = "Digital Constitutionalism translates classic checks—transparency, proportionality, and fair appeal—to restrain both state surveillance and quasi-state tech platforms."
                    ),
                    StoryCard(
                        id = "cth_c_dig_3",
                        chapterLabel = "CHAPTER III · ALGORITHMIC DUE PROCESS",
                        heading = "Can a Black-Box Algorithm Obey Natural Justice?",
                        dateStamp = "Danielle Citron & Modern AI Governance",
                        narrative = "Imagine losing welfare benefits, bail eligibility, or a job because a proprietary machine-learning model flagged you as 'high risk'—and nobody can explain why. Legal scholar Danielle Citron coined 'Technological Due Process' to expose how opaque automated systems violate both ancient canons of Natural Justice: hidden training biases breach impartiality (nemo judex), while unexplainable black-box scores destroy your right to contest errors (audi alteram partem). Modern digital constitutionalism therefore demands algorithmic explainability, independent bias audits, and meaningful human-in-the-loop review for high-stakes decisions.",
                        globalContextNote = "In State v. Loomis (2016), Wisconsin's Supreme Court wrestled with proprietary criminal risk-scoring software (COMPAS), permitting its advisory use only with strict judicial warnings—while the EU AI Act (2024) outright bans untargeted facial scraping and social scoring.",
                        proScholarNote = "Notice the unbroken thread from Lon Fuller's 1964 Publicity and Clarity canons to 21st-century AI governance: when rules are encoded inside secret weights no citizen can inspect or contest, automated bureaucracy risks becoming high-speed arbitrary power.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Algorithmic due process brings natural justice into the AI age—requiring explainable reasons, bias audits, and human appeal whenever code shapes human rights."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_dig_1",
                        prompt = "Sequence these landmark milestones of Digital Constitutionalism chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_dig_o1", "Germany's Constitutional Court recognizes 'informational self-determination' in the Census Case", "1983"),
                            ChronologyEventItem("cth_dig_o2", "India's nine-judge Supreme Court bench enshrines informational privacy in K. S. Puttaswamy", "2017"),
                            ChronologyEventItem("cth_dig_o3", "The European Union enforces GDPR (2018) and later adopts the risk-tiered EU AI Act", "2018 – 2024")
                        ),
                        historianExplanation = "From Germany's 1983 Census Case to India's 2017 Puttaswamy and Europe's GDPR and AI Act, courts and legislatures steadily constitutionalized digital data and AI power."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_dig_2",
                        prompt = "Match each Digital Constitutionalism concept with its exact legal focus.",
                        pairs = listOf(
                            ConceptPair("cth_dig_m1", "Informational Privacy", "An individual's constitutional autonomy over personal data, profiling, and digital self-determination"),
                            ConceptPair("cth_dig_m2", "Algorithmic Due Process", "Requiring transparency, bias audits, and human appeal when automated systems affect rights"),
                            ConceptPair("cth_dig_m3", "Free Speech Triangle", "Recognizing that online speech involves State regulators, Private Platforms, and Citizens simultaneously")
                        ),
                        historianExplanation = "These concepts equip constitutional thinkers to apply Rule of Law discipline to smartphones, social networks, and AI systems."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_dig_3",
                        prompt = "Why does legal scholar Danielle Citron argue that unexplainable black-box AI scoring in welfare or criminal justice directly threatens Natural Justice?",
                        excerpt = "Automated systems can obscure policy choices behind proprietary code, stripping affected individuals of notice of the rules applied to them and any meaningful opportunity to contest algorithmic errors.",
                        options = listOf(
                            "Because computers are constitutionally prohibited from ever being used by courts or ministries",
                            "Because opaque automated rules defeat audi alteram partem (right to notice and meaningful contestation) and can conceal systemic bias behind a false veneer of mathematical neutrality",
                            "Because the EU GDPR requires every citizen to hand over personal encryption keys to regulators",
                            "Because Puttaswamy ruled that privacy applies only to physical letters mailed before 1950"
                        ),
                        correctIndex = 1,
                        historianExplanation = "You cannot meaningfully 'be heard' or challenge an unjust deprivation when neither you nor the judge knows what factors drove a secret proprietary algorithm's score.",
                        distractorNudges = mapOf(
                            0 to "Technological due process seeks transparent, auditable, human-overseen technology—not banning computers.",
                            2 to "GDPR strengthens personal data protection and minimization rather than mandating encryption backdoors.",
                            3 to "Puttaswamy explicitly extended Article 21 privacy to modern digital metadata, biometrics, and informational autonomy."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Justice K. S. Puttaswamy (Retd.) v. Union of India (2017) 10 SCC 1", "Supreme Court of India (2017)", "Nine-judge landmark enshrining informational privacy as the constitutional core of dignity."),
                    HistorianSource("Digital Constitutionalism in Europe", "Giovanni De Gregorio (2022)", "Comprehensive framework analyzing GDPR, DSA, and constitutional accountability for digital platforms."),
                    HistorianSource("Technological Due Process", "Danielle Keats Citron (2008)", "Washington University Law Review classic extending procedural due process to automated decision systems.")
                )
            ),

            // ── LESSON 16 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "cth_m4_constitutional_patriotism",
                eraId = "cth_mod4",
                orderInEra = 4,
                title = "Constitutional Patriotism & Living Fidelity",
                subtitle = "Jürgen Habermas's Verfassungspatriotismus, Dr. Ambedkar's constitutional morality, and why citizens—not parchment—remain the final guardian of the Rule of Law",
                region = "Social Contract & Restraint",
                dateLabel = "1949 – Present · Habermas, Ambedkar & Civic Fidelity",
                readMinutes = 6,
                xpReward = 175,
                hookQuestion = "If every constitution ultimately depends on human beings to obey and defend it, what binds a deeply diverse society together without demanding ethnic or ideological uniformity?",
                overviewSummary = "Synthesize the entire course in a capstone exploration of Jürgen Habermas's Constitutional Patriotism, Judge Learned Hand and Dr. Ambedkar's warnings on civic spirit, and why living citizen fidelity is the ultimate safeguard of the Rule of Law.",
                storyCards = listOf(
                    StoryCard(
                        id = "cth_c_pat_1",
                        chapterLabel = "CHAPTER I · VERFASSUNGSPATRIOTISMUS",
                        heading = "Loyalty to Shared Rights, Not Ethnic Homogeneity",
                        dateStamp = "Dolf Sternberger (1979) & Jürgen Habermas (1986)",
                        narrative = "How can millions of citizens with different religions, languages, and histories share deep civic solidarity? Grappling with post-Nazi Germany's wreckage of ethnic nationalism, thinkers Dolf Sternberger and Jürgen Habermas articulated 'Constitutional Patriotism' (Verfassungspatriotismus). Instead of anchoring national belonging in blood, ancestry, or uniform creed, citizens pledge loyalty to the shared constitutional charter—its equal rights, open democratic procedures, and respectful framework for arguing over disagreements peacefully. Constitutional patriotism turns pluralism from a fragile threat into a principled civic home.",
                        primarySourceQuote = "The only patriotism which will not estrange us from the West is a constitutional patriotism.",
                        primarySourceAuthor = "Jürgen Habermas · A Kind of Settlement of Damages (1986)",
                        globalContextNote = "Jan-Werner Müller (Constitutional Patriotism, 2007) highlights how constitutional patriotism is not cold worship of paper—it includes the moral courage to criticize one's own country whenever it falls short of its constitutional promises.",
                        proScholarNote = "Notice how constitutional patriotism unifies all four modules: it relies on Fuller's Rule of Law, Locke's fiduciary trust, Alexy's culture of justification, and transformative equal dignity—creating civic belonging accessible to every resident equally.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Constitutional patriotism unites diverse citizens around equal rights and fair democratic rules rather than shared ethnicity, ancestry, or conformity."
                    ),
                    StoryCard(
                        id = "cth_c_pat_2",
                        chapterLabel = "CHAPTER II · BEYOND PARCHMENT BARRIERS",
                        heading = "Why No Court Can Save Liberty Alone",
                        dateStamp = "Learned Hand (1944) & B. R. Ambedkar (1949)",
                        narrative = "Across sixteen chapters, we studied Runnymede, Locke, Madison, Dicey, Fuller, Bickel, Sankey, Alexy, Radbruch, and Puttaswamy. Yet every great jurist arrives at one humbling truth: parchment cannot enforce itself. In 1944, US Judge Learned Hand told 150,000 newly naturalized citizens that 'liberty lies in the hearts of men and women; when it dies there, no constitution, no law, no court can save it.' Five years later, closing India's Constituent Assembly in November 1949, Dr. B. R. Ambedkar echoed that exact verdict: however noble a constitution is, it turns bad if those who work it—and the citizens who watch them—abandon constitutional morality.",
                        primarySourceQuote = "Liberty lies in the hearts of men and women; when it dies there, no constitution, no law, no court can save it.",
                        primarySourceAuthor = "Judge Learned Hand · The Spirit of Liberty Address (21 May 1944)",
                        globalContextNote = "From South Africa's civic watchdogs to India's RTI activists and Poland's judicial-independence marches, modern democracies survive stress tests only when independent courts are backed by alert, constitutionally literate citizens.",
                        proScholarNote = "Ambedkar's closing address on 25 November 1949 warned against 'hero-worship' (bhakti in politics) and urged citizens to hold fast to constitutional methods—reminding us that institutional restraint requires daily civic discipline, not periodic election-day euphoria.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Once a country writes a brilliant constitution with an independent Supreme Court, democracy is permanently self-enforcing.",
                            "History proves the opposite: even masterpieces like Weimar Germany's charter collapsed when elites and citizens abandoned constitutional norms. Constitutions are living covenants whose final guardian is an informed, vigilant citizenry."
                        ),
                        plainEnglishTakeaway = "Even the finest constitution and Supreme Court cannot preserve freedom if citizens lose commitment to fair rules, minority dignity, and peaceful restraint."
                    ),
                    StoryCard(
                        id = "cth_c_pat_3",
                        chapterLabel = "CHAPTER III · THE JURIST'S COMPASS",
                        heading = "Living Fidelity Across Generations",
                        dateStamp = "Capstone Synthesis · 1215 – Present",
                        narrative = "You now hold the complete conceptual compass of constitutionalism. Whenever you read a headline about an emergency decree, a censored post, a surveillance mandate, or a court ruling, you can test it rigorously: Does it honor Rule of Law or hide behind Rule by Law? Does it respect separation of powers and non-derogable rights? Does it pass Proportionality's Least Restrictive Means gate? Does it protect equal human dignity both vertically and horizontally? Constitutionalism is never a finished museum monument—it is a living practice renewed by every generation that asks hard questions of power.",
                        globalContextNote = "Constitutional theorist Jack Balkin calls this generational commitment 'constitutional redemption'—treating the gap between constitutional ideals and imperfect reality not as cynicism, but as each generation's call to close the distance.",
                        proScholarNote = "By pairing institutional design (Madison, Kelsen, Ackerman) with interpretive discipline (Sankey, Dworkin, Alexy) and civic solidarity (Habermas, Ambedkar), constitutional theory bridges law, philosophy, and active democratic citizenship.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "Constitutionalism endures when citizens apply its disciplined questions—legality, proportionality, separation, and dignity—to every exercise of public and private power."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "cth_ch_pat_1",
                        prompt = "Sequence these enduring expressions of civic constitutional fidelity chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cth_pat_o1", "Judge Learned Hand delivers 'The Spirit of Liberty' warning courts alone cannot save liberty", "1944"),
                            ChronologyEventItem("cth_pat_o2", "Dr. B. R. Ambedkar closes India's Constituent Assembly warning against political hero-worship", "1949"),
                            ChronologyEventItem("cth_pat_o3", "Jürgen Habermas champions 'Constitutional Patriotism' anchored in shared rights and procedures", "1986")
                        ),
                        historianExplanation = "Across postwar America, newly independent India, and democratic Germany, leading thinkers converged on the same truth: living civic fidelity is the constitution's ultimate anchor."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "cth_ch_pat_2",
                        prompt = "Match each capstone constitutional concept with its core civic insight.",
                        pairs = listOf(
                            ConceptPair("cth_pat_m1", "Constitutional Patriotism", "Civic solidarity built around equal rights and fair procedures rather than ethnic uniformity"),
                            ConceptPair("cth_pat_m2", "Constitutional Morality", "Respecting institutional restraint and minority dignity even when majoritarian passions run hot"),
                            ConceptPair("cth_pat_m3", "Living Fidelity", "Each generation testing real laws against constitutional ideals to close the gap with justice")
                        ),
                        historianExplanation = "These three ideas transform constitutional theory from abstract courtroom doctrine into everyday democratic citizenship."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "cth_ch_pat_3",
                        prompt = "How does Jürgen Habermas's 'Constitutional Patriotism' (Verfassungspatriotismus) differ from traditional ethnic nationalism?",
                        excerpt = "The only patriotism which will not estrange us from the West is a constitutional patriotism.",
                        options = listOf(
                            "It requires every citizen to share a single ancestral language, religion, and ethnic origin",
                            "It grounds shared civic loyalty in universal constitutional rights, democratic procedures, and critical self-reflection rather than ethnic or cultural homogeneity",
                            "It rejects written constitutions in favor of direct rule by unelected economic technocrats",
                            "It forbids citizens from criticizing government policies or past historical injustices"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Constitutional patriotism fosters deep pluralistic solidarity by uniting diverse citizens around shared rights, Rule of Law norms, and honest democratic self-correction.",
                        distractorNudges = mapOf(
                            0 to "That describes ethnic nationalism—the exact exclusionary model Habermas developed constitutional patriotism to overcome.",
                            2 to "Habermas placed democratic constitutional self-legislation and written rights at the center of civic life.",
                            3 to "As Jan-Werner Müller emphasizes, constitutional patriotism actively encourages honest self-critique whenever a society betrays its own ideals."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Spirit of Liberty", "Judge Learned Hand (1944)", "Classic civic reminder that constitutional freedom ultimately lives in citizens' commitments."),
                    HistorianSource("Constituent Assembly Closing Address (25 November 1949)", "Dr. B. R. Ambedkar (1949)", "Enduring defense of constitutional methods, fraternity, and vigilance against political hero-worship."),
                    HistorianSource("Constitutional Patriotism", "Jan-Werner Müller (2007) & Jürgen Habermas (1986)", "Definitive philosophical account of Verfassungspatriotismus in pluralistic constitutional democracies.")
                )
            )
        )
    )
}

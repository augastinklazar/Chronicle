package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object LogicEpistemologyModules1And2 {

    val module1 = HistoricalEra(
        id = "phil_le_mod1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "Foundations of Logic & Argumentation",
        subtitle = "Validity, Induction, Fallacies & Analytical Precision",
        dateRange = "c. 350 BCE – Present",
        bannerResId = null,
        artifactName = "Aristotle's Prior Analytics & Syllogistic Square",
        artifactOrigin = "Athens, Edinburgh & Cambridge · c. 350 BCE – Present",
        artifactDescription = "From Aristotle's formal syllogisms and Hume's Problem of Induction to informal fallacy detection, necessary-and-sufficient testing, and charitable steel-manning.",
        lessons = listOf(
            // ── LESSON 1 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m1_deduction_validity",
                eraId = "phil_le_mod1",
                orderInEra = 1,
                title = "Deductive Logic: Validity, Soundness & Form",
                subtitle = "Premises vs. conclusions, validity vs. soundness, Aristotle's syllogisms, modus ponens & modus tollens",
                region = "Formal & Deductive Logic",
                dateLabel = "c. 350 BCE – Present · Aristotle to Symbolic Logic",
                readMinutes = 6,
                xpReward = 145,
                hookQuestion = "Can an argument be 100% logically valid even if every single sentence inside it is completely false?",
                overviewSummary = "Master the structural backbone of deductive reasoning: separate premises from conclusions, distinguish validity from soundness, and apply modus ponens and modus tollens cleanly.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_ded_1",
                        chapterLabel = "CHAPTER I · STRUCTURE OVER CONTENT",
                        heading = "Why Validity Measures Architecture, Not Truth",
                        dateStamp = "Aristotle · Prior Analytics (c. 350 BCE)",
                        narrative = "In everyday speech, calling an argument 'valid' sounds like saying 'I agree with you.' In formal logic, validity means something far sharper and more powerful: an argument is deductively valid if and only if it is IMPOSSIBLE for all of its premises to be true while its conclusion is false. Consider: 'All penguins are mammals; all mammals fly; therefore all penguins fly.' Both premises and conclusion are wildly false, yet the logical bridge is airtight—IF those premises were true, the conclusion would HAVE to follow. Validity inspects the skeleton; soundness checks both skeleton and truth.",
                        primarySourceQuote = "A deduction is speech in which, certain things having been supposed, something different from those supposed results of necessity because of their being so.",
                        primarySourceAuthor = "Aristotle · Prior Analytics, Book I, 24b18 (c. 350 BCE)",
                        globalContextNote = "Independent of Aristotle's Lyceum, ancient India's Nyāya school (Akṣapāda Gautama's Nyāya Sūtras) developed a rigorous five-step syllogism (pañcāvayava) combining deductive structure with an empirical corroborating example (udāharaṇa).",
                        proScholarNote = "Formally, an argument P₁, …, Pₙ ⊢ C is valid iff no truth-value assignment makes all Pᵢ true and C false; it is SOUND iff it is (1) deductively valid AND (2) every premise Pᵢ is actually true. Soundness therefore guarantees a true conclusion.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "A logically valid argument always proves that its conclusion is true in the real world.",
                            "Validity only guarantees truth-preservation IF the premises are true; a valid argument built on false premises is unsound and can yield a completely false conclusion."
                        ),
                        plainEnglishTakeaway = "Validity checks whether the conclusion MUST follow if the premises are true; soundness requires BOTH valid form AND factually true premises."
                    ),
                    StoryCard(
                        id = "phil_le_c_ded_2",
                        chapterLabel = "CHAPTER II · CONDITIONAL ENGINES",
                        heading = "Modus Ponens, Modus Tollens & Their Evil Twins",
                        dateStamp = "Stoic & Propositional Logic · Chrysippus (c. 240 BCE)",
                        narrative = "While Aristotle focused on categories ('All A are B'), Stoic logician Chrysippus unlocked conditional reasoning ('If P, then Q')—the engine behind mathematics, law, and software code. Two rules are rock-solid: Modus Ponens ('If P then Q; P is true; therefore Q') and Modus Tollens ('If P then Q; Q is false; therefore P is false'). Yet human intuition constantly falls for their invalid lookalikes: Affirming the Consequent ('If it rained, the street is wet; the street is wet; therefore it rained'—ignoring street-sweepers) and Denying the Antecedent ('It didn't rain, so the street isn't wet').",
                        primarySourceQuote = "If the first, then the second; but the first; therefore the second. If the first, then the second; but not the second; therefore not the first.",
                        primarySourceAuthor = "Sextus Empiricus · Reporting Chrysippus's Five Undemonstrated Syllogisms (c. 200 CE)",
                        globalContextNote = "Modern digital computers run directly on Stoic propositional connectives—standardized mathematically by George Boole (1854) and Gottlob Frege (1879) into Boolean gates and first-order predicate logic.",
                        proScholarNote = "In symbolic notation: Modus Ponens is (P → Q), P ⊢ Q; Modus Tollens is (P → Q), ¬Q ⊢ ¬P. Affirming the Consequent ((P → Q), Q ⊢ P) fails whenever an alternative cause R also implies Q, making the conditional strictly one-way rather than a biconditional (P ↔ Q).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "From 'If P then Q,' knowing P proves Q (modus ponens) and knowing not-Q disproves P (modus tollens)—reversing either direction is a classic formal fallacy."
                    ),
                    StoryCard(
                        id = "phil_le_c_ded_3",
                        chapterLabel = "CHAPTER III · SYLLOGISTIC DISCIPLINE",
                        heading = "Exposing Hidden Premises & Quantifier Shifts",
                        dateStamp = "Categorical Logic & Venn Diagrams",
                        narrative = "Most real-world arguments in editorials, courtrooms, and policy debates arrive as 'enthymemes'—incomplete syllogisms with a crucial premise left unspoken. Suppose a speaker argues: 'This vaccine is synthetic, so it must be unsafe.' Reconstructing the argument in standard premise-conclusion form immediately exposes the unstated major premise: 'Everything synthetic is unsafe'—which collapses against one counterexample like life-saving insulin or clean glasses. Training yourself to translate tangled prose into crisp numbered premises turns emotional fog into inspectable logic.",
                        globalContextNote = "In 1880, Cambridge logician John Venn introduced intersecting circles so any student could visually test all 256 categorical syllogistic moods and verify that only 15 (or 24 under Aristotelian existential import) are unconditionally valid.",
                        proScholarNote = "Watch for the 'undistributed middle' fallacy (All A are B; All C are B; ∴ All A are C) and 'quantifier shift' errors—confusing ∀x∃y R(x,y) ('everyone loves someone') with ∃y∀x R(x,y) ('there is one single person whom everyone loves').",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Rewriting everyday claims into numbered premises exposes hidden assumptions immediately—turning vague persuasion into testable deductive form."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_ded_1",
                        prompt = "Order these milestones in formal deductive logic chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_ded_o1", "Aristotle formalizes categorical syllogisms in the Prior Analytics", "c. 350 BCE"),
                            ChronologyEventItem("phil_le_ded_o2", "Stoic logician Chrysippus systematizes conditional rules including modus ponens and modus tollens", "c. 240 BCE"),
                            ChronologyEventItem("phil_le_ded_o3", "Gottlob Frege publishes Begriffsschrift launching modern symbolic predicate logic", "1879")
                        ),
                        historianExplanation = "Deductive logic progressed from Aristotle's term categories and Stoic conditional rules to 19th-century symbolic notation capable of expressing mathematical quantifiers."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_ded_2",
                        prompt = "Match each deductive logic term with its exact formal definition.",
                        pairs = listOf(
                            ConceptPair("phil_le_ded_m1", "Validity", "Logical form in which true premises make a false conclusion strictly impossible"),
                            ConceptPair("phil_le_ded_m2", "Soundness", "An argument that is both deductively valid and built entirely on factually true premises"),
                            ConceptPair("phil_le_ded_m3", "Modus Tollens", "Valid inference from (If P then Q) and (Not Q) to (Not P)")
                        ),
                        historianExplanation = "Keeping validity, soundness, and conditional inference rules sharp prevents confusing persuasive rhetoric with genuine proof."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_ded_3",
                        prompt = "Consider the argument: 'If a policy raises inflation, grocery prices climb. Grocery prices climbed this quarter. Therefore, the policy raised inflation.' How does formal logic diagnose this argument?",
                        excerpt = "If the first, then the second; but the first; therefore the second. If the first, then the second; but not the second; therefore not the first.",
                        options = listOf(
                            "Valid and sound by Modus Ponens because grocery prices actually rose",
                            "Valid by Modus Tollens even if the first premise is uncertain",
                            "Formally invalid (Affirming the Consequent): observing Q does not deductively prove P because other causes—such as drought or global oil shocks—could also produce Q",
                            "Invalid solely because economics can never be expressed using conditional sentences"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Even if both premises are factually true, inferring P from (P → Q) and Q commits Affirming the Consequent because alternative causes can make Q true while P is false.",
                        distractorNudges = mapOf(
                            0 to "Modus Ponens affirms P (the antecedent), not Q (the consequent).",
                            1 to "Modus Tollens requires denying Q (¬Q), whereas this argument affirms Q.",
                            3 to "Conditional logic applies cleanly to economics; the error here is purely structural."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Prior Analytics", "Aristotle (c. 350 BCE)", "Foundational treatise inventing formal deductive syllogistics and variable placeholders."),
                    HistorianSource("Against the Logicians & Outlines of Pyrrhonism", "Sextus Empiricus (c. 200 CE)", "Preserves Chrysippus's Stoic propositional logic and conditional inference schemas."),
                    HistorianSource("Begriffsschrift & Logic: A Very Short Introduction", "Gottlob Frege (1879) & Graham Priest (2000)", "Bridge ancient syllogisms with modern symbolic logic and validity semantics.")
                )
            ),

            // ── LESSON 2 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m1_induction_abduction",
                eraId = "phil_le_mod1",
                orderInEra = 2,
                title = "Induction, Abduction & Hume's Fork",
                subtitle = "Inductive generalization, C.S. Peirce's inference to the best explanation, David Hume's Problem of Induction, and Goodman's 'Grue' riddle",
                region = "Induction & Informal Reasoning",
                dateLabel = "1748 – 1955 · Hume, Peirce & Goodman",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "The sun has risen every morning in human history—so why did David Hume argue that pure logic cannot guarantee it will rise tomorrow?",
                overviewSummary = "Contrast deductive certainty with inductive generalization and abductive explanation, then confront David Hume's Problem of Induction and Nelson Goodman's 'Grue' paradox.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_ind_1",
                        chapterLabel = "CHAPTER I · BEYOND DEDUCTIVE CERTAINTY",
                        heading = "Induction & Abduction: How We Actually Learn About the World",
                        dateStamp = "C. S. Peirce · Logical Reasoning (1878 – 1903)",
                        narrative = "Pure deduction never adds brand-new empirical information—it only unpacks what was already hidden inside its premises. To discover how nature works, humans rely on two ampliative engines. Induction generalizes from observed cases to unobserved ones ('Every copper wire tested conducted electricity, so the next one probably will too'). Abduction—named by American polymath Charles Sanders Peirce and known today as Inference to the Best Explanation—reasons backward from surprising clues to the most plausible hidden cause, just as doctors diagnose a fever or detectives interpret muddy footprints.",
                        primarySourceQuote = "The surprising fact, C, is observed; but if A were true, C would be a matter of course. Hence, there is reason to suspect that A is true.",
                        primarySourceAuthor = "Charles Sanders Peirce · Harvard Lectures on Pragmatism (1903)",
                        globalContextNote = "Medical diagnostics, forensic criminology, evolutionary biology, and Bayesian spam filters all operate primarily by abduction and probabilistic induction rather than deductive proof.",
                        proScholarNote = "Philosopher Peter Lipton (Inference to the Best Explanation, 1991) distinguishes the 'likeliest' explanation from the 'loveliest' (most unified, simple, and fecund)—showing scientists weigh explanatory virtues alongside prior probability.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "A strong inductive argument with thousands of confirming observations proves its conclusion with 100% deductive certainty.",
                            "Inductive and abductive arguments are always defeasible (ampliative): even a million white swans cannot deductively rule out a black swan in Australia—they establish high probability, never logical necessity."
                        ),
                        plainEnglishTakeaway = "Induction projects observed patterns forward and abduction infers the best hidden explanation—both expand real-world knowledge powerfully, yet remain fallible."
                    ),
                    StoryCard(
                        id = "phil_le_c_ind_2",
                        chapterLabel = "CHAPTER II · HUME'S FORK & THE PROBLEM OF INDUCTION",
                        heading = "Why Custom, Not Pure Reason, Tells Us Tomorrow Matches Yesterday",
                        dateStamp = "David Hume · An Enquiry Concerning Human Understanding (1748)",
                        narrative = "In 1748, Scottish philosopher David Hume dropped an intellectual bombshell that still shakes science. Dividing all knowledge into 'Relations of Ideas' (pure math/logic, true by definition) and 'Matters of Fact' (empirical world, where the opposite is always conceivable), Hume asked: what justifies assuming the future will resemble the past? Deductive logic cannot prove it—a sudden change in nature implies no contradiction. Trying to prove induction by saying 'induction worked in the past, so it will keep working' is viciously circular! Thus Hume concluded habit and custom—not pure deductive proof—guide everyday life.",
                        primarySourceQuote = "All inferences from experience suppose, as their foundation, that the future will resemble the past... It is impossible, therefore, that any arguments from experience can prove this resemblance of the past to the future; since all these arguments are founded on the supposition of that resemblance.",
                        primarySourceAuthor = "David Hume · An Enquiry Concerning Human Understanding, Section IV (1748)",
                        globalContextNote = "Nearly two millennia earlier, India's Cārvāka (Lokāyata) empiricist school raised a strikingly parallel critique of universal inference (vyāpti), arguing no finite set of observations can rule out a hidden counter-instance (upādhi).",
                        proScholarNote = "Hume's Fork anticipates the analytic/synthetic distinction: denying '2+2=4' yields contradiction, whereas denying 'bread will nourish tomorrow' is logically coherent—exposing why the Uniformity of Nature principle cannot be justified non-circularly.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Hume proved that relying on past experience to predict the future cannot be justified by deduction or by past success without arguing in a circle."
                    ),
                    StoryCard(
                        id = "phil_le_c_ind_3",
                        chapterLabel = "CHAPTER III · GOODMAN'S 'GRUE' RIDDLE",
                        heading = "Which Patterns Deserve to Be Projected Into the Future?",
                        dateStamp = "Nelson Goodman · Fact, Fiction, and Forecast (1955)",
                        narrative = "Even if we accept induction pragmatically, philosopher Nelson Goodman uncovered a mind-bending 'New Riddle of Induction' in 1955. Define a weird predicate 'grue': an object is grue if it is examined before the year 2100 and is green, OR not examined before 2100 and is blue. Every green emerald ever observed before today is ALSO 100% grue! Both 'All emeralds are green' and 'All emeralds are grue' fit every single piece of past evidence identically—yet predict opposite colors after 2100. Goodman proved pure data alone never tells us which categories are 'projectible'; background theory and entrenched scientific concepts do.",
                        globalContextNote = "Goodman's 'Grue' paradox is alive inside modern machine learning: an AI model can fit training data with 100% accuracy using spurious correlations ('overfitting') that collapse completely the moment real-world distributions shift.",
                        proScholarNote = "Goodman proposed 'entrenchment' (historical track record of predicates in successful scientific projections) alongside David Lewis's 'natural properties' as ways to distinguish lawlike regularities from cooked-up gerrymandered predicates like grue.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Goodman's 'grue' emerald shows that raw observations always fit infinitely many rival hypotheses—requiring theory, simplicity, and natural kinds to choose which patterns to trust."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_ind_1",
                        prompt = "Order these milestones in inductive and abductive epistemology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_ind_o1", "David Hume formulates the classic Problem of Induction in An Enquiry Concerning Human Understanding", "1748"),
                            ChronologyEventItem("phil_le_ind_o2", "Charles Sanders Peirce defines abduction as reasoning from surprising facts to explanatory hypotheses", "1903"),
                            ChronologyEventItem("phil_le_ind_o3", "Nelson Goodman introduces the 'Grue' paradox in Fact, Fiction, and Forecast", "1955")
                        ),
                        historianExplanation = "Hume exposed the gap between past observation and future certainty, Peirce named abductive hypothesis formation, and Goodman showed why even choosing WHICH pattern to project is non-trivial."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_ind_2",
                        prompt = "Match each non-deductive concept with its precise philosophical role.",
                        pairs = listOf(
                            ConceptPair("phil_le_ind_m1", "Abduction", "Inferring the hypothesis that best explains a set of surprising observed clues"),
                            ConceptPair("phil_le_ind_m2", "Hume's Fork", "Division of all legitimate propositions into Relations of Ideas (math/logic) and Matters of Fact (experience)"),
                            ConceptPair("phil_le_ind_m3", "Grue Riddle", "Demonstrates that identical past observations equally confirm conflicting future predictions unless predicates are constrained")
                        ),
                        historianExplanation = "Together these concepts explain both the creative power and the deep philosophical fragility of empirical reasoning."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_ind_3",
                        prompt = "Why does David Hume argue that invoking past inductive success ('induction worked yesterday, so it will work tomorrow') fails as a rational proof of induction?",
                        excerpt = "It is impossible, therefore, that any arguments from experience can prove this resemblance of the past to the future; since all these arguments are founded on the supposition of that resemblance.",
                        options = listOf(
                            "Because Hume believed human senses never perceive any regularities in nature at all",
                            "Because using past inductive success to predict future inductive success is itself an inductive argument—begging the very question at issue",
                            "Because mathematical axioms in geometry prove that natural laws reverse every century",
                            "Because Peirce's abduction proved that past observations are always factually false"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Trying to validate induction inductively presupposes that the future will resemble the past—precisely the premise whose justification was requested.",
                        distractorNudges = mapOf(
                            0 to "Hume fully acknowledged humans observe constant conjunctions daily; his point was logical justification, not perceptual blindness.",
                            2 to "Hume explicitly contrasted deductive Relations of Ideas with contingent Matters of Fact—geometry cannot dictate physical laws.",
                            3 to "Peirce treated abduction as a fruitful scientific method, not a denial of empirical observation."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("An Enquiry Concerning Human Understanding", "David Hume (1748)", "Classic statement of Hume's Fork and the Problem of Induction."),
                    HistorianSource("Pragmatism as a Principle and Method of Right Thinking", "Charles Sanders Peirce (1903)", "Defines abductive reasoning alongside deduction and induction."),
                    HistorianSource("Fact, Fiction, and Forecast", "Nelson Goodman (1955)", "Introduces the New Riddle of Induction ('grue') and predicate projectibility.")
                )
            ),

            // ── LESSON 3 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m1_fallacies_biases",
                eraId = "phil_le_mod1",
                orderInEra = 3,
                title = "Informal Fallacies & Cognitive Traps",
                subtitle = "Strawman vs. motte-and-bailey, false dilemma, ad hominem vs. credibility checks, post hoc, slippery slope & base-rate neglect",
                region = "Induction & Informal Reasoning",
                dateLabel = "Ancient Rhetoric – Cognitive Psychology",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Why do even brilliant scientists and judges fall for sleek arguments that sound airtight in the heat of debate—yet collapse under calm inspection?",
                overviewSummary = "Diagnose the most pervasive informal fallacies—from motte-and-bailey and false dilemmas to post hoc and ad hominem—and see how cognitive biases supercharge them.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_fal_1",
                        chapterLabel = "CHAPTER I · DISTORTING THE TARGET",
                        heading = "Strawman, Motte-and-Bailey & False Dilemmas",
                        dateStamp = "Nicholas Shackel (2005) & Argumentation Theory",
                        narrative = "Unlike formal fallacies (broken logical syntax), informal fallacies smuggle error through language, framing, or missing evidence. In a Strawman, you distort a rival's nuanced view into an easy-to-burn caricature. Philosopher Nicholas Shackel named its sly mirror twin the Motte-and-Bailey: an arguer advances a bold, controversial claim (the 'bailey'), but when challenged retreats to a bland truism nobody denies (the 'motte')—only to reclaim the bold thesis once critics walk away. Meanwhile, the False Dilemma shrinks a spectrum of nuanced options into two extreme doors ('either total surveillance or total chaos').",
                        primarySourceQuote = "The Motte is the defensible but undesired position to which one retreats when hard pressed; the Bailey is the desirable but indefensible doctrine one advances whenever scrutiny relaxes.",
                        primarySourceAuthor = "Nicholas Shackel · The Vacuity of Postmodernist Methodology (Metaphilosophy, 2005)",
                        globalContextNote = "Online discourse and partisan television reward Motte-and-Bailey tactics relentlessly because short clips amplify provocative 'bailey' headlines while defensive interviews retreat seamlessly to harmless 'motte' disclaimers.",
                        proScholarNote = "Argumentation theorists Frans van Eemeren and Rob Grootendorst (Pragma-Dialectics) analyze informal fallacies not merely as isolated errors, but as violations of fair critical-discussion rules—such as shifting the burden of proof or evading refutation.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Pointing out that an expert has a financial conflict of interest or fabricated past data is automatically an illegitimate ad hominem fallacy.",
                            "Abusive ad hominem attacks irrelevant personal traits (insulting a speaker's looks or accent), whereas evaluating relevant bias, undisclosed funding, or credibility on testimony is legitimate epistemic scrutiny—provided you still test the argument's independent evidence."
                        ),
                        plainEnglishTakeaway = "Watch for framing tricks: Strawman shrinks an opponent's claim, Motte-and-Bailey hides a bold claim behind a truism, and False Dilemma erases sensible middle paths."
                    ),
                    StoryCard(
                        id = "phil_le_c_fal_2",
                        chapterLabel = "CHAPTER II · CAUSAL & PROBABILITY ILLUSIONS",
                        heading = "Post Hoc, Slippery Slopes & Base-Rate Neglect",
                        dateStamp = "Daniel Kahneman & Amos Tversky (1974 – 2011)",
                        narrative = "Human brains evolved as hypersensitive pattern-detectors—which makes us easy prey for causal fallacies. Post Hoc Ergo Propter Hoc ('after this, therefore because of this') mistakes mere sequence for causation, like blaming a new umbrella for bringing rain. A fallacious Slippery Slope asserts that one modest step will inevitably snowball into catastrophe without showing any causal mechanism linking the intermediate steps. Worse, psychologists Daniel Kahneman and Amos Tversky showed these errors fuse with cognitive biases—especially Confirmation Bias (hunting evidence that flatters existing beliefs) and Base-Rate Neglect (ignoring how rare an event is overall).",
                        primarySourceQuote = "People rely on a limited number of heuristic principles which reduce the complex tasks of assessing probabilities and predicting values to simpler judgmental operations. In general, these heuristics are quite useful, but sometimes they lead to severe and systematic errors.",
                        primarySourceAuthor = "Amos Tversky & Daniel Kahneman · Judgment under Uncertainty: Heuristics and Biases (Science, 1974)",
                        globalContextNote = "In medicine, Base-Rate Neglect causes even trained clinicians to misread a 99%-accurate test for a 1-in-10,000 disease: because false positives outnumber true cases nearly 100 to 1, a positive result still leaves illness unlikely until confirmed.",
                        proScholarNote = "Notice the crucial distinction: a NON-fallacious slippery slope is a legitimate empirical argument WHEN it documents concrete causal mechanisms (e.g., legal precedent creep or ratchet incentives) linking Step A to Step Z; it becomes fallacious only when leaping by assertion alone.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Sequence does not prove causation (post hoc), slopes need real causal links, and vivid stories easily blind us to base rates and disconfirming evidence."
                    ),
                    StoryCard(
                        id = "phil_le_c_fal_3",
                        chapterLabel = "CHAPTER III · THE FALLACY FALLACY",
                        heading = "Why Spotting a Fallacy Never Proves the Opposite Conclusion",
                        dateStamp = "Critical Thinking Hygiene",
                        narrative = "Once learners memorize Latin fallacy names, a subtle trap beckons: the Fallacy Fallacy—assuming that because someone defended a claim with a sloppy or fallacious argument, their conclusion MUST therefore be false. Suppose a neighbor argues, 'You should wear a seatbelt because my lucky horoscope said so.' That reasoning is completely terrible, yet wearing a seatbelt still saves lives! True philosophical skill never uses fallacy labels as debate weapons to shut down inquiry; instead, it separates bad reasoning from truth and asks whether stronger, cleaner evidence exists for the underlying claim.",
                        globalContextNote = "Ancient Indian Nyāya debate manuals (vāda vs. vitaṇḍā) drew a timeless ethical line between truth-seeking dialogue (vāda) and purely destructive point-scoring wrangling (vitaṇḍā) aimed solely at embarrassing rivals.",
                        proScholarNote = "Formally, demonstrating that an argument P ⊢ C is invalid or fallacious proves only that P fails to establish C—it NEVER establishes ¬C. Inferring ¬C from bad support for C is itself an invalid leap.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "A bad argument fails to support its conclusion, but never proves the opposite—use fallacy diagnosis to clarify truth, not as a verbal knockout punch."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_fal_1",
                        prompt = "Order these milestones in fallacy analysis and cognitive bias research chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_fal_o1", "Aristotle catalogs thirteen formal and informal errors in Sophistical Refutations", "c. 350 BCE"),
                            ChronologyEventItem("phil_le_fal_o2", "Amos Tversky and Daniel Kahneman publish Heuristics and Biases exposing base-rate neglect", "1974"),
                            ChronologyEventItem("phil_le_fal_o3", "Nicholas Shackel coins the 'Motte-and-Bailey' rhetorical fallacy in Metaphilosophy", "2005")
                        ),
                        historianExplanation = "Modern critical reasoning unites ancient rhetorical fallacy catalogs with empirical cognitive psychology and contemporary argumentation theory."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_fal_2",
                        prompt = "Match each reasoning error with its exact diagnostic signature.",
                        pairs = listOf(
                            ConceptPair("phil_le_fal_m1", "Motte-and-Bailey", "Advancing a bold thesis, then retreating to an uncontroversial truism under critique"),
                            ConceptPair("phil_le_fal_m2", "Post Hoc Ergo Propter Hoc", "Concluding that Event A caused Event B solely because A happened before B"),
                            ConceptPair("phil_le_fal_m3", "Fallacy Fallacy", "Assuming a conclusion must be false merely because someone defended it with a flawed argument")
                        ),
                        historianExplanation = "Spotting rhetorical retreats, causal illusions, and the fallacy fallacy keeps analytical reasoning disciplined and fair."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_fal_3",
                        prompt = "When a witness testifies in court about a chemical's safety and opposing counsel reveals the witness was secretly paid $500,000 by the chemical's manufacturer, how should a sharp logician evaluate this disclosure?",
                        excerpt = "In general, these heuristics are quite useful, but sometimes they lead to severe and systematic errors.",
                        options = listOf(
                            "Dismiss the disclosure completely as an illegal abusive ad hominem attack",
                            "Treat the undisclosed conflict as legitimate evidence lowering testimonial credibility—while still requiring independent empirical testing of the underlying chemical data so as not to commit the Fallacy Fallacy",
                            "Conclude automatically with 100% certainty that the chemical is lethal without reviewing any lab trials",
                            "Classify the conflict of interest as a classic example of Modus Tollens"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Relevant conflicts of interest legitimately affect testimonial trust (not an irrelevant personal insult), yet independent scientific evidence must still be tested to establish truth.",
                        distractorNudges = mapOf(
                            0 to "Not every challenge to a speaker is an abusive ad hominem; financial conflict directly bears on testimonial reliability.",
                            2 to "Automatically inferring falsehood from bias alone commits the genetic / fallacy fallacy—you still check the physical evidence.",
                            3 to "Modus Tollens is a formal deductive rule for conditionals, unrelated to witness credibility."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Sophistical Refutations", "Aristotle (c. 350 BCE)", "Earliest systematic Western taxonomy of linguistic and extra-linguistic fallacies."),
                    HistorianSource("Judgment under Uncertainty: Heuristics and Biases", "Amos Tversky & Daniel Kahneman (Science, 1974)", "Landmark paper revealing representativeness, availability, and base-rate neglect."),
                    HistorianSource("The Vacuity of Postmodernist Methodology", "Nicholas Shackel (Metaphilosophy, 2005)", "Coins and formalizes the Motte-and-Bailey dialectical strategy.")
                )
            ),

            // ── LESSON 4 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m1_argument_craft",
                eraId = "phil_le_mod1",
                orderInEra = 4,
                title = "Necessary Conditions, Thought Experiments & Steel-Manning",
                subtitle = "Necessary vs. sufficient conditions, counterexample hunting, reductio ad absurdum, Principle of Charity & intuition pumps",
                region = "Argumentation & Method",
                dateLabel = "Ancient Dialectic – Modern Analytic Philosophy",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Why do the sharpest thinkers deliberately make their opponent's argument STRONGER before attempting to refute it?",
                overviewSummary = "Build the philosopher's core analytical toolkit: separate necessary from sufficient conditions, deploy reductio ad absurdum, steel-man rivals via the Principle of Charity, and test theories with thought experiments.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_crf_1",
                        chapterLabel = "CHAPTER I · NECESSARY VS. SUFFICIENT",
                        heading = "How Philosophers Stress-Test Definitions With Counterexamples",
                        dateStamp = "Conceptual Analysis · Socrates to Analytic Philosophy",
                        narrative = "Whenever someone proposes a bold rule—'Being a citizen is enough to vote' or 'Knowledge is justified true belief'—a philosopher reaches immediately for two precision calipers: Necessary and Sufficient conditions. Oxygen is NECESSARY for fire (no oxygen, no fire), yet NOT sufficient (rooms full of oxygen don't spontaneously burst into flame). Conversely, being born in Mumbai is SUFFICIENT to be born in India, yet NOT necessary (you could be born in Chennai). One single counterexample showing a definition is too narrow (fails necessity) or too broad (fails sufficiency) forces the entire theory back to the drawing board.",
                        primarySourceQuote = "I am not asking you to tell me one or two of the many pious actions, but that form itself that makes all pious actions pious.",
                        primarySourceAuthor = "Plato · Euthyphro, 6d (c. 395 BCE)",
                        globalContextNote = "Lawyers and software engineers use identical precision daily: every statutory eligibility rule and API contract specifies which conditions are individually necessary and jointly sufficient.",
                        proScholarNote = "Formally: P is sufficient for Q iff (P → Q); P is necessary for Q iff (Q → P); and P is both necessary and sufficient iff (P ↔ Q). Counterexample hunting checks for (P ∧ ¬Q) to refute sufficiency or (Q ∧ ¬P) to refute necessity.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "A single edge-case counterexample is just pedantic nitpicking that can be ignored if a universal rule works most of the time.",
                            "For a statistical trend, exceptions are normal—but for a strict universal definition ('All X are Y' or 'If and only if'), a single genuine counterexample mathematically falsifies the claim and reveals what hidden condition the definition missed."
                        ),
                        plainEnglishTakeaway = "Necessary conditions are mandatory ingredients; sufficient conditions guarantee the result—and one clean counterexample instantly refines sloppy definitions."
                    ),
                    StoryCard(
                        id = "phil_le_c_crf_2",
                        chapterLabel = "CHAPTER II · REDUCTIO & THOUGHT EXPERIMENTS",
                        heading = "Testing Ideas to Breaking Point in the Laboratory of the Mind",
                        dateStamp = "Euclid, Galileo & Daniel Dennett",
                        narrative = "How do philosophers test ethical, scientific, or metaphysical ideas when physical laboratories cannot run the experiment? Two classic instruments lead the way. First, Reductio ad Absurdum ('reduction to absurdity'): temporarily assume a claim is true and follow its strict logical consequences until it hits an unmistakable contradiction—just as Euclid proved there are infinitely many prime numbers. Second, Thought Experiments—what philosopher Daniel Dennett called 'intuition pumps'—from Galileo dropping linked heavy and light weights in his mind to Judith Jarvis Thomson's Violinist or John Rawls's Veil of Ignorance, isolating one exact moral or causal variable at a time.",
                        primarySourceQuote = "Assume there are only finitely many prime numbers; multiply them all together and add one—that new number cannot be divided by any prime on your list, contradicting the assumption.",
                        primarySourceAuthor = "Euclid · Elements, Book IX, Proposition 20 (c. 300 BCE, paraphrase)",
                        globalContextNote = "Albert Einstein's 1907 elevator and chasing-a-light-beam thought experiments reshaped physics before a single telescope confirmed gravitational light-bending in 1919.",
                        proScholarNote = "Dennett (Intuition Pumps and Other Tools for Thinking, 2013) warns that thought experiments can misfire if they secretly smuggle unrealistic physics or emotional framing—so philosophers 'turn the knobs' by varying details to check whether our intuition stays stable.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Reductio ad absurdum disproves a claim by deriving a contradiction from it, while thought experiments isolate tricky principles by varying one assumption at a time."
                    ),
                    StoryCard(
                        id = "phil_le_c_crf_3",
                        chapterLabel = "CHAPTER III · CHARITY & STEEL-MANNING",
                        heading = "Why Refuting the Strongest Version Is the Only Real Victory",
                        dateStamp = "Donald Davidson (1973) & Daniel Dennett (2013)",
                        narrative = "Anyone can win a fake fight against a weak caricature. Philosophers instead practice the Principle of Charity—formalized by Donald Davidson—and its active cousin, Steel-Manning: before criticizing an opposing position, reconstruct the clearest, smartest, best-evidenced version of that view that its own defenders would proudly sign off on. As John Stuart Mill warned in On Liberty, 'He who knows only his own side of the case knows little of that.' If your objection still stands against the steel-man, your reasoning is genuinely rock-solid; if the steel-man defeats you, you just upgraded your own understanding.",
                        primarySourceQuote = "He who knows only his own side of the case, knows little of that. His reasons may be good, and no one may have been able to refute them. But if he is equally unable to refute the reasons on the opposite side... he has no ground for preferring either opinion.",
                        primarySourceAuthor = "John Stuart Mill · On Liberty, Chapter II (1859)",
                        globalContextNote = "Classical Indian philosophical treatises institutionalized steel-manning centuries earlier as the Pūrvapakṣa method: an author was honor-bound to state a rival school's strongest possible argument first—often so faithfully that lost schools survive today only inside their opponents' texts!",
                        proScholarNote = "Anatol Rapoport's four-step rules (popularized by Dennett) require: (1) re-express your target's position so clearly they say 'thanks, I wish I'd put it that way,' (2) list points of agreement, (3) mention what you learned from them, and ONLY THEN offer critique.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Steel-manning—like India's classical Pūrvapakṣa tradition—forces you to engage the strongest version of an opposing view, ensuring genuine discovery rather than shallow tribal scoring."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_crf_1",
                        prompt = "Order these landmarks in philosophical methodology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_crf_o1", "Plato's Euthyphro models Socratic counterexample testing of necessary and sufficient definitions", "c. 395 BCE"),
                            ChronologyEventItem("phil_le_crf_o2", "Euclid proves the infinitude of prime numbers using reductio ad absurdum", "c. 300 BCE"),
                            ChronologyEventItem("phil_le_crf_o3", "John Stuart Mill defends engaging the strongest opposing arguments in On Liberty", "1859")
                        ),
                        historianExplanation = "From Socratic definition testing and Euclidean reductio proofs to Mill's epistemic humility, analytical method has steadily sharpened how thinkers separate truth from illusion."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_crf_2",
                        prompt = "Match each analytical tool with its exact logical function.",
                        pairs = listOf(
                            ConceptPair("phil_le_crf_m1", "Necessary Condition", "A requirement that MUST hold for Q to be true, though it may not guarantee Q alone"),
                            ConceptPair("phil_le_crf_m2", "Reductio ad Absurdum", "Disproving a hypothesis by assuming it true and deriving a logical contradiction"),
                            ConceptPair("phil_le_crf_m3", "Steel-Manning", "Reconstructing an opponent's strongest, clearest case before offering any criticism")
                        ),
                        historianExplanation = "Mastering necessity/sufficiency, reductio, and steel-manning turns casual debate into rigorous philosophical inquiry."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_crf_3",
                        prompt = "Suppose someone claims: 'Having a university degree is BOTH necessary and sufficient for being a brilliant engineer.' Which counterexample cleanly refutes the NECESSITY half of that claim?",
                        excerpt = "I am not asking you to tell me one or two of the many pious actions, but that form itself that makes all pious actions pious.",
                        options = listOf(
                            "A graduate with a university degree who struggles to build reliable bridges",
                            "A self-taught inventor without a university degree who designs groundbreaking, award-winning aircraft engines",
                            "A university engineering professor who holds two degrees and won a Nobel Prize",
                            "A student who enjoys philosophy more than mechanical engineering"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Necessity says 'no degree → not a brilliant engineer'; showing a brilliant engineer WITHOUT a degree refutes necessity, whereas a struggling graduate refutes sufficiency.",
                        distractorNudges = mapOf(
                            0 to "A graduate who struggles refutes SUFFICIENCY ('degree guarantees brilliance'), not necessity.",
                            2 to "That example is consistent with both necessity and sufficiency—it is not a counterexample.",
                            3 to "This doesn't test either the degree condition or engineering brilliance."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Euthyphro & Elements Book IX", "Plato (c. 395 BCE) & Euclid (c. 300 BCE)", "Classic prototypes of conceptual definition testing and reductio ad absurdum."),
                    HistorianSource("On Liberty", "John Stuart Mill (1859)", "Enduring epistemic defense of engaging the strongest rival arguments."),
                    HistorianSource("Intuition Pumps and Other Tools for Thinking", "Daniel C. Dennett (2013)", "Modern manual on Rapoport's rules, steel-manning, and disciplined thought experiments.")
                )
            )
        )
    )

    val module2 = HistoricalEra(
        id = "phil_le_mod2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Theories of Knowledge & Skepticism",
        subtitle = "Gettier, Radical Doubt, Rationalism, Empiricism & Justification",
        dateRange = "c. 380 BCE – Present",
        bannerResId = null,
        artifactName = "Plato's Theaetetus Scroll & Descartes' Meditations",
        artifactOrigin = "Athens, Song, Amsterdam, Königsberg & Detroit · c. 380 BCE – Present",
        artifactDescription = "From Plato's Justified True Belief and Gettier's 1963 shock to Descartes' Evil Demon, Zhuangzi's Butterfly Dream, Kant's Copernican Revolution, and Agrippa's Trilemma.",
        lessons = listOf(
            // ── LESSON 5 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m2_jtb_gettier",
                eraId = "phil_le_mod2",
                orderInEra = 1,
                title = "What Is Knowledge? Plato's JTB & The Gettier Shock",
                subtitle = "Plato's Theaetetus & Meno, Edmund Gettier's 1963 3-page paper, epistemic luck, and post-Gettier safety & sensitivity theories",
                region = "Epistemology & Justification",
                dateLabel = "c. 380 BCE – 1963 · Plato to Edmund Gettier",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If you glance at a broken clock that happens to be stuck at the exact right minute, you hold a justified true belief about the time—so why don't you actually KNOW what time it is?",
                overviewSummary = "Trace the 2,300-year consensus on knowledge as Justified True Belief (JTB), watch Edmund Gettier's three-page 1963 paper shatter it with epistemic luck, and explore modern post-Gettier fixes.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_get_1",
                        chapterLabel = "CHAPTER I · PLATO'S THREE PILLARS",
                        heading = "Why True Belief Alone Isn't Yet Knowledge",
                        dateStamp = "Plato · Meno & Theaetetus (c. 380 BCE)",
                        narrative = "Imagine guessing 'Heads!' before a coin flip and guessing right. Your belief is true—yet you didn't KNOW it would land heads; you merely got lucky. In his dialogues Meno and Theaetetus, Plato captured why knowledge is more valuable than mere true opinion: like tethered statues of Daedalus, knowledge is tied down by a rational account (logos). For over two millennia, philosophers distilled Plato's insight into the classic tripartite analysis—Justified True Belief (JTB): you know proposition P if and only if (1) P is true, (2) you believe P, and (3) you have good justification for believing P.",
                        primarySourceQuote = "True opinions, as long as they remain, are a fine thing and all they do is good, but they are not willing to remain long, and they escape from a man's mind, so that they are not worth much until one ties them down by giving an account of the reason why.",
                        primarySourceAuthor = "Plato · Meno, 97e–98a (c. 385 BCE)",
                        globalContextNote = "Centuries before Gettier, 8th-century Indian Buddhist epistemologist Dharmottara noticed the exact same luck problem: a traveler sees dust swirling over a mirage-like fire, infers fire, and happens to be right only because a hidden fire is burning nearby!",
                        proScholarNote = "Plato's Meno problem also launches contemporary 'value-of-knowledge' debates (Linda Zagzebski, Duncan Pritchard): why does knowledge matter more than merely true belief if both guide action equally well in the short run?",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Having strong, rational evidence for a belief that turns out to be factually true is always sufficient for genuine knowledge.",
                            "Edmund Gettier (1963) proved that a belief can be simultaneously true AND rationally justified yet still fail to be knowledge whenever truth and justification connect only by double epistemic luck."
                        ),
                        plainEnglishTakeaway = "Plato showed knowledge needs truth, belief, and rational justification—separating genuine understanding from lucky guesses."
                    ),
                    StoryCard(
                        id = "phil_le_c_get_2",
                        chapterLabel = "CHAPTER II · THE THREE-PAGE EARTHQUAKE",
                        heading = "How Edmund Gettier Shattered a 2,300-Year Definition",
                        dateStamp = "Edmund Gettier · Analysis (June 1963)",
                        narrative = "In June 1963, a little-known Wayne State professor named Edmund Gettier published a three-page paper titled 'Is Justified True Belief Knowledge?'—and upended modern epistemology overnight. In his famous job-and-coins case, Smith has overwhelming evidence that Jones will get a job and has ten coins in his pocket, so Smith rationally infers: 'The person who will get the job has ten coins in their pocket.' Surprise: SMITH himself unexpectedly wins the job—and unknowingly happens to have ten coins in his own pocket! Smith's belief is true AND justified—yet pure epistemic luck robbed him of knowledge.",
                        primarySourceQuote = "I shall begin by noting two points. First, in that sense of 'justified' in which S's being justified in believing P is a necessary condition of S's knowing that P, it is possible for a person to be justified in believing a proposition that is in fact false.",
                        primarySourceAuthor = "Edmund L. Gettier · Is Justified True Belief Knowledge? (Analysis, 1963)",
                        globalContextNote = "Bertrand Russell's earlier 1948 stopped-clock example and Alvin Goldman's 1976 Fake Barn County (seeing the one real barn among 99 paper façades) show Gettier luck arises even in direct perception, not just logical inference.",
                        proScholarNote = "Every Gettier case exploits two fallibilist moves: (1) justification does not entail truth, so bad luck makes a justified premise false; (2) a second stroke of good luck makes the resulting belief true anyway—severing the epistemic link between evidence and reality.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Gettier's 1963 paper proved Justified True Belief is NOT sufficient for knowledge because double luck can make a justified belief true for the wrong reason."
                    ),
                    StoryCard(
                        id = "phil_le_c_get_3",
                        chapterLabel = "CHAPTER III · THE POST-GETTIER QUEST",
                        heading = "No False Lemmas, Safety, Sensitivity & Knowledge-First",
                        dateStamp = "Alvin Goldman, Robert Nozick & Timothy Williamson",
                        narrative = "How did epistemologists try to repair JTB after 1963? Early fixes added a fourth condition—'No False Lemmas' (your chain of reasoning cannot pass through a false hidden premise)—yet Fake Barn County broke that fix too because no false inference occurred! Later thinkers demanded modal robustness: Robert Nozick proposed Sensitivity ('if P were false, you wouldn't believe it'), Ernest Sosa and Duncan Pritchard advanced Safety ('you couldn't easily have been wrong using that method'), and Timothy Williamson flipped the entire project with 'Knowledge-First' epistemology—treating knowledge itself as fundamental rather than a LEGO kit of parts.",
                        globalContextNote = "Virtue Epistemology (Ernest Sosa's archer metaphor) defines knowledge as 'apt belief': just as a master archer's bullseye counts as skillful ONLY if accuracy manifests competence rather than a lucky gust of wind.",
                        proScholarNote = "Linda Zagzebski ('The Inescapability of Gettier Problems', 1994) demonstrated mathematically that ANY analysis of knowledge where justification falls short of entailing truth can be Gettiered by engineering a paired bad-luck/good-luck scenario.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Post-Gettier theories ask that true beliefs track reality reliably and safely—or follow virtue epistemology by requiring truth to result directly from intellectual skill, not luck."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_get_1",
                        prompt = "Order these milestones in the definition of knowledge chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_get_o1", "Plato distinguishes tethered knowledge from fleeting true opinion in the Meno and Theaetetus", "c. 380 BCE"),
                            ChronologyEventItem("phil_le_get_o2", "Indian Buddhist logician Dharmottara describes a dust-and-fire epistemic luck counterexample", "c. 770 CE"),
                            ChronologyEventItem("phil_le_get_o3", "Edmund Gettier publishes his three-page Analysis paper refuting JTB as sufficient for knowledge", "1963")
                        ),
                        historianExplanation = "Concerns about epistemic luck surfaced in ancient Greece and medieval India long before Edmund Gettier's concise 1963 paper transformed analytic epistemology."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_get_2",
                        prompt = "Match each post-Gettier epistemological concept with its exact test.",
                        pairs = listOf(
                            ConceptPair("phil_le_get_m1", "Justified True Belief (JTB)", "Classical tripartite analysis requiring truth, belief, and rational justification"),
                            ConceptPair("phil_le_get_m2", "Safety Condition", "Requires that in nearby possible worlds using the same method, you could not easily believe falsely"),
                            ConceptPair("phil_le_get_m3", "Virtue Epistemology", "Requires that a belief's truth directly manifests cognitive competence rather than lucky accident")
                        ),
                        historianExplanation = "Each approach tries to close the gap between rational justification and lucky coincidence exposed by Gettier cases."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_get_3",
                        prompt = "In Alvin Goldman's 'Fake Barn County' case, Henry looks directly at the one real barn standing among 99 convincing papier-mâché barn façades and forms the belief 'That is a barn.' Why did this case defeat the 'No False Lemmas' fix to Gettier?",
                        excerpt = "It is possible for a person to be justified in believing a proposition that is in fact false.",
                        options = listOf(
                            "Because Henry's belief 'That is a barn' is actually false since no real barn exists",
                            "Because Henry never reasoned through any false intermediate premise—he just used direct perception—yet his belief was still unsafely right only by environmental luck",
                            "Because human vision can never count as justification in epistemology",
                            "Because Plato proved that architectural objects cannot be known"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Fake Barn County contains zero false inferential steps, proving that environmental epistemic luck can undermine knowledge even in direct, non-inferential perception.",
                        distractorNudges = mapOf(
                            0 to "Henry IS looking at the single real barn, so his belief is genuinely true.",
                            2 to "Perceptual reliability normally yields knowledge—the problem here is the deceptive nearby environment.",
                            3 to "Plato never claimed barns are unknowable; Fake Barn County specifically targets the No-False-Lemmas condition."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Meno & Theaetetus", "Plato (c. 385–369 BCE)", "Foundational dialogues framing knowledge as true belief tethered by rational logos."),
                    HistorianSource("Is Justified True Belief Knowledge?", "Edmund L. Gettier (Analysis, 1963)", "Three-page classic overturning the sufficiency of Justified True Belief."),
                    HistorianSource("Knowledge and Its Limits & A Virtue Epistemology", "Timothy Williamson (2000) & Ernest Sosa (2007)", "Landmark post-Gettier frameworks: Knowledge-First and AAA virtue epistemology.")
                )
            ),

            // ── LESSON 6 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m2_radical_skepticism",
                eraId = "phil_le_mod2",
                orderInEra = 2,
                title = "Radical Skepticism: Descartes' Demon to Zhuangzi's Butterfly",
                subtitle = "Pyrrhonian epoché, Descartes' Evil Demon & Cogito, Putnam's Brain-in-a-Vat, G.E. Moore's hand, and Zhuangzi's Butterfly Dream",
                region = "Skepticism & Rationalism",
                dateLabel = "c. 300 BCE – 1981 · Zhuangzi, Sextus, Descartes & Putnam",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "How can you be 100% certain right now that you are reading on a real phone rather than dreaming, being tricked by a demon, or floating as a brain in a simulated vat?",
                overviewSummary = "Journey across the deepest skeptical challenges ever conceived—from Pyrrhonian tranquility and Zhuangzi's Butterfly Dream to Descartes' Evil Demon, Moore's common-sense hand, and Putnam's Brain-in-a-Vat.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_skp_1",
                        chapterLabel = "CHAPTER I · ANCIENT DOUBT & TRANQUILITY",
                        heading = "Pyrrhonian Epoché & Zhuangzi's Butterfly Dream",
                        dateStamp = "Zhuangzi (c. 300 BCE) & Sextus Empiricus (c. 200 CE)",
                        narrative = "Long before sci-fi simulations, ancient thinkers across Eurasia used radical doubt to humble dogmatic certainty. In ancient Greece, Pyrrhonian skeptics (preserved by Sextus Empiricus) noticed that for every dogmatic claim, an equally strong counter-argument exists—recommending epoché (suspension of judgment), which surprisingly brought ataraxia (deep peace of mind) rather than anxiety. Across the world in Warring States China, Daoist master Zhuangzi awoke from dreaming he was a fluttering butterfly and posed epistemology's most poetic riddle: am I Zhuangzi who dreamed of being a butterfly, or a butterfly now dreaming I am Zhuangzi?",
                        primarySourceQuote = "Suddenly he woke up and there he was, solid and unmistakable Zhuang Zhou. But he didn't know if he was Zhuang Zhou who had dreamed he was a butterfly, or a butterfly dreaming he was Zhuang Zhou.",
                        primarySourceAuthor = "Zhuangzi · Inner Chapters, 'Discussion on Making All Things Equal' (c. 300 BCE)",
                        globalContextNote = "Notice the cultural contrast: whereas modern Western skepticism treats dream-doubt as an alarming crisis to defeat, Zhuangzi and Pyrrho treated the limits of certainty as a doorway to humility, openness, and serenity.",
                        proScholarNote = "Academic Skeptics (Carneades) claimed 'we know nothing,' which Pyrrhonists criticized as secret negative dogmatism—insisting true skeptics suspend judgment even on whether knowledge is impossible.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Philosophical skeptics genuinely walk into traffic because they refuse to believe physical objects exist.",
                            "Even radical Pyrrhonists and David Hume lived normally by everyday appearances and custom; philosophical skepticism tests whether our ordinary beliefs possess ULTIMATE rational justification, not whether we should dodge oncoming buses."
                        ),
                        plainEnglishTakeaway = "Ancient Greek Pyrrhonism and Chinese Daoism used dream and perspective doubt to puncture dogmatism and cultivate epistemic humility."
                    ),
                    StoryCard(
                        id = "phil_le_c_skp_2",
                        chapterLabel = "CHAPTER II · DESCARTES' METHOD OF DOUBT",
                        heading = "The Evil Demon & The Unshakeable Cogito",
                        dateStamp = "René Descartes · Meditations on First Philosophy (1641)",
                        narrative = "Unlike Pyrrhonists who welcomed doubt, French mathematician René Descartes used hyperbolic doubt as a demolition hammer to find one unshakeable bedrock for modern science. In his 1641 Meditations, Descartes pushed doubt through three escalating waves: senses sometimes deceive us (bent oars in water); vivid dreams feel indistinguishable from waking life; and finally, an all-powerful Evil Demon (malin génie) might systematically fabricate even mathematics and the physical world! Yet at the bottom of the abyss, Descartes struck solid granite: even if a demon deceives me right now, I MUST exist in order to be deceived—Cogito, ergo sum ('I think, therefore I am').",
                        primarySourceQuote = "I will suppose then, not that God, who is supremely good, is the source of truth, but that some malicious demon of the utmost power and cunning has employed all his energies in order to deceive me... I am, I exist, is necessarily true whenever it is put forward by me or conceived in my mind.",
                        primarySourceAuthor = "René Descartes · Meditations on First Philosophy, I & II (1641)",
                        globalContextNote = "Six centuries before Descartes, Persian polymath Ibn Sīnā (Avicenna) devised the 'Floating Man' thought experiment—imagining a human suspended in air with zero sensory input who would STILL immediately know their own self-existence.",
                        proScholarNote = "Descartes' famous escape from the Evil Demon via a non-deceiving God drew immediate fire as the 'Cartesian Circle' (Antoine Arnauld, 1641): using clear-and-distinct perception to prove God exists, while relying on God's existence to guarantee clear-and-distinct perception.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Descartes pushed skepticism to its absolute limit with the Evil Demon—proving that the very act of doubting guarantees the doubter's own existence."
                    ),
                    StoryCard(
                        id = "phil_le_c_skp_3",
                        chapterLabel = "CHAPTER III · BRAINS IN VATS & MOORE'S HAND",
                        heading = "How Modern Epistemology Answers Simulation Skepticism",
                        dateStamp = "G. E. Moore (1939) & Hilary Putnam (1981)",
                        narrative = "Today Descartes' Evil Demon wears a silicon upgrade: the Brain-in-a-Vat (or simulation) hypothesis. How do contemporary philosophers fight back? Cambridge philosopher G. E. Moore flipped the burden of proof in 1939 with his famous 'Moorean Shift': holding up his two hands, he argued I am far more certain 'Here is one hand' than of any abstract skeptical premise—so by Modus Tollens, the skeptical premise must be false! In 1981, Hilary Putnam added a clever semantic judo throw (Semantic Externalism): a lifelong vat-brain has never causally interacted with real vats or brains, so its words cannot even mean 'I am a brain in a vat'—making the hypothesis self-refuting.",
                        globalContextNote = "Contemporary Epistemic Contextualism (Keith DeRose, David Lewis) adds that 'know' shifts standards with context: in everyday life you genuinely KNOW you have hands, even if an ultra-high philosophy-seminar standard raises skeptical possibilities.",
                        proScholarNote = "The classic Skeptical Argument uses Closure: (1) If I know I have hands, then I know I'm not a BIV; (2) I don't know I'm not a BIV; (3) ∴ I don't know I have hands. Moore accepts Closure and flips (2); Nozick denies Closure; Contextualists adjust the threshold of 'know.'",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Modern thinkers counter simulation skepticism through Moore's common-sense reversal, Putnam's causal theory of meaning, and context-sensitive standards of knowledge."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_skp_1",
                        prompt = "Order these landmarks in global skepticism and anti-skeptical replies chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_skp_o1", "Zhuangzi composes the Butterfly Dream questioning waking vs. dreaming certainty", "c. 300 BCE"),
                            ChronologyEventItem("phil_le_skp_o2", "René Descartes publishes Meditations introducing the Evil Demon and Cogito", "1641"),
                            ChronologyEventItem("phil_le_skp_o3", "Hilary Putnam deploys semantic externalism against the Brain-in-a-Vat hypothesis", "1981")
                        ),
                        historianExplanation = "Skeptical thought experiments evolved from Daoist dreams and Cartesian demons into modern neuroscience and philosophy-of-language debates."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_skp_2",
                        prompt = "Match each skeptical or anti-skeptical move with its exact mechanism.",
                        pairs = listOf(
                            ConceptPair("phil_le_skp_m1", "Pyrrhonian Epoché", "Suspending judgment between equally balanced arguments to achieve mental tranquility (ataraxia)"),
                            ConceptPair("phil_le_skp_m2", "Moorean Shift", "Using Modus Tollens from 'Here is one hand' to reject abstract skeptical premises"),
                            ConceptPair("phil_le_skp_m3", "Semantic Externalism (Putnam)", "Argues words refer only via causal contact with real objects, making 'I am a lifelong BIV' self-refuting")
                        ),
                        historianExplanation = "Each strategy targets a distinct link in the skeptical argument—suspension of dogma, common-sense certainty, or linguistic reference."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_skp_3",
                        prompt = "What exact structural objection did Antoine Arnauld raise as the 'Cartesian Circle' against Descartes' escape from the Evil Demon in the Meditations?",
                        excerpt = "I am, I exist, is necessarily true whenever it is put forward by me or conceived in my mind.",
                        options = listOf(
                            "That Descartes failed to speak ancient Greek when writing in Paris",
                            "That Descartes appeared to use clear-and-distinct ideas to prove a non-deceiving God exists, while simultaneously relying on God's existence to validate clear-and-distinct ideas",
                            "That Descartes proved conclusively that no human being actually exists",
                            "That G. E. Moore's hand disproved the Cogito by Modus Ponens"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Arnauld spotted an apparent circularity between trusting clear-and-distinct reason to prove God and needing God to guarantee clear-and-distinct reason against the Evil Demon.",
                        distractorNudges = mapOf(
                            0 to "Language had nothing to do with Arnauld's famous logical critique in the Fourth Objections.",
                            2 to "Descartes' Cogito established the exact opposite: self-existence is indubitable.",
                            3 to "Moore affirmed ordinary external-world knowledge alongside self-existence, never denying the Cogito."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Zhuangzi & Outlines of Pyrrhonism", "Zhuang Zhou (c. 300 BCE) & Sextus Empiricus (c. 200 CE)", "Foundational Eastern and Western classics of skeptical humility and epoché."),
                    HistorianSource("Meditations on First Philosophy", "René Descartes (1641)", "Introduces methodical doubt, the Evil Demon, and Cogito, ergo sum."),
                    HistorianSource("Proof of an External World & Reason, Truth and History", "G. E. Moore (1939) & Hilary Putnam (1981)", "Landmark modern anti-skeptical replies via common-sense reversal and semantic externalism.")
                )
            ),

            // ── LESSON 7 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m2_rationalism_empiricism",
                eraId = "phil_le_mod2",
                orderInEra = 3,
                title = "Rationalism, Empiricism & Kant's Copernican Revolution",
                subtitle = "Innate a priori reason (Descartes, Spinoza, Leibniz) vs. tabula rasa experience (Locke, Berkeley, Hume), and Kant's synthetic a priori synthesis",
                region = "Empiricism & Synthesis",
                dateLabel = "1641 – 1781 · Continental Reason, British Experience & Königsberg",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Do we discover deep truths like mathematics and causality by pure reason alone, by recording sensory experience on a blank slate—or does our own mind actively structure reality?",
                overviewSummary = "Compare Continental Rationalism and British Empiricism head-to-head, then explore Immanuel Kant's bold 'Copernican Revolution' uniting both through the synthetic a priori.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_rat_1",
                        chapterLabel = "CHAPTER I · TWO GREAT ENLIGHTENMENT CAMPS",
                        heading = "A Priori Reason vs. The Blank Slate of Experience",
                        dateStamp = "17th–18th Century · Descartes, Leibniz, Locke & Hume",
                        narrative = "During the 17th and 18th centuries, European philosophy split into a titanic clash over the origin of knowledge. Continental Rationalists—René Descartes, Baruch Spinoza, and Gottfried Leibniz—insisted that sensory impressions are shifting and incomplete; genuine universal truths in mathematics, geometry, and metaphysics come a priori (independent of experience) through innate rational structures. British Empiricists—John Locke, George Berkeley, and David Hume—fired back that the newborn mind begins as a tabula rasa ('blank slate') with zero innate ideas: every concept enters first through sensory perception and reflection, as summarized in Locke's empiricist motto.",
                        primarySourceQuote = "Let us then suppose the mind to be, as we say, white paper, void of all characters, without any ideas; how comes it to be furnished? To this I answer, in one word, from EXPERIENCE.",
                        primarySourceAuthor = "John Locke · An Essay Concerning Human Understanding, Book II, Ch. 1 (1689)",
                        globalContextNote = "Leibniz replied memorably to Locke's blank slate with his 'veined marble' analogy: the mind is not featureless white paper, but a block of marble whose internal veins predispose it to take specific statues—anticipating modern cognitive science and Noam Chomsky's innate universal grammar.",
                        proScholarNote = "Keep two cross-cutting distinctions crisp: (1) A Priori vs. A Posteriori is EPISTEMIC (known independent of vs. dependent on sensory experience); (2) Analytic vs. Synthetic is SEMANTIC (true by word-meaning alone vs. adding substantive new information).",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Rationalists rejected all scientific experiments and Empiricists rejected mathematics and logic.",
                            "Both sides used math and science—their clash was over whether substantive truths about the world require innate a priori principles (Rationalism) or derive strictly from sensory experience plus tautological definitions (Empiricism)."
                        ),
                        plainEnglishTakeaway = "Rationalists traced deep knowledge to innate reason, whereas Empiricists argued every idea originates in sensory experience written onto a blank slate."
                    ),
                    StoryCard(
                        id = "phil_le_c_rat_2",
                        chapterLabel = "CHAPTER II · KANT'S COPERNICAN REVOLUTION",
                        heading = "How the Mind Supplies the Lenses Through Which We Know",
                        dateStamp = "Immanuel Kant · Critique of Pure Reason (1781)",
                        narrative = "Reading David Hume's skepticism about causality 'interrupted my dogmatic slumber,' confessed Prussian philosopher Immanuel Kant. In his monumental 1781 Critique of Pure Reason, Kant proposed a 'Copernican Revolution' in epistemology: instead of assuming our minds passively copy an external world, what if experienced objects must conform to the built-in organizing architecture of the human mind? Just as rose-tinted glasses guarantee everything you see looks rosy, human cognition automatically structures raw sensory input through pure forms of Space and Time and twelve Categories of Understanding—including Causation.",
                        primarySourceQuote = "Thoughts without content are empty, intuitions without concepts are blind... Though all our knowledge begins with experience, it does not follow that it all arises out of experience.",
                        primarySourceAuthor = "Immanuel Kant · Critique of Pure Reason, A51/B75 & B1 (1781/1787)",
                        globalContextNote = "Kant's famous distinction between Phenomena (reality as structured by human cognitive faculties) and Noumena ('things-in-themselves' beyond sensory framing) echoes Buddhist Yogācāra and Advaita Vedānta reflections on how consciousness frames experienced reality.",
                        proScholarNote = "Kant broke Hume's Fork by defending 'Synthetic A Priori' truths (such as arithmetic '7 + 5 = 12' and 'every event has a cause'): substantive (non-tautological) yet universally necessary preconditions for coherent human experience itself.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Kant synthesized both camps: sensory experience supplies the raw material of knowledge, while the mind's own concepts (space, time, causation) organize it into intelligible experience."
                    ),
                    StoryCard(
                        id = "phil_le_c_rat_3",
                        chapterLabel = "CHAPTER III · MODERN AFTERLIFE IN SCIENCE & AI",
                        heading = "Non-Euclidean Geometry, Evolution & Inductive Biases",
                        dateStamp = "19th–21st Century Epistemology",
                        narrative = "Did Kant settle the debate forever? Two major breakthroughs later challenged his claim that Euclidean geometry and Newtonian causality are fixed a priori laws: Albert Einstein's General Relativity revealed that spacetime itself curves non-Euclideanly, and quantum mechanics introduced fundamental indeterminacy. Yet Kant's deeper structural insight triumphed in cognitive science and AI! Evolutionary psychology shows human brains come wired with innate 'core knowledge' of objects and numbers, while machine-learning theorists prove the No Free Lunch theorem: no neural network can learn anything from raw data without built-in architectural 'inductive biases'—digital heirs to Leibniz's veined marble and Kant's categories.",
                        globalContextNote = "Compare 20th-century Logical Positivists (who tried to revive Hume's Fork and abolish synthetic a priori claims) with W. V. O. Quine's famous 1951 critique dissolving even the rigid boundary between analytic and synthetic truths.",
                        proScholarNote = "Michael Friedman (Dynamics of Reason, 2001) updates Kant into the 'relativized a priori': scientific paradigms rely on constitutive mathematical frameworks (like Einstein's tensors) that function a priori inside a paradigm yet can still be revised across scientific revolutions.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Relativity revised Kant's rigid Euclidean claims, yet modern neuroscience and AI confirm his deepest insight: raw data alone teaches nothing without built-in cognitive structure."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_rat_1",
                        prompt = "Order these milestones in the Rationalism–Empiricism–Kant synthesis chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_rat_o1", "John Locke defends the blank-slate mind (tabula rasa) in An Essay Concerning Human Understanding", "1689"),
                            ChronologyEventItem("phil_le_rat_o2", "David Hume awakens Kant's 'dogmatic slumber' with his empiricist critique of causality", "1748"),
                            ChronologyEventItem("phil_le_rat_o3", "Immanuel Kant publishes the Critique of Pure Reason introducing the synthetic a priori", "1781")
                        ),
                        historianExplanation = "Locke's empiricism and Hume's skeptical challenge set the stage for Kant's 1781 transcendental synthesis."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_rat_2",
                        prompt = "Match each epistemological concept with its precise philosophical meaning.",
                        pairs = listOf(
                            ConceptPair("phil_le_rat_m1", "A Priori Knowledge", "Justification independent of particular sensory observation, such as pure logic or math"),
                            ConceptPair("phil_le_rat_m2", "Synthetic A Priori", "Kant's category for substantive, non-tautological truths known necessarily as preconditions of experience"),
                            ConceptPair("phil_le_rat_m3", "Phenomena vs. Noumena", "Kant's contrast between world-as-structured-by-mind and 'things-in-themselves' beyond sensory framing")
                        ),
                        historianExplanation = "These distinctions allow you to read Enlightenment epistemology—and modern debates over innate cognition—with total clarity."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_rat_3",
                        prompt = "What exact philosophical synthesis did Immanuel Kant capture in his famous epigram 'Thoughts without content are empty, intuitions without concepts are blind'?",
                        excerpt = "Thoughts without content are empty, intuitions without concepts are blind... Though all our knowledge begins with experience, it does not follow that it all arises out of experience.",
                        options = listOf(
                            "That blind people cannot acquire empirical knowledge under Kantian epistemology",
                            "That pure rationalist concepts lacking sensory input produce empty speculation, while raw empiricist sensations lacking mental categories remain unintelligible—so genuine knowledge requires BOTH together",
                            "That Kant agreed with John Locke that the human mind starts as completely featureless white paper",
                            "That sensory perceptions completely disprove all laws of mathematics and formal logic"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Kant's epigram rejects both pure Rationalism (empty concepts without sensory data) and naive Empiricism (blind sensory flux without organizing concepts).",
                        distractorNudges = mapOf(
                            0 to "In Kantian vocabulary, 'intuitions' (Anschauungen) means raw sensory presentations, not physical eyesight.",
                            2 to "Kant explicitly rejected Locke's blank slate—insisting our mind contributes active structural forms and categories.",
                            3 to "Kant sought to DEFEND the necessity of mathematics and physics against Humean doubt, not reject them."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("An Essay Concerning Human Understanding", "John Locke (1689)", "Foundational defense of British Empiricism and the tabula rasa thesis."),
                    HistorianSource("New Essays on Human Understanding", "Gottfried Wilhelm Leibniz (1704)", "Rationalist reply introducing the famous 'veined marble' model of innate cognitive structure."),
                    HistorianSource("Critique of Pure Reason", "Immanuel Kant (1781/1787)", "Revolutionary transcendental synthesis bridging Rationalism and Empiricism via the synthetic a priori.")
                )
            ),

            // ── LESSON 8 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m2_structure_justification",
                eraId = "phil_le_mod2",
                orderInEra = 4,
                title = "How Beliefs Stand Up: Foundationalism, Coherentism & Reliabilism",
                subtitle = "Agrippa's Trilemma, Foundationalist basic beliefs, Neurath's Boat & Quine's Web of Belief, and Alvin Goldman's Externalist Reliabilism",
                region = "Epistemology & Justification",
                dateLabel = "c. 1st Century CE – 1979 · Agrippa, Neurath, Quine & Goldman",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "If every belief needs another reason to back it up, why doesn't justification collapse into an endless 'why?' chain, a vicious circle, or sheer guesswork?",
                overviewSummary = "Confront Agrippa's Trilemma—the ultimate regress challenge—and compare the three great architectures of epistemic justification: Foundationalism, Coherentism, and Externalist Reliabilism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_jus_1",
                        chapterLabel = "CHAPTER I · THE REGRESS PROBLEM",
                        heading = "Agrippa's Trilemma & Foundationalism's Bedrock",
                        dateStamp = "Agrippa (c. 1st Century CE) & Classical Foundationalism",
                        narrative = "Every curious five-year-old discovers epistemology's oldest trap: keep asking 'Why?' and any chain of reasons faces Agrippa's Trilemma (later dubbed Münchhausen's Trilemma by Hans Albert). Every justification chain must either (1) stretch backward forever (Infinite Regress), (2) loop back on itself (Circularity), or (3) halt abruptly at an unproven assumption (Dogmatism). Foundationalism escapes by building knowledge like a skyscraper resting on 'basic beliefs'—self-justifying or directly experiential anchors (like 'I feel a sharp pain right now' or '2+2=4') that support upper floors without needing further inferential proof.",
                        primarySourceQuote = "The mode deriving from infinite regress is that in which we say that what is brought forward as a source of conviction needs another such source, which itself needs another, and so ad infinitum, so that we have no point from which to begin.",
                        primarySourceAuthor = "Sextus Empiricus · Outlines of Pyrrhonism, Book I, 166 (Reporting Agrippa's Modes, c. 200 CE)",
                        globalContextNote = "Ancient Indian Nyāya and Mīmāṃsā epistemologists debated this exact regress (anavasthā) centuries before modern Europe—asking whether valid cognition is 'self-illuminating' like a lamp (svataḥ-prāmāṇya) or verified externally (parataḥ-prāmāṇya).",
                        proScholarNote = "While Cartesian classical foundationalism demanded INFALLIBLE basic beliefs, contemporary 'Modest Foundationalism' (Robert Audi, James Pryor) accepts fallible, defeasible basic perceptual beliefs ('it seems to me there is a red mug')—avoiding both skepticism and Wilfrid Sellars's 'Myth of the Given.'",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Foundationalism means basic beliefs can never be questioned, revised, or overturned by later evidence.",
                            "Only strict Cartesian foundationalism demanded infallibility; modern Modest Foundationalism treats perceptual basic beliefs as initially justified yet fully revisable whenever strong counter-evidence appears."
                        ),
                        plainEnglishTakeaway = "Agrippa's Trilemma forces every theory of knowledge to stop the endless 'why?' chain—Foundationalism does so with basic experiential beliefs anchoring higher inferences."
                    ),
                    StoryCard(
                        id = "phil_le_c_jus_2",
                        chapterLabel = "CHAPTER II · RAFTS & WEBS OF BELIEF",
                        heading = "Coherentism: Otto Neurath's Boat & Quine's Web",
                        dateStamp = "Otto Neurath (1932) & W. V. O. Quine (1951)",
                        narrative = "Coherentists reject the skyscraper metaphor completely: there are no untouchable foundation stones! Instead, knowledge resembles a floating raft or spiderweb where beliefs mutually reinforce one another through logical consistency, explanatory fit, and breadth. Philosopher Otto Neurath captured this vividly in 1932: 'We are like sailors who must rebuild their ship on the open sea, never able to dismantle it in dry-dock.' W. V. O. Quine extended this into his 'Web of Belief'—placing sensory observations near the outer rim and logic near the protected center, yet insisting NO single strand is forever immune to revision.",
                        primarySourceQuote = "We are like sailors who on the open sea must rebuild their ship but are never able to start afresh from the bottom... Our statements about the external world face the tribunal of sense experience not individually but only as a corporate body.",
                        primarySourceAuthor = "Otto Neurath (1932) & W. V. O. Quine · Two Dogmas of Empiricism (1951)",
                        globalContextNote = "Forensic investigations and historical reconstructions naturally follow coherentism: a single witness diary or carbon date rarely proves a verdict alone—certainty emerges when dozens of independent clues interlock tightly.",
                        proScholarNote = "Coherentism's classic vulnerability is the 'Isolation Objection' (Laurence BonJour): a brilliant fantasy novel can be 100% internally coherent yet completely disconnected from physical reality—pushing Susan Haack (1993) to fuse both into 'Foundherentism,' modeled on a crossword puzzle combining clues (experience) with intersecting words (coherence).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Coherentism replaces skyscrapers with Neurath's ship and Quine's web—justifying beliefs by how tightly they interlock, though critics note pure coherence still needs contact with reality."
                    ),
                    StoryCard(
                        id = "phil_le_c_jus_3",
                        chapterLabel = "CHAPTER III · EXTERNALISM & RELIABILISM",
                        heading = "Alvin Goldman: Do You Need to Reflect on Your Evidence to Know?",
                        dateStamp = "Alvin Goldman · What Is Justified Belief? (1979)",
                        narrative = "Both classic Foundationalism and Coherentism are typically 'Internalist': they demand that a knower be able to introspect and articulate the reasons inside their own mind. Yet pause and think—does a young child who sees a dog, or a seasoned birdwatcher who spots a rare falcon instantly without listing syllogisms, lack knowledge? In 1979, Alvin Goldman revolutionized epistemology with Process Reliabilism—an Externalist view: a belief is justified if and only if it is produced by a cognitively RELIABLE truth-tracking process (like sharp eyesight, sound memory, or calibrated scientific instruments), whether or not you can recite a philosophical proof of its reliability.",
                        globalContextNote = "Externalist reliabilism aligns seamlessly with modern cognitive neuroscience and evolutionary biology, explaining how animals, children, and rapid expert intuition reliably track truth without reciting formal premises.",
                        proScholarNote = "Reliabilism faces two sharp challenges: the 'Generality Problem' (how narrowly or broadly do we define a belief-forming 'process'?) and Keith Lehrer's 'Truetemp' / BonJour's 'Clairvoyant Norman' counterexamples—asking whether an accurate hidden brain chip counts as justified if the subject has zero reason to trust it.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Externalist Reliabilism grounds justification in reliable truth-producing faculties like perception and memory—explaining everyday knowledge without demanding constant conscious proof."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_jus_1",
                        prompt = "Order these landmarks in the structure of epistemic justification chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_jus_o1", "Agrippa's skeptical modes frame the trilemma of infinite regress, circularity, and dogma", "c. 1st Century CE"),
                            ChronologyEventItem("phil_le_jus_o2", "W. V. O. Quine introduces the holistic 'Web of Belief' in Two Dogmas of Empiricism", "1951"),
                            ChronologyEventItem("phil_le_jus_o3", "Alvin Goldman launches Externalist Process Reliabilism in What Is Justified Belief?", "1979")
                        ),
                        historianExplanation = "Epistemology moved from ancient regress puzzles through 20th-century coherentist webs to naturalized externalist reliability."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_jus_2",
                        prompt = "Match each theory of justification with its core guiding metaphor.",
                        pairs = listOf(
                            ConceptPair("phil_le_jus_m1", "Foundationalism", "A skyscraper anchored on basic non-inferential beliefs supporting upper floors"),
                            ConceptPair("phil_le_jus_m2", "Coherentism", "Neurath's ship rebuilt at sea / Quine's interlocking web of mutually supporting beliefs"),
                            ConceptPair("phil_le_jus_m3", "Process Reliabilism", "A well-calibrated instrument whose justification comes from reliably producing truth")
                        ),
                        historianExplanation = "Comparing skyscrapers, webs, and reliable instruments illuminates why Susan Haack's crossword-puzzle 'Foundherentism' blends experience with mutual fit."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_jus_3",
                        prompt = "What is the 'Isolation Objection' commonly raised against pure Coherentism?",
                        excerpt = "Our statements about the external world face the tribunal of sense experience not individually but only as a corporate body.",
                        options = listOf(
                            "That coherentists refuse to let sailors repair ships while at sea",
                            "That an elaborate fantasy or delusion could be 100% internally consistent yet completely cut off from real-world sensory input—so mere internal fit alone cannot guarantee contact with reality",
                            "That coherentism forbids scientists from revising hypotheses when new experiments contradict them",
                            "That pure coherentism accepts infinite regress as logically desirable"
                        ),
                        correctIndex = 1,
                        historianExplanation = "If justification depended solely on internal agreement among beliefs, a tightly self-consistent fairy tale would score as justified despite zero empirical anchor.",
                        distractorNudges = mapOf(
                            0 to "Neurath's boat metaphor actually CELEBRATES revising beliefs incrementally while underway.",
                            2 to "Quine's Web of Belief explicitly emphasizes that beliefs are revised continually to restore coherence with sensory experience.",
                            3 to "Infinite regress is embraced by 'Infinitism' (Peter Klein), not Coherentism."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Outlines of Pyrrhonism (Agrippa's Five Modes)", "Sextus Empiricus (c. 200 CE)", "Classic formulation of Agrippa's Trilemma of regress, circularity, and arbitrary assumption."),
                    HistorianSource("Two Dogmas of Empiricism", "W. V. O. Quine (Philosophical Review, 1951)", "Pioneers epistemic holism and the Web of Belief."),
                    HistorianSource("What Is Justified Belief? & Evidence and Inquiry", "Alvin Goldman (1979) & Susan Haack (1993)", "Establish Process Reliabilism and Foundherentism's crossword-puzzle synthesis.")
                )
            )
        )
    )
}

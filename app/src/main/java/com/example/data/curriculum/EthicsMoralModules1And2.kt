package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object EthicsMoralModules1And2 {

    val module1 = HistoricalEra(
        id = "phil_eth_mod1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "Normative Ethics: Virtue, Duty & Consequences",
        subtitle = "The Four Great Frameworks for Deciding What Is Right",
        dateRange = "c. 350 BCE – Present",
        bannerResId = null,
        artifactName = "Nicomachean Ethics, Categorical Imperative & Utility",
        artifactOrigin = "Athens, Königsberg, London & Cambridge MA · c. 350 BCE – Present",
        artifactDescription = "From Aristotle's eudaimonia and Kant's duty to Bentham and Mill's utilitarianism, Scanlon's contractualism, and Carol Gilligan's Ethics of Care.",
        lessons = listOf(
            // ── LESSON 1 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m1_virtue_eudaimonia",
                eraId = "phil_eth_mod1",
                orderInEra = 1,
                title = "Aristotle, Virtue Ethics & Human Flourishing",
                subtitle = "Nicomachean Ethics, eudaimonia, phronēsis, the Doctrine of the Mean, habit & neo-Aristotelianism",
                region = "Virtue & Character",
                dateLabel = "c. 350 BCE – Present · Aristotle to Hursthouse",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Instead of asking 'Which rule should I obey right now?', what changes if ethics starts by asking 'What kind of human being should I become?'",
                overviewSummary = "Explore Aristotle's Nicomachean Ethics: distinguish eudaimonia (flourishing) from fleeting pleasure, master phronēsis (practical wisdom) and the Doctrine of the Mean, and trace virtue ethics' modern revival.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_vir_1",
                        chapterLabel = "CHAPTER I · EUDAIMONIA, NOT FLEETING MOOD",
                        heading = "Why Ethics Begins with Human Flourishing",
                        dateStamp = "Aristotle · Nicomachean Ethics (c. 350 BCE)",
                        narrative = "Most modern people hear 'happiness' and picture a momentary smile on vacation. Aristotle meant something far deeper by eudaimonia—often translated as 'flourishing' or living a complete, admirable human life. In the Nicomachean Ethics, he argues every craft aims at some good, and the supreme human good is fulfilling our distinctively rational and social nature excellently (aretē) across an entire lifetime. Just as a single swallow does not make a spring, one lucky afternoon does not make a flourishing life; character is forged through daily, deliberate practice.",
                        primarySourceQuote = "For one swallow does not make a summer, nor does one day; and so too one day, or a short time, does not make a man blessed and happy.",
                        primarySourceAuthor = "Aristotle · Nicomachean Ethics, Book I, 1098a18 (c. 350 BCE)",
                        globalContextNote = "Centuries earlier and worlds away, Confucius (Kongzi) similarly anchored ethics in cultivating character—ren (humaneness) and li (disciplined ritual practice)—rather than mechanical legal rulebooks.",
                        proScholarNote = "Aristotle's Function Argument (ergon, NE I.7) defines eudaimonia as 'activity of the soul in accordance with virtue' (energeia kat' aretēn). Unlike pure Stoics, Aristotle held that extreme misfortune (like King Priam's tragedy) can still mar flourishing—external goods matter modestly alongside character.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Aristotle's eudaimonia simply means feeling cheerful, relaxed, and maximizing pleasant emotions every day.",
                            "Eudaimonia is an objective, lifelong activity of living well through courage, generosity, friendship, and practical wisdom—not a fleeting subjective mood."
                        ),
                        plainEnglishTakeaway = "Virtue ethics asks 'Who am I becoming?'—treating a flourishing life (eudaimonia) as an active, lifelong practice of excellence rather than a passing feeling."
                    ),
                    StoryCard(
                        id = "phil_eth_c_vir_2",
                        chapterLabel = "CHAPTER II · THE GOLDEN MEAN & PHRONĒSIS",
                        heading = "Courage, Practical Wisdom & Learning by Doing",
                        dateStamp = "Doctrine of the Mean · Nicomachean Ethics II & VI",
                        narrative = "How do you recognize a moral virtue in messy real life? Aristotle's Doctrine of the Mean places every character excellence between two opposite vices—one of deficiency and one of excess. Courage sits between cowardly flight and reckless bravado; generosity sits between stinginess and wasteful extravagance. Crucially, this 'mean' is NOT a mechanical mathematical midpoint! Knowing how much anger, honesty, or risk fits THIS exact person, moment, and relationship requires phronēsis—practical wisdom—cultivated by acting bravely until virtue becomes second nature, just like learning the harp by playing it.",
                        primarySourceQuote = "Virtue, then, is a state of character concerned with choice, lying in a mean, i.e., the mean relative to us, this being determined by reason, and by that reason by which the man of practical wisdom would determine it.",
                        primarySourceAuthor = "Aristotle · Nicomachean Ethics, Book II, 1106b36 (c. 350 BCE)",
                        globalContextNote = "The Buddhist Middle Way (Madhyamā Pratipad) and Aristotelian Golden Mean both reject extreme self-indulgence and destructive asceticism, emphasizing balanced moral discernment.",
                        proScholarNote = "Aristotle explicitly warns (NE II.6) that not every action admits of a mean: murder, theft, and adultery are intrinsically base—there is no 'right amount' of theft. Phronēsis (practical wisdom) integrates moral perception with sound deliberation across concrete particulars.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Virtue hits the context-sensitive sweet spot between excess and deficiency—guided by practical wisdom (phronēsis) and built through repeated habit."
                    ),
                    StoryCard(
                        id = "phil_eth_c_vir_3",
                        chapterLabel = "CHAPTER III · THE MODERN VIRTUE REVIVAL",
                        heading = "Anscombe, Foot & Hursthouse Challenge Modern Rulebooks",
                        dateStamp = "1958 – Present · Neo-Aristotelian Virtue Ethics",
                        narrative = "For two centuries, European philosophy turned ethics into a battle strictly between Kantian duties and utilitarian math. Then in 1958, Oxford philosopher Elizabeth Anscombe published 'Modern Moral Philosophy,' arguing that bare legalistic 'oughts' had lost their anchor—and urging thinkers to return to Aristotle's rich moral psychology of virtue and flourishing. Philippa Foot, Alasdair MacIntyre, and Rosalind Hursthouse built modern neo-Aristotelian Virtue Ethics around 'v-rules' ('act honestly,' 'don't act cruelly'). Critics still ask: what if honesty and kindness collide? Hursthouse replies that genuine practical wisdom resolves tough dilemmas better than any rigid formula.",
                        globalContextNote = "Today's medical, business, and AI ethics curricula increasingly pair compliance checklists with virtue training—recognizing that clever actors can game any rulebook unless character is formed.",
                        proScholarNote = "Rosalind Hursthouse (On Virtue Ethics, 1999) defines right action agent-centrally: 'An action is right iff it is what a virtuous agent would characteristically do in the circumstances,' while noting 'tragic dilemmas' where even a virtuous agent acts with justified moral remainder (regret).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Modern neo-Aristotelians revived character-centered ethics because real dilemmas demand mature moral judgment—not just mechanical rules or utility formulas."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_vir_1",
                        prompt = "Order these milestones in virtue ethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_vir_o1", "Aristotle writes the Nicomachean Ethics defining eudaimonia and phronēsis", "c. 350 BCE"),
                            ChronologyEventItem("phil_eth_vir_o2", "G. E. M. Anscombe's 'Modern Moral Philosophy' sparks the 20th-century virtue revival", "1958"),
                            ChronologyEventItem("phil_eth_vir_o3", "Rosalind Hursthouse publishes On Virtue Ethics systematizing neo-Aristotelian action guidance", "1999")
                        ),
                        historianExplanation = "Virtue ethics began with Aristotle's Nicomachean Ethics, lay overshadowed by duty and utility for centuries, and roared back after Anscombe (1958) and Hursthouse (1999)."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_vir_2",
                        prompt = "Match each Aristotelian term with its exact ethical meaning.",
                        pairs = listOf(
                            ConceptPair("phil_eth_vir_m1", "Eudaimonia", "Lifelong human flourishing achieved by living rationally and virtuously"),
                            ConceptPair("phil_eth_vir_m2", "Phronēsis", "Practical wisdom—situational moral discernment guiding right choices in concrete contexts"),
                            ConceptPair("phil_eth_vir_m3", "Doctrine of the Mean", "Locating character virtues between opposite vices of deficiency and excess")
                        ),
                        historianExplanation = "Eudaimonia sets the overarching goal, the Doctrine of the Mean maps character traits, and phronēsis calibrates action to real-world circumstances."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_vir_3",
                        prompt = "Someone claims: 'According to Aristotle's Doctrine of the Mean, a virtuous thief steals a moderate amount—neither too little nor too much.' How does Aristotle refute this misunderstanding?",
                        excerpt = "Virtue, then, is a state of character concerned with choice, lying in a mean, i.e., the mean relative to us, this being determined by reason, and by that reason by which the man of practical wisdom would determine it.",
                        options = listOf(
                            "Aristotle agrees because every human action has a mathematically optimal middle percentage",
                            "Aristotle explicitly notes that the mean is context-relative guided by phronēsis—and certain acts like theft, murder, and malice are intrinsically bad with zero virtuous midpoint",
                            "Aristotle rejects theft only when it fails to maximize total societal pleasure",
                            "Aristotle believed virtue is purely innate at birth and cannot be altered by habit"
                        ),
                        correctIndex = 1,
                        historianExplanation = "In Nicomachean Ethics II.6, Aristotle explicitly distinguishes actions admitting of a contextual mean (like fear/confidence or giving) from intrinsically vicious acts like theft or murder, which admit of no mean.",
                        distractorNudges = mapOf(
                            0 to "Aristotle rejects mechanical arithmetic midpoints—what is moderate for a champion athlete differs from a beginner, and some acts have no mean at all.",
                            2 to "Maximizing aggregate pleasure is Bentham's utilitarianism, not Aristotle's virtue framework.",
                            3 to "Aristotle stressed that moral virtues are acquired through habituation and deliberate practice, not innate destiny."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Nicomachean Ethics", "Aristotle (c. 350 BCE, trans. Terence Irwin)", "Foundational treatise defining eudaimonia, phronēsis, habituation, and the Doctrine of the Mean."),
                    HistorianSource("Modern Moral Philosophy", "G. E. M. Anscombe (Philosophy, 1958)", "Landmark essay reigniting virtue ethics in contemporary analytic philosophy."),
                    HistorianSource("On Virtue Ethics", "Rosalind Hursthouse (1999)", "Classic neo-Aristotelian defense showing how virtues provide concrete guidance in moral dilemmas.")
                )
            ),

            // ── LESSON 2 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m1_kant_deontology",
                eraId = "phil_eth_mod1",
                orderInEra = 2,
                title = "Immanuel Kant: Duty, Autonomy & The Categorical Imperative",
                subtitle = "Good will, categorical vs. hypothetical imperatives, Universal Law, Humanity formula & W. D. Ross",
                region = "Duty & Contractualism",
                dateLabel = "1785 – 1930 · Kant & W. D. Ross",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If lying to a friend would make everyone happier today, why did Immanuel Kant insist it is still fundamentally wrong?",
                overviewSummary = "Master Kantian deontology: distinguish duty from inclination, apply the Universal Law and Humanity-as-an-End Categorical Imperatives, and see how W. D. Ross's prima facie duties soften rigid absolutism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_kan_1",
                        chapterLabel = "CHAPTER I · GOOD WILL & DUTY",
                        heading = "Why Motives Matter More Than Lucky Outcomes",
                        dateStamp = "Immanuel Kant · Groundwork (1785)",
                        narrative = "Picture two shopkeepers who never overcharge children. The first stays honest purely because cheating would hurt repeat business; the second stays honest because exploiting a trusting child is intrinsically wrong. Both produce the exact same good result—yet Immanuel Kant insists only the second acts with genuine moral worth! Intelligence, wealth, and courage can all serve evil in the wrong hands; only a 'good will'—acting out of respect for moral duty rather than selfish inclination or fear—is good without qualification. True moral freedom (autonomy) means governing yourself by rational law rather than impulse.",
                        primarySourceQuote = "It is impossible to think of anything at all in the world, or indeed even beyond it, that could be considered good without limitation except a good will.",
                        primarySourceAuthor = "Immanuel Kant · Groundwork of the Metaphysics of Morals, 4:393 (1785)",
                        globalContextNote = "Kant's insistence on doing duty for duty's sake—detached from anxious craving for personal reward—strikingly echoes the Bhagavad Gītā's niṣkāma karma (action rooted in duty without selfish attachment to fruits).",
                        proScholarNote = "Kant contrasts 'hypothetical imperatives' (conditional means-end rules: 'If you want good grades, study') with the 'Categorical Imperative' (unconditional moral commands binding every rational agent regardless of personal desires).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Kant claimed that if you feel happy or warm while helping a friend, your action automatically loses all moral worth.",
                            "Kant's point is about the determining motive: acting merely from fickle mood lacks reliable moral anchor, whereas acting from principled duty—even joyfully—has full moral worth."
                        ),
                        plainEnglishTakeaway = "Kantian deontology bases morality on principled duty and rational autonomy—not on selfish calculations, shifting moods, or lucky outcomes."
                    ),
                    StoryCard(
                        id = "phil_eth_c_kan_2",
                        chapterLabel = "CHAPTER II · THE CATEGORICAL IMPERATIVE",
                        heading = "Universal Law & Never Treating Humans as Mere Tools",
                        dateStamp = "Universalizability & Human Dignity · 1785",
                        narrative = "How do you test whether an action is your duty? Kant offers two famous tests of his Categorical Imperative. First, the Formula of Universal Law: ask, 'What if EVERYONE acted on my rule (maxim)?' If you make a fake promise to borrow money, universalizing fake promises destroys the very institution of promising—making your own lie logically self-defeating! Second, the Formula of Humanity: never treat any person—including yourself—MERELY as a tool or stepping-stone, but always as an end with intrinsic dignity. Buying coffee uses a barista's service WITH their free consent; deceiving or coercing them steals their rational agency.",
                        primarySourceQuote = "So act that you use humanity, whether in your own person or in the person of any other, always at the same time as an end, never merely as a means.",
                        primarySourceAuthor = "Immanuel Kant · Groundwork of the Metaphysics of Morals, 4:429 (1785)",
                        globalContextNote = "Kant's Formula of Humanity became the philosophical bedrock of the 1948 Universal Declaration of Human Rights, medical informed-consent ethics, and bans on non-consensual human experimentation.",
                        proScholarNote = "Kant distinguishes two universalizability failures: 'contradiction in conception' (making a universalized maxim logically incoherent, like false promising → perfect duty) versus 'contradiction in the will' (refusing to help anyone in need, which a rational agent cannot consistently will → imperfect duty).",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Before acting, run Kant's twin tests: could your rule survive if everyone followed it, and does it respect every person's dignity and consent?"
                    ),
                    StoryCard(
                        id = "phil_eth_c_kan_3",
                        chapterLabel = "CHAPTER III · THE MURDERER AT THE DOOR & W. D. ROSS",
                        heading = "When Duties Collide: From Rigid Absolutism to Prima Facie Duties",
                        dateStamp = "Kant (1797) & W. D. Ross · The Right and the Good (1930)",
                        narrative = "Kant's toughest stress-test came in 1797: imagine an axe-wielding murderer knocks on your door asking if your innocent friend is hiding inside. Shockingly, Kant argued you still may NOT lie! Almost every critic—even sympathetic Kantians—balked at such rigid absolutism. In 1930, Scottish philosopher W. D. Ross offered an elegant rescue: plural 'prima facie' (at-first-glance) duties—fidelity (promise-keeping), non-maleficence (do no harm), beneficence, gratitude, justice, reparation, and self-improvement. Each duty binds seriously, yet when protecting an innocent life collides with telling the truth, the weightier duty overrides—keeping deontology both principled and humane.",
                        globalContextNote = "Modern constitutional law mirrors Ross's insight: rights like free speech and privacy are weighty prima facie protections that courts carefully balance rather than treating every single duty as blind absolutism.",
                        proScholarNote = "In The Right and the Good (1930), Ross distinguishes a 'prima facie duty' (a genuine moral reason that holds ceteris paribus) from one's 'duty proper' (all-things-considered obligation after weighing competing duties in a concrete situation).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "W. D. Ross upgraded Kantian duty ethics by recognizing multiple weighty prima facie duties that must be thoughtfully weighed whenever real obligations collide."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_kan_1",
                        prompt = "Order these milestones in deontological ethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_kan_o1", "Immanuel Kant publishes Groundwork of the Metaphysics of Morals", "1785"),
                            ChronologyEventItem("phil_eth_kan_o2", "Kant writes 'On a Supposed Right to Lie' addressing the murderer-at-the-door objection", "1797"),
                            ChronologyEventItem("phil_eth_kan_o3", "W. D. Ross introduces plural prima facie duties in The Right and the Good", "1930")
                        ),
                        historianExplanation = "Kant laid down the Categorical Imperative in 1785, pushed strict absolutism in 1797, and W. D. Ross introduced flexible prima facie duties in 1930."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_kan_2",
                        prompt = "Match each deontological concept with its exact definition.",
                        pairs = listOf(
                            ConceptPair("phil_eth_kan_m1", "Hypothetical Imperative", "A conditional rule ('do X if you want Y') binding only if you hold that personal goal"),
                            ConceptPair("phil_eth_kan_m2", "Formula of Humanity", "Never treat rational persons merely as tools, but always with respect for their dignity and consent"),
                            ConceptPair("phil_eth_kan_m3", "Prima Facie Duty", "A weighty moral obligation (like fidelity or non-harm) binding unless overridden by a stronger duty")
                        ),
                        historianExplanation = "Separating hypothetical desires from categorical respect—and balancing colliding obligations via Ross—is the core toolkit of modern deontology."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_kan_3",
                        prompt = "Does hiring a plumber or buying bread from a baker violate Kant's Formula of Humanity because you are 'using' them to achieve your goal?",
                        excerpt = "So act that you use humanity, whether in your own person or in the person of any other, always at the same time as an end, never merely as a means.",
                        options = listOf(
                            "Yes—Kant forbade all commercial trade and paid employment as immoral exploitation",
                            "No—Kant forbids treating someone MERELY as a means; transparent, consensual, fairly paid cooperation respects their rational agency as an end at the same time",
                            "No—because Kant held that morality only applies to family members, never strangers",
                            "Yes—unless both parties act out of pure emotional affection rather than fair agreement"
                        ),
                        correctIndex = 1,
                        historianExplanation = "The word 'merely' does the crucial philosophical work: mutual consensual exchange respects the other person's autonomous choice, whereas fraud, theft, or coercion treats them purely as an instrument.",
                        distractorNudges = mapOf(
                            0 to "Kant explicitly distinguished legitimate consensual cooperation from treating people MERELY as tools.",
                            2 to "Kant's Categorical Imperative binds universally toward all rational beings—strangers and intimates alike.",
                            3 to "Kant grounded respect in rational consent and dignity, not sentimental affection."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Groundwork of the Metaphysics of Morals", "Immanuel Kant (1785, trans. Mary Gregor)", "Introduces good will, autonomy, and the formulations of the Categorical Imperative."),
                    HistorianSource("The Right and the Good", "W. D. Ross (1930)", "Reforms deontology through seven pluralistic prima facie duties."),
                    HistorianSource("Creating the Kingdom of Ends", "Christine M. Korsgaard (1996)", "Influential contemporary defense of Kantian humanity, autonomy, and practical reason.")
                )
            ),

            // ── LESSON 3 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m1_utilitarianism",
                eraId = "phil_eth_mod1",
                orderInEra = 3,
                title = "Bentham, Mill & The Calculus of Consequences",
                subtitle = "Hedonic calculus, higher vs. lower pleasures, act vs. rule utilitarianism, Trolley & Experience Machine",
                region = "Consequentialism & Care",
                dateLabel = "1789 – 1974 · Bentham, Mill, Foot & Nozick",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If a single life could save five—or a virtual machine could give you lifelong bliss—is maximizing total happiness all that morality requires?",
                overviewSummary = "Trace utilitarianism from Jeremy Bentham's hedonic calculus and J. S. Mill's qualitative pleasures to Act vs. Rule consequentialism, the Trolley Problem, and Robert Nozick's Experience Machine.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_uti_1",
                        chapterLabel = "CHAPTER I · BENTHAM'S RADICAL EQUALITY",
                        heading = "The Greatest Happiness for the Greatest Number",
                        dateStamp = "Jeremy Bentham (1789) & J. S. Mill (1861)",
                        narrative = "In 1789, English legal reformer Jeremy Bentham proposed a bold, democratic rule to sweep away aristocratic privilege: an action is right strictly to the extent that it maximizes net pleasure and minimizes suffering—counting EVERY sentient being's joy and pain equally ('each to count for one, and none for more than one'). Bentham even sketched a 'hedonic calculus' measuring intensity, duration, and reach. Yet critics sneered it was a 'doctrine worthy only of swine.' Bentham's godson, John Stuart Mill, rescued utilitarianism in 1861 by ranking QUALITATIVE 'higher pleasures' (friendship, art, inquiry) above bare bodily sensation.",
                        primarySourceQuote = "It is better to be a human being dissatisfied than a pig satisfied; better to be Socrates dissatisfied than a fool satisfied.",
                        primarySourceAuthor = "John Stuart Mill · Utilitarianism, Chapter II (1861)",
                        globalContextNote = "Over two thousand years earlier in Warring States China, Mozi's Mohist school championed impartial consequentialism (jian ai—universal concern), judging customs strictly by whether they benefited the people.",
                        proScholarNote = "Bentham's radical insistence that the question for animals is 'Can they suffer?' (Introduction to the Principles of Morals and Legislation, 1789) laid the direct foundation for modern animal-welfare ethics and Peter Singer's preference utilitarianism.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Utilitarianism is selfish hedonism telling you to maximize your own personal pleasure at everyone else's expense.",
                            "Classical utilitarianism is radically IMPARTIAL—requiring you to weigh a stranger's pain just as heavily as your own or your family's."
                        ),
                        plainEnglishTakeaway = "Utilitarianism judges actions purely by impartial consequences—upgraded by J. S. Mill to value deeper human flourishing over cheap sensation."
                    ),
                    StoryCard(
                        id = "phil_eth_c_uti_2",
                        chapterLabel = "CHAPTER II · TROLLEYS, RIGHTS & RULE UTILITARIANISM",
                        heading = "Why Outcomes Collide with Individual Rights",
                        dateStamp = "Philippa Foot (1967) & Judith Jarvis Thomson (1976)",
                        narrative = "Pure 'Act Utilitarianism' evaluates every single choice case-by-case—which sparks unsettling dilemmas. Imagine a runaway trolley racing toward five workers: most people feel pulling a switch to divert it onto one worker is tragic yet permissible (Philippa Foot, 1967). Now change the scene (Judith Jarvis Thomson): would you harvest a healthy visitor's organs to save five dying hospital patients? Almost everyone shouts NO! To protect basic rights against horrifying short-term tradeoffs, 'Rule Utilitarianism' shifts the target: follow general rules (like 'never murder innocents') whose universal adoption maximizes long-term well-being and social trust.",
                        primarySourceQuote = "Nature has placed mankind under the governance of two sovereign masters, pain and pleasure. It is for them alone to point out what we ought to do.",
                        primarySourceAuthor = "Jeremy Bentham · An Introduction to the Principles of Morals and Legislation, Ch. I (1789)",
                        globalContextNote = "Modern triage medicine, cost-benefit public health policy, and autonomous-vehicle safety engineering directly inherit the tension between aggregate utilitarian welfare and inviolable individual rights.",
                        proScholarNote = "Critics like J. J. C. Smart charged that Rule Utilitarianism either collapses back into Act Utilitarianism (whenever breaking a rule yields better outcomes here) or becomes irrational 'rule worship'—sparking Brad Hooker's modern rule-consequentialist defense.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Trolley and transplant dilemmas expose pure Act Utilitarianism's rights problem—pushing many consequentialists toward Rule Utilitarianism's protective norms."
                    ),
                    StoryCard(
                        id = "phil_eth_c_uti_3",
                        chapterLabel = "CHAPTER III · THE EXPERIENCE MACHINE & DEMANDINGNESS",
                        heading = "Do We Care About Reality—or Only Pleasant Brain Signals?",
                        dateStamp = "Robert Nozick (1974) & Bernard Williams (1973)",
                        narrative = "Suppose neuroscientists offer to plug you permanently into Robert Nozick's 'Experience Machine' (1974): floating in a tank, your brain will experience a thrilling lifetime of writing great novels, deep friendships, and pure bliss—all 100% simulated. Would you plug in? Most people hesitate! Nozick concluded that humans care about ACTUALLY doing real things, BEING a certain kind of person, and contacting real reality—refuting pure mental-state hedonism. Meanwhile, the 'Demandingness Objection' warns that strict utilitarianism turns buying a movie ticket instead of donating to famine relief into a moral crime—erasing personal projects and integrity.",
                        globalContextNote = "Nozick's 1974 Experience Machine resonates sharply in the 2020s era of VR worlds, algorithmic dopamine feeds, and AI companions—asking whether simulated fulfillment equals a genuine life.",
                        proScholarNote = "To survive Nozick's Experience Machine, contemporary consequentialists pivoted from Benthamite hedonism to 'Preference/Desire-Satisfaction Utilitarianism' (R. M. Hare, Peter Singer) or 'Objective List' well-being theories valuing genuine achievement, knowledge, and authentic relationships.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Nozick's Experience Machine proves real contact with life matters beyond pleasant feelings, while the Demandingness Objection challenges whether morality leaves room for personal love and projects."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_uti_1",
                        prompt = "Order these milestones in utilitarianism and its famous critiques chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_uti_o1", "Jeremy Bentham introduces the hedonic calculus in Principles of Morals and Legislation", "1789"),
                            ChronologyEventItem("phil_eth_uti_o2", "John Stuart Mill distinguishes higher and lower pleasures in Utilitarianism", "1861"),
                            ChronologyEventItem("phil_eth_uti_o3", "Robert Nozick challenges hedonism with the Experience Machine in Anarchy, State, and Utopia", "1974")
                        ),
                        historianExplanation = "Utilitarianism evolved from Bentham's quantitative pleasure calculus and Mill's qualitative refinement to 20th-century challenges like Foot's Trolley and Nozick's Experience Machine."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_uti_2",
                        prompt = "Match each consequentialist concept or thought experiment with its exact role.",
                        pairs = listOf(
                            ConceptPair("phil_eth_uti_m1", "Rule Utilitarianism", "Evaluates actions by whether they follow general moral rules whose adoption maximizes long-term welfare"),
                            ConceptPair("phil_eth_uti_m2", "Experience Machine", "Nozick's thought experiment showing humans value real agency and truth beyond simulated pleasure"),
                            ConceptPair("phil_eth_uti_m3", "Demandingness Objection", "Critique that strict impartial maximization leaves zero moral space for ordinary personal projects or rest")
                        ),
                        historianExplanation = "Rule Utilitarianism addresses rights conflicts, the Experience Machine challenges pure hedonism, and Demandingness tests impartial obligation's limits."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_uti_3",
                        prompt = "Why did John Stuart Mill argue 'it is better to be Socrates dissatisfied than a fool satisfied'?",
                        excerpt = "It is better to be a human being dissatisfied than a pig satisfied; better to be Socrates dissatisfied than a fool satisfied.",
                        options = listOf(
                            "Because Mill abandoned utilitarianism completely and adopted Kant's Categorical Imperative",
                            "Because Mill argued pleasures differ in QUALITY as well as quantity—and competent judges who have experienced both consistently prefer intellectual and moral faculties over bare sensory comfort",
                            "Because Mill believed physical pain is morally superior to happiness",
                            "Because Mill thought only Greek philosophers deserve equal consideration in the hedonic calculus"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Mill defended utilitarianism against the 'swine objection' by insisting that higher intellectual, artistic, and civic pleasures carry superior qualitative worth verified by 'competent judges.'",
                        distractorNudges = mapOf(
                            0 to "Mill remained a committed utilitarian—he refined Bentham's theory of value rather than switching to Kantian deontology.",
                            2 to "Mill still valued happiness as the ultimate end; he argued rich human capacities outweigh simple contentment.",
                            3 to "Mill championed universal suffrage and women's equality; 'Socrates' simply illustrates cultivated human faculties."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("An Introduction to the Principles of Morals and Legislation", "Jeremy Bentham (1789)", "Formulates classical quantitative utilitarianism, impartial equality, and the hedonic calculus."),
                    HistorianSource("Utilitarianism", "John Stuart Mill (1861)", "Refines utilitarianism with higher vs. lower pleasures and a deep account of justice."),
                    HistorianSource("Anarchy, State, and Utopia & Killing, Letting Die, and the Trolley Problem", "Robert Nozick (1974) & Judith Jarvis Thomson (1976)", "Define two of the sharpest modern thought experiments testing consequentialism.")
                )
            ),

            // ── LESSON 4 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m1_contractualism_care",
                eraId = "phil_eth_mod1",
                orderInEra = 4,
                title = "Contractualism & The Ethics of Care",
                subtitle = "T. M. Scanlon's reasonable rejection, Rawls's Veil of Ignorance, and Carol Gilligan & Nel Noddings's Ethics of Care",
                region = "Consequentialism & Care",
                dateLabel = "1971 – 1998 · Rawls, Gilligan, Noddings & Scanlon",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Is morality best pictured as a fair contract among independent equals—or as caring responsively for vulnerable people who depend on us?",
                overviewSummary = "Compare two transformative modern ethical frameworks: T. M. Scanlon and John Rawls's impartial contractualism against Carol Gilligan and Nel Noddings's relational Ethics of Care.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_car_1",
                        chapterLabel = "CHAPTER I · WHAT WE OWE TO EACH OTHER",
                        heading = "Scanlon's Contractualism & Rawls's Fair Agreement",
                        dateStamp = "John Rawls (1971) & T. M. Scanlon (1998)",
                        narrative = "Suppose you want a moral compass that guards every individual against utilitarian sacrifice WITHOUT Kant's rigid metaphysics. Enter modern Contractualism! In 1971, John Rawls used the Veil of Ignorance to test fair social institutions. Then in 1998, Harvard philosopher T. M. Scanlon extended that spirit to everyday personal morality in What We Owe to Each Other: an act is wrong if it violates principles that NO ONE could reasonably reject as a basis for informed, unforced agreement. Because Scanlon evaluates complaints ONE PERSON AT A TIME rather than summing aggregate pleasure, one person's severe injury cannot be casually traded away for minor amusement to millions.",
                        primarySourceQuote = "An act is wrong if its performance under the circumstances would be disallowed by any set of principles for the general regulation of behavior that no one could reasonably reject.",
                        primarySourceAuthor = "T. M. Scanlon · What We Owe to Each Other, Chapter 4 (1998)",
                        globalContextNote = "Scanlon's 'reasonable rejectability' test clarifies everyday ethics—from workplace fairness to medical triage—by asking whether you could honestly justify your rule face-to-face to the person bearing its heaviest burden.",
                        proScholarNote = "Note the sharp distinction between Hobbesian 'Contractarianism' (David Gauthier: morality as self-interested bargaining among mutually advantageous equals) and Kantian 'Contractualism' (Rawls, Scanlon: morality rooted in mutual respect and justifiable reciprocity among moral equals).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Scanlon's contractualism grounds right and wrong in mutual justification: act only on principles you could fairly defend to anyone affected without reasonable objection."
                    ),
                    StoryCard(
                        id = "phil_eth_c_car_2",
                        chapterLabel = "CHAPTER II · IN A DIFFERENT VOICE",
                        heading = "Carol Gilligan & The Ethics of Care",
                        dateStamp = "Carol Gilligan (1982) & Nel Noddings (1984)",
                        narrative = "Look closely at Kant, Bentham, and even Rawls: they all picture moral agents as detached, independent adults applying cool, impartial equations to strangers. In 1982, psychologist Carol Gilligan shook moral philosophy with In a Different Voice. Studying how people actually resolve tough dilemmas, she challenged Lawrence Kohlberg's ladder of moral maturity—which downgraded relational concern as 'less mature' than abstract rights. Together with Nel Noddings and Joan Tronto, Gilligan pioneered the 'Ethics of Care': real human beings are born helpless, grow sick, age, and survive through webs of vulnerability. Morality isn't only impartial justice—it is attentive, empathetic responsiveness to concrete relationships.",
                        primarySourceQuote = "The ideal of care is thus an activity of relationship, of seeing and responding to need, taking care of the world by sustaining the web of connection so that no one is left alone.",
                        primarySourceAuthor = "Carol Gilligan · In a Different Voice (1982)",
                        globalContextNote = "The Ethics of Care resonates powerfully with African Ubuntu ('I am because we are') and Confucian relational ethics (xiao and ren), which likewise view human identity as woven through mutual dependency.",
                        proScholarNote = "Joan Tronto (Moral Boundaries, 1993) expanded care ethics beyond private family life into political philosophy, analyzing four public phases of care—caring about (attentiveness), taking care of (responsibility), care-giving (competence), and care-receiving (responsiveness).",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "The Ethics of Care is simply sentimental emotion that ignores fairness and says only women care about relationships.",
                            "Care ethics is a rigorous universal moral framework for ALL people—arguing that every human life begins and ends in dependency, so relational vulnerability must stand alongside impartial justice."
                        ),
                        plainEnglishTakeaway = "The Ethics of Care corrects detached moral theory by placing human vulnerability, attentiveness, and concrete relational responsibility at the heart of ethics."
                    ),
                    StoryCard(
                        id = "phil_eth_c_car_3",
                        chapterLabel = "CHAPTER III · JUSTICE & CARE TOGETHER",
                        heading = "Balancing Impartial Fairness with Partial Love",
                        dateStamp = "Virginia Held & Contemporary Pluralism",
                        narrative = "Wait—what happens if Ethics of Care is pushed too far on its own? Pure partiality toward 'my family and inner circle' can easily slide into nepotism, tribal favoritism, or caregiver burnout! Conversely, pure impartial justice without care feels cold and blind to concrete suffering—like Bernard Williams's famous warning that a husband who stops to calculate impartial moral rules before rescuing his drowning wife has 'one thought too many.' Contemporary ethicists like Virginia Held argue justice and care are not enemies: impartial contractualist rights set the protective floor against favoritism, while attentive care brings human warmth and responsiveness inside that floor.",
                        globalContextNote = "Healthcare systems worldwide blend both frameworks daily: impartial organ-transplant waitlists enforce justice, while bedside palliative care embodies attentive relational compassion.",
                        proScholarNote = "Virginia Held (The Ethics of Care: Personal, Political, and Global, 2006) shows that care is the deeper foundational stratum—no child ever survives to become an autonomous Rawlsian or Kantian contractor without years of non-contractual care.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Justice without care turns cold and blind to vulnerability; care without justice risks favoritism—mature ethics weaves both together."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_car_1",
                        prompt = "Order these landmark works in contractualism and care ethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_car_o1", "John Rawls publishes A Theory of Justice introducing the Veil of Ignorance", "1971"),
                            ChronologyEventItem("phil_eth_car_o2", "Carol Gilligan publishes In a Different Voice pioneering the Ethics of Care", "1982"),
                            ChronologyEventItem("phil_eth_car_o3", "T. M. Scanlon publishes What We Owe to Each Other defining reasonable rejectability", "1998")
                        ),
                        historianExplanation = "Rawls revived social-contract ethics in 1971, Gilligan challenged detached impartiality in 1982, and Scanlon formalized interpersonal contractualism in 1998."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_car_2",
                        prompt = "Match each framework or thinker with its defining moral criterion.",
                        pairs = listOf(
                            ConceptPair("phil_eth_car_m1", "Scanlon's Contractualism", "Right acts conform to principles that no affected person could reasonably reject"),
                            ConceptPair("phil_eth_car_m2", "Ethics of Care", "Centers morality on attentiveness, responsiveness, and sustaining concrete webs of vulnerable relationships"),
                            ConceptPair("phil_eth_car_m3", "Contractarianism (Hobbesian)", "Treats moral rules strictly as a mutually advantageous bargain among self-interested agents")
                        ),
                        historianExplanation = "Separating respectful contractualism, self-interested contractarianism, and relational care clarifies how modern ethics balances fairness with human vulnerability."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_car_3",
                        prompt = "Imagine a stadium broadcast breaks down: turning it back on brings mild joy to 10 million viewers, yet requires leaving one trapped technician in excruciating electrical pain for an hour. How does T. M. Scanlon's contractualism answer this compared to simple utilitarian aggregation?",
                        excerpt = "An act is wrong if its performance under the circumstances would be disallowed by any set of principles for the general regulation of behavior that no one could reasonably reject.",
                        options = listOf(
                            "Scanlon agrees the 10 million mild joys outweigh the technician's agony and the broadcast must stay on",
                            "Scanlon's individual-complaint structure forbids trading one person's severe agony for millions of trivial pleasures, because the technician can reasonably reject any principle permitting such sacrifice",
                            "Scanlon argues no principles exist because every moral rule is purely subjective emotion",
                            "Scanlon says the technician has zero standing unless he signed a notarized employment contract"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Scanlon's 'Transmitter Room' case specifically refutes crude utilitarian aggregation: comparing individual burdens pairwise, the trapped technician's severe agony outweighs any single viewer's trivial disappointment.",
                        distractorNudges = mapOf(
                            0 to "Summing tiny pleasures across millions to override one person's agony is the exact utilitarian aggregation Scanlon rejects.",
                            2 to "Scanlon is a cognitivist defender of rational moral justification, not an emotivist.",
                            3 to "Contractualism tests hypothetical reasonable justification among moral equals, not literal paper contracts."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("What We Owe to Each Other", "T. M. Scanlon (1998)", "Classic formulation of contemporary moral contractualism and the Transmitter Room case."),
                    HistorianSource("In a Different Voice: Psychological Theory and Women's Development", "Carol Gilligan (1982)", "Foundational text launching the Ethics of Care against purely detached justice ladders."),
                    HistorianSource("The Ethics of Care: Personal, Political, and Global", "Virginia Held (2006)", "Integrates relational care ethics with justice across personal and public spheres.")
                )
            )
        )
    )

    val module2 = HistoricalEra(
        id = "phil_eth_mod2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Metaethics & Moral Psychology",
        subtitle = "Are Moral Truths Real, Constructed, or Felt?",
        dateRange = "c. 399 BCE – Present",
        bannerResId = null,
        artifactName = "Plato's Euthyphro, Hume's Fork & Moral Luck",
        artifactOrigin = "Athens, Edinburgh, Cambridge & Oxford · c. 399 BCE – Present",
        artifactDescription = "Step behind normative rules to ask what morality itself IS: Euthyphro, Hume's Is–Ought gap, G. E. Moore, Realism vs. Error Theory, Relativism vs. Value Pluralism, and Moral Luck.",
        lessons = listOf(
            // ── LESSON 5 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m2_euthyphro_is_ought",
                eraId = "phil_eth_mod2",
                orderInEra = 1,
                title = "Euthyphro, Hume's Guillotine & The Open Question",
                subtitle = "Plato's Euthyphro Dilemma, David Hume's Is–Ought Gap, and G. E. Moore's Open Question Argument",
                region = "Moral Reality & Language",
                dateLabel = "c. 399 BCE – 1903 · Plato, Hume & G. E. Moore",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Can you ever prove what humans OUGHT to do simply by listing scientific facts about how nature IS—or by pointing to a command from authority?",
                overviewSummary = "Enter metaethics through its three greatest foundational puzzles: Plato's Euthyphro Dilemma, David Hume's Is–Ought Guillotine, and G. E. Moore's Naturalistic Fallacy and Open Question Argument.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_eut_1",
                        chapterLabel = "CHAPTER I · THE EUTHYPHRO DILEMMA",
                        heading = "Is Something Good Because It Is Commanded—or Commanded Because It Is Good?",
                        dateStamp = "Plato · Euthyphro (c. 399 BCE)",
                        narrative = "Outside an Athenian courthouse, Socrates stops a confident priest named Euthyphro and asks a question that has echoed for 2,400 years: 'Is the pious loved by the gods BECAUSE it is pious, or is it pious simply BECAUSE the gods love it?' Notice the razor-sharp trap! If cruelty is wrong ONLY because a deity or king forbids it, then morality becomes arbitrary whim—tomorrow a new decree could make torture 'good.' Yet if a deity forbids cruelty BECAUSE cruelty is already intrinsically wrong, then moral standards stand independently of bare command! Whether applied to religion, majority votes, or state law, raw power never creates moral rightness by itself.",
                        primarySourceQuote = "Is the pious being loved by the gods because it is pious, or is it pious because it is being loved by the gods?",
                        primarySourceAuthor = "Plato · Euthyphro, 10a (c. 399 BCE)",
                        globalContextNote = "Medieval Islamic theology fiercely debated the exact same Euthyphro fault line—Mu'tazilite rationalists holding that justice is objectively knowable by reason versus Ash'arite voluntarists grounding rightness in divine will.",
                        proScholarNote = "Modern philosophers of religion (such as Robert Merrihew Adams) propose a 'third horn' grounding goodness in God's unchanging loving nature rather than arbitrary fiat—yet the secular lesson remains: neither divine power, legal statutes, nor popular opinion can turn injustice into goodness simply by decree.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Plato's Euthyphro Dilemma was written to prove atheism and argue that moral standards don't exist.",
                            "Socrates wasn't attacking morality—he was proving that genuine moral goodness rests on rational, non-arbitrary standards rather than sheer authority or whim."
                        ),
                        plainEnglishTakeaway = "The Euthyphro Dilemma proves that bare authority—whether divine, legal, or majoritarian—cannot make something good merely by commanding it."
                    ),
                    StoryCard(
                        id = "phil_eth_c_eut_2",
                        chapterLabel = "CHAPTER II · HUME'S IS–OUGHT GUILLOTINE",
                        heading = "Why Facts Alone Never Deduce a Moral 'Ought'",
                        dateStamp = "David Hume · Treatise of Human Nature (1739)",
                        narrative = "How often have you heard someone argue: 'Humans evolved to compete aggressively, therefore aggressive selfishness is right'—or 'This custom is ancient, so we ought to keep it'? In 1739, Scottish philosopher David Hume sliced straight through that leap with what scholars call 'Hume's Guillotine.' You can stack ten thousand descriptive 'IS' premises about biology, history, or economics—and deductively derive ZERO normative 'OUGHT' conclusions unless you sneak in a hidden value premise! Science tells us what happens if we burn coal or cut taxes; ethics supplies the evaluative bridge explaining what we ought to value and protect.",
                        primarySourceQuote = "In every system of morality, which I have hitherto met with, I have always remark'd, that the author proceeds for some time in the ordinary way of reasoning... when of a sudden I am surpriz'd to find, that instead of the usual copulations of propositions, is, and is not, I meet with no proposition that is not connected with an ought, or an ought not.",
                        primarySourceAuthor = "David Hume · A Treatise of Human Nature, Book III, Part I, Sec. 1 (1739)",
                        globalContextNote = "Hume's Is–Ought gap dismantles Social Darwinism and 'appeal to nature' fallacies instantly: evolutionary biology explains how traits arose, never which traits deserve moral endorsement.",
                        proScholarNote = "Hume's Law is strictly a deductive boundary ('no ought from bare is'). Moral naturalists (like Philippa Foot's 'Natural Goodness') and John Searle ('institutional facts' like promising) argue that once thick functional or social concepts enter, fact and value interweave—yet bare physics alone still never entails an ought.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Hume's Is–Ought gap warns that descriptive facts about nature or history never automatically prove what we morally ought to do—you must make your value premise explicit."
                    ),
                    StoryCard(
                        id = "phil_eth_c_eut_3",
                        chapterLabel = "CHAPTER III · G. E. MOORE'S OPEN QUESTION ARGUMENT",
                        heading = "Why 'Good' Refuses to Shrink into Any Single Physical Label",
                        dateStamp = "G. E. Moore · Principia Ethica (1903)",
                        narrative = "In 1903, Cambridge philosopher G. E. Moore launched modern analytic metaethics by accusing utilitarians and evolutionary ethicists of the 'Naturalistic Fallacy': trying to define 'good' identically as some natural property like 'pleasure' or 'evolutionary survival.' Test any definition with Moore's famous 'Open Question Argument.' Asking 'Is a bachelor unmarried?' is CLOSED—anyone who understands English knows the answer is trivially yes. Now ask: 'This action produces pleasure—but is it GOOD?' That question feels genuinely OPEN and meaningful! Therefore, Moore argued, 'good' cannot be a simple synonym for 'pleasure' or any physical fact—it is a unique, non-natural property.",
                        globalContextNote = "Moore's Open Question Argument still shapes modern AI alignment: defining 'aligned' purely as 'maximizes user clicks' immediately fails—you can always meaningfully ask, 'It maximized clicks, yes, but is that GOOD?'",
                        proScholarNote = "Later semantic externalists (Hilary Putnam, Richard Boyd's Cornell Realism) countered Moore using 'water = H₂O': two terms can refer to the same real property a posteriori even when the identity question feels conceptually 'open' before scientific investigation.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "G. E. Moore's Open Question Argument exposes why 'good' resists quick reduction to pleasure, evolution, or metrics—keeping moral reflection genuinely open to critique."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_eut_1",
                        prompt = "Order these foundational metaethical challenges chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_eut_o1", "Plato's Euthyphro challenges grounding goodness purely in divine command", "c. 399 BCE"),
                            ChronologyEventItem("phil_eth_eut_o2", "David Hume exposes the logical leap from 'is' statements to 'ought' claims", "1739"),
                            ChronologyEventItem("phil_eth_eut_o3", "G. E. Moore publishes Principia Ethica with the Open Question Argument", "1903")
                        ),
                        historianExplanation = "Metaethics' three classic puzzles span twenty-three centuries: Plato's Euthyphro, Hume's Treatise, and Moore's Principia Ethica."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_eut_2",
                        prompt = "Match each metaethical puzzle with the exact error it exposes.",
                        pairs = listOf(
                            ConceptPair("phil_eth_eut_m1", "Euthyphro Dilemma", "Exposes why grounding morality solely in arbitrary authority makes goodness capricious"),
                            ConceptPair("phil_eth_eut_m2", "Is–Ought Gap", "Exposes the invalid deductive jump from purely descriptive empirical facts to moral obligations"),
                            ConceptPair("phil_eth_eut_m3", "Open Question Argument", "Tests whether defining 'good' as a natural property like pleasure leaves 'is it really good?' still meaningfully open")
                        ),
                        historianExplanation = "Together, Euthyphro, Hume's Guillotine, and Moore's Open Question protect ethics from raw authoritarianism, crude scientism, and metric reduction."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_eut_3",
                        prompt = "An AI designer argues: 'Our dataset shows 82% of users click sensational outrage headlines; therefore our recommender algorithm OUGHT to boost outrage.' Which metaethical barrier does this argument smash straight into?",
                        excerpt = "Instead of the usual copulations of propositions, is, and is not, I meet with no proposition that is not connected with an ought, or an ought not.",
                        options = listOf(
                            "Aristotle's Doctrine of the Mean, because 82% is not exactly 50%",
                            "Hume's Is–Ought Gap (and Moore's Open Question): observing what users currently click is a descriptive fact that never deductively proves what an algorithm morally ought to promote",
                            "Kant's Formula of Universal Law, because computers cannot read German",
                            "Scanlon's contractualism, because clicks are illegal"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Moving directly from 'users DO click outrage' ('is') to 'we OUGHT to amplify outrage' ('ought') commits Hume's classic Is–Ought leap—and Moore's test immediately asks: 'Users clicked it, yes, but is amplifying outrage GOOD?'",
                        distractorNudges = mapOf(
                            0 to "Aristotle's mean is never an arithmetic 50% average, and this argument's core error is deriving a norm from a raw statistic.",
                            2 to "The core logical failure here is the descriptive-to-normative leap, not language barriers.",
                            3 to "Clicking headlines is not illegal; the flaw is mistaking empirical user behavior for ethical justification."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Euthyphro", "Plato (c. 399 BCE, trans. G. M. A. Grube)", "Presents the classic dilemma separating independent moral reasons from raw authority."),
                    HistorianSource("A Treatise of Human Nature", "David Hume (1739)", "Articulates the Is–Ought gap and moral sentimentalism in Book III."),
                    HistorianSource("Principia Ethica", "G. E. Moore (1903)", "Introduces the Naturalistic Fallacy and Open Question Argument launching modern metaethics.")
                )
            ),

            // ── LESSON 6 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m2_realism_antirealism",
                eraId = "phil_eth_mod2",
                orderInEra = 2,
                title = "Moral Realism, Error Theory & Expressivism",
                subtitle = "Objective moral facts vs. J. L. Mackie's Error Theory, Ayer/Gibbard's Expressivism & Korsgaard's Constructivism",
                region = "Moral Reality & Language",
                dateLabel = "1936 – 1996 · Ayer, Mackie, Gibbard & Korsgaard",
                readMinutes = 6,
                xpReward = 165,
                hookQuestion = "When you say 'Torturing an innocent child is wrong,' are you stating an objective fact like 'water boils at 100°C,' expressing a deep 'Boo!', or making a systematic error?",
                overviewSummary = "Map the four major metaethical camps: Moral Realism, J. L. Mackie's Error Theory (Argument from Queerness), Emotivism & Expressivism, and Christine Korsgaard's Metaethical Constructivism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_rea_1",
                        chapterLabel = "CHAPTER I · REALISM VS. MACKIE'S ERROR THEORY",
                        heading = "Do Objective Moral Facts Actually Exist in the Fabric of the World?",
                        dateStamp = "Moral Realism vs. J. L. Mackie (1977)",
                        narrative = "Moral Realists—like Russ Shafer-Landau or Peter Railton—take moral language at face value: 'Slavery is wrong' states an objective truth independent of human opinions, whether grounded in natural human flourishing (Naturalist Realism) or irreducible rational truths like mathematics (Non-Naturalist Realism). In 1977, Oxford philosopher J. L. Mackie dropped a bombshell called 'Error Theory' in Ethics: Inventing Right and Wrong. Mackie agreed that moral claims TRY to describe objective cosmic rules—yet argued every positive moral claim is FALSE! His 'Argument from Queerness' asked: what bizarre, ghostly entities with built-in 'to-be-done-ness' could possibly float around in a physical universe?",
                        primarySourceQuote = "There are no objective values... If there were objective values, then they would be entities or qualities or relations of a very strange sort, utterly different from anything else in the universe.",
                        primarySourceAuthor = "J. L. Mackie · Ethics: Inventing Right and Wrong, Chapter 1 (1977)",
                        globalContextNote = "Mackie's Error Theory doesn't preach chaos—he argued humans invented morality as a vital social technology to curb selfishness, just as Thomas Hobbes described covenants rescuing life from chaos.",
                        proScholarNote = "Non-naturalist realists (Derek Parfit, T. M. Scanlon, David Enoch) answer Mackie's Queerness objection with 'companions in guilt': logical and mathematical norms (like 'you ought to believe valid consequences') are equally non-physical yet indispensable—if queerness refutes ethics, it refutes rational science too.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "J. L. Mackie's Error Theory claims that moral sentences are meaningless gibberish rather than true or false.",
                            "Mackie was a COGNITIVIST: he held that moral claims make genuine, intelligible truth-claims about objective values—and systematically fail to be true, just like talk about witches or unicorns."
                        ),
                        plainEnglishTakeaway = "Moral Realism affirms mind-independent moral truths, while Mackie's Error Theory argues moral language tries—and fails—to point to 'queer' objective cosmic rules."
                    ),
                    StoryCard(
                        id = "phil_eth_c_rea_2",
                        chapterLabel = "CHAPTER II · EMOTIVISM & EXPRESSIVISM",
                        heading = "The 'Boo/Hooray' Theory & Its Sophisticated Heirs",
                        dateStamp = "A. J. Ayer (1936), Simon Blackburn & Allan Gibbard",
                        narrative = "What if moral sentences aren't trying to state facts at all? In 1936, logical positivist A. J. Ayer proposed 'Emotivism': saying 'Stealing is wrong' is not reporting an invisible property of stealing—it is simply shouting 'Stealing—BOO!' while 'Honesty is good' says 'Honesty—HOORAY!' Yet crude Emotivism slammed into the Frege-Geach Problem: we embed moral claims inside logical reasoning ('If lying is wrong, then getting your brother to lie is wrong')—you can't plug 'Boo!' cleanly into an if-then syllogism! Modern Expressivists like Simon Blackburn (Quasi-Realism) and Allan Gibbard refined the view around complex norm-endorsement and planning states.",
                        primarySourceQuote = "If I say to someone, 'You acted wrongly in stealing that money,' I am not stating anything more than if I had simply said, 'You stole that money.' In adding that this action is wrong I am evincing my moral disapproval of it.",
                        primarySourceAuthor = "A. J. Ayer · Language, Truth and Logic, Chapter 6 (1936)",
                        globalContextNote = "Expressivism highlights a vital truth about moral speech: calling an act 'wrong' isn't merely cold scientific description—it carries motivational force rallying people to act and hold one another accountable.",
                        proScholarNote = "Peter Geach (1965) formulated the Frege-Geach Problem: in Modus Ponens—(1) If tormenting cats is wrong, then getting little brother to do it is wrong; (2) Tormenting cats is wrong; (3) Therefore getting little brother to do it is wrong—'wrong' must keep one uniform semantic meaning in both unasserted antecedents and asserted premises.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Emotivism and modern Expressivism treat moral claims as expressing approval, disapproval, or shared plans—facing the tough Frege-Geach challenge of explaining moral logic."
                    ),
                    StoryCard(
                        id = "phil_eth_c_rea_3",
                        chapterLabel = "CHAPTER III · METAETHICAL CONSTRUCTIVISM",
                        heading = "Neither Cosmic Fossils Nor Arbitrary Whims",
                        dateStamp = "Christine Korsgaard · Sources of Normativity (1996)",
                        narrative = "Must we choose between hunting for ghostly 'queer' moral particles in outer space (Realism) or reducing ethics to mere emotional cheers (Expressivism)? Harvard philosopher Christine Korsgaard charts a compelling middle path called 'Metaethical Constructivism.' Moral truths are not physical rocks lying under a microscope—nor are they arbitrary personal whims! Instead, they are constructed through the rigorous standpoint of practical reason itself: as reflective human agents who must act for reasons, valuing our own agency logically commits us to valuing humanity in others. Like the rules of rational consistency, moral objectivity arises from inside agency, not outside it.",
                        globalContextNote = "Constructivism bridges John Rawls's political fairness and Kantian autonomy—offering an objective-yet-human explanation of why human rights hold universally without needing spooky metaphysical entities.",
                        proScholarNote = "David Enoch ('Agency, Shmagency', 2006) pushes back sharply against constitutivist constructivism: why can't a skeptic ask 'Why care about being an autonomous agent rather than a shmagent?'—keeping the Realism vs. Constructivism debate vibrant today.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Metaethical Constructivism grounds objective moral truths in the disciplined standpoint of practical reason—escaping both cosmic mysticism and mere emotional preference."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_rea_1",
                        prompt = "Order these landmark metaethical theories chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_rea_o1", "A. J. Ayer defends Emotivism ('Boo/Hooray') in Language, Truth and Logic", "1936"),
                            ChronologyEventItem("phil_eth_rea_o2", "J. L. Mackie publishes Error Theory and the Argument from Queerness", "1977"),
                            ChronologyEventItem("phil_eth_rea_o3", "Christine Korsgaard articulates Kantian Metaethical Constructivism in Sources of Normativity", "1996")
                        ),
                        historianExplanation = "20th-century metaethics progressed from Ayer's Emotivism and Mackie's Error Theory to sophisticated Quasi-Realism and Korsgaard's Constructivism."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_rea_2",
                        prompt = "Match each metaethical theory with its core claim about 'Torture is wrong.'",
                        pairs = listOf(
                            ConceptPair("phil_eth_rea_m1", "Moral Realism", "States an objective, mind-independent fact that is literally true"),
                            ConceptPair("phil_eth_rea_m2", "Error Theory", "Attempts to state an objective fact, yet is systematically false because no objective values exist"),
                            ConceptPair("phil_eth_rea_m3", "Expressivism", "Does not describe an external fact at all, but expresses disapproval or endorses a practical norm")
                        ),
                        historianExplanation = "Realism, Error Theory, and Expressivism divide neatly over whether moral sentences aim at truth—and whether any objective moral facts exist to make them true."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_rea_3",
                        prompt = "How do contemporary Moral Realists like Derek Parfit and David Enoch answer J. L. Mackie's 'Argument from Queerness'?",
                        excerpt = "If there were objective values, then they would be entities or qualities or relations of a very strange sort, utterly different from anything else in the universe.",
                        options = listOf(
                            "They agree objective values are physical atoms that particle colliders will soon detect",
                            "They deploy the 'Companions in Guilt' reply: objective epistemic norms of logic and mathematics are equally non-physical yet indispensable to science itself, so non-physicality does not make norms absurd",
                            "They concede that A. J. Ayer's Emotivism proves scientific experiments are purely emotional cheers",
                            "They abandon moral reasoning completely in favor of cultural relativism"
                        ),
                        correctIndex = 1,
                        historianExplanation = "The Companions-in-Guilt strategy shows that if Mackie's Queerness argument eliminates all non-physical 'oughts,' it also destroys rational epistemic norms ('you ought to believe what evidence supports')—undercutting Mackie's own argument.",
                        distractorNudges = mapOf(
                            0 to "Non-naturalist realists explicitly deny that moral truths are physical particles found in colliders.",
                            2 to "Realists reject Emotivism and defend genuine objective truth in both ethics and science.",
                            3 to "Realists are the strongest philosophical opponents of cultural relativism."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Ethics: Inventing Right and Wrong", "J. L. Mackie (1977)", "Classic articulation of moral Error Theory and the Argument from Queerness."),
                    HistorianSource("Language, Truth and Logic & Wise Choices, Apt Feelings", "A. J. Ayer (1936) & Allan Gibbard (1990)", "Trace Expressivism from early Emotivism to sophisticated norm-expressivism."),
                    HistorianSource("The Sources of Normativity", "Christine M. Korsgaard (1996)", "Landmark defense of Kantian Metaethical Constructivism.")
                )
            ),

            // ── LESSON 7 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m2_relativism_pluralism",
                eraId = "phil_eth_mod2",
                orderInEra = 3,
                title = "Moral Relativism, Value Pluralism & Disagreement",
                subtitle = "Descriptive diversity vs. cultural relativism, why relativism blocks moral reform, and Isaiah Berlin's Value Pluralism",
                region = "Relativism & Pluralism",
                dateLabel = "1958 – Present · Rachels, Berlin & Moral Pluralism",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "If you reject rigid intolerance—yet still want to say slavery or cruelty is genuinely wrong anywhere—how does Value Pluralism rescue us from 'anything goes'?",
                overviewSummary = "Separate descriptive cultural diversity from normative Cultural Relativism, discover why relativism backfires against tolerance and moral reform, and master Isaiah Berlin's Value Pluralism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_rel_1",
                        chapterLabel = "CHAPTER I · DIVERSITY IS NOT RELATIVISM",
                        heading = "Why Cultural Disagreement Does Not Prove 'Anything Goes'",
                        dateStamp = "Descriptive vs. Normative Relativism",
                        narrative = "People often fall into Cultural Relativism out of genuine goodwill—wanting to stay humble and avoid cultural arrogance. Yet watch the classic logical trap exposed by ethicist James Rachels! Premise: 'Different cultures hold different moral codes' (a true descriptive anthropological fact). Conclusion: 'Therefore, no objective moral truth exists; whatever a society approves IS right for that society.' That jump is formally INVALID! Ancient cultures also disagreed wildly over whether Earth was flat or whether eclipses were dragons—disagreement never proves there is no truth. Moreover, cultures often share deep core values (protecting children, forbidding wanton murder) while applying them under vastly different material conditions.",
                        primarySourceQuote = "The Cultural Differences Argument is not sound. Even if the premise is true, the conclusion does not follow from it.",
                        primarySourceAuthor = "James Rachels · The Elements of Moral Philosophy, Chapter 2 (1986)",
                        globalContextNote = "Anthropological research (such as Oliver Scott Curry's 60-society Oxford study) reveals striking cross-cultural convergence on seven core cooperative norms—helping kin, reciprocity, courage, fairness, and respecting property.",
                        proScholarNote = "Normative Cultural Relativism also triggers the 'Boundary Problem': everyone belongs to overlapping subcultures (nation, region, family, profession, faith). Which group's majority code sets 'truth' when they clash?",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Accepting Cultural Relativism is the best logical foundation for defending universal tolerance and human rights.",
                            "Cultural Relativism actually UNDERMINES universal tolerance: if a society's own code endorses intolerance or conquest, relativism says that society is completely 'right' to be intolerant!"
                        ),
                        plainEnglishTakeaway = "Cultural diversity is a real fact, yet jumping from 'cultures disagree' to 'anything a society approves is right' is logically invalid—and ironically undercuts tolerance itself."
                    ),
                    StoryCard(
                        id = "phil_eth_c_rel_2",
                        chapterLabel = "CHAPTER II · THE REFORMER'S PARADOX",
                        heading = "Why Relativism Condemns Every Moral Reformer in History",
                        dateStamp = "Socrates, Abolitionists, Gandhi & King",
                        narrative = "Run a quick Reductio ad Absurdum on Cultural Relativism: if 'morally right' literally just means 'approved by your own society's prevailing code,' what happens to moral reformers? Think of Raja Ram Mohan Roy campaigning against sati, Frederick Douglass fighting American slavery, or Dr. B. R. Ambedkar challenging caste untouchability! Every single reformer stood AGAINST their society's prevailing consensus. Under strict Cultural Relativism, moral reformers aren't courageous pioneers—they are by definition 'wrong,' and genuine moral progress becomes impossible (change is merely swapping one fashion for another). Healthy humility questions our own blind spots without surrendering the very idea of justice.",
                        globalContextNote = "Notice why universal human-rights charters never required cultural uniformity: they guard basic dignity floors while honoring rich diversity in language, cuisine, family life, and art.",
                        proScholarNote = "Michele Moody-Adams (Fieldwork in Familiar Places, 1997) shows that real cultures are never monolithic consensus blocks—internal dissenters and moral critics have always existed inside every civilization, proving moral critique is indigenous to humanity rather than merely an external imposition.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "If majority cultural custom defined morality, abolishing slavery or caste oppression could never count as genuine moral progress—only a change in fashion."
                    ),
                    StoryCard(
                        id = "phil_eth_c_rel_3",
                        chapterLabel = "CHAPTER III · ISAIAH BERLIN'S VALUE PLURALISM",
                        heading = "Objective Values That Genuinely Collide",
                        dateStamp = "Isaiah Berlin · Two Concepts of Liberty (1958)",
                        narrative = "So how do we reject BOTH dogmatic 'one-size-fits-all' absolutism AND spineless 'anything goes' relativism? Oxford thinker Isaiah Berlin offered a brilliant third path: 'Value Pluralism.' Objective, universally intelligible human goods genuinely exist—liberty, equality, loyalty, mercy, justice, creative excellence, and security—AND cruelty or tyranny are objectively bad. Yet here is Berlin's tragic realism: genuine goods don't always fit cleanly inside one harmonious puzzle! Total equality can collide with total liberty; strict justice can collide with warm mercy. Different honorable societies—and different honorable lives—can legitimately prioritize real values differently without collapsing into relativism.",
                        primarySourceQuote = "If, as I believe, the ends of men are many, and not all of them are in principle compatible with each other, then the possibility of conflict—and of tragedy—can never wholly be eliminated from human life.",
                        primarySourceAuthor = "Isaiah Berlin · Two Concepts of Liberty (1958)",
                        globalContextNote = "Berlin's Value Pluralism mirrors classical Indian Jain Anekāntavāda and modern constitutional proportionality—acknowledging legitimate, irreconcilable goods that require wise, transparent trade-offs rather than utopian fanaticism.",
                        proScholarNote = "Berlin sharply distinguishes Pluralism from Relativism: under Pluralism, values are objective and mutually intelligible across cultures (we can understand why Spartans prized courage and Athenians prized debate), and a clear objective floor rules out cruelty, slavery, and dehumanization.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Isaiah Berlin's Value Pluralism keeps objective moral boundaries against cruelty while recognizing that multiple real human goods legitimately collide and require wise trade-offs."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_rel_1",
                        prompt = "Order these milestones in pluralism and critiques of relativism chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_rel_o1", "Isaiah Berlin delivers 'Two Concepts of Liberty' articulating Value Pluralism", "1958"),
                            ChronologyEventItem("phil_eth_rel_o2", "James Rachels formalizes the critique of the Cultural Differences Argument", "1986"),
                            ChronologyEventItem("phil_eth_rel_o3", "Michele Moody-Adams challenges monolithic cultural relativism in Fieldwork in Familiar Places", "1997")
                        ),
                        historianExplanation = "Berlin pioneered modern Value Pluralism in 1958, followed by Rachels's logical refutation of Cultural Relativism and Moody-Adams's anthropological critique."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_rel_2",
                        prompt = "Match each concept with its exact philosophical definition.",
                        pairs = listOf(
                            ConceptPair("phil_eth_rel_m1", "Descriptive Cultural Diversity", "The empirical anthropological observation that different societies hold varying customs and norms"),
                            ConceptPair("phil_eth_rel_m2", "Normative Cultural Relativism", "The controversial claim that whatever a society's code approves is automatically morally right for it"),
                            ConceptPair("phil_eth_rel_m3", "Value Pluralism", "Berlin's thesis that multiple genuine, objective human values exist and can tragically collide")
                        ),
                        historianExplanation = "Keeping empirical diversity, normative relativism, and objective Value Pluralism separate prevents confusing humble pluralism with 'anything goes.'"
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_rel_3",
                        prompt = "How does Isaiah Berlin's Value Pluralism differ fundamentally from Cultural Relativism?",
                        excerpt = "If, as I believe, the ends of men are many, and not all of them are in principle compatible with each other, then the possibility of conflict—and of tragedy—can never wholly be eliminated from human life.",
                        options = listOf(
                            "Value Pluralism insists there is only one single supreme good that solves every conflict mechanically",
                            "Value Pluralism holds that multiple objective, cross-culturally intelligible values exist (with a hard floor against cruelty) that can genuinely conflict—whereas Relativism denies any objective moral standards beyond group approval",
                            "Value Pluralism argues moral reformers are always mistaken for challenging tradition",
                            "Value Pluralism rejects liberty and equality as illusory emotions"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Berlin's pluralism rejects both utopian monism ('one single formula harmonizes all goods') and relativism ('anything goes'): real objective values exist and rule out barbarism, yet legitimately clash.",
                        distractorNudges = mapOf(
                            0 to "Believing one single master good harmonizes everything is 'value monism'—the exact utopian trap Berlin rejected.",
                            2 to "That is the Reformer's Paradox of Cultural Relativism, not Value Pluralism.",
                            3 to "Berlin treated both liberty and equality as genuine, real human goods whose collision requires wise balance."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Two Concepts of Liberty & The Crooked Timber of Humanity", "Isaiah Berlin (1958 / 1990)", "Classic articulation of Value Pluralism against both monist fanaticism and relativism."),
                    HistorianSource("The Elements of Moral Philosophy", "James Rachels & Stuart Rachels (1986 / 2023)", "Crisp logical dissection of the Cultural Differences Argument and the Reformer's Paradox."),
                    HistorianSource("Fieldwork in Familiar Places: Morality, Culture, and Philosophy", "Michele Moody-Adams (1997)", "Refutes descriptive caricatures of monolithic, dissent-free cultures.")
                )
            ),

            // ── LESSON 8 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m2_moral_psychology",
                eraId = "phil_eth_mod2",
                orderInEra = 4,
                title = "Moral Luck, Weakness of Will & Moral Saints",
                subtitle = "Aristotle's akrasia, Bernard Williams & Thomas Nagel on Moral Luck, sentimentalism & Susan Wolf's Moral Saints",
                region = "Moral Psychology",
                dateLabel = "c. 350 BCE – 1982 · Aristotle, Hume, Williams, Nagel & Wolf",
                readMinutes = 6,
                xpReward = 165,
                hookQuestion = "Two equally reckless drunk drivers swerve onto the exact same sidewalk—one hits an empty trash can, the other hits a child. Why do we judge them so differently when only LUCK separated them?",
                overviewSummary = "Explore the messy psychology of moral agency: Aristotle's akrasia (weakness of will), Bernard Williams and Thomas Nagel's paradox of Moral Luck, reason vs. emotion, and Susan Wolf's Moral Saints.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_psy_1",
                        chapterLabel = "CHAPTER I · AKRASIA & REASON VS. SENTIMENT",
                        heading = "Why We Know What Is Better—Yet Do What Is Worse",
                        dateStamp = "Socrates, Aristotle (NE VII) & David Hume",
                        narrative = "Ever promised yourself you'd sleep early or skip a cruel sarcastic reply—while fully knowing it's the right choice—and then watched yourself do the exact opposite? Socrates found this so baffling he denied genuine 'weakness of will' (akrasia) even exists, claiming bad choices are simply temporary ignorance. Aristotle answered realistically in Nicomachean Ethics Book VII: appetites and anger can cloud practical awareness right in the heat of action, letting you know a rule abstractly while failing to apply it NOW. Centuries later, David Hume flipped rationalism upside down—declaring that pure cold reason alone moves nobody unless guided by moral sentiment and empathy.",
                        primarySourceQuote = "Reason is, and ought only to be the slave of the passions, and can never pretend to any other office than to serve and obey them.",
                        primarySourceAuthor = "David Hume · A Treatise of Human Nature, Book II, Part III, Sec. 3 (1739)",
                        globalContextNote = "Modern moral psychology—including Antonio Damasio's neurological studies and Jonathan Haidt's Social Intuitionist research—confirms Hume's insight: patients who lose emotional circuitry struggle catastrophically to make wise practical choices.",
                        proScholarNote = "Donald Davidson ('How Is Weakness of the Will Possible?', 1970) analyzed akrasia as acting against one's own 'all-things-considered' best judgment—a failure of practical coherence (continence) rather than mere ignorance, echoing Roman poet Ovid's famous line: 'I see the better and approve it, yet follow the worse.'",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Moral psychology reveals that knowing the good abstractly isn't enough: overcoming akrasia requires aligning habits, attention, and empathy—not just cold calculation."
                    ),
                    StoryCard(
                        id = "phil_eth_c_psy_2",
                        chapterLabel = "CHAPTER II · THE PARADOX OF MORAL LUCK",
                        heading = "When Forces Outside Your Control Reshape Your Blame",
                        dateStamp = "Bernard Williams (1976) & Thomas Nagel (1979)",
                        narrative = "Kant insisted morality must be 100% immune to luck: you can only be blamed for choices squarely inside your control. Now test that principle with Thomas Nagel's chilling pair of drunk drivers! Both drink the exact same amount and swerve identically onto a quiet curb. By pure luck, Driver A's curb is empty—he gets a small ticket. Driver B's curb happens to have a child—he faces prison and lifelong devastation. Both made the EXACT same reckless choice, yet our moral judgment treats Driver B vastly more harshly! Together with Bernard Williams (whose painter Gauguin gambles abandoning his family on artistic success), Nagel exposed 'Moral Luck': luck deeply penetrates real moral assessment—constitutive luck (temperament), circumstantial luck (tests we face), and resultant luck (outcomes).",
                        primarySourceQuote = "Where a significant aspect of what someone does depends on factors beyond his control, yet we continue to treat him in that respect as an object of moral judgment, it can be called moral luck.",
                        primarySourceAuthor = "Thomas Nagel · Mortal Questions: Moral Luck (1979)",
                        globalContextNote = "Modern criminal law wrestles directly with resultant moral luck every day—punishing completed crimes far more severely than identical failed attempts where only luck prevented tragedy.",
                        proScholarNote = "Nagel classifies four kinds of moral luck: Resultant (how actions turn out), Circumstantial (whether you lived in 1930s Germany facing heroic moral tests or peaceful times), Constitutive (your inherited temperament), and Causal (antecedent events shaping choices)—creating a sharp tension with Kantian autonomy.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "In real ethics and law, we only ever judge people for things 100% inside their voluntary control, never allowing luck to affect blame.",
                            "Nagel and Williams demonstrated a deep paradox: while we endorse the Control Principle in theory, our actual moral and legal blame is saturated with resultant, circumstantial, and constitutive luck."
                        ),
                        plainEnglishTakeaway = "Moral Luck exposes a deep tension in ethics: we want blame to depend strictly on voluntary control, yet outcomes and circumstances outside our control heavily shape judgment."
                    ),
                    StoryCard(
                        id = "phil_eth_c_psy_3",
                        chapterLabel = "CHAPTER III · SUSAN WOLF'S 'MORAL SAINTS'",
                        heading = "Would You Actually Want to Be—or Live Beside—a 100% Moral Saint?",
                        dateStamp = "Susan Wolf · Journal of Philosophy (1982)",
                        narrative = "Here is a wonderfully refreshing twist to close Module II. Imagine a 'Moral Saint'—someone who spends every waking minute maximizing utilitarian charity or obeying Kantian duty with zero time wasted on goofy novels, gourmet cooking, playful humor, or passionate art. In her celebrated 1982 essay 'Moral Saints,' Susan Wolf made a startling claim: a life dominated 100% by impartial morality would be strangely barren, humorless, and unattractive! Great human lives weave moral decency together with non-moral excellences—music, sports, curiosity, wit, and deep personal love. Morality sets vital guardrails on a rich life; it is not meant to swallow every joy alive.",
                        primarySourceQuote = "I don't know whether there are any moral saints. But if there are, I am glad that neither I nor those about whom I care most are among them.",
                        primarySourceAuthor = "Susan Wolf · Moral Saints, The Journal of Philosophy (1982)",
                        globalContextNote = "Wolf's insight reconnects modern ethics back to Aristotle's broad vision of eudaimonia—reminding us that a flourishing civilization cherishes both moral integrity and aesthetic, playful, intellectual joy.",
                        proScholarNote = "Wolf's critique targets 'maximizing' single-principle theories (strict Act Utilitarianism and hyper-rigorous Kantianism), arguing for a 'point of view of individual perfection' alongside the moral point of view—without excusing genuine cruelty or neglect.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Susan Wolf reminds us that ethics should safeguard a richly human life full of art, humor, love, and curiosity—not flatten you into a joyless, hyper-maximizing robot."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_psy_1",
                        prompt = "Order these milestones in moral psychology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_psy_o1", "David Hume argues passion and moral sentiment motivate action while reason serves them", "1739"),
                            ChronologyEventItem("phil_eth_psy_o2", "Bernard Williams and Thomas Nagel spark the modern debate over Moral Luck", "1976"),
                            ChronologyEventItem("phil_eth_psy_o3", "Susan Wolf publishes 'Moral Saints' questioning whether total moral maximization is an ideal life", "1982")
                        ),
                        historianExplanation = "Moral psychology moved from Hume's sentimentalism to Williams and Nagel's 1976–1979 Moral Luck symposium and Susan Wolf's 1982 critique of moral fanaticism."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_psy_2",
                        prompt = "Match each moral-psychology concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_eth_psy_m1", "Akrasia", "Weakness of will—acting intentionally against your own clear, all-things-considered best judgment"),
                            ConceptPair("phil_eth_psy_m2", "Resultant Moral Luck", "When outcomes outside an agent's control (such as an empty vs. occupied sidewalk) sharply alter blame"),
                            ConceptPair("phil_eth_psy_m3", "Moral Saints Critique", "Susan Wolf's argument that letting impartial morality swallow all non-moral passions produces a barren ideal")
                        ),
                        historianExplanation = "Akrasia explains why knowledge alone fails to guarantee action, Moral Luck tests Kantian control, and Moral Saints preserves space for rich non-moral joys."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_psy_3",
                        prompt = "Two ordinary citizens hold the exact same quiet cowardice. Citizen A lives peacefully in a stable democracy and never faces a tyrant; Citizen B lives under a brutal dictatorship and fails a terrifying moral test. Which kind of Moral Luck does Thomas Nagel identify here?",
                        excerpt = "Where a significant aspect of what someone does depends on factors beyond his control, yet we continue to treat him in that respect as an object of moral judgment, it can be called moral luck.",
                        options = listOf(
                            "Purely Resultant Luck, because both citizens drove cars down identical streets",
                            "Circumstantial Moral Luck: whether history hands you peaceful normality or a harrowing moral crucible lies outside your control, yet profoundly shapes your moral record",
                            "Moral Realism, because dictatorships prove objective values do not exist",
                            "Susan Wolf's Moral Saints ideal, because neither citizen liked art"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Nagel's classic 'Nazi Germany' illustration defines Circumstantial Moral Luck: people living in tranquil societies are often simply lucky never to face extreme tests that would expose hidden cowardice.",
                        distractorNudges = mapOf(
                            0 to "Resultant luck concerns the consequences of an action already taken (like the drunk drivers); here the luck lies in which life tests you even encounter.",
                            2 to "Moral Luck is a puzzle about control and blame, not a refutation of moral realism.",
                            3 to "Wolf's essay examines over-demanding moral perfectionism, not historical circumstance."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Moral Luck & Mortal Questions", "Bernard Williams (1976 / 1981) & Thomas Nagel (1979)", "Define the modern paradox of resultant, circumstantial, and constitutive moral luck."),
                    HistorianSource("Moral Saints", "Susan Wolf (The Journal of Philosophy, 1982)", "Celebrated critique of over-demanding impartial moral perfectionism."),
                    HistorianSource("How Is Weakness of the Will Possible?", "Donald Davidson (1970)", "Modern analytical revival of Aristotle's Nicomachean Ethics Book VII inquiry into akrasia.")
                )
            )
        )
    )
}

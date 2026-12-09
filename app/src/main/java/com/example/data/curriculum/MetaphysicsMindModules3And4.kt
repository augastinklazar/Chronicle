package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object MetaphysicsMindModules3And4 {

    val module3 = HistoricalEra(
        id = "phil_mm_mod3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Free Will, Determinism & Agency",
        subtitle = "Causal Laws, Compatibilism, Frankfurt Cases & Responsibility",
        dateRange = "1677 – Present",
        bannerResId = null,
        artifactName = "Spinoza's Ethics, Laplace's Demon, Frankfurt Cases & Libet's Clock",
        artifactOrigin = "Amsterdam, Paris, Edinburgh, Oxford & Neuroscience Labs · 1677 – Present",
        artifactDescription = "Whether genuine human freedom can survive physical determinism, quantum chance, and neural readiness potentials—and how free-will philosophy transforms blame, justice, and forgiveness.",
        lessons = listOf(
            // ── LESSON 9 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m3_determinism_incompatibilism",
                eraId = "phil_mm_mod3",
                orderInEra = 1,
                title = "Laplace's Demon: Hard Determinism & The Consequence Argument",
                subtitle = "Causal determinism, Spinoza's necessitarianism, van Inwagen's Consequence Argument & Galen Strawson's Basic Argument",
                region = "Free Will & Determinism",
                dateLabel = "1677 – 1994 · Spinoza, Laplace, van Inwagen & Strawson",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If every thought in your brain follows unbroken laws of physics stretching back before you were born, could you ever genuinely have done otherwise?",
                overviewSummary = "Confront the deepest threat to free agency: causal determinism and Laplace's Demon, Spinoza's stark critique of the illusion of freedom, Peter van Inwagen's Consequence Argument, and Galen Strawson's Basic Argument against ultimate moral responsibility.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_det_1",
                        chapterLabel = "CHAPTER I · LAPLACE'S DEMON & SPINOZA'S STONE",
                        heading = "A Universe Locked by Causal Laws",
                        dateStamp = "Spinoza (1677) & Pierre-Simon Laplace (1814)",
                        narrative = "In 1814, French mathematician Pierre-Simon Laplace imagined a supreme intellect—now called Laplace's Demon—knowing the exact position and velocity of every particle in the universe plus every law of nature. To such an intellect, nothing would be uncertain: the entire future would lie open before its eyes just like the past. Over a century earlier, Baruch Spinoza drew the unsettling human lesson in his Ethics (1677). People feel free solely because we are conscious of our desires while staying ignorant of the deep biological and environmental causes producing them—like a flying stone imagining it chose its own arc.",
                        primarySourceQuote = "Men are mistaken in thinking themselves free; their opinion is made up of consciousness of their own actions, and ignorance of the causes by which they are determined.",
                        primarySourceAuthor = "Baruch Spinoza · Ethics, Part II, Prop. 35 Scholium (1677)",
                        globalContextNote = "Ancient Indian Ājīvika philosophers (led by Makkhali Gosāla) championed strict fatalistic determinism (niyati) two millennia earlier, sparking intense debates with Buddhist and Jain defenders of karmic voluntary effort.",
                        proScholarNote = "Note the crucial distinction between Causal Determinism (your choices ARE real causal links in the chain shaping tomorrow) and Fatalism (tomorrow happens no matter what you choose)—Laplace's universe is deterministic, NOT fatalistic.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Causal determinism means fatalism—that studying, trying, or making careful choices has zero effect on your future.",
                            "In a deterministic universe, your deliberations and effort are vital physical causes in the chain! Determinism only says your deliberations themselves emerged from prior biological and environmental causes."
                        ),
                        plainEnglishTakeaway = "Causal determinism holds that the past plus physical laws fix one unique future—leaving Spinoza and Laplace to question whether our sense of unconstrained choice is merely ignorance of hidden causes."
                    ),
                    StoryCard(
                        id = "phil_mm_c_det_2",
                        chapterLabel = "CHAPTER II · VAN INWAGEN'S CONSEQUENCE ARGUMENT",
                        heading = "If You Don't Control the Past or Physics, Do You Control Today?",
                        dateStamp = "Peter van Inwagen · An Essay on Free Will (1983)",
                        narrative = "In 1983, Peter van Inwagen distilled incompatibilism into three devastatingly clear sentences known as the Consequence Argument. First, no human being has any choice about what happened a billion years before they were born. Second, no human being has any choice about the mathematical laws of physics. Third, if determinism is true, your exact decision this morning is a strict logical consequence of that ancient past plus those unchanging laws. Therefore, van Inwagen concludes, if determinism holds, nobody ever has a genuine choice about anything they do.",
                        primarySourceQuote = "If determinism is true, then our acts are the consequences of the laws of nature and events in the remote past. But it is not up to us what went on before we were born, and neither is it up to us what the laws of nature are. Therefore, the consequences of these things (including our present acts) are not up to us.",
                        primarySourceAuthor = "Peter van Inwagen · An Essay on Free Will (1983)",
                        globalContextNote = "The Consequence Argument uses modal transfer rules ('Rule Beta') to turn vague angst about physics into a formal deductive proof that every compatibilist must answer precisely.",
                        proScholarNote = "David Lewis ('Are We Free to Break the Laws?', 1981) countered with 'Soft Compatibilism': you don't need magical power to violate physics—only the counterfactual ability to act such that, had you chosen otherwise, a slightly different past or local miracle would have held.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Van Inwagen's Consequence Argument argues starkly that since neither the distant past nor the laws of nature are up to us, their deterministic consequences cannot be up to us either."
                    ),
                    StoryCard(
                        id = "phil_mm_c_det_3",
                        chapterLabel = "CHAPTER III · GALEN STRAWSON'S BASIC ARGUMENT",
                        heading = "Why Ultimate Responsibility Fails Even Without Determinism",
                        dateStamp = "Galen Strawson · 'The Impossibility of Moral Responsibility' (1994)",
                        narrative = "Could escaping determinism via quantum randomness rescue deep moral desert? Oxford philosopher Galen Strawson answered with his stark Basic Argument: NO! You act as you do because of the kind of person you mentally ARE—your temperament, desires, and values. To be ultimately, heaven-and-hell responsible for your actions, you would have to be ultimately responsible for creating the mental self you started with—which would require an earlier self creating THAT self, triggering an impossible infinite regress! Whether the universe is deterministic or random, nobody is a self-created causa sui.",
                        primarySourceQuote = "Nothing can be causa sui—nothing can be the cause of itself. In order to be truly morally responsible for one's actions one would have to be causa sui, at least in certain crucial mental respects.",
                        primarySourceAuthor = "Galen Strawson · 'The Impossibility of Moral Responsibility' (1994)",
                        globalContextNote = "Strawson's Basic Argument echoes Friedrich Nietzsche's 1886 ridicule of the causa sui ('pulling oneself up into existence by the hair out of the swamps of nothingness') and anchors contemporary Hard Incompatibilism.",
                        proScholarNote = "Critics respond that Strawson sets the bar absurdly high ('heaven-and-hell ultimate desert'): everyday moral responsibility requires only that your mature character responds rationally to reasons over time, not that you invented your own infant genes.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "Galen Strawson's Basic Argument claims ultimate self-creation is logically impossible under BOTH determinism and indeterminism—challenging retributive moral blame at its roots."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_det_1",
                        prompt = "Order these milestones in determinism and incompatibilist philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_det_o1", "Baruch Spinoza's Ethics diagnoses felt freedom as ignorance of underlying causes", "1677"),
                            ChronologyEventItem("phil_mm_det_o2", "Pierre-Simon Laplace imagines an intellect predicting the entire future from physics", "1814"),
                            ChronologyEventItem("phil_mm_det_o3", "Peter van Inwagen formalizes the Consequence Argument against compatibilism", "1983")
                        ),
                        historianExplanation = "From Spinoza's seventeenth-century necessitarianism and Laplace's classical physics demon to van Inwagen's formal modal proof, incompatibilists built an ever sharper case against naive freedom."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_det_2",
                        prompt = "Match each deterministic or incompatibilist argument with its exact claim.",
                        pairs = listOf(
                            ConceptPair("phil_mm_det_m1", "Laplace's Demon", "Thought experiment showing complete knowledge of current physical states and laws fixes the entire future"),
                            ConceptPair("phil_mm_det_m2", "Consequence Argument", "Since neither the remote past nor laws of nature are up to us, their deterministic consequences are not up to us"),
                            ConceptPair("phil_mm_det_m3", "Basic Argument (Galen Strawson)", "Ultimate moral responsibility requires impossible self-creation (causa sui), failing even if determinism is false")
                        ),
                        historianExplanation = "These three arguments form the strongest backbone of Hard Determinism and Hard Incompatibilism."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_det_3",
                        prompt = "Why does Galen Strawson's Basic Argument threaten ultimate moral responsibility EVEN IF physics turns out to be indeterministic?",
                        excerpt = "\"Nothing can be causa sui—nothing can be the cause of itself. In order to be truly morally responsible for one's actions one would have to be causa sui.\"",
                        options = listOf(
                            "Because whether your starting genetics, childhood, and character came from deterministic laws or random chance, you never created your own initial self—blocking infinite regress self-authorship.",
                            "Because quantum physics has already mathematically proved Laplace's Demon is literally real.",
                            "Because Strawson believes human beings have zero conscious desires or reasons when making choices.",
                            "Because criminal courts are forbidden from ever using deterministic evidence during trials."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Strawson's argument targets the logical impossibility of absolute self-creation (causa sui), making it a 'Hard Incompatibilist' argument that works against both determinism and randomness.",
                        distractorNudges = mapOf(
                            1 to "Quantum mechanics actually introduces probabilistic indeterminacy—Strawson's point is that indeterminacy STILL doesn't give you self-creation.",
                            2 to "Strawson agrees we have real desires and make choices; he denies only that we created the foundational self that holds those desires.",
                            3 to "The Basic Argument is a metaphysical proof about ultimate moral desert, not a rule of courtroom evidence."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Ethics", "Baruch Spinoza (1677, trans. Edwin Curley)", "Classic rationalist critique of unconstrained free will and defense of causal necessity."),
                    HistorianSource("An Essay on Free Will", "Peter van Inwagen (1983)", "Definitive formal presentation of the Consequence Argument."),
                    HistorianSource("The Impossibility of Moral Responsibility", "Galen Strawson (Philosophical Studies, 1994)", "Concise, landmark statement of the Basic Argument against ultimate desert.")
                )
            ),

            // ── LESSON 10 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m3_compatibilism_frankfurt",
                eraId = "phil_mm_mod3",
                orderInEra = 2,
                title = "Compatibilism: Acting Freely in a Determined Universe",
                subtitle = "Hobbes & Hume's classical compatibilism, Frankfurt's second-order volitions & Frankfurt-style counterexamples",
                region = "Free Will & Determinism",
                dateLabel = "1651 – 1971 · Hobbes, Hume & Harry Frankfurt",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If a hidden neuro-chip would force you to vote for Candidate A only if you started to hesitate—yet you enthusiastically vote for Candidate A all on your own—did you act freely?",
                overviewSummary = "Explore the most popular position among contemporary philosophers: Compatibilism—from Hobbes and Hume's uncoerced agency to Harry Frankfurt's hierarchical second-order volitions and his paradigm-shifting Frankfurt Cases.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_comp_1",
                        chapterLabel = "CHAPTER I · HOBBES & HUME'S CLASSICAL COMPATIBILISM",
                        heading = "Freedom Means Acting From Your Own Will, Not Escaping Physics",
                        dateStamp = "Thomas Hobbes (1651) & David Hume (1748)",
                        narrative = "Survey professional philosophers today, and roughly sixty percent are Compatibilists—arguing free will and causal determinism coexist peacefully. Thomas Hobbes (1651) and David Hume (1748) launched this tradition by redefining freedom down to earth: the opposite of freedom is NOT causation, it is COERCION! A prisoner locked in iron chains is unfree; a citizen walking willingly to a café acts freely—because her own desires caused her legs to move without external force. In fact, Hume argued, morality NEEDS causation: if your actions weren't caused by your character, how could we praise or trust you?",
                        primarySourceQuote = "By liberty, then, we can only mean a power of acting or not acting, according to the determinations of the will.",
                        primarySourceAuthor = "David Hume · An Enquiry Concerning Human Understanding, Section VIII (1748)",
                        globalContextNote = "Early Greek Stoics like Chrysippus pioneered compatibilism two millennia before Hume using a rolling cylinder analogy: an outside push starts the cylinder moving, yet it rolls smoothly because of its OWN internal round shape.",
                        proScholarNote = "Classical compatibilism runs straight into the 'Manipulation & Compulsion' trap: an unwilling drug addict or someone hypnotized into robbing a bank still 'acts on their desire' without external chains—forcing modern compatibilists to dig deeper inside the mind.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Classical compatibilists argue freedom means acting from your own uncoerced desires—not magically breaking the laws of physics."
                    ),
                    StoryCard(
                        id = "phil_mm_c_comp_2",
                        chapterLabel = "CHAPTER II · FRANKFURT'S HIERARCHICAL MESH THEORY",
                        heading = "Desiring What You Want to Desire",
                        dateStamp = "Harry G. Frankfurt · 'Freedom of the Will and the Concept of a Person' (1971)",
                        narrative = "How do we separate a genuinely free agent from a reluctant addict who desperately wishes to quit? In 1971, Princeton philosopher Harry Frankfurt unveiled a brilliant two-tier architecture of the will. Animals and humans alike experience first-order desires (wanting coffee, wanting a cigarette). What makes us reflective PERSONS are second-order volitions—desires ABOUT which first-order desire we want to win! The willing addict wants the drug AND wants to want it (mesh); the unwilling addict wants the drug yet desperately wants NOT to want it (clash). Free will, Frankfurt argued, is harmony between your deepest values and your active motives.",
                        primarySourceQuote = "It is in securing the conformity of his will to his second-order volitions, then, that a person exercises freedom of the will.",
                        primarySourceAuthor = "Harry G. Frankfurt · 'Freedom of the Will and the Concept of a Person' (1971)",
                        globalContextNote = "John Martin Fischer and Mark Ravizza later complemented Frankfurt with 'Reasons-Responsiveness': you act responsibly when your decision mechanism would respond sensibly if given strong new moral or factual reasons.",
                        proScholarNote = "Incompatibilists counter with Derk Pereboom's 'Four-Case Manipulation Argument': if neuroscientists secretly engineered every one of your second-order values before birth, your desires would still 'mesh' perfectly—yet you wouldn't feel morally responsible!",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Compatibilists deny that brains follow physics and secretly believe souls bend quantum rules.",
                            "Compatibilists fully accept deterministic physics—they argue free will is a real functional capacity of uncoerced, reasons-responsive minds INSIDE a lawful physical universe, never an exception to physics."
                        ),
                        plainEnglishTakeaway = "Frankfurt upgrades compatibilism by locating freedom inside our reflective hierarchy: acting freely when your effective motives align with the deeper values you truly endorse."
                    ),
                    StoryCard(
                        id = "phil_mm_c_comp_3",
                        chapterLabel = "CHAPTER III · FRANKFURT CASES & ALTERNATIVE POSSIBILITIES",
                        heading = "Do You Even Need the Ability to Do Otherwise?",
                        dateStamp = "Harry G. Frankfurt · Journal of Philosophy (1969)",
                        narrative = "For centuries, almost everyone assumed the Principle of Alternative Possibilities (PAP): you are morally responsible for an act ONLY IF you could have done otherwise. In 1969, Harry Frankfurt shattered PAP with one unforgettable thought experiment. Suppose evil neuroscientist Black implants a silent chip in Jones's brain. Black wants Jones to rob a vault—if Jones shows the tiniest neural flicker of backing out, Black's chip will instantaneously force Jones to rob it. As it happens, Jones enthusiastically robs the vault completely on his own; Black's chip never fires! Jones literally COULD NOT have done otherwise—yet he is plainly 100% morally responsible.",
                        primarySourceQuote = "A person may well be morally responsible for what he has done even though he could not have done otherwise.",
                        primarySourceAuthor = "Harry G. Frankfurt · 'Alternate Possibilities and Moral Responsibility' (1969)",
                        globalContextNote = "Frankfurt Cases transformed law and philosophy alike—shifting responsibility away from speculative alternate timelines toward the ACTUAL causal pathway by which a person deliberated and acted.",
                        proScholarNote = "Libertarians hit back with the 'Flicker of Freedom' and 'Widerker Dilemma': if Black detects an involuntary prior neural sign before deciding whether to intervene, either determinism already sealed Jones's choice (begging the question) or Jones still had a tiny undetermined 'flicker' of alternative possibility!",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Frankfurt's neuro-chip case suggests responsibility depends on HOW you actually chose—not on whether invisible backup obstacles blocked alternate paths you never wanted to take."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_comp_1",
                        prompt = "Order these milestones in compatibilist philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_comp_o1", "David Hume defines liberty as uncoerced action flowing from one's own will", "1748"),
                            ChronologyEventItem("phil_mm_comp_o2", "Harry Frankfurt challenges the Principle of Alternative Possibilities with Black and Jones", "1969"),
                            ChronologyEventItem("phil_mm_comp_o3", "Frankfurt introduces first-order desires and second-order volitions to explain personhood", "1971")
                        ),
                        historianExplanation = "Compatibilism matured from Hume's uncoerced-desire model into Frankfurt's groundbreaking 1969–1971 analyses of actual-sequence responsibility and hierarchical volitions."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_comp_2",
                        prompt = "Match each compatibilist concept with its exact philosophical role.",
                        pairs = listOf(
                            ConceptPair("phil_mm_comp_m1", "Classical Compatibilism", "Hume and Hobbes's view that freedom is the absence of external coercion, fully compatible with causal laws"),
                            ConceptPair("phil_mm_comp_m2", "Second-Order Volition", "Frankfurt's reflective desire about which first-order impulse you want to move you to action"),
                            ConceptPair("phil_mm_comp_m3", "Frankfurt Case (Black & Jones)", "Silent-neuro-chip counterexample showing someone can be responsible even when unable to do otherwise")
                        ),
                        historianExplanation = "Together these three pillars explain why compatibilism remains the dominant framework in contemporary analytic philosophy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_comp_3",
                        prompt = "What pivotal principle in free-will philosophy was Harry Frankfurt's 1969 Black-and-Jones neuro-chip thought experiment designed to refute?",
                        excerpt = "Black's silent brain monitor never activates because Jones executes the act entirely from his own eager decision—yet had Jones hesitated, the chip would have forced him.",
                        options = listOf(
                            "The Principle of Alternative Possibilities—the assumption that moral responsibility strictly requires the agent to have been able to do otherwise.",
                            "The law of conservation of physical energy inside human nervous systems.",
                            "The idea that human beings experience conscious desires before acting.",
                            "The claim that external physical coercion (like chains or threats) reduces moral blame."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Frankfurt showed that what makes Jones responsible is the actual internal source of his action—not whether a dormant backup intervener secretly removed his alternative options.",
                        distractorNudges = mapOf(
                            1 to "Frankfurt's thought experiment operates completely inside naturalistic brain physics without challenging energy conservation.",
                            2 to "Jones's own eager conscious desire is the exact reason we hold him responsible in the story.",
                            3 to "Had Black's chip actually fired and coerced Jones, Frankfurt agrees Jones would NOT be responsible."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Alternate Possibilities and Moral Responsibility", "Harry G. Frankfurt (Journal of Philosophy, 1969)", "Famous paper introducing Frankfurt-style counterexamples against PAP."),
                    HistorianSource("Freedom of the Will and the Concept of a Person", "Harry G. Frankfurt (Journal of Philosophy, 1971)", "Classic hierarchical mesh theory of first- and second-order desires."),
                    HistorianSource("Responsibility and Control: A Theory of Moral Responsibility", "John Martin Fischer & Mark Ravizza (1998)", "Influential semi-compatibilist reasons-responsiveness framework.")
                )
            ),

            // ── LESSON 11 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m3_libertarianism_neuroscience",
                eraId = "phil_mm_mod3",
                orderInEra = 3,
                title = "Libertarian Free Will, Quantum Chance & Libet's Clock",
                subtitle = "Agent-causal vs. event-causal libertarianism (Kane), the Luck Objection & Libet's 1983 experiment vs. Schurger/Mele",
                region = "Free Will & Determinism",
                dateLabel = "1983 – Present · Kane, Libet, Schurger & Mele",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "If an EEG scan detects brain activity half a second BEFORE you consciously decide to flex your wrist, did neuroscience really prove free will is dead?",
                overviewSummary = "Test metaphysical Libertarianism against physics and brain science: event-causal versus agent-causal freedom (Robert Kane), why quantum randomness alone equals luck rather than agency, and Benjamin Libet's 1983 clock experiment alongside modern neuro-philosophical rebuttals.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_lib_1",
                        chapterLabel = "CHAPTER I · LIBERTARIANISM & THE QUANTUM LUCK TRAP",
                        heading = "Why Randomness Isn't Free Will",
                        dateStamp = "Roderick Chisholm (1964) & Robert Kane (1996)",
                        narrative = "Metaphysical Libertarians (unrelated to free-market politics!) agree with incompatibilists that determinism kills free will—yet insist we ARE genuinely free, meaning determinism must be false. Early hopes jumped straight to quantum mechanics: subatomic indeterminacy breaks Laplace's lock! Yet philosophers quickly sprang the Luck Objection: if a random quantum coin-flip in your brain suddenly made you shout an insult or stay silent, that wouldn't make you MORE free—it would turn you into a puppet of dice! In response, Agent-Causalists (Roderick Chisholm, Timothy O'Connor) posit irreducible self-originating agents, while Event-Causalist Robert Kane focuses on agonizing moral crossroads ('Self-Forming Actions') where BOTH rival desires are genuinely yours.",
                        primarySourceQuote = "If we are responsible, and if what I have been trying to say is true, then we have a prerogative which some would attribute only to God: each of us, when we act, is a prime mover unmoved.",
                        primarySourceAuthor = "Roderick Chisholm · 'Human Freedom and the Self' (1964)",
                        globalContextNote = "Epicurus in ancient Greece already worried about deterministic atoms—inventing the tiny atomic 'swerve' (clinamen)—and Roman poet Lucretius faced the exact same objection: how does an uncaused swerve produce rational choice instead of sheer accident?",
                        proScholarNote = "Robert Kane's (1996) dual-effort model imagines a businesswoman torn between stopping to help a mugging victim and racing to a career-making meeting: both motives represent her genuine efforts, so whichever overcomes neural chaos, she voluntarily owns the outcome—though critics still press whether micro-level luck decides the tiebreaker.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Libertarians insist free will requires open indeterministic futures—yet must solve the Luck Objection explaining why uncaused choices are controlled agency rather than random quantum dice."
                    ),
                    StoryCard(
                        id = "phil_mm_c_lib_2",
                        chapterLabel = "CHAPTER II · BENJAMIN LIBET'S 1983 CLOCK EXPERIMENT",
                        heading = "The Half-Second That Shook Pop Neuroscience",
                        dateStamp = "Benjamin Libet · Brain (1983)",
                        narrative = "In 1983, physiologist Benjamin Libet wired volunteers' scalps to EEG electrodes and asked them to flex their wrist spontaneously whenever they felt the urge, noting the exact clock position ('W') when they first felt the conscious wish. Shockingly, a slow electrical buildup—the Readiness Potential (RP)—ramped up across motor cortex around 550 milliseconds BEFORE the flex, roughly 350 milliseconds BEFORE participants even reported feeling the conscious urge! Headlines erupted worldwide: 'Unconscious Brain Decides First—Free Will Is an Illusion!' Yet Libet himself never denied free will completely, arguing consciousness retained a final 150-millisecond 'free won't' veto.",
                        primarySourceQuote = "The initiation of the freely voluntary act appears to begin in the brain unconsciously, well before the person consciously knows he wants to act! Is there, then, any role for conscious will in the performance of a voluntary act?",
                        primarySourceAuthor = "Benjamin Libet · 'Do We Have Free Will?' (1999)",
                        globalContextNote = "Later fMRI studies by John-Dylan Haynes (2008) decoded arbitrary left-or-right button presses up to seven seconds early—yet only at roughly 60% accuracy, barely above a 50% coin flip.",
                        proScholarNote = "Notice what Libet actually asked subjects to do: perform a meaningless, zero-stakes wrist flick with zero reasons! Philosopher Alfred Mele points out that consciously deliberating whether to accept a job offer or keep a promise is utterly unlike arbitrary wrist twitching.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Benjamin Libet's 1983 EEG experiment scientifically proved that human free will does not exist.",
                            "Libet only studied arbitrary zero-reason wrist flicks, explicitly defended a conscious 'veto,' and modern neuroscience (Aaron Schurger, 2012) showed the Readiness Potential largely reflects random background neural noise crossing a threshold—not a secret unconscious command."
                        ),
                        plainEnglishTakeaway = "Libet's clock found neural buildup before arbitrary wrist flicks—sparking viral headlines that wildly overclaimed what a zero-stakes motor task proves about reasoned human decisions."
                    ),
                    StoryCard(
                        id = "phil_mm_c_lib_3",
                        chapterLabel = "CHAPTER III · SCHURGER'S NOISE MODEL & REAL DELIBERATION",
                        heading = "How Modern Neuroscience Re-Read the Readiness Potential",
                        dateStamp = "Aaron Schurger (2012) & Maoz et al. (2019)",
                        narrative = "Nearly thirty years after Libet, neuroscientist Aaron Schurger (2012) overturned the textbook interpretation of the Readiness Potential. Brain waves constantly fluctuate up and down like gentle ocean swells. Because Libet averaged EEG recordings strictly backward from moments when volunteers DID flex, he accidentally cherry-picked upward waves of random spontaneous neural noise that happened to tip a decision threshold! Even more dramatically, Uri Maoz and colleagues (2019) tested meaningful choices—deciding which real charity received $1,000—and found the classic Readiness Potential VANISHED completely during deliberate value-based choices.",
                        globalContextNote = "The Libet-to-Schurger arc is a gold-standard lesson in neuro-philosophy: interpreting raw brain scans always requires careful conceptual clarity about what 'deciding,' 'urge,' and 'freedom' actually mean.",
                        proScholarNote = "Schurger's stochastic-accumulator model aligns closely with Alfred Mele's philosophical critique (Effective Intentions, 2009): proximal urges aren't distal plans—you formed the conscious intention to participate in Libet's experiment minutes before the first trial even started!",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Modern neuroscience revealed Libet's Readiness Potential as noisy threshold drift on meaningless flicks—disappearing entirely when people make genuine, value-driven choices."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_lib_1",
                        prompt = "Order these milestones in libertarian free will and neuroscience chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_lib_o1", "Benjamin Libet measures EEG Readiness Potentials preceding conscious wrist-flick urges", "1983"),
                            ChronologyEventItem("phil_mm_lib_o2", "Robert Kane develops event-causal 'Self-Forming Actions' in The Significance of Free Will", "1996"),
                            ChronologyEventItem("phil_mm_lib_o3", "Aaron Schurger reframes the Readiness Potential as stochastic background neural noise", "2012")
                        ),
                        historianExplanation = "Over three decades, Libertarian metaphysics and empirical cognitive neuroscience sharpened each other—moving far beyond early oversimplified headlines about Libet's clock."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_lib_2",
                        prompt = "Match each concept in libertarianism and neuro-philosophy with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_mm_lib_m1", "The Luck Objection", "Why bare quantum randomness yields accidental dice-rolls rather than rational agent control"),
                            ConceptPair("phil_mm_lib_m2", "Readiness Potential (Libet)", "Slow electrical motor-cortex buildup measured before arbitrary wrist flicks, later reinterpreted as stochastic noise"),
                            ConceptPair("phil_mm_lib_m3", "Self-Forming Action (Kane)", "Torn moral crossroads where competing motives both belong to the agent, grounding libertarian ownership")
                        ),
                        historianExplanation = "These concepts separate rigorous neuro-philosophy from pop-science myths about quantum physics and brain scanners."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_lib_3",
                        prompt = "How did Aaron Schurger's (2012) and Uri Maoz's (2019) neuroscience studies undermine the popular claim that Libet's Readiness Potential disproved conscious free will?",
                        excerpt = "When participants chose which real charity should receive $1,000 rather than performing meaningless arbitrary wrist flicks, the classic Readiness Potential disappeared.",
                        options = listOf(
                            "They showed the Readiness Potential largely reflects stochastic background neural fluctuations crossing a threshold during unmotivated arbitrary movements—not an unconscious command overriding reasoned deliberation.",
                            "They demonstrated that EEG electrodes cannot detect any electrical voltage changes on the human scalp.",
                            "They proved that human brains violate physical laws using supernatural immaterial souls during charity donations.",
                            "They confirmed that unconscious motor impulses dictate 100% of long-term human career and ethical choices."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Schurger exposed the backward-averaging noise artifact, and Maoz proved reasoned, high-stakes value decisions do not exhibit the arbitrary motor Readiness Potential.",
                        distractorNudges = mapOf(
                            1 to "EEG reliably measures cortical voltage—the error was misinterpreting averaged stochastic noise as a secret unconscious decision.",
                            2 to "Both Schurger and Maoz operate strictly inside mainstream naturalistic cognitive neuroscience without invoking immaterial souls.",
                            3 to "Their findings demonstrated the exact opposite—highlighting the massive gap between trivial wrist twitches and genuine value-based decisions."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Significance of Free Will", "Robert Kane (1996)", "Leading contemporary defense of event-causal libertarian free will."),
                    HistorianSource("Effective Intentions: The Power of Conscious Will", "Alfred R. Mele (2009)", "Definitive philosophical audit of Libet and Wegner's neuroscience claims."),
                    HistorianSource("An Accumulator Model for Spontaneous Neural Activity Prior to Self-Initiated Movement", "Aaron Schurger, Jacobo D. Sitt & Stanislas Dehaene (PNAS, 2012)", "Landmark neuroscientific reinterpretation of the Readiness Potential.")
                )
            ),

            // ── LESSON 12 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m3_responsibility_blame",
                eraId = "phil_mm_mod3",
                orderInEra = 4,
                title = "Reactive Attitudes, Moral Responsibility & Justice Without Desert",
                subtitle = "P. F. Strawson's 'Freedom and Resentment', Derk Pereboom's Quarantine Model & reshaping law and forgiveness",
                region = "Free Will & Determinism",
                dateLabel = "1962 – Present · P. F. Strawson & Derk Pereboom",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "If nobody ever truly 'deserved' vengeful suffering in an ultimate cosmic sense, how could a civilized society still protect citizens from crime, honor love, and hold people accountable?",
                overviewSummary = "Discover the human stakes of free will: P. F. Strawson's revolutionary 'Freedom and Resentment' (participant versus objective attitudes), Derk Pereboom's hard-incompatibilist Quarantine Model of justice, and how agency reshapes law and forgiveness.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_resp_1",
                        chapterLabel = "CHAPTER I · P. F. STRAWSON'S 'FREEDOM AND RESENTMENT'",
                        heading = "Responsibility Lives Inside Human Relationships, Not Metaphysics",
                        dateStamp = "P. F. Strawson · Proceedings of the British Academy (1962)",
                        narrative = "In 1962, Oxford philosopher P. F. Strawson changed free-will debates forever with one dazzling shift of perspective. Stop staring at physics equations first, Strawson urged, and look at actual human life! Imagine someone steps hard on your hand: if they tripped accidentally, your pain fades into relief; if they stomped deliberately out of contempt, you feel fierce resentment. Gratitude, indignation, forgiveness, and adult love are 'participant reactive attitudes.' We only drop them—switching to the detached, clinical 'objective attitude'—toward toddlers or people in severe psychosis. No metaphysical treatise on determinism could—or should—persuade humanity to abandon genuine interpersonal life.",
                        primarySourceQuote = "To adopt the objective attitude to another human being is to see him, perhaps, as an object of social policy; as a subject for what, in a wide range of sense, might be called treatment; as something certainly to be taken account, perhaps precautionary account, of; to be managed or handled or cured or trained.",
                        primarySourceAuthor = "P. F. Strawson · 'Freedom and Resentment' (1962)",
                        globalContextNote = "Strawson's relational turn parallels Southern African Ubuntu and Feminist Care Ethics—grounding moral accountability in concrete webs of mutual respect and dignity rather than solitary cosmic scorekeeping.",
                        proScholarNote = "Notice Strawson's subtle distinction between 'excuses' (they tripped accidentally—still a moral adult) and 'exemptions' (severe infancy or psychosis—temporarily outside the reactive moral community altogether).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "P. F. Strawson showed that gratitude, resentment, and forgiveness aren't fragile theories waiting on physics—they are the living architecture of human mutual respect."
                    ),
                    StoryCard(
                        id = "phil_mm_c_resp_2",
                        chapterLabel = "CHAPTER II · PEREBOOM'S QUARANTINE MODEL OF JUSTICE",
                        heading = "Public Safety & Rehabilitation Without Vengeful Retribution",
                        dateStamp = "Derk Pereboom · Living Without Free Will (2001) & Free Will, Agency, and Meaning in Life (2014)",
                        narrative = "What if Hard Incompatibilists are right that nobody holds ultimate 'basic desert'—deserving pain simply for its own sake? Critics feared society would collapse into chaos. Cornell philosopher Derk Pereboom answered with the Public Health–Quarantine Model of criminal justice. When someone carries a deadly contagious virus through no ultimate fault of their own, society still has every right to isolate them safely to protect others—yet zero right to torture, humiliate, or inflict gratuitous cruelty! Similarly, a justice system without retributive vengeance protects public safety firmly while focusing intensely on rehabilitation, humane restoration, and curing the root causes of crime.",
                        primarySourceQuote = "Just as we have the right to quarantine carriers of dangerous communicable diseases, we have the right to isolate the criminally dangerous—yet with the same duty to minimize harm and restore them to community.",
                        primarySourceAuthor = "Derk Pereboom · Free Will, Agency, and Meaning in Life (2014, adapted summary of Quarantine Model)",
                        globalContextNote = "Norway's Halden Prison and modern restorative-justice courts already embody Pereboom's insights empirically—achieving roughly 20% recidivism rates compared to over 60% in harshly retributive penal systems.",
                        proScholarNote = "Critics (like Saul Smilansky and Michael Moore) press the 'Proportionality & Preventive Detention' objection: without backward-looking desert, what stops a pure quarantine state from detaining people BEFORE they commit any crime based on risk scores? Pereboom counters by embedding strict Kantian rights limits against unconvicted detention.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Rejecting ultimate libertarian free will forces society to abolish courts, empty prisons, and give up on love and personal meaning.",
                            "Hard incompatibilists like Derk Pereboom and Gregg Caruso preserve public safety, forward-looking accountability, moral education, loving relationships, and creative achievement—discarding only vengeful retributive cruelty."
                        ),
                        plainEnglishTakeaway = "Pereboom's Quarantine Model shows that rejecting vengeful cosmic desert doesn't destroy justice—it redirects law toward humane safety, rehabilitation, and root-cause prevention."
                    ),
                    StoryCard(
                        id = "phil_mm_c_resp_3",
                        chapterLabel = "CHAPTER III · ACCOUNTABILITY, EMPATHY & FORGIVENESS",
                        heading = "How Free-Will Philosophy Reshapes Everyday Moral Life",
                        dateStamp = "Contemporary Legal Philosophy & Moral Psychology",
                        narrative = "Even if philosophers never cast a unanimous vote among Compatibilism, Libertarianism, and Hard Incompatibilism, the debate transforms how we judge each other every day. Understanding how deeply genetics, trauma, neurobiology, and childhood luck shape human behavior tempers self-righteous arrogance when we succeed and cools vindictive rage when others stumble. At the same time, Strawsonian participant respect reminds us not to infantilize adults into helpless machines: forward-looking accountability—asking 'how do we repair harm and choose wiser habits tomorrow?'—honors both scientific realism and human dignity.",
                        globalContextNote = "Modern juvenile neuroscience rulings (like Roper v. Simmons, banning the juvenile death penalty) explicitly blend compatibilist accountability with developmental brain science—holding youths accountable while rejecting permanent retributive condemnation.",
                        proScholarNote = "Philosopher Bruce Waller (Against Moral Responsibility) distinguishes 'take-charge responsibility' (stepping up to fix a problem and guide your life) from 'moral-desert responsibility' (deserving suffering or smug superiority)—showing agency thrives even when smug blame shrinks.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Free-will philosophy cultivates dual wisdom: deep humility about luck and biology paired with forward-looking accountability, repair, and humane justice."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_resp_1",
                        prompt = "Order these milestones in moral responsibility and legal philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_resp_o1", "P. F. Strawson publishes 'Freedom and Resentment' centering interpersonal reactive attitudes", "1962"),
                            ChronologyEventItem("phil_mm_resp_o2", "Derk Pereboom introduces the Quarantine Model in Living Without Free Will", "2001"),
                            ChronologyEventItem("phil_mm_resp_o3", "Gregg Caruso and Pereboom expand public-health non-retributive justice frameworks", "2018")
                        ),
                        historianExplanation = "Over sixty years, responsibility theory moved from Strawson's relational breakthrough into concrete, humane public-health models of criminal justice."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_resp_2",
                        prompt = "Match each responsibility concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_mm_resp_m1", "Participant Reactive Attitudes", "Strawson's interpersonal responses—gratitude, resentment, forgiveness—constituting adult moral relationships"),
                            ConceptPair("phil_mm_resp_m2", "Objective Attitude", "Detached clinical stance treating someone solely as a system to manage, cure, or restrain"),
                            ConceptPair("phil_mm_resp_m3", "Public Health–Quarantine Model", "Pereboom's non-retributive justice framework protecting society humanely without vengeful desert")
                        ),
                        historianExplanation = "These concepts link abstract free-will debates directly to courtroom sentencing, rehabilitation, and everyday forgiveness."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_resp_3",
                        prompt = "Why did P. F. Strawson warn against adopting the detached 'objective attitude' universally toward all human beings even if determinism turned out to be true?",
                        excerpt = "\"To adopt the objective attitude to another human being is to see him... as something to be managed or handled or cured or trained.\"",
                        options = listOf(
                            "Viewing everyone purely as clinical objects to be managed would destroy adult mutual respect, genuine gratitude, friendship, and interpersonal moral life.",
                            "Strawson believed medical doctors should never use objective science to treat physical illnesses.",
                            "Strawson proved experimentally that human brains violate deterministic physics whenever people feel angry.",
                            "Strawson argued that harsh retributive torture is the only way to keep citizens polite."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Strawson showed that our reactive attitudes are woven too deeply into human fellowship and dignity to be traded away for a universal cold clinical gaze.",
                        distractorNudges = mapOf(
                            1 to "Strawson fully endorses clinical objective care where appropriate (like severe psychosis)—he warns only against universalizing it to erase adult fellowship.",
                            2 to "Strawson bypasses physics completely, arguing interpersonal moral life stands independently of metaphysical determinism.",
                            3 to "Strawson focuses on interpersonal gratitude, forgiveness, and mutual regard—never endorsing harsh vengeance."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Freedom and Resentment", "P. F. Strawson (Proceedings of the British Academy, 1962)", "One of the twentieth century's most influential essays on reactive attitudes and responsibility."),
                    HistorianSource("Free Will, Agency, and Meaning in Life", "Derk Pereboom (2014)", "Comprehensive defense of Hard Incompatibilism and the Quarantine Model of criminal justice."),
                    HistorianSource("Rejecting Retributivism: Free Will, Punishment, and Criminal Justice", "Gregg D. Caruso (2021)", "Applied public-health-quarantine blueprint for modern legal reform.")
                )
            )
        )
    )

    val module4 = HistoricalEra(
        id = "phil_mm_mod4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "Phenomenology, Existentialism & Meaning",
        subtitle = "Dasein, Radical Freedom, Bad Faith & The Absurd",
        dateRange = "1843 – Present",
        bannerResId = null,
        artifactName = "Heidegger's Being and Time, Nietzsche's Zarathustra & Camus's Sisyphus",
        artifactOrigin = "Copenhagen, Freiburg, Paris, Oxford & New York · 1843 – Present",
        artifactDescription = "Turning philosophy back toward lived human existence: Husserl's intentionality, Heidegger's Dasein, Kierkegaard and Nietzsche's crisis of meaning, Sartre's Bad Faith, Beauvoir's situated freedom, Camus's Absurd, and Nagel's synthesis.",
        lessons = listOf(
            // ── LESSON 13 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m4_phenomenology_heidegger",
                eraId = "phil_mm_mod4",
                orderInEra = 1,
                title = "Phenomenology & Heidegger's Being-in-the-World",
                subtitle = "Husserl's intentionality & epoché, Heidegger's Dasein, ready-to-hand vs. present-at-hand, thrownness & das Man",
                region = "Phenomenology & Dasein",
                dateLabel = "1900 – 1927 · Edmund Husserl & Martin Heidegger",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When you swing a hammer skillfully, do you stare at it like a detached scientist measuring wood and iron—or does your deepest contact with reality happen through lived engagement?",
                overviewSummary = "Enter twentieth-century Phenomenology: Edmund Husserl's intentionality and bracketing (epoché), followed by Martin Heidegger's revolutionary Being and Time—Dasein, ready-to-hand tools, thrownness (Geworfenheit), and authentic living beyond das Man ('the They').",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_phen_1",
                        chapterLabel = "CHAPTER I · HUSSERL'S INTENTIONALITY & EPOCHÉ",
                        heading = "Back to the Things Themselves!",
                        dateStamp = "Edmund Husserl · Logical Investigations (1900) & Ideas (1913)",
                        narrative = "Before writing theories about reality, mathematician-turned-philosopher Edmund Husserl issued a rallying cry: 'Back to the things themselves!' Founding Phenomenology—the rigorous first-person study of lived experience—Husserl revived Franz Brentano's insight of Intentionality: consciousness is NEVER an empty container locked inside your skull; consciousness is ALWAYS consciousness OF something (seeing a tree, fearing an exam, remembering a melody). Through the epoché (phenomenological bracketing), we temporarily suspend taken-for-granted assumptions so we can describe with fresh precision exactly how meaning, time, and objects appear in lived awareness.",
                        primarySourceQuote = "We must go back to the 'things themselves.'",
                        primarySourceAuthor = "Edmund Husserl · Logical Investigations (1900 – 1901)",
                        globalContextNote = "Husserl's careful first-person phenomenological method deeply influenced contemporary Cognitive Science ('neurophenomenology' pioneered by Francisco Varela) and shares analytical rigor with classical Buddhist Abhidharma maps of conscious experience.",
                        proScholarNote = "Notice that philosophical 'intentionality' (from Latin intendere, to point toward) means 'aboutness'—every belief, fear, or perception points toward an object—NOT merely 'doing something on purpose.'",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Husserl launched Phenomenology to study consciousness rigorously from the inside—showing that awareness is always relational 'aboutness' (intentionality) directed at a meaningful world."
                    ),
                    StoryCard(
                        id = "phil_mm_c_phen_2",
                        chapterLabel = "CHAPTER II · HEIDEGGER'S DASEIN & READY-TO-HAND",
                        heading = "We Dwell Inside the World Before We Theorize About It",
                        dateStamp = "Martin Heidegger · Being and Time (1927)",
                        narrative = "Husserl's brilliant student Martin Heidegger shattered Descartes' lonely spectator-mind in Being and Time (1927). We are not isolated brains staring out through skull windows at bare geometry; we are Dasein ('being-there')—beings already immersed in a meaningful world of care, tools, and projects. Grab a hammer to drive a nail: while it works smoothly, it is ready-to-hand (Zuhanden)—transparently woven into your action. Only when the hammer snaps in half do you suddenly stare at it as a detached scientific object, present-at-hand (Vorhanden). Practical lived engagement comes BEFORE detached theoretical staring.",
                        primarySourceQuote = "The less we just stare at the hammer-Thing, and the more we seize hold of it and use it, the more primordial does our relationship to it become.",
                        primarySourceAuthor = "Martin Heidegger · Being and Time, §15 (1927, trans. Macquarrie & Robinson)",
                        globalContextNote = "Heidegger's hammer analysis directly inspired Hubert Dreyfus's famous critique of early symbolic AI—and laid the philosophical bedrock for modern Embodied Cognition and user-centered design.",
                        proScholarNote = "Historians emphasize an indispensable ethical caveat alongside Heidegger's philosophical brilliance: Heidegger's shameful 1933–1934 political embrace of Nazism—and his lifelong refusal to apologize—demonstrates starkly that dazzling metaphysical genius never guarantees moral decency.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Phenomenology is just casual journaling about personal feelings with no method or relevance to science.",
                            "Husserlian and Heideggerian phenomenology is a strict structural analysis of consciousness, embodiment, and world-disclosure that transformed robotics, psychiatry, architecture, and cognitive neuroscience."
                        ),
                        plainEnglishTakeaway = "Heidegger overturned Cartesian detachment: human Dasein encounters the world first through practical, care-filled engagement ('ready-to-hand'), not as a chilly spectator."
                    ),
                    StoryCard(
                        id = "phil_mm_c_phen_3",
                        chapterLabel = "CHAPTER III · THROWNNESS, DAS MAN & AUTHENTICITY",
                        heading = "Owning Your Finite Life Beyond the Herd",
                        dateStamp = "Heidegger · Being and Time, Division II (1927)",
                        narrative = "None of us chose our century, native tongue, body, or parents—Heidegger calls this startling baseline fact Thrownness (Geworfenheit). Yet we are also constantly projecting forward into unlived possibilities. Most days, we drift comfortably inside das Man ('the They')—reading what 'one' reads, chasing what 'everyone' chases, numbing ourselves against the reality that our time is finite. Facing our own mortality squarely—'Being-toward-death'—shatters conformist autopilot and awakens Authenticity (Eigentlichkeit): taking resolute, clear-eyed ownership of the finite life uniquely yours to live.",
                        globalContextNote = "Heidegger's Being-toward-death resonates across millennia with Stoic memento mori meditations and Japanese Zen awareness of impermanence (mujō)—using finitude not for gloom, but to sharpen vivid presence.",
                        proScholarNote = "Notice Heidegger's subtle nuance: authenticity is NOT becoming a lone hermit who rejects society; Dasein is always 'Being-with' (Mitsein)—authenticity means engaging shared culture critically and owningly rather than sleeping on herd autopilot.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "We are thrown into circumstances we didn't pick, yet confronting finitude snaps us out of conformist autopilot ('the They') into authentic self-ownership."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_phen_1",
                        prompt = "Order these foundational milestones in phenomenology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_phen_o1", "Edmund Husserl publishes Logical Investigations declaring 'Back to the things themselves!'", "1900"),
                            ChronologyEventItem("phil_mm_phen_o2", "Martin Heidegger publishes Being and Time introducing Dasein and ready-to-hand tools", "1927"),
                            ChronologyEventItem("phil_mm_phen_o3", "Hubert Dreyfus applies Heideggerian lived coping to critique disembodied symbolic AI", "1972")
                        ),
                        historianExplanation = "Phenomenology grew from Husserl's intentionality into Heidegger's engaged Dasein—and eventually reshaped twentieth-century cognitive science and AI critiques."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_phen_2",
                        prompt = "Match each phenomenological concept with its exact definition.",
                        pairs = listOf(
                            ConceptPair("phil_mm_phen_m1", "Intentionality (Husserl)", "The structural fact that consciousness is always directed toward or 'about' something"),
                            ConceptPair("phil_mm_phen_m2", "Ready-to-Hand (Zuhanden)", "Encountering a tool smoothly through practical use before staring at it as a broken detached object"),
                            ConceptPair("phil_mm_phen_m3", "Thrownness & das Man", "Finding yourself cast into unchosen circumstances while tempted to drift on conformist herd autopilot")
                        ),
                        historianExplanation = "These three terms form the essential toolkit of twentieth-century phenomenology."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_phen_3",
                        prompt = "What philosophical point does Martin Heidegger's famous 'broken hammer' analysis illustrate about how human beings encounter reality?",
                        excerpt = "\"The less we just stare at the hammer-Thing, and the more we seize hold of it and use it, the more primordial does our relationship to it become.\"",
                        options = listOf(
                            "Our most basic relationship to the world is practical, purposeful engagement ('ready-to-hand'), whereas detached scientific staring at isolated physical properties ('present-at-hand') arises secondarily when smooth action breaks down.",
                            "Carpenters should never study physics or material science when building houses.",
                            "Physical hammers do not actually exist until a human stares at them through a microscope.",
                            "Descartes proved that detached mathematical staring is the only genuine form of human experience."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Heidegger flips the Cartesian hierarchy: lived, skillful coping inside a meaningful world is primary, and abstract detached objectification is a derivative lens.",
                        distractorNudges = mapOf(
                            1 to "Heidegger respects empirical science—he argues only that detached scientific measurement presupposes a prior meaningful lived world.",
                            2 to "The hammer is completely real in use; Heidegger's point is about HOW it discloses itself to our awareness.",
                            3 to "Heidegger specifically targets and overturns Descartes' spectator model of mind."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Being and Time", "Martin Heidegger (1927, trans. John Macquarrie & Edward Robinson)", "Monumental work transforming ontology through Dasein, ready-to-hand coping, and authenticity."),
                    HistorianSource("The Crisis of European Sciences and Transcendental Phenomenology", "Edmund Husserl (1936)", "Classic exposition of phenomenology, intentionality, and the lifeworld (Lebenswelt)."),
                    HistorianSource("Being-in-the-World: A Commentary on Heidegger's Being and Time", "Hubert L. Dreyfus (1991)", "Masterfully lucid commentary linking Heidegger to modern cognitive science and AI.")
                )
            ),

            // ── LESSON 14 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m4_kierkegaard_nietzsche",
                eraId = "phil_mm_mod4",
                orderInEra = 2,
                title = "Kierkegaard, Nietzsche & The Crisis of Meaning",
                subtitle = "Kierkegaard's spheres, anxiety & Leap of Faith; Nietzsche's 'Death of God', nihilism, amor fati & eternal recurrence",
                region = "Existentialism & Absurd",
                dateLabel = "1843 – 1889 · Søren Kierkegaard & Friedrich Nietzsche",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "If a demon whispered that you would have to relive this exact life—every joy and every heartbreak—countless times over without changing a syllable, would you curse him or rejoice?",
                overviewSummary = "Stand at the nineteenth-century crossroads of modern Existentialism: Søren Kierkegaard's spheres of existence, anxiety, and Leap of Faith paired with Friedrich Nietzsche's 'Death of God,' diagnosis of nihilism, eternal recurrence, and amor fati.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_kn_1",
                        chapterLabel = "CHAPTER I · KIERKEGAARD: ANXIETY & THE LEAP",
                        heading = "Becoming an Existing Individual Beyond Abstract Systems",
                        dateStamp = "Søren Kierkegaard · Copenhagen (1843 – 1844)",
                        narrative = "Walking Copenhagen's cobblestones in the 1840s, Søren Kierkegaard rebelled against Hegel's grand encyclopedic philosophy—a magnificent palace whose builder lived in a doghouse next door, forgetting the living individual! Kierkegaard mapped three spheres of human existence: the Aesthetic (chasing novelty and pleasure, ending in boredom and despair), the Ethical (building stable duty, marriage, and civic commitment), and the Religious (an intensely personal commitment beyond neat calculations). Looking over a cliff edge, you feel vertigo—not just fear of falling, but the dizzying realization you COULD jump! For Kierkegaard, anxiety is 'the dizziness of freedom,' summoning a courageous subjective Leap of Faith.",
                        primarySourceQuote = "Anxiety is the dizziness of freedom.",
                        primarySourceAuthor = "Søren Kierkegaard · The Concept of Anxiety (1844)",
                        globalContextNote = "Kierkegaard's insistence that 'truth is subjectivity'—meaning life's deepest commitments must be LIVED passionately rather than recited like cold textbook theorems—launched modern religious and secular existentialism alike.",
                        proScholarNote = "Notice Kierkegaard's sharp distinction between 'fear' (focused on a specific external threat like a bear) and 'anxiety' (Angst—objectless vertigo before our own open-ended freedom and possibility), which Heidegger and Sartre directly inherited.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Kierkegaard placed concrete individual choice at philosophy's center—showing how anxiety reveals our open freedom and pushes us beyond shallow distraction into wholehearted commitment."
                    ),
                    StoryCard(
                        id = "phil_mm_c_kn_2",
                        chapterLabel = "CHAPTER II · NIETZSCHE & THE CRISIS OF NIHILISM",
                        heading = "What Happens When Inherited Cosmic Anchors Dissolve?",
                        dateStamp = "Friedrich Nietzsche · The Gay Science (1882)",
                        narrative = "Forty years later, Friedrich Nietzsche's famous madman ran into a sunlit marketplace carrying a lantern, crying 'God is dead—and we have killed him!' Far from gloating triumphantly, Nietzsche was sounding a terrifying cultural alarm. Europe's shared transcendent foundation of objective meaning and morality had collapsed under scientific skepticism and historical critique, leaving humanity drifting toward Nihilism—the chilling suspicion that 'the highest values devalue themselves' and nothing matters. Nietzsche feared passive nihilists would shrink into conformist 'Last Men' chasing cheap comfort, urging instead courageous value-creation grounded in earthly life.",
                        primarySourceQuote = "God is dead. God remains dead. And we have killed him. How shall we comfort ourselves, the murderers of all murderers?",
                        primarySourceAuthor = "Friedrich Nietzsche · The Gay Science, §125 (1882)",
                        globalContextNote = "Nietzsche's warning about passive 'Last Man' comfort—blinking contentedly amid endless trivial entertainment—feels eerily prophetic in an age of algorithmic distraction and meaning-crisis debates.",
                        proScholarNote = "Scholars (Walter Kaufmann, Brian Leiter) demolished the notorious distortion forged by Nietzsche's antisemitic sister Elisabeth Förster-Nietzsche after his collapse: Nietzsche openly despised German nationalism and antisemitism, aiming his Übermensch ideal at cultural self-overcoming rather than racial supremacy.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Friedrich Nietzsche was a nihilist who preached that life is meaningless and nothing matters.",
                            "Nietzsche saw nihilism as a dangerous spiritual DISEASE to be diagnosed and OVERCOME—his entire project aimed at fierce, joyful affirmation of earthly life and creative value-making."
                        ),
                        plainEnglishTakeaway = "Nietzsche's 'Death of God' diagnosed Europe's looming crisis of nihilism—challenging modern individuals not to collapse into apathy, but to forge life-affirming values courageously."
                    ),
                    StoryCard(
                        id = "phil_mm_c_kn_3",
                        chapterLabel = "CHAPTER III · ETERNAL RECURRENCE & AMOR FATI",
                        heading = "The Ultimate Litmus Test for Affirming Your Life",
                        dateStamp = "Nietzsche · The Gay Science §341 & Ecce Homo (1882 – 1888)",
                        narrative = "How can you test whether you truly affirm earthly life rather than secretly resenting it? In The Gay Science (§341), Nietzsche unveiled 'The Greatest Weight': imagine a demon stealing into your loneliest night and announcing you must relive this exact life—every triumph, every humiliating blunder, every spider and moonlight beam—in identical sequence eternally! Would you gnash your teeth in horror, or answer 'You are a god and never have I heard anything more divine'? Paired with Amor Fati ('love of fate'—embracing necessity rather than merely tolerating it), eternal recurrence is an existential compass demanding we live so wholeheartedly we would gladly will our choices again forever.",
                        primarySourceQuote = "My formula for greatness in a human being is amor fati: that one wants nothing to be different, not forward, not backward, not in all eternity. Not merely bear what is necessary... but love it.",
                        primarySourceAuthor = "Friedrich Nietzsche · Ecce Homo (1888)",
                        globalContextNote = "Nietzsche's Amor Fati explicitly echoes Roman Stoics Epictetus and Marcus Aurelius—yet transforms calm Stoic endurance into passionate artistic affirmation of joy AND tragic struggle together.",
                        proScholarNote = "Most contemporary Nietzsche scholars read Eternal Recurrence primarily as an existential-psychological test of life-affirmation rather than a literal cosmological physics hypothesis—though Nietzsche also toyed with cyclical physics in unpublished notebooks.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "Nietzsche's Eternal Recurrence and Amor Fati challenge us to craft lives so deeply affirmed that we would embrace reliving them without regret."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_kn_1",
                        prompt = "Order these nineteenth-century existential milestones chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_kn_o1", "Kierkegaard publishes Either/Or and The Concept of Anxiety on spheres of life and freedom", "1843 – 1844"),
                            ChronologyEventItem("phil_mm_kn_o2", "Nietzsche publishes The Gay Science introducing the Madman and Eternal Recurrence", "1882"),
                            ChronologyEventItem("phil_mm_kn_o3", "Nietzsche articulates Amor Fati in Ecce Homo as his formula for life-affirmation", "1888")
                        ),
                        historianExplanation = "Kierkegaard (the father of religious existentialism) and Nietzsche (the prophet of secular value-creation) jointly laid the nineteenth-century bedrock of modern existential philosophy."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_kn_2",
                        prompt = "Match each Kierkegaardian or Nietzschean concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_mm_kn_m1", "Anxiety (Kierkegaard)", "The 'dizziness of freedom' felt when confronting our open-ended personal possibilities"),
                            ConceptPair("phil_mm_kn_m2", "Eternal Recurrence", "Nietzsche's existential test asking whether you could affirm reliving your exact life endlessly"),
                            ConceptPair("phil_mm_kn_m3", "Amor Fati", "Wholehearted, joyful love of fate—embracing necessity creatively rather than merely enduring it")
                        ),
                        historianExplanation = "These concepts capture existentialism's fierce demand that philosophy transform how we actually inhabit our lives."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_kn_3",
                        prompt = "What exact cultural crisis was Friedrich Nietzsche diagnosing through his famous 1882 Madman parable proclaiming 'God is dead'?",
                        excerpt = "\"God is dead. God remains dead. And we have killed him. How shall we comfort ourselves, the murderers of all murderers?\"",
                        options = listOf(
                            "The destabilizing collapse of Europe's traditional transcendent anchor for meaning and morality—threatening widespread nihilism unless humanity creates life-affirming values.",
                            "A celebration that human beings no longer need any values, art, purpose, or ethical standards whatsoever.",
                            "A literal astronomical claim that an ancient deity died inside a physical galaxy.",
                            "A demand that citizens surrender personal conscience to conformist nationalist politics."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Nietzsche's Madman is terrified rather than smug: losing shared transcendent foundations risks sliding into hollow nihilism and shallow 'Last Man' conformity unless we confront meaning creatively.",
                        distractorNudges = mapOf(
                            1 to "Nietzsche urgently warned AGAINST nihilistic valuelessness—his mission was overcoming nihilism through creative affirmation.",
                            2 to "The parable is a cultural-philosophical diagnosis of Western modernity's lost metaphysical anchor, not literal astronomy.",
                            3 to "Nietzsche fiercely mocked herd conformity and German nationalism alike."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Concept of Anxiety & Either/Or", "Søren Kierkegaard (1843 – 1844)", "Foundational texts of individual existence, spheres of life, and freedom's vertigo."),
                    HistorianSource("The Gay Science", "Friedrich Nietzsche (1882, trans. Walter Kaufmann)", "Primary source for the Madman parable, Amor Fati, and Eternal Recurrence."),
                    HistorianSource("Nietzsche: Philosopher, Psychologist, Antichrist", "Walter Kaufmann (1950 / 4th ed. 1974)", "Landmark study rescuing Nietzsche from Nazi distortions and illuminating self-overcoming.")
                )
            ),

            // ── LESSON 15 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m4_sartre_beauvoir_camus",
                eraId = "phil_mm_mod4",
                orderInEra = 3,
                title = "Sartre, Beauvoir & Camus: Freedom, Bad Faith & The Absurd",
                subtitle = "Existence precedes essence, mauvaise foi, Beauvoir's situated freedom & Camus's Myth of Sisyphus",
                region = "Existentialism & Absurd",
                dateLabel = "1942 – 1947 · Paris · Sartre, Simone de Beauvoir & Albert Camus",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "When a café waiter plays 'the waiter' so mechanically that he pretends he has no choice—and when the universe stays silent before our cry for cosmic meaning—how do we live with lucid dignity?",
                overviewSummary = "Step into postwar Paris's legendary cafés: Jean-Paul Sartre's 'existence precedes essence' and Bad Faith (mauvaise foi), Simone de Beauvoir's Ethics of Ambiguity and situated mutual freedom, and Albert Camus's lucid revolt against the Absurd in The Myth of Sisyphus.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_sbc_1",
                        chapterLabel = "CHAPTER I · SARTRE: EXISTENCE PRECEDES ESSENCE & BAD FAITH",
                        heading = "Condemned to Be Free",
                        dateStamp = "Jean-Paul Sartre · Being and Nothingness (1943) & Existentialism Is a Humanism (1946)",
                        narrative = "A paper-knife is manufactured from a pre-written blueprint: its essence (purpose) comes BEFORE its existence. Human beings, declared Jean-Paul Sartre, are the exact reverse: existence precedes essence! First we show up in the world; only through our choices and actions do we sculpt who we become. We are 'condemned to be free'—even refusing to choose is itself a choice! When that radical responsibility feels unbearable, we slip into Bad Faith (mauvaise foi): self-deception like Sartre's over-rehearsed Parisian café waiter who pretends he is merely a mechanical 'waiter-thing' with zero freedom to step outside his social script.",
                        primarySourceQuote = "Man is nothing else but what he makes of himself. Such is the first principle of existentialism.",
                        primarySourceAuthor = "Jean-Paul Sartre · Existentialism Is a Humanism (1946)",
                        globalContextNote = "Sartre's radical freedom emerged directly from the moral crucible of Nazi-occupied France, where ordinary citizens faced stark choices between collaboration, passive evasion, and Resistance.",
                        proScholarNote = "Notice Bad Faith runs in TWO directions: pretending you are a fixed object with zero freedom ('I had no choice, that's just my job') AND pretending you are pure weightless fantasy completely detached from your actual past facts ('facticity').",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Sartre insists humans have no pre-stamped blueprint—we author ourselves through action, while Bad Faith tempts us to hide behind social roles and excuses."
                    ),
                    StoryCard(
                        id = "phil_mm_c_sbc_2",
                        chapterLabel = "CHAPTER II · SIMONE DE BEAUVOIR: SITUATED FREEDOM & AMBIGUITY",
                        heading = "Why No One Is Truly Free Alone",
                        dateStamp = "Simone de Beauvoir · The Ethics of Ambiguity (1947) & The Second Sex (1949)",
                        narrative = "Early Sartre sometimes overstated freedom as if a shackled prisoner or impoverished worker possessed the exact same open choices as a wealthy Parisian professor. Simone de Beauvoir revolutionized existentialism in The Ethics of Ambiguity (1947) and The Second Sex (1949) with Situated Freedom: freedom is always embodied inside concrete social, economic, and gender constraints ('One is not born, but rather becomes, a woman'). Even deeper, Beauvoir solved existentialism's ethics riddle: my own freedom depends on an open future recognized by OTHER free people—so 'to will oneself free is also to will others free.'",
                        primarySourceQuote = "To will oneself free is also to will others free.",
                        primarySourceAuthor = "Simone de Beauvoir · The Ethics of Ambiguity (1947)",
                        globalContextNote = "Beauvoir's situated freedom bridged existentialism with feminist philosophy, anti-colonial thought (Frantz Fanon), and Amartya Sen's Capabilities Approach—proving genuine liberty requires dismantling oppressive structures, not just internal willpower.",
                        proScholarNote = "In The Ethics of Ambiguity, Beauvoir diagnoses recurring flight-from-freedom archetypes—the 'Sub-man' (apathy), the 'Serious Man' (worshipping ready-made external idols), and the 'Adventurer' (using others as toys)—contrasting them with genuine ethical solidarity.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Simone de Beauvoir grounded existentialism in real-world justice—showing freedom is situated inside social conditions and can only flourish by advancing the freedom of others."
                    ),
                    StoryCard(
                        id = "phil_mm_c_sbc_3",
                        chapterLabel = "CHAPTER III · ALBERT CAMUS: THE ABSURD & SISYPHUS",
                        heading = "Lucid Revolt Under a Silent Sky",
                        dateStamp = "Albert Camus · The Myth of Sisyphus (1942)",
                        narrative = "In 1942, Franco-Algerian writer Albert Camus opened The Myth of Sisyphus with philosophy's starkest question: judging whether life is worth living. The Absurd, Camus carefully clarifies, is NOT simply that the universe is meaningless—it is the aching COLLISION between our passionate human hunger for clear cosmic meaning and the universe's unreasonable silence! Camus rejects two false escapes: physical despair AND 'philosophical suicide' (pretending certainty through blind dogma). Instead, he holds up Sisyphus, condemned by the gods to roll a boulder up a mountain forever only to watch it tumble back down. Refusing despair, Sisyphus embraces lucid revolt, passion, and solidarity: 'One must imagine Sisyphus happy.'",
                        primarySourceQuote = "The struggle itself toward the heights is enough to fill a man's heart. One must imagine Sisyphus happy.",
                        primarySourceAuthor = "Albert Camus · The Myth of Sisyphus (1942, trans. Justin O'Brien)",
                        globalContextNote = "Camus later extended lucid revolt from solitary Sisyphus to collective humanitarian solidarity in The Plague (1947) and The Rebel (1951)—insisting we fight suffering and injustice fiercely without becoming ideological tyrants.",
                        proScholarNote = "Philosopher Thomas Nagel ('The Absurd', 1971) later refined Camus: absurdity actually arises WITHIN ourselves—from our ironic capacity to care deeply about today's projects while stepping back to view our tiny speck from a cosmic vantage point where nothing looks permanently grand.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Existentialism and Camus's Absurdism are gloomy philosophies preaching depression, selfishness, and giving up on life.",
                            "Sartre called existentialism a philosophy of 'optimistic toughness,' Beauvoir built an ethic of mutual liberation, and Camus celebrated sunlit joy, solidarity, and lucid courage in the face of uncertainty."
                        ),
                        plainEnglishTakeaway = "Camus defines the Absurd as the clash between human longing for meaning and cosmic silence—answering not with despair or dogma, but with lucid revolt, joy, and solidarity."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_sbc_1",
                        prompt = "Order these classic French existentialist and absurdist works chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_sbc_o1", "Albert Camus publishes The Myth of Sisyphus analyzing the Absurd and lucid revolt", "1942"),
                            ChronologyEventItem("phil_mm_sbc_o2", "Jean-Paul Sartre publishes Being and Nothingness dissecting radical freedom and Bad Faith", "1943"),
                            ChronologyEventItem("phil_mm_sbc_o3", "Simone de Beauvoir publishes The Ethics of Ambiguity grounding mutual situated freedom", "1947")
                        ),
                        historianExplanation = "Within five extraordinary years around World War II, Camus, Sartre, and Beauvoir reshaped global literature, ethics, and philosophy of human freedom."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_sbc_2",
                        prompt = "Match each postwar French existentialist concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_mm_sbc_m1", "Bad Faith (Mauvaise Foi)", "Sartre's diagnosis of self-deception—pretending social roles or excuses erase your real freedom"),
                            ConceptPair("phil_mm_sbc_m2", "Situated Freedom (Beauvoir)", "Real embodied liberty shaped by social structures and requiring the parallel liberation of others"),
                            ConceptPair("phil_mm_sbc_m3", "The Absurd (Camus)", "The collision between humanity's deep hunger for ultimate clarity and the universe's silence")
                        ),
                        historianExplanation = "Sartre, Beauvoir, and Camus turned abstract ontology into a living manual for honest agency, solidarity, and courage."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_sbc_3",
                        prompt = "How did Simone de Beauvoir's The Ethics of Ambiguity advance and correct early Sartrean existentialism?",
                        excerpt = "\"To will oneself free is also to will others free.\"",
                        options = listOf(
                            "She recognized that freedom is always situated inside real material and social constraints—and argued authentic personal freedom is morally inseparable from fighting for the liberation of others.",
                            "She argued that human essence comes strictly before existence through rigid biological destiny.",
                            "She rejected all political and social activism in favor of solitary meditation apart from society.",
                            "She claimed oppressed people already enjoy completely identical freedom to their oppressors through willpower alone."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Beauvoir kept existentialism's core agency while anchoring it in embodied social reality and ethical solidarity—proving authentic freedom cannot thrive on the oppression of others.",
                        distractorNudges = mapOf(
                            1 to "Beauvoir famously rejected biological essentialism in The Second Sex ('One is not born, but rather becomes, a woman').",
                            2 to "Beauvoir championed deeply engaged political, feminist, and ethical solidarity.",
                            3 to "That was the exact overstatement of early Sartrean 'absolute freedom' that Beauvoir's situated freedom corrected."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Existentialism Is a Humanism & Being and Nothingness", "Jean-Paul Sartre (1943 / 1946)", "Foundational texts of 'existence precedes essence' and Bad Faith."),
                    HistorianSource("The Ethics of Ambiguity", "Simone de Beauvoir (1947, trans. Bernard Frechtman)", "Landmark existential ethics of situated freedom and mutual liberation."),
                    HistorianSource("The Myth of Sisyphus", "Albert Camus (1942, trans. Justin O'Brien)", "Classic philosophical essay on the Absurd, revolt, and imagining Sisyphus happy.")
                )
            ),

            // ── LESSON 16 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m4_reality_meaning_capstone",
                eraId = "phil_mm_mod4",
                orderInEra = 4,
                title = "Constructing a Worldview: Metaphysics in Everyday Life",
                subtitle = "Thomas Nagel's View from Nowhere, Susan Wolf's Meaning in Life & living with metaphysical humility",
                region = "Existentialism & Absurd",
                dateLabel = "1986 – Present · Nagel, Wolf & Metaphysical Synthesis",
                readMinutes = 6,
                xpReward = 175,
                hookQuestion = "How can you hold together two radically different truths—that you are a tiny temporary cluster of atoms in a vast universe AND a conscious, responsible author of a deeply meaningful life?",
                overviewSummary = "Synthesize all sixteen lessons into a livable worldview: Thomas Nagel's The View from Nowhere, Susan Wolf's Meaning in Life (subjective passion meeting objective worth), and practicing epistemic and metaphysical humility in everyday life.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_cap_1",
                        chapterLabel = "CHAPTER I · THOMAS NAGEL'S 'THE VIEW FROM NOWHERE'",
                        heading = "Holding Subjective Reality and Objective Science Together",
                        dateStamp = "Thomas Nagel · The View from Nowhere (1986)",
                        narrative = "Across sixteen lessons—from Parmenides and the Block Universe to Qualia, Free Will, and Sisyphus—one single grand tension has pulsed beneath every puzzle. In The View from Nowhere (1986), Thomas Nagel gave it its immortal name: human beings inhabit TWO irreducible perspectives simultaneously! From the objective 'view from nowhere,' we step outside ourselves to map physics, neurons, spacetime, and causal laws impartially. Yet from the subjective 'view from here,' we experience vivid qualia, love, moral choice, and the weight of living one finite life. Wisdom refuses to erase either perspective—learning instead to live honestly inside their creative tension.",
                        primarySourceQuote = "This book is about a single problem: how to combine the perspective of a particular person inside the world with an objective view of that same world, the person and his viewpoint included.",
                        primarySourceAuthor = "Thomas Nagel · The View from Nowhere (1986)",
                        globalContextNote = "Nagel's dual-perspective synthesis mirrors Buddhist Nāgārjuna's Two Truths doctrine (conventional lived reality alongside ultimate analysis) and Wilfrid Sellars's famous bridge between the 'Manifest Image' and the 'Scientific Image' of humanity.",
                        proScholarNote = "Wilfrid Sellars ('Philosophy and the Scientific Image of Man', 1962) defined philosophy's highest mission as achieving 'stereoscopic vision'—fusing scientific explanation and lived human agency into one coherent depth-perceived picture.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Thomas Nagel shows that philosophy's grandest puzzles spring from our unique ability to hold both a vivid first-person inner life and an objective cosmic view at once."
                    ),
                    StoryCard(
                        id = "phil_mm_c_cap_2",
                        chapterLabel = "CHAPTER II · SUSAN WOLF'S FORMULA FOR MEANING IN LIFE",
                        heading = "Where Subjective Attraction Meets Objective Attractiveness",
                        dateStamp = "Susan Wolf · Meaning in Life and Why It Matters (2010)",
                        narrative = "After studying cosmic vastness, determinism, and Camus's Absurd, what actually makes a concrete human life meaningful? Philosopher Susan Wolf (2010) proposed a luminous, down-to-earth formula: 'Meaning arises when subjective attraction meets objective attractiveness.' Imagine a bored billionaire dutifully funding great hospitals while feeling hollow inside—objective worth WITHOUT subjective passion feels alienated. Now picture 'The Blob' happily spending fifty years counting blades of grass or scrolling endless feeds—subjective excitement WITHOUT genuine worth feels thin. Meaningful lives unite passionate personal engagement with projects of real worth beyond our own tiny ego: love, craft, discovery, beauty, and justice.",
                        primarySourceQuote = "Meaning arises when subjective attraction meets objective attractiveness.",
                        primarySourceAuthor = "Susan Wolf · Meaning in Life and Why It Matters (2010)",
                        globalContextNote = "Wolf's bipartite model bridges Aristotle's eudaimonia, Viktor Frankl's logotherapy, Simone de Beauvoir's engaged freedom, and contemporary positive psychology—explaining why neither pure hedonism nor joyless martyrdom fulfills us.",
                        proScholarNote = "Wolf's 'Fitting Fulfillment View' notably distinguishes a MEANINGFUL life from both a purely HAPPY life (which can be comfortable yet shallow) and a purely MORALLY SAINTLY life (which can neglect art, friendship, and curiosity).",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Unless a project lasts literally forever on a cosmic scale, nothing you do in a finite human life can have genuine meaning.",
                            "As Susan Wolf and Thomas Nagel argue, a symphony's beauty or saving a friend's life does not need to last a trillion years to matter deeply right now—scale and permanence are not prerequisites for real value."
                        ),
                        plainEnglishTakeaway = "Susan Wolf anchors meaning in everyday reach: passionately loving and actively contributing to projects, people, and truths genuinely worth caring about."
                    ),
                    StoryCard(
                        id = "phil_mm_c_cap_3",
                        chapterLabel = "CHAPTER III · LIVING WITH METAPHYSICAL HUMILITY",
                        heading = "Four Pillars of an Examined Worldview",
                        dateStamp = "Capstone Synthesis · Metaphysics, Mind & Reality",
                        narrative = "You now command the great map of reality and mind. Let four disciplined habits guide your worldview going forward: (1) Ontological Clarity—ask what our best evidence and logic genuinely commit us to believing exists; (2) Wonder at Consciousness—honor first-person sentience across humans and animals without falling for supernatural shortcuts or shallow chatbot illusions; (3) Compassionate Accountability—pair deep humility about causal luck with forward-looking responsibility and humane justice; and (4) Engaged Meaning—reject Bad Faith and passive nihilism by uniting passionate craft with solidarity in a finite world.",
                        globalContextNote = "From Elea, Isfahan, and Nalanda to The Hague, Copenhagen, and Paris, metaphysics proves its worth not by handing down closed dogmas, but by widening our wonder, sharpening our honesty, and deepening our humanity.",
                        proScholarNote = "Combining Sellars's stereoscopic vision, Nagel's dual-standpoint realism, Strawsonian interpersonal dignity, and Wolf's fitting fulfillment gives every reflective citizen a resilient philosophical compass for the twenty-first century.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "An examined worldview unites scientific rigor, wonder at consciousness, compassionate accountability, and passionate engagement with worthwhile projects."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_cap_1",
                        prompt = "Order these contemporary philosophical syntheses chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_cap_o1", "Wilfrid Sellars defines philosophy as fusing the Manifest and Scientific Images", "1962"),
                            ChronologyEventItem("phil_mm_cap_o2", "Thomas Nagel publishes The View from Nowhere reconciling subjectivity and objectivity", "1986"),
                            ChronologyEventItem("phil_mm_cap_o3", "Susan Wolf publishes Meaning in Life and Why It Matters uniting passion and worth", "2010")
                        ),
                        historianExplanation = "Sellars (1962), Nagel (1986), and Wolf (2010) weave metaphysics, science, consciousness, and existential value into a coherent modern humanistic synthesis."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_cap_2",
                        prompt = "Match each capstone worldview concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_mm_cap_m1", "The View from Nowhere (Nagel)", "Holding both our vivid first-person inner standpoint and an impartial objective scientific perspective"),
                            ConceptPair("phil_mm_cap_m2", "Fitting Fulfillment (Susan Wolf)", "Meaning arises when active subjective passion engages projects of genuine objective worth"),
                            ConceptPair("phil_mm_cap_m3", "Stereoscopic Vision (Sellars)", "Integrating our lived human Manifest Image with our empirical Scientific Image without erasing either")
                        ),
                        historianExplanation = "Together these three frameworks unify all four modules of Metaphysics, Mind & Reality."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_cap_3",
                        prompt = "In Susan Wolf's Meaning in Life and Why It Matters, why are BOTH 'Sisyphus Fulfilled' (counting blades of grass blissfully) and a 'Bored Philanthropist' missing full meaning?",
                        excerpt = "\"Meaning arises when subjective attraction meets objective attractiveness.\"",
                        options = listOf(
                            "Full meaning requires BOTH active subjective engagement AND projects of genuine objective worth—blissful grass-counting lacks worth beyond ego, while joyless philanthropy lacks genuine personal engagement.",
                            "Wolf argues that only professional philosophers or billionaires can ever live meaningful lives.",
                            "Wolf claims subjective passion is irrelevant so long as someone obeys impersonal civic duties grimly.",
                            "Wolf insists that any activity feels equally meaningful simply because someone enjoys doing it."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Wolf's hybrid 'Fitting Fulfillment' account bridges pure subjectivism ('anything you enjoy counts') and joyless objectivism ('duty without heart'), grounding meaning in loving what is genuinely worthy.",
                        distractorNudges = mapOf(
                            1 to "Wolf emphasizes everyday meaning accessible to anyone—parenting, friendships, craftsmanship, music, community care, and learning.",
                            2 to "That fails Wolf's subjective-attraction requirement, producing alienation rather than fulfillment.",
                            3 to "Pure subjectivism fails Wolf's grass-counter / 'Blob' test—genuine worth beyond bare sensation still matters."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The View from Nowhere", "Thomas Nagel (1986)", "Masterwork uniting metaphysics, consciousness, free will, and meaning across subjective and objective perspectives."),
                    HistorianSource("Meaning in Life and Why It Matters", "Susan Wolf (2010)", "Accessible, celebrated defense of the Fitting Fulfillment theory of life's meaning."),
                    HistorianSource("Philosophy and the Scientific Image of Man", "Wilfrid Sellars (1962)", "Classic blueprint for stereoscopic vision integrating science and human agency.")
                )
            )
        )
    )
}

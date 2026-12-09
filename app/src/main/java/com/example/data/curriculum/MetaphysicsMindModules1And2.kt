package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object MetaphysicsMindModules1And2 {

    val module1 = HistoricalEra(
        id = "phil_mm_mod1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "Ontology, Being & Identity",
        subtitle = "Universals, Persistence, Time & First Causes",
        dateRange = "c. 480 BCE – Present",
        bannerResId = null,
        artifactName = "Parmenides' Poem, Aristotle's Metaphysics & Block Spacetime",
        artifactOrigin = "Elea, Athens, Oxford, Princeton & Global Philosophy · c. 480 BCE – Present",
        artifactDescription = "What fundamentally exists, how objects and persons endure through constant change, whether time really flows, and why there is something rather than nothing.",
        lessons = listOf(
            // ── LESSON 1 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m1_being_universals",
                eraId = "phil_mm_mod1",
                orderInEra = 1,
                title = "What Exists? Being, Substance & The Problem of Universals",
                subtitle = "Parmenides vs. Heraclitus, Plato's Forms vs. Aristotle's hylomorphism, Realism vs. Nominalism & Quine",
                region = "Ontology & Universals",
                dateLabel = "c. 480 BCE – 1948 · Parmenides to Quine",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Do abstract things like the number seven, redness, or justice genuinely exist—or are they just human labels attached to shifting physical particulars?",
                overviewSummary = "Explore ontology's foundational clashes: Parmenides' unchanging Being versus Heraclitus's flux, Plato's Forms versus Aristotle's hylomorphism, medieval Realism versus Nominalism, and Quine's criterion of ontological commitment.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_bu_1",
                        chapterLabel = "CHAPTER I · PARMENIDES VS. HERACLITUS",
                        heading = "Unchanging Being Collides with Ceaseless Flux",
                        dateStamp = "Elea & Ephesus · c. 500 – 480 BCE",
                        narrative = "Ontology—the philosophical study of what fundamentally exists—erupted around 500 BCE from an electrifying Greek showdown. In Ephesus, Heraclitus declared reality is eternal fire and ceaseless flux: 'you cannot step twice into the same river' because fresh waters constantly flow over you. In southern Italy, Parmenides of Elea answered with sheer deductive audacity. Nothingness cannot even be thought or spoken; therefore change and motion—which require something coming from nothing—are sensory illusions. True Being is single, timeless, and indivisible.",
                        primarySourceQuote = "What is is ungenerated and imperishable, whole, single-limbed, steadfast, and complete.",
                        primarySourceAuthor = "Parmenides · On Nature, Fragment B8 (c. 480 BCE)",
                        globalContextNote = "The Being-versus-Flux tension independently mirrored classical India's debate between Advaita Vedānta's unchanging Brahman and Buddhism's doctrine of universal impermanence (anicca).",
                        proScholarNote = "Modern metaphysicians note that Parmenides' logic directly prefigures eternalist 'block-universe' physics, while Heraclitus anticipates process philosophy (Alfred North Whitehead) and quantum field fluctuations.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Ontology began with a radical fork: is deep reality timeless and unchanging (Parmenides), or is reality built out of constant process and change (Heraclitus)?"
                    ),
                    StoryCard(
                        id = "phil_mm_c_bu_2",
                        chapterLabel = "CHAPTER II · PLATO'S FORMS VS. ARISTOTLE'S HYLOMORPHISM",
                        heading = "Where Does the Pattern of a Thing Live?",
                        dateStamp = "Athens · Plato (c. 380 BCE) & Aristotle (c. 340 BCE)",
                        narrative = "How can two different oak trees both be oaks while their leaves fall and rot? Plato solved the riddle by splitting reality into two realms: imperfect shifting physical copies down here, and perfect, eternal Forms—like Circularity, Justice, and Oakness—existing independently in a timeless intelligible realm. His student Aristotle brought form back down to earth with hylomorphism (from hylē, matter, and morphē, form). An oak tree is a unified compound of living wood (matter) organized by its active biological blueprint (form)—never floating apart in a heavenly warehouse.",
                        primarySourceQuote = "There is a science which investigates being as being and the attributes which belong to this in virtue of its own nature.",
                        primarySourceAuthor = "Aristotle · Metaphysics, Book IV.1 (c. 340 BCE)",
                        globalContextNote = "Raphael's Renaissance fresco The School of Athens immortalizes this exact split: Plato points skyward toward transcendent Forms while Aristotle gestures palm-down toward embodied substances.",
                        proScholarNote = "Aristotle's 'Third Man Argument' (originally noted in Plato's Parmenides) exposed an infinite regress in separated Forms—yet Platonic realism still thrives today among mathematicians who view numbers and sets as mind-independent.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Metaphysics is about ghosts, crystals, or mystical speculation completely disconnected from science.",
                            "In philosophy, metaphysics rigorously investigates the deepest structural categories science itself relies on—existence, properties, laws of nature, space, time, causation, and identity."
                        ),
                        plainEnglishTakeaway = "Plato placed universal patterns in a transcendent realm of Forms; Aristotle embedded form directly inside physical matter through hylomorphism."
                    ),
                    StoryCard(
                        id = "phil_mm_c_bu_3",
                        chapterLabel = "CHAPTER III · UNIVERSALS, NOMINALISM & QUINE",
                        heading = "What Does Our Best Science Commit Us to Believing Exists?",
                        dateStamp = "Ockham (c. 1320) to W. V. O. Quine (1948)",
                        narrative = "Medieval and modern thinkers turned Plato versus Aristotle into the Problem of Universals. Realists insist shared properties like 'redness' or 'negative charge' are real repeatable entities. Nominalists—championed by William of Ockham and his famous Razor ('do not multiply entities beyond necessity')—reply that only concrete individual particulars exist; 'redness' is merely a shared name. In 1948, Harvard logician W. V. O. Quine revolutionized ontology in 'On What There Is': translate our best scientific theories into formal logic, and 'to be is to be the value of a bound variable.'",
                        primarySourceQuote = "To be assumed as an entity is, purely and simply, to be reckoned as the value of a variable.",
                        primarySourceAuthor = "W. V. O. Quine · 'On What There Is' (1948)",
                        globalContextNote = "Classical Indian Nyāya-Vaiśeṣika realists vigorously defended real universals (sāmānya), while Buddhist nominalists like Dignāga argued universals are mere mental exclusions (apoha).",
                        proScholarNote = "Quine and Hilary Putnam's 'Indispensability Argument' uses Quine's criterion to defend mathematical realism: because physics indispensably quantifies over numbers and wavefunctions, rejecting mathematical objects undercuts science itself.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Nominalism trims abstract universals with Ockham's Razor, while Quine tests what exists by asking which entities our best scientific theories cannot do without."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_bu_1",
                        prompt = "Order these milestones in Western ontology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_bu_o1", "Parmenides and Heraclitus clash over unchanging Being versus constant flux", "c. 480 BCE"),
                            ChronologyEventItem("phil_mm_bu_o2", "Aristotle develops hylomorphism in the Metaphysics to unite matter and form", "c. 340 BCE"),
                            ChronologyEventItem("phil_mm_bu_o3", "W. V. O. Quine defines ontological commitment in 'On What There Is'", "1948")
                        ),
                        historianExplanation = "Ontology evolved from Presocratic puzzles over Being and flux to Aristotle's matter-form substances and Quine's twentieth-century logical criterion of existence."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_bu_2",
                        prompt = "Match each foundational ontological concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_mm_bu_m1", "Hylomorphism", "Aristotle's doctrine that concrete objects are unified compounds of matter and form"),
                            ConceptPair("phil_mm_bu_m2", "Nominalism", "The view that only individual particulars exist and abstract universals are merely names or concepts"),
                            ConceptPair("phil_mm_bu_m3", "Quine's Ontological Commitment", "A theory commits us to the existence of whatever entities its bound logical variables must range over")
                        ),
                        historianExplanation = "Hylomorphism, Nominalism, and Quinean commitment give philosophers precise tools for deciding what belongs in reality's basic inventory."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_bu_3",
                        prompt = "What philosophical test does W. V. O. Quine introduce with his slogan 'to be is to be the value of a bound variable'?",
                        excerpt = "\"To be assumed as an entity is, purely and simply, to be reckoned as the value of a variable.\"",
                        options = listOf(
                            "Instead of guessing by intuition, we determine what a theory claims exists by formalizing it in logic and checking which entities its quantifiers must range over for the theory to be true.",
                            "Nothing exists in the physical universe unless a mathematician assigns it an algebraic letter on a chalkboard.",
                            "Only invisible Platonic Forms can serve as values of logical variables, while physical bodies cannot.",
                            "Philosophers should abandon formal logic completely because ordinary language settles every metaphysical debate."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Quine turned vague arguments about 'what exists' into a disciplined test: accept the ontological commitments indispensable to our best, logically regimented scientific theories.",
                        distractorNudges = mapOf(
                            1 to "Quine's criterion measures what a theory COMMITS us to believing exists—not that notation magically creates reality.",
                            2 to "Variables can range over electrons, planets, or numbers; Quine himself favored sparse physicalism and only reluctantly admitted mathematical sets.",
                            3 to "Quine explicitly relies on first-order predicate logic precisely because ordinary speech is ambiguous about existence."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Metaphysics", "Aristotle (c. 340 BCE, trans. C. D. C. Reeve)", "Foundational treatise defining first philosophy, substance, and hylomorphism."),
                    HistorianSource("From a Logical Point of View ('On What There Is')", "W. V. O. Quine (1948 / 1953)", "Landmark essay establishing modern analytic ontological commitment."),
                    HistorianSource("Metaphysics: A Contemporary Introduction", "Michael J. Loux & Thomas M. Crisp (4th ed. 2017)", "Standard scholarly guide to universals, realism, nominalism, and substance.")
                )
            ),

            // ── LESSON 2 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m1_persistence_identity",
                eraId = "phil_mm_mod1",
                orderInEra = 2,
                title = "The Ship of Theseus & Personal Identity Over Time",
                subtitle = "Material constitution, Locke's memory criterion vs. Animalism, Parfit's Teletransporter & Buddhist Anattā",
                region = "Identity & Time",
                dateLabel = "c. 100 CE – 1984 · Plutarch, Locke, Parfit & Anattā",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If a teletransporter scans your brain down to the last atom, destroys your body on Earth, and prints an exact twin on Mars with all your memories—did you travel, or did you die?",
                overviewSummary = "Unravel persistence across time: the Ship of Theseus and Leibniz's Law, John Locke's psychological continuity versus Eric Olson's Animalism, Derek Parfit's Teletransportation and Fission cases, and Buddhist Anattā.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_id_1",
                        chapterLabel = "CHAPTER I · THE SHIP OF THESEUS & LEIBNIZ'S LAW",
                        heading = "When Every Plank Changes, Which Ship Is the Original?",
                        dateStamp = "Plutarch (c. 100 CE) & Thomas Hobbes (1655)",
                        narrative = "Plutarch preserved antiquity's sharpest persistence puzzle: as the Athenian hero Theseus's wooden ship rots at harbor, carpenters replace every plank one by one until zero original timber remains. Is it still the same ship? Thomas Hobbes sharpened the knife in 1655: suppose a scavenger collects every discarded original plank and reassembles a second ship beside the harbor. By Leibniz's Law of the Indiscernibility of Identicals, two distinct objects cannot both be identical to one original ship—exposing the deep rift between material composition and functional continuity.",
                        primarySourceQuote = "The ship wherein Theseus and the youth of Athens returned had thirty oars, and was preserved by the Athenians... insomuch that this ship became a standing example among the philosophers for the logical question of things that grow.",
                        primarySourceAuthor = "Plutarch · Life of Theseus (c. 100 CE)",
                        globalContextNote = "Human bodies replace nearly all cellular molecules across decades—forcing biologists, courts, and ethicists to face the exact same continuity riddle every time we hold someone responsible for a twenty-year-old promise.",
                        proScholarNote = "Metaphysicians split into Endurantists (objects are wholly present at each moment) and Perdurantists (objects are four-dimensional 'spacetime worms' with distinct temporal parts, resolving Leibniz's Law contradictions).",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "The Ship of Theseus proves that identity over time cannot simply mean keeping identical raw materials—continuity of structure and history collide when parts are reassembled."
                    ),
                    StoryCard(
                        id = "phil_mm_c_id_2",
                        chapterLabel = "CHAPTER II · LOCKE'S MEMORY CRITERION VS. ANIMALISM",
                        heading = "Are You a Psychological Stream—or a Human Animal?",
                        dateStamp = "John Locke (1690) & Eric Olson (1997)",
                        narrative = "In 1690, John Locke famously severed personhood from bare flesh and bone. If a prince's consciousness and memories migrated into a cobbler's body, Locke argued the cobbler-bodied person IS the prince—because personal identity tracks psychological continuity (consciousness, memory, character) rather than biological tissue. Modern Animalists like Eric Olson fire back with the 'Too Many Thinkers' objection: your human animal is sitting in your chair right now and clearly has a working brain; if you were a distinct psychological entity, TWO thinkers would occupy your skin!",
                        primarySourceQuote = "As far as this consciousness can be extended backwards to any past action or thought, so far reaches the identity of that person.",
                        primarySourceAuthor = "John Locke · An Essay Concerning Human Understanding II.xxvii (1690)",
                        globalContextNote = "Thomas Reid (1785) posed the Brave Officer paradox against raw memory: an old general remembers being a young officer who remembers being a flogged schoolboy, yet the general forgot the boy—breaking simple memory transitivity.",
                        proScholarNote = "Neo-Lockeans repair Reid's objection by replacing direct memory with overlapping chains of psychological connectedness (intentions, beliefs, character traits), yet Animalism still challenges how we classify advanced dementia or fetal continuity.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Personal identity is settled easily by DNA—same genetic code automatically means the exact same person.",
                            "Identical twins share the exact same DNA yet are unmistakably two separate persons, proving genetic sameness alone cannot define personal identity."
                        ),
                        plainEnglishTakeaway = "Locke defines you by psychological continuity across memories and mind; Animalists counter that you are fundamentally a living biological human organism."
                    ),
                    StoryCard(
                        id = "phil_mm_c_id_3",
                        chapterLabel = "CHAPTER III · PARFIT'S TELETRANSPORTER & BUDDHIST ANATTĀ",
                        heading = "Why Identity Might Not Be What Really Matters",
                        dateStamp = "Milindapañha (c. 150 BCE) & Derek Parfit (1984)",
                        narrative = "In Reasons and Persons (1984), Derek Parfit pushed psychological identity past its breaking point. Suppose a brain-fission surgery transplants your left hemisphere into one body and your right into another—both waking with all your memories. Since numerical identity is strictly one-to-one, you cannot be identical to BOTH survivors, yet surviving as two healthy continuers feels nothing like death! Parfit concluded that strict 'same-ego identity' is not what matters in survival—overlapping psychological connectedness is. Two millennia earlier, Buddhist Anattā ('no-self') reached a strikingly parallel insight: like a chariot composed of wheels and axle, the 'self' is a convenient label for an ever-flowing causal stream.",
                        primarySourceQuote = "Just as the word 'chariot' exists when parts are assembled, so when the aggregates are present, there is the convention of a 'living being.'",
                        primarySourceAuthor = "Milindapañha (Questions of King Milinda · c. 150 BCE)",
                        globalContextNote = "Parfit explicitly celebrated his unexpected convergence with the Buddha—noting that dissolving belief in a rigid, walled-off ego reduces fear of death and deepens compassion for others.",
                        proScholarNote = "Parfit's 'Relation R' (psychological connectedness and continuity with any cause) also anchors contemporary science-fiction and AI-uploading debates: if mind uploading copies your connectome destructively, did you survive or get cloned?",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Parfit's fission puzzles and Buddhist Anattā converge on a liberating insight: survival depends on rich causal continuity, not an indestructible hidden ego-core."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_id_1",
                        prompt = "Order these milestones in the philosophy of personal identity chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_id_o1", "The Milindapañha illustrates Buddhist Anattā (no-self) with the chariot analogy", "c. 150 BCE"),
                            ChronologyEventItem("phil_mm_id_o2", "John Locke defines personal identity through consciousness and memory in his Essay", "1690"),
                            ChronologyEventItem("phil_mm_id_o3", "Derek Parfit publishes Reasons and Persons with Teletransportation and Fission cases", "1984")
                        ),
                        historianExplanation = "From the ancient Buddhist chariot analysis and Plutarch's Ship of Theseus to Locke's psychological turn and Parfit's fission puzzles, identity theory has steadily questioned the fixed ego."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_id_2",
                        prompt = "Match each theory of personal identity with its defining thesis.",
                        pairs = listOf(
                            ConceptPair("phil_mm_id_m1", "Lockean Psychological Continuity", "You persist over time through overlapping chains of consciousness, memory, and character"),
                            ConceptPair("phil_mm_id_m2", "Animalism (Eric Olson)", "You are fundamentally a biological human organism whose persistence tracks living bodily continuity"),
                            ConceptPair("phil_mm_id_m3", "Anattā / Parfitian Reductionism", "There is no separate unchanging ego-substance—only a causally connected stream of mental and physical events")
                        ),
                        historianExplanation = "These three paradigms define the modern debate over what makes a person the same individual from infancy to old age."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_id_3",
                        prompt = "What radical philosophical conclusion does Derek Parfit draw from his split-brain Fission thought experiment?",
                        excerpt = "Both post-surgery survivors inherit your full memories, values, and personality—yet numerical identity cannot hold between one original person and two distinct future people.",
                        options = listOf(
                            "Strict one-to-one numerical identity is not what truly matters in survival—what matters is psychological connectedness and continuity ('Relation R').",
                            "Because both survivors share your memories, the laws of logic break down and two separate bodies become one physical object.",
                            "Surviving with your psychology doubled into two healthy continuers is objectively worse than instantaneous death.",
                            "Personal identity can only ever be preserved by an indivisible supernatural soul that refuses to divide."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Parfit uses Fission as a wedge to separate survival value from strict numerical identity: losing strict one-to-one identity while doubling full psychological continuity is clearly not death.",
                        distractorNudges = mapOf(
                            1 to "Numerical identity obeys Leibniz's Law and transitivity strictly—which is precisely why Parfit concludes identity cannot hold with both survivors.",
                            2 to "Parfit famously asks how a 'double success' could possibly be viewed as a failure equivalent to dying.",
                            3 to "Parfit is a reductionist who argues the puzzle exposes the emptiness of searching for an extra 'further fact' beyond physical and psychological continuity."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("An Essay Concerning Human Understanding (Book II, Ch. 27)", "John Locke (1690)", "Classic founding text of the psychological criterion of personal identity."),
                    HistorianSource("Reasons and Persons (Part III)", "Derek Parfit (1984)", "Groundbreaking reductionist analysis using Teletransportation and Fission cases."),
                    HistorianSource("The Human Animal: Personal Identity Without Psychology", "Eric T. Olson (1997)", "Leading contemporary defense of biological Animalism.")
                )
            ),

            // ── LESSON 3 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m1_time_modality",
                eraId = "phil_mm_mod1",
                orderInEra = 3,
                title = "The Nature of Time & Possible Worlds",
                subtitle = "McTaggart's A-series vs. B-series, Presentism vs. Eternalism (Block Universe) & Lewis's Modal Realism",
                region = "Identity & Time",
                dateLabel = "1908 – 1986 · McTaggart, Einstein & David Lewis",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Are dinosaurs and the year 2500 just as real right now as this second—only located elsewhere in spacetime—and could 'possible worlds' actually exist?",
                overviewSummary = "Explore the metaphysics of time and possibility: J. M. E. McTaggart's A-series versus B-series, Presentism versus Eternalism (the Block Universe) under Special Relativity, and David Lewis's audacious Modal Realism versus Ersatz possible worlds.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_tm_1",
                        chapterLabel = "CHAPTER I · MCTAGGART'S A-SERIES VS. B-SERIES",
                        heading = "Two Radically Different Ways to Map Time",
                        dateStamp = "J. M. E. McTaggart · Mind (1908)",
                        narrative = "In 1908, Cambridge philosopher J. M. E. McTaggart noticed we order events in two completely different ways. The A-series labels moments dynamically as past, present, or future—a moving spotlight sliding forward so today becomes yesterday. The B-series orders events permanently as 'earlier than,' 'simultaneous with,' or 'later than'—1969 is tenselessly earlier than 2026 forever, without any special 'now.' Shockingly, McTaggart argued the A-series contradicts itself (every event must be past, present, and future) while the B-series lacks genuine change—concluding time itself is unreal!",
                        primarySourceQuote = "Positions in time, as time appears to us prima facie, are distinguished in two ways: each position is Earlier than some and Later than some of the other positions; and each position is either Past, Present, or Future.",
                        primarySourceAuthor = "J. M. E. McTaggart · 'The Unreality of Time' (1908)",
                        globalContextNote = "Though almost no modern philosopher accepts McTaggart's final conclusion that time is unreal, his A-series versus B-series vocabulary still structures every debate in philosophy of time and physics.",
                        proScholarNote = "A-theorists escape McTaggart's contradiction by noting an event is not simultaneously past, present, and future—it WAS future, IS present, and WILL BE past; McTaggart countered that those compound tenses recreate the same infinite regress.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "McTaggart split time into the moving A-series (past/present/future) and the timeless B-series (earlier/later)—framing modern metaphysics of time."
                    ),
                    StoryCard(
                        id = "phil_mm_c_tm_2",
                        chapterLabel = "CHAPTER II · PRESENTISM VS. THE BLOCK UNIVERSE",
                        heading = "How Einstein's Relativity Challenged the Moving 'Now'",
                        dateStamp = "Minkowski (1908) & Hilary Putnam (1967)",
                        narrative = "Common sense favors Presentism: only the present moment exists; the past is gone and the future is not yet real. Its rival—Eternalism, or the four-dimensional Block Universe—treats time just like space: 'here' is not more real than Tokyo, and 'now' is not more real than 1800 or 2300. All spacetime events co-exist equally. Einstein's Special Relativity dealt Presentism a staggering blow: because observers moving at different speeds disagree on which distant events are simultaneous 'right now,' physics admits no single universal cosmic 'Present.'",
                        primarySourceQuote = "Henceforth space by itself, and time by itself, are doomed to fade away into mere shadows, and only a kind of union of the two will preserve an independent reality.",
                        primarySourceAuthor = "Hermann Minkowski · Address on Space and Time (1908)",
                        globalContextNote = "The Growing Block theory (C. D. Broad) tries a compromise—past and present are real while the future remains open—yet faces the uncanny 'Epistemic Objection': how do you know you are living on the growing edge rather than stuck in the past?",
                        proScholarNote = "Hilary Putnam (1967) and Wim Rietdijk formalized the 'Rietdijk–Putnam Argument' from Special Relativity to Eternalism; Presentists respond by invoking cosmic-time foliations in General Relativity or quantum collapse models.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        mythBust = Pair(
                            "The Block Universe (Eternalism) proves that human choices have no effect on the future, so nothing you do matters.",
                            "Eternalism means future events are tenselessly located in spacetime—INCLUDING the real causal chains linking your deliberations today to outcomes tomorrow. It does not erase causation or agency."
                        ),
                        plainEnglishTakeaway = "Special Relativity's relativity of simultaneity powerfully favors Eternalism (the Block Universe) over Presentism's single cosmic 'Now.'"
                    ),
                    StoryCard(
                        id = "phil_mm_c_tm_3",
                        chapterLabel = "CHAPTER III · MODALITY & DAVID LEWIS'S POSSIBLE WORLDS",
                        heading = "Are Counterfactual Worlds Abstract Blueprints—or Real Universes?",
                        dateStamp = "David Lewis · On the Plurality of Worlds (1986)",
                        narrative = "Every day we make modal claims about possibility and necessity: 'I could have studied medicine,' or '2+2 must equal 4.' Philosophers analyze modality using Possible Worlds: something is possible if it happens in at least one possible world, and necessary if it holds in every possible world. In 1986, Princeton metaphysician David Lewis stunned philosophy with Concrete Modal Realism—arguing every logically possible world is literally as concrete and physical as ours, just causally disconnected! Most rivals prefer 'Ersatz Realism,' treating possible worlds as abstract mathematical descriptions or blueprints rather than concrete parallel universes.",
                        primarySourceQuote = "Every way that a world could possibly be is a way that some world is.",
                        primarySourceAuthor = "David Lewis · On the Plurality of Worlds (1986)",
                        globalContextNote = "Distinguish Lewis's philosophical Modal Realism (every logical possibility exists causally isolated) from Hugh Everett's quantum Many-Worlds Interpretation (physical branching driven strictly by the Schrödinger equation).",
                        proScholarNote = "Lewis defended his 'incredulous stare'-inducing realism by pragmatic cost-benefit analysis: concrete worlds elegantly reduce modality, counterfactuals, properties, and propositions to straightforward set theory without primitive modal mystery.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Possible worlds power modern logic and counterfactual reasoning—sparking a fierce clash between Lewis's concrete parallel universes and Ersatz abstract models."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_tm_1",
                        prompt = "Order these milestones in the metaphysics of time and modality chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_tm_o1", "McTaggart defines A-series vs. B-series and Minkowski unveils four-dimensional spacetime", "1908"),
                            ChronologyEventItem("phil_mm_tm_o2", "Hilary Putnam argues Special Relativity undermines Presentism in favor of Eternalism", "1967"),
                            ChronologyEventItem("phil_mm_tm_o3", "David Lewis publishes On the Plurality of Worlds defending Concrete Modal Realism", "1986")
                        ),
                        historianExplanation = "Twentieth-century metaphysics forged a tight alliance with mathematical physics and modal logic—from Minkowski spacetime (1908) to relativistic Eternalism (1967) and Lewisian Possible Worlds (1986)."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_tm_2",
                        prompt = "Match each concept in time and modality to its exact philosophical definition.",
                        pairs = listOf(
                            ConceptPair("phil_mm_tm_m1", "A-Series vs. B-Series", "Tensed temporal flow (past/present/future) versus tenseless ordering (earlier/later than)"),
                            ConceptPair("phil_mm_tm_m2", "Eternalism (Block Universe)", "The metaphysical view that past, present, and future spacetime events all exist equally"),
                            ConceptPair("phil_mm_tm_m3", "Modal Realism (David Lewis)", "The bold thesis that all logically possible worlds exist concretely as causally isolated universes")
                        ),
                        historianExplanation = "Together these three distinctions anchor contemporary philosophy of physics, time, and counterfactual reasoning."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_tm_3",
                        prompt = "Why does Einstein's Special Relativity pose a serious challenge to traditional metaphysical Presentism?",
                        excerpt = "Two observers moving at high relative speeds assign different distant events to the exact same 'present moment.'",
                        options = listOf(
                            "Relativity of simultaneity eliminates any observer-independent universal hyperplane of 'now,' undermining Presentism's claim that only one absolute present slice exists.",
                            "Special Relativity proves that clocks never actually tick and all physical motion is an illusion.",
                            "Relativity demonstrates that every logically conceivable possible world exists concretely like David Lewis claimed.",
                            "Special Relativity confirms that future events causally change past events across every reference frame."
                        ),
                        correctIndex = 0,
                        historianExplanation = "If 'what is real' means 'what exists right now,' yet two inertial observers disagree about what is happening right now across space, absolute Presentism collides head-on with relativistic physics.",
                        distractorNudges = mapOf(
                            1 to "Relativity preserves proper time along every physical worldline; it only eliminates a single universal cosmic simultaneity slice.",
                            2 to "Lewis's Modal Realism is a metaphysical thesis about logical possibility, distinct from Einstein's four-dimensional spacetime.",
                            3 to "Relativity strictly protects light-cone causal order—no signal travels faster than light to alter the causal past."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Unreality of Time", "J. M. E. McTaggart (Mind, 1908)", "Classic paper introducing the A-series and B-series distinction."),
                    HistorianSource("On the Plurality of Worlds", "David Lewis (1986)", "Monumental defense of Concrete Modal Realism against Ersatz alternatives."),
                    HistorianSource("Time and Physical Geometry", "Hilary Putnam (Journal of Philosophy, 1967)", "Influential argument linking Special Relativity to Eternalism.")
                )
            ),

            // ── LESSON 4 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m1_causation_cosmology",
                eraId = "phil_mm_mod1",
                orderInEra = 4,
                title = "Causation, Laws of Nature & Why Anything Exists",
                subtitle = "Aristotle's Four Causes, Hume's Regularity Theory vs. Counterfactual causation, Leibniz's PSR & Brute Facts",
                region = "Causation & Cosmology",
                dateLabel = "c. 340 BCE – Present · Aristotle, Hume, Leibniz & Lewis",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When one billiard ball strikes another, do you ever actually SEE a hidden 'causal power' jumping between them—and why does the universe exist at all rather than nothing?",
                overviewSummary = "Investigate the deepest engines of reality: Aristotle's Four Causes, David Hume's devastating critique of necessary connection, David Lewis's counterfactual causation, Leibniz's Principle of Sufficient Reason, and the ultimate cosmological riddle.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_cc_1",
                        chapterLabel = "CHAPTER I · ARISTOTLE'S FOUR CAUSES",
                        heading = "Four Ways to Answer the Question 'Why?'",
                        dateStamp = "Aristotle · Physics II.3 & Metaphysics (c. 340 BCE)",
                        narrative = "Today when we ask 'what caused that?' we usually mean what bumped into what. Aristotle insisted full explanation requires Four Causes (aitiai). Take a bronze statue: its Material Cause is the bronze metal; its Formal Cause is the sculpted shape; its Efficient Cause is the sculptor's hammer blows; and its Final Cause (telos) is the purpose it was made to serve, honoring an athlete. The Scientific Revolution of Galileo and Newton stripped Final Causes out of physics—retaining mathematical laws and efficient pushes—yet biology and engineering still rely heavily on functional purpose.",
                        primarySourceQuote = "We do not think we know a thing until we have grasped the 'why' of it, which is to grasp its primary cause.",
                        primarySourceAuthor = "Aristotle · Physics, Book II.3 (c. 340 BCE)",
                        globalContextNote = "Ancient Indian Sāṃkhya and Nyāya philosophers independently forged sophisticated causation theories—debating satkāryavāda (whether the effect already pre-exists inside its material cause, like oil inside sesame seeds).",
                        proScholarNote = "Neo-Aristotelian philosophers of science (like Nancy Cartwright and Stephen Mumford) have revived 'causal powers' and dispositions—arguing electrons genuinely possess intrinsic tendencies to repel, not merely passive regularities.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Aristotle mapped explanation across four dimensions—matter, form, trigger, and purpose—before modern physics narrowed causation primarily to law-governed efficient mechanisms."
                    ),
                    StoryCard(
                        id = "phil_mm_c_cc_2",
                        chapterLabel = "CHAPTER II · HUME'S BILLIARD BALLS & COUNTERFACTUAL CAUSATION",
                        heading = "Constant Conjunction Versus 'What If It Hadn't Happened?'",
                        dateStamp = "David Hume (1748) & David Lewis (1973)",
                        narrative = "Watch one billiard ball hit a second and send it rolling. In 1748, David Hume asked a startling question: look closely—what do your eyes ACTUALLY observe? You see Ball A touch Ball B, then Ball B move. You NEVER observe an invisible rubber band of 'necessary connection' forcing B to move! Hume's Regularity Theory argued causation is simply constant conjunction—patterns our habit-wired minds expect to repeat. In 1973, David Lewis upgraded Hume with Counterfactual Causation: event A caused B just when, if A had NOT occurred, B would not have occurred either.",
                        primarySourceQuote = "All events seem entirely loose and separate. One event follows another; but we never can observe any tie between them. They seem conjoined, but never connected.",
                        primarySourceAuthor = "David Hume · An Enquiry Concerning Human Understanding, Section VII (1748)",
                        globalContextNote = "Lewis's counterfactual analysis directly underlies modern causal inference in medicine, econometrics, and Judea Pearl's causal AI graphs—separating true causal intervention from mere statistical correlation.",
                        proScholarNote = "Counterfactual theories face the 'Preemption Problem': if Suzy throws a rock shattering a bottle a split-second before Billy's backup rock would have shattered it anyway, Suzy clearly caused the break even though the bottle would still have broken without her!",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Correlation automatically proves causation whenever two variables rise together consistently over time.",
                            "Hume's Regularity puzzle exposes why pure regularities confuse causation with shared causes: a dropping barometer constantly precedes a storm without ever causing the storm."
                        ),
                        plainEnglishTakeaway = "Hume showed we never directly observe 'causal glue'; modern science repairs raw regularity with counterfactual and interventionist models of causation."
                    ),
                    StoryCard(
                        id = "phil_mm_c_cc_3",
                        chapterLabel = "CHAPTER III · LEIBNIZ'S PSR & WHY ANYTHING EXISTS",
                        heading = "Why Is There Something Rather Than Nothing?",
                        dateStamp = "G. W. Leibniz (1714) & Bertrand Russell (1948)",
                        narrative = "In 1714, G. W. Leibniz posed philosophy's most dizzying question: 'Why is there something rather than nothing?' Nothingness, he noted, looks far simpler and easier than a cosmos. Leibniz anchored his answer on the Principle of Sufficient Reason (PSR): every contingent fact must have an adequate explanation for why it is so and not otherwise. Even an infinitely old universe of contingent things still needs an external necessary ground explaining why the whole chain exists. Skeptics like Bertrand Russell countered starkly in 1948: 'I should say that the universe is just there, and that's all'—a Brute Fact.",
                        primarySourceQuote = "The first question we have a right to ask will be: Why is there something rather than nothing? For nothing is simpler and easier than something.",
                        primarySourceAuthor = "G. W. Leibniz · Principles of Nature and Grace, §7 (1714)",
                        globalContextNote = "Before Leibniz, Ibn Sīnā (Avicenna) formulated the landmark Proof of the Truthful (Burhān al-Ṣiddīqīn), distinguishing contingent beings (possible in themselves) from a Necessary Existent (Wājib al-Wujūd).",
                        proScholarNote = "Physicist Lawrence Krauss argued quantum vacuum fluctuations yield 'something from nothing,' yet philosophers (David Albert, Tim Maudlin) pointed out that a quantum vacuum governed by relativistic field laws is already a rich physical 'something'—leaving Leibniz's metaphysical question intact.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "The ultimate cosmological fork pits Leibniz's Principle of Sufficient Reason (demanding a necessary ground for existence) against Russell's Brute Fact (existence has no further why)."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_cc_1",
                        prompt = "Order these milestones in causation and cosmological metaphysics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_cc_o1", "Aristotle classifies explanation into Material, Formal, Efficient, and Final causes", "c. 340 BCE"),
                            ChronologyEventItem("phil_mm_cc_o2", "Leibniz poses 'Why is there something rather than nothing?' via the Principle of Sufficient Reason", "1714"),
                            ChronologyEventItem("phil_mm_cc_o3", "David Hume reduces observed causation to constant conjunction in the Enquiry", "1748")
                        ),
                        historianExplanation = "Metaphysics moved from Aristotle's fourfold teleological framework to Leibniz's rationalist demand for sufficient reasons and Hume's skeptical empirical challenge."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_cc_2",
                        prompt = "Match each causal or cosmological concept with its precise definition.",
                        pairs = listOf(
                            ConceptPair("phil_mm_cc_m1", "Hume's Constant Conjunction", "Observed regular succession of events without any directly perceivable hidden 'necessary connection'"),
                            ConceptPair("phil_mm_cc_m2", "Counterfactual Causation", "David Lewis's test that A caused B if B would not have occurred had A not occurred"),
                            ConceptPair("phil_mm_cc_m3", "Principle of Sufficient Reason", "Leibniz's axiom that every contingent truth or existent must have a sufficient explanation")
                        ),
                        historianExplanation = "These concepts explain both how modern causal science distinguishes correlation from cause and why cosmology still wrestles with brute facts."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_cc_3",
                        prompt = "Why did philosophers like David Albert argue that quantum-vacuum cosmology does not fully answer Leibniz's question 'Why is there something rather than nothing?'",
                        excerpt = "A quantum vacuum obeys mathematical field equations, contains fluctuating energy states, and supports spacetime geometry.",
                        options = listOf(
                            "A quantum vacuum governed by physical laws is already a structured physical 'something,' leaving unexplained why those laws and fields exist at all rather than absolute nothingness.",
                            "Quantum mechanics has been disproven experimentally and cannot describe particle creation.",
                            "Leibniz's Principle of Sufficient Reason forbids physicists from studying the early Big Bang.",
                            "Bertrand Russell proved mathematically that absolute nothingness is physically identical to a helium atom."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Physics brilliantly explains how galaxies and particles emerge from quantum fields, while metaphysics asks Leibniz's prior question: why do quantum fields and laws exist rather than sheer non-being?",
                        distractorNudges = mapOf(
                            1 to "Philosophers fully accept quantum field theory—the distinction is between a physical vacuum state and philosophical absolute nothingness.",
                            2 to "Leibniz was himself a giant of calculus and physics; PSR motivates scientific inquiry rather than obstructing it.",
                            3 to "Russell argued the universe's existence may simply be an unexplained brute fact, not that nothingness equals matter."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("An Enquiry Concerning Human Understanding", "David Hume (1748)", "Classic skeptical dismantling of observed necessary causal connection."),
                    HistorianSource("Principles of Nature and Grace & Monadology", "G. W. Leibniz (1714)", "Foundational formulation of the Principle of Sufficient Reason and cosmological inquiry."),
                    HistorianSource("Causation", "David Lewis (Journal of Philosophy, 1973)", "Pioneering counterfactual analysis of causation powering modern causal theory.")
                )
            )
        )
    )

    val module2 = HistoricalEra(
        id = "phil_mm_mod2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Philosophy of Mind & Consciousness",
        subtitle = "Dualism, Physicalism, Qualia & The Hard Problem",
        dateRange = "c. 1020 CE – Present",
        bannerResId = null,
        artifactName = "Avicenna's Floating Man, Elisabeth's Letters & Mary's Room",
        artifactOrigin = "Isfahan, The Hague, Oxford, Canberra & Global Cognitive Labs · 1020 – Present",
        artifactDescription = "How three pounds of wet neural tissue produce vivid subjective experience—from Avicenna and Descartes to Functionalism, Qualia, Panpsychism, and the Extended Mind.",
        lessons = listOf(
            // ── LESSON 5 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m2_mind_body_dualism",
                eraId = "phil_mm_mod2",
                orderInEra = 1,
                title = "The Mind-Body Problem: Descartes, Dualism & Avicenna",
                subtitle = "Substance Dualism (res cogitans vs. res extensa), Princess Elisabeth's Interaction Problem, Property Dualism & Floating Man",
                region = "Dualism & Physicalism",
                dateLabel = "c. 1020 – 1643 · Avicenna, Descartes & Princess Elisabeth",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If your conscious mind were completely non-physical with zero weight, size, or location, how could deciding to raise your hand ever push a single physical neuron?",
                overviewSummary = "Trace the birth of the Mind-Body Problem: Ibn Sīnā's (Avicenna's) Floating Man, René Descartes' Substance Dualism, Princess Elisabeth of Bohemia's devastating Interaction Problem, and modern Property Dualism and Epiphenomenalism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_mb_1",
                        chapterLabel = "CHAPTER I · AVICENNA'S FLOATING MAN",
                        heading = "Self-Awareness Without a Single Bodily Sensation",
                        dateStamp = "Ibn Sīnā (Avicenna) · Kitāb al-Shifā' (c. 1020 CE)",
                        narrative = "Six hundred years before René Descartes sat beside his stove, the Persian polymath Ibn Sīnā (Avicenna) crafted one of philosophy's boldest thought experiments. Imagine an adult human created instantaneously floating in temperate empty air—limbs splayed so nothing touches, eyes veiled, hearing silenced, zero bodily sensation whatsoever. Would this 'Floating Man' still know one undeniable truth? Yes, Avicenna answered: he would immediately affirm his own conscious existence ('I am') without affirming any hand, brain, or organ—arguing the conscious self is fundamentally distinct from physical body.",
                        primarySourceQuote = "He will not doubt that his self exists, although he does not affirm the exterior of his limbs, nor the interior of his organs, nor his heart, nor his brain.",
                        primarySourceAuthor = "Ibn Sīnā (Avicenna) · Book of Healing, De Anima I.1 (c. 1020 CE)",
                        globalContextNote = "Avicenna's thought experiment circulated across Islamic and medieval Latin universities and directly anticipated both Descartes' Cogito and modern debates over introspective self-knowledge.",
                        proScholarNote = "Analytic critics point out an 'intensional fallacy' hazard in both Avicenna and Descartes: being able to conceive of myself without thinking of my brain shows two concepts differ—not necessarily that two separate substances exist (just as one can conceive of water without thinking of H₂O).",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Avicenna's Floating Man pioneered dualist reasoning by showing direct awareness of oneself requires no simultaneous awareness of physical organs."
                    ),
                    StoryCard(
                        id = "phil_mm_c_mb_2",
                        chapterLabel = "CHAPTER II · DESCARTES' DUALISM & PRINCESS ELISABETH'S CHALLENGE",
                        heading = "How Can an Immaterial Mind Move Physical Matter?",
                        dateStamp = "Descartes (1641) & Princess Elisabeth of Bohemia (1643)",
                        narrative = "In his 1641 Meditations, René Descartes split reality into two completely different substances: res extensa (physical matter—spatially extended, divisible, mechanical) and res cogitans (mind—unextended, indivisible, purely thinking). Descartes proposed they met in the brain's tiny pineal gland. Two years later, the brilliant twenty-four-year-old Princess Elisabeth of Bohemia wrote Descartes a letter that cracked Substance Dualism wide open: in physics, motion requires physical surface contact and pushing—so how can an unextended, weightless soul ever push physical matter? Descartes never found a convincing answer.",
                        primarySourceQuote = "I beseech you to tell me how the soul of a human being (it being only a thinking substance) can determine the bodily spirits, in order to bring about voluntary actions.",
                        primarySourceAuthor = "Princess Elisabeth of Bohemia · Letter to Descartes (May 16, 1643)",
                        globalContextNote = "Elisabeth's objection grew even sharper after nineteenth-century physics established the Conservation of Energy and Causal Closure of the physical world—leaving zero room for non-physical energy injections inside brains.",
                        proScholarNote = "Historian Lisa Shapiro's recovery of Elisabeth's correspondence restored her as a major early modern philosopher: her critique forced Malebranche into Occasionalism, Spinoza into Dual-Aspect Monism, and Leibniz into Pre-Established Harmony.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Descartes invented Substance Dualism because he was ignorant of anatomy and didn't realize the brain controls nerves.",
                            "Descartes was an accomplished anatomist who dissected animal brains and modeled reflex arcs mechanically—he turned to Dualism precisely because he couldn't see how mechanical gears could ever produce rational thought or language."
                        ),
                        plainEnglishTakeaway = "Princess Elisabeth's Interaction Problem remains dualism's toughest hurdle: if mind is wholly non-physical, explaining how mental choices move physical bodies violates mechanical physics."
                    ),
                    StoryCard(
                        id = "phil_mm_c_mb_3",
                        chapterLabel = "CHAPTER III · PROPERTY DUALISM & EPIPHENOMENALISM",
                        heading = "One Physical Substance—Two Kinds of Properties?",
                        dateStamp = "T. H. Huxley (1874) to Contemporary Philosophy of Mind",
                        narrative = "Few modern philosophers defend ghostly separate soul-substances, yet many embrace subtler Property Dualism: there is only ONE physical substance (the brain), but complex neural activity generates genuinely non-physical mental properties—like the felt sting of pain or redness of sunset—that cannot be reduced to neuron firing equations. One dramatic version, Epiphenomenalism (voiced by biologist T. H. Huxley in 1874), likens consciousness to steam escaping a locomotive whistle: brain processes produce conscious feelings, yet feelings themselves never push neurons back—leaving free mental causation in doubt.",
                        primarySourceQuote = "Consciousness would appear to be related to the mechanism of the body simply as a collateral product of its working, and to be as completely without any power of modifying that working as the steam-whistle which accompanies the work of a locomotive engine.",
                        primarySourceAuthor = "Thomas Henry Huxley · 'On the Hypothesis That Animals Are Automata' (1874)",
                        globalContextNote = "Indian Sāṃkhya philosophy developed a striking ancient parallel to epiphenomenalism: pure witness consciousness (Puruṣa) illuminates active physical nature (Prakṛti) without physically pushing matter itself.",
                        proScholarNote = "Critics highlight Epiphenomenalism's 'Self-Stultification Paradox': if your conscious feeling of pain genuinely causes nothing in your brain, how could your pain ever cause your vocal cords to say 'Ouch, I feel pain!'?",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Property Dualism drops separate ghost-substances while treating conscious experience as an irreducible feature—yet still battles over whether feelings can physically cause action."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_mb_1",
                        prompt = "Order these milestones in dualist philosophy of mind chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_mb_o1", "Ibn Sīnā (Avicenna) introduces the Floating Man thought experiment in Kitāb al-Shifā'", "c. 1020 CE"),
                            ChronologyEventItem("phil_mm_mb_o2", "Princess Elisabeth of Bohemia presses Descartes with the Interaction Problem", "1643"),
                            ChronologyEventItem("phil_mm_mb_o3", "T. H. Huxley compares consciousness to a locomotive's steam whistle (Epiphenomenalism)", "1874")
                        ),
                        historianExplanation = "Dualist debates evolved across eight centuries—from Avicenna's introspective self-awareness and Elisabeth's causal-interaction critique to Huxley's epiphenomenalist steam-whistle analogy."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_mb_2",
                        prompt = "Match each dualist concept with its exact philosophical meaning.",
                        pairs = listOf(
                            ConceptPair("phil_mm_mb_m1", "Substance Dualism", "Descartes' view that mind (res cogitans) and matter (res extensa) are two wholly distinct substances"),
                            ConceptPair("phil_mm_mb_m2", "Interaction Problem", "Princess Elisabeth's challenge: how can an unextended immaterial mind causally move physical matter?"),
                            ConceptPair("phil_mm_mb_m3", "Epiphenomenalism", "The thesis that brain states produce conscious feelings, yet consciousness exerts zero causal force back on the body")
                        ),
                        historianExplanation = "Mastering these three terms clarifies why modern philosophy of mind shifted from separate soul-substances to physicalism, property dualism, and monism."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_mb_3",
                        prompt = "What is the sharpest philosophical paradox confronting Epiphenomenalism—the view that conscious experiences never causally influence physical brain events?",
                        excerpt = "Huxley compares consciousness to a steam whistle that sounds while the train moves yet contributes zero mechanical force to the wheels.",
                        options = listOf(
                            "If conscious experiences have zero physical causal effects, then your felt pain or redness could never actually cause your brain to talk, write, or report that you are experiencing them.",
                            "Epiphenomenalism requires denying that physical brains or neurons obey the laws of chemistry.",
                            "Epiphenomenalism claims that immaterial minds routinely violate the conservation of physical energy.",
                            "Epiphenomenalism insists that only steam engines and mechanical locomotives possess conscious feelings."
                        ),
                        correctIndex = 0,
                        historianExplanation = "This 'self-stultification' puzzle threatens epiphenomenalism: if qualia are causally inert bystanders, our spoken testimony about our own conscious experience would be completely disconnected from the experience itself.",
                        distractorNudges = mapOf(
                            1 to "Epiphenomenalism was specifically designed to RESPECT physical causal closure and neural chemistry.",
                            2 to "Violating conservation of energy is the Interaction Problem facing Substance Dualism—Epiphenomenalism avoids it precisely by making mind causally one-way.",
                            3 to "The steam whistle was strictly a metaphor for a causally powerless byproduct, not a literal claim about locomotives."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Correspondence between Princess Elisabeth of Bohemia and René Descartes", "Ed. & Trans. Lisa Shapiro (2007)", "Primary source for the classic Interaction Problem critique of Cartesian dualism."),
                    HistorianSource("Avicenna's De Anima (Kitāb al-Shifā')", "Ibn Sīnā (c. 1020 CE)", "Origin of the Floating Man argument for immediate conscious self-awareness."),
                    HistorianSource("Philosophy of Mind", "Jaegwon Kim (3rd ed. 2011)", "Authoritative analysis of substance dualism, causal closure, and property dualism.")
                )
            ),

            // ── LESSON 6 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m2_physicalism_functionalism",
                eraId = "phil_mm_mod2",
                orderInEra = 2,
                title = "Physicalism, Identity Theory & Functionalism",
                subtitle = "Ryle's 'Ghost in the Machine', Place/Smart Identity Theory, Putnam's Multiple Realizability & Searle's Chinese Room",
                region = "Dualism & Physicalism",
                dateLabel = "1949 – 1980 · Ryle, Smart, Putnam & Searle",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If a person locked in a room follows a giant English rulebook to pass fluent Chinese notes under the door without knowing a word of Chinese, does the room—or an AI—truly understand?",
                overviewSummary = "Track the twentieth-century physicalist revolution: Gilbert Ryle's attack on the 'Ghost in the Machine,' Mind-Brain Identity Theory, Hilary Putnam's Multiple Realizability and Functionalism, and John Searle's Chinese Room critique of Strong AI.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_pf_1",
                        chapterLabel = "CHAPTER I · GHOST IN THE MACHINE & IDENTITY THEORY",
                        heading = "Dissolving the Ghost and Identifying Mind with Brain",
                        dateStamp = "Gilbert Ryle (1949) & U. T. Place / J. J. C. Smart (1956 – 1959)",
                        narrative = "In 1949, Oxford philosopher Gilbert Ryle ridiculed Cartesian Dualism as the 'dogma of the Ghost in the Machine'—a category mistake like touring every college, library, and playing field at Oxford and then asking, 'Yes, but where is the University?' Soon after, U. T. Place and J. J. C. Smart launched Mind-Brain Identity Theory: mental states are neither invisible ghosts nor mere outward behaviors; they are literally identical to physical brain processes—just as lightning turned out to be identical to electrical discharge, and water identical to H₂O.",
                        primarySourceQuote = "It is not merely an assemblage of particular mistakes. It is one big mistake and a mistake of a special kind. It is, namely, a category-mistake.",
                        primarySourceAuthor = "Gilbert Ryle · The Concept of Mind (1949)",
                        globalContextNote = "Ancient Indian Cārvāka (Lokāyata) materialists argued over two thousand years earlier that consciousness emerges purely from combinations of physical elements—just as intoxicating power arises naturally from fermenting rice and molasses.",
                        proScholarNote = "Distinguish Type Identity (every instance of pain equals one exact neural type, e.g., C-fiber firing) from Token Identity (each individual pain event is some physical event, even if different species wire pain differently).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Ryle dismantled dualism as a category error, and Identity Theorists boldly identified mental states directly with physical brain activity—like lightning with electricity."
                    ),
                    StoryCard(
                        id = "phil_mm_c_pf_2",
                        chapterLabel = "CHAPTER II · PUTNAM'S MULTIPLE REALIZABILITY & FUNCTIONALISM",
                        heading = "Mind as Software Running on Different Hardware",
                        dateStamp = "Hilary Putnam · 'Psychological Predicates' (1967)",
                        narrative = "In 1967, Hilary Putnam dealt strict Brain-Type Identity a decisive blow using an octopus. An octopus—or a future silicon alien—has radically different neural wiring from a mammal, yet unmistakably feels pain when burned. Pain is 'multiply realizable': the exact same mental state can be built out of very different physical hardware! Putnam pioneered Functionalism: a mental state is defined not by its chemical ingredients, but by its causal role—how sensory inputs, internal beliefs, and behavioral outputs interact. Just as the same software runs on Apple or Linux chips, minds are functional architectures.",
                        globalContextNote = "Functionalism became the reigning paradigm of cognitive science, psychology, and computer engineering—allowing researchers to study memory, attention, and reasoning as computational information processing.",
                        proScholarNote = "Functionalism faces Ned Block's famous 'China Brain' (Absent Qualia) and Inverted Spectrum thought experiments: if a billion citizens passed walkie-talkie signals mimicking one human brain's exact functional wiring, would the nation collectively experience pain?",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Functionalism claims that only silicon computers can have minds, rejecting biological brains.",
                            "Functionalism is substrate-neutral: biological carbon brains, octopus nervous systems, and potentially engineered architectures all count whenever they realize the right causal-functional organization."
                        ),
                        plainEnglishTakeaway = "Putnam's Multiple Realizability shifted philosophy from brain chemistry to Functionalism—defining mental states by what causal role they play rather than what stuff they're made of."
                    ),
                    StoryCard(
                        id = "phil_mm_c_pf_3",
                        chapterLabel = "CHAPTER III · SEARLE'S CHINESE ROOM CHALLENGE",
                        heading = "Does Syntax Alone Ever Produce Genuine Understanding?",
                        dateStamp = "John Searle · Behavioral and Brain Sciences (1980)",
                        narrative = "If Functionalism is right, does running the right program literally CREATE a conscious understanding mind ('Strong AI')? In 1980, Berkeley philosopher John Searle fired philosophy's most famous shot against Strong AI: the Chinese Room. Imagine Searle—who knows zero Chinese—locked inside a room with a giant English lookup manual matching incoming Chinese character squiggles to outgoing Chinese replies. To native speakers outside, his notes pass the Turing Test flawlessly. Yet inside, Searle understands nothing! Syntax (formal symbol manipulation), Searle concludes, is never by itself sufficient for semantics (genuine meaning).",
                        primarySourceQuote = "Whatever purely formal principles you put into the computer, they will not be sufficient for understanding, since a human will be able to follow the formal principles without understanding anything.",
                        primarySourceAuthor = "John Searle · 'Minds, Brains, and Programs' (1980)",
                        globalContextNote = "Searle's Chinese Room sits at the white-hot center of today's Large Language Model debates: do transformer networks manipulating token probabilities truly grasp meaning, or are they astronomical Chinese Rooms?",
                        proScholarNote = "Functionalists fire back with the 'Systems Reply' (the man doesn't know Chinese, but the WHOLE room-plus-manual system does) and the 'Robot Reply' (connect the program to cameras and arms interacting with real objects to ground symbols in the world).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Searle's Chinese Room draws a razor line between syntax (following symbol rules) and semantics (grasping real meaning)—challenging purely computational theories of mind."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_pf_1",
                        prompt = "Order these twentieth-century milestones in philosophy of mind chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_pf_o1", "Gilbert Ryle critiques Cartesian Dualism as the 'Ghost in the Machine'", "1949"),
                            ChronologyEventItem("phil_mm_pf_o2", "Hilary Putnam invokes Multiple Realizability to launch Functionalism", "1967"),
                            ChronologyEventItem("phil_mm_pf_o3", "John Searle publishes the Chinese Room argument against Strong AI", "1980")
                        ),
                        historianExplanation = "Mid-century physicalism evolved rapidly from Ryle's anti-dualist critique and brain-identity theory to Putnam's software-like functionalism and Searle's semantic counterattack."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_pf_2",
                        prompt = "Match each theory or argument in philosophy of mind with its exact claim.",
                        pairs = listOf(
                            ConceptPair("phil_mm_pf_m1", "Mind-Brain Identity Theory", "Mental states are literally identical to physical brain processes, just as lightning is electrical discharge"),
                            ConceptPair("phil_mm_pf_m2", "Multiple Realizability", "The same mental state (like pain) can be implemented across radically different physical substrates"),
                            ConceptPair("phil_mm_pf_m3", "Chinese Room Argument", "Formal symbol manipulation (syntax) alone never guarantees genuine understanding or meaning (semantics)")
                        ),
                        historianExplanation = "These three ideas frame every modern debate over neuroscience, cognitive architecture, and artificial intelligence."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_pf_3",
                        prompt = "How does the classic 'Systems Reply' attempt to defeat John Searle's Chinese Room thought experiment?",
                        excerpt = "Searle inside the room follows English rules to output flawless Chinese answers while personally understanding zero Chinese words.",
                        options = listOf(
                            "It argues that the individual clerk inside is merely one CPU component—understanding belongs to the entire integrated system of clerk, rulebook, scratchpad, and memory, just as a single neuron does not understand English while a whole brain does.",
                            "It concedes that computers can never run formal syntactic rules accurately without human translators.",
                            "It insists that passing the Turing Test requires the clerk inside to secretly study Chinese vocabulary beforehand.",
                            "It rejects Functionalism completely and returns to Descartes' immaterial pineal-gland substance."
                        ),
                        correctIndex = 0,
                        historianExplanation = "The Systems Reply shifts the level of analysis from one component to the whole architecture—to which Searle famously replied by letting the clerk memorize the entire rulebook inside his own head and still understand zero Chinese.",
                        distractorNudges = mapOf(
                            1 to "The Systems Reply agrees the system runs formal rules flawlessly—it disputes Searle's claim that the whole system lacks understanding.",
                            2 to "The entire point of the thought experiment is that the clerk does NOT know Chinese beforehand.",
                            3 to "The Systems Reply is a defense of computational Functionalism, not Cartesian Substance Dualism."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Concept of Mind", "Gilbert Ryle (1949)", "Landmark critique exposing Cartesian dualism as a category mistake."),
                    HistorianSource("Psychological Predicates (The Nature of Mental States)", "Hilary Putnam (1967)", "Foundational paper using Multiple Realizability to establish Functionalism."),
                    HistorianSource("Minds, Brains, and Programs", "John R. Searle (Behavioral and Brain Sciences, 1980)", "Classic presentation of the Chinese Room argument and its major replies.")
                )
            ),

            // ── LESSON 7 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m2_hard_problem_qualia",
                eraId = "phil_mm_mod2",
                orderInEra = 3,
                title = "The Hard Problem of Consciousness & Qualia",
                subtitle = "Nagel's Bat, Jackson's Mary's Room, Chalmers' Hard Problem & Philosophical Zombies vs. Dennett's Illusionism",
                region = "Qualia & Hard Problem",
                dateLabel = "1974 – 1996 · Nagel, Jackson, Chalmers & Dennett",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "If a brilliant neuroscientist raised in a black-and-white room knows every physical fact about color vision and then steps outside to see a red tomato—does she learn a brand-new non-physical fact?",
                overviewSummary = "Confront consciousness's deepest mystery: Thomas Nagel's bat subjectivity, Frank Jackson's Mary's Room knowledge argument, David Chalmers' Easy vs. Hard Problems and Philosophical Zombies, and Daniel Dennett's bold Illusionist rebuttal.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_hp_1",
                        chapterLabel = "CHAPTER I · WHAT IS IT LIKE TO BE A BAT?",
                        heading = "Subjective Perspective Meets Objective Science",
                        dateStamp = "Thomas Nagel (1974) & Frank Jackson (1982)",
                        narrative = "In 1974, Thomas Nagel asked a deceptively simple question: 'What is it like to be a bat?' You can map every sonar frequency and neuron inside a bat's brain objectively—yet still have zero access to the subjective inner feel (qualia) of navigating a cave by echolocation. Eight years later, Frank Jackson sharpened Nagel's point with Mary's Room: Mary knows EVERY physical, optical, and neural equation about color from inside a black-and-white laboratory. When she finally walks outside and sees a ripe red tomato, she gasps: 'So THAT'S what red looks like!' If she learned something new, Jackson argued, physicalism leaves something out.",
                        primarySourceQuote = "An organism has conscious mental states if and only if there is something that it is like to be that organism—something it is like for the organism.",
                        primarySourceAuthor = "Thomas Nagel · 'What Is It Like to Be a Bat?' (1974)",
                        globalContextNote = "Nagel's first-person 'what-it-is-like' benchmark anchors modern comparative animal-welfare science—helping biologists investigate subjective sentience in octopuses, birds, and bees.",
                        proScholarNote = "Physicalists answer Mary's Room with the 'Ability Hypothesis' (David Lewis, Laurence Nemirow—Mary gains new practical know-how, not a spooky non-physical fact) or 'Phenomenal Concepts' (she grasps the same neural fact through a fresh first-person conceptual mode). Remarkably, Frank Jackson himself later converted to physicalism!",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Nagel's Bat and Mary's Room highlight qualia—the vivid first-person 'what-it-is-like' feel of experience that third-person brain diagrams struggle to capture."
                    ),
                    StoryCard(
                        id = "phil_mm_c_hp_2",
                        chapterLabel = "CHAPTER II · EASY PROBLEMS, HARD PROBLEM & ZOMBIES",
                        heading = "Why Doesn't All That Neural Processing Happen in the Dark?",
                        dateStamp = "David Chalmers · 'Facing Up to the Problem of Consciousness' (1995)",
                        narrative = "At a 1994 Tucson conference, young Australian philosopher David Chalmers coined the phrase that reshaped neuroscience: the Hard Problem of Consciousness. The 'Easy Problems'—still scientifically enormous—explain cognitive functions like attention, memory retrieval, sleep cycles, and reporting stimuli. The Hard Problem asks WHY all that neural information processing is accompanied by an inner felt movie at all! To make the explanatory gap vivid, Chalmers invoked Philosophical Zombies (p-zombies): creatures molecule-for-molecule physically identical to us who talk and smile identically yet are completely dark inside—if p-zombies are even logically conceivable, pure physicalism looks incomplete.",
                        primarySourceQuote = "Why should physical processing give rise to a rich inner life at all? It seems objectively unreasonable that it should, and yet it does.",
                        primarySourceAuthor = "David J. Chalmers · 'Facing Up to the Problem of Consciousness' (1995)",
                        globalContextNote = "Chalmers' explanatory gap echoes Joseph Levine's 1983 puzzle and T. H. Huxley's Victorian marvel: how can water turn into wine—or neural firing turn into the smell of fresh coffee?",
                        proScholarNote = "Critics scrutinize Chalmers' 'Conceivability-to-Possibility' bridge: just because we can imagine water that isn't H₂O before learning chemistry doesn't mean non-H₂O water is metaphysically possible; similarly, p-zombies may only seem conceivable because our neuroscience is still incomplete.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Chalmers called memory, vision, and attention 'Easy Problems' because scientists have already solved them effortlessly.",
                            "Chalmers stressed the 'Easy Problems' may take centuries of brilliant neuroscience—he called them 'easy' only because we know the exact scientific method (mechanisms and functions) that solves them, unlike subjective experience."
                        ),
                        plainEnglishTakeaway = "The Hard Problem asks why brain mechanics feel like anything from the inside—and uses Philosophical Zombies to test whether physics alone entails consciousness."
                    ),
                    StoryCard(
                        id = "phil_mm_c_hp_3",
                        chapterLabel = "CHAPTER III · DENNETT'S ILLUSIONISM & THE META-PROBLEM",
                        heading = "Is the 'Inner Theater' a Clever Brain User-Interface?",
                        dateStamp = "Daniel Dennett (1991) & Keith Frankish (2016)",
                        narrative = "Not everyone buys the Hard Problem. Daniel Dennett (Consciousness Explained, 1991) and Keith Frankish defend Illusionism: we aren't denying that you see colors or feel pain—we are denying that qualia are magical, non-physical, ineffable paint splattered onto a 'Cartesian Theater' inside your skull! Just as a laptop desktop displays a neat blue trash-can icon hiding millions of binary transistor flips, evolution gave your brain a simplified introspective user-interface that misrepresents complex neural discriminations as mysterious, irreducible 'qualia.' Explain why brains THINK there's a Hard Problem, Dennett argues, and the mystery dissolves.",
                        primarySourceQuote = "There is no such thing as a 'Cartesian Theater' where 'it all comes together' and consciousness happens.",
                        primarySourceAuthor = "Daniel C. Dennett · Consciousness Explained (1991)",
                        globalContextNote = "Illusionism provokes philosophy's sharpest rejoinder from Galen Strawson: how can a conscious illusion of feeling agony exist WITHOUT actually having real conscious experience of the illusion?",
                        proScholarNote = "Chalmers responded constructively with 'The Meta-Problem of Consciousness' (2018): studying the purely functional, computational mechanisms that make human brains judge consciousness to be mysterious—a bridge where Illusionists and Realists can collaborate experimentally.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Illusionists like Dennett argue mysterious non-physical 'qualia' are an introspective user-interface trick—turning the Hard Problem into explaining why brains think experience is magical."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_hp_1",
                        prompt = "Order these landmark interventions on consciousness and qualia chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_hp_o1", "Thomas Nagel publishes 'What Is It Like to Be a Bat?' highlighting subjective perspective", "1974"),
                            ChronologyEventItem("phil_mm_hp_o2", "Frank Jackson introduces the Mary's Room knowledge argument against physicalism", "1982"),
                            ChronologyEventItem("phil_mm_hp_o3", "David Chalmers formulates the Easy vs. Hard Problems of Consciousness", "1995")
                        ),
                        historianExplanation = "Across two decades, Nagel's subjectivity, Jackson's Mary's Room, Dennett's 1991 Illusionist pushback, and Chalmers' 1995 Hard Problem created modern consciousness studies."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_hp_2",
                        prompt = "Match each consciousness concept with its exact philosophical definition.",
                        pairs = listOf(
                            ConceptPair("phil_mm_hp_m1", "Qualia", "The intrinsic first-person subjective qualities of conscious experience—what pain or red feels like"),
                            ConceptPair("phil_mm_hp_m2", "Philosophical Zombie", "A hypothetical physical duplicate of a human with identical behavior yet zero inner conscious experience"),
                            ConceptPair("phil_mm_hp_m3", "Illusionism (Dennett / Frankish)", "The view that mysterious non-physical qualia are an introspective misrepresentation of purely physical brain processes")
                        ),
                        historianExplanation = "These three terms map the sharpest fault line in twenty-first-century philosophy of mind."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_hp_3",
                        prompt = "What is the 'Ability Hypothesis' response used by physicalists like David Lewis to answer Frank Jackson's Mary's Room argument?",
                        excerpt = "Mary knows all physical facts about color vision in her black-and-white room, yet upon seeing a red tomato for the first time, she clearly learns something new.",
                        options = listOf(
                            "Mary gains new practical abilities—how to recognize, imagine, and remember red—rather than discovering any new non-physical propositional fact left out by physics.",
                            "Mary's brain secretly saw red light leaking under the laboratory door before she ever stepped outside.",
                            "Mary learns that physics is false and light waves do not really possess measurable wavelengths.",
                            "Mary discovers that she was actually a Philosophical Zombie until the tomato triggered her consciousness."
                        ),
                        correctIndex = 0,
                        historianExplanation = "The Ability Hypothesis distinguishes 'knowing-that' (propositional facts, all of which Mary already possessed) from 'knowing-how' (practical skills like riding a bike or imagining red).",
                        distractorNudges = mapOf(
                            1 to "Thought experiments grant their own premise cleanly; physicalists do not cheat by sneaking red paint into Mary's room.",
                            2 to "Even dualists accept every optical and neural equation Mary learned—the debate is over whether those physical facts are ALL the facts.",
                            3 to "Mary was fully conscious of black, white, and gray inside the room—she was never a zombie."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("What Is It Like to Be a Bat?", "Thomas Nagel (Philosophical Review, 1974)", "Classic essay defining consciousness through irreducible first-person subjectivity."),
                    HistorianSource("The Conscious Mind", "David J. Chalmers (1996)", "Definitive exposition of the Hard Problem, Philosophical Zombies, and naturalistic dualism."),
                    HistorianSource("Consciousness Explained", "Daniel C. Dennett (1991)", "Foundational illusionist and multiple-drafts rebuttal of the Cartesian Theater.")
                )
            ),

            // ── LESSON 8 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_mm_m2_panpsychism_embodied",
                eraId = "phil_mm_mod2",
                orderInEra = 4,
                title = "Panpsychism, Integrated Information & The Extended Mind",
                subtitle = "Russellian Monism & Combination Problem, Global Workspace vs. IIT & Clark/Chalmers's Extended Mind",
                region = "Embodied & Extended Mind",
                dateLabel = "1927 – Present · Russell, Tononi, Dehaene, Clark & Chalmers",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Could rudimentary consciousness be built into the fabric of matter itself—and when you rely on a notebook or smartphone daily, does your mind literally extend outside your skull?",
                overviewSummary = "Explore the cutting edge of consciousness science and cognition: Russellian Monism and Panpsychism (plus the Combination Problem), Global Workspace Theory versus Integrated Information Theory, and Andy Clark & David Chalmers's Extended Mind Thesis.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_mm_c_pe_1",
                        chapterLabel = "CHAPTER I · RUSSELLIAN MONISM & PANPSYCHISM",
                        heading = "What Is Matter Like From the Inside?",
                        dateStamp = "Bertrand Russell (1927) & Philip Goff (2019)",
                        narrative = "Stuck between Dualism's interaction headaches and Physicalism's Hard Problem, some philosophers have revived an audacious third way inspired by Bertrand Russell (1927): Russellian Panpsychism. Physics, Russell observed, only describes what matter DOES mathematically—mass resists push, electrons repel—never what matter intrinsically IS in itself. Panpsychists propose that elementary physical entities carry ultra-simple intrinsic experiential qualities, avoiding magical 'emergence from zero.' Yet Panpsychism hits a formidable wall of its own: William James's Combination Problem—how could billions of tiny micro-experiences fuse into ONE unified human consciousness?",
                        primarySourceQuote = "Physics is mathematical not because we know so much about the physical world, but because we know so little: it is only its mathematical properties that we can discover.",
                        primarySourceAuthor = "Bertrand Russell · An Outline of Philosophy (1927)",
                        globalContextNote = "Panpsychist intuition echoes Spinoza's seventeenth-century Dual-Aspect Monism, Leibniz's conscious monads, and classical Indian and Daoist visions of cosmos-wide sentient presence—now stripped of mysticism and debated in analytic journals.",
                        proScholarNote = "Cosmopsychism (defended by Philip Goff and Itay Shani) flips the Combination Problem upside down—starting from a single universal field of consciousness that 'de-combines' into individual minds, trading combination for the 'Decombination Problem.'",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Modern panpsychism claims that rocks, chairs, and toasters have thoughts, anxieties, and human-like inner lives.",
                            "Contemporary panpsychists do NOT think tables are conscious agents; they argue that fundamental physical constituents may possess ultra-rudimentary proto-experience, which only yields complex minds inside tightly integrated biological brains."
                        ),
                        plainEnglishTakeaway = "Russellian Panpsychism proposes experience is matter's intrinsic nature—sidestepping Dualism while confronting the hard Combination Problem of how micro-experiences unify."
                    ),
                    StoryCard(
                        id = "phil_mm_c_pe_2",
                        chapterLabel = "CHAPTER II · NEUROSCIENCE'S RIVAL THEORIES OF CONSCIOUSNESS",
                        heading = "Global Broadcast Versus Integrated Information",
                        dateStamp = "Baars / Dehaene (GWT) vs. Giulio Tononi (IIT)",
                        narrative = "Meanwhile, experimental neuroscientists are testing concrete theories of consciousness inside brain scanners—even running adversarial head-to-head collaborations! Global Workspace Theory (Bernard Baars, Stanislas Dehaene) compares consciousness to a theater spotlight: unconscious specialists compete until winning information gets broadcast across a prefrontal-parietal 'global workspace' for memory, speech, and planning. Integrated Information Theory (Giulio Tononi, Christof Koch) starts instead from subjective experience itself, measuring a system's unified cause-effect integration as Phi (Φ)—predicting consciousness tracks posterior cortical integration and implying even non-biological grids with high Φ could be conscious.",
                        globalContextNote = "In 2023–2025, the landmark Cogitate adversarial collaboration pit GWT and IIT directly against each other using fMRI and MEG brain scans—showing parts of both models required revision and inaugurating empirical consciousness testing.",
                        proScholarNote = "Critics (including Scott Aaronson) pointed out that IIT's mathematical Φ assigns non-zero consciousness to simple passive expander-graph logic grids, sparking lively debates over whether IIT is empirically falsifiable or philosophically panpsychist.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Neuroscience's leading rivals—Global Workspace broadcast (GWT) and causal integration (IIT)—turn age-old consciousness debates into testable laboratory predictions."
                    ),
                    StoryCard(
                        id = "phil_mm_c_pe_3",
                        chapterLabel = "CHAPTER III · THE EXTENDED & EMBODIED MIND",
                        heading = "Where Does Your Mind End and the World Begin?",
                        dateStamp = "Andy Clark & David Chalmers · Analysis (1998)",
                        narrative = "Where is your mind located? Inside your skull feels obvious—until Andy Clark and David Chalmers's 1998 classic 'The Extended Mind' introduced Inga and Otto. Inga walks to the Museum of Modern Art using biological memory inside her brain. Otto, who has mild Alzheimer's, relies reliably and automatically on a notebook he carries everywhere to look up the museum's address. By the 'Parity Principle,' if an external tool plays the exact same functional cognitive role as biological memory, it IS literally part of your mind! Today's smartphones, search engines, and AI copilots extend human cognition far beyond skin and skull.",
                        primarySourceQuote = "If, as we confront some task, a part of the world functions as a process which, were it done in the head, we would have no hesitation in recognizing as part of the cognitive process, then that part of the world is part of the cognitive process.",
                        primarySourceAuthor = "Andy Clark & David J. Chalmers · 'The Extended Mind' (Analysis, 1998)",
                        globalContextNote = "Together with Embodied Cognition (Francisco Varela, Alva Noë)—showing thinking relies on bodily movement and sensory-motor loops—the Extended Mind reshapes education, disability rights, and neuro-privacy law around personal smartphones.",
                        proScholarNote = "Critics Fred Adams and Kenneth Aizawa charge the Extended Mind with the 'Coupling–Constitution Fallacy': just because your brain relies tightly on a notebook (causal coupling) doesn't mean the paper literally IS part of your mind—and Otto's notebook lacks intrinsic biological marks of the mental.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Clark and Chalmers's Parity Principle challenges skull-bound views of mind—showing that trusted notebooks and digital tools can function as genuine extensions of cognition."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_mm_ch_pe_1",
                        prompt = "Order these milestones in panpsychism, neuroscience, and extended cognition chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_mm_pe_o1", "Bertrand Russell observes physics maps matter's math while leaving its intrinsic nature open", "1927"),
                            ChronologyEventItem("phil_mm_pe_o2", "Andy Clark and David Chalmers publish 'The Extended Mind' introducing Inga and Otto", "1998"),
                            ChronologyEventItem("phil_mm_pe_o3", "Adversarial neuroimaging collaborations test Global Workspace Theory against Integrated Information Theory", "2023")
                        ),
                        historianExplanation = "From Russell's 1927 insight on physics' structural limits to Clark and Chalmers's 1998 Extended Mind and today's adversarial brain-scan collaborations, philosophy of mind now works hand-in-hand with cognitive science."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_mm_ch_pe_2",
                        prompt = "Match each frontier theory of mind with its exact core principle.",
                        pairs = listOf(
                            ConceptPair("phil_mm_pe_m1", "Russellian Panpsychism", "Elementary physical entities carry intrinsic experiential nature, facing the Combination Problem"),
                            ConceptPair("phil_mm_pe_m2", "Global Workspace Theory (GWT)", "Information becomes conscious when broadcast across a wide prefrontal-parietal cortical network"),
                            ConceptPair("phil_mm_pe_m3", "Extended Mind Thesis (Parity Principle)", "Reliable external tools like Otto's notebook count as genuine parts of a person's cognitive mind")
                        ),
                        historianExplanation = "These three approaches show how metaphysics, neuroscience, and philosophy of technology converge on the nature of mind."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_mm_ch_pe_3",
                        prompt = "What is the 'Combination Problem' widely considered the biggest philosophical challenge for contemporary Panpsychism?",
                        excerpt = "Even if electrons or quarks possess tiny flickers of proto-experience, human beings experience one seamless, unified field of awareness.",
                        options = listOf(
                            "Explaining how billions of separate microscopic subjects or micro-experiences could ever fuse together to form one unified macroscopic human consciousness.",
                            "Proving that silicon computers are physically capable of running mathematical software.",
                            "Demonstrating that rocks and chairs speak human languages fluently when unobserved.",
                            "Showing that human brains contain zero chemical elements found in the rest of the universe."
                        ),
                        correctIndex = 0,
                        historianExplanation = "First voiced by William James in 1890, the Combination Problem asks how micro-subjects sum into a single macro-subject—just as twelve people thinking one word each never automatically create a thirteenth mind thinking the whole sentence.",
                        distractorNudges = mapOf(
                            1 to "Computation on silicon is an engineering fact unrelated to how micro-experiences combine.",
                            2 to "Panpsychists reject attributing human thought or speech to inanimate rocks.",
                            3 to "Panpsychism actually emphasizes that brains are made of the exact same fundamental physical elements as the cosmos."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Extended Mind", "Andy Clark & David J. Chalmers (Analysis, 1998)", "Foundational paper proposing the Parity Principle through the Inga and Otto case."),
                    HistorianSource("Galileo's Error: Foundations for a New Science of Consciousness", "Philip Goff (2019)", "Accessible contemporary defense of Russellian Panpsychism."),
                    HistorianSource("Consciousness and the Brain", "Stanislas Dehaene (2014)", "Landmark neuroscientific exposition of Global Workspace Theory.")
                )
            )
        )
    )
}

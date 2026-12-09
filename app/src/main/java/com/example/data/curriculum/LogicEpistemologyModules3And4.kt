package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object LogicEpistemologyModules3And4 {

    val module3 = HistoricalEra(
        id = "phil_le_mod3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Philosophy of Science & Indian Pramāṇas",
        subtitle = "Falsifiability, Paradigms, Nyāya Logic & Bayesian Updating",
        dateRange = "c. 200 CE – Present",
        bannerResId = null,
        artifactName = "Nyāya Sūtra, Popper's Falsification & Bayes' Rule",
        artifactOrigin = "Mithila, Vienna, Edinburgh & Princeton · c. 200 CE – Present",
        artifactDescription = "From Karl Popper's falsifiability and Thomas Kuhn's scientific revolutions to classical Indian Nyāya Pramāṇas, Jain Anekāntavāda, and Bayesian probabilistic reasoning.",
        lessons = listOf(
            // ── LESSON 9 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m3_popper_falsifiability",
                eraId = "phil_le_mod3",
                orderInEra = 1,
                title = "Karl Popper & The Line Between Science and Pseudoscience",
                subtitle = "The Demarcation Problem, falsifiability, corroboration vs. proof, and the Duhem-Quine thesis",
                region = "Philosophy of Science",
                dateLabel = "1906 – 1959 · Duhem, Popper & Quine",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Why did Karl Popper say Einstein's relativity was real science while theories that can explain every possible outcome are not?",
                overviewSummary = "Explore the Demarcation Problem: why cheap confirmations cannot validate science, how Popper's falsifiability tests risky predictions, and why the Duhem-Quine thesis complicates real-world experiments.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_pop_1",
                        chapterLabel = "CHAPTER I · THE DEMARCATION PROBLEM",
                        heading = "Why Confirming Evidence Is Dangerously Cheap",
                        dateStamp = "Karl Popper · Vienna (1919 – 1934)",
                        narrative = "In 1919 Vienna, young Karl Popper noticed a striking contrast between Albert Einstein and popular psychological or astrological theories. Horoscopes and elastic ideologies seemed confirmed by EVERY event: whether a patient resisted or agreed, the theory had a clever excuse ready. By contrast, Einstein risked everything on a single solar-eclipse prediction—starlight bending near the sun. If Arthur Eddington's photographs had missed that deflection, general relativity would have been refuted. Popper concluded that science is marked not by endless confirmations, but by daring, falsifiable risks.",
                        primarySourceQuote = "It must be possible for an empirical scientific system to be refuted by experience.",
                        primarySourceAuthor = "Karl Popper · The Logic of Scientific Discovery, Section 6 (1934 / 1959)",
                        globalContextNote = "Popper's rejection of induction-by-verification directly challenged the Vienna Circle's Logical Positivism, which had tried to separate science from metaphysics using a 'verifiability criterion of meaning.'",
                        proScholarNote = "Popper exploits the logical asymmetry between verification and falsification: no finite number of white swans deductively verifies 'All swans are white' (∀x(Sx → Wx)), yet a single black swan deductively refutes it via Modus Tollens.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "A theory is scientific if you can gather thousands of observations that appear to confirm it.",
                            "Popper showed confirming instances are easy to find for nearly any vague claim; genuine scientific tests stick their neck out by specifying observable outcomes that would prove the theory wrong."
                        ),
                        plainEnglishTakeaway = "A claim only becomes genuinely scientific when it forbids something observable—telling you upfront what evidence would prove it wrong."
                    ),
                    StoryCard(
                        id = "phil_le_c_pop_2",
                        chapterLabel = "CHAPTER II · CORROBORATION, NOT FINAL PROOF",
                        heading = "Surviving Severe Tests Without Claiming Certainty",
                        dateStamp = "Conjectures & Refutations (1963)",
                        narrative = "Popper did not believe scientists ever reach final, unshakeable proof. Instead, science advances through 'conjectures and refutations'—bold imaginative hypotheses subjected to ruthless experimental cross-examination. When a risky prediction survives repeated severe attempts to knock it down, Popper refuses to call it 'verified' or 'proven true'; he calls it 'corroborated.' Corroboration is simply an earned track record of surviving tough tests so far. Even Isaac Newton's towering mechanics stood corroborated for two centuries before subtle Mercury orbit discrepancies pointed toward Einstein.",
                        primarySourceQuote = "Every genuine test of a theory is an attempt to falsify it, or to refute it. Testability is falsifiability.",
                        primarySourceAuthor = "Karl Popper · Conjectures and Refutations, Chapter 1 (1963)",
                        globalContextNote = "Modern clinical trials embody Popper's spirit through preregistered protocols and null-hypothesis testing—stopping researchers from moving the goalposts after seeing noisy data.",
                        proScholarNote = "Popper distinguishes 'ad hoc' immunizing stratagems (modifying a theory purely to dodge refutation without adding new testable predictions) from progressive modifications that increase empirical content and independent testability.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Science never stamps '100% Proven Forever' on a theory—it earns trust by surviving severe, pre-specified attempts to break it."
                    ),
                    StoryCard(
                        id = "phil_le_c_pop_3",
                        chapterLabel = "CHAPTER III · THE DUHEM-QUINE THESIS",
                        heading = "Why No Hypothesis Ever Faces Nature Alone",
                        dateStamp = "Pierre Duhem (1906) & W. V. O. Quine (1951)",
                        narrative = "Strict falsification sounds razor-clean on paper, yet real laboratories are far messier. French physicist Pierre Duhem and American logician W. V. O. Quine proved that no single hypothesis ever meets an experiment alone—it always brings a whole team of 'auxiliary assumptions' about telescopes, calibration, atmospheric distortion, and background physics. When Uranus wobbled off Newton's predicted orbit in the 1840s, astronomers did NOT throw out Newton! They blamed an auxiliary assumption ('no undiscovered planet exists')—and triumphantly discovered Neptune instead.",
                        globalContextNote = "In 2011, CERN's OPERA team briefly measured neutrinos appearing faster than light; rather than instantly falsifying Einstein, physicists audited auxiliary assumptions and uncovered a loose fiber-optic cable.",
                        proScholarNote = "Formally, experiments test a conjunction (H ∧ A₁ ∧ A₂ … ∧ Aₙ) → O. Observing ¬O yields ¬(H ∧ A₁ … ∧ Aₙ) by Modus Tollens, which by De Morgan's Law entails (¬H ∨ ¬A₁ ∨ … ∨ ¬Aₙ)—leaving scientists to decide whether the core theory H or an auxiliary assumption Aᵢ failed.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "The Duhem-Quine thesis shows failed predictions refute a whole bundle of theory plus instruments—requiring judgment on whether the core idea or a background assumption broke."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_pop_1",
                        prompt = "Order these milestones in falsificationism and holism chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_pop_o1", "Pierre Duhem argues physical hypotheses are tested only alongside auxiliary assumptions", "1906"),
                            ChronologyEventItem("phil_le_pop_o2", "Eddington's solar eclipse expedition tests Einstein's risky light-bending prediction", "1919"),
                            ChronologyEventItem("phil_le_pop_o3", "Karl Popper publishes Logik der Forschung proposing falsifiability as demarcation", "1934")
                        ),
                        historianExplanation = "Duhem identified confirmation holism decades before Popper's 1934 falsifiability criterion, which was inspired by Eddington's 1919 eclipse test."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_pop_2",
                        prompt = "Match each philosophy-of-science concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_le_pop_m1", "Demarcation Problem", "Distinguishing genuine empirical science from pseudoscience or unfalsifiable dogma"),
                            ConceptPair("phil_le_pop_m2", "Corroboration", "A theory's provisional track record after surviving severe attempts to falsify it"),
                            ConceptPair("phil_le_pop_m3", "Duhem-Quine Thesis", "The principle that hypotheses face experimental tests bundled with auxiliary assumptions")
                        ),
                        historianExplanation = "Popper's falsifiability defines scientific risk-taking, corroboration replaces final proof, and Duhem-Quine explains why laboratory refutation requires diagnosing auxiliary assumptions."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_pop_3",
                        prompt = "In 1846, Uranus deviated from Newton's predicted orbit, yet astronomers kept Newton's gravity and predicted a hidden planet (Neptune). How do Popper and Duhem-Quine analyze this episode?",
                        excerpt = "It must be possible for an empirical scientific system to be refuted by experience.",
                        options = listOf(
                            "It proves astronomers violated scientific honesty because every failed prediction must immediately abolish the core theory",
                            "It demonstrates the Duhem-Quine thesis in action: astronomers revised an auxiliary assumption ('no outer planet exists') in a newly testable, non-ad-hoc way that Neptune's discovery confirmed",
                            "It proves Newtonian gravity was unfalsifiable pseudoscience because it was never tested by observations",
                            "It shows that deductive Modus Tollens does not apply to astronomy"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Under Duhem-Quine, testing involves auxiliary assumptions; postulating Neptune was not a cheap ad hoc dodge because it made a brand-new, risky, falsifiable telescope prediction.",
                        distractorNudges = mapOf(
                            0 to "Naive falsificationism ignores auxiliary assumptions; revising a testable auxiliary hypothesis is standard, rigorous science.",
                            2 to "Newtonian gravity made ultra-precise falsifiable predictions—and later faced genuine refutation over Mercury's perihelion.",
                            3 to "Modus Tollens still applies, but it negates the entire conjunction of core theory plus auxiliary assumptions."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Logic of Scientific Discovery", "Karl Popper (1934 / 1959)", "Introduces falsifiability, corroboration, and deductive testing against Logical Positivism."),
                    HistorianSource("The Aim and Structure of Physical Theory", "Pierre Duhem (1906)", "Establishes confirmation holism and the inseparability of physical theory from auxiliary instruments."),
                    HistorianSource("Two Dogmas of Empiricism", "W. V. O. Quine (1951)", "Extends Duhem's holism into the broader web of human empirical and logical belief.")
                )
            ),

            // ── LESSON 10 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m3_kuhn_paradigms",
                eraId = "phil_le_mod3",
                orderInEra = 2,
                title = "Thomas Kuhn & Scientific Revolutions",
                subtitle = "Normal science, paradigms, anomalies, crisis, paradigm shifts, incommensurability & Lakatos",
                region = "Philosophy of Science",
                dateLabel = "1962 – 1978 · Kuhn & Lakatos",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Does science march smoothly upward brick by brick—or leap through disruptive revolutions that rewrite what counts as a valid question?",
                overviewSummary = "Follow Thomas Kuhn's historical revolution in philosophy of science: normal puzzle-solving, accumulating anomalies, paradigm shifts, incommensurability debates, and Imre Lakatos's research programmes.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_kuh_1",
                        chapterLabel = "CHAPTER I · NORMAL SCIENCE & PARADIGMS",
                        heading = "How Paradigms Turn Chaos into Puzzle-Solving",
                        dateStamp = "Thomas S. Kuhn · Chicago (1962)",
                        narrative = "Textbooks often picture science as a calm, steady pile of accumulated facts. In 1962, physicist-historian Thomas Kuhn shattered that myth with The Structure of Scientific Revolutions. Most of the time, scientists practice 'normal science' inside a shared 'paradigm'—an overarching framework of exemplars, instruments, equations, and standards like Newtonian mechanics or Darwinian evolution. Far from constantly trying to falsify their core paradigm as Popper suggested, normal scientists treat it as a trusted toolkit for solving intricate puzzles—extending precision to the fifth decimal place.",
                        primarySourceQuote = "Normal science, the activity in which most scientists inevitably spend almost all their time, is predicated on the assumption that the scientific community knows what the world is like.",
                        primarySourceAuthor = "Thomas S. Kuhn · The Structure of Scientific Revolutions, Chapter I (1962)",
                        globalContextNote = "Kuhn's 'paradigm' concept spilled out of physics into medicine, economics, and technology—yet Kuhn himself complained that popular buzzwords diluted his precise meaning of a scientific community's 'disciplinary matrix.'",
                        proScholarNote = "In his 1969 Postscript, Kuhn clarified two distinct senses of 'paradigm': (1) the broad 'disciplinary matrix' (symbolic generalizations, metaphysical commitments, values) and (2) 'exemplars'—concrete solved textbook problems training apprentice researchers.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Working scientists spend every day trying to overthrow their field's foundational theories.",
                            "Kuhn showed that mature science depends on prolonged stretches of 'normal science' where shared paradigms let researchers focus intensely on deep puzzles—which paradoxically exposes subtle anomalies."
                        ),
                        plainEnglishTakeaway = "A paradigm gives a scientific community shared tools and rules for normal puzzle-solving—until stubborn mismatches force a revolution."
                    ),
                    StoryCard(
                        id = "phil_le_c_kuh_2",
                        chapterLabel = "CHAPTER II · ANOMALIES, CRISIS & REVOLUTIONS",
                        heading = "When Stubborn Puzzles Break the Entire Map",
                        dateStamp = "Ptolemy → Copernicus · Newton → Einstein",
                        narrative = "Ironically, the precision of normal science is what eventually destroys its own paradigm. Because researchers know exactly what their equations predict, stubborn 'anomalies'—like Ptolemaic planetary epicycles multiplying out of control, or black-body radiation defying classical physics—stick out like sore thumbs. When major anomalies resist every patch, the field enters 'crisis.' Suddenly, younger or outsider scientists propose radical rival frameworks—Copernicus moving Earth, Einstein curving spacetime. Once the new framework wins, textbooks are rewritten and a 'paradigm shift' reshapes the entire discipline.",
                        primarySourceQuote = "The successive transition from one paradigm to another via revolution is the usual developmental pattern of mature science.",
                        primarySourceAuthor = "Thomas S. Kuhn · The Structure of Scientific Revolutions, Chapter II (1962)",
                        globalContextNote = "In twentieth-century geology, Alfred Wegener's 1912 continental drift hypothesis was dismissed for decades until 1960s seafloor magnetic striping triggered the plate-tectonics paradigm shift.",
                        proScholarNote = "Kuhn compared paradigm shifts to Gestalt visual switches (like the duck-rabbit illusion): the same raw data—such as a swinging stone—was seen by Aristotelians as 'constrained fall' and by Galileo as a 'pendulum.'",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Accumulating anomalies push normal science into crisis, opening the door for a revolutionary paradigm shift that redefines the field's foundational rules."
                    ),
                    StoryCard(
                        id = "phil_le_c_kuh_3",
                        chapterLabel = "CHAPTER III · INCOMMENSURABILITY & LAKATOS",
                        heading = "Is Science Rational Across Paradigm Shifts?",
                        dateStamp = "Kuhn vs. Imre Lakatos (1970)",
                        narrative = "Kuhn sparked a fierce philosophical storm with his thesis of 'incommensurability': rival paradigms define core terms (like 'mass' in Newton versus Einstein) so differently that there is no neutral, theory-free measuring stick to compare them mechanically. Critics accused Kuhn of turning science into 'mob psychology' and relativism. Kuhn pushed back, citing five shared scientific values—accuracy, consistency, scope, simplicity, and fruitfulness. Meanwhile, Imre Lakatos bridged Popper and Kuhn with 'research programmes': keep a shielded 'hard core' while judging whether its 'protective belt' generates bold new predictions or merely degenerating excuses.",
                        globalContextNote = "Paul Feyerabend pushed Kuhn's critique even further in Against Method (1975), arguing that strict methodological rulebooks would have strangled Galileo—a provocative view called 'epistemological anarchism.'",
                        proScholarNote = "Lakatos's Methodology of Scientific Research Programmes (1970) preserves rational progress without naive falsification: a programme is 'progressive' if theoretical shifts predict novel corroborated facts, and 'degenerating' if it only invents post-hoc patches.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Even without a mechanical rubric, rival paradigms can be compared rationally by shared epistemic values and Lakatos's test of whether they keep predicting novel discoveries."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_kuh_1",
                        prompt = "Order the stages of Thomas Kuhn's cycle of scientific revolutions in sequence.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_kuh_o1", "Normal science solves detailed puzzles inside a shared paradigm", "Stage 1"),
                            ChronologyEventItem("phil_le_kuh_o2", "Persistent anomalies resist standard fixes and trigger disciplinary crisis", "Stage 2"),
                            ChronologyEventItem("phil_le_kuh_o3", "A revolutionary paradigm shift replaces the old framework and rewrites textbooks", "Stage 3")
                        ),
                        historianExplanation = "Kuhn's cycle flows from normal science to anomaly-driven crisis, followed by revolutionary paradigm replacement and a new era of normal science."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_kuh_2",
                        prompt = "Match each theorist or term with its defining contribution.",
                        pairs = listOf(
                            ConceptPair("phil_le_kuh_m1", "Normal Science", "Routine, high-precision puzzle-solving conducted inside an accepted scientific paradigm"),
                            ConceptPair("phil_le_kuh_m2", "Incommensurability", "The absence of a fully neutral, shared language or metric across rival paradigms"),
                            ConceptPair("phil_le_kuh_m3", "Lakatos's Hard Core", "Central theoretical commitments shielded by a revisable belt judged by progressive new predictions")
                        ),
                        historianExplanation = "Kuhn diagnosed normal science and incommensurability, while Lakatos reconciled Kuhn's history with Popper's rationality through progressive versus degenerating research programmes."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_kuh_3",
                        prompt = "Critics accused Thomas Kuhn of claiming that paradigm shifts are irrational popularity contests. How did Kuhn and Imre Lakatos answer that charge?",
                        excerpt = "Normal science, the activity in which most scientists inevitably spend almost all their time, is predicated on the assumption that the scientific community knows what the world is like.",
                        options = listOf(
                            "They agreed that scientific theories are chosen purely by political votes with zero connection to observation",
                            "Kuhn emphasized five shared scientific values (accuracy, consistency, scope, simplicity, fruitfulness), while Lakatos showed programmes can be rationally judged by whether they progressively predict novel facts",
                            "They argued that no paradigm has ever changed since Aristotle",
                            "They claimed every scientific anomaly immediately falsifies all mathematics"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Neither Kuhn nor Lakatos endorsed pure relativism: Kuhn highlighted shared epistemic values (applied with judgment rather than an algorithm), and Lakatos introduced objective criteria for progressive versus degenerating programmes.",
                        distractorNudges = mapOf(
                            0 to "Kuhn explicitly rejected the 'mob psychology' caricature in his 1969 Postscript and 1977 essay 'Objectivity, Value Judgment, and Theory Choice.'",
                            2 to "The entire point of Kuhn's book is documenting dramatic historical paradigm shifts such as Copernicus and Einstein.",
                            3 to "Anomalies trigger puzzle-solving or crisis in empirical paradigms, not the collapse of pure mathematics."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Structure of Scientific Revolutions", "Thomas S. Kuhn (1962 / 1970)", "Defines normal science, paradigms, anomalies, crisis, revolutions, and incommensurability."),
                    HistorianSource("Falsification and the Methodology of Scientific Research Programmes", "Imre Lakatos (1970)", "Bridges Popper and Kuhn through hard cores, protective belts, and progressive problemshifts."),
                    HistorianSource("The Essential Tension: Objectivity, Value Judgment, and Theory Choice", "Thomas S. Kuhn (1977)", "Articulates the five shared epistemic values guiding rational paradigm comparison.")
                )
            ),

            // ── LESSON 11 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m3_indian_pramana",
                eraId = "phil_le_mod3",
                orderInEra = 3,
                title = "Classical Indian Epistemology: Nyāya Pramāṇas & Jain Anekāntavāda",
                subtitle = "Pramāṇa theory, Pratyakṣa, Anumāna & Vyāpti, Upamāna, Śabda, Cārvāka empiricism & Jain perspectivalism",
                region = "Indian & Global Epistemology",
                dateLabel = "c. 500 BCE – 1300 CE · Nyāya, Cārvāka & Jain Schools",
                readMinutes = 7,
                xpReward = 165,
                hookQuestion = "How did ancient Indian logicians build a four-channel epistemology—and why did Jain philosophers insist every single claim begins with 'from a certain standpoint'?",
                overviewSummary = "Master classical India's rich Pramāṇa epistemology: Nyāya's four valid sources of knowledge and five-step inference, Cārvāka's radical empiricist critique, and Jain Anekāntavāda's discipline of epistemic humility.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_pra_1",
                        chapterLabel = "CHAPTER I · THE FOUR NYĀYA PRAMĀṆAS",
                        heading = "How Do We Know? India's Systematic Knowledge Toolkit",
                        dateStamp = "Akṣapāda Gautama · Nyāya Sūtra (c. 200 CE)",
                        narrative = "For over two millennia, Indian philosophical schools opened every serious debate by asking: 'What are your Pramāṇas—your valid instruments of knowledge?' Akṣapāda Gautama's Nyāya Sūtra codified four distinct channels: Pratyakṣa (direct sensory perception), Anumāna (structured inference), Upamāna (learning by structured comparison, like recognizing a wild ox from a cow), and Śabda (testimony of a trustworthy, competent expert—an āpta). Unlike Western epistemology's long neglect of testimony, Nyāya placed reliable human testimony right alongside perception and logic from day one.",
                        primarySourceQuote = "Perception, inference, comparison, and verbal testimony—these are the means of valid cognition (pramāṇa).",
                        primarySourceAuthor = "Akṣapāda Gautama · Nyāya Sūtra 1.1.3 (c. 2nd century CE)",
                        globalContextNote = "Nyāya's acceptance of Śabda (trustworthy expert testimony) as an irreducible Pramāṇa anticipates 21st-century analytic social epistemology by nearly two thousand years.",
                        proScholarNote = "Nyāya distinguishes pramā (veridical cognition) from apramā (error, doubt, or hypothetical counterfactual), requiring both a valid instrument (pramāṇa) and an absence of cognitive defects (doṣa)—paralleling contemporary Reliabilist and anti-luck theories.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Classical Indian philosophy was purely mystical spirituality with little interest in formal logic or rigorous debate.",
                            "The Nyāya, Buddhist (Dignāga, Dharmakīrti), and Navya-Nyāya schools produced some of humanity's most formal, hyper-technical logic, debate rules (vāda), and epistemology."
                        ),
                        plainEnglishTakeaway = "Nyāya maps human knowing onto four distinct engines: perception (Pratyakṣa), inference (Anumāna), comparison (Upamāna), and expert testimony (Śabda)."
                    ),
                    StoryCard(
                        id = "phil_le_c_pra_2",
                        chapterLabel = "CHAPTER II · ANUMĀNA, VYĀPTI & CĀRVĀKA'S CHALLENGE",
                        heading = "Smoke on the Hill: India's Five-Step Syllogism",
                        dateStamp = "Nyāya Pañcāvayava vs. Cārvāka Empiricism",
                        narrative = "Whereas Aristotle's syllogism stayed abstract, Nyāya built a five-step inferential proof (Pañcāvayava) explicitly uniting deduction with real-world evidence: (1) Claim—'The hill has fire'; (2) Reason—'Because it has smoke'; (3) Universal Rule + Corroborating Example—'Wherever there is smoke, there is fire, as in a kitchen hearth' (vyāpti, invariable concomitance); (4) Application—'This hill has smoke'; (5) Conclusion—'Therefore, it has fire.' Centuries before David Hume, India's materialist Cārvāka school attacked Anumāna sharply: since you cannot observe ALL future fires, vyāpti can never be proved—leaving perception alone!",
                        primarySourceQuote = "Where there is smoke, there is fire, as in a kitchen; not so in a lake where there is no fire.",
                        primarySourceAuthor = "Vātsyāyana · Nyāya-Bhāṣya Commentary on Inference & Vyāpti (c. 5th century CE)",
                        globalContextNote = "Cārvāka's skepticism toward establishing universal invariable concomitance (vyāpti) from finite observations directly anticipates David Hume's 1748 Problem of Induction by over a millennium.",
                        proScholarNote = "Later Navya-Nyāya ('New Logic', founded by Gaṅgeśa Upādhyāya in 14th-century Mithila) perfected an intricate technical vocabulary of qualifiers (avacchedaka) to catch 'upādhi' (hidden conditioning factors—like wet fuel) that defeat faulty vyāpti generalizations.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Nyāya's five-step inference anchors logic in real-world invariable links (vyāpti), while Cārvāka's critique anticipates Hume's Problem of Induction by centuries."
                    ),
                    StoryCard(
                        id = "phil_le_c_pra_3",
                        chapterLabel = "CHAPTER III · JAIN ANEKĀNTAVĀDA & SYĀDVĀDA",
                        heading = "Many-Sided Reality & The Discipline of Epistemic Humility",
                        dateStamp = "Jain Epistemology · Mahāvīra & Siddhasena Divākara",
                        narrative = "Picture seven blindfolded travelers touching different parts of an elephant—one grabs a tusk and shouts 'spear!', another grabs the ear and insists 'fan!' Jain philosophy turned this classic parable into two rigorous logical doctrines: Anekāntavāda (reality is inherently many-sided) and Syādvāda (sevenfold conditional predication, prefacing claims with syāt—'from a certain perspective'). Crucially, Jain thinkers were NOT lazy relativists saying 'everything is equally true.' They demanded intellectual precision: specify the exact substance, place, time, and aspect before calling an opponent flatly wrong.",
                        primarySourceQuote = "In some respects it is; in some respects it is not; in some respects it both is and is not; in some respects it is indescribable.",
                        primarySourceAuthor = "Mallisena · Syādvādamañjarī (codifying classic Jain Saptabhaṅgī sevenfold predication)",
                        globalContextNote = "Jain non-absolutism (Anekāntavāda) fostered intellectual ahimsa (non-violence in debate) across ancient India—anticipating modern perspectival realism and Niels Bohr's complementarity in quantum physics.",
                        proScholarNote = "In Jain logic, Nayavāda (theory of standpoints) prevents ekānta (one-sided dogmatism) by treating rival philosophical claims as partial truths (nayas) whose contradictions dissolve once their qualifying parameters—dravya (substance), kṣetra (space), kāla (time), and bhāva (state)—are made explicit.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Jain Anekāntavāda and Syādvāda reject both rigid dogma and lazy relativism: complex truths require stating the exact standpoint and context of your claim."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_pra_1",
                        prompt = "Order these milestones in classical Indian epistemology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_pra_o1", "Akṣapāda Gautama codifies four Pramāṇas in the Nyāya Sūtra", "c. 2nd century CE"),
                            ChronologyEventItem("phil_le_pra_o2", "Vātsyāyana writes the foundational Nyāya-Bhāṣya commentary on five-step inference", "c. 5th century CE"),
                            ChronologyEventItem("phil_le_pra_o3", "Gaṅgeśa Upādhyāya launches Navya-Nyāya formal epistemology in Mithila", "c. 14th century CE")
                        ),
                        historianExplanation = "Indian logic evolved continuously from Gautama's Sūtras and Vātsyāyana's commentary to Gaṅgeśa's hyper-formal Navya-Nyāya system."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_pra_2",
                        prompt = "Match each Sanskrit epistemic term with its exact philosophical meaning.",
                        pairs = listOf(
                            ConceptPair("phil_le_pra_m1", "Vyāpti", "Invariable concomitance linking a sign (smoke) universally to an inferred property (fire)"),
                            ConceptPair("phil_le_pra_m2", "Śabda", "Valid knowledge gained from the verbal testimony of a competent, trustworthy authority (āpta)"),
                            ConceptPair("phil_le_pra_m3", "Anekāntavāda", "Jain doctrine of many-sidedness holding that complex reality resists rigid one-sided absolutism")
                        ),
                        historianExplanation = "Vyāpti powers Nyāya inference, Śabda legitimizes expert testimony, and Anekāntavāda disciplines debate against one-sided dogmatism."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_pra_3",
                        prompt = "How did India's Cārvāka school challenge Nyāya's reliance on Anumāna (inference) and Vyāpti (universal concomitance)?",
                        excerpt = "Perception, inference, comparison, and verbal testimony—these are the means of valid cognition (pramāṇa).",
                        options = listOf(
                            "Cārvākas argued that only sacred scripture (Śabda) is reliable and perception should be ignored",
                            "Cārvākas argued that finite past observations can never guarantee a universal exception-free link (vyāpti) across all unobserved times and places, accepting only direct perception (Pratyakṣa)",
                            "Cārvākas claimed Jain Syādvāda proved every statement is simultaneously false",
                            "Cārvākas rejected perception because sensory organs exist only inside dreams"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Like David Hume centuries later, Cārvāka materialists noted that inferring an exception-free universal rule (vyāpti) from limited past instances is vulnerable to hidden limiting conditions (upādhis).",
                        distractorNudges = mapOf(
                            0 to "Cārvākas famously rejected scriptural authority (Śabda) outright, relying strictly on Pratyakṣa (perception).",
                            2 to "Syādvāda qualifies truth by standpoint rather than claiming every proposition is false.",
                            3 to "Cārvākas were committed materialist empiricists who trusted direct sensory perception above all else."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Nyāya Sūtra & Nyāya-Bhāṣya", "Akṣapāda Gautama & Vātsyāyana (trans. Ganganatha Jha)", "Primary foundation of classical Indian Pramāṇa epistemology and five-step inference."),
                    HistorianSource("Perception: An Essay on Classical Indian Theories of Knowledge", "Bimal Krishna Matilal (1986)", "Bridge work bringing Nyāya, Buddhist, and Cārvāka epistemology into dialogue with analytic philosophy."),
                    HistorianSource("The Central Philosophy of Jainism (Anekāntavāda)", "Bimal Krishna Matilal (1981)", "Clear analysis of Anekāntavāda, Syādvāda, and non-absolutist logic.")
                )
            ),

            // ── LESSON 12 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m3_bayesian_uncertainty",
                eraId = "phil_le_mod3",
                orderInEra = 4,
                title = "Bayesian Epistemology: Thinking in Probabilities",
                subtitle = "Credences vs. binary belief, Bayes' Theorem, Dutch Book arguments, calibration & base rates",
                region = "Philosophy of Science",
                dateLabel = "1763 – Present · Bayes, Ramsey & de Finetti",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Why does treating belief as a percentage dial (0% to 100%) instead of an ON/OFF switch protect you from getting outsmarted by uncertainty?",
                overviewSummary = "Upgrade from binary true/false thinking to Bayesian epistemology: understand credences, Bayes' Theorem, Dutch Book coherence proofs, and calibrated probability updating.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_bay_1",
                        chapterLabel = "CHAPTER I · CREDENCES OVER ON/OFF BELIEF",
                        heading = "Why Real-World Wisdom Lives Between 0% and 100%",
                        dateStamp = "Thomas Bayes (1763) & Frank Ramsey (1926)",
                        narrative = "Traditional logic treats beliefs like binary light switches: either you believe a claim, disbelieve it, or suspend judgment. Yet real life rarely gives 100% certainty. You might be 99% sure the sun rises tomorrow, 70% sure a new drug works, and 15% sure it rains at noon. Bayesian epistemology replaces flat ON/OFF belief with 'credences'—precise numerical degrees of confidence between 0 and 1. Crucially, Bayes' Theorem gives you the exact mathematical gearbox for updating your prior credence whenever fresh evidence arrives, multiplying prior odds by the evidence's diagnostic likelihood ratio.",
                        primarySourceQuote = "The laws of probability are laws of consistency, an extension to partial beliefs of formal logic, the logic of consistency.",
                        primarySourceAuthor = "Frank P. Ramsey · Truth and Probability (1926)",
                        globalContextNote = "Published posthumously in 1763 by Reverend Thomas Bayes and Richard Price—and formalized independently by Pierre-Simon Laplace—Bayes' Theorem now powers spam filters, medical triage, and modern AI inference.",
                        proScholarNote = "Bayes' Rule states P(H|E) = [P(E|H) · P(H)] / P(E). Notice why extraordinary claims demand extraordinary evidence: when the prior P(H) is tiny, even an impressive likelihood P(E|H) only yields a high posterior if false positives P(E|¬H) are even tinier.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Bayesian updating means your final probability is purely subjective opinion because you start with a 'prior.'",
                            "As independent streams of strong evidence accumulate, Bayes' Theorem forces vastly different reasonable priors to converge toward the same objective truth ('washing out of the priors')."
                        ),
                        plainEnglishTakeaway = "Bayes' Theorem combines your starting base rate (prior) with how strongly new evidence separates competing theories (likelihood ratio) to produce an updated probability."
                    ),
                    StoryCard(
                        id = "phil_le_c_bay_2",
                        chapterLabel = "CHAPTER II · THE DUTCH BOOK ARGUMENT",
                        heading = "Why Violating Probability Rules Guarantees a Sure Loss",
                        dateStamp = "Frank Ramsey (1926) & Bruno de Finetti (1937)",
                        narrative = "Why MUST rational credences obey the strict axioms of probability (like adding up to 100% for 'Rain' plus 'No Rain')? Cambridge prodigy Frank Ramsey and Italian mathematician Bruno de Finetti proved a stunning result called the Dutch Book Argument. Imagine your credences represent fair odds you'd bet on. If you simultaneously assign 60% credence to 'Rain' and 60% to 'No Rain' (summing to 120%), a clever bookmaker can construct a combo of bets that you judge fair—yet which GUARANTEES you lose money no matter what weather happens! Probabilistic coherence is the logic of partial belief.",
                        primarySourceQuote = "Probability does not exist [as an external metaphysical ghost]; coherence is the sole condition required of subjective evaluations.",
                        primarySourceAuthor = "Bruno de Finetti · Foresight: Its Logical Laws, Its Subjective Sources (1937)",
                        globalContextNote = "Prediction markets, weather forecasters, and quantitative risk teams operationalize Ramsey's betting-odds interpretation daily to measure collective uncertainty honestly.",
                        proScholarNote = "A synchronic Dutch Book proves credences at a single time must satisfy Kolmogorov's axioms (non-negativity, normalization, finite additivity); a diachronic Dutch Book (Teller 1973, Lewis 1999) further proves rational agents must update via Bayesian conditionalization.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "The Dutch Book Argument proves inconsistent probabilities are like logical contradictions in slow motion—leaving you vulnerable to guaranteed self-defeat."
                    ),
                    StoryCard(
                        id = "phil_le_c_bay_3",
                        chapterLabel = "CHAPTER III · CALIBRATION & SUPERFORECASTING",
                        heading = "How to Measure Whether Your Confidence Matches Reality",
                        dateStamp = "Philip Tetlock · Good Judgment Project (2015)",
                        narrative = "Probabilistic coherence alone isn't enough—a wildly overconfident person can have mathematically consistent credences that are constantly wrong! Enter 'calibration' and scoring rules like the Brier Score. You are well-calibrated when events you rate as 70% likely actually happen roughly 70% of the time, and events you call 95% likely happen 95% of the time. Psychologist Philip Tetlock's multi-year forecasting tournaments proved that ordinary 'superforecasters' who anchor in base rates, make frequent small Bayesian updates, and track their calibration routinely outperform celebrity pundits.",
                        globalContextNote = "Modern weather apps train meteorologists on calibration daily: when a calibrated forecast says '30% chance of rain' across 100 days, it genuinely rains on roughly 30 of those days.",
                        proScholarNote = "Epistemic utility theory (Joyce 1998) provides a non-pragmatic 'accuracy-dominance' proof: using strictly proper scoring rules like the Brier score, any non-probabilistic credence set is strictly closer to truth-inaccuracy across ALL possible worlds than a coherent Bayesian counterpart.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Good Bayesian thinkers don't just stay consistent—they respect base rates, update in calibrated increments, and score their predictions honestly against reality."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_bay_1",
                        prompt = "Order these milestones in Bayesian epistemology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_bay_o1", "Thomas Bayes' Essay on inverse probability is published posthumously", "1763"),
                            ChronologyEventItem("phil_le_bay_o2", "Frank Ramsey connects partial beliefs to betting odds and Dutch Books", "1926"),
                            ChronologyEventItem("phil_le_bay_o3", "James Joyce proves probability axioms via pure truth-accuracy dominance", "1998")
                        ),
                        historianExplanation = "Bayesianism grew from Bayes' 1763 theorem and Ramsey's 1926 Dutch Book coherence argument to modern accuracy-first epistemic utility proofs."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_bay_2",
                        prompt = "Match each Bayesian concept with its exact definition.",
                        pairs = listOf(
                            ConceptPair("phil_le_bay_m1", "Credence", "A numerical degree of belief between 0 and 1 capturing confidence under uncertainty"),
                            ConceptPair("phil_le_bay_m2", "Dutch Book", "A combination of individually accepted bets guaranteeing a sure loss due to incoherent probabilities"),
                            ConceptPair("phil_le_bay_m3", "Calibration", "How closely your predicted confidence percentages match actual real-world event frequencies")
                        ),
                        historianExplanation = "Credences quantify uncertainty, Dutch Books enforce logical coherence, and calibration tests whether your numbers genuinely match reality."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_bay_3",
                        prompt = "A rare defect affects only 1 in 1,000 microchips. A scanner detects real defects 99% of the time, yet has a 5% false-positive rate on good chips. A chip flags positive. What does Bayesian reasoning tell you?",
                        excerpt = "The laws of probability are laws of consistency, an extension to partial beliefs of formal logic, the logic of consistency.",
                        options = listOf(
                            "The chip is 99% certain to be defective because the scanner's sensitivity is 99%",
                            "Because the prior base rate is tiny (1 in 1,000) and 5% of 999 good chips produce ~50 false alarms, the true posterior probability of a defect is under 2%—requiring a second confirming test",
                            "Bayes' Theorem cannot be used whenever false positives exceed 1%",
                            "You should ignore the scanner completely and assign 50/50 probability"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Out of 1,000 chips, ~1 true defect flags positive while ~50 healthy chips flag falsely; 1 / 51 ≈ 1.96%. Ignoring the tiny prior base rate is textbook base-rate neglect.",
                        distractorNudges = mapOf(
                            0 to "Confusing P(Positive | Defect) = 99% with P(Defect | Positive) is the classic Prosecutor's / Base-Rate Fallacy.",
                            2 to "Bayes' Theorem is specifically built to handle imperfect tests with known false-positive rates.",
                            3 to "The positive scan still multiplies the odds nearly twenty-fold (from 0.1% to ~2%)—it just doesn't jump to 99%."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Truth and Probability", "Frank P. Ramsey (1926)", "Establishes subjective probability, credences, and the first Dutch Book justification."),
                    HistorianSource("Bayesian Epistemology", "Luc Bovens & Stephan Hartmann (2003)", "Rigorous introduction to coherence, conditionalization, and confirmation theory."),
                    HistorianSource("Superforecasting: The Art and Science of Prediction", "Philip E. Tetlock & Dan Gardner (2015)", "Empirical evidence on base rates, calibration, and incremental Bayesian updating.")
                )
            )
        )
    )

    val module4 = HistoricalEra(
        id = "phil_le_mod4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "Language, Social Epistemology & AI Knowledge",
        subtitle = "Meaning, Testimony, Epistemic Injustice & Machine Knowing",
        dateRange = "1892 – Present",
        bannerResId = null,
        artifactName = "Frege's Sinn/Bedeutung, Wittgenstein & Epistemic Virtues",
        artifactOrigin = "Jena, Cambridge, Oxford & Global AI Labs · 1892 – Present",
        artifactDescription = "From Gottlob Frege and Ludwig Wittgenstein on language and meaning to Miranda Fricker's epistemic injustice, AI symbol grounding, and the lifelong intellectual virtues.",
        lessons = listOf(
            // ── LESSON 13 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m4_language_meaning",
                eraId = "phil_le_mod4",
                orderInEra = 1,
                title = "Philosophy of Language: Sense, Reference & Language Games",
                subtitle = "Frege's Sense vs. Reference, Russell's definite descriptions, and Wittgenstein's 'meaning is use'",
                region = "Argumentation & Method",
                dateLabel = "1892 – 1953 · Frege, Russell & Wittgenstein",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "If 'The Morning Star' and 'The Evening Star' both name the exact same planet Venus, why was discovering they are identical a huge astronomical breakthrough?",
                overviewSummary = "Trace the linguistic turn in philosophy: Frege's Sense vs. Reference, Russell's logical unpacking of descriptions, and Wittgenstein's dramatic leap from picture theory to everyday language games.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_lan_1",
                        chapterLabel = "CHAPTER I · FREGE'S SENSE & REFERENCE",
                        heading = "Why 'Venus = Venus' Is Boring Yet 'Morning Star = Evening Star' Is Discovery",
                        dateStamp = "Gottlob Frege · Jena (1892)",
                        narrative = "For centuries, thinkers assumed a word's meaning was simply the object it points to in the world. In 1892, German logician Gottlob Frege shattered that naive view with one elegant puzzle. Ancient astronomers named the bright dawn star 'Hesperus' and the dusk star 'Phosphorus,' before discovering both were the exact same planet—Venus. If meaning were ONLY the object pointed to (Reference / Bedeutung), then 'Morning Star = Evening Star' would say nothing more than 'Venus = Venus'! Frege solved the puzzle by introducing Sense (Sinn)—the distinct mode of presentation through which a word grasps its object.",
                        primarySourceQuote = "It is natural, now, to think of there being connected with a sign, besides that to which the sign refers, what I should like to call the sense of the sign, wherein the mode of presentation is contained.",
                        primarySourceAuthor = "Gottlob Frege · On Sense and Reference (Über Sinn und Bedeutung, 1892)",
                        globalContextNote = "Frege's distinction also solves puzzles in law and cognitive science: you can believe 'Superman can fly' while disbelieving 'Clark Kent can fly' because the two names carry different Senses pointing to one Reference.",
                        proScholarNote = "Frege further explained why empty names like 'Odysseus' still have intelligible Sense (Sinn) without Reference (Bedeutung); Bertrand Russell (1905, 'On Denoting') later analyzed definite descriptions like 'The present King of France is bald' as quantified existential conjunctions (∃x(Kx ∧ ∀y(Ky → y=x) ∧ Bx))—making the sentence cleanly false rather than nonsensical.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Two words that point to the exact same real-world object always carry the exact same meaning and can be swapped freely in every sentence.",
                            "Frege proved expressions with identical Reference can differ radically in Sense, so swapping them inside belief reports ('Lois believes Superman flies') can turn a true sentence false."
                        ),
                        plainEnglishTakeaway = "Reference is the real-world object a word points to; Sense is the angle or path of thought by which you grasp it."
                    ),
                    StoryCard(
                        id = "phil_le_c_lan_2",
                        chapterLabel = "CHAPTER II · WITTGENSTEIN'S TWO PHILOSOPHIES",
                        heading = "From Logical Pictures to Living Language Games",
                        dateStamp = "Tractatus (1921) → Investigations (1953)",
                        narrative = "Few philosophers have ever demolished their own masterpiece as boldly as Ludwig Wittgenstein. As a young soldier in World War I, he wrote the Tractatus Logico-Philosophicus, arguing language works like a crisp architectural blueprint mirroring atomic facts—and concluding 'Whereof one cannot speak, thereof one must be silent.' Years later in Cambridge, Wittgenstein realized real human speech is NOT one rigid mirror! We joke, promise, pray, curse, command, and measure. In Philosophical Investigations (1953), he declared that meaning lives inside social 'language games'—and for most words, meaning is simply their disciplined use.",
                        primarySourceQuote = "For a large class of cases—though not for all—in which we employ the word 'meaning' it can be defined thus: the meaning of a word is its use in the language.",
                        primarySourceAuthor = "Ludwig Wittgenstein · Philosophical Investigations, §43 (1953)",
                        globalContextNote = "Wittgenstein's 'family resemblance' insight—noting that chess, solitaire, and catch share overlapping traits with zero single universal essence—reshaped cognitive psychology's prototype theory and modern linguistics.",
                        proScholarNote = "In Investigations §§243–315, Wittgenstein's Private Language Argument demonstrates that a purely private language intelligible to only one inner mind is impossible because without public, intersubjective standards, 'thinking one is following a rule' collapses into actually following it.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "The later Wittgenstein proved words aren't sterile dictionary labels—they are social tools whose meaning comes from shared rules inside living language games."
                    ),
                    StoryCard(
                        id = "phil_le_c_lan_3",
                        chapterLabel = "CHAPTER III · SPEECH ACTS & PRAGMATIC PRECISION",
                        heading = "When Saying Something Actually Does Something",
                        dateStamp = "J. L. Austin (1962) & H. P. Grice (1975)",
                        narrative = "Building on Wittgenstein's insight that language is action, Oxford philosopher J. L. Austin observed that sentences like 'I pronounce you married' or 'I promise to pay tomorrow' don't passively describe facts—they PERFORM social acts that alter rights and duties the instant they are spoken. Meanwhile, Paul Grice showed how human conversation relies on 'conversational implicature': if a professor's job recommendation letter says only 'He has neat handwriting and arrives on time,' the literal sentences are true, yet every reader instantly grasps the devastating unspoken verdict. Clear reasoning reads both literal logic and pragmatic context.",
                        globalContextNote = "Long before Austin and Grice, classical Indian Mīmāṃsā and Nyāya grammarians (Bhartṛhari and Ānandavardhana) systematically separated literal meaning (abhidhā), secondary metaphor (lakṣaṇā), and suggested implication (vyañjanā).",
                        proScholarNote = "Grice's Cooperative Principle unfolds into four maxims—Quantity (be as informative as needed), Quality (speak truthfully), Relation (be relevant), and Manner (be clear). Deliberately flouting a maxim generates 'conversational implicature' without uttering a literal falsehood.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Language doesn't merely state true or false facts—it performs binding social acts (Austin) and communicates implied meaning through conversational norms (Grice)."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_lan_1",
                        prompt = "Order these milestones in 20th-century philosophy of language chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_lan_o1", "Gottlob Frege distinguishes Sense (Sinn) from Reference (Bedeutung)", "1892"),
                            ChronologyEventItem("phil_le_lan_o2", "Bertrand Russell analyzes definite descriptions in 'On Denoting'", "1905"),
                            ChronologyEventItem("phil_le_lan_o3", "Ludwig Wittgenstein's Philosophical Investigations introduces 'language games'", "1953")
                        ),
                        historianExplanation = "Analytic philosophy of language moved from Frege's 1892 semantics and Russell's 1905 logical analysis to Wittgenstein's 1953 ordinary-language revolution."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_lan_2",
                        prompt = "Match each philosophy-of-language concept with its exact explanation.",
                        pairs = listOf(
                            ConceptPair("phil_le_lan_m1", "Sense (Sinn)", "The distinct mode of presentation or conceptual route through which a term grasps its referent"),
                            ConceptPair("phil_le_lan_m2", "Language Game", "Wittgenstein's term for a rule-governed social practice giving words their living use"),
                            ConceptPair("phil_le_lan_m3", "Speech Act", "An utterance—like promising or sentencing—that performs a social action rather than merely reporting a fact")
                        ),
                        historianExplanation = "Frege's Sense, Wittgenstein's language games, and Austin's speech acts reveal why real human meaning reaches far beyond bare dictionary labeling."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_lan_3",
                        prompt = "Why did Gottlob Frege argue that Reference alone cannot capture a word's complete meaning?",
                        excerpt = "It is natural, now, to think of there being connected with a sign, besides that to which the sign refers, what I should like to call the sense of the sign, wherein the mode of presentation is contained.",
                        options = listOf(
                            "Because physical planets do not exist outside human language",
                            "Because 'The Morning Star = The Evening Star' conveys a genuine empirical discovery whereas 'The Morning Star = The Morning Star' is trivial—even though both expressions refer to the same planet Venus",
                            "Because every word in English has exactly one dictionary definition",
                            "Because Frege rejected logic in favor of pure poetry"
                        ),
                        correctIndex = 1,
                        historianExplanation = "If meaning equaled Reference alone, then two names for Venus would carry identical meaning and the astronomical discovery of their identity would collapse into a trivial tautology.",
                        distractorNudges = mapOf(
                            0 to "Frege was a staunch realist about Venus and mathematical objects; his puzzle concerns how linguistic signs present objects.",
                            2 to "Frege's puzzle isn't about ambiguity—it works even with crisp, unambiguous astronomical names.",
                            3 to "Frege was the founder of modern mathematical logic; he drew the distinction specifically to make logical semantics rigorous."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("On Sense and Reference (Über Sinn und Bedeutung)", "Gottlob Frege (1892)", "Launches modern semantics by separating conceptual Sense from external Reference."),
                    HistorianSource("Philosophical Investigations", "Ludwig Wittgenstein (1953)", "Pioneers language games, family resemblance, and the Private Language Argument."),
                    HistorianSource("How to Do Things with Words & Logic and Conversation", "J. L. Austin (1962) & H. P. Grice (1975)", "Establish speech-act theory and pragmatic conversational implicature.")
                )
            ),

            // ── LESSON 14 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m4_social_epistemology",
                eraId = "phil_le_mod4",
                orderInEra = 2,
                title = "Testimony, Echo Chambers & Epistemic Injustice",
                subtitle = "Division of cognitive labor, epistemic bubbles vs. echo chambers (C. Thi Nguyen), and Miranda Fricker",
                region = "Social & AI Epistemology",
                dateLabel = "1990 – Present · Goldman, Fricker & Nguyen",
                readMinutes = 6,
                xpReward = 165,
                hookQuestion = "Almost everything you know—from your own birthday to DNA—came from other people. How do echo chambers and hidden bias corrupt how communities know?",
                overviewSummary = "Explore social epistemology: why human knowledge relies on cognitive interdependence, C. Thi Nguyen's crucial distinction between epistemic bubbles and echo chambers, and Miranda Fricker's epistemic injustice.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_soc_1",
                        chapterLabel = "CHAPTER I · WE KNOW TOGETHER",
                        heading = "The Myth of the Lone Genius & The Epistemology of Testimony",
                        dateStamp = "Social Epistemology · Philip Kitcher & Alvin Goldman",
                        narrative = "René Descartes imagined discovering truth locked alone inside a quiet room. Yet pause and audit your own mind: have you personally measured Earth's distance from the sun, sequenced a virus, or verified your own birth certificate? Over 95% of human knowledge comes through 'testimony'—relying on a vast division of cognitive labor among scientists, journalists, doctors, and peers. Social epistemology shifts the spotlight from solo minds to knowledge communities: how should we calibrate trust in experts, spot manufactured consensus, and design institutions that reward honesty over tribal applause?",
                        primarySourceQuote = "A great deal of our knowledge is social, dependent on the testimony of others and the epistemic health of the institutions through which information travels.",
                        primarySourceAuthor = "Alvin I. Goldman · Knowledge in a Social World (1999)",
                        globalContextNote = "Recall Lesson 11: classical Indian Nyāya already honored Śabda (testimony of an āpta—a competent, honest speaker) as a primary Pramāṇa, showing that social epistemology has deep global roots.",
                        proScholarNote = "Testimony epistemology debates 'Reductionism' (David Hume: testimony is justified only via prior personal inductive verification of speaker track records) against 'Anti-Reductionism' (Thomas Reid: we hold a default rational entitlement to trust testimony unless undefeated red flags appear).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Nobody is an epistemic island: almost everything we know depends on trustworthy testimony and healthy, self-correcting knowledge institutions."
                    ),
                    StoryCard(
                        id = "phil_le_c_soc_2",
                        chapterLabel = "CHAPTER II · BUBBLES VS. ECHO CHAMBERS",
                        heading = "Why Showing Facts Pops a Bubble—Yet Feeds an Echo Chamber",
                        dateStamp = "C. Thi Nguyen · Episteme (2020)",
                        narrative = "We casually toss around 'echo chamber' and 'filter bubble' as synonyms, yet philosopher C. Thi Nguyen proved they are two totally different traps! An 'epistemic bubble' is a passive social network that simply omits outside voices—like an algorithm showing only your favorite hobbyists. Popping a bubble is easy: expose people to missing evidence. An 'echo chamber,' by contrast, is an active social cult structure that pre-emptively discredits all outsiders as liars or conspirators. Inside an echo chamber, confronting someone with outside facts actually BACKFIRES—confirming their belief that 'outsiders are attacking us!'",
                        primarySourceQuote = "An epistemic bubble is a social epistemic structure in which other relevant voices have been left out; an echo chamber is a social epistemic structure from which other relevant voices have been actively discredited.",
                        primarySourceAuthor = "C. Thi Nguyen · Echo Chambers and Epistemic Bubbles, Episteme (2020)",
                        globalContextNote = "Nguyen's distinction explains why naive 'fact-check spam' often fails in polarized online communities: escaping an echo chamber requires rebuilding personal trust first, not shouting statistics across a moat.",
                        proScholarNote = "Echo chambers operate like 'epistemic inoculation' (Jamieson & Cappella 2008): by training members to interpret external counter-evidence as proof of a hostile conspiracy, they turn Popperian falsification upside down into a self-sealing belief loop.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "People trapped in echo chambers are simply uninformed and will immediately change their minds once exposed to accurate facts.",
                            "C. Thi Nguyen showed that while passive epistemic bubbles dissolve with missing info, echo chambers actively weaponize distrust—making external fact-checks trigger defensive reinforcement unless trust is rebuilt."
                        ),
                        plainEnglishTakeaway = "Epistemic bubbles merely leave outside voices out; echo chambers actively train members to distrust every outside voice—requiring trust-building before facts can land."
                    ),
                    StoryCard(
                        id = "phil_le_c_soc_3",
                        chapterLabel = "CHAPTER III · MIRANDA FRICKER'S EPISTEMIC INJUSTICE",
                        heading = "When Prejudice Silences a Knower Before They Speak",
                        dateStamp = "Miranda Fricker · Oxford (2007)",
                        narrative = "Who gets believed—and who gets brushed aside? In her landmark 2007 book Epistemic Injustice, philosopher Miranda Fricker revealed how unfair power harms people specifically IN THEIR CAPACITY AS KNOWERS. First, 'Testimonial Injustice' occurs when identity prejudice (accent, gender, caste, class, or age) automatically deflates a speaker's credibility—like a doctor dismissing a patient's clear symptom report as 'exaggeration.' Second, 'Hermeneutical Injustice' occurs when a society lacks the very shared words or concepts needed to name an experience—as happened before the term 'workplace sexual harassment' or 'postpartum depression' entered public language.",
                        primarySourceQuote = "Testimonial injustice occurs when prejudice causes a hearer to give a deflated level of credibility to a speaker's word; hermeneutical injustice occurs when a gap in collective interpretive resources puts someone at an unfair disadvantage.",
                        primarySourceAuthor = "Miranda Fricker · Epistemic Injustice: Power and the Ethics of Knowing (2007)",
                        globalContextNote = "Fricker's framework now guides medical ethics, courtroom jury instructions, and community journalism—because silencing credible witnesses doesn't merely harm individuals; it blinds society to vital truth.",
                        proScholarNote = "Fricker also notes that unfair credibility distortion isn't just a moral injury—it is an EPISTEMIC loss to the listener and community, blocking true evidence from entering the collective pool and requiring the corrective virtue of 'testimonial justice' (actively neutralizing identity prejudice).",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Epistemic injustice blinds whole societies: testimonial injustice discounts credible speakers through prejudice, while hermeneutical injustice starves marginalized experiences of shared language."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_soc_1",
                        prompt = "Order these milestones in testimony and social epistemology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_soc_o1", "Thomas Reid defends default rational trust in human testimony against Hume", "1764"),
                            ChronologyEventItem("phil_le_soc_o2", "Miranda Fricker publishes Epistemic Injustice defining testimonial and hermeneutical harm", "2007"),
                            ChronologyEventItem("phil_le_soc_o3", "C. Thi Nguyen formally distinguishes epistemic bubbles from echo chambers", "2020")
                        ),
                        historianExplanation = "Social epistemology evolved from Enlightenment testimony debates to 21st-century analyses of epistemic injustice and digital echo chambers."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_soc_2",
                        prompt = "Match each social-epistemology concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_le_soc_m1", "Epistemic Bubble", "An information network that passively omits outside perspectives without breeding active distrust"),
                            ConceptPair("phil_le_soc_m2", "Testimonial Injustice", "Unfairly deflating a speaker's credibility because of identity prejudice"),
                            ConceptPair("phil_le_soc_m3", "Hermeneutical Injustice", "A gap in shared cultural vocabulary that prevents people from naming or communicating a real experience")
                        ),
                        historianExplanation = "Distinguishing bubbles from echo chambers and testimonial from hermeneutical injustice lets us diagnose exactly why communities miss crucial truths."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_soc_3",
                        prompt = "A close-knit online group repeatedly tells members that mainstream doctors and peer-reviewed journals are paid conspirators. When an outsider shares clinical data, group trust in the leader actually INCREASES. How does C. Thi Nguyen diagnose this?",
                        excerpt = "An epistemic bubble is a social epistemic structure in which other relevant voices have been left out; an echo chamber is a social epistemic structure from which other relevant voices have been actively discredited.",
                        options = listOf(
                            "It is a simple epistemic bubble that disappears the moment one accurate chart is posted",
                            "It is an echo chamber: pre-emptive discrediting of outside sources turns counter-evidence into perceived proof of hostile persecution, requiring trust repair rather than mere data dumps",
                            "It proves Miranda Fricker's hermeneutical injustice makes medical vocabulary impossible",
                            "It proves David Hume was right that all human testimony is strictly worthless"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Active pre-emptive discrediting of outsiders is Nguyen's exact hallmark of an echo chamber—explaining the backfire effect when strangers drop raw facts.",
                        distractorNudges = mapOf(
                            0 to "An epistemic bubble suffers only from passive omission, so clear new evidence pops it easily rather than triggering reinforcement.",
                            2 to "Hermeneutical injustice concerns missing shared concepts, whereas this scenario turns on manufactured distrust of outside testimony.",
                            3 to "Even Hume accepted testimony once a speaker's reliability track record is verified; the problem here is pathological distrust."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Epistemic Injustice: Power and the Ethics of Knowing", "Miranda Fricker (2007)", "Introduces testimonial and hermeneutical injustice and the virtue of testimonial justice."),
                    HistorianSource("Echo Chambers and Epistemic Bubbles", "C. Thi Nguyen (Episteme, 2020)", "Draws the rigorous analytical boundary between passive omission bubbles and active distrust echo chambers."),
                    HistorianSource("Knowledge in a Social World", "Alvin I. Goldman (1999)", "Foundational treatise establishing veritistic social epistemology across science, law, and media.")
                )
            ),

            // ── LESSON 15 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m4_ai_epistemology",
                eraId = "phil_le_mod4",
                orderInEra = 3,
                title = "The Epistemology of AI: Can Machines Know?",
                subtitle = "Symbolic AI vs. deep learning, black-box opacity, confabulation, symbol grounding & calibrated AI trust",
                region = "Social & AI Epistemology",
                dateLabel = "1950 – Present · Turing, Searle, Harnad & Modern LLMs",
                readMinutes = 6,
                xpReward = 165,
                hookQuestion = "When a fluent AI writes a brilliant essay on Plato—and invents a fake court case in the next paragraph—does it 'know' anything at all?",
                overviewSummary = "Apply epistemology to artificial intelligence: compare symbolic rules against statistical neural networks, dissect black-box opacity and symbol grounding, and learn how to calibrate rational trust in AI.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_ai_1",
                        chapterLabel = "CHAPTER I · RULES VS. PATTERNS",
                        heading = "From Symbolic Logic Engines to Statistical Black Boxes",
                        dateStamp = "Alan Turing (1950) to Deep Neural Networks",
                        narrative = "Early artificial intelligence (GOFAI—Good Old-Fashioned AI) tried to encode Aristotle's explicit rules straight into software: clear premises in, auditable deductions out. Those symbolic systems were transparent yet brittle—failing the moment messy real-world exceptions appeared. Modern deep learning flipped the script: neural networks absorb billions of examples to learn statistical patterns across billions of numerical weights. They beat grandmasters and fold proteins, yet create a thorny epistemological puzzle called 'opacity': even the engineers who trained a neural network often cannot inspect a single human-readable proof explaining WHY it chose an answer.",
                        primarySourceQuote = "I propose to consider the question, 'Can machines think?' This should begin with definitions of the meaning of the terms 'machine' and 'think.'",
                        primarySourceAuthor = "Alan M. Turing · Computing Machinery and Intelligence, Mind (1950)",
                        globalContextNote = "Medical and legal regulators now wrestle with 'explainable AI' (XAI): if a black-box diagnostic algorithm outperforms human radiologists by 10% yet cannot articulate its justification, does it produce Reliabilist knowledge without internalist understanding?",
                        proScholarNote = "Epistemologists distinguish 'instrument reliability' (Alvin Goldman's externalist track record—like trusting a thermometer) from 'epistemic understanding' (grasping explanatory reasons). An opaque neural net can serve as a high-reliability scientific instrument even when it lacks conscious justification.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Symbolic AI offered transparent rules that broke on messy reality; deep learning delivers astonishing pattern reliability at the cost of black-box opacity."
                    ),
                    StoryCard(
                        id = "phil_le_c_ai_2",
                        chapterLabel = "CHAPTER II · SYMBOL GROUNDING & CONFABULATION",
                        heading = "Why Fluent Token Prediction Is Not Grounded Belief",
                        dateStamp = "John Searle (1980) · Stevan Harnad (1990) · Modern LLMs",
                        narrative = "Read a polished Large Language Model answer and your human brain instinctively hears a knowledgeable speaker. Yet cognitive scientist Stevan Harnad's 'Symbol Grounding Problem' (building on John Searle's 1980 Chinese Room) exposes a subtle gulf: predicting which text token statistically follows the previous token is NOT automatically anchored to lived physical reality or truth-tracking belief. That is why an LLM can summarize constitutional law brilliantly in one breath and smoothly invent a nonexistent Supreme Court ruling in the next—a failure called 'confabulation' or 'hallucination' driven by fluency rather than truth.",
                        primarySourceQuote = "How can the semantic interpretation of a formal symbol system be made intrinsic to the system, rather than just parasitic on the meanings in our heads?",
                        primarySourceAuthor = "Stevan Harnad · The Symbol Grounding Problem, Physica D (1990)",
                        globalContextNote = "Linking LLMs to external calculators, verifiable search tools, and formal proof checkers (neuro-symbolic AI) directly mitigates ungrounded confabulation by re-tethering statistical fluency to verifiable constraints.",
                        proScholarNote = "In Harry Frankfurt's philosophical taxonomy ('On Bullshit', 2005), a liar cares about truth enough to hide it, whereas a pure next-token predictor without grounding tools operates indifferently to truth value—producing plausible-looking 'epistemic artifacts' that fail anti-luck safety checks unless verified.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "If an AI writes with confident, textbook-level fluency and polite citations, it possesses grounded knowledge just like a human scholar.",
                            "Linguistic fluency measures statistical plausibility—not grounded belief or truth verification; without tool grounding and human auditing, fluent models can confabulate fake facts seamlessly."
                        ),
                        plainEnglishTakeaway = "Fluency is not truth: ungrounded statistical text generation can look authoritative while fabricating facts—making verification essential."
                    ),
                    StoryCard(
                        id = "phil_le_c_ai_3",
                        chapterLabel = "CHAPTER III · CALIBRATED EPISTEMIC TRUST IN AI",
                        heading = "Treating AI as a Powerful Instrument—Not an Oracle",
                        dateStamp = "Human-AI Epistemology · 2020s",
                        narrative = "So how should a disciplined thinker actually use AI? Avoid both twin errors: blind automation bias (accepting every fluent paragraph as gospel) and blanket cynicism (ignoring reliable breakthroughs like AlphaFold protein prediction). Apply the exact tools you mastered in Modules I–III! Ask about the domain's track record (Reliabilism), check whether the task has tight verifiable feedback loops (coding, math proofs, cited primary documents), guard against Gettier-style lucky guesses, and keep human responsibility in the loop. You remain the epistemic agent accountable for what you endorse.",
                        globalContextNote = "Across hospitals, courts, and newsrooms, 'human-in-the-loop' standards fail if tired humans rubber-stamp AI outputs—requiring active cognitive friction and independent source verification.",
                        proScholarNote = "Philosophers of technology (such as Shannon Vallor and Emily Bender) warn against 'epistemic deskilling': outsourcing foundational reasoning to opaque tools erodes the very human judgment required to spot subtle machine errors when distribution shifts hit.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Calibrate AI trust by domain reliability and independent verification: treat AI as a high-leverage cognitive instrument, never an unexamined oracle."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_ai_1",
                        prompt = "Order these milestones in machine intelligence and AI epistemology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_ai_o1", "Alan Turing proposes the Imitation Game in 'Computing Machinery and Intelligence'", "1950"),
                            ChronologyEventItem("phil_le_ai_o2", "John Searle's Chinese Room argues syntax manipulation alone lacks semantic understanding", "1980"),
                            ChronologyEventItem("phil_le_ai_o3", "Stevan Harnad formulates the Symbol Grounding Problem for AI systems", "1990")
                        ),
                        historianExplanation = "Debates over machine knowing moved from Turing's behavioral benchmark to Searle's syntax-versus-semantics challenge and Harnad's symbol grounding formulation."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_ai_2",
                        prompt = "Match each AI-epistemology concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_le_ai_m1", "Epistemic Opacity", "Inability of human users or engineers to trace a clear step-by-step reason behind a neural net's output"),
                            ConceptPair("phil_le_ai_m2", "Symbol Grounding Problem", "How abstract tokens or symbols connect intrinsically to real-world meaning rather than merely referencing other symbols"),
                            ConceptPair("phil_le_ai_m3", "Epistemic Deskilling", "Erosion of human critical judgment when thinkers outsource core verification to automated tools")
                        ),
                        historianExplanation = "Understanding opacity, symbol grounding, and deskilling equips citizens to partner with AI critically without surrendering epistemic responsibility."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_ai_3",
                        prompt = "A lawyer pastes an LLM-drafted legal brief into court without checking its cited cases, and two of the citations turn out to be completely fabricated—even though a third citation accidentally matched a real case. How does epistemology diagnose this failure?",
                        excerpt = "How can the semantic interpretation of a formal symbol system be made intrinsic to the system, rather than just parasitic on the meanings in our heads?",
                        options = listOf(
                            "The third matching citation proves the LLM possesses infallible Cartesian certainty",
                            "The lawyer mistook statistical fluency for grounded truth-tracking belief—committing automation bias on an unverified, confabulation-prone artifact where even the one accurate citation was Gettier-like luck",
                            "The incident proves all symbolic logic and formal databases are impossible",
                            "Because the language was grammatical, the brief automatically satisfies deductive soundness"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Ungrounded next-token fluency lacks reliable truth-tracking; accepting it without checking primary legal databases turns even an accidental hit into epistemic luck rather than knowledge.",
                        distractorNudges = mapOf(
                            0 to "One lucky match amid fabricated cases is the opposite of reliable knowledge—it mirrors a Gettier-style accident.",
                            2 to "Formal legal databases and symbolic verifiers exist precisely to ground and verify citations reliably.",
                            3 to "Grammatical polish says nothing about deductive soundness, which demands both valid inference and factually true premises."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Computing Machinery and Intelligence", "Alan M. Turing (Mind, 1950)", "Initiates modern philosophical inquiry into machine thinking and behavioral benchmarks."),
                    HistorianSource("The Symbol Grounding Problem", "Stevan Harnad (Physica D, 1990)", "Articulates why ungrounded symbol manipulation struggles to anchor intrinsic real-world meaning."),
                    HistorianSource("The AI Mirror: How to Reclaim Our Humanity in an Age of Machine Thinking", "Shannon Vallor (2024)", "Examines epistemic deskilling, algorithmic opacity, and cultivating human wisdom alongside AI.")
                )
            ),

            // ── LESSON 16 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_le_m4_intellectual_virtues",
                eraId = "phil_le_mod4",
                orderInEra = 4,
                title = "The Intellectual Virtues: How to Think Clearly for Life",
                subtitle = "Capstone synthesis: Virtue Epistemology (Sosa & Zagzebski), epistemic humility, courage & disciplined doubt",
                region = "Epistemology & Justification",
                dateLabel = "350 BCE – Present · Aristotle, Sosa & Zagzebski",
                readMinutes = 7,
                xpReward = 175,
                hookQuestion = "Why do brilliant people who know every rule of logic still fall for bad arguments—and what character habits separate a clever debater from a genuinely wise thinker?",
                overviewSummary = "Synthesize the entire course through Virtue Epistemology: unite formal logic, scientific testing, Indian Pramāṇa, Bayesian calibration, and social awareness into lifelong intellectual character.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_le_c_vir_1",
                        chapterLabel = "CHAPTER I · FROM RULES TO CHARACTER",
                        heading = "Why Knowing Logic Rules Isn't Enough Without Intellectual Virtue",
                        dateStamp = "Ernest Sosa (1991) & Linda Zagzebski (1996)",
                        narrative = "Here is an uncomfortable secret of cognitive psychology: high IQ and formal logic training often just make people BETTER at inventing clever rationalizations for beliefs they already want to keep! That is why modern 'Virtue Epistemology' shifts the focus from isolated beliefs to the character of the thinker. Ernest Sosa compares knowledge to a skilled archer whose arrow hits the bullseye BECAUSE of reliable skill (Virtue Reliabilism), while Linda Zagzebski emphasizes 'Virtue Responsibilism'—character traits like curiosity, open-mindedness, thoroughness, and honesty that love truth more than winning.",
                        primarySourceQuote = "A belief amounts to knowledge only if it is apt—that is, accurate because adroit, succeeding through the believer's own epistemic competence.",
                        primarySourceAuthor = "Ernest Sosa · A Virtue Epistemology: Apt Belief and Reflective Knowledge (2007)",
                        globalContextNote = "Across civilizations, great epistemological traditions linked clear thinking to character: Aristotle's phronesis (practical wisdom), Indian Nyāya's Vāda (truth-seeking debate vs. Jalpa point-scoring), and Confucian self-cultivation.",
                        proScholarNote = "Sosa's AAA model distinguishes Accuracy (hitting truth), Adroitness (manifesting cognitive skill), and Aptness (hitting truth BECAUSE of skill—solving Gettier luck). Reflective knowledge adds a second layer: knowing that one's competence fits the situation reliably.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Mastering formal fallacies and high intelligence automatically immunizes you against confirmation bias and motivated reasoning.",
                            "Research by Dan Kahan and Keith Stanovich shows smart 'myside bias' actually weaponizes logic to defend tribal beliefs unless anchored by intellectual virtues like humility and open-mindedness."
                        ),
                        plainEnglishTakeaway = "Logic is a sharp blade, not a compass—intellectual virtues like honesty and open-mindedness ensure you use reason to find truth rather than merely win arguments."
                    ),
                    StoryCard(
                        id = "phil_le_c_vir_2",
                        chapterLabel = "CHAPTER II · HUMILITY, COURAGE & OPEN-MINDEDNESS",
                        heading = "Walking the Golden Mean Between Arrogance and Spineless Doubt",
                        dateStamp = "Linda Zagzebski · Virtues of the Mind (1996)",
                        narrative = "Following Aristotle's insight that every virtue sits between two vices, Linda Zagzebski and Heather Battaly map the core habits of clear thinkers. 'Intellectual Humility' owns your blind spots and fallibility—standing between arrogant dogmatism and timid self-erasure. 'Intellectual Courage' defends well-grounded evidence even when your social group boos—standing between reckless stubbornness and cowardly conformity. 'Open-Mindedness' genuinely considers strong rival standpoints (like Jain Anekāntavāda and steel-manning) without collapsing into gullibility. Together, these virtues turn every disagreement into fuel for sharper understanding.",
                        primarySourceQuote = "The desire for truth is the unifying motivation behind all the intellectual virtues—open-mindedness, fairness, courage, and humility.",
                        primarySourceAuthor = "Linda Trinkaus Zagzebski · Virtues of the Mind (1996)",
                        globalContextNote = "Indian Nyāya explicitly separated three debate modes: Vāda (honest collaborative truth-seeking), Jalpa (competitive trickery to win), and Vitaṇḍā (purely destructive caviling)—rewarding intellectual virtue over verbal victory.",
                        proScholarNote = "Contemporary virtue epistemologists also diagnose 'epistemic vices' (Quassim Cassam, Vices of the Mind, 2019)—such as closed-mindedness, epistemic arrogance, and wishful thinking—that systematically obstruct truth-acquisition even in bright minds.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Each intellectual virtue balances twin extremes: humility avoids arrogance and timidity; courage avoids conformity and recklessness; open-mindedness avoids dogma and gullibility."
                    ),
                    StoryCard(
                        id = "phil_le_c_vir_3",
                        chapterLabel = "CHAPTER III · THE INTEGRATED REASONER'S COMPASS",
                        heading = "Uniting Logic, Science, Pramāṇa, Bayes & Social Wisdom",
                        dateStamp = "Capstone Synthesis · Thinking Clearly for Life",
                        narrative = "Look back across the four architectures you now command. From Module I, you test structure (validity vs. soundness), steel-man opponents, and catch hidden premises. From Module II, you banish Gettier luck and anchor beliefs in cross-checked Foundherentism. From Module III, you demand risky Popperian tests, spot Kuhnian paradigms, cross-check Nyāya's four Pramāṇas with Jain perspectival humility, and update credences like a calibrated Bayesian. From Module IV, you audit language, pop echo chambers, resist epistemic injustice, and verify AI instruments. Together, they form one lifelong compass: disciplined doubt joined with fearless curiosity.",
                        globalContextNote = "Whether evaluating a headline, a medical study, a courtroom brief, an AI output, or your own deepest conviction, this integrated philosophical toolkit remains portable across every field and century.",
                        proScholarNote = "Capstone synthesis: epistemic rationality integrates formal consistency (deduction & Bayesian coherence), empirical contact (Pratyakṣa, Popperian falsifiability, Haack's crossword clues), social fairness (Fricker's testimonial justice), and personal character (Sosa's aptness & Zagzebski's intellectual virtues).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "True philosophical mastery isn't memorizing jargon—it is the lifelong habit of checking structure, weighing evidence, updating probabilistically, listening fairly, and loving truth over ego."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_le_ch_vir_1",
                        prompt = "Order these milestones in virtue-centered epistemology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_le_vir_o1", "Aristotle analyzes intellectual virtues including phronesis in Nicomachean Ethics", "c. 340 BCE"),
                            ChronologyEventItem("phil_le_vir_o2", "Ernest Sosa launches modern Virtue Reliabilism linking knowledge to skillful competence", "1980"),
                            ChronologyEventItem("phil_le_vir_o3", "Linda Zagzebski publishes Virtues of the Mind uniting moral and intellectual character", "1996")
                        ),
                        historianExplanation = "Virtue Epistemology draws inspiration from Aristotle's ancient ethics before blossoming into Sosa's skill-centered reliabilism and Zagzebski's character-centered responsibilism."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_le_ch_vir_2",
                        prompt = "Match each virtue-epistemology concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_le_vir_m1", "Apt Belief (Sosa)", "A belief that hits truth specifically because of the thinker's reliable cognitive skill, not luck"),
                            ConceptPair("phil_le_vir_m2", "Intellectual Humility", "Owning one's cognitive limits and fallibility without collapsing into timid self-doubt"),
                            ConceptPair("phil_le_vir_m3", "Nyāya Vāda", "Collaborative, honest philosophical debate aimed at discovering truth rather than defeating a rival")
                        ),
                        historianExplanation = "Sosa's aptness, Zagzebski's intellectual humility, and Nyāya's Vāda converge on a single standard: aligning skill and character with truth."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_le_ch_vir_3",
                        prompt = "An archer fires straight at a target, a sudden freak gust blows the arrow off course, and a second opposite gust accidentally blows it back into the bullseye. How does Ernest Sosa's AAA virtue model diagnose this shot—and its parallel in human belief?",
                        excerpt = "A belief amounts to knowledge only if it is apt—that is, accurate because adroit, succeeding through the believer's own epistemic competence.",
                        options = listOf(
                            "The shot is apt knowledge because the arrow landed in the bullseye regardless of how it got there",
                            "The shot is accurate and adroit, yet NOT apt—because accuracy came from lucky wind gusts rather than skill, mirroring exactly why Gettier cases fail to be knowledge",
                            "The shot proves archers should abandon practice because wind makes skill meaningless",
                            "The shot shows intellectual courage matters more than hitting the target"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Sosa's archer metaphor brilliantly explains Gettier luck: the shot was both skilled (adroit) and on target (accurate), yet its success did not manifest the skill (not apt)—so it falls short of genuine knowledge.",
                        distractorNudges = mapOf(
                            0 to "Equating bullseye alone with knowledge repeats the Gettier mistake of ignoring lucky interference.",
                            2 to "Sosa's point is the exact opposite: genuine knowledge requires reliable competence actually explaining the true outcome.",
                            3 to "Intellectual courage is a responsibilist trait, whereas the archer case specifically defines Sosa's aptness condition."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("A Virtue Epistemology: Apt Belief and Reflective Knowledge", "Ernest Sosa (2007)", "Articulates the AAA (Accuracy, Adroitness, Aptness) solution to Gettier luck and skepticism."),
                    HistorianSource("Virtues of the Mind: An Inquiry into the Nature of Virtue and the Ethical Foundations of Knowledge", "Linda Trinkaus Zagzebski (1996)", "Establishes Virtue Responsibilism centered on truth-loving intellectual character."),
                    HistorianSource("Vices of the Mind: From the Intellectual to the Political", "Quassim Cassam (2019)", "Analyzes how arrogance, closed-mindedness, and epistemic vices derail even educated thinkers.")
                )
            )
        )
    )
}

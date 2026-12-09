package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object LogicEpistemologyCatalog : CourseCatalog {

    override val courseId: String = CourseRegistry.COURSE_LOGIC_EPISTEMOLOGY
    override val title: String = "Logic, Reason & Epistemology"
    override val subtitle: String = "Deductive Validity, Induction, Fallacies, Argument Craft, Gettier Knowledge, Radical Skepticism, Kantian Synthesis & Theories of Justification."
    override val spanLabel: String = "395 BCE – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        LogicEpistemologyModules1And2.module1,
        LogicEpistemologyModules1And2.module2
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "phil_le_tm_plato_380bce",
            yearNumeric = -380,
            yearLabel = "c. 380 BCE",
            eraId = "phil_le_mod2",
            eraTitle = "Theories of Knowledge & Skepticism",
            region = "Epistemology & Justification",
            title = "Plato's Meno & Theaetetus Frame Justified True Belief",
            summary = "Separates genuine knowledge from lucky true opinion by requiring a rational account (logos)—anchoring two millennia of Western epistemology.",
            parallelContext = "Paired with Socratic counterexample testing in the Euthyphro to expose necessary and sufficient conditions.",
            linkedLessonId = "phil_le_m2_jtb_gettier"
        ),
        TimelineMilestone(
            id = "phil_le_tm_aristotle_350bce",
            yearNumeric = -350,
            yearLabel = "c. 350 BCE",
            eraId = "phil_le_mod1",
            eraTitle = "Foundations of Logic & Argumentation",
            region = "Formal & Deductive Logic",
            title = "Aristotle's Prior Analytics Invents Formal Deductive Logic",
            summary = "Introduces variable placeholders and categorical syllogisms showing how structural validity preserves truth independently of content.",
            parallelContext = "Accompanied by Sophistical Refutations cataloging informal fallacies and later Chrysippus's Stoic conditional logic.",
            linkedLessonId = "phil_le_m1_deduction_validity"
        ),
        TimelineMilestone(
            id = "phil_le_tm_zhuangzi_300bce",
            yearNumeric = -300,
            yearLabel = "c. 300 BCE",
            eraId = "phil_le_mod2",
            eraTitle = "Theories of Knowledge & Skepticism",
            region = "Indian & Global Epistemology",
            title = "Zhuangzi's Butterfly Dream & Euclid's Reductio Proof",
            summary = "Daoist master Zhuangzi questions waking certainty through the Butterfly Dream while Euclid proves infinite primes via reductio ad absurdum.",
            parallelContext = "Illustrates how global traditions simultaneously forged poetic epistemic humility and formal mathematical proof.",
            linkedLessonId = "phil_le_m2_radical_skepticism"
        ),
        TimelineMilestone(
            id = "phil_le_tm_sextus_200ce",
            yearNumeric = 200,
            yearLabel = "c. 200 CE",
            eraId = "phil_le_mod2",
            eraTitle = "Theories of Knowledge & Skepticism",
            region = "Skepticism & Rationalism",
            title = "Sextus Empiricus Preserves Pyrrhonian Epoché & Agrippa's Trilemma",
            summary = "Codifies the five skeptical modes of regress, circularity, and arbitrary dogma alongside suspension of judgment (epoché) for tranquility.",
            parallelContext = "Parallels classical Indian Nyāya–Mīmāṃsā debates over infinite regress (anavasthā) and self-validating cognition.",
            linkedLessonId = "phil_le_m2_structure_justification"
        ),
        TimelineMilestone(
            id = "phil_le_tm_descartes_1641",
            yearNumeric = 1641,
            yearLabel = "1641",
            eraId = "phil_le_mod2",
            eraTitle = "Theories of Knowledge & Skepticism",
            region = "Skepticism & Rationalism",
            title = "Descartes Publishes Meditations on First Philosophy",
            summary = "Deploys methodical doubt and the Evil Demon thought experiment to strike indubitable bedrock in Cogito, ergo sum.",
            parallelContext = "Resonates with Persian polymath Ibn Sīnā's 11th-century 'Floating Man' self-awareness proof.",
            linkedLessonId = "phil_le_m2_radical_skepticism"
        ),
        TimelineMilestone(
            id = "phil_le_tm_locke_1689",
            yearNumeric = 1689,
            yearLabel = "1689",
            eraId = "phil_le_mod2",
            eraTitle = "Theories of Knowledge & Skepticism",
            region = "Empiricism & Synthesis",
            title = "John Locke's Essay Defends Tabula Rasa Empiricism",
            summary = "Rejects innate ideas and traces all human concepts to sensory perception and reflection—provoking Leibniz's 'veined marble' reply.",
            parallelContext = "Establishes the British Empiricist tradition that David Hume later pushes to radical skeptical conclusions.",
            linkedLessonId = "phil_le_m2_rationalism_empiricism"
        ),
        TimelineMilestone(
            id = "phil_le_tm_hume_1748",
            yearNumeric = 1748,
            yearLabel = "1748",
            eraId = "phil_le_mod1",
            eraTitle = "Foundations of Logic & Argumentation",
            region = "Induction & Informal Reasoning",
            title = "David Hume Formulates Hume's Fork & The Problem of Induction",
            summary = "Demonstrates that neither deductive logic nor past experience can non-circularly prove that the future will resemble the past.",
            parallelContext = "Awakens Immanuel Kant from his 'dogmatic slumber' and echoes ancient Indian Cārvāka critiques of universal inference.",
            linkedLessonId = "phil_le_m1_induction_abduction"
        ),
        TimelineMilestone(
            id = "phil_le_tm_kant_1781",
            yearNumeric = 1781,
            yearLabel = "1781",
            eraId = "phil_le_mod2",
            eraTitle = "Theories of Knowledge & Skepticism",
            region = "Empiricism & Synthesis",
            title = "Immanuel Kant's Critique of Pure Reason Synthesizes Reason & Experience",
            summary = "Launches a Copernican Revolution showing human cognition organizes raw sensation via space, time, and synthetic a priori categories.",
            parallelContext = "Anticipates modern cognitive science and machine-learning 'inductive biases' showing data alone teaches nothing without structure.",
            linkedLessonId = "phil_le_m2_rationalism_empiricism"
        ),
        TimelineMilestone(
            id = "phil_le_tm_quine_1951",
            yearNumeric = 1951,
            yearLabel = "1951",
            eraId = "phil_le_mod2",
            eraTitle = "Theories of Knowledge & Skepticism",
            region = "Epistemology & Justification",
            title = "W. V. O. Quine's Web of Belief & Goodman's Grue Riddle (1955)",
            summary = "Replaces rigid foundationalist bricks with holistic webs of belief revised against experience—followed by Goodman's New Riddle of Induction.",
            parallelContext = "Builds directly on Otto Neurath's 1932 ship rebuilt at sea and challenges Logical Positivism's analytic/synthetic boundary.",
            linkedLessonId = "phil_le_m2_structure_justification"
        ),
        TimelineMilestone(
            id = "phil_le_tm_gettier_1963",
            yearNumeric = 1963,
            yearLabel = "Jun 1963",
            eraId = "phil_le_mod2",
            eraTitle = "Theories of Knowledge & Skepticism",
            region = "Epistemology & Justification",
            title = "Edmund Gettier's 3-Page Paper Shatters Justified True Belief",
            summary = "Proves double epistemic luck can yield a justified true belief that is not knowledge—sparking Alvin Goldman's Reliabilism (1979) and Virtue Epistemology.",
            parallelContext = "Joined by Tversky & Kahneman's Heuristics and Biases (1974) and Hilary Putnam's Brain-in-a-Vat reply (1981).",
            linkedLessonId = "phil_le_m2_jtb_gettier"
        )
    ).sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.logicEpistemologyTracks

    override val distinctRegions: List<String> = listOf("All Tracks") +
        timelineMilestones.map { it.region }.distinct().sorted()

    private val lessonsById: Map<String, HistoryLesson> = allLessons.associateBy { it.id }
    private val erasById: Map<String, HistoricalEra> = eras.associateBy { it.id }

    override fun lessonById(id: String): HistoryLesson? = lessonsById[id]

    override fun eraById(id: String): HistoricalEra? = erasById[id]

    override fun storyCardWithLesson(cardId: String): Pair<HistoryLesson, StoryCard>? {
        for (lesson in allLessons) {
            val card = lesson.storyCards.firstOrNull { it.id == cardId }
            if (card != null) return lesson to card
        }
        return null
    }
}

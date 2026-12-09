package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object MetaphysicsMindCatalog : CourseCatalog {

    override val courseId: String = CourseRegistry.COURSE_METAPHYSICS_MIND
    override val title: String = "Metaphysics, Mind & Reality"
    override val subtitle: String = "Being, Identity, Time, Causation, Consciousness, Free Will, Phenomenology & Existential Meaning."
    override val spanLabel: String = "480 BCE – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        MetaphysicsMindModules1And2.module1,
        MetaphysicsMindModules1And2.module2,
        MetaphysicsMindModules3And4.module3,
        MetaphysicsMindModules3And4.module4
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "phil_mm_tm_parmenides_480bce",
            yearNumeric = -480,
            yearLabel = "c. 480 BCE",
            eraId = "phil_mm_mod1",
            eraTitle = "Ontology, Being & Identity",
            region = "Ontology & Universals",
            title = "Parmenides & Heraclitus Frame Reality's First Clash: Being vs. Flux",
            summary = "Parmenides argues that true Being is unchanging and indivisible, while Heraclitus counters that reality is ceaseless becoming—launching Western ontology.",
            parallelContext = "Parallels early Indian Upaniṣadic Brahman (unchanging ground) versus early Buddhist impermanence (anicca) and no-self (anattā).",
            linkedLessonId = "phil_mm_m1_being_universals"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_aristotle_340bce",
            yearNumeric = -340,
            yearLabel = "c. 340 BCE",
            eraId = "phil_mm_mod1",
            eraTitle = "Ontology, Being & Identity",
            region = "Ontology & Universals",
            title = "Aristotle's Metaphysics Introduces Hylomorphism & The Four Causes",
            summary = "Brings Plato's transcendent Forms down into concrete objects as matter-form compounds (hylomorphism) and classifies explanation into Material, Formal, Efficient, and Final causes.",
            parallelContext = "Anchors medieval Islamic, Jewish, and Scholastic metaphysics while setting the benchmark modern physics later revised.",
            linkedLessonId = "phil_mm_m1_causation_cosmology"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_avicenna_1020",
            yearNumeric = 1020,
            yearLabel = "c. 1020 CE",
            eraId = "phil_mm_mod2",
            eraTitle = "Philosophy of Mind & Consciousness",
            region = "Dualism & Physicalism",
            title = "Ibn Sīnā's (Avicenna's) Floating Man Proves Self-Awareness Precedes Bodily Sensation",
            summary = "Six centuries before Descartes, Avicenna imagines a newly created human suspended in mid-air with zero sensory input who still directly affirms his own conscious self-existence.",
            parallelContext = "Composed in Persia during the Islamic Golden Age and studied across Cairo, Baghdad, and Latin Paris.",
            linkedLessonId = "phil_mm_m2_mind_body_dualism"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_elisabeth_1643",
            yearNumeric = 1643,
            yearLabel = "1641 – 1643",
            eraId = "phil_mm_mod2",
            eraTitle = "Philosophy of Mind & Consciousness",
            region = "Dualism & Physicalism",
            title = "Descartes' Meditations & Princess Elisabeth's Interaction Problem",
            summary = "Descartes divides reality into thinking mind (res cogitans) and extended matter (res extensa), prompting Princess Elisabeth of Bohemia to ask how an immaterial soul can push physical nerves.",
            parallelContext = "Triggered alongside Galileo's and Newton's mechanical physics—exposing the conservation-of-energy dilemma facing Substance Dualism.",
            linkedLessonId = "phil_mm_m2_mind_body_dualism"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_locke_1690",
            yearNumeric = 1690,
            yearLabel = "1690 – 1714",
            eraId = "phil_mm_mod1",
            eraTitle = "Ontology, Being & Identity",
            region = "Identity & Time",
            title = "Locke's Psychological Identity & Leibniz's Principle of Sufficient Reason",
            summary = "John Locke separates personhood from biological body via conscious memory, while G. W. Leibniz asks 'Why is there something rather than nothing?' through the Principle of Sufficient Reason.",
            parallelContext = "David Hume (1739) soon disrupts both debates by reducing causation to constant conjunction and the self to a shifting bundle of perceptions.",
            linkedLessonId = "phil_mm_m1_persistence_identity"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_mctaggart_1908",
            yearNumeric = 1908,
            yearLabel = "1908",
            eraId = "phil_mm_mod1",
            eraTitle = "Ontology, Being & Identity",
            region = "Identity & Time",
            title = "J. M. E. McTaggart Distinguishes the A-Series and B-Series of Time",
            summary = "Splits temporal order into tensed flow (past/present/future) versus tenseless relations (earlier/later)—framing the modern Presentism vs. Block-Universe debate alongside Einsteinian relativity.",
            parallelContext = "Published the exact same year Hermann Minkowski unveiled four-dimensional spacetime geometry for Special Relativity.",
            linkedLessonId = "phil_mm_m1_time_modality"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_ryle_putnam_1967",
            yearNumeric = 1967,
            yearLabel = "1949 – 1967",
            eraId = "phil_mm_mod2",
            eraTitle = "Philosophy of Mind & Consciousness",
            region = "Dualism & Physicalism",
            title = "From Ryle's 'Ghost in the Machine' to Putnam's Functionalism",
            summary = "Gilbert Ryle attacks Cartesian dualism as a category mistake, Place and Smart identify mind with brain states, and Hilary Putnam invokes multiple realizability to model mind as functional computation.",
            parallelContext = "Coincides with Alan Turing's computing breakthroughs and later provokes John Searle's 1980 Chinese Room challenge to Strong AI.",
            linkedLessonId = "phil_mm_m2_physicalism_functionalism"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_nagel_jackson_1982",
            yearNumeric = 1982,
            yearLabel = "1974 – 1982",
            eraId = "phil_mm_mod2",
            eraTitle = "Philosophy of Mind & Consciousness",
            region = "Qualia & Hard Problem",
            title = "Nagel's Bat & Frank Jackson's Mary's Room Spotlight Subjective Qualia",
            summary = "Thomas Nagel asks what it is like to echolocate as a bat and Frank Jackson imagines color-scientist Mary seeing red for the first time—challenging purely physical accounts of experience.",
            parallelContext = "Paired with Derek Parfit's 1984 Teletransportation puzzles and David Lewis's 1986 Modal Realism across analytic metaphysics.",
            linkedLessonId = "phil_mm_m2_hard_problem_qualia"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_chalmers_1995",
            yearNumeric = 1995,
            yearLabel = "1995",
            eraId = "phil_mm_mod2",
            eraTitle = "Philosophy of Mind & Consciousness",
            region = "Qualia & Hard Problem",
            title = "David Chalmers Names the Hard Problem of Consciousness",
            summary = "Separates functional 'easy problems' of cognition from the Hard Problem—why neural information processing feels like anything from the inside—while Daniel Dennett counters with Illusionism.",
            parallelContext = "Energizes twenty-first-century debates over Russellian Monism, Panpsychism, and machine consciousness.",
            linkedLessonId = "phil_mm_m2_hard_problem_qualia"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_extended_mind_1998",
            yearNumeric = 1998,
            yearLabel = "1998 – Present",
            eraId = "phil_mm_mod2",
            eraTitle = "Philosophy of Mind & Consciousness",
            region = "Embodied & Extended Mind",
            title = "Clark & Chalmers's Extended Mind & Neuroscientific Theories of Consciousness",
            summary = "Andy Clark and David Chalmers argue cognition extends into notebooks and digital tools, while Global Workspace Theory and Integrated Information Theory test consciousness experimentally.",
            parallelContext = "Directly informs modern debates over smartphones, neural interfaces, and human-AI cognitive symbiosis.",
            linkedLessonId = "phil_mm_m2_panpsychism_embodied"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_spinoza_1677",
            yearNumeric = 1677,
            yearLabel = "1677",
            eraId = "phil_mm_mod3",
            eraTitle = "Free Will, Determinism & Agency",
            region = "Free Will & Determinism",
            title = "Baruch Spinoza's Ethics Challenges Unconstrained Free Will",
            summary = "Argues humans imagine themselves free merely because we know our desires while staying ignorant of the causal chains producing them—anticipating Laplace's 1814 Demon.",
            parallelContext = "Contrasts sharply with Hobbes's (1651) and Hume's (1748) compatibilist definition of liberty as uncoerced voluntary action.",
            linkedLessonId = "phil_mm_m3_determinism_incompatibilism"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_laplace_1814",
            yearNumeric = 1814,
            yearLabel = "1814",
            eraId = "phil_mm_mod3",
            eraTitle = "Free Will, Determinism & Agency",
            region = "Free Will & Determinism",
            title = "Laplace's Demon Formalizes Classical Causal Determinism",
            summary = "Pierre-Simon Laplace imagines a cosmic intellect knowing every particle and law of nature—able to compute the entire future with certainty.",
            parallelContext = "Sets up twentieth-century incompatibilist proofs like Peter van Inwagen's Consequence Argument (1983) and Galen Strawson's Basic Argument (1994).",
            linkedLessonId = "phil_mm_m3_determinism_incompatibilism"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_kierkegaard_1844",
            yearNumeric = 1844,
            yearLabel = "1843 – 1844",
            eraId = "phil_mm_mod4",
            eraTitle = "Phenomenology, Existentialism & Meaning",
            region = "Existentialism & Absurd",
            title = "Søren Kierkegaard Maps the Spheres of Existence & Anxiety of Freedom",
            summary = "Rebels against cold abstract systems in Either/Or and The Concept of Anxiety—diagnosing anxiety as 'the dizziness of freedom' calling for wholehearted personal commitment.",
            parallelContext = "Launches modern existential philosophy alongside Fyodor Dostoevsky's psychological explorations of freedom and conscience.",
            linkedLessonId = "phil_mm_m4_kierkegaard_nietzsche"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_nietzsche_1882",
            yearNumeric = 1882,
            yearLabel = "1882 – 1888",
            eraId = "phil_mm_mod4",
            eraTitle = "Phenomenology, Existentialism & Meaning",
            region = "Existentialism & Absurd",
            title = "Friedrich Nietzsche Diagnoses Nihilism & Proposes Eternal Recurrence",
            summary = "Through the 'Death of God' parable, Eternal Recurrence, and Amor Fati, Nietzsche warns against passive nihilism and urges creative, life-affirming values.",
            parallelContext = "Reshapes twentieth-century philosophy, psychology, and literature across Europe and the wider world.",
            linkedLessonId = "phil_mm_m4_kierkegaard_nietzsche"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_heidegger_1927",
            yearNumeric = 1927,
            yearLabel = "1900 – 1927",
            eraId = "phil_mm_mod4",
            eraTitle = "Phenomenology, Existentialism & Meaning",
            region = "Phenomenology & Dasein",
            title = "Husserl's Phenomenology & Heidegger's Being and Time Redefine Lived Worldhood",
            summary = "Building on Husserl's intentionality, Martin Heidegger introduces Dasein, ready-to-hand practical coping, thrownness, and authentic living beyond conformist autopilot (das Man).",
            parallelContext = "Later transforms embodied cognitive science, architecture, psychotherapy, and Hubert Dreyfus's critique of symbolic AI.",
            linkedLessonId = "phil_mm_m4_phenomenology_heidegger"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_paris_existentialism_1943",
            yearNumeric = 1943,
            yearLabel = "1942 – 1947",
            eraId = "phil_mm_mod4",
            eraTitle = "Phenomenology, Existentialism & Meaning",
            region = "Existentialism & Absurd",
            title = "Camus's Sisyphus, Sartre's Bad Faith & Beauvoir's Situated Freedom",
            summary = "Postwar Paris stages existentialism's peak: Camus answers the Absurd with lucid revolt, Sartre defines human self-authorship against Bad Faith, and Beauvoir links freedom to mutual liberation.",
            parallelContext = "Directly energizes global anti-colonial philosophy (Frantz Fanon), feminist theory, and human-rights struggles.",
            linkedLessonId = "phil_mm_m4_sartre_beauvoir_camus"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_strawson_frankfurt_1969",
            yearNumeric = 1969,
            yearLabel = "1962 – 1971",
            eraId = "phil_mm_mod3",
            eraTitle = "Free Will, Determinism & Agency",
            region = "Free Will & Determinism",
            title = "P. F. Strawson's Reactive Attitudes & Harry Frankfurt's Neuro-Chip Cases",
            summary = "Strawson roots accountability in living interpersonal attitudes (1962), while Frankfurt's counterexamples (1969) and second-order volitions (1971) reinvent modern compatibilism.",
            parallelContext = "Coincides with Wilfrid Sellars's (1962) stereoscopic vision uniting scientific explanation with human agency.",
            linkedLessonId = "phil_mm_m3_compatibilism_frankfurt"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_libet_schurger_1983",
            yearNumeric = 1983,
            yearLabel = "1983 – 2012",
            eraId = "phil_mm_mod3",
            eraTitle = "Free Will, Determinism & Agency",
            region = "Free Will & Determinism",
            title = "Libet's Readiness Potential & Schurger's Noise Reinterpretation",
            summary = "Benjamin Libet's 1983 clock experiment detects motor-cortex buildup before wrist flicks—before Aaron Schurger (2012) and Uri Maoz (2019) expose stochastic noise and defend deliberate value-based choices.",
            parallelContext = "Paired with Derk Pereboom's (2001) Quarantine Model reshaping non-retributive criminal justice reform.",
            linkedLessonId = "phil_mm_m3_libertarianism_neuroscience"
        ),
        TimelineMilestone(
            id = "phil_mm_tm_nagel_wolf_2010",
            yearNumeric = 2010,
            yearLabel = "1986 – 2010",
            eraId = "phil_mm_mod4",
            eraTitle = "Phenomenology, Existentialism & Meaning",
            region = "Existentialism & Absurd",
            title = "Nagel's View from Nowhere & Susan Wolf's Meaning in Life Synthesis",
            summary = "Thomas Nagel reconciles vivid first-person experience with cosmic objectivity (1986), while Susan Wolf defines lasting meaning where subjective passion meets objective worth (2010).",
            parallelContext = "Synthesizes ontology, consciousness, agency, and existential courage into an examined twenty-first-century worldview.",
            linkedLessonId = "phil_mm_m4_reality_meaning_capstone"
        )
    ).sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.metaphysicsMindTracks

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

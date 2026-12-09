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
    override val subtitle: String = "Being, Universals, Personal Identity, Time, Causation, Dualism, Qualia & The Extended Mind."
    override val spanLabel: String = "480 BCE – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        MetaphysicsMindModules1And2.module1,
        MetaphysicsMindModules1And2.module2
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

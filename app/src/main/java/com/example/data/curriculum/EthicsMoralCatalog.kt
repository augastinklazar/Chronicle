package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object EthicsMoralCatalog : CourseCatalog {

    override val courseId: String = CourseRegistry.COURSE_ETHICS_MORAL
    override val title: String = "Ethics & Moral Philosophy"
    override val subtitle: String = "Virtue Ethics, Kantian Duty, Utilitarianism, Contractualism, Care Ethics, Metaethics, Value Pluralism & Moral Psychology."
    override val spanLabel: String = "399 BCE – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        EthicsMoralModules1And2.module1,
        EthicsMoralModules1And2.module2
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "phil_eth_tm_euthyphro_399bce",
            yearNumeric = -399,
            yearLabel = "c. 399 BCE",
            eraId = "phil_eth_mod2",
            eraTitle = "Metaethics & Moral Psychology",
            region = "Moral Reality & Language",
            title = "Plato's Euthyphro Challenges Grounding Goodness in Bare Command",
            summary = "Socrates asks whether the good is loved because it is good or good merely because commanded—separating rational ethics from arbitrary authority.",
            parallelContext = "Echoed centuries later in Islamic Mu'tazilite vs. Ash'arite debates over rational justice and divine will.",
            linkedLessonId = "phil_eth_m2_euthyphro_is_ought"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_aristotle_350bce",
            yearNumeric = -350,
            yearLabel = "c. 350 BCE",
            eraId = "phil_eth_mod1",
            eraTitle = "Normative Ethics: Virtue, Duty & Consequences",
            region = "Virtue & Character",
            title = "Aristotle's Nicomachean Ethics Defines Eudaimonia & Practical Wisdom",
            summary = "Centers ethics on lifelong human flourishing, character habituation, the Doctrine of the Mean, and phronēsis—while analyzing akrasia (weakness of will).",
            parallelContext = "Parallels Confucian cultivation of ren (humaneness) and the Buddhist Middle Way across Axial-Age Asia.",
            linkedLessonId = "phil_eth_m1_virtue_eudaimonia"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_mozi_300bce",
            yearNumeric = -300,
            yearLabel = "c. 300 BCE",
            eraId = "phil_eth_mod1",
            eraTitle = "Normative Ethics: Virtue, Duty & Consequences",
            region = "Global Moral Traditions",
            title = "Mohist Impartial Concern & Bhagavad Gītā Duty Ethics Flourish in Asia",
            summary = "Mozi champions universal impartial welfare (jian ai) in China while India's Gītā explores niṣkāma karma (principled duty detached from selfish reward).",
            parallelContext = "Anticipates the core European divide between utilitarian consequences and Kantian duty by two millennia.",
            linkedLessonId = "phil_eth_m1_utilitarianism"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_hume_1739",
            yearNumeric = 1739,
            yearLabel = "1739",
            eraId = "phil_eth_mod2",
            eraTitle = "Metaethics & Moral Psychology",
            region = "Moral Reality & Language",
            title = "David Hume's Treatise Exposes the Is–Ought Gap & Moral Sentimentalism",
            summary = "Demonstrates that purely descriptive empirical facts never deductively entail a moral 'ought,' and argues empathy and sentiment motivate moral action.",
            parallelContext = "Lays the groundwork for modern non-cognitivism, neuroscience of emotion, and critiques of Social Darwinism.",
            linkedLessonId = "phil_eth_m2_euthyphro_is_ought"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_kant_1785",
            yearNumeric = 1785,
            yearLabel = "1785",
            eraId = "phil_eth_mod1",
            eraTitle = "Normative Ethics: Virtue, Duty & Consequences",
            region = "Duty & Contractualism",
            title = "Immanuel Kant Formulates the Categorical Imperative & Human Dignity",
            summary = "Grounds unconditional moral duty in rational autonomy, universalizability, and treating every person always as an end—never merely as a tool.",
            parallelContext = "Later refined by W. D. Ross's 1930 prima facie duties and anchored the 1948 Universal Declaration of Human Rights.",
            linkedLessonId = "phil_eth_m1_kant_deontology"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_bentham_1789",
            yearNumeric = 1789,
            yearLabel = "1789",
            eraId = "phil_eth_mod1",
            eraTitle = "Normative Ethics: Virtue, Duty & Consequences",
            region = "Consequentialism & Care",
            title = "Jeremy Bentham Launches Classical Utilitarianism & Sentient Equality",
            summary = "Proposes the hedonic calculus counting every sentient being's pleasure and suffering equally—challenging aristocratic privilege and animal cruelty.",
            parallelContext = "Published the exact year of the French Revolution, energizing progressive legal and penal reform across Britain.",
            linkedLessonId = "phil_eth_m1_utilitarianism"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_mill_1861",
            yearNumeric = 1861,
            yearLabel = "1861",
            eraId = "phil_eth_mod1",
            eraTitle = "Normative Ethics: Virtue, Duty & Consequences",
            region = "Consequentialism & Care",
            title = "John Stuart Mill's Utilitarianism Elevates Qualitative Higher Pleasures",
            summary = "Answers the 'doctrine of swine' critique by distinguishing intellectual and moral faculties from bare physical sensation while linking utility to justice.",
            parallelContext = "Later stress-tested by Philippa Foot's Trolley Problem (1967) and Robert Nozick's Experience Machine (1974).",
            linkedLessonId = "phil_eth_m1_utilitarianism"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_moore_1903",
            yearNumeric = 1903,
            yearLabel = "1903",
            eraId = "phil_eth_mod2",
            eraTitle = "Metaethics & Moral Psychology",
            region = "Moral Reality & Language",
            title = "G. E. Moore's Principia Ethica Launches Modern Analytic Metaethics",
            summary = "Formulates the Naturalistic Fallacy and Open Question Argument—sparking debates among Emotivists (Ayer), Error Theorists (Mackie), and Constructivists (Korsgaard).",
            parallelContext = "Parallels modern AI alignment challenges showing raw optimization metrics never automatically equal 'good.'",
            linkedLessonId = "phil_eth_m2_euthyphro_is_ought"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_berlin_1958",
            yearNumeric = 1958,
            yearLabel = "1958",
            eraId = "phil_eth_mod2",
            eraTitle = "Metaethics & Moral Psychology",
            region = "Relativism & Pluralism",
            title = "Isaiah Berlin's Value Pluralism & Elizabeth Anscombe's Virtue Revival",
            summary = "Berlin distinguishes objective Value Pluralism from spineless relativism the exact year Anscombe's 'Modern Moral Philosophy' reignites neo-Aristotelian ethics.",
            parallelContext = "Followed by John Rawls (1971) and T. M. Scanlon (1998) rebuilding contractualist fairness.",
            linkedLessonId = "phil_eth_m2_relativism_pluralism"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_williams_gilligan_1982",
            yearNumeric = 1982,
            yearLabel = "1976 – 1982",
            eraId = "phil_eth_mod2",
            eraTitle = "Metaethics & Moral Psychology",
            region = "Moral Psychology",
            title = "Moral Luck, Ethics of Care & Susan Wolf's 'Moral Saints'",
            summary = "Williams and Nagel expose how luck penetrates moral blame, Carol Gilligan champions relational care ethics, and Susan Wolf critiques joyless moral fanaticism.",
            parallelContext = "Reshapes contemporary ethics around realistic human psychology, vulnerability, and balanced flourishing.",
            linkedLessonId = "phil_eth_m2_moral_psychology"
        )
    ).sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.ethicsMoralTracks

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

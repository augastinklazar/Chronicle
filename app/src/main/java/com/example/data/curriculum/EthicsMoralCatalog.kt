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
    override val subtitle: String = "Virtue, Duty, Utility, Care, Metaethics, Global Moral Traditions, Bioethics, Climate, AI & Moral Uncertainty."
    override val spanLabel: String = "500 BCE – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        EthicsMoralModules1And2.module1,
        EthicsMoralModules1And2.module2,
        EthicsMoralModules3And4.module3,
        EthicsMoralModules3And4.module4
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "phil_eth_tm_confucius_500bce",
            yearNumeric = -500,
            yearLabel = "c. 500 BCE",
            eraId = "phil_eth_mod3",
            eraTitle = "Global Moral Traditions",
            region = "Global Moral Traditions",
            title = "Confucius's Ren & Li, Buddhist Sīla & Jain Ahiṃsā Reshape Axial Ethics",
            summary = "Confucius grounds social harmony in humaneness (ren) and ritual (li), while Mahāvīra and the Buddha expand compassion (karuṇā) and non-violence (ahiṃsā) to all living beings.",
            parallelContext = "Marks an extraordinary simultaneous Axial-Age leap in relational and universal moral philosophy across India and China.",
            linkedLessonId = "phil_eth_m3_confucian_daoist_ethics"
        ),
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
            parallelContext = "Parallels Mencius's four innate sprouts of virtue and the Buddhist Middle Way across Axial-Age Asia.",
            linkedLessonId = "phil_eth_m1_virtue_eudaimonia"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_mozi_300bce",
            yearNumeric = -300,
            yearLabel = "c. 430 – 250 BCE",
            eraId = "phil_eth_mod3",
            eraTitle = "Global Moral Traditions",
            region = "Global Moral Traditions",
            title = "Mozi's Impartial Care, Mencius's Sprouts & Xunzi's Moral Craft",
            summary = "Mozi champions universal impartial care (jian ai) against family partiality, while Mencius and Xunzi debate whether moral goodness grows from innate sprouts or disciplined craft.",
            parallelContext = "Anticipates Europe's clashes among utilitarian impartiality, care ethics, and Rousseau vs. Hobbes by two millennia.",
            linkedLessonId = "phil_eth_m3_confucian_daoist_ethics"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_gita_200bce",
            yearNumeric = -200,
            yearLabel = "c. 200 BCE",
            eraId = "phil_eth_mod3",
            eraTitle = "Global Moral Traditions",
            region = "Global Moral Traditions",
            title = "Bhagavad Gītā Articulates Niṣkāma Karma & Lokasaṃgraha",
            summary = "Confronts Arjuna's Kurukshetra duty clash through desireless action (niṣkāma karma) and world-welfare (lokasaṃgraha)—later reframed by Amartya Sen as nīti versus nyāya.",
            parallelContext = "Parallels Stoic civic duty and Kant's non-egoistic good will while preserving deep awareness of tragic moral cost.",
            linkedLessonId = "phil_eth_m3_dharma_gita"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_stoic_175ce",
            yearNumeric = 175,
            yearLabel = "c. 120 – 175 CE",
            eraId = "phil_eth_mod3",
            eraTitle = "Global Moral Traditions",
            region = "Global Moral Traditions",
            title = "Hierocles' Concentric Circles & Marcus Aurelius's Cosmopolis",
            summary = "Stoic oikeiōsis teaches pulling outer circles of humanity steadily inward until every human being counts as a fellow citizen of one shared world-city.",
            parallelContext = "Provides the classical Mediterranean blueprint for modern cosmopolitanism and international human rights.",
            linkedLessonId = "phil_eth_m3_ubuntu_stoicism"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_santideva_700ce",
            yearNumeric = 700,
            yearLabel = "c. 700 CE",
            eraId = "phil_eth_mod3",
            eraTitle = "Global Moral Traditions",
            region = "Global Moral Traditions",
            title = "Śāntideva's Bodhicaryāvatāra Proves Suffering Is Ownerless",
            summary = "At Nalanda University, Śāntideva argues from Buddhist no-self that pain must be warded off simply because it is pain—demolishing egoistic boundaries between self and other.",
            parallelContext = "Independently echoed twelve centuries later in Derek Parfit's Reasons and Persons (1984).",
            linkedLessonId = "phil_eth_m3_buddhist_jain_ethics"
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
            id = "phil_eth_tm_nuremberg_1947",
            yearNumeric = 1947,
            yearLabel = "1947",
            eraId = "phil_eth_mod4",
            eraTitle = "Applied & Frontier Ethics",
            region = "Bioethics & Climate",
            title = "The Nuremberg Code Establishes Voluntary Informed Consent in Medicine",
            summary = "Responds to wartime medical atrocities by declaring voluntary, informed human consent non-negotiable—paving the way for the 1979 Belmont Report and clinical Principlism.",
            parallelContext = "Coincides with the 1948 Universal Declaration of Human Rights enshrining inviolable human dignity worldwide.",
            linkedLessonId = "phil_eth_m4_bioethics_autonomy"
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
            id = "phil_eth_tm_rawls_belmont_1979",
            yearNumeric = 1979,
            yearLabel = "1971 – 1979",
            eraId = "phil_eth_mod4",
            eraTitle = "Applied & Frontier Ethics",
            region = "Bioethics & Climate",
            title = "Rawls's Reflective Equilibrium, Singer's Animal Liberation & Belmont Principlism",
            summary = "A single transformational decade launches Reflective Equilibrium (1971), anti-speciesism (1975), the Belmont Report (1979), and Beauchamp & Childress's four bioethical principles.",
            parallelContext = "Marks the rebirth of applied philosophy inside hospitals, legislatures, and environmental movements.",
            linkedLessonId = "phil_eth_m4_bioethics_autonomy"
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
        ),
        TimelineMilestone(
            id = "phil_eth_tm_parfit_1984",
            yearNumeric = 1984,
            yearLabel = "1984",
            eraId = "phil_eth_mod4",
            eraTitle = "Applied & Frontier Ethics",
            region = "Bioethics & Climate",
            title = "Derek Parfit's Reasons and Persons Opens Intergenerational Population Ethics",
            summary = "Unveils the Non-Identity Problem and the Repugnant Conclusion—transforming how philosophers, economists, and courts reason about duties to unborn generations.",
            parallelContext = "Echoes Śāntideva's reductionist self-and-compassion argument while founding contemporary climate and longtermist ethics.",
            linkedLessonId = "phil_eth_m4_climate_future_generations"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_ubuntu_1995",
            yearNumeric = 1995,
            yearLabel = "1995 – 1999",
            eraId = "phil_eth_mod3",
            eraTitle = "Global Moral Traditions",
            region = "Global Moral Traditions",
            title = "South Africa's TRC & Constitutional Court Bring Ubuntu to Global Law",
            summary = "Desmond Tutu's Truth and Reconciliation Commission and the Makwanyane judgment elevate Southern African relational harmony and restorative justice onto the world stage.",
            parallelContext = "Inspires restorative justice reforms and relational human-rights scholarship across Africa, Europe, and the Americas.",
            linkedLessonId = "phil_eth_m3_ubuntu_stoicism"
        ),
        TimelineMilestone(
            id = "phil_eth_tm_ai_climate_2020",
            yearNumeric = 2020,
            yearLabel = "2011 – 2026",
            eraId = "phil_eth_mod4",
            eraTitle = "Applied & Frontier Ethics",
            region = "AI & Future Generations",
            title = "Climate Storm, AI Value Alignment, CRISPR & Moral Uncertainty",
            summary = "Stephen Gardiner diagnoses climate buck-passing, computer scientists prove algorithmic fairness impossibility, CRISPR tests heritable limits, and MacAskill formalizes Moral Uncertainty.",
            parallelContext = "Unites classical wisdom and frontier science to navigate humanity's highest-stakes technological century.",
            linkedLessonId = "phil_eth_m4_moral_navigation_capstone"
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

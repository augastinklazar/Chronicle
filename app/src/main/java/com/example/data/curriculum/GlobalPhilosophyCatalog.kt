package com.example.data.curriculum

import com.example.model.ChronoRegionTrack
import com.example.model.CourseCatalog
import com.example.model.HistoricalEra
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

object GlobalPhilosophyCatalog : CourseCatalog {

    override val courseId: String = CourseRegistry.COURSE_GLOBAL_PHILOSOPHY
    override val title: String = "Global Philosophical Traditions"
    override val subtitle: String = "Classical Indian Darśanas, East Asian Thought, Islamic & Persian Falsafa, African, Latin American & Indigenous Philosophies."
    override val spanLabel: String = "700 BCE – PRESENT"

    override val eras: List<HistoricalEra> = listOf(
        GlobalPhilosophyModules1And2.module1,
        GlobalPhilosophyModules1And2.module2,
        GlobalPhilosophyModules3And4.module3,
        GlobalPhilosophyModules3And4.module4
    )

    override val allLessons: List<HistoryLesson> = eras.flatMap { it.lessons }

    override val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "phil_gp_tm_upanishads_700bce",
            yearNumeric = -700,
            yearLabel = "c. 700 – 500 BCE",
            eraId = "phil_gp_mod1",
            eraTitle = "Classical Indian Darśanas",
            region = "Vedānta & Upaniṣads",
            title = "Principal Upaniṣads Frame the Inquiry into Brahman & Ātman",
            summary = "Dialogues like the Bṛhadāraṇyaka and Chāndogya Upaniṣads shift Indian thought from external Vedic sacrifice toward interior philosophical inquiry—identifying cosmic ground (Brahman) with witnessing consciousness (Ātman).",
            parallelContext = "Emerges alongside early Śramaṇa ascetic movements and parallels Presocratic Greek inquiries into the underlying archē of nature.",
            linkedLessonId = "phil_gp_m1_upanishads_vedanta"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_sramana_500bce",
            yearNumeric = -500,
            yearLabel = "c. 550 – 450 BCE",
            eraId = "phil_gp_mod1",
            eraTitle = "Classical Indian Darśanas",
            region = "Śramaṇa & Buddhist Schools",
            title = "The Śramaṇa Ferment: Mahāvīra, The Buddha, Cārvāka & Ājīvikas",
            summary = "Across the Gangetic basin, heterodox Nāstika thinkers reject Vedic infallibility—launching Buddhist Dependent Origination, Jain non-one-sidedness (Anekāntavāda), Cārvāka materialism, and Ājīvika determinism.",
            parallelContext = "Unfolds during the exact century Confucius teaches in Lu and early Daoist sayings circulate across China's Spring and Autumn period.",
            linkedLessonId = "phil_gp_m1_jain_carvaka_heterodox"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_kongzi_laozi_479bce",
            yearNumeric = -479,
            yearLabel = "c. 551 – 350 BCE",
            eraId = "phil_gp_mod2",
            eraTitle = "East Asian Philosophy",
            region = "Confucianism & Legalism",
            title = "Kongzi, Mozi & Mencius Debate Moral Cultivation vs. Impartial Utility",
            summary = "Confucius defines the exemplary person (junzi) through ritual (li) and benevolence (ren), Mozi challenges Confucian partiality with impartial care (jian ai), and Mencius argues human nature contains innate moral sprouts.",
            parallelContext = "Sparks the Hundred Schools of Thought across Warring States China as rivals compete for court patronage.",
            linkedLessonId = "phil_gp_m2_confucianism_mencius_xunzi"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_daoism_zhuangzi_300bce",
            yearNumeric = -300,
            yearLabel = "c. 400 – 280 BCE",
            eraId = "phil_gp_mod2",
            eraTitle = "East Asian Philosophy",
            region = "Daoism & Naturalism",
            title = "The Daodejing & Zhuangzi Articulate Wu Wei, Ziran & Perspectivism",
            summary = "Early Daoist classics warn that coercive rule fractures natural harmony—celebrating effortless alignment (wu wei), spontaneous self-so-ness (ziran), and the skillful mastery of Cook Ding.",
            parallelContext = "Provides a lasting naturalistic counterweight to both Confucian ritual hierarchy and Legalist penal codification.",
            linkedLessonId = "phil_gp_m2_daoism_laozi_zhuangzi"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_hanfeizi_233bce",
            yearNumeric = -233,
            yearLabel = "c. 280 – 221 BCE",
            eraId = "phil_gp_mod2",
            eraTitle = "East Asian Philosophy",
            region = "Confucianism & Legalism",
            title = "Xunzi & Han Feizi Synthesize Institutional Realism & Legalist Statecraft",
            summary = "Building on Xunzi's sober view of unruly human appetite, Han Feizi fuses public law (fa), administrative method (shu), and positional authority (shi) into the blueprint that unifies China under Qin.",
            parallelContext = "Resonates structurally with Kautilya's Arthaśāstra in Mauryan India and later Machiavellian realism in Renaissance Italy.",
            linkedLessonId = "phil_gp_m2_mohism_legalism"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_orthodox_sutras_150ce",
            yearNumeric = 150,
            yearLabel = "c. 200 BCE – 350 CE",
            eraId = "phil_gp_mod1",
            eraTitle = "Classical Indian Darśanas",
            region = "Orthodox Systems",
            title = "Codification of Sāṃkhya, Patañjali's Yoga Sūtras, Vaiśeṣika & Mīmāṃsā",
            summary = "The six Āstika darśanas crystallize into rigorous sūtra manuals covering Puruṣa–Prakṛti dualism, eightfold contemplative psychology, atomic categories (padārtha), and Vedic linguistic hermeneutics.",
            parallelContext = "Establishes a shared Sanskrit commentarial arena where orthodox and Buddhist logicians debate across monasteries and royal courts.",
            linkedLessonId = "phil_gp_m1_samkhya_yoga_nyaya"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_nagarjuna_200ce",
            yearNumeric = 200,
            yearLabel = "c. 150 – 250 CE",
            eraId = "phil_gp_mod1",
            eraTitle = "Classical Indian Darśanas",
            region = "Śramaṇa & Buddhist Schools",
            title = "Nāgārjuna's Mūlamadhyamakakārikā Redefines Śūnyatā & Dependent Origination",
            summary = "Using the fourfold Catuṣkoṭi dialectic, Nāgārjuna demonstrates that every phenomenon lacks independent self-essence (svabhāva) precisely because all things arise interdependently—founding Madhyamaka philosophy.",
            parallelContext = "Later transmitted along Silk Road trade corridors by Kumārajīva into China, where it catalyses Tiantai, Huayan, and Chan Buddhism.",
            linkedLessonId = "phil_gp_m1_buddhism_nagarjuna"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_shankara_ramanuja_800ce",
            yearNumeric = 800,
            yearLabel = "c. 788 – 1317 CE",
            eraId = "phil_gp_mod1",
            eraTitle = "Classical Indian Darśanas",
            region = "Vedānta & Upaniṣads",
            title = "Śaṅkara, Rāmānuja & Madhva Forge Vedānta's Great Metaphysical Debate",
            summary = "Ādi Śaṅkara's Advaita proclaims radical non-dualism beyond Māyā, Rāmānuja's Viśiṣṭādvaita defends qualified unity of cosmos and divine, and Madhva's Dvaita insists on eternal difference between God, souls, and matter.",
            parallelContext = "Coincides with Huineng's Platform Sutra transforming Chan Buddhism in Tang China and the rise of Baghdad's House of Wisdom.",
            linkedLessonId = "phil_gp_m1_upanishads_vedanta"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_house_wisdom_850ce",
            yearNumeric = 850,
            yearLabel = "c. 830 – 950 CE",
            eraId = "phil_gp_mod3",
            eraTitle = "Islamic, Arabic & Persian Falsafa",
            region = "Islamic & Persian Falsafa",
            title = "Baghdad's House of Wisdom: Al-Kindī & Al-Fārābī Launch Falsafa",
            summary = "Abbasid translators render Greek and Indian science into Arabic, Al-Kindī defends universal truth regardless of cultural origin, and Al-Fārābī frames civic flourishing in The Virtuous City.",
            parallelContext = "Runs alongside Tang Chan Buddhism in China and Śaṅkara's Vedānta synthesis in South Asia.",
            linkedLessonId = "phil_gp_m3_kindi_farabi_house_wisdom"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_ibn_sina_1027",
            yearNumeric = 1027,
            yearLabel = "c. 1020 – 1037 CE",
            eraId = "phil_gp_mod3",
            eraTitle = "Islamic, Arabic & Persian Falsafa",
            region = "Islamic & Persian Falsafa",
            title = "Ibn Sīnā's Kitāb al-Shifāʾ Splits Essence from Existence",
            summary = "Avicenna revolutionizes global metaphysics by distinguishing essence (māhiyyah) from existence (wujūd), proving the Necessary Existent (Wājib al-Wujūd) and inventing temporal-modal logic.",
            parallelContext = "Directly transforms Maimonides in Cairo, Thomas Aquinas in Paris, and eight centuries of post-Avicennan Persian philosophy.",
            linkedLessonId = "phil_gp_m3_ibn_sina_metaphysics"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_ghazali_rushd_1180",
            yearNumeric = 1180,
            yearLabel = "1095 – 1198 CE",
            eraId = "phil_gp_mod3",
            eraTitle = "Islamic, Arabic & Persian Falsafa",
            region = "Islamic & Persian Falsafa",
            title = "Al-Ghazālī's Occasionalism & Ibn Rushd's Decisive Treatise",
            summary = "Al-Ghazālī critiques necessary causal force between fire and cotton centuries before Hume, while Cordoba jurist Ibn Rushd replies in The Incoherence of the Incoherence and insists 'truth does not oppose truth.'",
            parallelContext = "Coincides with Suhrawardī's 1186 Illuminationism in Aleppo and Zhu Xi's Song Neo-Confucian synthesis in China.",
            linkedLessonId = "phil_gp_m3_ghazali_ibn_rushd"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_zhuxi_dogen_1230",
            yearNumeric = 1230,
            yearLabel = "1130 – 1529 CE",
            eraId = "phil_gp_mod2",
            eraTitle = "East Asian Philosophy",
            region = "Zen & Kyoto School",
            title = "Zhu Xi's Li–Qi Synthesis, Dōgen's Being-Time & Wang Yangming's Unity of Action",
            summary = "Song Neo-Confucian Zhu Xi orders cosmos and ethics through principle (li) and vital energy (qi), Japanese Sōtō master Dōgen writes Shōbōgenzō on Being-Time (Uji), and Wang Yangming unites moral knowing with lived action.",
            parallelContext = "Forms the classical intellectual architecture of East Asia across civil-service exams, Zen monasteries, and samurai aesthetics.",
            linkedLessonId = "phil_gp_m2_chan_zen_kyoto"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_khaldun_sadra_1377",
            yearNumeric = 1377,
            yearLabel = "1377 – 1640 CE",
            eraId = "phil_gp_mod3",
            eraTitle = "Islamic, Arabic & Persian Falsafa",
            region = "Islamic & Persian Falsafa",
            title = "Ibn Khaldūn's Muqaddimah & Mullā Ṣadrā's Primacy of Existence",
            summary = "Ibn Khaldūn pioneers historical sociology via social cohesion (ʿAṣabiyyah) in 1377, while Safavid thinker Mullā Ṣadrā unites dynamic Primacy of Existence (aṣālat al-wujūd) with Substantial Motion in Shiraz.",
            parallelContext = "Refutes the myth that Islamic philosophy ended in 1198—flourishing right alongside Nahua tlamatinime and early modern Europe.",
            linkedLessonId = "phil_gp_m3_ibn_khaldun_mulla_sadra"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_nahua_teotl_1470",
            yearNumeric = 1470,
            yearLabel = "c. 1450 – 1521",
            eraId = "phil_gp_mod4",
            eraTitle = "African, Latin American & Indigenous Philosophies",
            region = "Latin American & Indigenous",
            title = "Nahua Tlamatinime & Nezahualcoyotl Articulate Teotl & Nepantla",
            summary = "Mesoamerican philosopher-poets conceptualize reality as Teotl—sacred dynamic energy in constant weaving motion—calling for creative middle-balance (nepantla) on a fragile, shifting earth.",
            parallelContext = "Flourishes in Texcoco and Tenochtitlan contemporaneously with Wang Yangming in Ming China and Renaissance Florence.",
            linkedLessonId = "phil_gp_m4_indigenous_relational"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_yacob_sorjuana_1667",
            yearNumeric = 1667,
            yearLabel = "1667 – 1691",
            eraId = "phil_gp_mod4",
            eraTitle = "African, Latin American & Indigenous Philosophies",
            region = "African & Africana Thought",
            title = "Zera Yacob's Hatata (Ethiopia) & Sor Juana's Respuesta (Mexico)",
            summary = "Ethiopian rationalist Zera Yacob defends universal reason, toleration, and gender equality in his 1667 Hatata, while Mexican polymath Sor Juana Inés de la Cruz champions women's right to philosophy in 1691.",
            parallelContext = "Demonstrates independent early modern rationalism and feminist epistemology flourishing simultaneously in Africa and the Americas.",
            linkedLessonId = "phil_gp_m4_african_philosophy"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_kyoto_school_1926",
            yearNumeric = 1926,
            yearLabel = "1911 – 1945",
            eraId = "phil_gp_mod2",
            eraTitle = "East Asian Philosophy",
            region = "Zen & Kyoto School",
            title = "Nishida Kitarō & The Kyoto School Formulate the Logic of Place (Basho)",
            summary = "Drawing on Zen practice, William James, and German phenomenology, Nishida Kitarō develops the Logic of Place (Basho) and Absolute Nothingness—creating twentieth-century philosophy's boldest East-West bridge.",
            parallelContext = "Sparks global dialogue with Martin Heidegger, continental phenomenology, and modern philosophy of mind and religion.",
            linkedLessonId = "phil_gp_m2_chan_zen_kyoto"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_freire_dussel_1968",
            yearNumeric = 1968,
            yearLabel = "1968 – 1977",
            eraId = "phil_gp_mod4",
            eraTitle = "African, Latin American & Indigenous Philosophies",
            region = "Latin American & Indigenous",
            title = "Paulo Freire's Conscientização & Enrique Dussel's Philosophy of Liberation",
            summary = "Freire overturns passive 'banking' education through critical dialogue (1968), while Dussel exposes the colonial ego conquiro behind European modernity and centers ethics on the excluded Other (1977).",
            parallelContext = "Advances alongside Leopoldo Zea's authenticity debates and Vine Deloria Jr.'s 1973 God Is Red on Indigenous spatial ontology.",
            linkedLessonId = "phil_gp_m4_latin_american_thought"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_oruka_wiredu_1996",
            yearNumeric = 1996,
            yearLabel = "1990 – 1996",
            eraId = "phil_gp_mod4",
            eraTitle = "African, Latin American & Indigenous Philosophies",
            region = "African & Africana Thought",
            title = "Odera Oruka's Sage Philosophy & Kwasi Wiredu's Conceptual Decolonization",
            summary = "Kenyan philosopher Oruka documents critical oral thinkers across East Africa (1990), while Ghanaian thinker Wiredu pioneers Conceptual Decolonization and Akan relational personhood (1996).",
            parallelContext = "Reshapes global analytic and cross-cultural philosophy alongside Kwame Gyekye's moderate communitarianism.",
            linkedLessonId = "phil_gp_m4_african_philosophy"
        ),
        TimelineMilestone(
            id = "phil_gp_tm_sumak_fusion_2015",
            yearNumeric = 2015,
            yearLabel = "2008 – Present",
            eraId = "phil_gp_mod4",
            eraTitle = "African, Latin American & Indigenous Philosophies",
            region = "African & Africana Thought",
            title = "Constitutional Sumak Kawsay, Ecological Kinship & Fusion Philosophy",
            summary = "Andean Sumak Kawsay enters constitutional Rights of Nature (2008), Kimmerer articulates ecological reciprocity (2013), and Ganeri & Garfield advance Fusion Philosophy uniting every world tradition as live partners.",
            parallelContext = "Completes Chronicle's four-course Philosophy curriculum as a genuinely polycentric, living global conversation.",
            linkedLessonId = "phil_gp_m4_world_philosophy_capstone"
        )
    ).sortedBy { it.yearNumeric }

    override val regionTracks: List<ChronoRegionTrack> = ChronoRegionTrack.globalPhilosophyTracks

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

package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object GlobalPhilosophyModules1And2 {

    val module1 = HistoricalEra(
        id = "phil_gp_mod1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "Classical Indian Darśanas",
        subtitle = "Orthodox Āstika & Heterodox Śramaṇa Systems",
        dateRange = "c. 700 BCE – 1400 CE",
        bannerResId = null,
        artifactName = "Upaniṣadic Dialogues, Sāṃkhya Kārikās & Nāgārjuna's Verses",
        artifactOrigin = "Gangetic Basin, Nālandā, Kāñcī, Śṛṅgerī & Classical India · c. 700 BCE – 1400 CE",
        artifactDescription = "Two millennia of rigorous Indian philosophical debate across orthodox Vedic schools (Vedānta, Sāṃkhya, Yoga, Vaiśeṣika, Mīmāṃsā) and heterodox Śramaṇa challengers (Buddhism, Jainism, Cārvāka, Ājīvika).",
        lessons = listOf(
            // ── LESSON 1 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m1_upanishads_vedanta",
                eraId = "phil_gp_mod1",
                orderInEra = 1,
                title = "The Upaniṣads & Vedānta: Śaṅkara, Rāmānuja & Madhva",
                subtitle = "Brahman, Ātman, Tat Tvam Asi, Advaita Non-Dualism, Viśiṣṭādvaita & Dvaita",
                region = "Vedānta & Upaniṣads",
                dateLabel = "c. 700 BCE – 1317 CE · Upaniṣads to Madhva",
                readMinutes = 6,
                xpReward = 150,
                hookQuestion = "Is the conscious witness inside you identical to the ultimate ground of the universe, an inseparable part of it, or forever distinct from it?",
                overviewSummary = "Trace the arc from Upaniṣadic inquiry into Brahman and Ātman to the great Vedānta rivalry among Śaṅkara's Advaita non-dualism, Rāmānuja's qualified non-dualism, and Madhva's strict dualism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_uv_1",
                        chapterLabel = "CHAPTER I · THE UPANIṢADIC REVOLUTION",
                        heading = "Brahman, Ātman & The Salt Dissolved in Water",
                        dateStamp = "Gangetic Plains · c. 700 – 500 BCE",
                        narrative = "Around 700 BCE, forest dialogues called the Upaniṣads shifted Indian philosophy from outward ritual sacrifice toward radical interior inquiry. In the Chāndogya Upaniṣad, sage Uddālaka instructs his proud son Śvetaketu to dissolve salt in water; though invisible, every drop tastes salty. So too, Uddālaka teaches, an unseen ultimate reality—Brahman—pervades the entire cosmos, and it is none other than your innermost witnessing consciousness, Ātman. 'Tat Tvam Asi'—'That Thou Art'—became classical Vedānta's most explosive philosophical proposition.",
                        primarySourceQuote = "That which is the subtle essence—in that has all this world its self. That is the truth. That is the Self. That thou art, Śvetaketu.",
                        primarySourceAuthor = "Chāndogya Upaniṣad · VI.8.7 (c. 600 BCE)",
                        globalContextNote = "The Bṛhadāraṇyaka Upaniṣad preserves rare ancient debates featuring female philosopher Gārgī Vācaknavī cross-examining Yājñavalkya before King Janaka's royal assembly—predating Plato's dialogues by two centuries.",
                        proScholarNote = "In Sanskrit philosophy, a darśana ('vision' or 'viewpoint') is never mere dogma; Upaniṣadic statements (śruti) were systematically tested through logical inference (yukti) and experiential verification (anubhava) in public debates (vāda).",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "The Upaniṣads turned philosophical inquiry inward, proposing that the deepest ground of the cosmos (Brahman) is intimately linked to the witnessing self (Ātman)."
                    ),
                    StoryCard(
                        id = "phil_gp_c_uv_2",
                        chapterLabel = "CHAPTER II · ŚAṄKARA'S ADVAITA VEDĀNTA",
                        heading = "Non-Dualism, Māyā & The Rope Mistaken for a Snake",
                        dateStamp = "Kalady, Śṛṅgerī & Kāñcī · c. 788 – 820 CE",
                        narrative = "Eighth-century philosopher Ādi Śaṅkara unified the Upaniṣads, Brahma Sūtras, and Bhagavad Gītā into Advaita ('not-two') Vedānta. Just as a traveler in twilight panics upon mistaking a coiled rope for a venomous snake, Śaṅkara argued that ignorant projection (adhyāsa) superimposes separate egos and finite objects onto pure, qualityless consciousness—Nirguṇa Brahman. Once clear insight dawns, the 'snake' vanishes without ever having harmed the rope. The world is neither utterly non-existent nor ultimately real; it is Māyā, provisionally real like a vivid dream before waking.",
                        primarySourceQuote = "Brahman is real; the world is provisional appearance; the individual self is non-different from Brahman itself.",
                        primarySourceAuthor = "Śaṅkara Tradition · Brahmajñānāvalīmālā v. 20 (Advaita Summary)",
                        globalContextNote = "Śaṅkara's two-level truth framework—conventional reality (vyāvahārika) versus ultimate non-dual reality (pāramārthika)—directly parallels Parmenides' Way of Truth and Nāgārjuna's Buddhist Two Truths doctrine.",
                        proScholarNote = "Śaṅkara sharply rejected subjective idealism (Vijñānavāda): in his Brahmasūtrabhāṣya (II.2.28), he defends empirical realism at the everyday level, arguing that waking objects like pillars and pots resist mere imagination—only sublated at ultimate liberation (mokṣa).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Advaita Vedānta teaches that everyday physical objects are hallucinations you can ignore while crossing a busy street.",
                            "Śaṅkara explicitly defended empirical realism (vyāvahārika satta): fire still burns and ethics still bind until ultimate realization—Māyā means dependent, non-ultimate existence, not whimsical illusion."
                        ),
                        plainEnglishTakeaway = "Śaṅkara's Advaita explains everyday multiplicity as provisionally real appearance (Māyā) superimposed on one undivided, non-intentional consciousness (Brahman)."
                    ),
                    StoryCard(
                        id = "phil_gp_c_uv_3",
                        chapterLabel = "CHAPTER III · RĀMĀNUJA & MADHVA ANSWER BACK",
                        heading = "Qualified Unity & Radical Dualism Reclaim the World",
                        dateStamp = "Śrīraṅgam (c. 1017 – 1137) & Udupi (1238 – 1317 CE)",
                        narrative = "Śaṅkara's austere non-dualism drew formidable philosophical counterattacks. Eleventh-century thinker Rāmānuja forged Viśiṣṭādvaita ('qualified non-dualism'): all conscious souls and physical matter are genuinely real, forming the living body (śarīra) of a personal Supreme Reality (Saguṇa Brahman) without dissolving into blank sameness. Asking 'whose ignorance is Māyā?', Rāmānuja argued that consciousness is always intentional—awareness of something—never an empty void. Later, Madhva went further into Dvaita (dualism), positing five eternal, irreconcilable differences separating God, individual souls, and matter.",
                        primarySourceQuote = "Consciousness is never devoid of attributes; every act of cognition necessarily illuminates a differentiated object to a knowing subject.",
                        primarySourceAuthor = "Rāmānuja · Śrībhāṣya I.1.1 (c. 1100 CE)",
                        globalContextNote = "Rāmānuja's insistence that consciousness is always directed toward an object anticipates Franz Brentano and Edmund Husserl's nineteenth-century European doctrine of intentionality by eight hundred years.",
                        proScholarNote = "Madhva's Dvaita ontology built a rigorous realistic epistemology (sākṣin—the infallible witness-consciousness) that influenced Navya-Nyāya logicians and grounded devotional bhakti traditions insisting 'I wish to taste sugar, not become sugar.'",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Vedānta was never a monolith: Śaṅkara defended radical unity, Rāmānuja preserved real cosmos-as-divine-body, and Madhva insisted on eternal real difference."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_uv_1",
                        prompt = "Order these landmark developments in the Vedānta tradition chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_uv_o1", "Principal Upaniṣads articulate the Brahman–Ātman inquiry", "c. 700 – 500 BCE"),
                            ChronologyEventItem("phil_gp_uv_o2", "Ādi Śaṅkara systematizes Advaita (non-dual) Vedānta", "c. 788 – 820 CE"),
                            ChronologyEventItem("phil_gp_uv_o3", "Rāmānuja critiques Māyā and formulates Viśiṣṭādvaita", "c. 1017 – 1137 CE"),
                            ChronologyEventItem("phil_gp_uv_o4", "Madhva establishes Dvaita Vedānta's fivefold eternal difference", "1238 – 1317 CE")
                        ),
                        historianExplanation = "Vedānta unfolded over two millennia as rival philosophers reinterpreted the exact same Upaniṣadic texts into non-dualist, qualified non-dualist, and realist dualist systems."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_uv_2",
                        prompt = "Match each Vedānta school to its core metaphysical stance.",
                        pairs = listOf(
                            ConceptPair("phil_gp_uv_m1", "Advaita Vedānta (Śaṅkara)", "Ultimate reality is qualityless non-dual Brahman; plurality is provisionally real Māyā"),
                            ConceptPair("phil_gp_uv_m2", "Viśiṣṭādvaita (Rāmānuja)", "Real souls and real matter form the inseparable living body of a personal Supreme Reality"),
                            ConceptPair("phil_gp_uv_m3", "Dvaita Vedānta (Madhva)", "God, individual souls, and physical matter remain eternally distinct and real")
                        ),
                        historianExplanation = "All three schools revered the Upaniṣads yet defended incompatible ontologies of unity, organic qualification, and real difference."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_uv_3",
                        prompt = "What philosophical objection does Rāmānuja raise against Śaṅkara's Advaita in the Śrībhāṣya?",
                        excerpt = "\"Consciousness is never devoid of attributes; every act of cognition necessarily illuminates a differentiated object to a knowing subject.\"",
                        options = listOf(
                            "A completely attribute-free, objectless consciousness (Nirguṇa Brahman) is epistemologically incoherent because all actual awareness involves a subject knowing a differentiated object.",
                            "The Upaniṣads should be discarded in favor of purely sensory materialism that rejects both souls and Brahman.",
                            "Consciousness exists only during dreamless sleep when all objects and attributes disappear.",
                            "Because the physical world is an illusion, human knowledge can never illuminate real external objects."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Rāmānuja's 'sevenfold refutation of Avidyā' argued that real cognition is inherently structured and intentional, undermining Śaṅkara's claim of featureless, non-intentional consciousness.",
                        distractorNudges = mapOf(
                            1 to "Rāmānuja was an orthodox Āstika Vedāntin who revered the Upaniṣads—he rejected materialism while defending the reality of the physical world.",
                            2 to "That is actually Śaṅkara's Advaita appeal to deep sleep—Rāmānuja argued even deep sleep retains an 'I' subject.",
                            3 to "Rāmānuja rejected the claim that the world is illusion; his realism insists cognition genuinely grasps real external objects."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Principal Upaniṣads", "Patrick Olivelle (trans.)", "Authoritative critical translation of the Bṛhadāraṇyaka and Chāndogya dialogues."),
                    HistorianSource("Brahmasūtrabhāṣya & Śrībhāṣya", "Śaṅkara & Rāmānuja", "Foundational rival commentaries defining Advaita and Viśiṣṭādvaita metaphysics.")
                )
            ),

            // ── LESSON 2 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m1_samkhya_yoga_nyaya",
                eraId = "phil_gp_mod1",
                orderInEra = 2,
                title = "Sāṃkhya, Yoga, Vaiśeṣika & Mīmāṃsā: The Orthodox Matrix",
                subtitle = "Puruṣa & Prakṛti, Three Guṇas, Patañjali's Eightfold Mind, Atomism & Linguistic Hermeneutics",
                region = "Orthodox Systems",
                dateLabel = "c. 300 BCE – 700 CE · Six Āstika Darśanas",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "How did classical Indian orthodox schools analyze mind, matter, atoms, and language into six tightly interlocking analytical frameworks?",
                overviewSummary = "Survey the analytical architecture of India's orthodox Āstika darśanas: Sāṃkhya dualism and the three Guṇas, Patañjali's Yoga psychology, Vaiśeṣika atomism, and Mīmāṃsā philosophy of language.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_sy_1",
                        chapterLabel = "CHAPTER I · SĀṂKHYA DUALISM & THE THREE GUṆAS",
                        heading = "Pure Witness Consciousness Meets Dynamic Nature",
                        dateStamp = "Kapila Tradition & Īśvarakṛṣṇa's Sāṃkhyakārikā · c. 350 CE",
                        narrative = "Classical India grouped its orthodox Vedic-accepting (Āstika) philosophies into six paired darśanas. The oldest analytical pair, Sāṃkhya ('enumeration'), divides reality into two irreducible principles: Puruṣa—pure, inactive, luminous witnessing consciousness—and Prakṛti, dynamic material nature. Crucially, unlike Descartes, Sāṃkhya classifies intellect (buddhi), ego, and sensory mind inside material Prakṛti! Everything in nature evolves from three shifting strands called Guṇas: Sattva (clarity and harmony), Rajas (restless energy), and Tamas (inertia and heaviness). Suffering arises when Puruṣa mistakes Prakṛti's mental drama for itself.",
                        primarySourceQuote = "From the conjunction of the two, insentient nature appears as if conscious, and the indifferent witness appears as if an actor.",
                        primarySourceAuthor = "Īśvarakṛṣṇa · Sāṃkhyakārikā v. 20 (c. 350 CE)",
                        globalContextNote = "Sāṃkhya's non-theistic dualism—explaining cosmic evolution through matter's self-organizing Guṇas without needing a creator deity—startled early European scholars expecting Indian philosophy to be uniformly theistic.",
                        proScholarNote = "Sāṃkhya defends Satkāryavāda (the effect pre-exists potentially in its material cause, like sesame oil inside seeds)—directly opposing Nyāya-Vaiśeṣika's Asatkāryavāda, which holds that an effect like a clay pot is a genuinely new ontological entity.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Sāṃkhya splits pure awareness (Puruṣa) from dynamic nature (Prakṛti)—placing even thoughts and ego on the physical side woven from three Guṇas."
                    ),
                    StoryCard(
                        id = "phil_gp_c_sy_2",
                        chapterLabel = "CHAPTER II · PATAÑJALI'S YOGA SŪTRAS",
                        heading = "An Empirical Manual for Quieting Mental Turbulence",
                        dateStamp = "Classical India · c. 200 – 400 CE",
                        narrative = "Paired closely with Sāṃkhya's metaphysics, Patañjali's compact 195-aphorism Yoga Sūtras defines yoga not as gymnastics, but as 'the stilling of the fluctuations of the mind' (citta-vṛtti-nirodha). Its eightfold discipline (Aṣṭāṅga) builds systematically from ethical restraints (yamas like non-violence and truthfulness) and personal observances, through steady posture (āsana) and breath regulation (prāṇāyāma), into inward concentration (dhāraṇā), unbroken meditation (dhyāna), and lucid absorption (samādhi). When mental ripples subside, the witnessing Puruṣa finally abides in its own undisturbed nature.",
                        primarySourceQuote = "Yoga is the cessation of the turnings of thought. Then the seer abides in its own true form.",
                        primarySourceAuthor = "Patañjali · Yoga Sūtras I.2–3 (c. 300 CE)",
                        globalContextNote = "Patañjali's taxonomy of mental habits (saṃskāras) and cognitive afflictions (kleśas) shares structural DNA with Buddhist Abhidharma meditation manuals compiled in neighboring vihāras.",
                        proScholarNote = "Unlike classical atheistic Sāṃkhya, Patañjali introduces Īśvara—not as a world-creating judge, but as a uniquely untroubled special Puruṣa serving as an ideal contemplative anchor (Īśvarapraṇidhāna).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Patañjali's classical Yoga Sūtras is primarily a physical fitness manual describing dozens of athletic stretching postures.",
                            "Only three of Patañjali's 195 sūtras mention physical posture (āsana)—simply advising a steady, comfortable seat—while over 95% analyzes ethics, cognitive psychology, habit-patterns, and contemplative awareness."
                        ),
                        plainEnglishTakeaway = "Patañjali's Yoga is an eightfold psychological discipline designed to still mental turbulence so awareness stops identifying with passing thoughts."
                    ),
                    StoryCard(
                        id = "phil_gp_c_sy_3",
                        chapterLabel = "CHAPTER III · VAIŚEṢIKA ATOMISM & MĪMĀṂSĀ HERMENEUTICS",
                        heading = "Cataloguing Reality's Atoms and the Logic of Speech",
                        dateStamp = "Kaṇāda (c. 200 BCE) & Kumārila Bhaṭṭa (c. 650 CE)",
                        narrative = "Rounding out the orthodox matrix—alongside Nyāya's formal logic—were Vaiśeṣika natural philosophy and Mīmāṃsā linguistic theory. Sage Kaṇāda's Vaiśeṣika Sūtras proposed an independent atomic theory: earth, water, fire, and air consist of eternal indivisible atoms (paramāṇu) combining through motion, organized under seven ontological categories (padārthas) including substance, quality, action, universal, and absence. Meanwhile, Jaimini's Mīmāṃsā—sharpened by Kumārila Bhaṭṭa and Prabhākara—pioneered legal and linguistic hermeneutics, dissecting how sentences convey binding moral duty (dharma) without requiring a personal creator.",
                        primarySourceQuote = "Dharma is that which leads to worldly prosperity and the highest good; its precise inquiry proceeds through reasoned examination of authoritative injunctions.",
                        primarySourceAuthor = "Kaṇāda · Vaiśeṣika Sūtras I.1.2 (c. 2nd century BCE)",
                        globalContextNote = "Kaṇāda's Vaiśeṣika atomism developed independently of Democritus and Epicurus in Greece, yet differed subtly by assigning qualitative properties like color and taste directly to specific atomic types.",
                        proScholarNote = "Mīmāṃsā rules of textual interpretation (Mīmāṃsā-nyāyas)—such as resolving statutory contradictions and distinguishing binding commands from mere praise (arthavāda)—are still cited by Indian Supreme Court justices in modern statutory construction.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Vaiśeṣika mapped physical atoms and ontological categories, while Mīmāṃsā forged rigorous rules of language and legal-moral interpretation."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_sy_1",
                        prompt = "Order these orthodox Indian darśana texts chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_sy_o1", "Kaṇāda's Vaiśeṣika Sūtras articulate Indian atomism and ontological categories", "c. 200 BCE"),
                            ChronologyEventItem("phil_gp_sy_o2", "Patañjali compiles the classical Yoga Sūtras on mental discipline", "c. 200 – 400 CE"),
                            ChronologyEventItem("phil_gp_sy_o3", "Īśvarakṛṣṇa composes the Sāṃkhyakārikā summarizing Puruṣa and Prakṛti", "c. 350 CE"),
                            ChronologyEventItem("phil_gp_sy_o4", "Kumārila Bhaṭṭa advances Mīmāṃsā epistemology and linguistic philosophy", "c. 650 CE")
                        ),
                        historianExplanation = "Across nearly a millennium, the orthodox Āstika schools expanded from concise root sūtras into detailed analytical treatises engaging Buddhist and Jain critics."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_sy_2",
                        prompt = "Match each orthodox darśana concept to its exact philosophical meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_sy_m1", "Puruṣa vs. Prakṛti", "Sāṃkhya's dualism separating pure witnessing consciousness from dynamic material nature (including intellect)"),
                            ConceptPair("phil_gp_sy_m2", "Three Guṇas", "Sattva (clarity), Rajas (activity), and Tamas (inertia)—the dynamic strands weaving all of Prakṛti"),
                            ConceptPair("phil_gp_sy_m3", "Vaiśeṣika Padārthas", "Fundamental ontological categories (substance, quality, motion, universal, particularity, inherence, absence)")
                        ),
                        historianExplanation = "Together these systems gave classical India a rigorous vocabulary for mind, matter, causation, atomism, and linguistic meaning."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_sy_3",
                        prompt = "How does Sāṃkhya's dualism fundamentally differ from René Descartes's mind–body dualism?",
                        excerpt = "\"From the conjunction of the two, insentient nature appears as if conscious, and the indifferent witness appears as if an actor.\"",
                        options = listOf(
                            "Sāṃkhya places thoughts, ego, memory, and intellect inside dynamic material Prakṛti, reserving Puruṣa strictly for pure contentless witnessing consciousness.",
                            "Sāṃkhya denies that physical matter exists at all, treating Prakṛti as a purely mental illusion inside Puruṣa.",
                            "Sāṃkhya locates physical atoms inside Puruṣa while assigning emotions and sensations to an immaterial divine creator.",
                            "Sāṃkhya collapses consciousness into brain chemistry, anticipating modern eliminative materialism."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Unlike Descartes—who placed all thinking, feeling, and willing inside immaterial res cogitans—Sāṃkhya treats cognitive machinery as subtle physical Prakṛti illuminated by silent, inactive Puruṣa.",
                        distractorNudges = mapOf(
                            1 to "Sāṃkhya is strictly realist about Prakṛti—material nature genuinely exists and evolves independently of illusion.",
                            2 to "Puruṣa has zero physical atoms or active causal agency; atoms belong to Vaiśeṣika and material processes belong to Prakṛti.",
                            3 to "Sāṃkhya explicitly rejects materialism by insisting pure witnessing consciousness (Puruṣa) can never be reduced to Prakṛti."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Classical Sāṃkhya", "Gerald James Larson", "Authoritative historical and philosophical study of Puruṣa, Prakṛti, and Īśvarakṛṣṇa's Sāṃkhyakārikā."),
                    HistorianSource("The Yoga Sūtras of Patañjali", "Edwin F. Bryant", "Translation paired with classical Sanskrit commentaries by Vyāsa and Vācaspati Miśra.")
                )
            ),

            // ── LESSON 3 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m1_buddhism_nagarjuna",
                eraId = "phil_gp_mod1",
                orderInEra = 3,
                title = "Buddhist Philosophy: Dependent Origination & Nāgārjuna's Śūnyatā",
                subtitle = "Pratītyasamutpāda, Momentariness, Madhyamaka Emptiness, Catuṣkoṭi & Yogācāra Mind-Only",
                region = "Śramaṇa & Buddhist Schools",
                dateLabel = "c. 500 BCE – 500 CE · Buddha to Vasubandhu",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If nothing in the universe possesses an independent, self-sufficient essence, does reality collapse into nihilism—or does emptiness make change and compassion possible?",
                overviewSummary = "Follow Buddhist philosophy from Pratītyasamutpāda and Abhidharma momentariness to Nāgārjuna's Madhyamaka analysis of Śūnyatā and Vasubandhu's Yogācāra idealism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_bn_1",
                        chapterLabel = "CHAPTER I · PRATĪTYASAMUTPĀDA & MOMENTARINESS",
                        heading = "Nothing Stands Alone; Everything Arises in Dependence",
                        dateStamp = "Magadha & Early Abhidharma Schools · c. 500 – 100 BCE",
                        narrative = "Breaking sharply with permanent substance metaphysics, early Buddhist philosophy anchored its worldview in Pratītyasamutpāda—Dependent Origination: 'When this exists, that comes to be; when this ceases, that ceases.' Nothing—neither a chariot, a mountain, nor a human soul—exists independently. Later Abhidharma analysts pushed impermanence (anicca) to a startling logical limit called Kṣaṇikavāda (momentariness): reality is not enduring blocks moving through time, but cascading flashes of momentary elemental events (dharmas) arising and vanishing in rapid causal succession like frames of a film.",
                        primarySourceQuote = "When this is, that is; from the arising of this comes the arising of that. When this is not, that is not; from the cessation of this comes the cessation of that.",
                        primarySourceAuthor = "Majjhima Nikāya · Bahudhātuka Sutta (Pali Canon)",
                        globalContextNote = "Abhidharma's reduction of enduring objects to momentary causal sequences anticipates both David Hume's bundle theory and modern process physics—two millennia earlier.",
                        proScholarNote = "Abhidharma schools (like Sarvāstivāda and Sautrāntika) still treated ultimate micro-elements (dharmas) as bearing intrinsic nature (svabhāva)—the exact assumption Mahāyāna philosopher Nāgārjuna would soon dismantle.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Buddhist philosophy replaced fixed substances with Dependent Origination: every phenomenon exists only as an interdependent node in a shifting causal web."
                    ),
                    StoryCard(
                        id = "phil_gp_c_bn_2",
                        chapterLabel = "CHAPTER II · NĀGĀRJUNA'S ŚŪNYATĀ & THE CATUṢKOṬI",
                        heading = "Emptiness Means Interdependence, Not Blank Nothingness",
                        dateStamp = "Andhra / Nāgārjunakoṇḍa · c. 150 – 250 CE",
                        narrative = "In his terse, dazzling Mūlamadhyamakakārikā, second-century philosopher Nāgārjuna turned the logic of Dependent Origination against Abhidharma's own indivisible dharmas. If anything possessed independent, self-caused intrinsic essence (svabhāva), it could never change, interact, or be caused by anything else! Using the four-cornered Catuṣkoṭi (neither is, nor is not, nor both, nor neither), Nāgārjuna exposed hidden contradictions in every absolutist theory of causation, motion, and self. His electrifying conclusion: Śūnyatā (emptiness of intrinsic essence) IS Dependent Origination—the Middle Way between eternalism and nihilism.",
                        primarySourceQuote = "Whatever is dependently co-arisen, that is explained to be emptiness. That, being a dependent designation, is itself the middle way.",
                        primarySourceAuthor = "Nāgārjuna · Mūlamadhyamakakārikā XXIV.18 (c. 200 CE)",
                        globalContextNote = "Nāgārjuna's critique of essentialist concepts resonates strikingly with Ludwig Wittgenstein's later philosophy of language and Jacques Derrida's deconstruction—both studied alongside Madhyamaka today.",
                        proScholarNote = "In Chapter XXIV, Nāgārjuna explicitly answers critics who accuse him of nihilism: 'For him to whom emptiness is clear, everything becomes clear'—because if things had rigid svabhāva, growth, ethics, and liberation would be frozen impossible.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Nāgārjuna's doctrine of Śūnyatā (emptiness) is pessimistic nihilism claiming nothing actually exists and nothing matters.",
                            "Nāgārjuna explicitly refuted nihilism: 'empty' means empty of isolated, independent self-essence (svabhāva)—which is precisely why causation, ethical action, and compassion work at all."
                        ),
                        plainEnglishTakeaway = "Nāgārjuna proved that emptiness (Śūnyatā) does not mean 'nothing exists'—it means nothing exists independently of everything else."
                    ),
                    StoryCard(
                        id = "phil_gp_c_bn_3",
                        chapterLabel = "CHAPTER III · VASUBANDHU & YOGĀCĀRA CONSCIOUSNESS-ONLY",
                        heading = "Deconstructing the Subject–Object Divide from Within",
                        dateStamp = "Puruṣapura & Ayodhyā · c. 350 – 450 CE",
                        narrative = "Two centuries after Nāgārjuna, brothers Asaṅga and Vasubandhu built Mahāyāna's second great pillar: Yogācāra (Vijñānavāda, 'representation-only'). In his Twenty Verses, Vasubandhu attacked external physical atomism with razor-sharp geometry—if indivisible atoms touch on all six sides, they occupy the same point and can never build macroscopic bodies! Instead, Yogācāra analyzes experience as a stream of eight consciousnesses anchored by the deep storehouse consciousness (ālayavijñāna), where karmic imprints ripen into the constructed illusion of an inner grasping ego split from outer objects.",
                        primarySourceQuote = "All this is representation-only, because of the appearance of non-existent objects—just as one with an eye affliction sees non-existent hairs or a double moon.",
                        primarySourceAuthor = "Vasubandhu · Viṃśatikā (Twenty Verses) v. 1 (c. 400 CE)",
                        globalContextNote = "Vasubandhu's geometrical refutation of point-like atoms anticipates George Berkeley's idealism and Immanuel Kant's Second Antinomy over infinite divisibility by over a millennium.",
                        proScholarNote = "Contemporary scholars (like Dan Lusthaus and Jay Garfield) debate whether Vasubandhu was a strict metaphysical idealist or a radical phenomenologist showing we never encounter mind-independent objects outside cognitive construction (vijñapti-mātra).",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Yogācāra shifted focus to cognitive architecture, arguing that the sharp split between inner ego and outer physical objects is constructed inside awareness."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_bn_1",
                        prompt = "Order these milestones in classical Buddhist philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_bn_o1", "Early Buddhist discourses formulate Pratītyasamutpāda (Dependent Origination)", "c. 500 BCE"),
                            ChronologyEventItem("phil_gp_bn_o2", "Abhidharma schools analyze reality into momentary dharmas", "c. 250 – 100 BCE"),
                            ChronologyEventItem("phil_gp_bn_o3", "Nāgārjuna composes Mūlamadhyamakakārikā founding Madhyamaka", "c. 150 – 250 CE"),
                            ChronologyEventItem("phil_gp_bn_o4", "Vasubandhu writes the Twenty Verses systematizing Yogācāra", "c. 350 – 450 CE")
                        ),
                        historianExplanation = "Buddhist philosophy progressed from early relational insights to Abhidharma micro-analysis, Nāgārjuna's radical critique of essence, and Vasubandhu's cognitive turn."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_bn_2",
                        prompt = "Match each Buddhist philosophical term with its precise definition.",
                        pairs = listOf(
                            ConceptPair("phil_gp_bn_m1", "Svabhāva", "Independent, permanent, self-sufficient intrinsic essence—the exact thing Nāgārjuna argues nothing possesses"),
                            ConceptPair("phil_gp_bn_m2", "Śūnyatā", "Emptiness of independent essence—equivalent to Dependent Origination rather than blank nothingness"),
                            ConceptPair("phil_gp_bn_m3", "Catuṣkoṭi", "Four-cornered logical tetralemma (is / is not / both / neither) used to expose metaphysical extremes")
                        ),
                        historianExplanation = "Precision over svabhāva, śūnyatā, and the Catuṣkoṭi prevents confusing Madhyamaka's relational realism with lazy skepticism or nihilism."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_bn_3",
                        prompt = "Why does Nāgārjuna equate Śūnyatā (emptiness) directly with Dependent Origination in verse XXIV.18?",
                        excerpt = "\"Whatever is dependently co-arisen, that is explained to be emptiness. That, being a dependent designation, is itself the middle way.\"",
                        options = listOf(
                            "Because arising in dependence on causes proves a phenomenon lacks isolated self-essence (svabhāva), steering cleanly between rigid eternalism and destructive nihilism.",
                            "Because dependent things are completely non-existent hallucinations with zero causal efficacy in everyday life.",
                            "Because Nāgārjuna wanted to show that only one indivisible creator substance underlies all dependent things.",
                            "Because logical arguments can never tell the difference between causal dependence and total chaos."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Nāgārjuna's masterstroke was showing that interdependence and emptiness are two faces of one coin: lacking rigid essence is the exact condition that allows things to arise, interact, and transform.",
                        distractorNudges = mapOf(
                            1 to "Nāgārjuna explicitly affirms conventional causal efficacy (saṃvṛti-satya); denying causation is the nihilist extreme he rejects.",
                            2 to "Madhyamaka rejects any underlying eternal substance (whether Brahman or atomic svabhāva).",
                            3 to "Nāgārjuna uses tight reductio ad absurdum logic (prasaṅga) precisely to defend orderly dependent causation."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Fundamental Wisdom of the Middle Way", "Jay L. Garfield (trans.)", "Standard philosophical commentary on Nāgārjuna's Mūlamadhyamakakārikā."),
                    HistorianSource("Buddhism as Philosophy", "Mark Siderits", "Clear analytical introduction spanning Abhidharma, Madhyamaka, and Yogācāra.")
                )
            ),

            // ── LESSON 4 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m1_jain_carvaka_heterodox",
                eraId = "phil_gp_mod1",
                orderInEra = 4,
                title = "Jain Pluralism & Cārvāka Materialism: The Śramaṇa Challengers",
                subtitle = "Jīva & Ajīva, Anekāntavāda, Cārvāka Radical Empiricism & Ājīvika Determinism",
                region = "Śramaṇa & Buddhist Schools",
                dateLabel = "c. 550 BCE – 1380 CE · Mahāvīra to Sarvadarśanasaṃgraha",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Can reality be irreducibly many-sided—or were India's boldest skeptics right to strip away souls, karma, and afterlives to trust only direct sensory perception?",
                overviewSummary = "Explore the fiercely independent Śramaṇa challengers who rejected Vedic authority: Jain ontological pluralism (Jīva/Ajīva and Anekāntavāda), Cārvāka materialism, and Ājīvika determinism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_jc_1",
                        chapterLabel = "CHAPTER I · JAIN ONTOLOGY OF JĪVA, AJĪVA & ANEKĀNTAVĀDA",
                        heading = "Infinite Conscious Souls & Many-Sided Reality",
                        dateStamp = "Vaiśālī & Classical Jain Councils · c. 550 BCE – 500 CE",
                        narrative = "Alongside Buddhism, Jainism stood as a major heterodox (Nāstika) Śramaṇa tradition rejecting Vedic infallibility and a creator deity. Jain metaphysics divides an eternal, uncreated cosmos into infinitely many distinct conscious souls (Jīva) and five non-conscious substances (Ajīva: matter, space, time, and the principles of motion and rest). Remarkably, Jains treat karma not as an abstract moral ledger, but as ultra-fine physical dust sticking to the soul through passionate actions. Because every substance combines permanence and constant modification, Jain Anekāntavāda ('non-one-sidedness') and Syādvāda ('maybe-ism') insist no single viewpoint captures all of truth.",
                        primarySourceQuote = "One who knows one thing completely knows all things; one who knows all things knows one thing—for reality is interwoven with infinite facets.",
                        primarySourceAuthor = "Ācārāṅga Sūtra · I.3.4 (Early Jain Canon)",
                        globalContextNote = "The famous parable of the blind men examining an elephant originated in Indian Śramaṇa culture—dramatizing Jain intellectual non-violence (ahiṃsā in thought) against dogmatic absolutism.",
                        proScholarNote = "Jain logicians like Siddhasena Divākara and Malliṣeṇa developed Saptabhaṅgī (sevenfold conditional predication), anticipating modern paraconsistent and many-valued logics by showing how seemingly opposed predicates hold under distinct perspectives (nayas).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Jain philosophy united a pluralist cosmos of infinite souls (Jīva) and subtle material karma with Anekāntavāda—humble, multi-perspectival epistemology."
                    ),
                    StoryCard(
                        id = "phil_gp_c_jc_2",
                        chapterLabel = "CHAPTER II · CĀRVĀKA / LOKĀYATA MATERIALISM",
                        heading = "India's Fearless Ancient Empiricists and Skeptics",
                        dateStamp = "Ancient & Medieval India · c. 600 BCE – 1380 CE",
                        narrative = "No survey of Indian philosophy is honest without Cārvāka (also called Lokāyata, 'prevalent among the people')—classical India's uncompromising materialists and skeptics. Accepting ONLY direct sensory perception (pratyakṣa) as reliable knowledge, Cārvākas attacked inference itself because no finite set of observations guarantees a universal connection—anticipating David Hume's Problem of Induction by over a millennium! Consciousness, they argued, is no immortal soul; it emerges naturally when four physical elements (earth, water, fire, air) combine in the right proportion, just as intoxicating power emerges from fermenting molasses and grain.",
                        primarySourceQuote = "There is no heaven, no final liberation, nor any soul in another world; consciousness arises from the four elements just as fermenting ingredients produce intoxicating spirit.",
                        primarySourceAuthor = "Bṛhaspati Sūtra · quoted in Mādhava's Sarvadarśanasaṃgraha (c. 1380 CE)",
                        globalContextNote = "Like Epicurus in Greece, Cārvāka's original manuals were almost entirely lost and survive chiefly through hostile opponents' summaries—yet their relentless arguments forced every orthodox and Buddhist logician to sharpen their proofs.",
                        proScholarNote = "Seventh-century skeptic Jayarāśi Bhaṭṭa's surviving Tattvopaplavasiṃha ('The Lion That Upsets All Principles') goes even further than Cārvāka materialism, systematically dismantling every school's theory of knowledge—mirroring Pyrrhonian skepticism in ancient Greece.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Classical Indian philosophy was universally spiritual, otherworldly, and unanimous in accepting karma and rebirth.",
                            "For over two millennia, Cārvāka/Lokāyata materialists and Ājīvika determinists debated fiercely in Indian courts and academies—rejecting souls, karma, and afterlife while defending emergent physical consciousness."
                        ),
                        plainEnglishTakeaway = "Cārvāka/Lokāyata championed radical empiricism and emergent physicalism—treating mind like fermentation emerging from four material elements."
                    ),
                    StoryCard(
                        id = "phil_gp_c_jc_3",
                        chapterLabel = "CHAPTER III · ĀJĪVIKA NIYATI & THE GREAT DEBATE ARENA",
                        heading = "Strict Cosmic Determinism and India's Compendium of Views",
                        dateStamp = "Śrāvastī (c. 500 BCE) to Vijayanagara (c. 1380 CE)",
                        narrative = "Completing the Śramaṇa triangle was Makkhali Gosāla's Ājīvika school—patronized even by Mauryan emperors Aśoka and Daśaratha via carved Barabar caves. Ājīvikas defended absolute fatalistic determinism called Niyati (destiny): like a ball of string tossed down a hill unwinding to its fixed length, every soul must traverse an exact cosmic cycle before automatic release—human effort and moral karma change nothing. Centuries later, fourteenth-century scholar Mādhava Vidyāraṇya compiled the Sarvadarśanasaṃgraha, placing Cārvāka first and climbing through sixteen rival schools—proving Indian philosophy thrived as an argumentative ecosystem.",
                        primarySourceQuote = "Just as a ball of string, when thrown, unwinds strictly to its full length, so both fools and the wise run their destined course to the end of suffering.",
                        primarySourceAuthor = "Makkhali Gosāla · Sāmaññaphala Sutta (Dīgha Nikāya 2)",
                        globalContextNote = "The Barabar Rock-Cut Caves in Bihar—dedicated to Ājīvika ascetics in the third century BCE—stand as physical stone evidence of a major determinist school whose texts later vanished.",
                        proScholarNote = "Both the Buddha and Mahāvīra singled out Makkhali Gosāla as their most dangerous philosophical adversary—precisely because denying moral agency (akriyāvāda) threatened the ethical foundation of every liberation path.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "From Jain pluralism and Cārvāka materialism to Ājīvika determinism, India's Śramaṇa challengers forged one of history's richest arenas of open philosophical debate."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_jc_1",
                        prompt = "Order these milestones in heterodox Śramaṇa philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_jc_o1", "Mahāvīra and Makkhali Gosāla debate agency, karma, and Niyati in Magadha", "c. 550 – 480 BCE"),
                            ChronologyEventItem("phil_gp_jc_o2", "Mauryan rulers dedicate the Barabar rock-cut caves to Ājīvika philosophers", "c. 260 BCE"),
                            ChronologyEventItem("phil_gp_jc_o3", "Jayarāśi Bhaṭṭa composes the radically skeptical Tattvopaplavasiṃha", "c. 700 CE"),
                            ChronologyEventItem("phil_gp_jc_o4", "Mādhava Vidyāraṇya compiles sixteen rival systems in the Sarvadarśanasaṃgraha", "c. 1380 CE")
                        ),
                        historianExplanation = "Heterodox Śramaṇa debates endured for nearly two millennia, leaving enduring traces in architecture, logic, and encyclopedic compendia."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_jc_2",
                        prompt = "Match each Śramaṇa school with its distinctive metaphysical claim.",
                        pairs = listOf(
                            ConceptPair("phil_gp_jc_m1", "Jainism", "Infinite conscious souls (Jīva), subtle material karma, and many-sided reality (Anekāntavāda)"),
                            ConceptPair("phil_gp_jc_m2", "Cārvāka (Lokāyata)", "Only direct perception is valid; consciousness emerges physically from four material elements"),
                            ConceptPair("phil_gp_jc_m3", "Ājīvika (Makkhali Gosāla)", "Absolute cosmic determinism (Niyati) in which human effort cannot alter destined liberation")
                        ),
                        historianExplanation = "All three Nāstika schools rejected Vedic authority, yet defended mutually opposed philosophies of pluralism, materialism, and fatalistic determinism."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_jc_3",
                        prompt = "What philosophical thesis about mind does the Cārvāka fermentation analogy defend?",
                        excerpt = "\"Consciousness arises from the four elements just as fermenting ingredients produce intoxicating spirit.\"",
                        options = listOf(
                            "Emergent physicalism: conscious awareness is a higher-order property produced when non-conscious physical elements combine in a living body, ceasing when the body dissolves.",
                            "Substance dualism: an immortal conscious soul temporarily borrows physical elements like a tenant renting a house.",
                            "Panpsychism: every individual grain of earth and drop of water already possesses fully formed human consciousness.",
                            "Idealism: physical elements like water and fire exist only as ideas projected by an eternal mind."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Neither raw grain nor water alone is intoxicating, yet their combination produces alcohol; likewise, Cārvākas argued non-conscious matter produces consciousness through bodily organization.",
                        distractorNudges = mapOf(
                            1 to "Cārvākas fiercely rejected any immortal soul surviving bodily death.",
                            2 to "The fermentation analogy specifically shows a new property emerging from ingredients that lack it individually—not panpsychism.",
                            3 to "Cārvāka is India's classic materialist school, opposing Yogācāra and Advaita idealism."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Cārvāka/Lokāyata: An Anthology of Source Materials", "Ramkrishna Bhattacharya", "Rigorous reconstruction of classical Indian materialist fragments and arguments."),
                    HistorianSource("The Jaina Path of Purification", "Padmanabh S. Jaini", "Standard scholarly account of Jīva, Ajīva, karmic matter, and Anekāntavāda.")
                )
            )
        )
    )

    val module2 = HistoricalEra(
        id = "phil_gp_mod2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "East Asian Philosophy",
        subtitle = "Confucianism, Daoism, Legalism, Zen & The Kyoto School",
        dateRange = "c. 551 BCE – Present",
        bannerResId = null,
        artifactName = "Bamboo-Slip Daodejing, Analects, Shōbōgenzō & Basho",
        artifactOrigin = "Qufu, Chang'an, Hangzhou, Eihei-ji & Kyoto · c. 551 BCE – Present",
        artifactDescription = "From China's Warring States Hundred Schools—Confucian self-cultivation, Daoist naturalness, Mohist impartiality, and Legalist statecraft—to Song Neo-Confucianism, Chan/Zen Being-Time, and the Kyoto School.",
        lessons = listOf(
            // ── LESSON 5 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m2_confucianism_mencius_xunzi",
                eraId = "phil_gp_mod2",
                orderInEra = 1,
                title = "Confucianism & Neo-Confucianism: From Kongzi to Wang Yangming",
                subtitle = "Junzi, Ren, Li, Mencius vs. Xunzi, Zhu Xi's Li–Qi Metaphysics & Wang Yangming",
                region = "Confucianism & Legalism",
                dateLabel = "c. 551 BCE – 1529 CE · Kongzi to Wang Yangming",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Is moral goodness an innate seed waiting to be nurtured—or a hard-won craft sculpted against unruly human impulses—and can you truly know the good without acting on it?",
                overviewSummary = "Journey from Kongzi's Analects and the Mencius–Xunzi debate on human nature to Zhu Xi's Song Neo-Confucian cosmology of Li and Qi and Wang Yangming's Ming-era unity of knowledge and action.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_cm_1",
                        chapterLabel = "CHAPTER I · KONGZI, REN, LI & RECTIFICATION OF NAMES",
                        heading = "Turning Nobility of Birth into Nobility of Character",
                        dateStamp = "State of Lu · c. 551 – 479 BCE",
                        narrative = "Amid the fracturing Zhou feudal order, Kongzi (Confucius) staged a quiet moral revolution. Previously, junzi meant 'lord's son' by aristocratic blood; Confucius redefined the junzi as an exemplary ethical person cultivated through lifelong study. Two pillars held his vision together: Ren (humane benevolence anchored in reciprocity—'do not impose on others what you yourself do not desire') and Li (embodied ritual propriety channeling raw emotion into social grace). Equally vital was Zhengming—the Rectification of Names: when titles like 'ruler,' 'parent,' or 'judge' stop matching real ethical conduct, society unravels.",
                        primarySourceQuote = "Let the ruler be a ruler, the minister a minister, the father a father, and the son a son.",
                        primarySourceAuthor = "Confucius · Analects XII.11 (c. 5th century BCE)",
                        globalContextNote = "Confucius's meritocratic ideal of educated moral leadership inspired China's imperial civil-service examination system and later amazed European Enlightenment thinkers like Leibniz and Voltaire.",
                        proScholarNote = "Confucian ethics is relational rather than atomistic: you are never a bare isolated individual first, but a web of concrete roles (child, friend, citizen) perfected through practical judgment (yi) rather than mechanical rule-following.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Confucius transformed aristocracy into character cultivation—fusing humane empathy (ren), social ritual (li), and accountability to one's role (zhengming)."
                    ),
                    StoryCard(
                        id = "phil_gp_c_cm_2",
                        chapterLabel = "CHAPTER II · MENCIUS VS. XUNZI ON HUMAN NATURE",
                        heading = "Sprouts of Compassion or Crooked Timber Needing Steam?",
                        dateStamp = "Warring States China · c. 372 – 238 BCE",
                        narrative = "Two towering Confucian heirs split sharply over human nature (xing). Mencius (Mengzi) offered his immortal thought experiment: anyone suddenly seeing a toddler about to tumble into a deep well feels an instant flash of alarm and compassion—not for praise or reward, proving human hearts contain four innate 'moral sprouts' needing gentle tending like barley seedlings. A century later, Xunzi countered that raw human nature is self-interested and unruly; goodness is deliberate artifice (wei). Just as crooked wood requires steam and clamps to straighten, humans need teachers, music, and ritual discipline to become noble.",
                        primarySourceQuote = "Now when men suddenly see a child about to fall into a well, they all have a feeling of alarm and distress—not to gain favor with the child's parents, nor to seek praise.",
                        primarySourceAuthor = "Mencius · Mengzi 2A6 (c. 320 BCE)",
                        globalContextNote = "Mencius versus Xunzi mirrors Europe's later clash between Jean-Jacques Rousseau's innate natural empathy and Thomas Hobbes's insistence on institutional discipline—two millennia earlier.",
                        proScholarNote = "Despite calling raw nature 'bad' (e, meaning unruly appetite), Xunzi remained deeply optimistic about moral education—insisting any person on the street can become a sage through steady ritual practice, unlike his Legalist student Han Feizi.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Confucianism demands blind, unquestioning obedience to tyrannical rulers in the name of harmony.",
                            "Both Confucius and Mencius explicitly defended remonstrance against unjust rulers; Mencius even justified removing a tyrant who forfeits the Mandate of Heaven (Tianming), calling him a mere criminal rather than a king."
                        ),
                        plainEnglishTakeaway = "Mencius saw morality as innate sprouts to nurture, while Xunzi saw it as a disciplined craft—yet both prized education over brute coercion."
                    ),
                    StoryCard(
                        id = "phil_gp_c_cm_3",
                        chapterLabel = "CHAPTER III · ZHU XI & WANG YANGMING'S NEO-CONFUCIANISM",
                        heading = "Cosmic Pattern, Vital Energy & Unity of Knowledge and Action",
                        dateStamp = "Song (1130 – 1200) & Ming Dynasties (1472 – 1529 CE)",
                        narrative = "Challenged by Buddhist and Daoist metaphysics, Song-dynasty master Zhu Xi built a sweeping Neo-Confucian cosmology around two concepts: Li (coherent ordering principle or pattern—now written with a different character from ritual) and Qi (dynamic psychophysical vital energy). Like moonlight reflected in ten thousand rivers, one supreme pattern (Taiji) organizes every stone, tree, and moral duty, inviting scholars to 'investigate things' (gewu) patiently. Three centuries later, Ming general-philosopher Wang Yangming rebelled against bookish scholarship, unveiling Zhixing Heyi—the Unity of Knowledge and Action: genuinely knowing filial love or justice ALREADY means acting on it.",
                        primarySourceQuote = "Knowledge is the beginning of action, and action is the completion of knowledge; there has never been anyone who truly knew and yet did not act.",
                        primarySourceAuthor = "Wang Yangming · Instructions for Practical Living (Chuanxilu, c. 1518)",
                        globalContextNote = "Zhu Xi's Four Books commentary anchored civil-service curricula across China, Joseon Korea (Yi Hwang & Yi I), and Tokugawa Japan for six centuries, while Wang Yangming inspired Meiji reformers and modern pragmatists.",
                        proScholarNote = "Wang Yangming's doctrine of Liangzhi ('innate moral knowing') broke with Zhu Xi's external textual study after a famed crisis in which Wang meditated on bamboo for seven days trying to 'investigate its principle' and fell ill—concluding moral principle lives in responsive conscience.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Zhu Xi linked ethics to cosmic pattern (Li) and vital energy (Qi), while Wang Yangming insisted real moral knowledge is inseparable from lived action."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_cm_1",
                        prompt = "Order these milestones in Confucian and Neo-Confucian philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_cm_o1", "Kongzi (Confucius) redefines the junzi around ren and li", "c. 551 – 479 BCE"),
                            ChronologyEventItem("phil_gp_cm_o2", "Mencius argues for innate moral sprouts via the child-at-the-well case", "c. 320 BCE"),
                            ChronologyEventItem("phil_gp_cm_o3", "Zhu Xi synthesizes Song Neo-Confucian metaphysics of Li and Qi", "1130 – 1200 CE"),
                            ChronologyEventItem("phil_gp_cm_o4", "Wang Yangming formulates the Unity of Knowledge and Action", "1472 – 1529 CE")
                        ),
                        historianExplanation = "Confucianism evolved across two millennia from Warring States ethical humanism into Song cosmic metaphysics and Ming action-centered conscience."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_cm_2",
                        prompt = "Match each Confucian concept with its exact philosophical meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_cm_m1", "Junzi", "An exemplary moral person defined by cultivated character rather than aristocratic birth"),
                            ConceptPair("phil_gp_cm_m2", "Li & Qi (Zhu Xi)", "Coherent cosmic ordering principle (Li) paired with dynamic psychophysical vital energy (Qi)"),
                            ConceptPair("phil_gp_cm_m3", "Zhixing Heyi (Wang Yangming)", "The unity of knowledge and action—genuine moral knowing intrinsically expresses itself in conduct")
                        ),
                        historianExplanation = "Tracking the shift from classical social ethics to Song-Ming metaphysics reveals how Confucianism continually reinvented itself."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_cm_3",
                        prompt = "What core philosophical point does Wang Yangming advance with his Unity of Knowledge and Action?",
                        excerpt = "\"Knowledge is the beginning of action, and action is the completion of knowledge; there has never been anyone who truly knew and yet did not act.\"",
                        options = listOf(
                            "Real moral knowledge is not passive verbal memorization; if someone claims to know what is right yet never acts accordingly, their supposed knowledge is incomplete or blocked by selfish desire.",
                            "Scholars should act impulsively first and never reflect on moral principles or consequences.",
                            "Book learning automatically guarantees virtuous conduct without any personal effort or practice.",
                            "Ethical knowledge belongs purely to theoretical astronomy and has no bearing on daily conduct."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Wang Yangming compared moral knowing to smelling a foul odor or seeing a lovely flower: genuine perception and affective response happen together, making armchair ethics a contradiction in terms.",
                        distractorNudges = mapOf(
                            1 to "Wang Yangming emphasized lucid conscience (liangzhi) guiding action—never blind impulsiveness.",
                            2 to "That was the exact complacency in late Song–Ming exam culture that Wang Yangming was criticizing.",
                            3 to "Wang Yangming argued the exact opposite: ethical principle is realized directly in everyday human responsiveness."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Introduction to Classical Chinese Philosophy", "Bryan W. Van Norden", "Clear analytical guide to Confucius, Mencius, Xunzi, and the Warring States debates."),
                    HistorianSource("Instructions for Practical Living", "Wang Yangming (Wing-tsit Chan, trans.)", "Foundational Ming-dynasty dialogues on innate moral knowing and unity of knowledge and action.")
                )
            ),

            // ── LESSON 6 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m2_daoism_laozi_zhuangzi",
                eraId = "phil_gp_mod2",
                orderInEra = 2,
                title = "Daoism: The Way, Wu Wei & Natural Possibility",
                subtitle = "Daodejing, Wu Wei, Ziran, Zhuangzi's Perspectivism, Cook Ding & Wang Bi's Ontology of Wu",
                region = "Daoism & Naturalism",
                dateLabel = "c. 400 BCE – 249 CE · Laozi to Wang Bi",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Why does forcing control so often backfire—and how can effortless alignment (wu wei) achieve more than rigid willpower?",
                overviewSummary = "Explore Daoism's subtle philosophy of nature and agency: the Daodejing on Dao, De, wu wei, and ziran; Zhuangzi's butterfly and Cook Ding; and Wang Bi's Neo-Daoist ontology of nothingness.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_dl_1",
                        chapterLabel = "CHAPTER I · THE DAODEJING: DAO, DE, WU WEI & ZIRAN",
                        heading = "Water Erodes Granite Without Ever Fighting It",
                        dateStamp = "Guodian & Mawangdui Bamboo Slips · c. 400 – 200 BCE",
                        narrative = "Opening with a famous paradox—'The Dao that can be spoken is not the constant Dao'—the 5,000-character Daodejing attributed to Laozi warns that human language and rigid moralizing slice up living reality. Dao is the nameless generative source and rhythm of the cosmos; De is each creature's innate virtuous potency when aligned with it. Rather than micromanaging people or nature, the sage practices Wu Wei ('non-coercive, effortless action') so things unfold through Ziran ('self-so-ness' or spontaneous naturalness). Like soft water yielding around boulders yet carving canyons, unforced responsiveness outlasts brittle force.",
                        primarySourceQuote = "Nothing in the world is softer or weaker than water, yet for attacking the hard and strong nothing can surpass it.",
                        primarySourceAuthor = "Laozi · Daodejing, Chapter 78 (c. 4th century BCE)",
                        globalContextNote = "Archaeological excavations at Guodian (1993) and Mawangdui (1973) unearthed silk and bamboo-slip manuscripts centuries older than received editions—showing early Daoism grew from living multi-author traditions.",
                        proScholarNote = "Wu Wei is fundamentally political as well as personal: Daodejing Chapter 60 compares ruling a great state to 'cooking a small fish'—poke and flip it constantly with anxious decrees, and you shred it to pieces.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Daoist Wu Wei means passive laziness—sitting on the couch doing absolutely nothing.",
                            "Wu Wei means zero-friction, non-coercive mastery—acting with such deep attunement to the situation's natural grain that effort disappears, like a skilled sailor reading wind and current."
                        ),
                        plainEnglishTakeaway = "The Daodejing champions Wu Wei (unforced alignment) and Ziran (spontaneous naturalness), showing how flexible responsiveness outlasts brittle coercion."
                    ),
                    StoryCard(
                        id = "phil_gp_c_dl_2",
                        chapterLabel = "CHAPTER II · ZHUANGZI'S PERSPECTIVISM & COOK DING",
                        heading = "Butterflies, Fish & The Blade That Never Dulls",
                        dateStamp = "Song State, Warring States · c. 369 – 286 BCE",
                        narrative = "With wicked humor and poetic brilliance, Zhuangzi dismantled rigid human arrogance through unforgettable parables. After dreaming he was a fluttering butterfly, he woke wondering whether he was Zhuangzi dreaming of a butterfly or a butterfly dreaming of Zhuangzi—questioning fixed identity and dogmatic certainty. In his Inner Chapters, Cook Ding butchers an ox in musical rhythm without sharpening his knife for nineteen years: instead of hacking straight through bone, his blade glides effortlessly into natural empty spaces between joints. True mastery is not forcing rules onto the world, but flowing with its hidden joints.",
                        primarySourceQuote = "Perception and understanding have come to a stop, and spirit moves where it wants. I go along with the natural makeup, strike in the big hollows, guide the knife through the big openings.",
                        primarySourceAuthor = "Zhuangzi · Chapter 3, 'The Secret of Caring for Life' (c. 300 BCE)",
                        globalContextNote = "Zhuangzi's 'knack stories'—Cook Ding, Wheelwright Bian, and the cicada catcher—anticipate psychologist Mihaly Csikszentmihalyi's modern cognitive science of 'flow' and Hubert Dreyfus's phenomenology of embodied expertise.",
                        proScholarNote = "In Chapter 2 ('Discussion on Making All Things Equal'), Zhuangzi anticipates epistemological perspectivism: because every 'this' depends on a 'that,' birds, eels, and humans disagree on beauty and comfort—inviting playful 'wandering at ease' (xiaoyao you) beyond partisan dogma.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Zhuangzi paired playful perspectivism with embodied 'flow' mastery—showing how Cook Ding's blade stays sharp by gliding through nature's natural openings."
                    ),
                    StoryCard(
                        id = "phil_gp_c_dl_3",
                        chapterLabel = "CHAPTER III · WANG BI & NEO-DAOIST XUANXUE",
                        heading = "The Philosophy of Nothingness (Wu) and Wheel Hubs",
                        dateStamp = "Wei Dynasty · Wang Bi (226 – 249 CE)",
                        narrative = "Following the Han Dynasty's collapse, a dazzling twenty-three-year-old prodigy named Wang Bi revolutionized Chinese metaphysics through Xuanxue ('Profound Learning' or Neo-Daoism). Commenting on the Daodejing and Book of Changes (Yijing), Wang Bi turned Chapter 11's imagery—thirty spokes meet at a hub, yet the empty space at the center makes the wheel turn—into a systematic ontology of Wu (non-being / indeterminate nothingness). Concrete finite things (you) are necessarily limited; only indeterminate Wu can ground infinite diversity without playing favorites. Wang Bi's vocabulary soon gave Chinese thinkers the conceptual bridge needed to translate Indian Buddhist Śūnyatā.",
                        primarySourceQuote = "All things in the world are born from being (you), and being is born from non-being (wu); to preserve the child, one must abide by the mother.",
                        primarySourceAuthor = "Wang Bi · Commentary on the Laozi, Chapters 40 & 52 (c. 245 CE)",
                        globalContextNote = "When Central Asian monk Kumārajīva translated Nāgārjuna's Sanskrit Śūnyatā into Chinese around 400 CE, Buddhist scholars initially paired it with Wang Bi's Xuanxue Wu before distinguishing Buddhist emptiness from Daoist generative source.",
                        proScholarNote = "Wang Bi famously argued that Confucius was actually a HIGHER Daoist sage than Laozi: while Laozi talked constantly about non-being, Confucius embodied Wu seamlessly inside ordinary human emotion and social life without needing to preach about it.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Wang Bi transformed Daoism into a rigorous metaphysics of Wu (indeterminate nothingness), laying the conceptual bridge that later received Indian Buddhism into China."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_dl_1",
                        prompt = "Order these milestones in Daoist philosophical history chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_dl_o1", "Early Guodian bamboo-slip versions of the Daodejing circulate", "c. 350 – 300 BCE"),
                            ChronologyEventItem("phil_gp_dl_o2", "Zhuangzi's Inner Chapters compose the Cook Ding and Butterfly parables", "c. 300 BCE"),
                            ChronologyEventItem("phil_gp_dl_o3", "Wang Bi writes his transformative Xuanxue commentary on the Laozi", "c. 245 CE"),
                            ChronologyEventItem("phil_gp_dl_o4", "Kumārajīva's team translates Madhyamaka into China, engaging Neo-Daoist Wu", "c. 401 – 413 CE")
                        ),
                        historianExplanation = "Daoism developed from Warring States aphorisms and parables into Wei-Jin systematic metaphysics that directly shaped Chinese Buddhism."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_dl_2",
                        prompt = "Match each Daoist philosophical term to its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_dl_m1", "Wu Wei", "Effortless, non-coercive action aligned with the natural grain of a situation"),
                            ConceptPair("phil_gp_dl_m2", "Ziran", "Spontaneous 'self-so-ness'—things flourishing organically without artificial forcing"),
                            ConceptPair("phil_gp_dl_m3", "Wang Bi's Wu", "Indeterminate generative nothingness that enables concrete beings (you) to exist and function")
                        ),
                        historianExplanation = "Distinguishing Wu Wei, Ziran, and Wu shows why Daoism was a nuanced philosophy of agency, nature, and ontology."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_dl_3",
                        prompt = "What philosophical lesson about skill and agency does Zhuangzi illustrate through Cook Ding's nineteen-year-old knife?",
                        excerpt = "\"Perception and understanding have come to a stop, and spirit moves where it wants. I go along with the natural makeup, strike in the big hollows, guide the knife through the big openings.\"",
                        options = listOf(
                            "Highest mastery moves beyond rigid step-by-step conscious rules into intuitive, embodied attunement to the world's natural structures—eliminating friction and burnout.",
                            "True sages should abandon all practical crafts and physical work in favor of purely abstract logic.",
                            "Strength and willpower are the only factors needed to cut cleanly through obstacles.",
                            "Skill is purely accidental luck that requires zero years of patient observation or practice."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Cook Ding explicitly explains he spent years studying every tendon and bone before reaching effortless mastery—proving Wu Wei is cultivated attunement, not lazy guesswork.",
                        distractorNudges = mapOf(
                            1 to "Zhuangzi deliberately chose humble artisans—a butcher, wheelwright, and ferryman—to show Dao lives right inside physical craft.",
                            2 to "Cook Ding explicitly mocks ordinary cooks who hack brutally through bone and replace their blades every month.",
                            3 to "Cook Ding notes he still slows down with deep focus whenever he encounters a knotted joint."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Trying Not to Try", "Edward Slingerland", "Modern synthesis of early Chinese Wu Wei with contemporary cognitive science."),
                    HistorianSource("Zhuangzi: Basic Writings", "Burton Watson (trans.)", "Classic, vivid translation of the Inner Chapters including Cook Ding and the Butterfly Dream.")
                )
            ),

            // ── LESSON 7 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m2_mohism_legalism",
                eraId = "phil_gp_mod2",
                orderInEra = 3,
                title = "Mohism & Legalism: Impartial Logic vs. Realist Statecraft",
                subtitle = "Mozi's Jian Ai, Anti-Aggression & Optics vs. Shang Yang & Han Feizi's Fa, Shu & Shi",
                region = "Confucianism & Legalism",
                dateLabel = "c. 470 – 221 BCE · Warring States Realism",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Should a society be built on impartial concern for strangers and reasoned logic—or on cold, impersonal laws that assume humans act out of self-interest?",
                overviewSummary = "Contrast China's two fiercest anti-Confucian challengers: Mozi's impartial utilitarianism, defensive engineering, and logical canons versus Shang Yang and Han Feizi's Legalist triad of Fa, Shu, and Shi.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_ml_1",
                        chapterLabel = "CHAPTER I · MOZI'S IMPARTIAL CARE & EARLY CHINESE LOGIC",
                        heading = "Artisan-Philosophers Invent Consequentialism and Optics",
                        dateStamp = "Warring States China · c. 470 – 300 BCE",
                        narrative = "Confucianism's first organized rival came not from aristocrats, but from disciplined craftspeople led by Mozi. Rejecting lavish funerals and graded family favoritism, Mohists preached Jian Ai (impartial care for every person's basic welfare), meritocratic promotion regardless of birth, and strict condemnation of aggressive war—even dispatching siege-defense engineers to protect bullied small states! To win arguments objectively, Mozi introduced 'Three Tests' (historical precedent, empirical observation, and public benefit). Later Mohist Canons went further, pioneering formal semantics, geometric definitions, and pinhole-camera optical physics—century-spanning analytical achievements.",
                        primarySourceQuote = "Partiality causes all the great calamities in the world; therefore replace partiality with impartial care, regarding another's state as one's own state.",
                        primarySourceAuthor = "Mozi · Chapter 16, 'Impartial Care' (c. 430 BCE)",
                        globalContextNote = "Mozi articulated state consequentialism two thousand years before Jeremy Bentham, while the Later Mohist Canons (Mojing) analyzed inverted camera-obscura images contemporaneously with Aristotle.",
                        proScholarNote = "Mencius attacked Mohist impartiality as 'having no father'—highlighting a permanent ethical tension between universal impartiality (treating strangers equally) and special relational obligations to family and community.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Mohism combined impartial welfare ethics, anti-aggression engineering, and pioneering Chinese logic and optical science."
                    ),
                    StoryCard(
                        id = "phil_gp_c_ml_2",
                        chapterLabel = "CHAPTER II · SHANG YANG & HAN FEIZI'S LEGALISM",
                        heading = "Fa, Shu & Shi: Engineering an Impersonal State",
                        dateStamp = "State of Qin & Han · Shang Yang (d. 338 BCE) & Han Feizi (d. 233 BCE)",
                        narrative = "As Warring States carnage escalated, realist statesmen called Legalists (Fajia) scoffed at both Confucian virtue and Mohist universal love. You cannot run an empire hoping rulers will be saints, argued Han Feizi—student of Xunzi and grand synthesizer of Legalism. A durable state needs three interlocking levers: Fa (clear, publicly posted laws enforced equally on nobles and peasants alike), Shu (administrative techniques auditing officials' results against their promises), and Shi (structural positional authority residing in the office, not personal charisma). Guided by Shang Yang's reforms and Han Feizi's essays, Qin unified China in 221 BCE.",
                        primarySourceQuote = "The law does not fawn on the noble; when the law is applied, the wise cannot reject it and the brave dare not defy it.",
                        primarySourceAuthor = "Han Feizi · Chapter 6, 'Having Regulations' (c. 240 BCE)",
                        globalContextNote = "Legalism's ruthless institutional realism parallels Kautilya's Arthaśāstra in Mauryan India and Niccolò Machiavelli's The Prince—yet went further in prioritizing codified public law (fa) over personal ruler whim.",
                        proScholarNote = "Han Feizi's 'Two Handles'—predictable rewards and severe punishments—explicitly drew on a startlingly Daoist twist: the ideal Legalist sovereign sits still in 'wu wei' invisibility, letting impersonal laws and performance audits do the work.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Legalism was simply rule by arbitrary royal tyranny with zero consistent standards.",
                            "While harshly authoritarian and hostile to dissent, Legalists insisted laws (fa) be clear, publicized, and applied uniformly even to aristocrats—opposing personal favoritism so administrative institutions could scale."
                        ),
                        plainEnglishTakeaway = "Han Feizi unified Legalism around public law (Fa), bureaucratic oversight (Shu), and institutional authority (Shi)—forging China's first unified empire."
                    ),
                    StoryCard(
                        id = "phil_gp_c_ml_3",
                        chapterLabel = "CHAPTER III · THE QIN COLLAPSE & THE IMPERIAL SYNTHESIS",
                        heading = "Confucian on the Outside, Legalist on the Inside",
                        dateStamp = "Qin (221 – 206 BCE) to Han Dynasty (202 BCE – 220 CE)",
                        narrative = "Legalism conquered China in a decade—and collapsed in fifteen years. Qin's harsh penal codes, forced conscription, and book burnings provoked massive rebellion right after the First Emperor's death, proving raw coercion breeds brittle compliance. When the Han Dynasty rebuilt imperial stability, Emperor Wu publicly elevated Confucianism as state ideology—yet quietly retained Qin's Legalist taxation, bureaucratic surveillance, and penal codes underneath. Historians call this enduring hybrid 'Confucian on the outside, Legalist on the inside'—an institutional balance between moral legitimacy and enforceable state capacity still debated globally.",
                        primarySourceQuote = "One can conquer the empire on horseback, yet can one truly govern it from horseback?",
                        primarySourceAuthor = "Lu Jia · addressing Han Emperor Gaozu (c. 196 BCE, Shiji)",
                        globalContextNote = "Han China's blend of ethical civic ideology with standardized bureaucratic law closely parallels how Roman Stoic civic virtue coexisted with pragmatic Roman administrative law.",
                        proScholarNote = "Modern comparative political theorists note that Legalism represents 'rule BY law' (law as an instrument of state power) rather than constitutional 'rule OF law' (where independent courts bind the sovereign too)—explaining both Qin's speed and its fragility.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Qin's rapid rise and collapse taught imperial China to pair Confucian moral legitimacy on the surface with Legalist administrative machinery underneath."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_ml_1",
                        prompt = "Order these milestones in Mohist and Legalist history chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_ml_o1", "Mozi launches impartial care (jian ai) and anti-aggression engineering", "c. 430 BCE"),
                            ChronologyEventItem("phil_gp_ml_o2", "Shang Yang implements Legalist agricultural and penal reforms in Qin", "c. 359 – 338 BCE"),
                            ChronologyEventItem("phil_gp_ml_o3", "Han Feizi synthesizes Fa, Shu, and Shi in his Legalist essays", "c. 240 BCE"),
                            ChronologyEventItem("phil_gp_ml_o4", "Qin unifies China via Legalism before Han blends Confucian ideology with Legalist administration", "221 – 140 BCE")
                        ),
                        historianExplanation = "Warring States competition tested impartial idealism against institutional realism, ultimately producing the enduring Confucian–Legalist imperial synthesis."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_ml_2",
                        prompt = "Match each Legalist or Mohist concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_ml_m1", "Fa (Public Law)", "Clear, published rules with predictable rewards and punishments applied uniformly across ranks"),
                            ConceptPair("phil_gp_ml_m2", "Shu (Statecraft Method)", "Administrative techniques for checking whether officials' actual results match their stated mandates"),
                            ConceptPair("phil_gp_ml_m3", "Shi (Positional Power)", "Structural authority rooted in the political office and system rather than personal moral charisma")
                        ),
                        historianExplanation = "Han Feizi fused Fa, Shu, and Shi into one of antiquity's most systematic theories of impersonal state capacity."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_ml_3",
                        prompt = "What political principle does Han Feizi champion in his declaration that 'the law does not fawn on the noble'?",
                        excerpt = "\"The law does not fawn on the noble; when the law is applied, the wise cannot reject it and the brave dare not defy it.\"",
                        options = listOf(
                            "Impersonal, publicly codified statutes must override aristocratic privilege and personal favoritism so state administration runs reliably without depending on saintly rulers.",
                            "Independent citizen juries should possess constitutional authority to impeach the emperor whenever laws feel too harsh.",
                            "Written laws should be abolished so local elders can settle disputes informally through Confucian ritual.",
                            "Only philosophical sages should be subject to legal penalties while commoners remain exempt."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Han Feizi attacked hereditary noble exemptions as the root of state weakness—advocating uniform rule BY law to centralize reliable governance, though not constitutional limits on the sovereign.",
                        distractorNudges = mapOf(
                            1 to "Han Feizi's Legalism centralized authority in the sovereign's institutional office ('rule BY law'), not democratic judicial checks.",
                            2 to "That is the classical Confucian preference for informal ritual (li) over penal codes—the exact view Han Feizi rejected.",
                            3 to "Legalism insisted on uniform application across both nobles and commoners, never exempting commoners."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Han Feizi: Basic Writings", "Burton Watson (trans.)", "Standard translation of Legalism's sharpest political essays."),
                    HistorianSource("The Mozi: A Complete Translation", "Ian Johnston (trans.)", "Complete English translation including the ethical essays and Later Mohist logical Canons.")
                )
            ),

            // ── LESSON 8 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m2_chan_zen_kyoto",
                eraId = "phil_gp_mod2",
                orderInEra = 4,
                title = "Chan/Zen Buddhism & The Kyoto School: Being-Time & Nothingness",
                subtitle = "Huineng's Platform Sutra, Kōans, Dōgen's Shōbōgenzō (Uji) & Nishida Kitarō's Basho",
                region = "Zen & Kyoto School",
                dateLabel = "c. 675 CE – Present · Tang China to Modern Kyoto",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Are you an unchanging spectator standing inside the stream of time—or are you, as Dōgen insisted, time itself unfolding right now?",
                overviewSummary = "Trace the fusion of Indian Mahāyāna and Chinese Daoism into Chan/Zen Buddhism—from Huineng's sudden awakening and kōan practice to Dōgen's Being-Time (Uji) and Nishida Kitarō's Kyoto School.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_zk_1",
                        chapterLabel = "CHAPTER I · HUINENG'S PLATFORM SUTRA & KŌAN PRACTICE",
                        heading = "Dusting the Mirror vs. Shattering the Mirror",
                        dateStamp = "Tang & Song China · c. 675 – 1200 CE",
                        narrative = "When Indian Mahāyāna Buddhism met Chinese Daoist naturalness, it sparked Chan (later Japanese Zen, 'meditation'). In the Platform Sutra, head monk Shenxiu wrote a poem urging gradual purification: 'constantly wipe the bright mirror clean so no dust alights.' Illiterate kitchen worker Huineng replied with a thunderbolt of Madhyamaka insight: 'Originally there is not a single thing—where could any dust alight?' Rather than hoarding textbook definitions, Song-dynasty Chan masters forged Kōans—concise paradoxical encounters like 'Does a dog have Buddha-nature? Mu (No)!'—designed to exhaust conceptual grasping until direct presence breaks through.",
                        primarySourceQuote = "Bodhi originally has no tree; the bright mirror also has no stand. Fundamentally not a single thing exists; where could dust alight?",
                        primarySourceAuthor = "Huineng · The Platform Sutra of the Sixth Patriarch (c. 700 CE)",
                        globalContextNote = "Chan's radical insistence that awakening occurs amid everyday chopping wood and carrying water reshaped East Asian ink painting, tea ceremony, architecture, and haiku poetry.",
                        proScholarNote = "Far from being anti-intellectual, Song Chan masters were steeped in Huayan interdependence and Madhyamaka logic—using kōans (collected in the Gateless Barrier and Blue Cliff Record) as disciplined philosophical shock therapy against reifying 'emptiness' into another idol.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Zen Kōans are nonsensical riddles meant to celebrate irrationality and shut down critical thinking.",
                            "Kōans are rigorous dialectical tools targeting a very specific logical trap—clinging to dualistic either/or labels—and traditionally require intense inquiry and commentary before a master."
                        ),
                        plainEnglishTakeaway = "Chan/Zen fused Buddhist emptiness with everyday naturalness, using sudden awakening and kōans to break through rigid conceptual dualisms."
                    ),
                    StoryCard(
                        id = "phil_gp_c_zk_2",
                        chapterLabel = "CHAPTER II · EIHEI DŌGEN'S SHŌBŌGENZŌ & BEING-TIME (UJI)",
                        heading = "You Are Not Inside Time; Every Being IS Time",
                        dateStamp = "Kyoto & Eihei-ji, Japan · 1200 – 1253 CE",
                        narrative = "Returning from Song China in 1227, Japanese Sōtō Zen founder Eihei Dōgen composed his monumental Shōbōgenzō ('Treasury of the True Dharma Eye')—one of world philosophy's most original phenomenological works. Rejecting the common picture of time as an empty conveyor belt carrying solid objects past us, Dōgen coined Uji ('Being-Time'): a pine tree is time, a bamboo stalk is time, your breathing right now is time! Equally revolutionary was his non-dualism of practice and realization (shushō-ittō): seated meditation (zazen) is not a stressful ladder toward some future trophy, but awakened reality already expressing itself.",
                        primarySourceQuote = "For the time being stand on top of the highest peak; for the time being proceed along the bottom of the deepest ocean. Do not think that time merely flies away; being-time is the whole world.",
                        primarySourceAuthor = "Eihei Dōgen · Shōbōgenzō, Fascicle 'Uji' (1240 CE)",
                        globalContextNote = "Dōgen's 1240 analysis of lived temporality and the dissolution of subject-object dualism strikingly anticipates Martin Heidegger's Being and Time (1927) by nearly seven centuries.",
                        proScholarNote = "In his Genjōkōan fascicle ('Actualizing the Fundamental Point'), Dōgen writes: 'To study the self is to forget the self; to forget the self is to be actualized by myriad things'—reframing liberation as open ecological intimacy rather than egoic triumph.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Dōgen dissolved the split between things and time (Uji) and between practice and awakening—revealing full reality inside every ordinary moment."
                    ),
                    StoryCard(
                        id = "phil_gp_c_zk_3",
                        chapterLabel = "CHAPTER III · NISHIDA KITARŌ & THE KYOTO SCHOOL",
                        heading = "Basho: The Logic of Place and Absolute Nothingness",
                        dateStamp = "Kyoto University, Japan · 1911 – 1945",
                        narrative = "In 1911, Kyoto University professor Nishida Kitarō published An Inquiry into the Good—inaugurating Japan's Kyoto School, the twentieth century's premier bridge between Asian and Western philosophy. Starting from 'pure experience' prior to the split between knower and known (echoing William James and Zen meditation), Nishida later invented the Logic of Place (Basho). Whereas Aristotle's logic defines things as subjects possessing predicates, Nishida asked: what is the open experiential 'field' or 'place' within which subject and object appear at all? That ultimate unobjectifiable clearing he called Absolute Nothingness (zettai mu)—not empty zero, but the boundless openness enabling all encounter.",
                        primarySourceQuote = "It is not that experience exists because there is an individual, but that an individual exists because there is experience.",
                        primarySourceAuthor = "Nishida Kitarō · An Inquiry into the Good (Zen no Kenkyū, 1911)",
                        globalContextNote = "Kyoto School thinkers—including Nishida, Tanabe Hajime, and Nishitani Keiji—engaged directly with Husserl, Heidegger, and Nietzsche, founding modern comparative philosophy as a genuinely two-way global conversation.",
                        proScholarNote = "Historians also examine the Kyoto School's sobering wartime political entanglements during 1930s–40s Imperial Japan—an instructive reminder that even profound philosophies of non-dualism require sharp ethical and political vigilance.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Nishida Kitarō's Kyoto School translated Zen's non-dual insight into modern analytic and phenomenological rigor through pure experience and the Logic of Place (Basho)."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_zk_1",
                        prompt = "Order these milestones in Chan, Zen, and Kyoto School philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_zk_o1", "Huineng's Platform Sutra anchors Southern Chan sudden awakening", "c. 700 CE"),
                            ChronologyEventItem("phil_gp_zk_o2", "Song masters compile classic kōan collections like the Blue Cliff Record", "c. 1125 – 1228 CE"),
                            ChronologyEventItem("phil_gp_zk_o3", "Eihei Dōgen writes the Uji (Being-Time) fascicle of Shōbōgenzō", "1240 CE"),
                            ChronologyEventItem("phil_gp_zk_o4", "Nishida Kitarō publishes An Inquiry into the Good and develops Basho", "1911 – 1926")
                        ),
                        historianExplanation = "Across twelve centuries, Chan/Zen traveled from Tang China to medieval Japan and into modern Kyoto's global dialogue with Western phenomenology."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_zk_2",
                        prompt = "Match each Zen or Kyoto School concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_zk_m1", "Kōan", "Paradoxical contemplative encounter designed to shatter clinging to rigid dualistic concepts"),
                            ConceptPair("phil_gp_zk_m2", "Uji (Being-Time)", "Dōgen's thesis that beings do not sit inside an empty container of time—each phenomenon IS time itself"),
                            ConceptPair("phil_gp_zk_m3", "Basho (Absolute Nothingness)", "Nishida Kitarō's Logic of Place: the unobjectifiable experiential field within which subject and object arise")
                        ),
                        historianExplanation = "Kōan, Uji, and Basho represent three distinct historical peaks of non-dual East Asian philosophy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_zk_3",
                        prompt = "How does Nishida Kitarō invert standard Cartesian assumptions in An Inquiry into the Good?",
                        excerpt = "\"It is not that experience exists because there is an individual, but that an individual exists because there is experience.\"",
                        options = listOf(
                            "Instead of starting with an isolated ego-subject that later collects mental experiences, Nishida starts with undivided 'pure experience' out of which the concepts of 'self' and 'world' differentiate.",
                            "Human experience is an evolutionary illusion that cannot occur until an individual finishes formal university logic.",
                            "Individuals are completely non-existent illusions and personal ethics should be discarded.",
                            "Experience happens purely inside mechanical brains with no subjective or phenomenological dimension."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Nishida's 'pure experience' (bridging Zen mindfulness with William James's radical empiricism) treats vivid lived awareness as primary, deriving the ego-versus-object split only through later reflection.",
                        distractorNudges = mapOf(
                            1 to "Nishida treats pure experience as immediate and pre-reflective—prior to abstract logical reflection.",
                            2 to "Nishida explicitly titled his book An Inquiry into the Good to ground real ethical responsibility and interpersonal encounter.",
                            3 to "Nishida was critiquing reductive physicalism by restoring first-person lived experience to philosophy's center."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Treasury of the True Dharma Eye (Shōbōgenzō)", "Eihei Dōgen (Kazuaki Tanahashi, ed.)", "Complete translation of Dōgen's philosophical fascicles including Uji and Genjōkōan."),
                    HistorianSource("An Inquiry into the Good & The Kyoto School", "Nishida Kitarō & Bret W. Davis (ed.)", "Primary text and definitive scholarly anthology of modern Japanese philosophy.")
                )
            )
        )
    )
}

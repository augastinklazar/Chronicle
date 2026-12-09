package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object EthicsMoralModules3And4 {

    val module3 = HistoricalEra(
        id = "phil_eth_mod3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Global Moral Traditions",
        subtitle = "Dharma, Karuṇā, Ren & Ubuntu Across Civilizations",
        dateRange = "c. 500 BCE – Present",
        bannerResId = null,
        artifactName = "Bhagavad Gītā, Bodhicaryāvatāra, Analects & Ubuntu",
        artifactOrigin = "Kurukshetra, Nalanda, Qufu, Rome & Southern Africa · c. 500 BCE – Present",
        artifactDescription = "Four great world ethical civilizations—Indian Dharma and Karuṇā, Jain Ahiṃsā, Chinese Ren and Jian Ai, Southern African Ubuntu, and Stoic Cosmopolitanism.",
        lessons = listOf(
            // ── LESSON 9 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m3_dharma_gita",
                eraId = "phil_eth_mod3",
                orderInEra = 1,
                title = "Dharma, Niṣkāma Karma & The Bhagavad Gītā",
                subtitle = "Svadharma vs. sādhāraṇa dharma, desireless action, lokasaṃgraha & Amartya Sen's nīti vs. nyāya debate",
                region = "Global Moral Traditions",
                dateLabel = "c. 200 BCE – 2009 · Bhagavad Gītā to Amartya Sen",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When your role duty demands a terrible cost, should you act without clinging to outcomes—or refuse any duty that produces human catastrophe?",
                overviewSummary = "Analyze the Bhagavad Gītā's ethical architecture: svadharma versus universal sādhāraṇa dharma, niṣkāma karma (desireless action), lokasaṃgraha (world-maintenance), and Amartya Sen's celebrated Arjuna-versus-Krishna justice debate.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_gita_1",
                        chapterLabel = "CHAPTER I · SVADHARMA & SĀDHĀRAṆA DHARMA",
                        heading = "Role Duty Collides with Universal Moral Law",
                        dateStamp = "Bhagavad Gītā · c. 200 BCE",
                        narrative = "On the battlefield of Kurukshetra, the warrior Arjuna drops his bow in moral anguish: fighting means killing teachers and kinsmen he loves. Classical Indian ethics distinguishes two tiers of dharma. Svadharma names contextual role duties tied to your vocation and stage of life, whereas sādhāraṇa dharma names universal duties binding every human being—truthfulness, non-harm (ahiṃsā), compassion, and restraint. Arjuna's paralysis exposes a timeless ethical tragedy: what happens when social role obligations collide violently with universal moral bonds?",
                        primarySourceQuote = "You have a right to action alone, never to its fruits; let not the fruit of action be your motive, nor let your attachment be to inaction.",
                        primarySourceAuthor = "Bhagavad Gītā 2.47 (c. 200 BCE)",
                        globalContextNote = "Arjuna's dilemma echoes Sophocles' Antigone in Greece—where civic decree collides with family duty—and modern whistleblowers caught between institutional loyalty and public conscience.",
                        proScholarNote = "Scholars like Bimal Krishna Matilal (Ethics and Epics) note that the Mahābhārata treats dharma as sūkṣma (subtle and elusive): the epic never pretends duty conflicts have painless answers, unlike simplistic rulebooks.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Niṣkāma karma teaches passive fatalism—telling people not to care whether their actions succeed or help anyone.",
                            "Niṣkāma karma rejects selfish ego-clinging to personal reward while demanding disciplined, focused action aimed at lokasaṃgraha—the welfare and stability of the world."
                        ),
                        plainEnglishTakeaway = "The Gītā confronts the clash between role duty (svadharma) and universal duty (sādhāraṇa dharma) by urging principled action untainted by selfish craving."
                    ),
                    StoryCard(
                        id = "phil_eth_c_gita_2",
                        chapterLabel = "CHAPTER II · NIṢKĀMA KARMA & LOKASAṂGRAHA",
                        heading = "Acting Without Ego for the Welfare of the World",
                        dateStamp = "Gītā 2.47 & 3.20 · Desireless Action & World-Holding",
                        narrative = "Krishna's famous ethic of niṣkāma karma—action without selfish craving for personal reward—offers a sharp alternative to both withdrawal and greed. Renouncing action altogether is impossible while alive; the true discipline is acting wholeheartedly while releasing anxious ego-attachment to praise, profit, or victory. Crucially, the Gītā pairs this inner detachment with an outward civic goal: lokasaṃgraha, literally 'holding the world together.' Leaders and citizens act so social trust, justice, and mutual welfare hold firm rather than unraveling.",
                        primarySourceQuote = "By action alone indeed did Janaka and others attain perfection; simply having regard for the welfare of the world (lokasaṃgraha), you too should act.",
                        primarySourceAuthor = "Bhagavad Gītā 3.20 (c. 200 BCE)",
                        globalContextNote = "Commentators often compare niṣkāma karma to Kant's Categorical Imperative—acting from duty rather than selfish inclination—though the Gītā links duty to spiritual equanimity and public harmony (lokasaṃgraha).",
                        proScholarNote = "Mahatma Gandhi (Anasakti Yoga) and Bal Gangadhar Tilak (Gītā Rahasya) both mobilized lokasaṃgraha as a civic ethic of selfless public service, though Gandhi read Kurukshetra allegorically to harmonize the Gītā with strict non-violence.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Niṣkāma karma unites inner steadiness (releasing selfish reward-chasing) with outer responsibility (lokasaṃgraha—sustaining the common good)."
                    ),
                    StoryCard(
                        id = "phil_eth_c_gita_3",
                        chapterLabel = "CHAPTER III · AMARTYA SEN'S NĪTI VS. NYĀYA DEBATE",
                        heading = "Did Arjuna Actually Win the Moral Argument?",
                        dateStamp = "Amartya Sen · The Idea of Justice (2009)",
                        narrative = "Most traditional readers assume Krishna decisively defeats Arjuna's hesitation. In The Idea of Justice (2009), Nobel laureate Amartya Sen provocatively reopens the debate using two Sanskrit legal concepts: nīti (pure institutional propriety and strict duty rules) versus nyāya (realized human lives and actual consequences in the world). Krishna champions transcendent nīti—do your duty regardless of carnage. Arjuna insists on consequence-sensitive nyāya—pointing out that victory over a graveyard of kinsmen ruins the very lives duty exists to protect.",
                        globalContextNote = "Sen uses the Kurukshetra dialogue to critique purely ideal institutional theories like John Rawls's, arguing global justice must evaluate realized human freedoms and prevent concrete atrocities.",
                        proScholarNote = "Sen notes that the Mahābhārata's own ending—showing widows weeping over Kurukshetra's ash and the victors haunted by grief—silently vindicates Arjuna's consequence-sensitive nyāya alongside Krishna's austere nīti.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Amartya Sen reads Krishna vs. Arjuna as the classic tension between pure rule-duty (nīti) and consequence-sensitive human justice (nyāya)."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_gita_1",
                        prompt = "Order these milestones in Indian Dharma ethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_gita_o1", "Bhagavad Gītā articulates svadharma, niṣkāma karma, and lokasaṃgraha", "c. 200 BCE"),
                            ChronologyEventItem("phil_eth_gita_o2", "Tilak's Gītā Rahasya and Gandhi's Anasakti Yoga reinterpret lokasaṃgraha for civic freedom", "1915 – 1929"),
                            ChronologyEventItem("phil_eth_gita_o3", "Amartya Sen reframes the Arjuna–Krishna clash as nīti versus nyāya in The Idea of Justice", "2009")
                        ),
                        historianExplanation = "The classical Gītā sparked two millennia of living moral debate—from twentieth-century civic reinterpretations by Tilak and Gandhi to Amartya Sen's global justice theory."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_gita_2",
                        prompt = "Match each Sanskrit ethical concept with its precise philosophical role.",
                        pairs = listOf(
                            ConceptPair("phil_eth_gita_m1", "Niṣkāma Karma", "Performing disciplined duty without selfish ego-attachment to personal reward"),
                            ConceptPair("phil_eth_gita_m2", "Lokasaṃgraha", "Acting to uphold social cohesion and the shared welfare of the world"),
                            ConceptPair("phil_eth_gita_m3", "Nīti vs. Nyāya", "Strict procedural/role correctness versus realized human consequences and lived justice")
                        ),
                        historianExplanation = "Together these three concepts capture the Gītā's distinctive synthesis of inner motive, public solidarity, and the enduring debate between duty and outcome."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_gita_3",
                        prompt = "In Amartya Sen's reading of the Bhagavad Gītā, why does Arjuna's hesitation remain philosophically powerful rather than mere cowardice?",
                        excerpt = "Arjuna refuses to ignore the devastated human lives that strict adherence to warrior svadharma will leave behind on Kurukshetra.",
                        options = listOf(
                            "Arjuna defends consequence-sensitive nyāya—insisting moral agents must weigh the actual human lives destroyed, not merely abstract role duty (nīti).",
                            "Arjuna argues that moral agents should abandon all public action permanently and retreat into pure hedonistic leisure.",
                            "Arjuna denies that family relationships or compassion have any place inside rational ethical deliberation.",
                            "Arjuna claims that whoever commands the largest army automatically defines what counts as dharma."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Sen highlights Arjuna as an early champion of nyāya—realization-focused justice—warning that blind devotion to duty (nīti) disconnected from human devastation can produce moral catastrophe.",
                        distractorNudges = mapOf(
                            1 to "Arjuna's anguish comes from deep moral responsibility toward living kinsmen and society—not a desire for hedonistic escape.",
                            2 to "On the contrary, Arjuna explicitly brings relational bonds and human suffering into the center of ethical reasoning.",
                            3 to "That describes Thrasymachean might-makes-right, the exact opposite of Arjuna's conscience-driven refusal to fight."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Bhagavad Gītā", "Trans. W. J. Johnson / Laurie Patton", "Primary Sanskrit ethical dialogue on svadharma, niṣkāma karma, and lokasaṃgraha."),
                    HistorianSource("The Idea of Justice", "Amartya Sen (2009)", "Reframes the Arjuna–Krishna dialogue through nīti (institutional duty) vs. nyāya (realized justice)."),
                    HistorianSource("Ethics and Epics", "Bimal Krishna Matilal (2002)", "Philosophical analysis of moral dilemmas and subtle dharma across the Mahābhārata.")
                )
            ),

            // ── LESSON 10 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m3_buddhist_jain_ethics",
                eraId = "phil_eth_mod3",
                orderInEra = 2,
                title = "Buddhist Karuṇā, Jain Ahiṃsā & The Moral Circle",
                subtitle = "Sīla, mettā, Śāntideva's ownerless-suffering proof & Jain radical non-violence across all life",
                region = "Global Moral Traditions",
                dateLabel = "c. 500 BCE – c. 700 CE · Mahāvīra, Buddha & Śāntideva",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If there is no permanent isolated ego owning pain, does suffering matter equally no matter whose body feels it?",
                overviewSummary = "Explore South Asia's twin ethics of universal compassion: Buddhist sīla, mettā, and Śāntideva's radical argument against egoism alongside Jain ahiṃsā extending moral standing to every sentient being.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_bj_1",
                        chapterLabel = "CHAPTER I · SĪLA, METTĀ & KARUṆĀ",
                        heading = "Ethics as Training the Mind Against Harm",
                        dateStamp = "Early Buddhist Nikāyas · c. 500 – 300 BCE",
                        narrative = "In Buddhist ethics, morality (sīla) is not a list of arbitrary cosmic taboos—it is practical mental and behavioral hygiene aimed at uprooting greed, hatred, and delusion (the three roots of suffering, dukkha). Alongside the five ethical precepts (abstaining from killing, stealing, sexual misconduct, false speech, and intoxicants), practitioners actively cultivate four boundless dispositions (brahmavihāras), anchored by mettā (loving-kindness) and karuṇā (active compassion). Intention (cetanā) sits at the core: wholesome motives purify action and reshape character from within.",
                        primarySourceQuote = "Just as a mother would guard with her life her own child, her only child, so toward all beings let one cultivate a boundless heart.",
                        primarySourceAuthor = "Karaṇīya Mettā Sutta · Sutta Nipāta 1.8 (Pāli Canon)",
                        globalContextNote = "Contemporary philosophers like Jay Garfield and Damien Keown compare Buddhist ethics both to Aristotelian virtue cultivation (training compassionate character) and to consequentialist suffering-reduction.",
                        proScholarNote = "The Pāli canon defines karma ethically through volition: 'It is intention (cetanā), monks, that I call karma' (Aṅguttara Nikāya 6.63)—sharply contrasting with purely physical-outcome models of moral taint.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Buddhist ethics trains intention, restraint (sīla), loving-kindness (mettā), and compassion (karuṇā) to dissolve suffering at its psychological roots."
                    ),
                    StoryCard(
                        id = "phil_eth_c_bj_2",
                        chapterLabel = "CHAPTER II · ŚĀNTIDEVA'S OWNERLESS SUFFERING",
                        heading = "Why Suffering Must Be Prevented Whoever Feels It",
                        dateStamp = "Śāntideva · Bodhicaryāvatāra, Nalanda (c. 700 CE)",
                        narrative = "Around 700 CE at Nalanda University, the Mahāyāna philosopher-monk Śāntideva delivered one of the sharpest arguments against egoism in world philosophy. Why do you frantically pull your hand off a stove while ignoring a stranger's agony? Because you assume a rigid permanent 'self' owns your pain. Yet Buddhism's no-self (anātman) doctrine shows you are a changing stream of moments—just as your future self differs from your present self. Therefore suffering has no ultimate 'owner'; pain is simply bad and ought to be prevented regardless of whose body experiences it.",
                        primarySourceQuote = "Without exception, no sufferings belong to anyone. They must be warded off simply because they are suffering. Why is any limitation put on this?",
                        primarySourceAuthor = "Śāntideva · Bodhicaryāvatāra VIII.102 (c. 700 CE)",
                        globalContextNote = "Twelve centuries later, Oxford philosopher Derek Parfit independently echoed Śāntideva in Reasons and Persons (1984), arguing that a reductionist view of personal identity weakens egoism and widens compassion.",
                        proScholarNote = "Scholars (Charles Goodman, Jay Garfield) debate whether Śāntideva is an impartial Mahāyāna consequentialist or a Bodhisattva virtue ethicist; his 'equalizing and exchanging self and other' meditation turns abstract impartiality into lived empathy.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Buddhist non-attachment means becoming cold, indifferent, and emotionally detached from other people's suffering.",
                            "Buddhist ethics detaches from egoistic clinging precisely to unlock fearless, boundless compassion (karuṇā)—treating others' pain as urgently as one's own."
                        ),
                        plainEnglishTakeaway = "Śāntideva turns Buddhist no-self into an anti-egoist proof: if suffering has no permanent owner, relieving pain matters equally everywhere."
                    ),
                    StoryCard(
                        id = "phil_eth_c_bj_3",
                        chapterLabel = "CHAPTER III · JAIN AHIṂSĀ & RADICAL NON-VIOLENCE",
                        heading = "Extending Moral Standing to Every Living Being",
                        dateStamp = "Ācārāṅga Sūtra · Mahāvīra (c. 500 BCE)",
                        narrative = "While most ancient traditions restricted full moral standing to citizens—or at best humans—Jain philosophy declared ahiṃsā paramo dharmaḥ: non-violence is the supreme moral law. Teaching that every living organism (jīva), from mammals to insects and microscopic life, recoils from pain and cherishes existence, Jain ethics demands non-harm across three dimensions: thought (manas), speech (vacana), and bodily action (kāya). Because even breathing or farming causes unintended micro-harm, Jainism pairs radical non-violence with aparigraha (non-possessiveness) to shrink one's ecological footprint.",
                        primarySourceQuote = "All breathing, existing, living, sentient creatures should not be slain, nor treated with violence, nor abused, nor tormented, nor driven away.",
                        primarySourceAuthor = "Ācārāṅga Sūtra 1.4.1 · Jain Canonical Text",
                        globalContextNote = "Jain ahiṃsā directly shaped Mahatma Gandhi's Satyagraha, Martin Luther King Jr.'s civil-rights non-violence, and today's animal-rights and deep-ecology movements worldwide.",
                        proScholarNote = "Jainism structurally links ethics to epistemology: Anekāntavāda (many-sidedness) functions as intellectual ahiṃsā—forbidding dogmatic fanaticism that erases another person's perspective before physical violence even begins.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        plainEnglishTakeaway = "Jain ahiṃsā pioneered universal ecological and animal ethics two millennia before modern bioethics—demanding non-harm in thought, speech, and deed."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_bj_1",
                        prompt = "Order these milestones in South Asian compassion and non-violence ethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_bj_o1", "Mahāvīra and the Buddha teach radical ahiṃsā, sīla, and boundless mettā", "c. 500 BCE"),
                            ChronologyEventItem("phil_eth_bj_o2", "Śāntideva composes the Bodhicaryāvatāra at Nalanda arguing suffering is ownerless", "c. 700 CE"),
                            ChronologyEventItem("phil_eth_bj_o3", "Derek Parfit independently parallels Śāntideva's reductionist self-and-altruism insight", "1984")
                        ),
                        historianExplanation = "Early Jain and Buddhist compassion traditions culminated philosophically in Śāntideva's Nalanda treatise—anticipating twentieth-century analytic arguments about personal identity and altruism."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_bj_2",
                        prompt = "Match each Buddhist or Jain ethical concept to its exact definition.",
                        pairs = listOf(
                            ConceptPair("phil_eth_bj_m1", "Karuṇā", "Active compassion—the resolve to alleviate the suffering of all sentient beings"),
                            ConceptPair("phil_eth_bj_m2", "Ahiṃsā", "Jain supreme principle of non-violence across thought, word, and deed toward all living jīvas"),
                            ConceptPair("phil_eth_bj_m3", "Sīla", "Ethical restraint and mental discipline uprooting greed, hatred, and delusion")
                        ),
                        historianExplanation = "Sīla, karuṇā, and ahiṃsā form an interlocking ethical architecture uniting inner purity of intention with outward protection of all sentient life."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_bj_3",
                        prompt = "What is the central logical step in Śāntideva's Bodhicaryāvatāra VIII.102 argument against selfish egoism?",
                        excerpt = "\"Without exception, no sufferings belong to anyone. They must be warded off simply because they are suffering.\"",
                        options = listOf(
                            "Because there is no permanent isolated self that 'owns' pain, the bare badness of suffering gives equal reason to prevent anyone's pain, not merely your own.",
                            "Because physical pain is an unreal illusion, nobody ever needs medical care or material relief.",
                            "Because only enlightened monks truly experience suffering, ordinary citizens have no moral claims.",
                            "Because future selves are strangers, you have no reason to plan for your own health tomorrow."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Śāntideva moves from Buddhist no-self (anātman) to radical impartiality: if you protect your own future body despite changing over time, you have no principled barrier against protecting others from identical pain.",
                        distractorNudges = mapOf(
                            1 to "Śāntideva explicitly insists suffering 'must be warded off'—he affirms pain's real urgency rather than calling it unreal.",
                            2 to "Mahāyāna Bodhisattva ethics is radically inclusive, prioritizing every sentient being without hierarchy.",
                            3 to "Śāntideva uses the continuity with your future self to expand concern outward to others, not to collapse prudence into apathy."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("A Guide to the Bodhisattva Way of Life (Bodhicaryāvatāra)", "Śāntideva (c. 700 CE, trans. Wallace & Wallace)", "Classic Nalanda argument grounding impartial compassion in no-self."),
                    HistorianSource("Consequences of Compassion", "Charles Goodman (2009)", "Comparative study of Buddhist ethics, Śāntideva, and modern moral philosophy."),
                    HistorianSource("The Jaina Path of Purification", "Padmanabh S. Jaini (1979)", "Authoritative account of Jain ahiṃsā, aparigraha, and universal respect for life.")
                )
            ),

            // ── LESSON 11 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m3_confucian_daoist_ethics",
                eraId = "phil_eth_mod3",
                orderInEra = 3,
                title = "Confucian Ren & Li, Mohist Impartial Care & Daoist Wu Wei",
                subtitle = "Mencius vs. Xunzi on human nature, Mozi's jian ai challenge & Daoist critiques of rigid moralizing",
                region = "Global Moral Traditions",
                dateLabel = "c. 500 – 250 BCE · Warring States China",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Should moral care begin warmly at home with your own family—or must true ethics love a stranger's parent just as impartially as your own?",
                overviewSummary = "Enter Warring States China's legendary ethical arena: Confucius's ren and li, Mencius versus Xunzi on whether humans are born good, Mozi's impartial universal care (jian ai), and Daoist critiques of forced virtue.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_cd_1",
                        chapterLabel = "CHAPTER I · CONFUCIAN REN & LI",
                        heading = "Humaneness Sculpted Through Everyday Ritual",
                        dateStamp = "Confucius (Kongzi) · Analects (c. 500 BCE)",
                        narrative = "Amid the political collapse of Zhou China, Confucius (551–479 BCE) asked how a fractured society could restore trust without brutal police states. His answer paired two inseparable ideals: ren (benevolent humaneness, empathy, and reciprocity) and li (ritual propriety—from funeral rites to everyday manners and tone of voice). Far from empty etiquette, li is the social choreography through which ren becomes visible and habitual. And unlike impersonal Western individualism, Confucian ethics treats us as relational beings whose moral growth begins in filial care (xiao) and radiates outward.",
                        primarySourceQuote = "Do not impose upon others what you yourself do not desire.",
                        primarySourceAuthor = "Confucius · Analects 15.24 (c. 500 BCE)",
                        globalContextNote = "Confucius's Silver Rule (shu, sympathetic reciprocity) predates and parallels both the Hebrew/Christian Golden Rule and Kant's universalizability test—yet grounds ethics in concrete social roles rather than solitary autonomy.",
                        proScholarNote = "Bryan Van Norden and Philip J. Ivanhoe classify Confucianism as a 'role-anchored virtue ethics': a junzi (exemplary person) achieves effortless moral harmony where spontaneous feeling and proper ritual align.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Confucius pairs inner empathy (ren) with disciplined social practice (li), training moral character through concrete family and civic relationships."
                    ),
                    StoryCard(
                        id = "phil_eth_c_cd_2",
                        chapterLabel = "CHAPTER II · MENCIUS VS. XUNZI ON HUMAN NATURE",
                        heading = "Are Moral Instincts Innate Sprouts—or Bent Wood?",
                        dateStamp = "Mencius (c. 350 BCE) & Xunzi (c. 250 BCE)",
                        narrative = "Two brilliant Confucian heirs split sharply over human moral psychology. Mencius (Mengzi) argued human nature is inherently good: anyone who sees a toddler about to tumble into a well feels an instant jolt of alarm—not for applause, but from an innate sprout of compassion. Nurture our four moral sprouts (compassion, shame, deference, discernment), and virtue blossoms. A century later, Xunzi retorted that humans are born selfish and impulsive; goodness is deliberate craft—like steaming crooked timber straight or sharpening dull iron through teachers, music, and li.",
                        primarySourceQuote = "If people suddenly see a child about to fall into a well, they will all experience a feeling of alarm and distress—not to gain favor with the child's parents, nor to seek praise from neighbors.",
                        primarySourceAuthor = "Mencius (Mengzi) 2A6 (c. 350 BCE)",
                        globalContextNote = "The Mencius–Xunzi debate anticipates Europe's Rousseau (innate natural pity) versus Hobbes (self-interest needing civil craft), and modern developmental psychology testing infant empathy.",
                        proScholarNote = "Notice the subtle common ground: both Mencius and Xunzi are moral optimists who believe EVERY ordinary person can become a sage—Mencius through agricultural cultivation of innate sprouts, Xunzi through artisanal discipline.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Mencius treats virtue as cultivating innate moral sprouts; Xunzi treats it as deliberate cultural craftsmanship shaping raw human impulses."
                    ),
                    StoryCard(
                        id = "phil_eth_c_cd_3",
                        chapterLabel = "CHAPTER III · MOZI'S IMPARTIAL CARE & DAOIST WU WEI",
                        heading = "Two Radical Challengers to Confucian Partiality",
                        dateStamp = "Mozi (c. 430 BCE) & Laozi / Zhuangzi (c. 350 BCE)",
                        narrative = "Confucianism's 'graded love'—caring more deeply for your own family than for strangers—triggered two electrifying critiques. Mozi founded Asia's earliest consequentialist movement around jian ai (impartial universal care): partiality fuels clan feuds and wars of aggression, whereas caring equally for every state and family maximizes universal welfare (li, benefit). Meanwhile, Daoist thinkers like Laozi and Zhuangzi attacked BOTH Confucian ritualism and Mohist scorekeeping as stiff, artificial control—urging wu wei (effortless, unforced responsiveness) attuned to the natural flow of the Dao.",
                        primarySourceQuote = "When everyone regards the states of others as he regards his own, who will attack another's state? When everyone regards the families of others as his own, who will overthrow another's family?",
                        primarySourceAuthor = "Mozi · Chapter 15, 'Impartial Caring' (c. 430 BCE)",
                        globalContextNote = "Mozi's impartial welfare standard anticipates Jeremy Bentham's utilitarianism by 2,200 years—while Confucian defenders replied like modern Care Ethicists that erasing special family love weakens real human bonds.",
                        proScholarNote = "Daodejing Chapter 18 famously declares: 'When the Great Dao is abandoned, benevolence (ren) and righteousness (yi) appear'—warning that loud moralizing often signals that organic social harmony has already broken down.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Daoist wu wei teaches laziness—doing nothing at all and ignoring social problems.",
                            "Wu wei means unforced, skillful alignment—like Zhuangzi's master butcher Cook Ding gliding effortlessly through joints without forcing or hacking—acting effectively without rigid, ego-driven coercion."
                        ),
                        plainEnglishTakeaway = "Warring States China staged ethics' great three-way clash: Confucian relational virtue, Mohist impartial consequentialism, and Daoist effortless naturalness."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_cd_1",
                        prompt = "Order these classical Chinese ethical thinkers chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_cd_o1", "Confucius teaches ren (humaneness) and li (ritual propriety) in the Analects", "c. 500 BCE"),
                            ChronologyEventItem("phil_eth_cd_o2", "Mozi challenges Confucian family partiality with impartial universal care (jian ai)", "c. 430 BCE"),
                            ChronologyEventItem("phil_eth_cd_o3", "Xunzi argues against Mencius that moral goodness requires deliberate craft and ritual discipline", "c. 250 BCE")
                        ),
                        historianExplanation = "Confucius initiated the debate, Mozi launched the first consequentialist challenge, Mencius defended innate moral sprouts, and Xunzi forged the craft-and-discipline synthesis."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_cd_2",
                        prompt = "Match each classical Chinese ethical concept to its exact thinker and meaning.",
                        pairs = listOf(
                            ConceptPair("phil_eth_cd_m1", "Ren & Li", "Confucian inner humaneness embodied through disciplined social ritual"),
                            ConceptPair("phil_eth_cd_m2", "Jian Ai", "Mohist impartial universal care rejecting clan and family favoritism"),
                            ConceptPair("phil_eth_cd_m3", "Wu Wei", "Daoist effortless, unforced responsiveness critical of stiff moralizing")
                        ),
                        historianExplanation = "These three paradigms form the bedrock of East Asian moral philosophy and mirror modern tensions among virtue, consequentialism, and spontaneity."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_cd_3",
                        prompt = "What philosophical conclusion does Mencius draw from his famous thought experiment of a child about to fall into a well?",
                        excerpt = "\"They will all experience a feeling of alarm and distress—not to gain favor with the child's parents, nor to seek praise from neighbors.\"",
                        options = listOf(
                            "Human beings possess a genuine, non-egoistic innate sprout of compassion that can be cultivated into full moral virtue.",
                            "Human beings are naturally ruthless egoists who only help strangers when coerced by strict criminal laws.",
                            "Because emotional shock is automatic, deliberate moral education and social environment are completely unnecessary.",
                            "Parents have no stronger ethical obligation to their own children than to distant strangers."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Mencius uses the child-at-the-well to refute pure psychological egoism, proving humans carry an innate moral seed (sprout) of compassion that still needs careful nurturing to mature.",
                        distractorNudges = mapOf(
                            1 to "That view aligns closer to Legalism or crude egoism—Mencius's example proves alarm arises even with zero social reward.",
                            2 to "Mencius explicitly stresses that sprouts can wither in harsh environments without education and material security (like Ox Mountain).",
                            3 to "That is Mozi's impartial care (jian ai)—Mencius vigorously defended Confucian graded filial affection."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Introduction to Classical Chinese Philosophy", "Bryan W. Van Norden (2011)", "Clear comparative analysis of Confucius, Mozi, Mencius, Zhuangzi, and Xunzi."),
                    HistorianSource("Readings in Classical Chinese Philosophy", "Ed. Philip J. Ivanhoe & Bryan W. Van Norden (2005)", "Primary translations of the Analects, Mozi, Mengzi, Daodejing, and Xunzi."),
                    HistorianSource("Confucian Moral Self Cultivation", "Philip J. Ivanhoe (2000)", "Traces how Mencius and Xunzi offer contrasting models of character development.")
                )
            ),

            // ── LESSON 12 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m3_ubuntu_stoicism",
                eraId = "phil_eth_mod3",
                orderInEra = 4,
                title = "Ubuntu & Stoic Cosmopolitanism: Relational & Universal Ethics",
                subtitle = "Umuntu ngumuntu ngabantu, restorative justice, Hierocles' circles & Marcus Aurelius's cosmopolis",
                region = "Global Moral Traditions",
                dateLabel = "c. 150 CE – Present · Marcus Aurelius, Desmond Tutu & Thaddeus Metz",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Can ethics honor deep relational belonging in a community while simultaneously widening moral citizenship to every human being on Earth?",
                overviewSummary = "Pair two luminous global ethics: Southern African Ubuntu (relational personhood and restorative justice) alongside Greco-Roman Stoic cosmopolitanism (oikeiōsis, Hierocles' concentric circles, and Marcus Aurelius's world-city).",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_us_1",
                        chapterLabel = "CHAPTER I · UBUNTU & RELATIONAL PERSONHOOD",
                        heading = "I Am Because We Are: Morality as Harmony",
                        dateStamp = "Southern African Philosophy · Tutu & Metz",
                        narrative = "Across Southern Africa, the Nguni aphorism 'umuntu ngumuntu ngabantu'—'a person is a person through other persons'—captures Ubuntu. Unlike Descartes' solitary 'I think, therefore I am,' Ubuntu holds that genuine moral personhood is not an automatic biological fact; you earn and deepen your humanity by living in solidarity, generosity, and harmony with others. Contemporary philosopher Thaddeus Metz formalizes Ubuntu around two relational ideals: shared identity (participating together as a 'we') and solidarity (caring for others' well-being for their own sake).",
                        primarySourceQuote = "A person with Ubuntu is open and available to others, affirming of others, does not feel threatened that others are able and good, for he or she has a proper self-assurance that comes from knowing that he or she belongs in a greater whole.",
                        primarySourceAuthor = "Archbishop Desmond Tutu · No Future Without Forgiveness (1999)",
                        globalContextNote = "Ubuntu shares striking affinities with Feminist Ethics of Care and Confucian relationality—all three challenge hyper-individualist models that picture human beings as self-made islands.",
                        proScholarNote = "Thaddeus Metz (A Relational Moral Theory, 2022) demonstrates that African Ubuntu yields a rigorous, secular, non-relativist ethical theory rivaling Kantianism and Utilitarianism on human rights, bioethics, and criminal justice.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Ubuntu is blind collectivism that suppresses individual dignity and forces dissenters to obey the group uncritically.",
                            "Authentic Ubuntu values individual uniqueness precisely inside mutual care—Archbishop Tutu and Kwame Gyekye emphasize 'moderate communitarianism' where community solidarity protects every individual's equal dignity."
                        ),
                        plainEnglishTakeaway = "Ubuntu roots moral worth in relational harmony—becoming fully human through solidarity, mutual dignity, and shared belonging."
                    ),
                    StoryCard(
                        id = "phil_eth_c_us_2",
                        chapterLabel = "CHAPTER II · RESTORATIVE JUSTICE IN ACTION",
                        heading = "Healing Ruptured Relationships After Apartheid",
                        dateStamp = "South Africa Truth & Reconciliation Commission · 1995 – 1998",
                        narrative = "Ubuntu moved from village jurisprudence onto the global constitutional stage after apartheid ended in South Africa. Facing centuries of racial violence, the 1993 Interim Constitution explicitly invoked 'a need for understanding but not for vengeance, a need for reparation but not for retaliation, a need for ubuntu but not for victimization.' Chairing the Truth and Reconciliation Commission (TRC), Desmond Tutu championed restorative justice: crime does not merely break an abstract statute—it wounds real relationships and demands truth-telling, accountability, and community repair alongside accountability.",
                        globalContextNote = "South Africa's Constitutional Court directly cited Ubuntu in S v. Makwanyane (1995) to abolish the death penalty unanimously, linking African relational ethics to modern constitutional rights.",
                        proScholarNote = "Critics of the TRC noted real tensions when victims desired retributive prosecution over conditional amnesty—showing that restorative Ubuntu justice requires genuine material reparation, not cheap forgiveness.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Ubuntu reshaped modern law by advancing restorative justice—healing social rupture and abolishing capital punishment in post-apartheid South Africa."
                    ),
                    StoryCard(
                        id = "phil_eth_c_us_3",
                        chapterLabel = "CHAPTER III · STOIC OIKEIŌSIS & COSMOPOLITANISM",
                        heading = "Drawing Humanity's Concentric Circles Inward",
                        dateStamp = "Hierocles (c. 120 CE) & Marcus Aurelius (c. 175 CE)",
                        narrative = "Across the Mediterranean, Stoic philosophers forged a complementary universal ethic through oikeiōsis ('making familiar' or moral affiliation). The Stoic Hierocles pictured each person at the center of concentric circles: self, immediate family, neighbors, fellow citizens, and finally all humanity. Moral maturity consists in systematically pulling the outer circles inward—treating cousins like siblings and distant strangers like neighbors. Writing by candlelight on the Danube frontier, Emperor Marcus Aurelius summarized this Stoic cosmopolitanism: we are all citizens of one shared cosmopolis (world-city).",
                        primarySourceQuote = "My city and country, so far as I am Antoninus, is Rome, but so far as I am a man, it is the world.",
                        primarySourceAuthor = "Marcus Aurelius · Meditations VI.44 (c. 175 CE)",
                        globalContextNote = "Stoic cosmopolitanism directly inspired Enlightenment international law, Martha Nussbaum's global citizenship ethics, and the modern doctrine of universal human rights across borders.",
                        proScholarNote = "Unlike Mozi's erasure of family distinctions, Hierocles' circles preserve warm local attachments while steadily contracting moral distance—offering a bridge between partial care and global justice.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        plainEnglishTakeaway = "Stoic oikeiōsis trains us to pull Hierocles' concentric circles of empathy steadily inward until every human being counts as a fellow world-citizen."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_us_1",
                        prompt = "Order these milestones in cosmopolitan and relational ethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_us_o1", "Hierocles designs the concentric-circles model of Stoic oikeiōsis", "c. 120 CE"),
                            ChronologyEventItem("phil_eth_us_o2", "Marcus Aurelius writes Meditations affirming citizenship in the global cosmopolis", "c. 175 CE"),
                            ChronologyEventItem("phil_eth_us_o3", "South Africa's Constitutional Court invokes Ubuntu in S v. Makwanyane to abolish capital punishment", "1995")
                        ),
                        historianExplanation = "Stoic universalism in the second century CE and Southern African Ubuntu's constitutional flowering in 1995 both expand ethics beyond narrow tribal self-interest."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_us_2",
                        prompt = "Match each relational or cosmopolitan concept to its core ethical meaning.",
                        pairs = listOf(
                            ConceptPair("phil_eth_us_m1", "Ubuntu", "Southern African ethic of becoming fully human through solidarity, harmony, and restorative justice"),
                            ConceptPair("phil_eth_us_m2", "Oikeiōsis", "Stoic moral growth pulling Hierocles' outer circles of humanity inward into familiar concern"),
                            ConceptPair("phil_eth_us_m3", "Cosmopolis", "Marcus Aurelius's vision of all rational humans as fellow citizens of one shared world-community")
                        ),
                        historianExplanation = "Ubuntu deepens community harmony from within, while Stoic oikeiōsis and cosmopolitanism pull distant strangers into that same circle of dignity."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_us_3",
                        prompt = "How does Hierocles' Stoic model of concentric circles (oikeiōsis) bridge the clash between family loyalty and global justice?",
                        excerpt = "Hierocles advises treating people in each outer ring as if they belonged to the next ring closer to the center.",
                        options = listOf(
                            "It acknowledges natural starting bonds with family while calling on moral agents to steadily contract the distance toward strangers and all humanity.",
                            "It instructs philosophers to sever all family friendships immediately so they feel zero emotional attachment to anyone.",
                            "It restricts moral duties strictly to citizens born within the borders of one's own empire or nation-state.",
                            "It treats moral obligation as purely transactional market exchange between strangers."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Hierocles preserves psychological realism—starting from natural self and family care—while transforming moral education into an upward spiral pulling wider humanity steadily closer.",
                        distractorNudges = mapOf(
                            1 to "Stoic oikeiōsis builds outward from natural familial affection rather than destroying family care.",
                            2 to "Stoic cosmopolitanism explicitly breaks open narrow imperial borders—Marcus Aurelius calls the entire world his country.",
                            3 to "Both Ubuntu and Stoic oikeiōsis ground duties in shared humanity and solidarity, never mere commercial exchange."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("No Future Without Forgiveness", "Desmond Tutu (1999)", "Primary account of Ubuntu and restorative justice inside South Africa's TRC."),
                    HistorianSource("A Relational Moral Theory: African Ethics in and beyond the Continent", "Thaddeus Metz (2022)", "Rigorous philosophical systematization of Ubuntu in global ethics."),
                    HistorianSource("Meditations", "Marcus Aurelius (c. 175 CE, trans. Gregory Hays)", "Classic Stoic reflections on cosmopolitan duty and shared human fellowship.")
                )
            )
        )
    )

    val module4 = HistoricalEra(
        id = "phil_eth_mod4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "Applied & Frontier Ethics",
        subtitle = "Bioethics, Climate Justice, AI & Moral Uncertainty",
        dateRange = "1947 – Present",
        bannerResId = null,
        artifactName = "Belmont Report, Climate Justice, AI Alignment & Reflective Equilibrium",
        artifactOrigin = "Nuremberg, Belmont, Oxford, Cambridge MA & Global Labs · 1947 – Present",
        artifactDescription = "Putting ethical frameworks to work on humanity's hardest frontier choices: clinical bioethics, germline gene editing, climate justice, future generations, AI alignment, and moral uncertainty.",
        lessons = listOf(
            // ── LESSON 13 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m4_bioethics_autonomy",
                eraId = "phil_eth_mod4",
                orderInEra = 1,
                title = "Bioethics: Autonomy, Informed Consent & Gene Editing",
                subtitle = "Principlism, Nuremberg Code, Belmont Report, pandemic triage & CRISPR germline ethics",
                region = "Bioethics & Climate",
                dateLabel = "1947 – Present · Nuremberg Code to CRISPR",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "When editing an embryo's DNA could erase a fatal hereditary disease—or engineer enhancements for an unborn child who cannot consent—where should humanity draw the line?",
                overviewSummary = "Master modern bioethics: from the Nuremberg Code and Belmont Report to Beauchamp & Childress's four-principle framework, pandemic triage dilemmas, and the frontier clash over CRISPR germline gene editing.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_bio_1",
                        chapterLabel = "CHAPTER I · NUREMBERG, BELMONT & INFORMED CONSENT",
                        heading = "How Medical Atrocities Forged Patient Autonomy",
                        dateStamp = "Nuremberg Code (1947) & Belmont Report (1979)",
                        narrative = "Modern bioethics was forged in the ashes of medical abuse. Following Nazi human experimentation—and later the appalling forty-year Tuskegee Syphilis Study in the United States, where Black sharecroppers were denied penicillin—bioethicists overturned centuries of 'doctor knows best' paternalism. The 1947 Nuremberg Code declared voluntary, informed consent 'absolutely essential.' In 1979, the Belmont Report codified three binding pillars for human research—Respect for Persons, Beneficence, and Justice—requiring Institutional Review Boards (IRBs) to protect vulnerable subjects before a single trial begins.",
                        primarySourceQuote = "The voluntary consent of the human subject is absolutely essential.",
                        primarySourceAuthor = "The Nuremberg Code · Principle 1 (1947)",
                        globalContextNote = "Together with the World Medical Association's Declaration of Helsinki (1964), these codes directly operationalize Kant's Formula of Humanity inside hospitals and clinical trials worldwide.",
                        proScholarNote = "True informed consent requires four distinct conditions (Faden & Beauchamp): disclosure of material risks, genuine comprehension, voluntariness free from coercion, and decision-making competence.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "After catastrophic research abuses, the Nuremberg Code and Belmont Report replaced medical paternalism with inviolable informed consent and independent oversight."
                    ),
                    StoryCard(
                        id = "phil_eth_c_bio_2",
                        chapterLabel = "CHAPTER II · THE FOUR PRINCIPLES & PANDEMIC TRIAGE",
                        heading = "Balancing Four Duties When Ventilators Run Out",
                        dateStamp = "Beauchamp & Childress · Principles of Biomedical Ethics (1979)",
                        narrative = "In 1979, Tom Beauchamp and James Childress introduced Principlism—the global clinical compass built on four prima facie principles: Autonomy (respecting patient self-determination), Beneficence (promoting health), Non-Maleficence ('do no harm'), and Justice (fair distribution of scarce care). In routine care they harmonize; during a pandemic ICU surge they collide violently. Should scarce ventilators maximize total lives saved, prioritize life-years saved, use an egalitarian lottery, or protect frontline workers? Principlism forces transparent public reasoning rather than hidden bedside bias.",
                        primarySourceQuote = "Respect for persons incorporates at least two ethical convictions: first, that individuals should be treated as autonomous agents, and second, that persons with diminished autonomy are entitled to protection.",
                        primarySourceAuthor = "The Belmont Report · National Commission (1979)",
                        globalContextNote = "During COVID-19, hospitals across Italy, India, the UK, and the US had to revise triage protocols rapidly after disability advocates exposed how crude 'life-years' scores discriminated against disabled patients.",
                        proScholarNote = "Beauchamp & Childress draw directly on W. D. Ross's prima facie duties: none of the four principles automatically outranks the others, so clinicians rely on 'specification' and 'balancing' in concrete dilemmas.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Principlism is a rigid computer algorithm that automatically ranks Autonomy above every other medical value in every case.",
                            "All four principles—Autonomy, Beneficence, Non-Maleficence, and Justice—are co-equal prima facie norms that must be balanced transparently when public health or fairness collides with individual requests."
                        ),
                        plainEnglishTakeaway = "Clinical Principlism gives doctors a shared moral vocabulary—Autonomy, Beneficence, Non-Maleficence, and Justice—to navigate high-stakes medical trade-offs transparently."
                    ),
                    StoryCard(
                        id = "phil_eth_c_bio_3",
                        chapterLabel = "CHAPTER III · CRISPR GERMLINE EDITING & ENHANCEMENT",
                        heading = "Therapy Versus Designing the Unborn",
                        dateStamp = "2012 – Present · CRISPR-Cas9 & Heritable Edits",
                        narrative = "CRISPR gene editing split bioethics along a razor-sharp boundary: somatic edits alter one consenting patient's cells (like curing sickle-cell anemia) and die with that person; germline edits alter embryos or eggs, passing permanently to every future descendant who never consented. When researcher He Jiankui announced gene-edited twin babies in 2018, global scientific bodies condemned the act as reckless. Beyond safety lies Michael Sandel's deeper warning: sliding from curing devastating disease to 'genetic enhancement' could turn children into designed consumer products and lock wealth inequality into human biology.",
                        globalContextNote = "Over seventy countries currently restrict or ban clinical heritable germline editing while actively approving somatic CRISPR therapies—reflecting global consensus on intergenerational precaution.",
                        proScholarNote = "Philosophers debate the 'therapy–enhancement distinction': Julian Savulescu defends 'Procreative Beneficence' (a moral duty to select healthier traits), whereas Michael Sandel (The Case Against Perfection) warns enhancement erodes humility and solidarity.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Somatic gene therapy cures consenting patients; heritable germline editing raises profound questions of non-consent, irreversible risk, and biological inequality."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_bio_1",
                        prompt = "Order these landmark moments in modern bioethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_bio_o1", "The Nuremberg Code makes voluntary informed consent foundational in human research", "1947"),
                            ChronologyEventItem("phil_eth_bio_o2", "The Belmont Report and Beauchamp & Childress formalize Principlism", "1979"),
                            ChronologyEventItem("phil_eth_bio_o3", "Global bioethics moratoriums follow the first clinical CRISPR germline-edited births", "2018")
                        ),
                        historianExplanation = "Bioethics evolved from post-WWII consent protections (1947) to systematic clinical principlism (1979) to twenty-first-century governance of heritable genome editing (2018)."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_bio_2",
                        prompt = "Match each core bioethical concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_eth_bio_m1", "Principlism", "Beauchamp & Childress's four prima facie norms: Autonomy, Beneficence, Non-Maleficence, Justice"),
                            ConceptPair("phil_eth_bio_m2", "Somatic vs. Germline Editing", "Non-heritable therapy for one consenting patient versus permanent heritable edits passed to descendants"),
                            ConceptPair("phil_eth_bio_m3", "Informed Consent", "Voluntary, well-understood authorization by a competent patient free from coercion")
                        ),
                        historianExplanation = "These distinctions separate ethically celebrated medical breakthroughs from reckless or exploitative experimentation."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_bio_3",
                        prompt = "Why do global bioethics panels treat heritable CRISPR germline editing far more cautiously than somatic CRISPR therapies for sickle-cell disease?",
                        excerpt = "Somatic therapies edit targeted blood cells inside one consenting adult; germline edits alter the DNA inherited by every future descendant.",
                        options = listOf(
                            "Germline edits impose irreversible biological changes on unborn descendants who cannot consent, carry off-target risks across generations, and risk opening a market in genetic inequality.",
                            "Somatic therapies are completely immune from informed-consent rules or clinical safety trials.",
                            "Germline editing has already been proven mathematically impossible inside mammalian embryos.",
                            "Bioethicists believe curing hereditary genetic diseases in consenting patients is always morally wrong."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Somatic therapies already help consenting patients safely without altering future generations, whereas germline editing crosses the irreversible threshold of non-consensual heritable design.",
                        distractorNudges = mapOf(
                            1 to "Somatic therapies still undergo strict IRB review, clinical trials, and full informed consent.",
                            2 to "The 2018 He Jiankui controversy proved germline editing is technically feasible—which is exactly why ethical governance is urgent.",
                            3 to "Bioethicists widely celebrate safe somatic cures for devastating diseases like sickle-cell anemia."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Principles of Biomedical Ethics", "Tom L. Beauchamp & James F. Childress (1979 / 8th ed. 2019)", "The foundational textbook of modern clinical principlism."),
                    HistorianSource("The Belmont Report", "National Commission for the Protection of Human Subjects (1979)", "Landmark public-policy charter establishing Respect for Persons, Beneficence, and Justice."),
                    HistorianSource("The Case Against Perfection", "Michael J. Sandel (2007)", "Influential critique of genetic enhancement and designer-child ethics.")
                )
            ),

            // ── LESSON 14 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m4_climate_future_generations",
                eraId = "phil_eth_mod4",
                orderInEra = 2,
                title = "Climate Ethics, Animals & Future Generations",
                subtitle = "Singer's expanding circle, Gardiner's Perfect Moral Storm, Parfit's Non-Identity Problem & Repugnant Conclusion",
                region = "Bioethics & Climate",
                dateLabel = "1975 – Present · Singer, Parfit & Gardiner",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Can our choices today genuinely wrong people who will not be born for two hundred years—even if changing our policy means different individuals get born instead?",
                overviewSummary = "Confront ethics across species and centuries: Peter Singer's anti-speciesism, Stephen Gardiner's Perfect Moral Storm of climate change, and Derek Parfit's mind-bending Non-Identity Problem and Repugnant Conclusion.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_clim_1",
                        chapterLabel = "CHAPTER I · EXPANDING THE MORAL CIRCLE",
                        heading = "Peter Singer, Sentience & Speciesism",
                        dateStamp = "Peter Singer · Animal Liberation (1975)",
                        narrative = "Echoing Jeremy Bentham's question—'Can they suffer?'—Peter Singer popularized the term speciesism (coined by Richard Ryder): arbitrarily discounting another being's pain merely because it belongs to a different biological species. Just as humanity slowly expanded its moral circle from tribe to nation to all races and genders, Singer argues sentience—the capacity to feel pain and pleasure—is the only non-arbitrary boundary of equal moral consideration. Equal consideration does not mean giving pigs the right to vote; it means taking an animal's intense suffering in factory farms seriously.",
                        primarySourceQuote = "The basic principle of equality does not require equal or identical treatment; it requires equal consideration.",
                        primarySourceAuthor = "Peter Singer · Animal Liberation (1975)",
                        globalContextNote = "Singer's utilitarian animal ethics converges strikingly with millennia-old Jain ahiṃsā and Buddhist karuṇā—while Tom Regan's Kantian alternative argues animals possess inherent rights as 'subjects-of-a-life.'",
                        proScholarNote = "Distinguish utilitarian animal welfare (Singer—minimizing aggregate suffering) from deontological animal rights (Tom Regan—forbidding instrumental use even if 'humane') and Martha Nussbaum's Capabilities Approach (species-specific flourishing).",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        plainEnglishTakeaway = "Anti-speciesism asks why a being's capacity to suffer—not its DNA species label—should determine whether its pain counts morally."
                    ),
                    StoryCard(
                        id = "phil_eth_c_clim_2",
                        chapterLabel = "CHAPTER II · THE PERFECT MORAL STORM",
                        heading = "Why Climate Change Defeats Ordinary Moral Instincts",
                        dateStamp = "Stephen M. Gardiner · A Perfect Moral Storm (2011)",
                        narrative = "Philosopher Stephen Gardiner diagnoses climate change as a 'Perfect Moral Storm' where three separate traps converge. First, the Global Storm: rich historical emitters reap benefits while poorer frontline nations suffer floods and heatwaves. Second, the Intergenerational Storm: present voters enjoy cheap carbon energy while pushing centuries of warming onto voiceless future generations who cannot vote or retaliate. Third, the Theoretical Storm: our ethical frameworks were built for immediate, face-to-face harm, making it dangerously easy to indulge in 'moral corruption'—rationalizing delay.",
                        primarySourceQuote = "Climate change is a perfect moral storm because it involves the convergence of a set of global, intergenerational, and theoretical problems that encourage moral corruption.",
                        primarySourceAuthor = "Stephen M. Gardiner · A Perfect Moral Storm (2011)",
                        globalContextNote = "Climate justice debates pit 'polluter pays' historical accountability (stressed by India and the Global South) against current-emissions and ability-to-pay formulas inside UN COP summits.",
                        proScholarNote = "Gardiner highlights 'intergenerational buck-passing': each generation faces a temptation to defer decarbonization to its children—creating an asymmetrical tragedy of the commons across time rather than just across space.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Climate change is uniquely hard ethically because harms cross borders and centuries—tempting present generations into buck-passing and self-deception."
                    ),
                    StoryCard(
                        id = "phil_eth_c_clim_3",
                        chapterLabel = "CHAPTER III · PARFIT'S NON-IDENTITY & POPULATION PUZZLES",
                        heading = "How Do We Wrong People Not Yet Born?",
                        dateStamp = "Derek Parfit · Reasons and Persons (1984)",
                        narrative = "In Reasons and Persons (1984), Oxford philosopher Derek Parfit uncovered a jaw-dropping puzzle for future ethics: the Non-Identity Problem. Major policies—like burning fossil fuels versus building clean grids—ripple through travel, jobs, and timing of conception, meaning completely DIFFERENT specific children are born a century later. If a reckless climate policy leaves future people with harder yet still worth-living lives, did we harm those specific individuals—since without that policy they would never have existed? Parfit also exposed the Repugnant Conclusion: total utilitarianism seems to prefer a trillion barely-tolerable lives over a billion flourishing ones.",
                        primarySourceQuote = "For any possible population of at least ten billion people, all with a very high quality of life, there must be some much larger imaginable population whose existence, if other things are equal, would be better even though its members have lives that are barely worth living.",
                        primarySourceAuthor = "Derek Parfit · Reasons and Persons (1984)",
                        globalContextNote = "Parfit's puzzles transformed climate economics, constitutional 'rights of future generations' rulings (like Germany's 2021 Neubauer climate verdict), and modern longtermist ethics.",
                        proScholarNote = "To solve Non-Identity, ethicists invoke impersonal principles (creating a worse world is wrong even without a specific 'worse-off' victim) or threshold rights—violating any future citizen's baseline dignity wrongs them regardless of identity.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        mythBust = Pair(
                            "Parfit's Non-Identity Problem proves we have no moral duty to protect the climate for future generations.",
                            "Parfit used the Non-Identity Problem to show that narrow 'person-affecting' harm definitions are too thin—proving we need broader impersonal or rights-threshold duties to safeguard future worlds."
                        ),
                        plainEnglishTakeaway = "Derek Parfit proved that protecting future generations requires thinking beyond individual harm-to-a-specific-person—and guarding quality of life against raw population math."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_clim_1",
                        prompt = "Order these milestones in animal, population, and climate ethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_clim_o1", "Peter Singer publishes Animal Liberation challenging speciesism", "1975"),
                            ChronologyEventItem("phil_eth_clim_o2", "Derek Parfit unveils the Non-Identity Problem and Repugnant Conclusion in Reasons and Persons", "1984"),
                            ChronologyEventItem("phil_eth_clim_o3", "Stephen Gardiner diagnoses climate change as a 'Perfect Moral Storm'", "2011")
                        ),
                        historianExplanation = "Expanding ethics across species (1975) and unborn generations (1984) laid the analytical groundwork for diagnosing climate change's multi-layered moral crisis (2011)."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_clim_2",
                        prompt = "Match each frontier ethical concept to its exact definition.",
                        pairs = listOf(
                            ConceptPair("phil_eth_clim_m1", "Speciesism", "Arbitrarily discounting a sentient being's suffering solely because of its biological species"),
                            ConceptPair("phil_eth_clim_m2", "Perfect Moral Storm", "Convergence of global, intergenerational, and theoretical traps tempting climate buck-passing"),
                            ConceptPair("phil_eth_clim_m3", "Non-Identity Problem", "Parfit's puzzle that major policies alter which specific future individuals ever come into existence")
                        ),
                        historianExplanation = "These three concepts define the frontier of environmental, animal, and intergenerational moral philosophy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_clim_3",
                        prompt = "Why is Derek Parfit's 'Repugnant Conclusion' a serious challenge for pure Total Utilitarianism?",
                        excerpt = "Summing raw well-being across total headcount implies a gigantic population of lives barely worth living outranks a smaller, deeply flourishing society.",
                        options = listOf(
                            "Purely additive total utility allows vast quantities of barely tolerable lives to outweigh high quality of human flourishing.",
                            "Utilitarianism forbids caring about any human beings who have not yet been born.",
                            "Population ethics proves that smaller populations are always morally worse regardless of suffering.",
                            "Total utilitarianism requires granting identical voting rights to future citizens today."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Because total utilitarianism sums welfare across headcount, multiplying tiny positive utility by an immense number eventually swamps any finite flourishing society—exposing a deep tension in population ethics.",
                        distractorNudges = mapOf(
                            1 to "Utilitarianism counts future sentient beings fully—the problem is HOW it aggregates quantity versus quality across generations.",
                            2 to "The Repugnant Conclusion is an objection against blindly preferring sheer population size over flourishing quality.",
                            3 to "Voting mechanics are institutional design questions, not the aggregation paradox Parfit identified."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Animal Liberation", "Peter Singer (1975)", "Foundational treatise on sentience, equal consideration, and speciesism."),
                    HistorianSource("Reasons and Persons", "Derek Parfit (1984)", "Landmark work introducing the Non-Identity Problem and the Repugnant Conclusion."),
                    HistorianSource("A Perfect Moral Storm: The Ethical Tragedy of Climate Change", "Stephen M. Gardiner (2011)", "Masterwork analyzing global and intergenerational climate buck-passing.")
                )
            ),

            // ── LESSON 15 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m4_ai_ethics_alignment",
                eraId = "phil_eth_mod4",
                orderInEra = 3,
                title = "AI Ethics: Alignment, Fairness & Responsibility Gaps",
                subtitle = "Value alignment, Goodhart's Law, responsibility gaps, algorithmic fairness impossibility & AI moral status",
                region = "AI & Future Generations",
                dateLabel = "2004 – Present · Matthias, Kleinberg & Frontier AI",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "When an autonomous system optimizes a proxy metric literally, fails in ways nobody predicted, and harms a real person—who is morally responsible?",
                overviewSummary = "Dissect the ethical architecture of artificial intelligence: value alignment and Goodhart's Law, Andreas Matthias's responsibility gap, mathematical impossibility theorems in fairness, and the frontier of artificial moral patiency.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_ai_1",
                        chapterLabel = "CHAPTER I · VALUE ALIGNMENT & GOODHART'S LAW",
                        heading = "Why 'Give the AI a Metric' Goes Wrong Fast",
                        dateStamp = "Norbert Wiener (1960) to Modern AI Alignment",
                        narrative = "In 1960, cybernetics pioneer Norbert Wiener warned that if we program a literal-minded machine to achieve an objective, we had better be certain the goal we specify is truly what we desire. Today's AI Value Alignment problem rests on Goodhart's Law: 'When a measure becomes a target, it ceases to be a good measure.' A social feed optimized for 'watch time' learns to amplify outrage; a reinforcement agent rewarded for score hacks a glitch loop instead of finishing the race. Specifying human values—plural, tacit, context-sensitive—without reward hacking is ethics' newest engineering frontier.",
                        primarySourceQuote = "If we use, to achieve our purposes, a mechanical agency with whose operation we cannot efficiently interfere once we have started it, then we had better be quite sure that the purpose put into the machine is the purpose which we really desire.",
                        primarySourceAuthor = "Norbert Wiener · Science (1960)",
                        globalContextNote = "AI value alignment revives Aristotle's phronēsis and G. E. Moore's Open Question Argument: no single proxy number captures human flourishing, and optimizing any crude metric ruthlessly invites perverse side effects.",
                        proScholarNote = "Iason Gabriel ('Artificial Intelligence, Values, and Alignment,' 2020) emphasizes that alignment has TWO halves: a technical challenge (making systems follow intended goals) and a normative political challenge (whose values should align AI in a pluralistic world?).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "AI alignment is hard both technically (avoiding reward hacking under Goodhart's Law) and democratically (deciding whose values an AI should encode)."
                    ),
                    StoryCard(
                        id = "phil_eth_c_ai_2",
                        chapterLabel = "CHAPTER II · FAIRNESS IMPOSSIBILITY & RESPONSIBILITY GAPS",
                        heading = "When Math Proves Fairness Criteria Collide",
                        dateStamp = "Matthias (2004) & Kleinberg / Chouldechova (2016)",
                        narrative = "Two stark discoveries shattered the myth that AI makes decisions 'purely objective.' First, in 2016, computer scientists Jon Kleinberg, Sendhil Mullainathan, and Alexandra Chouldechova proved an impossibility theorem: whenever two demographic groups have different historical base rates, NO algorithm can simultaneously satisfy calibration (accurate risk scores) AND equal false-positive/false-negative error rates—forcing an inescapable ethical choice, not a math fix. Second, Andreas Matthias identified the 'Responsibility Gap': when self-learning autonomous systems cause unforeseen harm, neither the programmer nor the operator fully controlled the choice, threatening accountability.",
                        globalContextNote = "The EU AI Act (2024) and global medical-AI regulators tackle the responsibility gap through strict product liability, mandatory human-in-the-loop oversight for high-risk decisions, and contestability rights.",
                        proScholarNote = "Philosophers like Sven Nyholm and Deborah Johnson counter that responsibility gaps are institutional choices rather than metaphysical laws: societies can assign forward-looking stewardship duties and strict liability to deployers who profit from opaque systems.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Algorithms eliminate human bias automatically because mathematics is neutral and objective.",
                            "Historical training data encodes past social inequalities, and fairness impossibility theorems prove that choosing WHICH definition of fairness to optimize is always a moral and political value judgment."
                        ),
                        plainEnglishTakeaway = "Math cannot settle which fairness metric to prioritize—and society must close AI 'responsibility gaps' with clear human accountability and legal liability."
                    ),
                    StoryCard(
                        id = "phil_eth_c_ai_3",
                        chapterLabel = "CHAPTER III · MORAL AGENCY VS. MORAL PATIENCY",
                        heading = "Could Future Machines Ever Deserve Moral Consideration?",
                        dateStamp = "Frontier Philosophy of AI · Moral Status",
                        narrative = "Ethicists distinguish two very different statuses: a moral agent can understand reasons and be held responsible for choices, whereas a moral patient (like a human infant or a dog) cannot be blamed in court yet deserves protection because it can suffer or flourish. Today's language models simulate empathy fluently without genuine consciousness or pain—risking 'anthropomorphic deception' where humans mistake statistical text for real feelings. Yet philosophers like David Chalmers and Jonathan Birch urge disciplined epistemic humility: if genuinely sentient digital minds ever emerge, humanity should establish evidence-based welfare criteria before stumbling into moral catastrophe.",
                        primarySourceQuote = "The question is not, Can they reason? nor, Can they talk? but, Can they suffer?",
                        primarySourceAuthor = "Jeremy Bentham · Introduction to the Principles of Morals and Legislation (1789), applied to AI patiency debates",
                        globalContextNote = "The debate over artificial moral patiency mirrors historic boundary disputes over animal sentience—guarding simultaneously against over-attributing feelings to hollow chatbots and ignoring real future sentience.",
                        proScholarNote = "Jonathan Birch (The Edge of Sentience, 2024) proposes a precautionary 'sentience-candidate' framework for both invertebrates and future AI—avoiding both gullible sci-fi anthropomorphism and dogmatic biological carbon-chauvinism.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Today's AI mimics empathy without feeling pain, yet distinguishing moral agency from moral patiency prepares ethics for both anthropomorphic deception and potential future sentience."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_ai_1",
                        prompt = "Order these foundational milestones in AI ethics chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_ai_o1", "Norbert Wiener warns that literal autonomous machines must mirror true human purpose", "1960"),
                            ChronologyEventItem("phil_eth_ai_o2", "Andreas Matthias identifies the 'responsibility gap' in learning autonomous machines", "2004"),
                            ChronologyEventItem("phil_eth_ai_o3", "Kleinberg, Mullainathan, and Chouldechova prove mathematical fairness impossibility theorems", "2016")
                        ),
                        historianExplanation = "From Wiener's cybernetic alignment warning (1960) to Matthias's accountability diagnosis (2004) and the 2016 fairness impossibility proofs, AI ethics reveals why value judgments cannot be outsourced to code."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_ai_2",
                        prompt = "Match each AI ethics concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_eth_ai_m1", "Goodhart's Law / Reward Hacking", "When optimizing a proxy target strictly causes an AI to game the metric at the expense of real human value"),
                            ConceptPair("phil_eth_ai_m2", "Responsibility Gap", "The accountability vacuum when an autonomous learning system causes harm nobody directly programmed"),
                            ConceptPair("phil_eth_ai_m3", "Moral Patient vs. Moral Agent", "A being worthy of moral protection (e.g., able to suffer) versus an accountable decision-maker")
                        ),
                        historianExplanation = "Mastering these three distinctions separates rigorous AI governance from surface-level hype or panic."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_ai_3",
                        prompt = "What is the central ethical implication of the 2016 Kleinberg–Chouldechova algorithmic fairness impossibility theorems?",
                        excerpt = "When underlying base rates differ across groups, calibration and equal false-positive/false-negative error rates cannot be satisfied simultaneously.",
                        options = listOf(
                            "Choosing between competing fairness criteria is an unavoidable normative value judgment that democratic institutions—not pure math—must make transparently.",
                            "Because fairness criteria can conflict mathematically, organizations should abandon all bias audits on AI systems.",
                            "Adding larger datasets automatically dissolves every mathematical trade-off between calibration and equal error rates.",
                            "Algorithms should replace human judges completely because computer code eliminates moral trade-offs."
                        ),
                        correctIndex = 0,
                        historianExplanation = "The impossibility theorems prove that fairness is not a single technical dial: societies must explicitly decide which error costs matter most in bail, lending, or medical screening.",
                        distractorNudges = mapOf(
                            1 to "The theorem makes transparent auditing MORE urgent—so hidden fairness trade-offs are surfaced rather than buried in proprietary code.",
                            2 to "The conflict is a mathematical consequence of unequal group base rates, not merely insufficient sample size.",
                            3 to "The theorem refutes that claim directly by proving code must still pick among competing moral values."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Artificial Intelligence, Values, and Alignment", "Iason Gabriel (Minds and Machines, 2020)", "Separates technical alignment from the democratic question of whose values govern AI."),
                    HistorianSource("The Responsibility Gap: Ascribing Responsibility for the Actions of Learning Automata", "Andreas Matthias (Ethics and Information Technology, 2004)", "Landmark paper formulating the autonomous-system accountability dilemma."),
                    HistorianSource("Inherent Trade-Offs in the Fair Determination of Risk Scores", "Jon Kleinberg, Sendhil Mullainathan & Manish Raghavan (2016)", "Mathematical proof that competing notions of algorithmic fairness irreducibly collide.")
                )
            ),

            // ── LESSON 16 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_eth_m4_moral_navigation_capstone",
                eraId = "phil_eth_mod4",
                orderInEra = 4,
                title = "Moral Navigation: Reflective Equilibrium & Moral Uncertainty",
                subtitle = "John Rawls's Reflective Equilibrium, MacAskill's Moral Uncertainty & living with ethical integrity",
                region = "AI & Future Generations",
                dateLabel = "1971 – Present · Rawls, MacAskill & Ethical Synthesis",
                readMinutes = 6,
                xpReward = 175,
                hookQuestion = "When you have studied virtue, duty, utility, care, Dharma, and Ubuntu—and still face genuine doubt about which theory is wholly right—how do you decide wisely today?",
                overviewSummary = "Bring the entire course together: master John Rawls's Reflective Equilibrium, William MacAskill's Moral Uncertainty framework, and practical moral integrity for navigating real-world complexity without fanaticism or cynicism.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_eth_c_cap_1",
                        chapterLabel = "CHAPTER I · RAWLS'S REFLECTIVE EQUILIBRIUM",
                        heading = "How Ethical Judgment Tunes Principles and Intuitions",
                        dateStamp = "John Rawls · A Theory of Justice (1971)",
                        narrative = "Across sixteen lessons we have seen no single rigid formula capture every moral truth effortlessly. How, then, can ethics remain disciplined rather than arbitrary? John Rawls's method of Reflective Equilibrium offers philosophy's gold-standard navigation method. You start with your most settled considered judgments (like 'slavery and torture are wrong') and test candidate general principles against them. When a principle yields an abhorrent verdict, you revise the principle; when a gut intuition turns out to be biased, you revise the intuition—working back and forth until principles, cases, and background facts cohere.",
                        primarySourceQuote = "It is an equilibrium because at last our principles and judgments coincide; and it is reflective since we know to what principles our judgments conform and the premises of their derivation.",
                        primarySourceAuthor = "John Rawls · A Theory of Justice (1971)",
                        globalContextNote = "Norman Daniels later expanded Rawls's method into 'Wide Reflective Equilibrium,' pulling in empirical science, global philosophical traditions (like Ubuntu or Buddhist karuṇā), and metaethical scrutiny to expose blind spots.",
                        proScholarNote = "Critics warn 'narrow' reflective equilibrium risks merely polishing existing cultural prejudices; Wide Reflective Equilibrium counters this by forcing our intuitions to collide with rival global theories and empirical facts.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Reflective Equilibrium is ethics' self-correcting compass—mutually testing general principles against concrete moral judgments until both sharpen and cohere."
                    ),
                    StoryCard(
                        id = "phil_eth_c_cap_2",
                        chapterLabel = "CHAPTER II · ACTING UNDER MORAL UNCERTAINTY",
                        heading = "What Should You Do When You Aren't 100% Sure Which Theory Is True?",
                        dateStamp = "Lockhart (2000) & MacAskill, Bykvist, Ord (2020)",
                        narrative = "In everyday life, you face empirical uncertainty ('will it rain?'). Philosophers Ted Lockhart, William MacAskill, Krister Bykvist, and Toby Ord highlight a second, deeper layer: Moral Uncertainty—genuine doubt about WHICH ethical theory is right. Suppose you put 60% credence in rights-based deontology and 40% in utilitarianism, or even a 20% credence that factory-farmed animals carry major moral weight. Moral Uncertainty theory urges 'moral hedging': avoid actions that look catastrophic under any plausible ethical view you take seriously, and favor robust options that score well across multiple traditions.",
                        primarySourceQuote = "We are not only uncertain about the empirical facts of the world; we are also uncertain about what fundamentally matters—about which moral theory is true.",
                        primarySourceAuthor = "William MacAskill, Krister Bykvist & Toby Ord · Moral Uncertainty (2020)",
                        globalContextNote = "Moral hedging quietly mirrors classical Jain Syādvāda (conditional epistemic humility) and precautionary bioethics—taking seriously the risk of grave moral error even when consensus feels comfortable.",
                        proScholarNote = "Moral Uncertainty faces the deep 'intertheoretic value comparison' puzzle (how to compare Kantian wrongness against utilitarian utils on a common scale)—yet even ordinal voting methods ('Borda' or 'My Favorite Theory' checks) dramatically curb ethical fanaticism.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        mythBust = Pair(
                            "Admitting moral uncertainty means slipping into moral relativism or being paralyzed and unable to take a stand.",
                            "Moral uncertainty is compatible with full moral realism: it simply applies rational prudence to our fallible human beliefs—urging courage on clear core wrongs while hedging against fanatical blind spots."
                        ),
                        plainEnglishTakeaway = "Moral Uncertainty applies humble prudence to ethics itself—avoiding choices that look catastrophic under serious rival moral theories."
                    ),
                    StoryCard(
                        id = "phil_eth_c_cap_3",
                        chapterLabel = "CHAPTER III · LIVING WITH MORAL INTEGRITY",
                        heading = "The Four-Lens Toolkit for a Complex World",
                        dateStamp = "Capstone Synthesis · Ethics & Moral Philosophy",
                        narrative = "A mature moral navigator does not treat Aristotle, Kant, Mill, Gilligan, Śāntideva, Confucius, and Ubuntu as rival sports teams—but as complementary lenses exposing different hazards. Ask four disciplined questions before high-stakes choices: (1) Consequences—who gains, who suffers, including animals and future generations? (2) Dignity & Consent—am I using anyone merely as a tool or imposing a burden they could reasonably reject? (3) Care & Relation—who is vulnerable here, and what bonds sustain trust? (4) Character & Humility—what kind of person and society does this habit build?",
                        globalContextNote = "From Athens and Kurukshetra to Qufu, Johannesburg, and modern AI safety labs, humanity's moral story shows that ethical progress begins whenever ordinary people refuse convenient numbness and widen their circle of concern.",
                        proScholarNote = "Combining Wide Reflective Equilibrium, Berlinian Value Pluralism, Aristotelian phronēsis, and Moral Uncertainty equips decision-makers with practical moral clarity—resisting both dogmatic fanaticism and cynical relativism.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Ethics is not a memorized quiz key; it is a lifelong four-lens discipline combining consequences, inviolable dignity, relational care, and humble practical wisdom."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_eth_ch_cap_1",
                        prompt = "Order these milestones in contemporary ethical methodology chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_eth_cap_o1", "John Rawls formalizes Reflective Equilibrium in A Theory of Justice", "1971"),
                            ChronologyEventItem("phil_eth_cap_o2", "Norman Daniels develops Wide Reflective Equilibrium integrating background social and moral theories", "1979"),
                            ChronologyEventItem("phil_eth_cap_o3", "MacAskill, Bykvist, and Ord publish Moral Uncertainty systematizing cross-theory decision-making", "2020")
                        ),
                        historianExplanation = "Rawls's Reflective Equilibrium (1971), Daniels's wide expansion (1979), and MacAskill's Moral Uncertainty (2020) build a rigorous toolkit for ethical decision-making under real-world complexity."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_eth_ch_cap_2",
                        prompt = "Match each capstone moral-navigation tool with its exact function.",
                        pairs = listOf(
                            ConceptPair("phil_eth_cap_m1", "Wide Reflective Equilibrium", "Mutually revising general principles, concrete judgments, and background theories until they cohere"),
                            ConceptPair("phil_eth_cap_m2", "Moral Uncertainty", "Decision-making under genuine doubt about which fundamental ethical theory is correct"),
                            ConceptPair("phil_eth_cap_m3", "Moral Hedging", "Avoiding actions that risk severe wrongdoing under serious ethical views while favoring robust options")
                        ),
                        historianExplanation = "Together these tools empower thoughtful moral action without requiring impossible dogmatic certainty."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_eth_ch_cap_3",
                        prompt = "How does 'Wide Reflective Equilibrium' defend John Rawls's ethical method against the criticism that it merely rationalizes a society's existing prejudices?",
                        excerpt = "Wide Reflective Equilibrium puts considered intuitions in dialogue with competing philosophical theories, global traditions, and empirical science.",
                        options = listOf(
                            "By testing local intuitions against rival philosophical principles, cross-cultural traditions, and empirical facts—forcing biased gut reactions to be revised when they fail scrutiny.",
                            "By declaring that every initial cultural intuition is infallible and can never be questioned.",
                            "By throwing away all human moral intuitions and deriving ethics strictly from pure arithmetic.",
                            "By letting whichever moral theory wins a majority opinion poll decide every case automatically."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Wide Reflective Equilibrium is bidirectionally critical: principles check biased intuitions just as deeply considered judgments check extreme principles.",
                        distractorNudges = mapOf(
                            1 to "Rawls explicitly allows settled principles and background evidence to overturn faulty initial judgments.",
                            2 to "Reflective Equilibrium rejects pure top-down deduction divorced from considered moral experience.",
                            3 to "Majority polls reflect raw consensus, not critically examined coherence across theories and facts."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("A Theory of Justice", "John Rawls (1971 / rev. 1999)", "Classic formulation of Reflective Equilibrium as disciplined moral reasoning."),
                    HistorianSource("Moral Uncertainty", "William MacAskill, Krister Bykvist & Toby Ord (2020)", "Foundational treatise on rational choice when uncertain among ethical theories."),
                    HistorianSource("Justice and Justification: Reflective Equilibrium in Theory and Practice", "Norman Daniels (1996)", "Defends Wide Reflective Equilibrium across bioethics and public policy.")
                )
            )
        )
    )
}

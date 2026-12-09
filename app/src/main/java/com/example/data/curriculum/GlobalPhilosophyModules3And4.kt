package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object GlobalPhilosophyModules3And4 {

    val module3 = HistoricalEra(
        id = "phil_gp_mod3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Islamic, Arabic & Persian Falsafa",
        subtitle = "Reason, Revelation, Causation & Illumination",
        dateRange = "c. 830 – 1640 CE",
        bannerResId = null,
        artifactName = "House of Wisdom Manuscripts, Kitāb al-Shifāʾ & Muqaddimah",
        artifactOrigin = "Baghdad, Isfahan, Cordoba, Tunis & Shiraz · c. 830 – 1640 CE",
        artifactDescription = "From Abbasid Baghdad's Graeco-Arabic translation revolution and Ibn Sīnā's metaphysics of existence to the Al-Ghazālī–Ibn Rushd causation clash, Ibn Khaldūn's sociology, and Mullā Ṣadrā's process ontology.",
        lessons = listOf(
            // ── LESSON 9 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m3_kindi_farabi_house_wisdom",
                eraId = "phil_gp_mod3",
                orderInEra = 1,
                title = "The House of Wisdom: Al-Kindī & Al-Fārābī",
                subtitle = "Graeco-Arabic Translation Movement, Universal Truth & The Virtuous City",
                region = "Islamic & Persian Falsafa",
                dateLabel = "c. 830 – 950 CE · Abbasid Baghdad & Aleppo",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Can philosophical truth belong exclusively to one culture—or must seekers of wisdom welcome rigorous argument wherever it originates?",
                overviewSummary = "Explore Baghdad's Bayt al-Ḥikma translation movement, Al-Kindī's cosmopolitan defense of philosophy, and Al-Fārābī's political metaphysics in The Virtuous City.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_kf_1",
                        chapterLabel = "CHAPTER I · BAGHDAD'S GRAECO-ARABIC TRANSLATION REVOLUTION",
                        heading = "Paper, Multilingual Scholars & The Birth of Falsafa",
                        dateStamp = "Abbasid Baghdad · c. 800 – 900 CE",
                        narrative = "In ninth-century Baghdad, paper technology imported from Central Asia met lavish Abbasid patronage at the House of Wisdom (Bayt al-Ḥikma) and allied scholarly salons. Muslim, Christian, Jewish, and Sabian translators—including master Syriac Christian linguist Ḥunayn ibn Isḥāq—rendered Aristotle, Plato, Galen, Euclid, and Indian mathematical treatises into precise philosophical Arabic. Far from passive copying, this cosmopolitan project launched Falsafa (systematic philosophy) alongside Kalām (rational theology), forging an original technical vocabulary that reshaped science, medicine, and metaphysics from Samarkand to Paris.",
                        primarySourceQuote = "We ought not to be ashamed of appreciating the truth and of acquiring it wherever it comes from, even if it comes from races distant and nations different from us.",
                        primarySourceAuthor = "Al-Kindī · On First Philosophy (Fī al-Falsafa al-Ūlā, c. 850 CE)",
                        globalContextNote = "The exact Arabic terms coined in Baghdad—such as al-jabr (algebra), al-kīmiyāʾ (chemistry), and philosophical renderings of substance and essence—later entered Latin Europe via Toledo and Palermo.",
                        proScholarNote = "Historian Dimitri Gutas demonstrated in Greek Thought, Arabic Culture that the translation movement was a two-century state-and-elite civilizational enterprise driven by practical engineering, astronomy, and interfaith dialectical debate rather than a single romantic library.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        mythBust = Pair(
                            "Medieval Islamic philosophers were merely passive 'librarians' who stored Greek books untouched until Renaissance Europe woke up.",
                            "Falsafa thinkers actively critiqued, revised, and surpassed Aristotle—inventing essence-existence metaphysics, modal logic, optical experiments, occasionalist causation critiques, and historical sociology."
                        ),
                        plainEnglishTakeaway = "Abbasid Baghdad's multilingual translation movement created Falsafa—an original, cosmopolitan philosophical tradition spanning Muslim, Christian, and Jewish thinkers."
                    ),
                    StoryCard(
                        id = "phil_gp_c_kf_2",
                        chapterLabel = "CHAPTER II · AL-KINDĪ: THE PHILOSOPHER OF THE ARABS",
                        heading = "Harmonizing Rational Proof with Sacred Scripture",
                        dateStamp = "Baghdad · Yaʿqūb ibn Isḥāq al-Kindī (c. 801 – 873 CE)",
                        narrative = "Known as 'the Philosopher of the Arabs,' polymath Al-Kindī wrote over two hundred treatises spanning metaphysics, cryptanalysis (inventing frequency analysis to crack ciphers!), optics, and music theory. Facing conservative critics who branded Greek logic alien, Al-Kindī countered in On First Philosophy that truth never depends on the birthplace of its speaker. Using mathematical finitude arguments—showing an actually infinite past time is logically impossible—he defended creation in time rationally, proving philosophy and revelation investigate the same reality through complementary methods.",
                        primarySourceQuote = "For the seeker of truth nothing takes precedence over the truth; nor is the truth diminished by the one who speaks it or conveys it.",
                        primarySourceAuthor = "Al-Kindī · On First Philosophy, Chapter I (c. 850 CE)",
                        globalContextNote = "Al-Kindī's mathematical argument against an actual past infinity drew on Alexandrian Christian philosopher John Philoponus and directly shaped the medieval Kalām Cosmological Argument still debated in analytic philosophy today.",
                        proScholarNote = "Unlike later Aristotelians who accepted an eternal universe, Al-Kindī bridged Falsafa with Muʿtazilite Kalām by defending temporal creation ex nihilo through strict geometric proofs that finite magnitudes cannot be traversed in infinite steps.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Al-Kindī defended intellectual cosmopolitanism—insisting truth belongs to whoever argues well, regardless of language, faith, or geography."
                    ),
                    StoryCard(
                        id = "phil_gp_c_kf_3",
                        chapterLabel = "CHAPTER III · AL-FĀRĀBĪ'S VIRTUOUS CITY",
                        heading = "The Second Teacher Unites Logic, Cosmology & Civic Ethics",
                        dateStamp = "Baghdad, Damascus & Aleppo · Abū Naṣr al-Fārābī (c. 872 – 950 CE)",
                        narrative = "Central Asian thinker Al-Fārābī mastered Aristotelian logic so completely that posterity named him 'The Second Teacher' (after Aristotle himself). In The Opinions of the Citizens of the Virtuous City (al-Madīna al-Fāḍila), Al-Fārābī fused Plato's Republic with Islamic political ethics: humans cannot achieve intellectual or moral flourishing alone—we need cooperative cities oriented toward shared happiness (saʿāda). Crucially, he framed philosophy and religion as twin expressions of one truth: philosophy proves universal realities through demonstrative logic, while prophetic religion translates those exact truths into vivid symbols accessible to every citizen.",
                        primarySourceQuote = "In order to preserve himself and attain his highest perfection, every human being is by nature in need of many things which he cannot provide all by himself; hence he needs a community of cooperative citizens.",
                        primarySourceAuthor = "Al-Fārābī · On the Perfect State (al-Madīna al-Fāḍila, c. 945 CE)",
                        globalContextNote = "Al-Fārābī's typology of 'ignorant cities'—obsessed solely with wealth, military honor, or raw pleasure—influenced Jewish philosopher Maimonides, Ibn Rushd, and modern communitarian political theory.",
                        proScholarNote = "Al-Fārābī's Book of Letters (Kitāb al-Ḥurūf) pioneered comparative philosophy of language, analyzing how grammatical structures in Greek and Arabic shape—without imprisoning—universal logical categories.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Al-Fārābī framed politics as collective flourishing—seeing philosophy as demonstrative proof and religion as its imaginative civic translation."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_kf_1",
                        prompt = "Order these foundational milestones of early Arabic Falsafa chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_kf_o1", "Abbasid patrons launch the Graeco-Arabic translation movement in Baghdad", "c. 800 – 830 CE"),
                            ChronologyEventItem("phil_gp_kf_o2", "Al-Kindī composes On First Philosophy defending universal philosophical truth", "c. 850 CE"),
                            ChronologyEventItem("phil_gp_kf_o3", "Al-Fārābī writes The Virtuous City uniting logic, cosmology, and civic ethics", "c. 945 CE")
                        ),
                        historianExplanation = "Within a single century, Baghdad's translation enterprise matured into Al-Kindī's cosmopolitan metaphysics and Al-Fārābī's systematic political philosophy."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_kf_2",
                        prompt = "Match each foundational Islamic philosophical concept to its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_kf_m1", "Falsafa", "Systematic Arabic and Persian philosophy synthesizing Greek logic with original Islamic metaphysics and science"),
                            ConceptPair("phil_gp_kf_m2", "Kalām", "Rational Islamic dialectical theology analyzing creation, divine attributes, and human free will"),
                            ConceptPair("phil_gp_kf_m3", "Al-Madīna al-Fāḍila", "Al-Fārābī's Virtuous City organized around cooperative moral and intellectual flourishing (saʿāda)")
                        ),
                        historianExplanation = "Distinguishing Falsafa, Kalām, and Al-Fārābī's political thought clarifies the institutional landscape of classical Islamic intellectual life."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_kf_3",
                        prompt = "What philosophical principle does Al-Kindī establish in the preface of On First Philosophy?",
                        excerpt = "\"We ought not to be ashamed of appreciating the truth and of acquiring it wherever it comes from, even if it comes from races distant and nations different from us.\"",
                        options = listOf(
                            "Truth is evaluated by rational demonstration rather than cultural origin, obligating philosophers to learn critically from earlier civilizations while building further upon them.",
                            "Scholars must uncritically accept every ancient Greek claim without ever testing or correcting it.",
                            "Religious scripture should be replaced entirely by ancient Greek mythology.",
                            "Philosophical knowledge can only emerge inside a single isolated language and nation."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Al-Kindī rejected cultural chauvinism in both directions—insisting truth transcends borders while actively correcting Aristotle whenever mathematical proof demanded it.",
                        distractorNudges = mapOf(
                            1 to "Al-Kindī explicitly rejected Aristotle's eternity of the world, proving he evaluated Greek arguments critically rather than blindly.",
                            2 to "Al-Kindī sought harmony between rational metaphysics and Islamic monotheism, never replacing scripture with Greek myth.",
                            3 to "That is the exact insular prejudice Al-Kindī was refuting in ninth-century Baghdad."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Philosophy in the Islamic World", "Peter Adamson", "Accessible, rigorous narrative covering Al-Kindī, Al-Fārābī, and the Baghdad translation movement."),
                    HistorianSource("Al-Farabi on the Perfect State", "Richard Walzer (trans.)", "Critical Arabic-English edition of al-Madīna al-Fāḍila.")
                )
            ),

            // ── LESSON 10 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m3_ibn_sina_metaphysics",
                eraId = "phil_gp_mod3",
                orderInEra = 2,
                title = "Ibn Sīnā (Avicenna): Essence, Existence & The Necessary Being",
                subtitle = "Kitāb al-Shifāʾ, Māhiyyah vs. Wujūd, Wājib al-Wujūd & Modal Logic",
                region = "Islamic & Persian Falsafa",
                dateLabel = "980 – 1037 CE · Bukhara, Rayy & Isfahan",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Can you know completely WHAT a phoenix or a triangle is—without knowing whether it actually EXISTS—and what does that gap reveal about the universe?",
                overviewSummary = "Examine Ibn Sīnā's transformative breakthrough in Kitāb al-Shifāʾ: separating essence from existence, proving the Necessary Existent (Wājib al-Wujūd), and reshaping medieval global philosophy.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_is_1",
                        chapterLabel = "CHAPTER I · ESSENCE (MĀHIYYAH) VS. EXISTENCE (WUJŪD)",
                        heading = "A Conceptual Split That Rewrote Global Metaphysics",
                        dateStamp = "Persia · Ibn Sīnā (980 – 1037 CE)",
                        narrative = "Physician, court vizier, and philosophical titan Ibn Sīnā (Latinized as Avicenna) composed his sprawling encyclopedia Kitāb al-Shifāʾ ('The Healing')—often while riding on military campaigns or imprisoned in a fortress! His revolutionary breakthrough split every finite thing into two distinct dimensions: its Essence (māhiyyah—WHAT a thing is, such as 'three-sided polygon' or 'horse') and its Existence (wujūd—THAT it actually exists). You can completely understand a unicorn's or a cedar tree's definition without knowing whether any exists right now. Therefore, existence is not built into any finite thing's essence—it must be conferred from outside.",
                        primarySourceQuote = "The notions of 'the existent,' 'the thing,' and 'the necessary' are impressed in the soul in a primary way—not acquired from things better known than themselves.",
                        primarySourceAuthor = "Ibn Sīnā · Kitāb al-Shifāʾ (The Metaphysics of the Healing, I.5, c. 1027 CE)",
                        globalContextNote = "Ibn Sīnā's medical textbook The Canon of Medicine served as Europe's standard university curriculum until the seventeenth century, while his essence–existence distinction became the backbone of Thomas Aquinas's De Ente et Essentia.",
                        proScholarNote = "Ibn Sīnā famously formulated 'horseness is just horseness' (equinitas est tantum equinitas): an essence in itself is neither universal nor particular, neither mental nor physical—resolving the Problem of Universals centuries before Duns Scotus adopted his 'common nature.'",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Ibn Sīnā proved that WHAT a finite thing is (essence) never guarantees THAT it exists (existence)—making every ordinary object radically contingent."
                    ),
                    StoryCard(
                        id = "phil_gp_c_is_2",
                        chapterLabel = "CHAPTER II · THE NECESSARY EXISTENT (WĀJIB AL-WUJŪD)",
                        heading = "The Proof of the Truthful (Burhān al-Ṣiddīqīn)",
                        dateStamp = "Isfahan · Al-Ishārāt wa-l-Tanbīhāt (c. 1030 CE)",
                        narrative = "From essence and existence, Ibn Sīnā built his celebrated Proof of the Truthful (Burhān al-Ṣiddīqīn)—a purely metaphysical argument requiring zero assumptions about whether the universe began in time! Every finite thing is 'contingent in itself' (mumkin al-wujūd): it could exist or not exist, so its actual existence depends on an external cause. Even an infinite chain of contingent things remains contingent as a whole! To explain why anything exists at all, reality must terminate in a single Necessary Existent in itself (Wājib al-Wujūd)—a being whose very essence IS pure existence.",
                        primarySourceQuote = "Consider the entire aggregate of contingent existents: whether finite or infinite, it requires an external cause whose existence is necessary through itself.",
                        primarySourceAuthor = "Ibn Sīnā · Remarks and Admonitions (Al-Ishārāt, Class IV, c. 1030 CE)",
                        globalContextNote = "Avicenna's modal proof directly inspired Jewish philosopher Moses Maimonides, Christian Scholastic Thomas Aquinas's Third Way, and G. W. Leibniz's Principle of Sufficient Reason.",
                        proScholarNote = "Notice the razor-sharp elegance of Ibn Sīnā's 'sustaining cause' model: unlike a builder who walks away after constructing a house, Wājib al-Wujūd continuously sustains contingent reality at every instant—so even an eternal universe still depends completely on it.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Ibn Sīnā's argument for a Necessary Existent fails if modern physics shows the cosmos had no temporal beginning.",
                            "Ibn Sīnā explicitly designed the Proof of the Truthful to work EVEN IF the universe is infinitely old—arguing about simultaneous ontological dependence (contingency vs. necessity), not merely the first tick of a clock."
                        ),
                        plainEnglishTakeaway = "Ibn Sīnā moved beyond 'first-event' arguments to show that an aggregate of contingent realities requires a self-sufficient Necessary Existent (Wājib al-Wujūd)."
                    ),
                    StoryCard(
                        id = "phil_gp_c_is_3",
                        chapterLabel = "CHAPTER III · MODAL LOGIC & GLOBAL TRANSFORMATION",
                        heading = "Reinventing Logic and Shaping Three Faith Traditions",
                        dateStamp = "Persia, Cairo, Cordoba & Paris · 11th – 14th Centuries",
                        narrative = "Avicenna did not merely inherit Aristotle's syllogistic logic—he overhauled it. Developing a sophisticated temporal and modal logic analyzing 'always,' 'sometimes,' and 'necessarily,' Ibn Sīnā distinguished between de re and de dicto necessity and mapped conditional hypothetical syllogisms systematically. Across the Islamic world, his synthesis became the standard curriculum—even his fiercest critics like Al-Ghazālī and Fakhr al-Dīn al-Rāzī adopted Avicennan logic! Translated into Latin in twelfth-century Toledo, Avicenna reshaped European metaphysics, psychology, and logic across Oxford, Paris, and Padua.",
                        primarySourceQuote = "Logic is the canonical instrument which, when properly observed, protects the mind from erring in its thoughts.",
                        primarySourceAuthor = "Ibn Sīnā · Al-Ishārāt wa-l-Tanbīhāt (Logic Prologue, c. 1030 CE)",
                        globalContextNote = "Contemporary logicians (like Tony Street and Paul Thom) recognize Ibn Sīnā's temporal-modal syllogistic as one of the most original formal logical systems created between Aristotle and Gottlob Frege.",
                        proScholarNote = "Historian Robert Wisnovsky showed how Ibn Sīnā fused Aristotelian and Neoplatonic concepts with Kalām's concept of 'thingness' (shayʾiyya)—creating a shared post-Avicennan philosophical language that dominated madrasas for eight centuries.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        plainEnglishTakeaway = "Ibn Sīnā's innovations in essence–existence metaphysics and temporal modal logic became the shared analytical engine of medieval Islamic, Jewish, and Christian philosophy."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_is_1",
                        prompt = "Order these milestones in Avicennan metaphysics and its global transmission chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_is_o1", "Ibn Sīnā composes Kitāb al-Shifāʾ separating essence from existence", "c. 1020 – 1027 CE"),
                            ChronologyEventItem("phil_gp_is_o2", "Ibn Sīnā refines the Proof of the Truthful in Remarks and Admonitions", "c. 1030 CE"),
                            ChronologyEventItem("phil_gp_is_o3", "Toledo translators render Avicenna's Metaphysics into Latin", "c. 1150 – 1170 CE"),
                            ChronologyEventItem("phil_gp_is_o4", "Thomas Aquinas adopts Avicenna's essence–existence split in De Ente et Essentia", "c. 1254 CE")
                        ),
                        historianExplanation = "Avicenna's eleventh-century Persian breakthroughs traveled rapidly into Arabic theology, Jewish philosophy, and Latin Scholasticism."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_is_2",
                        prompt = "Match each Avicennan metaphysical term with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_is_m1", "Māhiyyah (Essence)", "WHAT a thing is—its defining nature, which does not by itself guarantee actual existence"),
                            ConceptPair("phil_gp_is_m2", "Mumkin al-Wujūd", "A contingent existent whose essence is neutral between existing and not existing, requiring an external cause"),
                            ConceptPair("phil_gp_is_m3", "Wājib al-Wujūd", "The Necessary Existent in itself—the unique reality whose very essence IS pure existence")
                        ),
                        historianExplanation = "Avicenna's triad of essence, contingency, and necessity laid the foundation for centuries of modal metaphysics."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_is_3",
                        prompt = "Why does Ibn Sīnā emphasize 'whether finite or infinite' in his Proof of the Truthful?",
                        excerpt = "\"Consider the entire aggregate of contingent existents: whether finite or infinite, it requires an external cause whose existence is necessary through itself.\"",
                        options = listOf(
                            "Even an infinitely long chain of contingent things lacks its own sufficient explanation for existing, so ontological dependence still points to a self-existent Necessary Being.",
                            "Because Ibn Sīnā believed an infinite regress of contingent causes is perfectly self-explanatory with no outside ground needed.",
                            "Because Ibn Sīnā rejected the existence of contingent physical objects altogether.",
                            "Because Ibn Sīnā was arguing solely about measuring the exact calendar age of the earth."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Avicenna's modal brilliance lay in separating temporal beginnings from ontological dependence: a chain of borrowed existence still needs a non-borrowed source even if it stretches infinitely backward.",
                        distractorNudges = mapOf(
                            1 to "Avicenna argued the exact opposite: adding infinitely many contingent links never turns contingency into self-sufficiency.",
                            2 to "Kitāb al-Shifāʾ studies contingent physical bodies extensively in physics, biology, and medicine.",
                            3 to "Avicenna deliberately avoided relying on a temporal beginning—that was Al-Kindī's and Al-Ghazālī's Kalām approach."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Avicenna (Great Medieval Thinkers)", "Jon McGinnis", "Clear, authoritative study of Ibn Sīnā's metaphysics, modal logic, and physics."),
                    HistorianSource("The Metaphysics of The Healing", "Michael E. Marmura (trans.)", "Standard parallel Arabic-English edition of Kitāb al-Shifāʾ.")
                )
            ),

            // ── LESSON 11 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m3_ghazali_ibn_rushd",
                eraId = "phil_gp_mod3",
                orderInEra = 3,
                title = "Al-Ghazālī vs. Ibn Rushd (Averroes): Causation & Reason",
                subtitle = "Tahāfut al-Falāsifa, Fire & Cotton Occasionalism & The Decisive Treatise",
                region = "Islamic & Persian Falsafa",
                dateLabel = "1095 – 1198 CE · Baghdad, Nishapur & Cordoba",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When fire touches dry cotton and it bursts into flame, do you actually SEE a necessary causal force—or only one event happening right beside another?",
                overviewSummary = "Witness medieval philosophy's most famous intellectual duel: Al-Ghazālī's devastating skeptical critique of necessary causation versus Ibn Rushd's defense of demonstrative reason and scientific intelligibility.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_gr_1",
                        chapterLabel = "CHAPTER I · AL-GHAZĀLĪ'S FIRE AND COTTON ARGUMENT",
                        heading = "Puncturing Necessary Causation Six Centuries Before Hume",
                        dateStamp = "Baghdad · Abū Ḥāmid al-Ghazālī (1058 – 1111 CE)",
                        narrative = "After mastering Avicenna's system so thoroughly that his summary (Intentions of the Philosophers) fooled Latin readers into thinking he was an Avicennan, jurist-philosopher Al-Ghazālī struck back in 1095 with The Incoherence of the Philosophers (Tahāfut al-Falāsifa). In his legendary Seventeenth Discussion, Al-Ghazālī challenged natural necessity: when fire touches cotton, observation shows burning happens WITH fire—never BY fire! No logical contradiction arises if fire touches cotton without burning. Defending Ashʿarite Occasionalism, Al-Ghazālī argued God directly creates regular habits (ʿāda) at every instant—making both science predictable and miracles logically coherent.",
                        primarySourceQuote = "The connection between what is habitually believed to be a cause and what is habitually believed to be an effect is not necessary, according to us. Observation proves only simultaneity, not causation.",
                        primarySourceAuthor = "Al-Ghazālī · The Incoherence of the Philosophers, Discussion 17 (1095 CE)",
                        globalContextNote = "Al-Ghazālī's exact distinction between observed regular succession and unseen necessary connection anticipates Nicolas Malebranche's European occasionalism and David Hume's 1748 billiard-ball critique by 650 years.",
                        proScholarNote = "Crucially, Al-Ghazālī was NEVER anti-logic or anti-mathematics: in his autobiography Deliverance from Error, he warmly endorsed logic, geometry, and astronomy as indispensable tools—attacking only twenty specific metaphysical doctrines of Falsafa he judged unproven.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Al-Ghazālī killed philosophy and science in the Islamic world by declaring logic sinful.",
                            "Al-Ghazālī championed formal logic as mandatory for Islamic jurists and sparked a golden age of post-Avicennan philosophical theology—logic and astronomy flourished for centuries across Persia, Egypt, and Central Asia."
                        ),
                        plainEnglishTakeaway = "Al-Ghazālī separated observed correlation from unseen necessity—arguing fire burning cotton reflects habitual order rather than logically unbreakable force."
                    ),
                    StoryCard(
                        id = "phil_gp_c_gr_2",
                        chapterLabel = "CHAPTER II · IBN RUSHD'S COUNTERSTRIKE FROM CORDOBA",
                        heading = "The Incoherence of the Incoherence & Defending Natural Natures",
                        dateStamp = "Cordoba & Marrakesh · Ibn Rushd / Averroes (1126 – 1198 CE)",
                        narrative = "Eighty-five years later in Andalusian Cordoba, chief judge, physician, and premier Aristotle commentator Ibn Rushd (known across Europe simply as 'The Commentator,' Averroes) answered Al-Ghazālī point by point in The Incoherence of the Incoherence (Tahāfut al-Tahāfut). Deny real inherent causal powers in things, Ibn Rushd warned, and human knowledge collapses into madness! If fire had no genuine nature to burn and bread no real nature to nourish, every object could instantly turn into anything else, words would lose stable definitions, and rational science—and even knowing God through nature's order—would be destroyed.",
                        primarySourceQuote = "Denial of cause implies the denial of knowledge, and denial of knowledge implies that nothing in this world can be really known.",
                        primarySourceAuthor = "Ibn Rushd (Averroes) · The Incoherence of the Incoherence, Discussion 17 (c. 1180 CE)",
                        globalContextNote = "Ibn Rushd's encyclopedic Aristotle commentaries ignited the thirteenth-century Latin Averroism movement at the University of Paris—prompting intense debates with Thomas Aquinas and shaping modern European secular rationalism.",
                        proScholarNote = "Ibn Rushd cleverly flipped Al-Ghazālī's own theological premise: stripping creatures of real secondary causal agency does not exalt divine wisdom—an architect who designs self-functioning, lawful instruments displays GREATER wisdom than one who must manually push every gear.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Ibn Rushd defended inherent natural causation—arguing that without stable causal natures, reliable language, science, and rational wisdom all collapse."
                    ),
                    StoryCard(
                        id = "phil_gp_c_gr_3",
                        chapterLabel = "CHAPTER III · THE DECISIVE TREATISE: TRUTH CANNOT CONTRADICT TRUTH",
                        heading = "A Legal Ruling Making Philosophy an Intellectual Duty",
                        dateStamp = "Al-Andalus · Faṣl al-Maqāl (c. 1179 CE)",
                        narrative = "Writing as a master Islamic jurist (qāḍī) as well as philosopher, Ibn Rushd issued one of intellectual history's boldest manifestos: The Decisive Treatise (Faṣl al-Maqāl). Using Islamic jurisprudence itself, he ruled that philosophical inquiry into the cosmos is legally encouraged—even obligatory for those with analytical training! Because 'truth does not oppose truth, but agrees with and bears witness to it,' whenever demonstrative scientific proof appears to clash with a literal scriptural image, the text must be interpreted allegorically (taʾwīl). Reason and revelation are milk-sisters nursing from the same truth.",
                        primarySourceQuote = "Truth does not oppose truth; rather, it agrees with and bears witness to it.",
                        primarySourceAuthor = "Ibn Rushd (Averroes) · The Decisive Treatise (Faṣl al-Maqāl, c. 1179 CE)",
                        globalContextNote = "Ibn Rushd's harmony principle directly mirrors Galileo Galilei's 1615 Letter to the Grand Duchess Christina arguing that the Book of Nature and the Book of Scripture can never genuinely contradict one another.",
                        proScholarNote = "Medieval Latin critics falsely accused Averroes of teaching 'Double Truth' (that something can be true in philosophy yet false in theology); in reality, Faṣl al-Maqāl fiercely insists there is only ONE unified truth grasped at three rhetorical, dialectical, and demonstrative levels.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "In The Decisive Treatise, Ibn Rushd proved that demonstrative reason and scripture cannot conflict—insisting 'truth does not oppose truth.'"
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_gr_1",
                        prompt = "Order these milestones in the Al-Ghazālī vs. Ibn Rushd debate chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_gr_o1", "Al-Ghazālī writes The Incoherence of the Philosophers critiquing necessary causation", "1095 CE"),
                            ChronologyEventItem("phil_gp_gr_o2", "Ibn Rushd issues The Decisive Treatise defending philosophical inquiry under Islamic law", "c. 1179 CE"),
                            ChronologyEventItem("phil_gp_gr_o3", "Ibn Rushd publishes The Incoherence of the Incoherence answering Al-Ghazālī", "c. 1180 CE"),
                            ChronologyEventItem("phil_gp_gr_o4", "Latin Averroism sparks University of Paris debates over reason and Aristotle", "c. 1250 – 1277 CE")
                        ),
                        historianExplanation = "Spanning Baghdad, Cordoba, and Paris, this clash framed debates over causation, science, and faith across two civilizations."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_gr_2",
                        prompt = "Match each concept from the causation debate with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_gr_m1", "Occasionalism (Al-Ghazālī)", "The view that natural events occur together by God's consistent habit (ʿāda) rather than logically unbreakable force inside fire itself"),
                            ConceptPair("phil_gp_gr_m2", "Natural Causal Natures (Ibn Rushd)", "The Aristotelian thesis that substances possess real inherent causal powers indispensable for stable knowledge"),
                            ConceptPair("phil_gp_gr_m3", "Allegorical Interpretation (Taʾwīl)", "Ibn Rushd's principle of reading scriptural passages figuratively whenever strict demonstrative proof requires it")
                        ),
                        historianExplanation = "Together these concepts show both thinkers operating at peak analytical sophistication rather than blind faith versus atheism."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_gr_3",
                        prompt = "What epistemic crisis does Ibn Rushd claim follows from Al-Ghazālī's rejection of inherent natural causes?",
                        excerpt = "\"Denial of cause implies the denial of knowledge, and denial of knowledge implies that nothing in this world can be really known.\"",
                        options = listOf(
                            "Because knowing what a thing IS depends on knowing its stable characteristic actions (like fire burning), stripping objects of real causal natures makes definitions and empirical science impossible.",
                            "Because human beings cannot perceive sensory colors unless every event happens by blind chance.",
                            "Because Ibn Rushd believed God has zero role in sustaining the cosmos.",
                            "Because formal syllogistic logic forbids studying fire, cotton, or physical nature."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Ibn Rushd anchored epistemology in stable causal essences: if 'fire' has no real power to burn, the word 'fire' loses its distinct meaning and scientific prediction loses rational grounding.",
                        distractorNudges = mapOf(
                            1 to "Ibn Rushd rejected blind chance; he argued stable natural natures make reliable perception and science possible.",
                            2 to "Ibn Rushd remained a devout monotheist and chief qāḍī who saw lawful secondary causes as the highest expression of divine wisdom.",
                            3 to "Ibn Rushd's Aristotelian method explicitly relies on syllogistic demonstration grounded in natural science."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Incoherence of the Philosophers", "Al-Ghazālī (Michael E. Marmura, trans.)", "Definitive translation of Tahāfut al-Falāsifa including the Seventeenth Discussion."),
                    HistorianSource("Decisive Treatise and Epistle Dedicatory", "Averroes (Charles E. Butterworth, trans.)", "Authoritative bilingual edition of Faṣl al-Maqāl.")
                )
            ),

            // ── LESSON 12 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m3_ibn_khaldun_mulla_sadra",
                eraId = "phil_gp_mod3",
                orderInEra = 4,
                title = "Ibn Khaldūn & Mullā Ṣadrā: Social Cycles & Transcendent Being",
                subtitle = "Muqaddimah, ʿAṣabiyyah, Suhrawardī's Ishrāq & Primacy of Existence",
                region = "Islamic & Persian Falsafa",
                dateLabel = "1186 – 1640 CE · Aleppo, Tunis, Cairo & Shiraz",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Why do great empires inevitably decay from within—and what if physical reality itself is not static blocks, but continuous existence in motion?",
                overviewSummary = "Explore post-classical Islamic philosophy's twin summits: Ibn Khaldūn's science of civilization (ʿAṣabiyyah) in the Muqaddimah and Persian Illuminationism culminating in Mullā Ṣadrā's Primacy of Existence and Substantial Motion.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_km_1",
                        chapterLabel = "CHAPTER I · IBN KHALDŪN'S MUQADDIMAH & ʿAṢABIYYAH",
                        heading = "Inventing Philosophy of History and Sociology",
                        dateStamp = "Qalʿat Ibn Salāma & Cairo · Ibn Khaldūn (1332 – 1406 CE)",
                        narrative = "Retreating from North African court intrigues in 1377, Tunisian jurist-historian Ibn Khaldūn wrote the Muqaddimah ('Introduction')—founding 'the science of human civilization' (ʿilm al-ʿumrān), centuries before Auguste Comte coined 'sociology.' Rejecting gullible chronicle-copying, Ibn Khaldūn argued history follows structural social laws driven by ʿAṣabiyyah—group solidarity and social cohesion. Hardy frontier communities forged in scarcity possess fierce ʿAṣabiyyah, enabling them to conquer wealthy, complacent urban dynasties. Yet urban luxury gradually dissolves the conquerors' solidarity over three to four generations, inviting taxation crises and renewal by a fresh cohesive group.",
                        primarySourceQuote = "History is a discipline widely cultivated among nations, yet its inner meaning involves speculation and an attempt to get at the truth—subtle explanation of the causes and origins of existing things.",
                        primarySourceAuthor = "Ibn Khaldūn · The Muqaddimah, Introduction (1377 CE)",
                        globalContextNote = "Ibn Khaldūn also formulated an early fiscal curve showing how excessive tax rates crush economic incentive and shrink state revenue—cited by modern economists and historians from Arnold Toynbee to Ernest Gellner.",
                        proScholarNote = "Ibn Khaldūn distinguished 'surface history' (dates and kings) from 'inner history' (demonstrative social science grounded in geography, climate, division of labor, and group solidarity)—applying Aristotelian causal analysis to human societies.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Ibn Khaldūn transformed history into social science, showing how group cohesion (ʿAṣabiyyah) drives the rise and generational decay of civilizations."
                    ),
                    StoryCard(
                        id = "phil_gp_c_km_2",
                        chapterLabel = "CHAPTER II · SUHRAWARDĪ'S PHILOSOPHY OF ILLUMINATION (ISHRĀQ)",
                        heading = "Knowledge by Presence and Degrees of Living Light",
                        dateStamp = "Persia & Aleppo · Shihāb al-Dīn al-Suhrawardī (1154 – 1191 CE)",
                        narrative = "Meanwhile, in the eastern Islamic world, philosophy did NOT end after Ibn Rushd—it entered a blazing Persian renaissance! Executed at thirty-six in Aleppo, visionary logician Shihāb al-Dīn al-Suhrawardī launched Ishrāq ('Philosophy of Illumination'). Challenging pure textbook definitions, Suhrawardī introduced 'Knowledge by Presence' (ʿilm ḥuḍūrī): you do not know your own pain or self-awareness through an indirect mental representation—you know it immediately by luminous presence! Reality itself, he argued, is a continuous hierarchy of Light (Nūr) varying in intensity rather than rigid Aristotelian boxes.",
                        primarySourceQuote = "Nothing is more evident than light; whatever requires no definition to be known is light itself, and the self knows its own essence by immediate luminous presence.",
                        primarySourceAuthor = "Suhrawardī · The Philosophy of Illumination (Ḥikmat al-Ishrāq, 1186 CE)",
                        globalContextNote = "Suhrawardī's 'Knowledge by Presence' anticipates modern analytic epistemology's concept of direct acquaintance (Bertrand Russell) and non-representational self-awareness in phenomenology.",
                        proScholarNote = "Suhrawardī simultaneously simplified Avicenna's modal logic into a single universal affirmative modal proposition while defending 'Primacy of Essence' (aṣālat al-māhiyyah)—setting up Mullā Ṣadrā's great metaphysical reversal four centuries later.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Islamic philosophy died completely in 1198 with the death of Ibn Rushd in Spain.",
                            "While Arabic Falsafa waned in Iberia, post-classical Islamic philosophy flourished for centuries across Persia, Anatolia, Central Asia, and Mughal India—culminating in the School of Isfahan and Mullā Ṣadrā."
                        ),
                        plainEnglishTakeaway = "Suhrawardī's Illuminationism recast ontology as graded Light and introduced Knowledge by Presence—immediate awareness prior to conceptual labels."
                    ),
                    StoryCard(
                        id = "phil_gp_c_km_3",
                        chapterLabel = "CHAPTER III · MULLĀ ṢADRĀ'S PRIMACY OF EXISTENCE & SUBSTANTIAL MOTION",
                        heading = "Existence Comes First—and Reality Flows Without Pause",
                        dateStamp = "Isfahan & Shiraz, Safavid Persia · Mullā Ṣadrā (c. 1571 – 1640 CE)",
                        narrative = "In Safavid Isfahan—contemporaneous with Descartes in Europe—Ṣadr al-Dīn al-Shīrāzī (Mullā Ṣadrā) fused Avicennan reason, Suhrawardī's Illumination, and Sufi insight into Transcendent Theosophy (al-Ḥikma al-Mutaʿāliya) in his monumental Four Journeys (al-Asfār al-Arbaʿa). Reversing Suhrawardī, Ṣadrā proclaimed Aṣālat al-Wujūd ('Primacy of Existence'): dynamic existence itself is concrete reality, while static essences are merely mental snapshots sliced out of it! Even bolder was his 'Substantial Motion' (al-ḥaraka al-jawhariyya): against Aristotle's claim that only surface qualities change, Ṣadrā argued the very substance of the physical cosmos is continuously evolving in fluid becoming.",
                        primarySourceQuote = "Existence is the sole concrete reality, graded in intensity from weak to luminous; essences are merely mental boundaries abstracted from its ceaseless flow.",
                        primarySourceAuthor = "Mullā Ṣadrā · The Four Intellectual Journeys (Al-Asfār al-Arbaʿa, c. 1628 CE)",
                        globalContextNote = "Mullā Ṣadrā's Primacy of Existence and Substantial Motion anticipate Alfred North Whitehead's twentieth-century Process Philosophy and Martin Heidegger's focus on Being (Sein) by three hundred years.",
                        proScholarNote = "Mullā Ṣadrā's doctrine of Tashkīk al-Wujūd ('gradation of existence') solved the age-old One-and-Many paradox by showing reality is simultaneously unified as existence yet genuinely plural in intensity—like sunlight shining at different brightnesses.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Mullā Ṣadrā flipped classical metaphysics by putting dynamic Existence ahead of fixed Essence—conceiving the cosmos as continuous Substantial Motion."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_km_1",
                        prompt = "Order these post-classical Islamic philosophical milestones chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_km_o1", "Suhrawardī completes The Philosophy of Illumination (Ishrāq) in Aleppo", "1186 CE"),
                            ChronologyEventItem("phil_gp_km_o2", "Ibn Khaldūn drafts the Muqaddimah founding the science of civilization", "1377 CE"),
                            ChronologyEventItem("phil_gp_km_o3", "Mullā Ṣadrā synthesizes Primacy of Existence and Substantial Motion in Safavid Persia", "c. 1628 CE")
                        ),
                        historianExplanation = "Across nearly five centuries after Ibn Rushd, Islamic thought produced Illuminationism, historical sociology, and dynamic process ontology."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_km_2",
                        prompt = "Match each post-classical Islamic concept with its exact definition.",
                        pairs = listOf(
                            ConceptPair("phil_gp_km_m1", "ʿAṣabiyyah (Ibn Khaldūn)", "Group solidarity and social cohesion driving the rise and generational cycle of dynasties"),
                            ConceptPair("phil_gp_km_m2", "Knowledge by Presence (Suhrawardī)", "Direct, unmediated self-awareness requiring no intervening mental representation"),
                            ConceptPair("phil_gp_km_m3", "Substantial Motion (Mullā Ṣadrā)", "The thesis that physical substance itself—not merely surface accidents—undergoes continuous dynamic transformation")
                        ),
                        historianExplanation = "Ibn Khaldūn, Suhrawardī, and Mullā Ṣadrā prove post-classical Islamic philosophy innovated boldly in sociology, epistemology, and process metaphysics."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_km_3",
                        prompt = "How does Mullā Ṣadrā's doctrine of Aṣālat al-Wujūd ('Primacy of Existence') invert earlier essentialist metaphysics?",
                        excerpt = "\"Existence is the sole concrete reality, graded in intensity from weak to luminous; essences are merely mental boundaries abstracted from its ceaseless flow.\"",
                        options = listOf(
                            "Dynamic, graded existence is what is fundamentally real outside the mind, while fixed essences (like 'tree-ness' or 'stone-ness') are secondary conceptual outlines drawn around its varying intensities.",
                            "Static essences exist eternally in a heavenly vault while concrete existence is a meaningless verbal illusion.",
                            "Physical matter never undergoes real change and remains frozen identically across time.",
                            "Human minds are incapable of abstracting concepts from living experience."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Mullā Ṣadrā broke with both Aristotle's static substances and Suhrawardī's primacy of essence—making graded, flowing existence the living engine of reality.",
                        distractorNudges = mapOf(
                            1 to "That describes the Primacy of Essence (aṣālat al-māhiyyah) that Mullā Ṣadrā explicitly reversed.",
                            2 to "Mullā Ṣadrā's Substantial Motion insists the exact opposite: even core physical substance is in perpetual transformation.",
                            3 to "Ṣadrā explains that essences ARE real mental abstractions—just secondary to dynamic existence."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Muqaddimah: An Introduction to History", "Ibn Khaldūn (Franz Rosenthal, trans.)", "Landmark abridged and unabridged translation of Ibn Khaldūn's sociology of civilization."),
                    HistorianSource("Mullā Ṣadrā and Metaphysics", "Sajjad H. Rizvi", "Definitive modern study of Aṣālat al-Wujūd, gradation of being, and Substantial Motion.")
                )
            )
        )
    )

    val module4 = HistoricalEra(
        id = "phil_gp_mod4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "African, Latin American & Indigenous Philosophies",
        subtitle = "Relational Ontologies, Decolonial Critique & World Philosophy",
        dateRange = "c. 1500 – Present",
        bannerResId = null,
        artifactName = "Zera Yacob's Hatata, Sor Juana's Respuesta & Teotl Codex",
        artifactOrigin = "Aksum, Mexico City, Accra, Nairobi, Andes & Global Philosophy · c. 1500 – Present",
        artifactDescription = "Expanding world philosophy beyond Eurasian canons—from seventeenth-century Ethiopian rationalism and Mexican feminist epistemology to Sage Philosophy, Liberation Ethics, Indigenous relational ontologies, and Fusion Philosophy.",
        lessons = listOf(
            // ── LESSON 13 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m4_african_philosophy",
                eraId = "phil_gp_mod4",
                orderInEra = 1,
                title = "African & Africana Philosophy: From Zera Yacob to Sage Philosophy",
                subtitle = "Zera Yacob's Hatata, Oruka's Sage Philosophy, Kwasi Wiredu & Akan Personhood",
                region = "African & Africana Thought",
                dateLabel = "1667 – Present · Ethiopia, Kenya & Ghana",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "What happens to our story of the 'Enlightenment' when we discover a seventeenth-century Ethiopian thinker championing universal reason, gender equality, and religious toleration in a cave—contemporary with Descartes?",
                overviewSummary = "Explore African philosophy's written and oral depth: Zera Yacob's 1667 Hatata rationalism, Henry Odera Oruka's Sage Philosophy, Kwasi Wiredu's conceptual decolonization, and Akan relational personhood.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_af_1",
                        chapterLabel = "CHAPTER I · ZERA YACOB'S 1667 HATATA",
                        heading = "Ethiopian Rationalism Contemporary with Descartes",
                        dateStamp = "Aksum & Tekeze Valley, Ethiopia · Zera Yacob (1599 – 1692)",
                        narrative = "Fleeing sectarian civil war in 1630 Ethiopia, scholar Zera Yacob lived for two years inside a mountain cave—asking how rival Christians, Muslims, and Jews could all claim exclusive divine truth while slaughtering one another. In his 1667 Geʿez treatise Hatata ('Inquiry'), written barely decades after Descartes's Discourse on Method, Zera Yacob proposed the 'Light of Reason' (ḥatäta) as humanity's universal yardstick. Testing scripture and custom strictly by reason, he boldly rejected slavery, monastic celibacy, religious violence, and gender inequality—insisting 'husband and wife are equal in marriage' centuries before European suffrage.",
                        primarySourceQuote = "He who investigates with the pure intelligence set by the Creator in the heart of each man and scrutinizes the order and laws of creation will discover the truth.",
                        primarySourceAuthor = "Zera Yacob · Hatata (The Inquiry, 1667)",
                        globalContextNote = "Together with his pupil Walda Heywat's companion treatise—and eighteenth-century Ghanaian-born German university professor Anton Wilhelm Amo (who critiqued Cartesian dualism in 1734)—Zera Yacob refutes colonial myths that Africa lacked written rational philosophy.",
                        proScholarNote = "Historian Dag Herbjørnsrud and philosopher Claude Sumner showed how Zera Yacob arrived independently at Enlightenment rationalism, religious toleration, and women's equality decades before John Locke's Letter Concerning Toleration (1689).",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "African philosophy consisted solely of anonymous collective proverbs with no individual critical philosophers before the twentieth century.",
                            "Africa possesses both ancient written philosophy—from Egyptian Ma'at and Timbuktu's Sankore manuscripts to Zera Yacob's 1667 Hatata—AND named oral critical thinkers documented by Sage Philosophy."
                        ),
                        plainEnglishTakeaway = "Zera Yacob's 1667 Hatata pioneered universal rational inquiry, religious toleration, and gender equality in Ethiopia alongside early modern Europe."
                    ),
                    StoryCard(
                        id = "phil_gp_c_af_2",
                        chapterLabel = "CHAPTER II · HENRY ODERA ORUKA'S SAGE PHILOSOPHY",
                        heading = "Distinguishing Folk Custom from Critical Philosophic Sages",
                        dateStamp = "Kenya & East Africa · Henry Odera Oruka (1944 – 1995)",
                        narrative = "In the 1970s, Kenyan philosopher Henry Odera Oruka confronted a painful academic trap: colonial bias claimed Africa had no philosophy, while romantic 'ethnophilosophy' reduced African thought to uncritical tribal consensus. Traveling across rural Kenya to conduct rigorous Socratic interviews with non-literate elders, Oruka unveiled Sage Philosophy—drawing a razor-sharp distinction between 'folk sages' (who eloquently preserve community customs) and 'philosophic sages' (like Oruka Rang'inya and Paul Mbuya Akoko) who critically cross-examine, challenge, and revise their own society's traditions using independent reason.",
                        primarySourceQuote = "The philosophic sage is not merely a custodian of communal traditions; he or she subjects those traditions to critical rational evaluation and offers independent grounds for assent or dissent.",
                        primarySourceAuthor = "Henry Odera Oruka · Sage Philosophy (1990)",
                        globalContextNote = "Oruka's fieldwork reminds world philosophy that Socrates himself never wrote a single book—proving oral critical dialogue is every bit as philosophical as printed treatises.",
                        proScholarNote = "Oruka mapped 'Four Trends in African Philosophy'—Ethnophilosophy, Philosophic Sagacity, Nationalist-Ideological Philosophy, and Professional Philosophy—giving modern African philosophy a durable methodological compass alongside Paulin Hountondji's critique of unanimism.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Odera Oruka's Sage Philosophy proved that rigorous, dissenting critical reason thrives in oral African traditions—separating independent thinkers from mere folklore."
                    ),
                    StoryCard(
                        id = "phil_gp_c_af_3",
                        chapterLabel = "CHAPTER III · KWASI WIREDU & AKAN RELATIONAL PERSONHOOD",
                        heading = "Conceptual Decolonization & Achieving Moral Personhood",
                        dateStamp = "Ghana & Global Africana Philosophy · Kwasi Wiredu (1931 – 2022) & Kwame Gyekye",
                        narrative = "Ghanaian analytic philosopher Kwasi Wiredu introduced one of contemporary philosophy's sharpest tools: Conceptual Decolonization. Whenever African thinkers translate indigenous concepts into English or French, hidden Western assumptions—like Cartesian mind-body dualism or 'creation out of nothing'—smuggle themselves in as supposedly universal! Analyzing the Akan language of Ghana, Wiredu and Kwame Gyekye revealed a subtle normative concept of personhood (onipa): while every human possesses equal dignity by birth, full moral personhood is an ongoing achievement earned through communal responsibility, empathy, and consensus-building—balancing individual autonomy with Ubuntu-like solidarity.",
                        primarySourceQuote = "Conceptual decolonization means avoiding or reversing through a critical conceptual self-awareness the unexamined assimilation in our thought of conceptual frameworks embedded in foreign philosophical traditions.",
                        primarySourceAuthor = "Kwasi Wiredu · Cultural Universals and Particulars (1996)",
                        globalContextNote = "Wiredu's linguistic method parallels both Wittgenstein's ordinary-language therapy and modern cross-cultural experimental philosophy examining which philosophical 'intuitions' are truly universal.",
                        proScholarNote = "In his landmark debate with Ifeanyi Menkiti's radical communitarianism, Kwame Gyekye defended 'Moderate Communitarianism'—showing Akan thought preserves genuine individual rights and moral dissent alongside deep relational obligations.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Kwasi Wiredu's Conceptual Decolonization tests imported assumptions against indigenous languages, revealing Akan philosophy's rich balance of personal dignity and communal responsibility."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_af_1",
                        prompt = "Order these milestones in African and Africana philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_af_o1", "Zera Yacob composes the rationalist Hatata in Geʿez in Ethiopia", "1667"),
                            ChronologyEventItem("phil_gp_af_o2", "Ghanaian-born philosopher Anton Wilhelm Amo critiques Descartes at Wittenberg", "1734"),
                            ChronologyEventItem("phil_gp_af_o3", "Henry Odera Oruka publishes Sage Philosophy documenting critical oral thinkers", "1990"),
                            ChronologyEventItem("phil_gp_af_o4", "Kwasi Wiredu articulates Conceptual Decolonization in Cultural Universals and Particulars", "1996")
                        ),
                        historianExplanation = "African philosophy spans centuries of written rationalist treatises, diaspora scholarship, oral critical sagacity, and rigorous contemporary analytic work."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_af_2",
                        prompt = "Match each African philosophical concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_af_m1", "Hatata (Zera Yacob)", "Critical rational inquiry using universal human intelligence to test custom, scripture, and inequality"),
                            ConceptPair("phil_gp_af_m2", "Philosophic Sagacity (Oruka)", "Independent, second-order critical evaluation of communal beliefs by named oral thinkers"),
                            ConceptPair("phil_gp_af_m3", "Conceptual Decolonization (Wiredu)", "Testing philosophical concepts across indigenous languages to avoid unexamined foreign metaphysical assumptions")
                        ),
                        historianExplanation = "Together these frameworks anchor modern African philosophy's rigor in epistemology, ethics, and philosophy of language."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_af_3",
                        prompt = "What methodological discipline does Kwasi Wiredu advocate under 'Conceptual Decolonization'?",
                        excerpt = "\"Conceptual decolonization means avoiding or reversing through a critical conceptual self-awareness the unexamined assimilation in our thought of conceptual frameworks embedded in foreign philosophical traditions.\"",
                        options = listOf(
                            "Critically testing philosophical problems in indigenous languages alongside foreign tongues—retaining genuinely universal insights while stripping away unexamined colonial metaphysical presuppositions.",
                            "Refusing ever to read, engage with, or borrow useful scientific and logical tools from outside Africa.",
                            "Replacing all logical reasoning with unexamined acceptance of ancient folk customs.",
                            "Translating every African philosophical concept strictly into Cartesian dualist terminology."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Wiredu was a staunch universalist about reason and logic: conceptual decolonization is NOT anti-Western isolationism, but disciplined two-way conceptual scrutiny.",
                        distractorNudges = mapOf(
                            1 to "Wiredu explicitly affirmed cultural universals and urged adopting valid insights from anywhere once critically tested.",
                            2 to "Wiredu was a fierce critic of unexamined folk dogmatism in both Western and African traditions.",
                            3 to "That unexamined assimilation into Cartesian categories is the exact error Wiredu diagnosed."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Ethiopian Philosophy: The Treatise of Zärʾa Yaʿǝqob", "Claude Sumner", "Standard translation and historical analysis of the 1667 Hatata."),
                    HistorianSource("Cultural Universals and Particulars: An African Perspective", "Kwasi Wiredu", "Classic monograph on conceptual decolonization, Akan philosophy, and consensual democracy.")
                )
            ),

            // ── LESSON 14 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m4_latin_american_thought",
                eraId = "phil_gp_mod4",
                orderInEra = 2,
                title = "Latin American Philosophy: Identity, Liberation & Critical Consciousness",
                subtitle = "Sor Juana's Respuesta, Leopoldo Zea, Enrique Dussel & Paulo Freire",
                region = "Latin American & Indigenous",
                dateLabel = "1691 – Present · Mexico, Argentina & Brazil",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "When European philosophy claimed to speak for 'universal humanity' while justifying empire, how did Latin American thinkers forge a philosophy rooted in liberation and the voices of the excluded?",
                overviewSummary = "Trace four centuries of Latin American philosophy—from Sor Juana Inés de la Cruz's feminist defense of reason and Leopoldo Zea's authenticity debate to Enrique Dussel's Ethics of Liberation and Paulo Freire's critical pedagogy.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_la_1",
                        chapterLabel = "CHAPTER I · SOR JUANA INÉS DE LA CRUZ'S 1691 RESPUESTA",
                        heading = "Defending Women's Right to Philosophy from a Mexican Convent",
                        dateStamp = "Mexico City, New Spain · Sor Juana Inés de la Cruz (1648 – 1695)",
                        narrative = "In seventeenth-century Mexico City, autodidact genius Sor Juana Inés de la Cruz amassed one of the Americas' largest private libraries of astronomy, logic, music, and theology inside a Hieronymite convent—the only space where a colonial woman could study freely. When a bishop publicly admonished her to abandon 'secular' philosophy for humble piety, Sor Juana answered in 1691 with her electrifying Respuesta a Sor Filotea. With devastating irony and empirical wit, she declared that even while cooking she observed geometry and chemistry: 'Had Aristotle cooked, he would have written a great deal more!'—founding feminist epistemology in the Americas.",
                        primarySourceQuote = "One can perfectly well philosophize while cooking supper. And I often say, when I observe these small details: if Aristotle had cooked, he would have written much more.",
                        primarySourceAuthor = "Sor Juana Inés de la Cruz · Respuesta a Sor Filotea de la Cruz (1691)",
                        globalContextNote = "Published nearly a century before Mary Wollstonecraft's A Vindication of the Rights of Woman (1792), Sor Juana's Respuesta argued that intellectual curiosity is an intrinsic human right regardless of gender.",
                        proScholarNote = "Sor Juana's philosophical poem Primero Sueño (First Dream, 1692) stages an extraordinary nocturnal epistemology testing the limits of both Scholastic syllogism and early modern empirical method in grasping the cosmos.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Sor Juana Inés de la Cruz defended women's universal right to rational inquiry and showed how everyday lived experience fuels rigorous philosophy."
                    ),
                    StoryCard(
                        id = "phil_gp_c_la_2",
                        chapterLabel = "CHAPTER II · LEOPOLDO ZEA & ENRIQUE DUSSEL'S PHILOSOPHY OF LIBERATION",
                        heading = "Thinking From the Underside of Modernity",
                        dateStamp = "Mexico & Argentina · Leopoldo Zea (1912 – 2004) & Enrique Dussel (1934 – 2023)",
                        narrative = "In the twentieth century, Mexican philosopher Leopoldo Zea challenged the nagging question of whether authentic Latin American philosophy existed: every philosophy is born from concrete historical circumstances, and mistaking Europe's local perspective for neutral 'universality' is itself an illusion. Building on Emmanuel Levinas's ethics of the Other, Argentine-Mexican thinker Enrique Dussel launched the Philosophy of Liberation in the 1970s. Before Descartes wrote 'I think, therefore I am' (ego cogito), Dussel argued, 1492 established 'I conquer' (ego conquiro)—challenging modern philosophy to judge every political and economic system from the ethical vantage point of its excluded victims.",
                        primarySourceQuote = "Before the Cartesian 'I think, therefore I am,' Europe practiced the colonial 'I conquer, therefore I am'; genuine ethics begins by listening to the exterior voice of the excluded Other.",
                        primarySourceAuthor = "Enrique Dussel · Philosophy of Liberation (1977)",
                        globalContextNote = "Dussel's dialogue with Karl-Otto Apel and Jürgen Habermas forced European Discourse Ethics to confront global structural inequality—helping birth contemporary decolonial theory worldwide.",
                        proScholarNote = "Dussel rejected anti-modern nostalgia as strongly as Eurocentrism: his concept of 'Transmodernity' invites a genuinely pluriversal modernity co-authored by all world cultures rather than imposed from one imperial center.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Latin American philosophy is merely a derivative footnote repeating European movements like Positivism or Marxism.",
                            "From Sor Juana's 1691 feminist epistemology and Bartolomé de las Casas's 1550 Valladolid human-rights debates to Zea, Dussel's Transmodernity, and Freire's pedagogy, Latin America forged original global ethical frameworks."
                        ),
                        plainEnglishTakeaway = "Leopoldo Zea and Enrique Dussel exposed Eurocentrism's false neutrality, grounding ethical truth in the lived dignity and exteriority of the excluded."
                    ),
                    StoryCard(
                        id = "phil_gp_c_la_3",
                        chapterLabel = "CHAPTER III · PAULO FREIRE & CRITICAL CONSCIOUSNESS",
                        heading = "Overturning the 'Banking Model' of Education",
                        dateStamp = "Recife, Brazil & Exile · Paulo Freire (1921 – 1997)",
                        narrative = "Working with impoverished adult farmworkers in northeastern Brazil, educator-philosopher Paulo Freire saw how traditional schooling often trained obedience rather than freedom. In Pedagogy of the Oppressed (1968), Freire attacked the 'Banking Model' of education—where passive students sit like empty piggy banks waiting for an all-knowing teacher to deposit memorized slogans. In its place, he proposed problem-posing dialogue driving Conscientização (critical consciousness): learners read both the word and the world together through Praxis—a continuous cycle of critical reflection and collective action transforming unjust structures.",
                        primarySourceQuote = "Education either functions as an instrument to facilitate integration into the logic of the present system and bring about conformity, or it becomes the practice of freedom.",
                        primarySourceAuthor = "Paulo Freire · Pedagogy of the Oppressed (1968)",
                        globalContextNote = "Freire's dialogical philosophy reshaped adult literacy, community organizing, bioethics, and participatory civic education across Latin America, Africa (including Amílcar Cabral and Steve Biko), South Asia, and North America.",
                        proScholarNote = "Freire drew deftly on Hegel's master–slave dialectic, Marx, and Christian personalism to warn against a subtle danger: when the oppressed win power without critical consciousness, they risk simply copying the oppressor's authoritarian habits.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Paulo Freire replaced passive 'banking' education with dialogical Conscientização—uniting critical reflection and action (praxis) as the practice of freedom."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_la_1",
                        prompt = "Order these milestones in Latin American philosophical history chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_la_o1", "Sor Juana Inés de la Cruz writes her Respuesta defending women's right to philosophy", "1691"),
                            ChronologyEventItem("phil_gp_la_o2", "Leopoldo Zea launches the debate on authentic Latin American philosophical identity", "1945 – 1969"),
                            ChronologyEventItem("phil_gp_la_o3", "Paulo Freire publishes Pedagogy of the Oppressed introducing conscientização", "1968"),
                            ChronologyEventItem("phil_gp_la_o4", "Enrique Dussel systematizes Philosophy of Liberation and Transmodernity", "1977")
                        ),
                        historianExplanation = "Across three centuries, Latin American philosophy moved from colonial feminist resistance to anti-Eurocentric identity debates, critical pedagogy, and global liberation ethics."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_la_2",
                        prompt = "Match each Latin American philosophical concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_la_m1", "Ego Conquiro (Dussel)", "The colonial 'I conquer' that historically preceded and conditioned Descartes's 'I think'"),
                            ConceptPair("phil_gp_la_m2", "Banking Model (Freire)", "Passive, authoritarian education treating learners as empty containers for memorized deposits"),
                            ConceptPair("phil_gp_la_m3", "Conscientização (Freire)", "Critical consciousness achieved through problem-posing dialogue uniting reflection and transformative action (praxis)")
                        ),
                        historianExplanation = "These concepts link epistemology directly to freedom, justice, and democratic empowerment."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_la_3",
                        prompt = "What epistemological point does Sor Juana Inés de la Cruz advance with her famous remark about Aristotle cooking?",
                        excerpt = "\"One can perfectly well philosophize while cooking supper. And I often say, when I observe these small details: if Aristotle had cooked, he would have written much more.\"",
                        options = listOf(
                            "Rigorous philosophical and scientific inquiry is not confined to male-only university halls—everyday domestic observation offers rich empirical insight into geometry, chemistry, and nature.",
                            "Aristotle's logical writings are completely worthless and should be removed from libraries.",
                            "Women should abandon studying astronomy, logic, and books to remain exclusively inside the kitchen.",
                            "True philosophy depends purely on memorized quotations rather than empirical observation."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Sor Juana turned a sexist restriction on its head—showing that even when barred from books, a keen philosophical mind discovers natural laws everywhere, proving women's equal rational capacity.",
                        distractorNudges = mapOf(
                            1 to "Sor Juana deeply admired Aristotle while wittily pointing out the blind spots of exclusively male academic life.",
                            2 to "Her entire Respuesta defends women's equal right to study formal books, theology, and science alongside men.",
                            3 to "Sor Juana explicitly celebrates direct empirical observation of boiling eggs, spinning tops, and perspective lines."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Answer / La Respuesta", "Sor Juana Inés de la Cruz (Electa Arenal & Amanda Powell, trans.)", "Bilingual critical edition of the 1691 feminist philosophical manifesto."),
                    HistorianSource("Pedagogy of the Oppressed & Philosophy of Liberation", "Paulo Freire & Enrique Dussel", "Foundational twentieth-century classics of Latin American critical and liberation philosophy.")
                )
            ),

            // ── LESSON 15 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m4_indigenous_relational",
                eraId = "phil_gp_mod4",
                orderInEra = 3,
                title = "Indigenous Philosophies: Process Metaphysics & Ecological Kinship",
                subtitle = "Nahua Teotl & Nepantla, North American Relational Ontology & Andean Sumak Kawsay",
                region = "Latin American & Indigenous",
                dateLabel = "c. 1400 – Present · Mesoamerica, North America & Andes",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "What changes in how we treat rivers, forests, and future generations when we stop viewing nature as dead property—and see ourselves inside a living web of reciprocal kinship?",
                overviewSummary = "Explore Indigenous philosophies across the Americas: Nahua dynamic process metaphysics (teotl and nepantla), North American relational ontology (Vine Deloria Jr. & Robin Wall Kimmerer), and Andean Sumak Kawsay (Buen Vivir).",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_ir_1",
                        chapterLabel = "CHAPTER I · NAHUA PROCESS METAPHYSICS: TEOTL & NEPANTLA",
                        heading = "Reality as Dynamic Weaving on a Slippery Earth",
                        dateStamp = "Texcoco & Tenochtitlan · Nezahualcoyotl & Tlamatinime (c. 1450 – 1521)",
                        narrative = "Before Spanish conquest, Nahua (Aztec) philosophers called tlamatinime ('knowers of things')—celebrated by poet-king Nezahualcoyotl of Texcoco—crafted a subtle dynamic process metaphysics. Rather than splitting the universe into inert matter and a distant sky-deity, Nahua ontology centered on Teotl: a single sacred, self-generating energy continuously weaving cosmos, stars, and human breath into motion. Life on this 'slippery earth' (tlalticpac) is fragile and fleeting; therefore human wisdom consists of Nepantla—creative, dynamic middle-balance keeping opposing forces (order and chaos, growth and decay) harmoniously woven like threads on a loom.",
                        primarySourceQuote = "Even jade shatters, even gold breaks, even quetzal feathers tear apart; not forever on earth—only a brief moment here.",
                        primarySourceAuthor = "Nezahualcoyotl of Texcoco · Cantares Mexicanos (15th century)",
                        globalContextNote = "Philosopher James Maffie showed how Nahua Teotl and Nepantla share striking structural affinities with Heraclitus's flux, Daoist Dao and yin-yang balance, and Alfred North Whitehead's modern process metaphysics.",
                        proScholarNote = "Nahua ethics grounded moral equilibrium in 'rootedness' (neltiliztli—truth as being deeply rooted like a healthy tree) achieved through 'flower and song' (in xochitl, in cuicatl): artistic, poetic, and communal integrity on a constantly shifting earth.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Nahua philosophy viewed reality not as static objects, but as Teotl—living energy in constant motion requiring dynamic balance (Nepantla) on a fragile earth."
                    ),
                    StoryCard(
                        id = "phil_gp_c_ir_2",
                        chapterLabel = "CHAPTER II · NORTH AMERICAN INDIGENOUS RELATIONAL ONTOLOGY",
                        heading = "Land as Relative, Not Commodity",
                        dateStamp = "North America · Vine Deloria Jr. (1933 – 2005) & Robin Wall Kimmerer",
                        narrative = "Standing Rock Sioux philosopher Vine Deloria Jr. highlighted a decisive contrast between dominant Western linear-time metaphysics and Indigenous spatial-relational ontology: 'We are not separate observers standing over nature; we belong to concrete places and multispecies communities.' Potawatomi botanist-philosopher Robin Wall Kimmerer illustrates this through 'the grammar of animacy'—Indigenous languages speak of bays, maples, and berries as living verbs and kin rather than dead 'its.' Ethics therefore rests on the Honorable Harvest and gift reciprocity: take only what is given, never take the first or the last, and leave the land healthier than you found it.",
                        primarySourceQuote = "Knowing that you love the earth changes you, activates you to defend and protect and celebrate. But when you feel that the earth loves you in return, that relationship transforms from a one-way street into a sacred bond.",
                        primarySourceAuthor = "Robin Wall Kimmerer · Braiding Sweetgrass (2013)",
                        globalContextNote = "Relational ontology directly reshaped modern environmental jurisprudence—inspiring New Zealand's legal personhood for the Whanganui River (2017) and ecological rights rulings across Colombia, India, and Canada.",
                        proScholarNote = "Philosopher Kyle Powys Whyte expands Indigenous relational epistemology into climate justice—demonstrating that ecological crisis is not a sudden apocalyptic novelty for Indigenous nations, but an intensified continuation of colonial disruption of kinship governance.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        mythBust = Pair(
                            "Indigenous philosophies are purely romantic folklore without systematic metaphysics, epistemology, or legal philosophy.",
                            "Indigenous traditions articulate sophisticated process ontologies (Teotl), place-based empirical epistemologies, and constitutional legal frameworks—such as Andean Sumak Kawsay and the Haudenosaunee Great Law of Peace."
                        ),
                        plainEnglishTakeaway = "North American Indigenous philosophy replaces property extraction with relational ontology—treating ecosystems as kin bound by reciprocal care."
                    ),
                    StoryCard(
                        id = "phil_gp_c_ir_3",
                        chapterLabel = "CHAPTER III · ANDEAN SUMAK KAWSAY (BUEN VIVIR)",
                        heading = "Good Living Beyond Endless GDP Growth",
                        dateStamp = "Andes (Ecuador, Bolivia & Peru) · Quechua & Aymara Traditions to Present",
                        narrative = "High in the Andes, Quechua thinkers articulate Sumak Kawsay—parallel to Aymara Suma Qamaña and widely translated in Spanish as Buen Vivir ('living well' or 'plentiful life'). Rejecting the industrial assumption that human progress means endlessly accumulating private commodities at nature's expense, Sumak Kawsay defines flourishing through reciprocal balance (ayni) among individuals, community, ancestors, and Pachamama (living earth). Remarkably, in 2008 and 2009, Ecuador and Bolivia enshrined Sumak Kawsay and the constitutional Rights of Nature directly into national law—proving Indigenous philosophy actively reimagines twenty-first-century political economy.",
                        primarySourceQuote = "Nature, or Pacha Mama, where life is reproduced and occurs, has the right to integral respect for its existence and for the maintenance and regeneration of its life cycles.",
                        primarySourceAuthor = "Constitution of the Republic of Ecuador · Article 71 (Sumak Kawsay Framework, 2008)",
                        globalContextNote = "Sumak Kawsay converses directly with Bhutan's Gross National Happiness, Kate Raworth's Doughnut Economics, and Amartya Sen's Capabilities Approach—redefining prosperity beyond raw GDP.",
                        proScholarNote = "Andean scholars (like Josef Estermann and Silvia Rivera Cusicanqui) emphasize that Sumak Kawsay resists sentimental co-optation by extractive states—demanding genuine institutional power-sharing with Indigenous communities protecting watersheds and biodiversity.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Andean Sumak Kawsay (Buen Vivir) redefines flourishing around community reciprocity and constitutional Rights of Nature rather than limitless extraction."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_ir_1",
                        prompt = "Order these milestones in Indigenous philosophical thought and recognition chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_ir_o1", "Nezahualcoyotl and Nahua tlamatinime articulate Teotl and Nepantla in Mesoamerica", "c. 1450 – 1521"),
                            ChronologyEventItem("phil_gp_ir_o2", "Vine Deloria Jr. contrasts Indigenous spatial-relational ontology in God Is Red", "1973"),
                            ChronologyEventItem("phil_gp_ir_o3", "Ecuador enshrines Sumak Kawsay and constitutional Rights of Nature", "2008"),
                            ChronologyEventItem("phil_gp_ir_o4", "Robin Wall Kimmerer publishes Braiding Sweetgrass on ecological reciprocity", "2013")
                        ),
                        historianExplanation = "Centuries-old Indigenous ontologies across Mesoamerica, North America, and the Andes now directly reshape global environmental law and ethics."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_ir_2",
                        prompt = "Match each Indigenous philosophical concept with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_ir_m1", "Teotl (Nahua)", "Dynamic, sacred, self-generating energy weaving all reality in ceaseless process"),
                            ConceptPair("phil_gp_ir_m2", "Nepantla (Nahua)", "Creative middle-balance weaving opposing cosmic forces harmoniously on a fragile earth"),
                            ConceptPair("phil_gp_ir_m3", "Sumak Kawsay (Andean)", "'Living well' through reciprocal community harmony (ayni) and constitutional respect for Pachamama")
                        ),
                        historianExplanation = "Teotl, Nepantla, and Sumak Kawsay demonstrate the metaphysical depth and practical civic power of Indigenous American philosophies."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_ir_3",
                        prompt = "What fundamental shift in legal and moral philosophy is enacted by Ecuador's Article 71 grounded in Sumak Kawsay?",
                        excerpt = "\"Nature, or Pacha Mama, where life is reproduced and occurs, has the right to integral respect for its existence and for the maintenance and regeneration of its life cycles.\"",
                        options = listOf(
                            "Ecosystems are recognized as rights-bearing subjects with intrinsic standing to regenerate rather than merely passive property owned exclusively for human extraction.",
                            "Human communities are legally barred from harvesting any food or using renewable resources.",
                            "Only individual private corporations hold constitutional standing to sue over environmental damage.",
                            "Nature is defined as a purely mechanical machine devoid of interdependent life cycles."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Translating Indigenous relational ontology into constitutional jurisprudence transformed Pachamama from an object of ownership into a legal subject whose regenerative cycles merit direct protection.",
                        distractorNudges = mapOf(
                            1 to "Sumak Kawsay and the Honorable Harvest affirm sustainable human livelihood within reciprocal ecological balance—not total non-use.",
                            2 to "Article 71 empowers any citizen or community to petition courts on behalf of nature's own integrity.",
                            3 to "The text explicitly rejects Cartesian mechanistic views by grounding rights in living, regenerating cycles."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Aztec Philosophy: Understanding a World in Motion", "James Maffie", "Rigorous analytical reconstruction of Nahua Teotl, Nepantla, and process ontology."),
                    HistorianSource("Braiding Sweetgrass & God Is Red", "Robin Wall Kimmerer & Vine Deloria Jr.", "Landmark modern articulations of North American Indigenous relational philosophy and ecological reciprocity.")
                )
            ),

            // ── LESSON 16 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "phil_gp_m4_world_philosophy_capstone",
                eraId = "phil_gp_mod4",
                orderInEra = 4,
                title = "Fusion Philosophy: Thinking Across Every Tradition",
                subtitle = "Jonardon Ganeri, Jay Garfield, Comparative Critique & Your Philosophical Worldview",
                region = "African & Africana Thought",
                dateLabel = "1990 – Present · Global Comparative Philosophy Capstone",
                readMinutes = 6,
                xpReward = 175,
                hookQuestion = "Now that you have walked through Logic, Ethics, Metaphysics, and Global Traditions—how do you weave humanity's finest tools into one examined life?",
                overviewSummary = "Complete the Philosophy curriculum with Jonardon Ganeri and Jay Garfield's 'fusion philosophy'—uniting reasoning, ethics, consciousness, and global traditions as live partners in solving twenty-first-century dilemmas.",
                storyCards = listOf(
                    StoryCard(
                        id = "phil_gp_c_wp_1",
                        chapterLabel = "CHAPTER I · FROM MUSEUM ARTIFACTS TO FUSION PHILOSOPHY",
                        heading = "Treating Global Traditions as Live Conversation Partners",
                        dateStamp = "Global Philosophy · Mark Siderits, Jay Garfield & Jonardon Ganeri (2003 – Present)",
                        narrative = "For two centuries, Western universities treated non-Western thought as dusty anthropology—cataloguing Nāgārjuna, Zhuangzi, Ibn Sīnā, or Zera Yacob inside museum glass while reserving 'real philosophy' for Greece and Europe. Twenty-first-century scholars Mark Siderits, Jay Garfield, and Jonardon Ganeri overturned that habit with 'Fusion Philosophy' (or cross-cultural problem-solving). Instead of passively comparing dead labels, fusion philosophy brings Nyāya epistemology, Buddhist no-self, Confucian role ethics, Akan personhood, and analytic cognitive science to the SAME seminar table to tackle live questions—like AI consciousness, climate justice, and democratic polarization.",
                        primarySourceQuote = "Cross-cultural philosophy is not a tour of an exotic museum; it is bringing the full intellectual resources of humanity to bear on our most urgent philosophical problems.",
                        primarySourceAuthor = "Jay L. Garfield · Engaging Buddhism & Global Philosophy (2015)",
                        globalContextNote = "Today's frontier research pairs Buddhist Abhidharma with neuroscience of attention, Confucian and Ubuntu ethics with AI governance, and Indigenous Sumak Kawsay with international climate treaties.",
                        proScholarNote = "Jonardon Ganeri's The Concealed Art of the Soul and Attention, Not Self model fusion philosophy at its highest rigor—reading fifth-century Buddhist philosopher Buddhaghosa alongside contemporary philosophy of mind to propose a new theory of conscious attention.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        mythBust = Pair(
                            "Global comparative philosophy means mushy relativism—pretending every tradition says the exact same thing so nobody ever disagrees.",
                            "Rigorous fusion philosophy respects sharp real disagreements (like Śaṅkara vs. Nāgārjuna or Mencius vs. Han Feizi)—arguing across traditions with the exact same logical standards used within any single tradition."
                        ),
                        plainEnglishTakeaway = "Fusion philosophy ends cultural gatekeeping—inviting India, China, Islam, Africa, Indigenous Americas, and Europe to solve live philosophical problems together."
                    ),
                    StoryCard(
                        id = "phil_gp_c_wp_2",
                        chapterLabel = "CHAPTER II · THE FOUR PILLARS OF AN EXAMINED WORLDVIEW",
                        heading = "How Logic, Ethics, Mind & Global Traditions Interlock",
                        dateStamp = "Philosophy Main Topic Capstone Synthesis",
                        narrative = "Look back across the four journeys you have completed in Philosophy. Logic & Epistemology armed you against fallacies, echo chambers, and dogmatic certainty—pairing Aristotelian validity and Bayesian updating with Indian Pramāṇas and Jain Anekāntavāda. Ethics & Moral Philosophy equipped you to navigate hard trade-offs using virtue, duty, utility, Ubuntu, and care. Metaphysics & Mind probed being, time, consciousness, and existential courage. Global Philosophical Traditions shattered parochial blinders—revealing how humanity's deepest insights repeatedly converged and clashed across continents, languages, and centuries.",
                        primarySourceQuote = "Philosophy is a cosmopolitan conversation without borders—an ongoing discipline of clarifying our concepts, testing our reasons, and learning how to live well together.",
                        primarySourceAuthor = "Kwame Anthony Appiah · Cosmopolitanism: Ethics in a World of Strangers (2006)",
                        globalContextNote = "Kwame Anthony Appiah—bridging Ghanaian Asante heritage and global analytic philosophy—frames 'rooted cosmopolitanism' as holding both loyalty to one's local home and curious moral solidarity with every stranger on Earth.",
                        proScholarNote = "Notice how real-world challenges demand all four pillars simultaneously: governing autonomous AI, for instance, requires epistemology (hallucination & bias), ethics (responsibility gaps), philosophy of mind (agency & sentience), and global political legitimacy.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Logic sharpens how you reason, Ethics guides how you act, Metaphysics illuminates what is real, and Global Philosophy widens whose wisdom you hear."
                    ),
                    StoryCard(
                        id = "phil_gp_c_wp_3",
                        chapterLabel = "CHAPTER III · PHILOSOPHY AS A LIVING PRACTICE",
                        heading = "From Reading Arguments to Living the Questions",
                        dateStamp = "Present & Future · The Examined Life",
                        narrative = "Across every tradition we studied—from Socrates' Athens and Patañjali's meditative clarity to Wang Yangming's Unity of Knowledge and Action, Paulo Freire's praxis, and Dōgen's Being-Time—great thinkers agreed on one final test: philosophy fails if it stays trapped on paper. Real philosophical maturity shows up in small daily acts: pausing before reacting in anger, checking your own bias with epistemic humility, listening generously across difference, refusing Bad Faith excuses, and caring for the human and ecological webs sustaining you. Your education in philosophy does not end here—it begins every time you think clearly and act with courage.",
                        primarySourceQuote = "To be a philosopher is not merely to have subtle thoughts, nor even to found a school, but so to love wisdom as to live according to its dictates.",
                        primarySourceAuthor = "Henry David Thoreau · Walden (1854, echoing Stoic & Upaniṣadic ideals)",
                        globalContextNote = "French historian Pierre Hadot reminded modern universities that from Epictetus and Nāgārjuna to Confucius and Ibn Sīnā, philosophy was originally a 'way of life' practiced through daily spiritual and civic exercises.",
                        proScholarNote = "Completing Chronicle's 64-lesson Philosophy curriculum equips you with a rare polycentric mental toolkit—capable of moving effortlessly between formal syllogisms, primary Sanskrit/Arabic/Chinese concepts, and contemporary scientific and ethical frontiers.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Philosophy's ultimate test is not memorizing names and dates, but bringing clear reason, intellectual humility, and ethical courage into daily life."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "phil_gp_ch_wp_1",
                        prompt = "Order these milestones in the emergence of global cosmopolitan and fusion philosophy chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("phil_gp_wp_o1", "Al-Kindī argues in Baghdad that truth must be welcomed from every nation", "c. 850 CE"),
                            ChronologyEventItem("phil_gp_wp_o2", "Nishida Kitarō's Kyoto School initiates systematic East–West phenomenological dialogue", "1911 – 1926"),
                            ChronologyEventItem("phil_gp_wp_o3", "Kwame Anthony Appiah articulates rooted Cosmopolitanism across cultures", "2006"),
                            ChronologyEventItem("phil_gp_wp_o4", "Mark Siderits, Jay Garfield, and Jonardon Ganeri advance Fusion Philosophy globally", "2003 – Present")
                        ),
                        historianExplanation = "Cosmopolitan philosophy is not a sudden modern invention—it grew out of centuries of cross-cultural inquiry culminating in today's polycentric fusion philosophy."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "phil_gp_ch_wp_2",
                        prompt = "Match each capstone philosophical principle with its exact meaning.",
                        pairs = listOf(
                            ConceptPair("phil_gp_wp_m1", "Fusion Philosophy", "Using arguments and concepts from multiple world traditions side by side to solve live contemporary problems"),
                            ConceptPair("phil_gp_wp_m2", "Rooted Cosmopolitanism", "Appiah's ideal uniting concrete care for local community with curious ethical solidarity toward strangers worldwide"),
                            ConceptPair("phil_gp_wp_m3", "Philosophy as a Way of Life", "Pierre Hadot's insight that global philosophical traditions aim at lived ethical and cognitive transformation, not abstract trivia")
                        ),
                        historianExplanation = "Fusion philosophy, cosmopolitanism, and lived practice unite the entire four-course Philosophy journey."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "phil_gp_ch_wp_3",
                        prompt = "What methodological shift does Jay Garfield champion when contrasting cross-cultural philosophy with 'a tour of an exotic museum'?",
                        excerpt = "\"Cross-cultural philosophy is not a tour of an exotic museum; it is bringing the full intellectual resources of humanity to bear on our most urgent philosophical problems.\"",
                        options = listOf(
                            "Instead of merely cataloguing non-Western texts as quaint historical relics, philosophers should actively test, critique, and deploy arguments from every world tradition to address live issues.",
                            "Historical context and original languages do not matter at all when reading global philosophical texts.",
                            "Philosophers should stop studying European thinkers completely and focus exclusively on ancient texts.",
                            "All world traditions should be blended into one vague slogan that erases every genuine disagreement."
                        ),
                        correctIndex = 0,
                        historianExplanation = "Fusion philosophy respects linguistic and historical precision while insisting that Nāgārjuna, Wang Yangming, Ibn Sīnā, Zera Yacob, and Sor Juana belong in active contemporary philosophical debate.",
                        distractorNudges = mapOf(
                            1 to "Garfield, Ganeri, and Wiredu emphasize careful philological mastery of Sanskrit, Tibetan, Chinese, Arabic, and Akan precisely to avoid shallow caricatures.",
                            2 to "Fusion philosophy is strictly inclusive—putting European, Asian, Islamic, African, and Indigenous arguments into constructive two-way dialogue.",
                            3 to "Erasing genuine disagreements destroys the very dialectical friction that makes cross-cultural philosophy illuminating."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Taking Back Philosophy: A Multicultural Manifesto", "Bryan W. Van Norden", "Passionate, rigorous argument for making world philosophy central to modern education."),
                    HistorianSource("Cosmopolitanism & Attention, Not Self", "Kwame Anthony Appiah & Jonardon Ganeri", "Landmark exemplars of global ethics and fusion philosophy of mind.")
                )
            )
        )
    )
}

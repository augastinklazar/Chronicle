package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard

object IndianHistoryEra1To3 {

    val era1 = HistoricalEra(
        id = "ind_era1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "Prehistory, Harappa & The Vedic–Shramana Crucible",
        subtitle = "Rock shelters, baked-brick cities, iron ploughs, and an axial explosion of ideas",
        dateRange = "c. 30,000 BCE – 321 BCE",
        bannerResId = null,
        artifactName = "Steatite Unicorn Seal of Mohenjo-daro",
        artifactOrigin = "Indus Basin · c. 2300 BCE",
        artifactDescription = "Carved from soft soapstone and fired hard, Harappan seals stamped clay tags on merchant bundles bound for Mesopotamia—proof of standardized weights and long-distance trust.",
        lessons = listOf(
            HistoryLesson(
                id = "ind_era1_prehistory",
                eraId = "ind_era1",
                orderInEra = 1,
                title = "Stone, Ochre & First Villages",
                subtitle = "From Bhimbetka's painted sandstone overhangs to Mehrgarh's first mud-brick granaries",
                region = "Central India & Deccan",
                dateLabel = "30,000 – 3300 BCE",
                readMinutes = 6,
                xpReward = 110,
                hookQuestion = "Long before kings or cities existed in South Asia, how did early communities turn wild monsoon valleys into settled farms?",
                overviewSummary = "Across the sandstone shelters of Bhimbetka and the fertile Bolan Pass at Mehrgarh, early South Asian groups painted communal hunts, crafted microlith tools, and independently domesticated barley, humped zebu cattle, and cotton.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_pre_1",
                        chapterLabel = "CHAPTER I · ROCK ART",
                        heading = "The Painted Shelters of Bhimbetka",
                        dateStamp = "c. 30,000 – 8000 BCE",
                        narrative = "High in the Vindhya hills of central India, over 700 natural rock overhangs shelter thousands of ochre and white mineral paintings. Generations returned to the same walls—depicting bison hunts, honey gathering, masked dancers, and pregnant deer. These were not idle doodles; they were shared memory boards where foraging bands passed down seasonal tracking knowledge across millennia.",
                        primarySourceQuote = "Overlapping layers of hematite red and lime white preserve an unbroken visual diary from Upper Paleolithic hunters to Iron Age riders.",
                        primarySourceAuthor = "Archaeological Survey of Bhimbetka Rock Shelters (UNESCO)",
                        globalContextNote = "While artists painted Bhimbetka's caves in central India, Ice Age bands in Europe were painting Chauvet and Lascaux.",
                        proScholarNote = "Archaeologists distinguish Paleolithic heavy pebble tools (Sohan & Madrasian traditions) from Mesolithic microliths—tiny geometric chert blades hafted into bone or wood sickles as the Holocene climate warmed."
                    ),
                    StoryCard(
                        id = "ind_c_pre_2",
                        chapterLabel = "CHAPTER II · FIRST FARMS",
                        heading = "Mehrgarh and the Invention of Surplus",
                        dateStamp = "c. 7000 – 5000 BCE",
                        narrative = "At the foot of the Bolan Pass in Balochistan, the village of Mehrgarh marks South Asia's quiet revolution. Here, around 7000 BCE, families shifted from wild harvesting to sowing six-row barley and wheat, penning humped zebu cattle, and building compartmentalized mud-brick granaries. Remarkably, skeletons at Mehrgarh even show tiny precision holes drilled into molars with flint micro-drills—the world's earliest known dentistry.",
                        primarySourceQuote = "Compartmented mud-brick storerooms and lapis lazuli beads reveal both planned food security and overland exchange across mountain passes.",
                        primarySourceAuthor = "Jean-François Jarrige · Mehrgarh Excavation Reports",
                        globalContextNote = "Mehrgarh's mud-brick villages rose around the same time as Çatalhöyük in Anatolia and early millet settlements along China's Yellow River.",
                        proScholarNote = "Mehrgarh Period I (aceramic Neolithic, c. 7000–5500 BCE) also yields the earliest copper bead and cotton threads in the Old World, laying a continuous cultural foundation for the Indus urban boom.",
                        mythBust = "Prehistoric South Asian villages lived in total isolation until bronze-age empires built highways." to "Burials at Mehrgarh (c. 6500 BCE) already hold Arabian Sea shells, Iranian turquoise, and Afghan lapis lazuli—proving overland exchange networks predated cities by millennia."
                    ),
                    StoryCard(
                        id = "ind_c_pre_3",
                        chapterLabel = "CHAPTER III · REGIONAL CULTURES",
                        heading = "Burzahom, Ashmounds & Chalcolithic Copper",
                        dateStamp = "c. 4500 – 3300 BCE",
                        narrative = "India's Neolithic never followed a single script. In chilly Kashmir at Burzahom, settlers dug warm subterranean pit-houses and buried domestic dogs beside their owners. In the Deccan, pastoralists built towering burnt cattle-dung ashmounds to mark grazing territories. By 4000 BCE, wheel-thrown painted pottery and smelted copper linked village networks from Rajasthan's Khetri mines to the Indus floodplain.",
                        globalContextNote = "Regional ecological diversity—Kashmir winters, Indus floods, Deccan grasslands—shaped distinct Indian lifestyles millennia before any empire tried to unify them.",
                        proScholarNote = "Historians avoid a single-origin model: rice domestication in the middle Ganga (Lahuradewa, c. 6400 BCE) and millet/pulses in South India developed on independent ecological timelines."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_pre_1",
                        prompt = "Arrange these early South Asian milestones from earliest to latest.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pre_o1", "Bhimbetka hunter-gatherer rock art begins", "c. 30,000 BCE"),
                            ChronologyEventItem("pre_o2", "Mehrgarh mud-brick farming & zebu herding", "c. 7000 BCE"),
                            ChronologyEventItem("pre_o3", "Wheel-thrown pottery & Early Harappan towns", "c. 3300 BCE")
                        ),
                        historianExplanation = "South Asia moved gradually from Paleolithic rock-shelter foraging to Neolithic village agriculture at Mehrgarh, and finally to Chalcolithic copper-using towns."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_pre_2",
                        prompt = "Match each prehistoric site with its defining archaeological signature.",
                        pairs = listOf(
                            ConceptPair("pre_m1", "Bhimbetka", "Multi-millennia ochre cave paintings"),
                            ConceptPair("pre_m2", "Mehrgarh", "Earliest barley granaries & flint dentistry"),
                            ConceptPair("pre_m3", "Burzahom", "Kashmir winter pit-dwellings")
                        ),
                        historianExplanation = "Each site reveals how prehistoric communities ingeniously adapted to central Indian forests, Balochistan foothills, and Himalayan valleys."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_pre_3",
                        prompt = "Why do archaeologists consider Mehrgarh's turquoise, lapis lazuli, and marine-shell burials so significant?",
                        excerpt = "Excavated burials from c. 6500 BCE contain marine shells from the Arabian Sea alongside turquoise from Iran and lapis lazuli from northern Afghanistan.",
                        options = listOf(
                            "They suggest Mehrgarh was a coastal fishing harbor before tectonic uplift moved it inland",
                            "They prove early Neolithic villagers already participated in long-distance overland exchange corridors",
                            "They indicate Mehrgarh relied entirely on imported food rather than local barley farming",
                            "They show centralized imperial tax collectors already governed Balochistan"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Exotic stones and coastal shells hundreds of kilometers from their sources show that overland exchange corridors predated cities and empires by thousands of years.",
                        distractorNudges = mapOf(
                            0 to "Mehrgarh always sat inland at the Bolan Pass foothills—marine shells traveled over 500 km north via trade relays.",
                            2 to "Excavated sickle blades, charred barley grains, and compartmentalized granaries prove Mehrgarh grew its own surplus food.",
                            3 to "Organized empires lay four millennia in the future—this was village-to-village down-the-line trade."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("A History of Ancient and Early Medieval India", "Upinder Singh", "Standard university synthesis of South Asian prehistory and regional Neolithic sequences."),
                    HistorianSource("Mehrgarh: Field Reports 1974–1985", "Jean-François Jarrige", "Primary archaeological record of the Bolan Pass agricultural transition.")
                )
            ),
            HistoryLesson(
                id = "ind_era1_harappa",
                eraId = "ind_era1",
                orderInEra = 2,
                title = "The Indus–Saraswati Urban Web",
                subtitle = "Covered brick drains, binary stone weights, and cities without royal palaces",
                region = "Indus & Northwest",
                dateLabel = "2600 – 1900 BCE",
                readMinutes = 7,
                xpReward = 120,
                hookQuestion = "How did a civilization spanning over a million square kilometers build the ancient world's cleanest cities without leaving a single royal monument or standing army?",
                overviewSummary = "At its Mature peak, the Harappan civilization united Mohenjo-daro, Harappa, Dholavira, Rakhigarhi, and Lothal through standardized 1:2:4 bricks, precision chert weights, public sanitation, and maritime trade with Mesopotamia.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_har_1",
                        chapterLabel = "CHAPTER I · CIVIC ENGINEERING",
                        heading = "Grid Streets and the Great Bath",
                        dateStamp = "c. 2600 – 2200 BCE",
                        narrative = "Walk down a street in Mohenjo-daro around 2400 BCE and you would notice something astonishing: almost every home—large or modest—had a brick bathing platform connected by terracotta chutes to covered street drains fitted with removable inspection slabs. Bricks from Gujarat to Punjab followed an exact 1:2:4 height-width-length ratio, while Dholavira carved massive stone reservoirs to harvest desert monsoons.",
                        primarySourceQuote = "Each house opens onto a quiet courtyard rather than the dusty avenue, turning civic sanitation into a shared municipal right.",
                        primarySourceAuthor = "John Marshall & Jonathan Mark Kenoyer · Indus Urban Studies",
                        globalContextNote = "While Egypt poured monumental labor into royal pyramids at Giza, Harappan cities invested their collective surplus into wells, drains, and water reservoirs.",
                        proScholarNote = "Because excavations show no unmistakable royal palaces, colossal statues of kings, or lavish royal tombs, scholars debate whether Harappa was governed by merchant guilds, ritual councils, or confederated city elites."
                    ),
                    StoryCard(
                        id = "ind_c_har_2",
                        chapterLabel = "CHAPTER II · SEALS & MELUHHA",
                        heading = "Lothal's Tidal Dock and Sumerian Trade",
                        dateStamp = "c. 2350 – 2000 BCE",
                        narrative = "At Lothal on the Gujarat coast, engineers dug a brick-lined tidal basin connected to the Gulf of Khambhat. Ships loaded with carnelian beads, ivory combs, cotton cloth, and timber sailed across the Arabian Sea to Oman (Magan), Bahrain (Dilmun), and Sumer. Mesopotamian cuneiform tablets call this rich partner 'Meluhha'—and boast that Meluhhan ships moored directly at King Sargon's quay in Akkad.",
                        primarySourceQuote = "He moored the ships of Meluhha, the ships of Magan, and the ships of Dilmun at the quay of Akkad.",
                        primarySourceAuthor = "Royal Inscription of Sargon of Akkad · c. 2334 BCE",
                        globalContextNote = "Indus cubical chert weights doubled cleanly (1, 2, 4, 8, 16) up to 16, then shifted to decimal multiples—an international commercial language.",
                        proScholarNote = "The Indus script—over 400 signs carved mostly on brief steatite seals—remains undeciphered because no bilingual Rosetta-style inscription has been found and average texts are under five signs long."
                    ),
                    StoryCard(
                        id = "ind_c_har_3",
                        chapterLabel = "CHAPTER III · TRANSFORMATION",
                        heading = "Why the Great Cities De-Urbanized",
                        dateStamp = "c. 1900 – 1700 BCE",
                        narrative = "Forget the old textbook myth of a sudden foreign massacre. Modern paleoclimate cores and river geomorphology reveal a slower, subtler shift: a 200-year weakening of the Indian summer monsoon, the gradual drying of the Ghaggar-Hakra paleochannel, and the collapse of Mesopotamian trade demand around 1900 BCE. Families didn't vanish—they dispersed eastward into smaller farming villages across Haryana, Gujarat, and the Ganga doab.",
                        globalContextNote = "The same 4.2-kiloyear megadrought stressed Egypt's Old Kingdom and the Akkadian Empire simultaneously.",
                        proScholarNote = "Late Harappan (Localization Era) sites show continuity in pottery, bangle craft, and agriculture even after civic writing, standardized weights, and grid-planned metropolises faded.",
                        mythBust = "Indus Valley cities vanished overnight in a violent foreign massacre around 1900 BCE." to "Paleoclimate cores and skeletal forensics find no citywide slaughter; weakening monsoons, drying riverbeds, and collapsing Mesopotamian demand led families to disperse gradually eastward into smaller towns."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_har_1",
                        prompt = "Order the phases of the Harappan urban cycle.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("har_o1", "Early Harappan regional towns emerge", "c. 3300 BCE"),
                            ChronologyEventItem("har_o2", "Mature Harappan grid cities & Meluhha trade", "c. 2600 BCE"),
                            ChronologyEventItem("har_o3", "Monsoon shift & eastward village localization", "c. 1900 BCE")
                        ),
                        historianExplanation = "Harappan urbanism grew organically out of earlier regional towns, peaked for seven centuries, and gradually localized after climate and trade disruptions."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_har_2",
                        prompt = "Pair each Harappan city with its signature breakthrough.",
                        pairs = listOf(
                            ConceptPair("har_m1", "Dholavira", "Rock-cut desert water reservoirs"),
                            ConceptPair("har_m2", "Lothal", "Brick-lined maritime dockyard & bead factory"),
                            ConceptPair("har_m3", "Mohenjo-daro", "The Great Bath & covered street drainage")
                        ),
                        historianExplanation = "Harappan cities shared standardized weights and bricks yet tailored their engineering brilliantly to desert, coastal, and floodplain environments."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_har_3",
                        prompt = "What does the absence of colossal royal tombs or victory stelae in Harappan cities suggest to archaeologists?",
                        excerpt = "Across Mohenjo-daro and Harappa, standardized civic infrastructure outweighs displays of individual monarchic vanity.",
                        options = listOf(
                            "Harappan cities lacked any wealth differences or social stratification whatsoever",
                            "Mesopotamian kings in Akkad governed Mohenjo-daro directly through colonial governors",
                            "Authority was likely coordinated by civic councils, merchant elites, or ritual institutions rather than autocratic warlord kings",
                            "Harappan communities rejected urban planning in favor of temporary seasonal camps"
                        ),
                        correctIndex = 2,
                        historianExplanation = "The material record points toward decentralized civic, guild, or ritual coordination rather than autocratic pharaonic monarchy—even though house sizes still reveal wealth differences.",
                        distractorNudges = mapOf(
                            0 to "Careful! Smaller vs. multi-story courtyard houses and luxury carnelian/gold jewelry still show wealth hierarchy—just without colossal kingly tombs.",
                            1 to "Akkadian records describe Meluhha as an independent trading partner whose ships visited Sumer, not a conquered province.",
                            3 to "Kiln-fired 1:2:4 bricks and deep stone reservoirs at Dholavira represent some of the most permanent civic engineering of the Bronze Age."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Ancient Cities of the Indus Valley Civilization", "Jonathan Mark Kenoyer", "Craft specialization, trade networks, and urban governance."),
                    HistorianSource("The Indus: Lost Civilizations", "Andrew Robinson", "Accessible synthesis of script research and climate evidence.")
                )
            ),
            HistoryLesson(
                id = "ind_era1_vedic",
                eraId = "ind_era1",
                orderInEra = 3,
                title = "Vedic Pastoralists to Iron Kingdoms",
                subtitle = "Oral hymns, horse chariots, iron axes, and the rise of sixteen Mahajanapadas",
                region = "Indo-Gangetic Plains",
                dateLabel = "1500 – 600 BCE",
                readMinutes = 6,
                xpReward = 115,
                hookQuestion = "How did mobile cattle-herding clans of Punjab transform into settled kingdoms ruling fortified cities across the Gangetic plains?",
                overviewSummary = "Between the Early Vedic Rigvedic hymns of the Sapta Sindhu and the Later Vedic expansion into the Ganga valley, iron tools, rice agriculture, and shifting social assemblies forged India's first territorial states.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_ved_1",
                        chapterLabel = "CHAPTER I · ORAL ARCHIVE",
                        heading = "Hymns of the Seven Rivers",
                        dateStamp = "c. 1500 – 1000 BCE",
                        narrative = "For centuries, the Rigveda was never written down—it was memorized syllable by syllable with intricate vocal pitch rules that turned human memory into a fault-tolerant hard drive. Its 1,028 hymns paint a vivid portrait of Early Vedic society in the Punjab riverlands: semi-nomadic clans measuring wealth in cattle (gavishti literally meant 'search for cows'), debating in popular assemblies called Sabha and Samiti, and praying to elemental forces like Agni (fire) and Indra.",
                        primarySourceQuote = "Assemble, speak together; let your minds be all of one accord, as ancient gods unanimous sit down to their appointed share.",
                        primarySourceAuthor = "Rigveda 10.191 (Samjnana Sukta · Hymn of Concord)",
                        globalContextNote = "Rigvedic Sanskrit shares deep grammatical roots with Avestan Iranian, Greek, and Latin—part of the Indo-European linguistic web.",
                        proScholarNote = "In the Early Vedic period, varna was relatively fluid and occupational; rigid birth-based hierarchy crystallized later as agrarian landholding expanded in the Ganga basin."
                    ),
                    StoryCard(
                        id = "ind_c_ved_2",
                        chapterLabel = "CHAPTER II · IRON & RICE",
                        heading = "Clearing the Ganga Forests",
                        dateStamp = "c. 1000 – 600 BCE",
                        narrative = "As groups moved eastward from Punjab into the lush, rain-soaked Ganga-Yamuna doab, two game-changers collided: iron metallurgy (krishna ayas, 'black metal') and wet-rice cultivation. Iron-tipped ploughshares cut heavy alluvial clay, multiplying food yields. Mobile tribes (jana) anchored themselves to named territories (janapada)—like Kuru, Panchala, and Kosala—where chiefs evolved into hereditary kings performing grand horse sacrifices (Ashvamedha).",
                        globalContextNote = "Around the same centuries, iron ploughs and territorial states were also transforming Zhou China and Archaic Greece.",
                        proScholarNote = "Archaeologists link the Later Vedic heartland with Painted Grey Ware (PGW) pottery (c. 1100–600 BCE), followed by Northern Black Polished Ware (NBPW) during the Second Urbanization."
                    ),
                    StoryCard(
                        id = "ind_c_ved_3",
                        chapterLabel = "CHAPTER III · SOCIAL SHIFT",
                        heading = "From Assemblies to Sixteen Great Realms",
                        dateStamp = "c. 700 – 600 BCE",
                        narrative = "Surplus grain funded artisans, coin minters, tax collectors, and standing soldiers—while weakening older tribal assemblies. By 600 BCE, sixteen great realms (Mahajanapadas) stretched from Gandhara in the northwest to Avanti in central India and Magadha in Bihar. Not all were monarchies: the Vajji confederacy at Vaishali operated as an oligarchic republic (Gana-Sangha) where clan elders voted on laws and war.",
                        primarySourceQuote = "So long as the Vajjis hold full and frequent assemblies and meet in concord, they may be expected to prosper and not decline.",
                        primarySourceAuthor = "Mahaparinibbana Sutta (recording the Buddha on the Vajji Republic)",
                        globalContextNote = "The Vajji Gana-Sangha debated policy in council halls at the very same time Athens was experimenting with civic assemblies.",
                        proScholarNote = "Meanwhile, the Upanishads began questioning elaborate animal sacrifices altogether, shifting spiritual inquiry inward toward Brahman (cosmic reality), Atman (self), and Karma.",
                        mythBust = "Ancient India was ruled exclusively by hereditary kings from the very start of the Vedic age." to "Early Vedic clans deliberated in consultative Sabha and Samiti assemblies, and by 600 BCE non-monarchical republics (Gana-Sanghas) like the Vajjis and Shakyas voted on policy in council halls."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_ved_1",
                        prompt = "Sequence the socio-economic transformation of the Vedic era.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ved_o1", "Rigvedic pastoral clans in Punjab riverlands", "c. 1500 BCE"),
                            ChronologyEventItem("ved_o2", "Iron tools & settled farming in Ganga-Yamuna doab", "c. 1000 BCE"),
                            ChronologyEventItem("ved_o3", "Sixteen Mahajanapadas & Gana-Sangha republics", "c. 600 BCE")
                        ),
                        historianExplanation = "Iron metallurgy and fertile eastern river plains enabled pastoral clans to settle into surplus-generating territorial kingdoms and republics."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_ved_2",
                        prompt = "Match each Vedic-era institution to its historical meaning.",
                        pairs = listOf(
                            ConceptPair("ved_m1", "Sabha & Samiti", "Early Vedic tribal consultative assemblies"),
                            ConceptPair("ved_m2", "Gana-Sangha", "Non-monarchical clan republic like the Vajjis"),
                            ConceptPair("ved_m3", "Upanishads", "Philosophical texts emphasizing inner knowledge over ritual")
                        ),
                        historianExplanation = "Early Indian politics and thought contained vigorous debate—balancing monarchy against republics and ritual against philosophy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_ved_3",
                        prompt = "Why did the center of political and economic gravity shift eastward from Punjab to the Ganga basin after 1000 BCE?",
                        excerpt = "Heavy monsoon rains, fertile alluvial soil, and iron-tipped ploughshares unlocked massive rice surpluses.",
                        options = listOf(
                            "Higher wet-rice agricultural surpluses and access to eastern iron ore supported larger cities, tax bases, and standing armies",
                            "Early Vedic clans abandoned cattle herding immediately after arriving in South Asia",
                            "Persian imperial taxes forced northwestern kingdoms to abandon Punjab permanently",
                            "Maritime spice ports along the Yamuna River drew all inland kingdoms eastward"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Ecological advantage—fertile Gangetic alluvium paired with iron metallurgy—made the eastern plains the economic engine of India's Second Urbanization.",
                        distractorNudges = mapOf(
                            1 to "Cattle remained central to Rigvedic wealth for centuries; the eastward shift unfolded gradually over 1000–600 BCE as farming intensified.",
                            2 to "Achaemenid Persian satrapies did not reach Gandhara until c. 518 BCE—centuries after the Gangetic shift was already underway.",
                            3 to "The Yamuna is an inland river, not a maritime coast—agricultural grain surplus and river transport drove this shift."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Early India: From the Origins to AD 1300", "Romila Thapar", "Classic analysis of lineage-to-state transition in the Gangetic valley."),
                    HistorianSource("The Rigveda", "Translated by Stephanie Jamison & Joel Brereton", "Authoritative modern English translation of the earliest Vedic corpus.")
                )
            ),
            HistoryLesson(
                id = "ind_era1_shramana",
                eraId = "ind_era1",
                orderInEra = 4,
                title = "The Shramana Revolution",
                subtitle = "How merchants, cities, and wandering seekers sparked Buddhism, Jainism, and Ajivika thought",
                region = "Magadha & Ganga Basin",
                dateLabel = "600 – 400 BCE",
                readMinutes = 7,
                xpReward = 120,
                hookQuestion = "Why did some of history's most influential ethical movements erupt in the exact same bustling cities of eastern India within a single century?",
                overviewSummary = "As punch-marked silver coins and busy urban markets reshaped the Ganga valley, Shramana ('striver') thinkers—led by Siddhartha Gautama and Vardhamana Mahavira—challenged birth hierarchy and animal sacrifice with ethics of compassion, non-violence, and everyday vernacular teaching.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_shr_1",
                        chapterLabel = "CHAPTER I · URBAN DISCONTENT",
                        heading = "Coins, Cities, and New Questions",
                        dateStamp = "c. 600 – 500 BCE",
                        narrative = "Around 600 BCE, towns like Rajagriha, Shravasti, and Vaishali buzzed with punch-marked silver coins (karshapanas), guild bankers (sreshthins), and caravan roads. Yet older Vedic rules looked down on urban money-lending, demanded costly cattle sacrifices that hurt farmers, and locked status by birth. Into this friction stepped wandering philosophers called Shramanas—teachers who argued that moral action, not lineage, defines a human being.",
                        globalContextNote = "Historian Karl Jaspers called this the 'Axial Age': Confucius in China, Socrates in Greece, and the Buddha and Mahavira in India all questioned inherited tradition around the same era.",
                        proScholarNote = "Besides Buddhism and Jainism, the Shramana ferment included Makkhali Gosala's deterministic Ajivikas and the skeptical materialist Charvakas (Lokayata), proving early India prized open philosophical debate."
                    ),
                    StoryCard(
                        id = "ind_c_shr_2",
                        chapterLabel = "CHAPTER II · AHIMSA & ANEKANTAVADA",
                        heading = "Mahavira and Radical Non-Violence",
                        dateStamp = "c. 599 – 527 BCE",
                        narrative = "Born into a Gana-Sangha noble family near Vaishali, Vardhamana Mahavira—the 24th Tirthankara of Jainism—taught that every living being, down to tiny invisible organisms, possesses a soul deserving protection. His core principles of Ahimsa (non-harm) and Anekantavada (many-sidedness of truth: that no single viewpoint captures all of reality) resonated deeply with urban merchants and artisans seeking peaceful commerce.",
                        primarySourceQuote = "All breathing, existing, living, sentient creatures should not be slain, nor treated with violence, nor abused, nor tormented.",
                        primarySourceAuthor = "Acharanga Sutra · Early Jain Canon",
                        globalContextNote = "Jain Anekantavada anticipated modern pluralism by arguing that competing claims often reflect partial angles on a complex truth.",
                        proScholarNote = "Both Mahavira and the Buddha preached in regional Prakrits (Ardhamagadhi and Pali) rather than ritual Sanskrit, democratizing philosophy for women, artisans, and working communities."
                    ),
                    StoryCard(
                        id = "ind_c_shr_3",
                        chapterLabel = "CHAPTER III · THE MIDDLE PATH",
                        heading = "The Buddha and the Sangha",
                        dateStamp = "c. 563 – 483 BCE",
                        narrative = "Siddhartha Gautama, raised in the Shakya republic on the Himalayan foothills, tested both palace luxury and extreme starvation before discovering the Middle Path beneath the Bodhi tree at Bodh Gaya. His diagnosis was crisp as a physician's chart: life holds suffering (dukkha), driven by craving, which eases through ethical conduct and mindful awareness. Crucially, he organized the Sangha—a disciplined monastic community open across caste lines and, after persuasion by his aunt Mahapajapati Gotami, to women as Bhikkhunis.",
                        primarySourceQuote = "Not by birth is one an outcast; not by birth is one a brahmin. By deeds alone is one an outcast; by deeds alone is one a brahmin.",
                        primarySourceAuthor = "Vasala Sutta · Sutta Nipata (Pali Canon)",
                        globalContextNote = "From this eastern Indian movement, Buddhism would travel along Silk Road caravans and ocean monsoons to shape Sri Lanka, Tibet, China, Korea, Japan, and Southeast Asia.",
                        proScholarNote = "The Sangha modeled its voting quorum, consensus rules, and property-in-common directly on the parliamentary procedures of the ancient Gana-Sangha republics.",
                        mythBust = "Early Buddhist and Jain movements were purely otherworldly retreats disconnected from cities and trade." to "They emerged inside the booming urban markets of 6th-century BCE eastern India, preached in everyday Prakrits, and were heavily endowed by guild bankers (sreshthins) along caravan highways."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_shr_1",
                        prompt = "Trace the causal flow of the Shramana Revolution.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("shr_o1", "Punch-marked coins & Gangetic market cities grow", "c. 600 BCE"),
                            ChronologyEventItem("shr_o2", "Mahavira & the Buddha teach in local Prakrits", "c. 530 BCE"),
                            ChronologyEventItem("shr_o3", "First Buddhist Council compiles oral teachings at Rajagriha", "c. 483 BCE")
                        ),
                        historianExplanation = "Urban prosperity created new social classes whose ethical needs fueled Shramana movements, which were institutionalized in councils and monastic orders."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_shr_2",
                        prompt = "Match each Shramana concept with its core idea.",
                        pairs = listOf(
                            ConceptPair("shr_m1", "Anekantavada", "Truth has many sides; avoid rigid dogmatism"),
                            ConceptPair("shr_m2", "Sangha", "Self-governing monastic community open beyond birth"),
                            ConceptPair("shr_m3", "Prakrit & Pali", "Everyday spoken languages used to reach all people")
                        ),
                        historianExplanation = "Vernacular accessibility and institutional organization allowed Shramana ideas to outlast every ancient dynasty."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_shr_3",
                        prompt = "Why did urban guild merchants (sreshthins) enthusiastically endow Buddhist and Jain monasteries along trade routes?",
                        excerpt = "Merchants financed caves, stupas, and rest houses along caravan routes while embracing ethical codes that valued thrift, honesty, and non-violence.",
                        options = listOf(
                            "Monasteries served as military forts that protected merchant caravans with armed guards",
                            "Shramana ethics respected honest commerce, opposed costly cattle slaughter, and welcomed donors regardless of birth status",
                            "Buddhist and Jain monks exempted merchants from paying any royal customs tolls",
                            "Older Vedic schools had already disappeared across northern India by 600 BCE"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Buddhist and Jain ethics aligned closely with commercial trust, agricultural preservation, and urban mobility while recognizing merchants' civic dignity.",
                        distractorNudges = mapOf(
                            0 to "Monasteries offered peaceful lodging, literacy, and trust networks along trade routes—not armed mercenaries.",
                            2 to "Kings still levied customs tolls on caravans; monasteries conferred moral legitimacy and community hospitality, not tax immunity.",
                            3 to "Vedic traditions remained vibrant and influential—it was precisely the social friction with older birth-based ritual norms that drew merchants to Shramana orders."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Wonder That Was India", "A. L. Basham", "Lucid survey of Shramana schools, Charvakas, Ajivikas, and monastic ethics."),
                    HistorianSource("In the Buddha's Words", "Bhikkhu Bodhi", "Thematic anthology of early Pali Nikaya discourses.")
                )
            ),
            HistoryLesson(
                id = "ind_era1_magadha",
                eraId = "ind_era1",
                orderInEra = 5,
                title = "Magadha, Nandas & Alexander's Frontier",
                subtitle = "Iron ore, war elephants, river fortresses, and the standoff on the Beas River",
                region = "Magadha & Ganga Basin",
                dateLabel = "544 – 321 BCE",
                readMinutes = 6,
                xpReward = 125,
                hookQuestion = "Out of sixteen competing realms, why did Magadha—a single kingdom in southern Bihar—swallow all its rivals and make Alexander the Great's veteran army refuse to march further?",
                overviewSummary = "Blessed with rich Chotanagpur iron mines, dense elephant forests, and a river-junction capital at Pataliputra, Magadha grew under the Haryankas and Nandas into South Asia's first superpower just as Alexander reached Punjab.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_mag_1",
                        chapterLabel = "CHAPTER I · GEOGRAPHIC JACKPOT",
                        heading = "Why Magadha Won the Sixteen-Way Race",
                        dateStamp = "c. 544 – 450 BCE",
                        narrative = "If you were designing an ancient superpower on a map, you would place it exactly where Magadha sat. To its south lay the Chotanagpur plateau's vast iron veins for superior weapons and ploughs, plus dense timber forests teeming with wild elephants—the ancient world's armored tanks. To its north flowed the Ganga, Son, and Gandak rivers, where King Ajatashatru fortified Pataliputra (modern Patna) as an impregnable 'water fort' (jaladurga) taxing every river barge.",
                        globalContextNote = "Just as the Nile united Egypt by boat, the Ganga river highway let Magadha move grain and troops far faster than overland rivals.",
                        proScholarNote = "King Bimbisara blended diplomacy with strategy—marrying into Kosala, Vaishali, and Madra—while annexing Anga to seize the river port of Champa, opening access to the Bay of Bengal."
                    ),
                    StoryCard(
                        id = "ind_c_mag_2",
                        chapterLabel = "CHAPTER II · THE NANDA ENGINE",
                        heading = "Mahapadma Nanda's First Subcontinental Treasury",
                        dateStamp = "c. 345 – 321 BCE",
                        narrative = "In the 4th century BCE, Mahapadma Nanda broke traditional aristocratic norms by founding a non-Kshatriya dynasty that centralized taxation, excavated irrigation canals as far away as Kalinga, and maintained a colossal standing army—reported by Greek writers as 200,000 infantry, 20,000 cavalry, and thousands of war elephants. Magadha was no longer a regional kingdom; it was an imperial machine.",
                        primarySourceQuote = "The king of the Gangaridai and Prasii awaits them with eighty thousand horsemen, two hundred thousand footmen, and six thousand fighting elephants.",
                        primarySourceAuthor = "Plutarch · Life of Alexander (reporting intelligence heard in Punjab)",
                        globalContextNote = "Nanda fiscal centralization—standard weights, salaried troops, canal taxes—created the exact administrative runway the Mauryas would soon inherit.",
                        proScholarNote = "Later Indian texts remember the last Nanda ruler, Dhana Nanda, as enormously wealthy yet resented for heavy taxation—creating the political opening exploited by Chandragupta Maurya and Kautilya."
                    ),
                    StoryCard(
                        id = "ind_c_mag_3",
                        chapterLabel = "CHAPTER III · HYDASPES TO BEAS",
                        heading = "Alexander at the Edge of the Monsoon",
                        dateStamp = "326 BCE",
                        narrative = "In 326 BCE, Alexander of Macedon crossed the Khyber Pass into the fragmented northwest, allied with Taxila's king Ambhi, and fought a fierce, rain-soaked battle against King Porus on the Jhelum (Hydaspes) River. Though Alexander won and reinstated Porus as an ally, his exhausted soldiers—drenched by seventy days of relentless Indian monsoon and terrified by reports of the Nanda elephant corps waiting across the Ganga—mutinied on the banks of the Beas River and forced a retreat.",
                        primarySourceQuote = "The battle with Porus depressed the spirits of the Macedonians and made them very unwilling to advance further into India.",
                        primarySourceAuthor = "Plutarch · Life of Alexander",
                        globalContextNote = "Alexander's brief Punjab campaign left behind Greek-speaking garrisons in Bactria and Gandhara, sparking centuries of Indo-Greek art, coinage, and astronomy exchange.",
                        proScholarNote = "Notice the Rashomon contrast: Greek chroniclers treat 326 BCE as a world-altering triumph, while contemporary Indian Sanskrit and Pali texts barely mention Alexander—for India, the bigger shock was the Mauryan overthrow of the Nandas five years later.",
                        mythBust = "Alexander the Great conquered India and permanently reshaped the Gangetic heartland." to "Alexander never crossed the Beas River into the Ganga plains—his exhausted troops mutinied in Punjab at reports of the massive Nanda army, and his northwestern satrapies collapsed within years of his death."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_mag_1",
                        prompt = "Order the rise of Magadha and the northwestern frontier encounter.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("mag_o1", "Bimbisara annexes Anga & expands Magadha", "c. 544 BCE"),
                            ChronologyEventItem("mag_o2", "Nandas centralize taxation & build giant elephant corps", "c. 345 BCE"),
                            ChronologyEventItem("mag_o3", "Alexander fights Porus & halts at the Beas River", "326 BCE")
                        ),
                        historianExplanation = "Magadha's two-century buildup under Haryankas and Nandas produced a superpower formidable enough to deter Alexander's mutinous veterans."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_mag_2",
                        prompt = "Connect each strategic asset to how it strengthened Magadha.",
                        pairs = listOf(
                            ConceptPair("mag_m1", "Pataliputra", "Three-river junction controlling Gangetic trade tolls"),
                            ConceptPair("mag_m2", "Chotanagpur Iron", "Abundant ore for superior weapons and ploughshares"),
                            ConceptPair("mag_m3", "War Elephants", "Heavy shock force that terrified Macedonian cavalry")
                        ),
                        historianExplanation = "Magadha combined geography, metallurgy, ecology, and river logistics better than any rival Mahajanapada."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_mag_3",
                        prompt = "How did Alexander's brief Punjab campaign unintentionally accelerate Mauryan unification?",
                        excerpt = "By shattering the small independent republics and kingdoms of Punjab and then retreating, Alexander left a power vacuum across the northwest.",
                        options = listOf(
                            "Alexander signed a permanent alliance handing the Nanda throne directly to Chandragupta",
                            "Macedonian engineers built the royal highways connecting Pataliputra to Kalinga",
                            "Weakening the northwest's small autonomous polities enabled Chandragupta Maurya to merge Punjab and Magadha into one empire",
                            "Porus marched eastward after 326 BCE to conquer the Nanda capital"
                        ),
                        correctIndex = 2,
                        historianExplanation = "After Alexander retreated and died in 323 BCE, Chandragupta Maurya swept up the fractured northwestern satrapies and united them with the Nanda heartland.",
                        distractorNudges = mapOf(
                            0 to "Alexander never conquered or controlled the Nanda Empire—Chandragupta toppled Dhana Nanda himself around 321 BCE.",
                            1 to "The Grand Royal Road (Uttarapatha) grew from indigenous Mauryan and earlier Gangetic trade arteries.",
                            3 to "Porus remained a northwestern ruler in Punjab; it was Chandragupta Maurya and Kautilya who overthrew the Nandas."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Campaigns of Alexander", "Arrian", "Primary Greek military account of the Hydaspes crossing and Beas mutiny."),
                    HistorianSource("A History of Ancient and Early Medieval India", "Upinder Singh", "Detailed ecological and political analysis of Magadha's hegemony.")
                )
            )
        )
    )

    val era2 = HistoricalEra(
        id = "ind_era2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Classical Empires, Sangam South & Golden Networks",
        subtitle = "Stone edicts of Dhamma, Silk Road crossroads, Tamil Sangam ports, and classical science",
        dateRange = "321 BCE – 750 CE",
        bannerResId = null,
        artifactName = "Lion Capital of Ashoka at Sarnath",
        artifactOrigin = "Varanasi · c. 250 BCE",
        artifactDescription = "Mirror-polished Chunar sandstone sculpted atop a 24-spoke Dharmachakra—India's national emblem, announcing governance by moral persuasion rather than brute conquest.",
        lessons = listOf(
            HistoryLesson(
                id = "ind_era2_maurya",
                eraId = "ind_era2",
                orderInEra = 1,
                title = "The Mauryan State & Ashoka's Dhamma",
                subtitle = "From Kautilya's spy-and-tax blueprint to rock edicts carved in four scripts",
                region = "Magadha & Ganga Basin",
                dateLabel = "321 – 185 BCE",
                readMinutes = 7,
                xpReward = 125,
                hookQuestion = "How did a victorious emperor respond to the horror of his own conquest by inventing the ancient world's most ambitious public-ethics broadcast?",
                overviewSummary = "Chandragupta Maurya built South Asia's first pan-subcontinental empire, guided by statecraft traditions like the Arthashastra; his grandson Ashoka transformed imperial legitimacy after the Kalinga War into Dhamma—carved on rocks and pillars from Afghanistan to Karnataka.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_mau_1",
                        chapterLabel = "CHAPTER I · IMPERIAL BLUEPRINT",
                        heading = "Chandragupta, Kautilya, and Megasthenes",
                        dateStamp = "321 – 297 BCE",
                        narrative = "In 321 BCE, Chandragupta Maurya toppled the Nandas and soon outmaneuvered Seleucus Nicator, Alexander's eastern successor—trading 500 war elephants for Afghanistan and Balochistan plus a Greek ambassador named Megasthenes. Megasthenes marveled at wooden-walled Pataliputra, where municipal boards registered births, inspected weights, and looked after foreign travelers. Meanwhile, Kautilya's Arthashastra treated statecraft as a hard-nosed science of treasury audits, irrigation dams, and counter-espionage.",
                        primarySourceQuote = "In the happiness of his subjects lies the king's happiness; in their welfare his welfare.",
                        primarySourceAuthor = "Kautilya · Arthashastra 1.19.34",
                        globalContextNote = "Mauryan Pataliputra was roughly twice the size of contemporary Rome and predated China's Qin unification by a full century.",
                        proScholarNote = "Modern scholarship notes the Arthashastra was compiled over several centuries (c. 300 BCE–300 CE), and that the Mauryan Empire ruled as a hub-and-spoke network—tightly administering core basins while granting autonomy to forest and frontier zones."
                    ),
                    StoryCard(
                        id = "ind_c_mau_2",
                        chapterLabel = "CHAPTER II · KALINGA TURNING POINT",
                        heading = "Ashoka Speaks Directly in Stone",
                        dateStamp = "c. 261 – 232 BCE",
                        narrative = "Around 261 BCE, Emperor Ashoka conquered Kalinga (modern Odisha). Instead of bragging like other ancient conquerors, he did something unprecedented: he carved his remorse into Major Rock Edict XIII, mourning 100,000 dead and 150,000 deported. From then on, he vowed 'conquest by Dhamma'—not a single sect, but a civic ethic of non-violence, mutual respect among all faiths, shade trees, roadside wells, and hospitals for humans and animals alike.",
                        primarySourceQuote = "Whoever honors his own sect and disparages another man's sect out of devotion to his own does the greatest harm to his own sect. Concord alone is meritorious.",
                        primarySourceAuthor = "Emperor Ashoka · Major Rock Edict XII (c. 256 BCE)",
                        globalContextNote = "Ashoka dispatched diplomatic missions of Dhamma to Sri Lanka and the Hellenistic kings of Syria, Egypt, Macedonia, and Cyrene.",
                        proScholarNote = "Ashoka's edicts were tailored to local readers: Brahmi script across most of India, Kharoshthi in the northwest, and Greek and Aramaic in Kandahar—proof of a multilingual public sphere."
                    ),
                    StoryCard(
                        id = "ind_c_mau_3",
                        chapterLabel = "CHAPTER III · LEGACY IN STONE",
                        heading = "Why the Empire Fractured—and Endured",
                        dateStamp = "232 – 185 BCE",
                        narrative = "After Ashoka's death in 232 BCE, holding together an empire stretching from Kandahar to Mysore without fast communications strained imperial finances. Provincial governors broke away, and in 185 BCE general Pushyamitra Shunga ended the dynasty. Yet Ashoka's visual grammar survived: in 1837, James Prinsep deciphered Brahmi script from his pillars, restoring the forgotten emperor to history—and in 1947, independent India placed his 24-spoke wheel at the heart of its national flag.",
                        globalContextNote = "Brahmi, standardized across Ashoka's inscriptions, became the ancestral mother script of Devanagari, Tamil, Bengali, Telugu, Tibetan, and Thai scripts.",
                        proScholarNote = "Historian Romila Thapar stresses that Mauryan decline owed less to 'pacifist weakness' than to fiscal strain, uneven regional economies, and the challenge of maintaining a massive salaried bureaucracy.",
                        mythBust = "Ashoka's turn to non-violence destroyed the Mauryan military and caused the empire's collapse." to "Ashoka retained his standing army and ruled stably for nearly four decades; historians attribute later Mauryan decline to fiscal overextension across uneven regional economies rather than pacifism."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_mau_1",
                        prompt = "Put these Mauryan milestones in chronological order.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("mau_o1", "Chandragupta Maurya founds empire at Pataliputra", "321 BCE"),
                            ChronologyEventItem("mau_o2", "Kalinga War triggers Ashoka's turn to Dhamma", "c. 261 BCE"),
                            ChronologyEventItem("mau_o3", "Ashoka inscribes multilingual Rock & Pillar Edicts", "c. 256 BCE")
                        ),
                        historianExplanation = "Chandragupta forged the imperial state, Kalinga transformed Ashoka's ideology, and the edicts broadcast Dhamma across the subcontinent."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_mau_2",
                        prompt = "Match each Mauryan source or script to its historical role.",
                        pairs = listOf(
                            ConceptPair("mau_m1", "Arthashastra", "Treatise on taxation, governance, and welfare"),
                            ConceptPair("mau_m2", "Indica (Megasthenes)", "Greek envoy's eyewitness account of Pataliputra"),
                            ConceptPair("mau_m3", "Brahmi Script", "Ancestor of most modern Indian & SE Asian scripts")
                        ),
                        historianExplanation = "Combining indigenous treatises, foreign accounts, and epigraphic stone edicts lets historians cross-check Mauryan governance."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_mau_3",
                        prompt = "Why did Ashoka carve Major Rock Edict XIII across the empire EXCEPT inside Kalinga itself?",
                        excerpt = "In Kalinga (Dhauli and Jaugada), Ashoka replaced Edict XIII's battlefield remorse with Separate Edicts ordering judges to treat locals gently like their own children.",
                        options = listOf(
                            "Kalinga remained an independent kingdom outside Mauryan provincial administration",
                            "Ashoka practiced audience-aware statecraft, avoiding re-inflaming raw grief while instructing local judges to govern Kalinga fairly",
                            "Brahmi script was not yet readable in coastal Odisha during Ashoka's reign",
                            "Provincial governors in Kalinga quietly erased Edict XIII without Ashoka's approval"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Ashoka's Dhamma was both sincere moral reform and sophisticated political communication tailored to heal wounds and hold a diverse empire together.",
                        distractorNudges = mapOf(
                            0 to "Dhauli and Jaugada are both inside Kalinga and carry Ashoka's own Separate Kalinga Edicts—proving Kalinga was governed as a Mauryan province.",
                            2 to "The Separate Kalinga Edicts at Dhauli and Jaugada are carved in crisp Brahmi script right on site.",
                            3 to "The text at Dhauli was intentionally composed as bespoke Separate Edicts in Ashoka's own royal voice, not a vandalized replacement."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Asoka and the Decline of the Mauryas", "Romila Thapar", "Landmark study distinguishing personal Buddhism from imperial Dhamma."),
                    HistorianSource("Ashoka in Ancient India", "Nayanjot Lahiri", "Intimate biographical reading of Ashoka's inscriptions in their physical landscapes.")
                )
            ),
            HistoryLesson(
                id = "ind_era2_crossroads",
                eraId = "ind_era2",
                orderInEra = 2,
                title = "Silk Road Crossroads: Kushanas & Satavahanas",
                subtitle = "Gold dinaras, Roman pepper fleets, Gandhara Buddhas, and Deccan rock-cut caves",
                region = "Deccan Plateau",
                dateLabel = "185 BCE – 300 CE",
                readMinutes = 6,
                xpReward = 120,
                hookQuestion = "Everyone talks about big empires—so why was India's supposedly 'fragmented' post-Mauryan age actually its richest era of global trade and artistic fusion?",
                overviewSummary = "Far from a dark age, 185 BCE to 300 CE plugged India straight into the overland Silk Road under the Kushanas and the Red Sea–Indian Ocean spice highway under the Satavahanas, spawning Gandhara and Mathura sculpture and booming artisan guilds.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_cro_1",
                        chapterLabel = "CHAPTER I · SILK ROAD HUB",
                        heading = "Kanishka and the Cosmopolitan Kushanas",
                        dateStamp = "c. 78 – 150 CE",
                        narrative = "Originating as Central Asian Yuezhi nomads, the Kushanas built a bridge empire spanning Bactria, Peshawar, and Mathura. Under Emperor Kanishka, their gold dinaras honored Greek, Iranian, Hindu, and Buddhist deities side by side! Sitting astride both the Silk Road and the Indus port of Barbarikon, Kushana patronage catalyzed the first human statues of the Buddha—blending Hellenistic drapery in Gandhara with indigenous vitality in Mathura.",
                        primarySourceQuote = "King of Kings, Kanishka the Kushana, issued gold coins bearing the Greek legend BODDO beside Shiva, Nana, and Helios.",
                        primarySourceAuthor = "Kushana Numismatic Archive · British Museum & National Museum",
                        globalContextNote = "At the exact same moment, Roman legions guarded the Rhine, Parthians ruled Persia, and Han China anchored the eastern Silk Road.",
                        proScholarNote = "Kanishka's 78 CE accession is widely linked to the Saka Era calendar still used as India's official national civil calendar alongside the Gregorian."
                    ),
                    StoryCard(
                        id = "ind_c_cro_2",
                        chapterLabel = "CHAPTER II · DECCAN ARTERIES",
                        heading = "Satavahanas, Guilds, and Karle's Caves",
                        dateStamp = "c. 100 BCE – 220 CE",
                        narrative = "Across the Deccan plateau, the Satavahanas (notably Gautamiputra Satakarni, who proudly took matronymics honoring his mother Gautami Balashri) controlled the mountain passes linking inland cities to Arabian Sea ports like Bharuch and Sopara. Merchant and craft guilds (shrenis)—weavers, potters, perfumers—acted like modern banks, taking cash deposits and paying perpetual interest to fund magnificent rock-cut Buddhist chaityas at Karle and Ajanta.",
                        globalContextNote = "Satavahana lead and silver coins stamped with twin-masted sailing ships celebrate India's thriving maritime commerce across both seas.",
                        proScholarNote = "Satavahana rulers also pioneered tax-free land grants (brahmadeya and monastic grants) inscribed on cave walls—a fiscal pattern that reshaped medieval Indian rural society."
                    ),
                    StoryCard(
                        id = "ind_c_cro_3",
                        chapterLabel = "CHAPTER III · ROMAN GOLD DRAIN",
                        heading = "Pliny's Complaint About Indian Luxuries",
                        dateStamp = "c. 50 – 100 CE",
                        narrative = "Once sailors mastered the predictable reversal of Indian Ocean monsoon winds, over a hundred Roman-Egyptian ships sailed to western India every year. They brought silver and gold coins and hauled back Malabar black pepper, fine cotton muslins, ivory, pearls, and Wootz crucible steel. Roman senator Pliny the Elder was furious—complaining in 77 CE that India drained at least 50 million sesterces of Roman bullion every single year!",
                        primarySourceQuote = "There is no year in which India does not drain the Roman Empire of more than fifty million sesterces, sending back wares sold among us at a hundred times their prime cost.",
                        primarySourceAuthor = "Pliny the Elder · Natural History (77 CE)",
                        globalContextNote = "The anonymous Greek captain's handbook, Periplus of the Erythraean Sea, gives vivid port-by-port sailing notes for Gujarat, Konkan, and Kerala.",
                        proScholarNote = "Roman coin hoards unearthed across Tamil Nadu, Kerala, and Andhra Pradesh materially confirm Pliny's lament about Rome's chronic trade deficit with ancient India.",
                        mythBust = "The five centuries between the Mauryas and the Guptas were a chaotic 'Dark Age' of decline." to "185 BCE – 300 CE was ancient India's peak era of urban guild banking (shrenis), high-purity gold coinage, Indo-Roman monsoon commerce, and Gandhara-Mathura art."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_cro_1",
                        prompt = "Arrange these post-Mauryan trade and cultural milestones.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cro_o1", "Satavahanas rise across Deccan trade passes", "c. 100 BCE"),
                            ChronologyEventItem("cro_o2", "Periplus & Pliny record booming Indo-Roman monsoon trade", "c. 70 CE"),
                            ChronologyEventItem("cro_o3", "Kushana Emperor Kanishka sponsors Gandhara-Mathura art", "c. 127 CE")
                        ),
                        historianExplanation = "Far from collapsing after the Mauryas, India's regional kingdoms turned the subcontinent into the pivot of Afro-Eurasian commerce."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_cro_2",
                        prompt = "Match each post-Mauryan hallmark to its significance.",
                        pairs = listOf(
                            ConceptPair("cro_m1", "Shreni", "Artisan or merchant guild functioning as a local bank"),
                            ConceptPair("cro_m2", "Gandhara Art", "Greco-Buddhist stone sculpture fusing two worlds"),
                            ConceptPair("cro_m3", "Periplus of the Erythraean Sea", "1st-century merchant sailing guide to Indian ports")
                        ),
                        historianExplanation = "Guild banking, monsoon navigation, and artistic fusion made this era extraordinarily dynamic."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_cro_3",
                        prompt = "What does Pliny the Elder's complaint about 50 million sesterces reveal about ancient India's position in global trade?",
                        excerpt = "India exports pepper, muslin, gems, and steel while importing Roman gold and silver coin.",
                        options = listOf(
                            "Roman merchants paid tribute to Indian kings in exchange for military protection",
                            "India's economy relied primarily on importing Roman wool and olive oil to balance trade",
                            "India ran a massive manufacturing and spice export surplus that drew Mediterranean bullion eastward",
                            "Overland Silk Road blockades forced India to sell raw gold directly to Alexandria"
                        ),
                        correctIndex = 2,
                        historianExplanation = "India was an ancient export powerhouse whose textiles, black pepper, gems, and Wootz steel drew Roman gold and silver coins for centuries.",
                        distractorNudges = mapOf(
                            0 to "This was commercial trade driven by Roman consumer demand for pepper, ivory, and cotton—not diplomatic tribute.",
                            1 to "Some Roman wine and glass did enter Indian ports, but far too little to offset India's massive exports—which is why bullion had to close the gap.",
                            3 to "Gold flowed INTO India from Rome, not out of India—Pliny is complaining about Rome's bullion drain."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Periplus Maris Erythraei", "Translated by Lionel Casson", "First-century mariner's manual detailing India's ports and exports."),
                    HistorianSource("The Golden Road", "William Dalrymple", "Vivid modern account of India's ancient cultural and commercial reach across Eurasia.")
                )
            ),
            HistoryLesson(
                id = "ind_era2_sangam",
                eraId = "ind_era2",
                orderInEra = 3,
                title = "The Sangam World of Tamilakam",
                subtitle = "Five ecological landscapes, female poets, and the bustling port of Muziris",
                region = "Tamilakam & Peninsular South",
                dateLabel = "300 BCE – 300 CE",
                readMinutes = 7,
                xpReward = 120,
                hookQuestion = "While northern India was shaped by river empires, what kind of vibrant, secular, sea-facing civilization was flourishing in the far south?",
                overviewSummary = "In Tamilakam—ruled by the Cheras, Cholas, and Pandyas—assemblies of poets (Sangams) produced 2,381 dazzling Tamil poems celebrating love, ecology, heroism, and maritime ports like Muziris and Puhar where Greek wine traded for black pepper.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_san_1",
                        chapterLabel = "CHAPTER I · ECOLOGICAL POETRY",
                        heading = "The Five Landscapes (Tinai) of Emotion",
                        dateStamp = "c. 300 BCE – 300 CE",
                        narrative = "Pick up classical Sangam poetry and you won't find stiff royal propaganda—you'll find astonishing human intimacy mapped onto nature. Poets divided Tamilakam into five ecological zones (tinai), each paired with a human mood: mountains (Kurinji) for lovers' meeting, forest pasture (Mullai) for patient waiting, fertile riverlands (Marutam) for domestic quarrels, coastal dunes (Neital) for anxious longing, and parched wilderness (Palai) for separation. Nearly 500 poets contributed, including celebrated women like Avvaiyar!",
                        primarySourceQuote = "Every town is our hometown, and every person is our kin.",
                        primarySourceAuthor = "Kaniyan Pungundranar · Purananuru 192",
                        globalContextNote = "Tamil is one of the world's longest-surviving classical languages with continuous literature spanning over two millennia.",
                        proScholarNote = "Recent excavations at Keezhadi near Madurai have uncovered brick structures, ring wells, and Tamil-Brahmi inscribed potsherds dating to the 6th century BCE—confirming high literacy among ordinary potters and traders."
                    ),
                    StoryCard(
                        id = "ind_c_san_2",
                        chapterLabel = "CHAPTER II · THREE CROWNED KINGS",
                        heading = "Cheras, Cholas, Pandyas, and Muziris",
                        dateStamp = "c. 100 BCE – 200 CE",
                        narrative = "South of the Deccan, three dynasties—the Muvendar ('Three Crowned Kings')—shared Tamilakam: the Pandyas of Madurai (famed for pearl fisheries), the Cholas of Uraiyur and Puhar (famous for fine cottons and the Grand Anicut dam), and the Cheras of Kerala, who guarded Muziris (Pattanam). A surviving 2nd-century papyrus contract from Vienna records a single Muziris cargo of nard, ivory, and textiles worth enough to buy a vast Italian estate!",
                        primarySourceQuote = "The thriving town of Muchiri, where the beautiful large ships of the Yavanas come bearing gold, and depart laden with pepper.",
                        primarySourceAuthor = "Akananuru 149 · Classical Sangam Anthology",
                        globalContextNote = "The 'Yavanas' (Greeks and Romans) maintained merchant quarters right inside coastal Tamil ports like Arikamedu and Muziris.",
                        proScholarNote = "Unlike northern Varna blueprints, early Tamilakam society was organized around clan occupations (kuti) and ecological niches; Tiruvalluvar's Tirukkural later distilled secular Tamil ethics into 1,330 crisp couplets."
                    ),
                    StoryCard(
                        id = "ind_c_san_3",
                        chapterLabel = "CHAPTER III · EPICS OF JUSTICE",
                        heading = "Kannagi and the Silappadikaram",
                        dateStamp = "c. 200 – 450 CE",
                        narrative = "No single hero captures the civic spirit of early South India better than Kannagi in the Tamil epic Silappadikaram ('Tale of an Anklet'), composed by the Jain prince-monk Ilango Adigal. When the Pandya king of Madurai hastily executes her innocent merchant husband over a stolen royal anklet, Kannagi storms the court, breaks open her own gem-filled anklet to prove the king's fatal error, and reminds rulers that unjust power destroys itself.",
                        globalContextNote = "Alongside Hindu temples, early Tamilakam hosted thriving Jain, Buddhist, and later early Syrian Christian and Jewish communities along the Malabar coast.",
                        proScholarNote = "Notice how Sangam literature separates interior personal emotion (Akam) from exterior civic/heroic life (Puram)—giving historians rare everyday evidence of fisherfolk, weavers, iron-smiths, and women's voices.",
                        mythBust = "Urban literacy and classical civilization arrived in South India only centuries after northern empires." to "Keezhadi excavations near Madurai reveal brick urban drains and Tamil-Brahmi inscribed everyday pottery from the 6th century BCE—showing widespread literacy among ordinary artisans and merchants."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_san_1",
                        prompt = "Sequence these key developments in early Tamilakam.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("san_o1", "Keezhadi urban settlements & Tamil-Brahmi pottery", "c. 600 BCE"),
                            ChronologyEventItem("san_o2", "Peak Yavana pepper trade at Muziris & Arikamedu", "c. 50 CE"),
                            ChronologyEventItem("san_o3", "Composition of Silappadikaram epic", "c. 300 CE")
                        ),
                        historianExplanation = "Urban literacy in Tamil Nadu began far earlier than once assumed, flowering into maritime trade and classical epics."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_san_2",
                        prompt = "Pair each Tamilakam kingdom with its signature port or capital.",
                        pairs = listOf(
                            ConceptPair("san_m1", "Cheras", "Muziris (pepper & Arabian Sea trade)"),
                            ConceptPair("san_m2", "Pandyas", "Madurai (Sangam academies & pearl fisheries)"),
                            ConceptPair("san_m3", "Cholas", "Puhar / Kaveripattinam (Kaveri delta port)")
                        ),
                        historianExplanation = "Each of the Three Crowned Kings combined fertile interior river valleys with a lucrative coastal port."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_san_3",
                        prompt = "What makes the Sangam corpus uniquely valuable to social historians compared with purely royal court chronicles?",
                        excerpt = "Its 473 known poets included farmers, blacksmiths, goldsmiths, merchants, princes, and at least 30 women.",
                        options = listOf(
                            "It provides exact annual tax ledgers for every Chera, Chola, and Pandya district",
                            "Its diverse non-royal authorship illuminates everyday labor, ecology, women's voices, and maritime ports alongside court politics",
                            "It was composed strictly as religious scripture by temple priests in Sanskrit",
                            "It focuses solely on foreign travelers' impressions of South Indian harbors"
                        ),
                        correctIndex = 1,
                        historianExplanation = "The extraordinary social breadth of Sangam authorship gives historians one of the richest ground-level portraits anywhere in the ancient world.",
                        distractorNudges = mapOf(
                            0 to "Sangam poems are literary anthologies (Akam and Puram) rather than bureaucratic tax spreadsheets—their power lies in social and ecological detail.",
                            2 to "Sangam verse is famously secular, composed in classical Tamil by poets across occupations rather than exclusively Sanskrit priests.",
                            3 to "While Yavana merchants appear vividly in poems like Akananuru 149, the authors themselves were indigenous Tamil poets."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Poems of Love and War", "Translated by A. K. Ramanujan", "Luminous English renderings of Akam and Puram Sangam verse."),
                    HistorianSource("A History of South India", "K. A. Nilakanta Sastri", "Foundational historical survey of the Tamilakam polities.")
                )
            ),
            HistoryLesson(
                id = "ind_era2_gupta",
                eraId = "ind_era2",
                orderInEra = 4,
                title = "The Gupta Synthesis & Its Limits",
                subtitle = "Zero, planetary rotation, Kalidasa, Ajanta murals—and why historians debate the 'Golden Age'",
                region = "Indo-Gangetic Plains",
                dateLabel = "320 – 550 CE",
                readMinutes = 7,
                xpReward = 125,
                hookQuestion = "The Gupta age gave humanity zero, rust-free iron, and Ajanta's paintings—so why do modern historians put 'Golden Age' in quotation marks?",
                overviewSummary = "Under Samudragupta and Chandragupta II, northern India saw dazzling breakthroughs in decimal mathematics, astronomy, Sanskrit drama, and metallurgy—yet critical historians also examine growing land feudalization and tightening caste and gender restrictions.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_gup_1",
                        chapterLabel = "CHAPTER I · SCIENCE & ZERO",
                        heading = "Aryabhata, Decimal Place Value, and Rust-Free Iron",
                        dateStamp = "c. 375 – 500 CE",
                        narrative = "In 499 CE, a 23-year-old mathematician in Kusumapura (Patna) named Aryabhata wrote the Aryabhatiya—calculating pi to 3.1416, explaining solar and lunar eclipses as cast shadows rather than mythical demons, and proposing that Earth spins daily on its own axis! Alongside him, Indian mathematicians perfected the base-10 place-value system with zero, while Gupta metallurgists forged the 7-meter Iron Pillar of Delhi, standing outdoors for 1,600 years without rusting.",
                        primarySourceQuote = "Just as a man in a boat moving forward sees stationary objects on the shore moving backward, so the stationary stars appear to move westward.",
                        primarySourceAuthor = "Aryabhata · Aryabhatiya (499 CE)",
                        globalContextNote = "Centuries later, scholars in Baghdad's House of Wisdom translated Indian decimal arithmetic as 'al-Hindi' numerals—which Europe later called Arabic numerals.",
                        proScholarNote = "Sushruta's surgical compendium (refined in this period) described cataract couching and rhinoplasty, while Varahamihira's Brihat Samhita synthesized astronomy, hydrology, and botany."
                    ),
                    StoryCard(
                        id = "ind_c_gup_2",
                        chapterLabel = "CHAPTER II · ART & COSMOPOLITANISM",
                        heading = "Kalidasa, Nalanda, and Ajanta's Cave Murals",
                        dateStamp = "c. 400 – 500 CE",
                        narrative = "Gupta and allied Vakataka courts elevated literature and visual art to luminous heights. Poet-playwright Kalidasa wrote Abhijnanashakuntalam and Meghaduta; artists painted sweeping Buddhist frescoes of tender human grace across the volcanic basalt caves of Ajanta; and Kumaragupta I endowed Nalanda Mahavihara—soon to grow into a residential international university attracting scholars from China, Korea, and Central Asia.",
                        globalContextNote = "The Chinese Buddhist pilgrim Faxian (Fa-Hien) traveled India between 399 and 414 CE, praising its free hospitals, safe roads, and lively monasteries.",
                        proScholarNote = "Notice the cross-dynastic teamwork: the most breathtaking Ajanta murals (Caves 1, 2, 16, 17) were actually patronized by the Deccan Vakataka minister Varahadeva, allied by marriage to the Guptas."
                    ),
                    StoryCard(
                        id = "ind_c_gup_3",
                        chapterLabel = "CHAPTER III · THE HISTORIAN'S AUDIT",
                        heading = "Golden for Whom?",
                        dateStamp = "c. 400 – 550 CE",
                        narrative = "Great historians never accept a rosy label uncritically. While court elites and wealthy guilds flourished, Faxian's very same travelogue records that untouchable Chandalas had to strike wooden clappers when entering towns so others could avoid them. Women's access to formal education narrowed, the first inscribed evidence of sati appears at Eran in 510 CE, and tax-free land grants empowered local samantas (feudatories)—fragmenting central authority when Huna invasions struck.",
                        primarySourceQuote = "Whenever they enter the gate of a city or market-place, they strike a piece of wood to make themselves known, that men may know and avoid them.",
                        primarySourceAuthor = "Faxian · A Record of Buddhistic Kingdoms (c. 405 CE)",
                        globalContextNote = "Just like Periclean Athens (brilliant philosophy alongside slavery), classical peaks often carried stark social inequalities.",
                        proScholarNote = "Evaluating a 'Golden Age' requires testing who gained from cultural brilliance versus who bore the social cost—the exact skill tested in Chronicle's Rashomon Lab.",
                        mythBust = "The Gupta 'Golden Age' brought equal prosperity and social freedom to every layer of society." to "While astronomy, mathematics, and Sanskrit drama soared at elite courts, eyewitness Faxian and inscriptions also record deepening untouchability, narrower women's rights, and growing local feudalism."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_gup_1",
                        prompt = "Sequence these Gupta-era milestones.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gup_o1", "Samudragupta expands empire (Allahabad Pillar)", "c. 350 CE"),
                            ChronologyEventItem("gup_o2", "Chinese pilgrim Faxian visits India", "c. 405 CE"),
                            ChronologyEventItem("gup_o3", "Aryabhata completes the Aryabhatiya", "499 CE")
                        ),
                        historianExplanation = "Political consolidation under Samudragupta and Chandragupta II created the patronage ecosystem in which science and literature flourished."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_gup_2",
                        prompt = "Match each Gupta-era figure or site with their achievement.",
                        pairs = listOf(
                            ConceptPair("gup_m1", "Aryabhata", "Calculated pi & proposed Earth's daily rotation"),
                            ConceptPair("gup_m2", "Kalidasa", "Classical Sanskrit poet & playwright"),
                            ConceptPair("gup_m3", "Nalanda", "International residential monastery-university")
                        ),
                        historianExplanation = "Together these breakthroughs shaped mathematics, literature, and higher education across all of Asia."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_gup_3",
                        prompt = "Why do modern historians place 'Golden Age' in quotation marks when analyzing the Gupta period?",
                        excerpt = "Elite science, art, and Sanskrit drama peaked even as social hierarchies hardened and peripheral cities saw declining coin circulation.",
                        options = listOf(
                            "Because historians discovered that Aryabhata and Kalidasa actually lived under the Mauryas",
                            "Because Gupta rulers refused to mint gold coins or sponsor universities",
                            "Because northern India suffered constant famine throughout the entire 4th and 5th centuries",
                            "Because genuine scientific and artistic brilliance coexisted with sharper caste exclusion, narrower women's rights, and growing local feudalism"
                        ),
                        correctIndex = 3,
                        historianExplanation = "Balanced historiography celebrates genuine intellectual genius while honestly measuring social inequalities and uneven regional prosperity on the ground.",
                        distractorNudges = mapOf(
                            0 to "Both Aryabhata (499 CE) and Kalidasa belong squarely to the Gupta age—their brilliance isn't disputed; who shared in it is.",
                            1 to "The Guptas struck abundant gold dinaras and endowed Nalanda—yet elite patronage didn't automatically lift marginalized groups.",
                            2 to "Faxian actually praised the prosperity and safety of Madhyadesha's towns—the critique centers on social inequality and feudal fragmentation."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Age of the Imperial Guptas", "R. D. Banerji & Upinder Singh", "Balanced appraisal of Gupta administration, epigraphy, and culture."),
                    HistorianSource("The Aryabhatiya of Aryabhata", "Translated by Walter Eugene Clark", "Primary mathematical and astronomical treatise of 499 CE.")
                )
            ),
            HistoryLesson(
                id = "ind_era2_postgupta",
                eraId = "ind_era2",
                orderInEra = 5,
                title = "Harsha, Chalukyas & Pallavas",
                subtitle = "Xuanzang's Nalanda, Pulakeshin II's Narmada defense, and the stone temples of Mahabalipuram",
                region = "Deccan & Karnataka",
                dateLabel = "550 – 750 CE",
                readMinutes = 6,
                xpReward = 120,
                hookQuestion = "When northern India's mighty Emperor Harsha marched south, why did a Deccan king stop him cold on the Narmada—and how did coastal Pallava sculptors turn living granite boulders into ships of stone?",
                overviewSummary = "Between 550 and 750 CE, India became a multipolar constellation of brilliant regional kingdoms: Harsha of Kannauj in the north, the Badami Chalukyas in the Deccan, and the Pallavas of Kanchipuram in the south—pioneering Nagara, Vesara, and Dravida temple architecture.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_pos_1",
                        chapterLabel = "CHAPTER I · KANNAUJ & NALANDA",
                        heading = "Harshavardhana Through Xuanzang's Eyes",
                        dateStamp = "606 – 647 CE",
                        narrative = "After the Gupta eclipse, young Harshavardhana united northern India from Kannauj, authoring three Sanskrit plays himself and hosting grand five-yearly charity assemblies at Prayag. His era lives vividly through two witnesses: his court biographer Banabhatta (Harshacharita) and the intrepid Chinese scholar-monk Xuanzang (Hiuen Tsang), who studied for years at Nalanda—describing 10,000 students debating logic, grammar, and medicine behind towering brick libraries.",
                        primarySourceQuote = "The day is not sufficient for asking and answering profound questions; from morning till night they engage in discussion.",
                        primarySourceAuthor = "Xuanzang · Great Tang Records on the Western Regions (c. 646 CE)",
                        globalContextNote = "Xuanzang's 16-year overland journey from Tang China to India later inspired the beloved Chinese classic Journey to the West.",
                        proScholarNote = "Xuanzang also noted that royal revenue was increasingly paid via land grants to officials rather than cash salaries—a hallmark of early medieval Indian polity."
                    ),
                    StoryCard(
                        id = "ind_c_pos_2",
                        chapterLabel = "CHAPTER II · LORD OF THE SOUTH",
                        heading = "Pulakeshin II and the Narmada Frontier",
                        dateStamp = "610 – 642 CE",
                        narrative = "Harsha thought northern hegemony meant ruling all of India—until he met Pulakeshin II of the Badami Chalukyas on the banks of the Narmada River around 618 CE. Pulakeshin's famed Aihole inscription, composed by poet Ravikirti, boasts that Harsha's joy (harsha) melted away in fear when his war elephants fell! Pulakeshin even exchanged diplomatic embassies with Sassanian Persia, depicted in vibrant frescoes and chronicles.",
                        primarySourceQuote = "Harsha, whose lotus feet were arrayed with the rays of the jewels of chiefs, was filled with fear when his elephants fell in battle.",
                        primarySourceAuthor = "Ravikirti · Aihole Prashasti Inscription (634 CE)",
                        globalContextNote = "The Narmada River functioned for centuries as an ecological and strategic hinge between northern and peninsular Indian powers.",
                        proScholarNote = "At Aihole, Badami, and Pattadakal, Chalukya architects experimented side-by-side with northern curved towers (Nagara) and southern stepped pyramids (Dravida), birthing the hybrid Vesara style."
                    ),
                    StoryCard(
                        id = "ind_c_pos_3",
                        chapterLabel = "CHAPTER III · STONE SHIPS BY THE SEA",
                        heading = "Pallava Kanchipuram and Mahabalipuram",
                        dateStamp = "c. 600 – 730 CE",
                        narrative = "Along the Coromandel coast, the Pallava kings of Kanchipuram—especially Mahendravarman I and Narasimhavarman I ('Mamalla', the Great Wrestler)—unleashed a sculptural revolution. At Mahabalipuram, artisans chiseled whole granite outcrops into monolithic chariots (Pancha Rathas), carved the colossal Descent of the Ganga relief, and raised the salt-sprayed Shore Temple—launching Dravida stone architecture and exporting Pallava script across Southeast Asia.",
                        globalContextNote = "Pallava Grantha script carried across the Bay of Bengal shaped the earliest stone inscriptions of Java, Cambodia, and Champa.",
                        proScholarNote = "The bitter military rivalry between Badami Chalukyas and Kanchi Pallavas paradoxically stimulated cross-pollination—artisans moved between both courts, elevating South Indian temple design.",
                        mythBust = "Emperor Harsha ruled a unified subcontinental empire spanning all of India from Kashmir to Kanyakumari." to "Ravikirti's Aihole inscription confirms Chalukya King Pulakeshin II halted Harsha at the Narmada River—7th-century India was a multipolar world of Harsha, the Chalukyas, and the Pallavas."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_pos_1",
                        prompt = "Order these multipolar post-Gupta milestones.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pos_o1", "Harsha ascends throne at Thanesar & Kannauj", "606 CE"),
                            ChronologyEventItem("pos_o2", "Pulakeshin II halts Harsha at the Narmada", "c. 618 CE"),
                            ChronologyEventItem("pos_o3", "Xuanzang studies at Nalanda & tours Kanchipuram", "c. 637 CE")
                        ),
                        historianExplanation = "Seventh-century India balanced three dynamic cultural spheres across Kannauj, Badami, and Kanchipuram."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_pos_2",
                        prompt = "Match each dynasty to its architectural or cultural legacy.",
                        pairs = listOf(
                            ConceptPair("pos_m1", "Harsha of Kannauj", "Patronage of Nalanda & Prayag assemblies"),
                            ConceptPair("pos_m2", "Badami Chalukyas", "Aihole & Pattadakal temple laboratories"),
                            ConceptPair("pos_m3", "Kanchi Pallavas", "Mahabalipuram rock-cut rathas & Shore Temple")
                        ),
                        historianExplanation = "Regional competition fueled India's greatest burst of temple engineering and international scholarly exchange."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_pos_3",
                        prompt = "Why do historians read Banabhatta's Harshacharita alongside Xuanzang's travelogue AND Ravikirti's Aihole inscription?",
                        excerpt = "Court praise poems (prashastis) highlight victories while omitting defeats; rival inscriptions and foreign accounts expose the missing half.",
                        options = listOf(
                            "Cross-checking competing regional sources prevents one court's praise-poetry from distorting the real balance of power",
                            "Because Banabhatta's biography only survives in Chinese translation",
                            "Because court prashastis were required by law to record every military defeat",
                            "Because stone inscriptions are always completely free of political bias"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Triangulating northern court biography, Deccan epigraphy, and a Chinese eyewitness reveals a truly multipolar 7th-century India.",
                        distractorNudges = mapOf(
                            1 to "Harshacharita survives in ornate Sanskrit—the reason to pair it with Xuanzang and Ravikirti is perspective bias, not missing translation.",
                            2 to "Quite the opposite: royal eulogies (prashastis) celebrated conquests and omitted setbacks like Harsha's Narmada defeat.",
                            3 to "Ravikirti's Aihole inscription is also a court prashasti! Historians cross-check rival biases against each other."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Si-Yu-Ki: Buddhist Records of the Western World", "Xuanzang (trans. Samuel Beal)", "Indispensable 7th-century eyewitness record of India from Punjab to Kanchipuram."),
                    HistorianSource("A History of South India", "K. A. Nilakanta Sastri", "Comprehensive narrative of Chalukya-Pallava statecraft and art.")
                )
            )
        )
    )

    val era3 = HistoricalEra(
        id = "ind_era3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Early Medieval Synthesis, Bhakti & The Sultanate",
        subtitle = "Tripartite rivals, Chola naval expeditions, Delhi's new statecraft, Vijayanagara, and vernacular saints",
        dateRange = "750 CE – 1526 CE",
        bannerResId = null,
        artifactName = "Chola Lost-Wax Bronze Nataraja",
        artifactOrigin = "Thanjavur · c. 1050 CE",
        artifactDescription = "Cast in luminous solid bronze through lost-wax metallurgy, Chola Nataraja sculptures fused cosmic philosophy, temple patronage, and unmatched South Indian artisanal precision.",
        lessons = listOf(
            HistoryLesson(
                id = "ind_era3_tripartite",
                eraId = "ind_era3",
                orderInEra = 1,
                title = "Palas, Pratiharas & Rashtrakutas",
                subtitle = "The two-century tug-of-war for Kannauj, Ellora's Kailasa monolith, and Vikramashila",
                region = "Bengal & Bihar",
                dateLabel = "750 – 1000 CE",
                readMinutes = 6,
                xpReward = 125,
                hookQuestion = "Why did three powerhouse empires from Bengal, Rajasthan, and the Deccan fight for two hundred years over a single city—while building some of the world's most staggering stone monuments?",
                overviewSummary = "Between 750 and 1000 CE, the Palas of Bengal, Gurjara-Pratiharas of western India, and Rashtrakutas of the Deccan battled in the Tripartite Struggle for imperial Kannauj—even as they built Ellora's monolithic Kailasa temple, Vikramashila University, and thriving Arab-Indian maritime trade.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_tri_1",
                        chapterLabel = "CHAPTER I · THE THREE-WAY CONTEST",
                        heading = "Kannauj: The Prize of the Gangetic Highway",
                        dateStamp = "c. 780 – 950 CE",
                        narrative = "After Harsha, Kannauj on the Ganga became the ultimate symbol of North Indian sovereignty—controlling fertile farmlands and east-west caravan tolls. Three formidable dynasties locked into a generations-long chess match for it: the Buddhist-patronizing Palas of Bengal (founded by Gopala, elected by regional notables to end anarchy), the cavalry-rich Gurjara-Pratiharas of Malwa and Rajasthan, and the fierce Rashtrakutas sweeping north from the Deccan.",
                        globalContextNote = "Arab merchant Sulaiman (851 CE) ranked the Rashtrakuta 'Balhara' king as one of the four great monarchs of the entire world alongside the Abbasid Caliph, the Tang Emperor, and the Byzantine Emperor.",
                        proScholarNote = "Historians note that the exhausting Tripartite Struggle gradually weakened all three empires, opening space for regional successor states like the Rajputs, Senas, and Western Chalukyas."
                    ),
                    StoryCard(
                        id = "ind_c_tri_2",
                        chapterLabel = "CHAPTER II · MONUMENTS OF GENIUS",
                        heading = "Ellora's Top-Down Temple & Bengal's Universities",
                        dateStamp = "c. 760 – 850 CE",
                        narrative = "Warfare never halted cultural audacity. Under Rashtrakuta King Krishna I, sculptors carved the Kailasanatha Temple at Ellora from the top down out of a single volcanic cliff—excavating 200,000 tons of basalt without adding a single loose brick! Meanwhile, Pala ruler Dharmapala founded Vikramashila and revitalized Nalanda, transmitting Mahayana and Vajrayana Buddhism across the Himalayas into Tibet and down to Srivijaya in Sumatra.",
                        primarySourceQuote = "Even the architect who built it stood astonished and cried, 'How could I have created this?'",
                        primarySourceAuthor = "Baroda Copper Plate Inscription praising Ellora's Kailasa Temple (812 CE)",
                        globalContextNote = "Rashtrakuta King Amoghavarsha I authored Kavirajamarga—the earliest surviving work on Kannada poetics—marking the rise of regional literary languages.",
                        proScholarNote = "The Gurjara-Pratiharas simultaneously held off Umayyad and early Abbasid expansion beyond Sindh for over two centuries while nurturing the towering temple sculptures of central India."
                    ),
                    StoryCard(
                        id = "ind_c_tri_3",
                        chapterLabel = "CHAPTER III · MARITIME COSMOPOLITANISM",
                        heading = "Arab Travelers and Coastal Tolerance",
                        dateStamp = "c. 850 – 950 CE",
                        narrative = "Along the Rashtrakuta Konkan coast, Arab merchants settled freely, built mosques, and elected their own community judges—showing that early Indo-Islamic contact along India's western shores was peaceful and commercial centuries before northern armies crossed the Khyber Pass. Arab geographers like Al-Masudi marveled at Indian mathematics, medicine, and royal justice.",
                        globalContextNote = "Around the same decades, Indian Sanskrit astronomical tables (Siddhantas) were being translated into Arabic in Abbasid Baghdad.",
                        proScholarNote = "This era dismantles the myth of an 'isolated medieval India': Bengal, the Deccan, and Gujarat were plugged directly into Tibet, Southeast Asia, and the Persian Gulf."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_tri_1",
                        prompt = "Place these Tripartite-era landmarks in sequence.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("tri_o1", "Gopala establishes the Pala dynasty in Bengal", "c. 750 CE"),
                            ChronologyEventItem("tri_o2", "Rashtrakuta Krishna I carves Ellora Kailasa temple", "c. 760 CE"),
                            ChronologyEventItem("tri_o3", "Arab traveler Sulaiman praises Rashtrakuta trade", "851 CE")
                        ),
                        historianExplanation = "Eighth- and ninth-century regional empires fused architectural grandeur with pan-Asian intellectual and maritime ties."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_tri_2",
                        prompt = "Connect each Tripartite empire to its defining achievement.",
                        pairs = listOf(
                            ConceptPair("tri_m1", "Palas", "Vikramashila & Buddhist links with Tibet and Java"),
                            ConceptPair("tri_m2", "Rashtrakutas", "Ellora Kailasa monolith & Kannada Kavirajamarga"),
                            ConceptPair("tri_m3", "Gurjara-Pratiharas", "Western defense & imperial control of Kannauj")
                        ),
                        historianExplanation = "Each powerhouse left an indelible cultural footprint across eastern, western, and peninsular India."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_tri_3",
                        prompt = "What does the peaceful presence of Arab merchant guilds on the 9th-century Rashtrakuta coast reveal?",
                        excerpt = "Al-Masudi wrote that the Rashtrakuta king honored Muslim traders and protected their mosques along the Konkan ports.",
                        options = listOf(
                            "Rashtrakuta rulers converted their entire Deccan kingdom to Islam in the 9th century",
                            "India's earliest sustained encounters with the Islamic world were driven by mutually profitable maritime trade centuries before northern conquests",
                            "Abbasid naval fleets occupied the Konkan coast through military treaties",
                            "Maritime trade had already replaced Kannauj as the main goal of the Tripartite Struggle"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Maritime commerce fostered centuries of peaceful coastal cosmopolitanism across Gujarat, Konkan, and Malabar well before overland Sultanate armies arrived.",
                        distractorNudges = mapOf(
                            0 to "Rashtrakuta monarchs patronized Shaiva, Vaishnava, and Jain traditions—protecting Arab merchants reflected pragmatic commercial hospitality.",
                            2 to "Al-Masudi notes the Rashtrakuta 'Balhara' king voluntarily protected traders to attract customs revenue and Arabian warhorses, not under occupation.",
                            3 to "The Palas, Pratiharas, and Rashtrakutas still poured huge resources into contesting inland Kannauj simultaneously."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Early India: From the Origins to AD 1300", "Romila Thapar", "Incisive analysis of the Tripartite Struggle and regional state formation."),
                    HistorianSource("Al-Hind: The Making of the Indo-Islamic World, Vol. 1", "André Wink", "Detailed study of Indian Ocean trade ties with the Abbasid world.")
                )
            ),
            HistoryLesson(
                id = "ind_era3_chola",
                eraId = "ind_era3",
                orderInEra = 2,
                title = "Imperial Cholas & The Indian Ocean",
                subtitle = "Village democracy at Uttaramerur, Thanjavur's granite giant, and blue-water fleets to Srivijaya",
                region = "Tamilakam & Peninsular South",
                dateLabel = "850 – 1279 CE",
                readMinutes = 7,
                xpReward = 130,
                hookQuestion = "How did a South Indian kingdom run remarkably democratic village elections by lottery while sending blue-water fleets across the Bay of Bengal?",
                overviewSummary = "Under Rajaraja I and Rajendra I, the Imperial Cholas paired self-governing village assemblies (Sabhas and Urs) with monumental architecture at Thanjavur, unmatched bronze casting, and maritime expeditions linking Tamil merchant guilds from Sri Lanka to Sumatra and Song China.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_cho_1",
                        chapterLabel = "CHAPTER I · VILLAGE DEMOCRACY",
                        heading = "The Uttaramerur Lottery Constitutions",
                        dateStamp = "919 – 921 CE",
                        narrative = "Carved right onto the stone walls of a village temple at Uttaramerur in Tamil Nadu is one of the medieval world's most extraordinary constitutions. It spells out the Kudavolai ('pot-ticket') system: villagers wrote eligible candidates' names on palm-leaf slips, dropped them into a clay pot, and had a young boy draw committee members for irrigation tanks, gold audits, and gardens. Anyone who failed to submit public accounts—or whose relatives embezzled funds—was permanently barred from standing!",
                        primarySourceQuote = "Any person who has served on a committee and failed to render accounts shall be barred, along with his kin, from ever having his name placed in the pot again.",
                        primarySourceAuthor = "Uttaramerur Inscription of Parantaka I (921 CE)",
                        globalContextNote = "While much of 10th-century Europe fragmented into manorial serfdom, Chola villages documented written rules for public irrigation audits and committee rotations.",
                        proScholarNote = "Historians carefully note that Sabha voting eligibility required land ownership and Vedic learning (whereas the broader Ur served non-Brahmin peasant villages)—combining local autonomy with social hierarchy."
                    ),
                    StoryCard(
                        id = "ind_c_cho_2",
                        chapterLabel = "CHAPTER II · GRANITE & BRONZE",
                        heading = "Rajaraja's Brihadishvara Temple",
                        dateStamp = "1003 – 1010 CE",
                        narrative = "To anchor his Kaveri heartland, Rajaraja I raised the 66-meter granite Brihadishvara Temple at Thanjavur—topped by an 80-ton capstone hauled up a kilometers-long earthen ramp. Its walls serve as a living ledger recording every village tax grant, dancer's stipend, musician's salary, and bronze icon donated. Far from mere worship spaces, Chola temples functioned as employers, granaries, banks, and archives.",
                        globalContextNote = "Thanjavur's temple tower was among the tallest stone structures on Earth when completed in 1010 CE.",
                        proScholarNote = "Chola artisans perfected solid-cast lost-wax bronzes (Nataraja, Parvati, Sambandar) designed to be paraded in joyous street festivals, bringing temple art directly to everyday townsfolk."
                    ),
                    StoryCard(
                        id = "ind_c_cho_3",
                        chapterLabel = "CHAPTER III · THE CHOLA LAKE",
                        heading = "Rajendra I and the 1025 Naval Expedition",
                        dateStamp = "1014 – 1044 CE",
                        narrative = "Rajaraja's son Rajendra I marched north to the Ganga—founding Gangaikonda Cholapuram—and then launched India's boldest blue-water naval strike in 1025 CE. Sailing across the Bay of Bengal, his fleet raided fourteen ports of the maritime empire of Srivijaya (modern Sumatra and the Malay Peninsula) to smash trade bottlenecks blocking powerful Tamil merchant guilds like the Ayyavole 500 and Manigramam from sailing straight to Song China.",
                        primarySourceQuote = "Having dispatched many ships in the midst of the rolling sea, he captured Sangrama Vijayottungavarman, King of Kadaram, together with his elephants and heaps of treasure.",
                        primarySourceAuthor = "Thanjavur Prasasti of Rajendra Chola I (c. 1030 CE)",
                        globalContextNote = "Chola diplomatic embassies reached the Song imperial court in China, where Tamil guilds even built Hindu temples in the port of Quanzhou.",
                        proScholarNote = "Rather than permanently occupying Sumatra, Rajendra's 1025 expedition was a commercial-strategic strike to keep the Malacca Strait open for South Indian and Chinese maritime merchants."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_cho_1",
                        prompt = "Order these Imperial Chola milestones.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cho_o1", "Uttaramerur village constitution inscribed in stone", "921 CE"),
                            ChronologyEventItem("cho_o2", "Rajaraja I completes Thanjavur Brihadishvara Temple", "1010 CE"),
                            ChronologyEventItem("cho_o3", "Rajendra I's fleet strikes Srivijaya ports across the sea", "1025 CE")
                        ),
                        historianExplanation = "Local agrarian governance funded monumental granite temples and eventually projected naval power across the entire Bay of Bengal."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_cho_2",
                        prompt = "Match each Chola institution with its function.",
                        pairs = listOf(
                            ConceptPair("cho_m1", "Kudavolai", "Palm-leaf lottery selecting village audit & irrigation committees"),
                            ConceptPair("cho_m2", "Ayyavole 500", "Transnational South Indian merchant guild"),
                            ConceptPair("cho_m3", "Nataraja Bronze", "Lost-wax cast copper-alloy masterpiece for festivals")
                        ),
                        historianExplanation = "Chola strength rested on a tripod of local self-government, temple-centered finance, and long-distance guild commerce."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_cho_3",
                        prompt = "Why did Chola kings and assemblies engrave financial audits, land grants, and committee rules directly onto granite temple walls?",
                        excerpt = "Stone walls at Thanjavur and Uttaramerur recorded village land measurements, interest rates, and disqualifications for corrupt officials.",
                        options = listOf(
                            "Chola scribes preferred stone solely because palm-leaf manuscripts had not yet reached Tamil Nadu",
                            "Inscribing laws on temples prevented royal tax collectors from entering villages",
                            "Public granite inscriptions acted as durable, tamper-proof civic registries guaranteeing transparency across generations",
                            "Temple inscriptions were purely decorative calligraphy never consulted in disputes"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Carving public records onto sacred walls deterred fraud and created a permanent civic ledger verifiable by every generation.",
                        distractorNudges = mapOf(
                            0 to "Palm-leaf manuscripts were widely used across South India for poetry and accounts—stone walls were chosen specifically for permanent public legal visibility.",
                            1 to "Royal revenue auditors worked alongside village Sabhas; inscriptions documented shared obligations rather than banning the crown.",
                            3 to "Disqualification clauses like Uttaramerur's anti-corruption rules were practical constitutional bylaws enforced every election cycle."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Colas", "K. A. Nilakanta Sastri", "Definitive study of Chola epigraphy, village governance, and maritime reach."),
                    HistorianSource("Nagapattinam to Suvarnadwipa", "Hermann Kulke et al.", "Modern multi-scholar reassessment of the 1025 Srivijaya expedition.")
                )
            ),
            HistoryLesson(
                id = "ind_era3_sultanate",
                eraId = "ind_era3",
                orderInEra = 3,
                title = "The Delhi Sultanate & New Statecraft",
                subtitle = "Iqta administration, Razia Sultan, Mongol defense, and Indo-Islamic urban transformation",
                region = "Delhi & North India",
                dateLabel = "1206 – 1526 CE",
                readMinutes = 7,
                xpReward = 130,
                hookQuestion = "How did a new Central Asian ruling elite turn Delhi into one of the medieval world's largest cities—while fending off the same Mongol armies that toppled Baghdad and China?",
                overviewSummary = "From Qutb-ud-din Aibak and Iltutmish through Razia Sultan, Alauddin Khalji, and Muhammad bin Tughlaq, five Delhi Sultanate dynasties introduced the Iqta fiscal system, paper-making, Persianate wheels, arched masonry, and fierce military defenses that shielded India from Mongol conquest.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_sul_1",
                        chapterLabel = "CHAPTER I · CONSOLIDATION & RAZIA",
                        heading = "The Iqta System and a Woman on Delhi's Throne",
                        dateStamp = "1206 – 1240 CE",
                        narrative = "Following the Ghurid victory at Tarain (1192), Qutb-ud-din Aibak established the Delhi Sultanate in 1206, and Sultan Iltutmish made it durable by introducing the Iqta system—assigning non-hereditary revenue territories to officers (muqtis) in exchange for cavalry service, preventing entrenched feudal dynasties. Breaking precedent, Iltutmish named his capable daughter Razia Sultan as heir. From 1236 to 1240, Razia dropped the veil, rode into battle, and struck coins in her own name before jealous nobles conspired against her.",
                        primarySourceQuote = "Sultan Razia was a great monarch, wise, just, and generous, endowed with all the admirable attributes necessary for kings—only that she was born a woman.",
                        primarySourceAuthor = "Minhaj-i-Siraj · Tabaqat-i-Nasiri (c. 1260 CE)",
                        globalContextNote = "Razia ruled Delhi as a sovereign female monarch over three centuries before Elizabeth I of England.",
                        proScholarNote = "The Sultanate also spurred major technological diffusion across northern India: the spinning wheel (charkha), paper manufacturing, lime-mortar true arches and domes, and iron stirrups."
                    ),
                    StoryCard(
                        id = "ind_c_sul_2",
                        chapterLabel = "CHAPTER II · MONGOL SHIELD & MARKET CONTROLS",
                        heading = "Alauddin Khalji's Price-Controlled Fortress",
                        dateStamp = "1296 – 1316 CE",
                        narrative = "While Mongol hordes devastated Persia, Russia, and Song China, India was struck repeatedly by Chagatai Mongol armies between 1297 and 1306. To fund a massive cash-paid standing army capable of stopping them, Alauddin Khalji imposed astonishing urban price controls in Delhi—fixing grain, cloth, and horse prices, measuring farmland directly, branding warhorses (dagh), and storing emergency state grain reserves. The gambit worked: Delhi survived the Mongol storm intact.",
                        globalContextNote = "Because Delhi stayed safe while Baghdad and Bukhara burned, scholars, poets, and artisans from across Central Asia and Iran poured into Delhi, turning it into a cosmopolitan powerhouse.",
                        proScholarNote = "Historians like Irfan Habib note that Alauddin's price controls relied on taxing rural grain heavily at 50% in the Doab—showing how urban military survival came at a steep peasant cost."
                    ),
                    StoryCard(
                        id = "ind_c_sul_3",
                        chapterLabel = "CHAPTER III · AMBITIOUS EXPERIMENTS",
                        heading = "Muhammad bin Tughlaq and Ibn Battuta's Delhi",
                        dateStamp = "1325 – 1351 CE",
                        narrative = "When Moroccan globetrotter Ibn Battuta reached Delhi in 1334, he declared it 'the largest city in the entire Muslim East.' Its ruler, Muhammad bin Tughlaq, was a brilliant polymath whose grand experiments backfired spectacularly: shifting his administrative center to Daulatabad in the Deccan and issuing copper token currency backed by state decree—which households promptly counterfeited in their backyards! Yet by 1526, five Sultanate dynasties (Mamluk, Khalji, Tughlaq, Sayyid, Lodi) had permanently reshaped Indian urban life, music, and architecture.",
                        primarySourceQuote = "The Sultan ordered that copper coins should pass at the same value as silver—and every house turned into a mint.",
                        primarySourceAuthor = "Ziauddin Barani · Tarikh-i-Firuz Shahi (c. 1357 CE)",
                        globalContextNote = "Muhammad bin Tughlaq inspired his token-currency attempt by hearing about Kublai Khan's paper money in Yuan China—but lacked state control over minting.",
                        proScholarNote = "Poet-musician Amir Khusrau, serving multiple Delhi courts, celebrated India's beauty in Hindavi and Persian, pioneering Qawwali and blending Persian and Indian melodic traditions."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_sul_1",
                        prompt = "Sequence these pivotal Delhi Sultanate chapters.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("sul_o1", "Razia Sultan rules Delhi in her own name", "1236 CE"),
                            ChronologyEventItem("sul_o2", "Alauddin Khalji repels Mongols & fixes Delhi prices", "c. 1303 CE"),
                            ChronologyEventItem("sul_o3", "Ibn Battuta serves at Muhammad bin Tughlaq's court", "1334 CE")
                        ),
                        historianExplanation = "Across the 13th and 14th centuries, the Sultanate evolved from frontier garrison into a vast, urbanized, trans-regional state."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_sul_2",
                        prompt = "Match each Sultanate innovation to its purpose.",
                        pairs = listOf(
                            ConceptPair("sul_m1", "Iqta", "Non-hereditary revenue assignment funding troops"),
                            ConceptPair("sul_m2", "Dagh & Chehra", "Horse branding & soldier muster rolls stopping fraud"),
                            ConceptPair("sul_m3", "Token Currency", "Tughlaq's failed copper-for-silver fiat experiment")
                        ),
                        historianExplanation = "Administrative experiments—both ingenious and flawed—laid institutional foundations later refined by Sher Shah and Akbar."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_sul_3",
                        prompt = "What strategic dilemma drove Alauddin Khalji to impose strict market price ceilings in Delhi?",
                        excerpt = "Facing repeated Mongol invasions, Alauddin needed a massive permanent cavalry without bankrupting the imperial treasury.",
                        options = listOf(
                            "Fixing urban grain, horse, and cloth prices let him sustain a massive cash-paid standing army at moderate salaries",
                            "He sought to encourage foreign merchants to import luxury silk from Venice at higher margins",
                            "He wanted to replace cash salaries entirely with hereditary feudal land estates",
                            "Urban artisans demanded price ceilings to double the cost of rural wheat"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Alauddin's market regulations were fundamentally a wartime fiscal system designed to fund India's anti-Mongol cavalry without triggering treasury bankruptcy.",
                        distractorNudges = mapOf(
                            1 to "Price ceilings squeezed merchant margins tightly to protect soldiers' purchasing power—not to boost luxury profits.",
                            2 to "Alauddin actually centralized cash payments and curtailed hereditary noble grants to keep the army loyal directly to the crown.",
                            3 to "Price controls kept urban grain CHEAP, financed by steep rural grain taxes in the Doab."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Delhi Sultanate: A Political and Military History", "Peter Jackson", "Authoritative modern narrative of Sultanate statecraft and Mongol warfare."),
                    HistorianSource("The Travels of Ibn Battuta", "Ibn Battuta", "Vivid 14th-century eyewitness account of Delhi's courts, postal relays, and bazaars.")
                )
            ),
            HistoryLesson(
                id = "ind_era3_vijayanagara",
                eraId = "ind_era3",
                orderInEra = 4,
                title = "Vijayanagara, Bahmanis & The Ahoms",
                subtitle = "Hampi's boulder metropolis, Deccan sultanates, and Assam's six-century river kingdom",
                region = "Deccan & Karnataka",
                dateLabel = "1336 – 1565 CE",
                readMinutes = 7,
                xpReward = 130,
                hookQuestion = "Beyond Delhi, what mighty southern and northeastern kingdoms dazzled European travelers and kept imperial conquerors at bay for centuries?",
                overviewSummary = "As Tughlaq control receded, three remarkable regional powers flourished: the glittering Vijayanagara Empire at Hampi, the Persianate Bahmani and Deccan Sultanates across the Raichur Doab, and the Ahom Kingdom of Assam—preserving India's deep regional pluralism.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_vij_1",
                        chapterLabel = "CHAPTER I · CITY OF VICTORY",
                        heading = "Hampi and Krishnadevaraya's Cosmopolitan Court",
                        dateStamp = "1336 – 1529 CE",
                        narrative = "Founded in 1336 by brothers Harihara and Bukka along the boulder-strewn Tungabhadra River, Vijayanagara ('City of Victory', modern Hampi) grew into a metropolis of half a million people—walled by seven rings of fortification enclosing canal-fed rice fields and diamond bazaars. Portuguese visitor Domingo Paes compared it to Rome! Under Emperor Krishnadevaraya (1509–1529), Telugu, Kannada, Tamil, and Sanskrit literature boomed—and the king himself wore a tall Persianate kulayi tunic in court while styling himself 'Sultan among Hindu Kings.'",
                        primarySourceQuote = "The city is as large as Rome, and very beautiful to the sight; the best provided city in the world.",
                        primarySourceAuthor = "Domingo Paes · Portuguese Chronicle of Vijayanagara (c. 1520 CE)",
                        globalContextNote = "Vijayanagara imported Arabian and Persian warhorses through Portuguese Goa, linking the Deccan straight into early Atlantic-Indian Ocean geopolitics.",
                        proScholarNote = "Vijayanagara's Nayankara military-fiscal system assigned territories to commanders (Nayakas) who built vast stone irrigation tanks and pillared temple mandapas across South India."
                    ),
                    StoryCard(
                        id = "ind_c_vij_2",
                        chapterLabel = "CHAPTER II · THE DECCAN MIRROR",
                        heading = "Bahmanis, Bidar, and the Battle of Talikota",
                        dateStamp = "1347 – 1565 CE",
                        narrative = "Just north of the Krishna River rose the Bahmani Sultanate (1347), which later split into five vibrant Deccan Sultanates—Bijapur, Golconda, Ahmadnagar, Bidar, and Berar. Far from a simple religious divide, Vijayanagara and the Deccan Sultanates frequently allied across faith lines, hired each other's soldiers, and blended architectural motifs (like Hampi's arched Lotus Mahal). Yet strategic rivalry over the fertile Raichur Doab culminated in 1565 when a Deccan coalition defeated Rama Raya at Talikota, devastating Hampi.",
                        globalContextNote = "Golconda's alluvial mines soon supplied the world's most famous diamonds—including the Koh-i-Noor and Hope Diamond.",
                        proScholarNote = "Historian Richard Eaton emphasizes that Vijayanagara's rulers employed thousands of Muslim cavalrymen and archers, proving medieval Deccan politics turned on territory and horse supply rather than simple sectarianism."
                    ),
                    StoryCard(
                        id = "ind_c_vij_3",
                        chapterLabel = "CHAPTER III · THE NORTHEAST SHIELD",
                        heading = "The Ahom Kingdom of the Brahmaputra",
                        dateStamp = "1228 – 1826 CE",
                        narrative = "Indian history is incomplete without the Northeast! In 1228, Tai-Shan prince Sukaphaa crossed the Patkai hills into Assam's fertile Brahmaputra valley and founded the Ahom Kingdom, which endured for nearly 600 years. Organizing society through the Paik militia-and-labor system and recording meticulous prose chronicles called Buranjis, the Ahoms built wet-rice embankments, assimilated local Assamese culture, and repeatedly defeated both Bengal Sultanate and Mughal invasions—most famously under Lachit Borphukan at Saraighat (1671).",
                        globalContextNote = "The Ahoms' Buranji chronicles represent one of South Asia's finest traditions of secular, dated historical record-keeping.",
                        proScholarNote = "Including the Ahoms breaks the Indo-Gangetic bias of standard history textbooks, showcasing how riverine logistics and guerrilla naval warfare protected the Brahmaputra valley for six centuries."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_vij_1",
                        prompt = "Place these peninsular and northeastern milestones in order.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("vij_o1", "Sukaphaa founds the Ahom Kingdom in Assam", "1228 CE"),
                            ChronologyEventItem("vij_o2", "Harihara & Bukka establish Vijayanagara at Hampi", "1336 CE"),
                            ChronologyEventItem("vij_o3", "Deccan Sultanate coalition wins Battle of Talikota", "1565 CE")
                        ),
                        historianExplanation = "Powerful non-Delhi states shaped Assam and the Deccan continuously across the late medieval and early modern centuries."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_vij_2",
                        prompt = "Match each regional state with its signature institution.",
                        pairs = listOf(
                            ConceptPair("vij_m1", "Vijayanagara", "Nayankara chiefs & Hampi's fortified canals"),
                            ConceptPair("vij_m2", "Ahom Kingdom", "Paik militia system & Buranji chronicles"),
                            ConceptPair("vij_m3", "Deccan Sultanates", "Golconda diamonds & Indo-Persian Bidar colleges")
                        ),
                        historianExplanation = "Each regional power engineered original military, literary, and economic systems tailored to its geography."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_vij_3",
                        prompt = "Why did Vijayanagara kings adopt the title 'Hindu-raya-suratrana' (Sultan among Hindu Kings) and build the arched Lotus Mahal?",
                        excerpt = "Krishnadevaraya's court adopted Persianate diplomatic titles, horse-cavalry tactics, and domed pavilions alongside towering Dravida temple gopurams.",
                        options = listOf(
                            "Because the Bahmani Sultanate forced Vijayanagara to adopt Islamic court law by treaty",
                            "They participated confidently in a shared cosmopolitan Deccan political vocabulary while asserting supreme regional sovereignty",
                            "Because Portuguese architects in Goa designed Hampi's royal quarter",
                            "Because Vijayanagara rulers abandoned Dravida temple patronage in the 16th century"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Vijayanagara's hybrid court dress, titles, and architecture reveal a deeply interconnected, pragmatic medieval Deccan rather than two hermetically sealed worlds.",
                        distractorNudges = mapOf(
                            0 to "Vijayanagara was a sovereign rival and peer of the Deccan Sultanates—adopting 'Suratrana' signaled equal international prestige, not submission.",
                            2 to "The Lotus Mahal blends Deccan Indo-Islamic arches with South Indian stepped eaves long before Goa's architecture shaped inland courts.",
                            3 to "Krishnadevaraya simultaneously financed towering Dravida gopurams at Hampi, Tirupati, and Kanchipuram."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("A Forgotten Empire (Vijayanagar)", "Robert Sewell (translating Paes & Nuniz)", "Primary Portuguese eyewitness accounts of 16th-century Hampi."),
                    HistorianSource("India in the Persianate Age", "Richard M. Eaton", "Masterful synthesis of Deccan cosmopolitanism and regional statecraft.")
                )
            ),
            HistoryLesson(
                id = "ind_era3_bhakti_sufi",
                eraId = "ind_era3",
                orderInEra = 5,
                title = "Bhakti & Sufi: The Vernacular Revolution",
                subtitle = "How wandering poets, weavers, and mystics democratized devotion and forged India's modern languages",
                region = "Tamilakam & Peninsular South",
                dateLabel = "800 – 1600 CE",
                readMinutes = 7,
                xpReward = 130,
                hookQuestion = "Kings built palaces in Sanskrit and Persian—so who actually created the shared emotional vocabulary and modern languages spoken across India today?",
                overviewSummary = "Beginning with Tamil Alvars and Nayanars and sweeping north through Basavanna, Lal Ded, Nizamuddin Auliya, Kabir, Mirabai, Chaitanya, and Guru Nanak, the Bhakti and Sufi movements challenged ritual exclusivity, uplifted vernacular tongues, and preached direct human love.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_bha_1",
                        chapterLabel = "CHAPTER I · SOUTHERN SPARK",
                        heading = "Alvars, Nayanars, and Basavanna's Anubhava Mantapa",
                        dateStamp = "c. 600 – 1200 CE",
                        narrative = "The Bhakti revolution began in the Tamil South with ecstatic poet-saints—Vaishnava Alvars (including the fiercely independent woman poet Andal) and Shaiva Nayanars—who sang directly to God in everyday Tamil rather than elite Sanskrit. By the 12th century in Karnataka, Basavanna and Akka Mahadevi led the Virashaiva (Lingayat) movement, gathering shoemakers, weavers, and women inside the 'Hall of Spiritual Experience' (Anubhava Mantapa) to compose bold Kannada vachanas rejecting caste hierarchy.",
                        primarySourceQuote = "The rich will make temples for Shiva. What shall I, a poor man, do? My legs are pillars, the body the shrine, the head a cupola of gold.",
                        primarySourceAuthor = "Basavanna · Kannada Vachana 820 (12th Century)",
                        globalContextNote = "Bhakti broke the linguistic monopoly of scholarly Sanskrit in India centuries before the Reformation challenged Latin in Europe.",
                        proScholarNote = "Historians distinguish Saguna Bhakti (devotion to God with form, like Mirabai, Surdas, and Tulsidas) from Nirguna Bhakti (devotion to a formless, universal Divine, like Kabir and Guru Nanak)."
                    ),
                    StoryCard(
                        id = "ind_c_bha_2",
                        chapterLabel = "CHAPTER II · KHANQAHS & COMPOSITE CULTURE",
                        heading = "Sufi Mystics and Shared Sacred Spaces",
                        dateStamp = "c. 1200 – 1500 CE",
                        narrative = "Alongside Bhakti, Sufi orders—especially the Chishti silsila of Muinuddin Chishti in Ajmer, Baba Farid in Punjab, and Nizamuddin Auliya in Delhi—turned their hospices (khanqahs) into open sanctuaries where kings and beggars ate together from free community kitchens (langars). Chishti saints stayed aloof from royal politics, conversed with Nath yogis, and embraced local Hindavi and Punjabi music (sama) to awaken spiritual love.",
                        primarySourceQuote = "Do not ask for a needle, bring me scissors? No—give me a needle! My work is to stitch hearts together, not to cut them apart.",
                        primarySourceAuthor = "Attributed to Baba Farid of Pakpattan (13th Century)",
                        globalContextNote = "Baba Farid's Punjabi devotional verses were later revered so deeply that Guru Arjan included them right inside the Sikh scripture, the Guru Granth Sahib.",
                        proScholarNote = "In Kashmir, female mystic Lal Ded's vakhs and Nund Rishi's Kashmiri verses similarly wove Shaiva philosophy and Sufi humility into one shared regional idiom."
                    ),
                    StoryCard(
                        id = "ind_c_bha_3",
                        chapterLabel = "CHAPTER III · WEAVER, PRINCESS & GURU",
                        heading = "Kabir, Mirabai, and Guru Nanak",
                        dateStamp = "c. 1440 – 1560 CE",
                        narrative = "In 15th-century Banaras, an unlettered Muslim-raised weaver named Kabir fearlessly mocked both rigid pandits and arrogant qazis in razor-sharp Hindi dohas. In Rajasthan, Rajput princess Mirabai walked away from palace patriarchy to sing ecstatic Krishna devotion. And in Punjab, Guru Nanak traveled thousands of miles preaching Ik Onkar (One Universal Creator), honest labor, gender equality, and Langar—a community meal where people of every background sit in one equal row (pangat), founding the Sikh faith.",
                        primarySourceQuote = "Why call woman inferior, when from her kings are born?",
                        primarySourceAuthor = "Guru Nanak · Asa di Var, Guru Granth Sahib",
                        globalContextNote = "Together, Bhakti and Sufi poets crystallized literary Marathi (Jnaneshwar, Tukaram), Bengali (Chaitanya), Assamese (Sankardev), Punjabi, Hindi, and Gujarati.",
                        proScholarNote = "Beyond spirituality, Bhakti and Sufi songs functioned as medieval India's grassroots social critique—giving artisans, women, and marginalized castes enduring cultural voice."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_bha_1",
                        prompt = "Trace the geographical journey of the Bhakti-Sufi movement.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("bha_o1", "Tamil Alvars & Nayanars spark vernacular devotion", "c. 700 CE"),
                            ChronologyEventItem("bha_o2", "Basavanna leads Karnataka vachana movement", "c. 1160 CE"),
                            ChronologyEventItem("bha_o3", "Kabir, Mirabai & Guru Nanak transform northern India", "c. 1500 CE")
                        ),
                        historianExplanation = "As an old proverb put it: 'Bhakti was born in Dravida (the South), grew in Karnataka, matured in Maharashtra, and bloomed across Gujarat and North India.'"
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_bha_2",
                        prompt = "Match each saint-thinker with their core contribution.",
                        pairs = listOf(
                            ConceptPair("bha_m1", "Kabir", "Nirguna Banaras weaver critiquing rigid orthodoxy"),
                            ConceptPair("bha_m2", "Guru Nanak", "Founded Sikhism, Ik Onkar & egalitarian Langar"),
                            ConceptPair("bha_m3", "Nizamuddin Auliya", "Delhi Chishti Sufi hosting open khanqah kitchens")
                        ),
                        historianExplanation = "Across regions and traditions, these figures prioritized direct ethical compassion over ritual status."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_bha_3",
                        prompt = "What lasting cultural transformation did Bhakti and Sufi poets accomplish by composing in Tamil, Kannada, Marathi, Hindi, Bengali, and Punjabi?",
                        excerpt = "Ordinary weavers, potters, and farmers memorized and sang devotional poems without needing priestly translators.",
                        options = listOf(
                            "They standardized a single pan-Indian court language to replace regional dialects",
                            "They persuaded royal courts to abolish Sanskrit and Persian completely from administration",
                            "They elevated everyday spoken tongues into rich literary languages and broadened access to moral and philosophical life",
                            "They confined devotional poetry strictly to written manuscripts inside monastic libraries"
                        ),
                        correctIndex = 2,
                        historianExplanation = "India's vibrant multilingual literary landscape today rests directly on the vernacular revolution ignited by Bhakti and Sufi poets.",
                        distractorNudges = mapOf(
                            0 to "Far from imposing one single language, Bhakti and Sufi saints celebrated regional diversity—nurturing Tamil, Kannada, Marathi, Bengali, Punjabi, and Hindi alike.",
                            1 to "Sanskrit and Persian continued to thrive in courts and academies; Bhakti and Sufi verse created a vibrant parallel public sphere for everyone.",
                            3 to "Most verses spread orally through singing, bhajans, qawwali, and street gatherings—reaching non-literate artisans directly."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Songs of the Saints of India", "John Stratton Hawley & Mark Juergensmeyer", "Luminous portraits of Ravidas, Kabir, Nanak, Surdas, Mirabai, and Tulsidas."),
                    HistorianSource("Speaking of Siva", "Translated by A. K. Ramanujan", "Classic translation of Basavanna and Akka Mahadevi's Kannada vachanas.")
                )
            )
        )
    )
}

package com.example.data.curriculum

import com.example.R
import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistorianSource
import com.example.model.HistoricalEra
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard

internal object CurriculumEra1And2 {

    val era1 = HistoricalEra(
        id = "era_1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "Dawn of Civilizations",
        subtitle = "First migrations, farming villages, river valleys, and scripts",
        dateRange = "70,000 BCE – 600 BCE",
        bannerResId = R.drawable.img_era_ancient_1796654481295,
        artifactName = "Sumerian Clay Ration Tablet",
        artifactOrigin = "Uruk, Mesopotamia · c. 3100 BCE",
        artifactDescription = "Impressed with a reed stylus on damp river clay, early accounting tablets evolved into the world's oldest surviving literary script.",
        lessons = listOf(
            HistoryLesson(
                id = "era1_neolithic",
                eraId = "era_1",
                orderInEra = 1,
                title = "Out of Africa & The First Farmers",
                subtitle = "How campfire storytellers crossed the globe and invented agriculture",
                region = "East Africa & Fertile Crescent",
                dateLabel = "c. 70,000 – 4000 BCE",
                readMinutes = 3,
                xpReward = 100,
                hookQuestion = "If foraging took only four hours a day, why did humanity trade wild freedom for backbreaking wheat fields?",
                overviewSummary = "Start at the literal beginning of human history. Before kings, money, or cities existed, small bands of Homo sapiens walked out of Africa, crossed oceans to Australia and the Americas, and—when the Ice Age melted—sparked the Neolithic Farming Revolution that created surplus food, villages, and eventually every civilization on Earth.",
                storyCards = listOf(
                    StoryCard(
                        id = "era1_neo_c1",
                        chapterLabel = "I · The Great Walk",
                        heading = "Campfires, Stories & Crossing Every Continent",
                        dateStamp = "c. 70,000 – 15,000 BCE",
                        narrative = "Long before stone pyramids, our ancestors carried humanity's greatest toolkit inside their heads: language, cooperation, and shared imagination. Starting from East and Southern Africa, small bands followed coastlines and seasonal game into Asia, sailed bamboo rafts to Australia by 50,000 BCE, painted galloping bison inside dark caves at Chauvet and Sulawesi, and crossed Beringia into the Americas—becoming the first truly global species.",
                        globalContextNote = "Early Homo sapiens shared the planet briefly with Neanderthals in Eurasia and Denisovans in Asia—and modern DNA proves our ancestors met and mingled.",
                        proScholarNote = "Paleogenomics overturned the older 'total replacement' model: modern non-African populations carry roughly 1–2% Neanderthal ancestry, and Oceanian and East Asian populations carry measurable Denisovan DNA from repeated Eurasian encounters.",
                        plainEnglishTakeaway = "Before farming or metal existed, language and teamwork let small human bands cross every ocean and continent on Earth."
                    ),
                    StoryCard(
                        id = "era1_neo_c2",
                        chapterLabel = "II · The Ice Melts",
                        heading = "The Accidental Invention of Farming",
                        dateStamp = "c. 10,000 – 8000 BCE",
                        narrative = "Around 10,000 BCE, the last Ice Age thawed into a warm, stable climate called the Holocene. In the hills of the Fertile Crescent, wild barley and einkorn wheat grew so thick that families could harvest months of calories in weeks—and began staying put. Independently, communities domesticated rice along China's Yangtze River, maize and squash in Mexico, potatoes in the Andes, and sorghum in West Africa.",
                        primarySourceQuote = "At Göbekli Tepe, hunter-gatherers carved 16-ton T-shaped limestone pillars 6,000 years before Stonehenge—proving shared ritual came even before cities.",
                        primarySourceAuthor = "Archaeological synthesis of Göbekli Tepe, southeastern Anatolia (c. 9600 BCE)",
                        globalContextNote = "Farming was not invented once and copied; at least seven distinct regions around the world domesticated local plants independently.",
                        proScholarNote = "Archaeologist Klaus Schmidt's work at Göbekli Tepe inverted V. Gordon Childe's classic 'oasis' sequence: monumental collective sanctuary building by mobile foragers actually preceded full plant domestication rather than resulting from it.",
                        mythBust = "Early humans invented farming in one clever leap to get an easier, healthier life." to "Skeletal archaeology shows early farmers worked harder and suffered more nutritional stress than foragers—farming took root gradually because Holocene warmth made wild grain dense enough to settle beside."
                    ),
                    StoryCard(
                        id = "era1_neo_c3",
                        chapterLabel = "III · The Bargain",
                        heading = "Granaries, Pottery & The Birth of Inequality",
                        dateStamp = "c. 7500 – 4500 BCE",
                        narrative = "Agriculture carried a jaw-dropping plot twist. Skeletons show early farmers worked harder, stood shorter, and caught more diseases from livestock than neighboring foragers. Yet farming produced one unstoppable superpower: stored grain surplus. Full granaries fed booming populations—and freed specialists to become potters, weavers, metallurgists, priests, and soldiers in bustling mudbrick towns like Çatalhöyük.",
                        globalContextNote = "Once food could be stored in jars and locked behind walls, humanity invented property lines, inheritance, taxes—and the first walled towns.",
                        proScholarNote = "Political anthropologist James C. Scott highlights that early states formed almost exclusively around cereal grains (wheat, barley, rice, maize) rather than tubers because grains ripen simultaneously above ground, making them visible, divisible, and taxable."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "era1_neo_q1",
                        prompt = "Trace humanity's first great leap in chronological order:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("n1", "Homo sapiens bands migrate out of Africa across Asia and to Australia", "c. 60,000–50,000 BCE"),
                            ChronologyEventItem("n2", "End of the Ice Age triggers wild grain domestication in the Fertile Crescent", "c. 10,000 BCE"),
                            ChronologyEventItem("n3", "Dense farming towns like Çatalhöyük flourish with pottery and granaries", "c. 7000 BCE")
                        ),
                        historianExplanation = "Humans peopled nearly the entire planet as skilled foragers tens of thousands of years before Holocene warming enabled settled farming villages."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era1_neo_q2",
                        prompt = "Connect each cradle of early agriculture with its signature domesticated crop:",
                        pairs = listOf(
                            ConceptPair("np1", "Fertile Crescent (West Asia)", "Wheat, barley, and lentils"),
                            ConceptPair("np2", "Yangtze River Valley (China)", "Wet-field rice"),
                            ConceptPair("np3", "Mesoamerica & Andes", "Maize, squash, and potatoes")
                        ),
                        historianExplanation = "Agriculture was a global human breakthrough—invented independently on multiple continents using distinct native plants."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era1_neo_q3",
                        prompt = "What surprising trade-off do bioarchaeologists uncover when comparing early Neolithic farmers' skeletons with contemporary foragers?",
                        excerpt = null,
                        options = listOf(
                            "Early farmers grew taller and lived longer immediately because grain eliminated seasonal famine",
                            "Early farmers endured heavier labor, narrower diets, and livestock diseases, yet storable grain supported far denser settled populations",
                            "Early farmers abandoned pottery and permanent dwellings whenever regional rainfall fluctuated"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Historians call farming a 'demographic engine': even when individual workloads and infectious disease rose, storable grain fed dense communities that birthed pottery, metallurgy, and cities.",
                        distractorNudges = mapOf(
                            0 to "Look closely at the osteological evidence: early cereal diets actually reduced average stature and left tooth enamel defects compared with varied foraging diets.",
                            2 to "Settled grain storage made pottery jars and permanent mudbrick granaries more essential, not less—even during dry spells."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Against the Grain: A Deep History of the Earliest States",
                        authorOrInstitution = "James C. Scott (Yale University)",
                        note = "Landmark synthesis on Holocene ecology, early grain domestication, and village life."
                    ),
                    HistorianSource(
                        title = "First Farmers: The Origins of Agricultural Societies",
                        authorOrInstitution = "Peter Bellwood (Australian National University)",
                        note = "Global archaeological comparison of independent agricultural revolutions."
                    )
                )
            ),
            HistoryLesson(
                id = "era1_sumer",
                eraId = "era_1",
                orderInEra = 2,
                title = "Clay, Barley & Cuneiform",
                subtitle = "How temple ledgers in Sumer birthed human writing",
                region = "Mesopotamia",
                dateLabel = "c. 3400 – 1750 BCE",
                readMinutes = 3,
                xpReward = 100,
                hookQuestion = "Why was the earliest writing invented for barley rations rather than royal poetry?",
                overviewSummary = "Between the Tigris and Euphrates rivers, growing cities like Uruk faced a new administrative puzzle: tracking grain harvests, canals, and artisan workshops. Pressed reed wedges on clay transformed accounting into law, astronomy, and epic literature.",
                storyCards = listOf(
                    StoryCard(
                        id = "era1_sumer_c1",
                        chapterLabel = "I · River Engineering",
                        heading = "Cities Built on Silt and Irrigation",
                        dateStamp = "c. 3500 BCE",
                        narrative = "Southern Mesopotamia held little timber or stone, yet its alluvial floodplain could yield abundant barley when water was channeled carefully. Digging and maintaining miles of irrigation canals required organized labor, giving rise to Uruk, Ur, and Lagash—dense urban centers of tens of thousands of residents.",
                        globalContextNote = "Around the same millennium, agricultural villages along the Nile and Yellow River were also expanding into regional chiefdoms.",
                        proScholarNote = "Environmental historians note a hidden fragility in Sumerian irrigation: evaporating canal water slowly deposited salts in southern fields, gradually forcing farmers to shift from higher-yield wheat to salt-tolerant barley by 2100 BCE.",
                        plainEnglishTakeaway = "Digging shared canals forced thousands of families to organize together—turning mud villages into the world's first cities."
                    ),
                    StoryCard(
                        id = "era1_sumer_c2",
                        chapterLabel = "II · Birth of Script",
                        heading = "From Reed Tallies to Cuneiform",
                        dateStamp = "c. 3200 BCE",
                        narrative = "Temple scribes first scratched pictographs of sheep, barley jars, and land parcels into wet clay cushions. Over centuries, scribes tilted cut reed styluses to press wedge-shaped ('cuneiform') syllables rapidly, unlocking the ability to record treaties, love songs, and the Epic of Gilgamesh.",
                        primarySourceQuote = "29,086 measures of barley over 37 months. Signed: Kushim.",
                        primarySourceAuthor = "Proto-cuneiform accounting tablet from Uruk (c. 3100 BCE), the earliest known personal name in history",
                        globalContextNote = "Because baked clay tablets survived fires that destroyed papyrus and parchment, over half a million cuneiform records remain readable today.",
                        proScholarNote = "Denise Schmandt-Besserat showed that cuneiform evolved out of three-dimensional clay accounting tokens sealed inside hollow clay envelopes (bullae)—proving writing began as an audit trail before adopting phonetic rebus signs.",
                        mythBust = "The earliest writing was invented by kings and poets to preserve heroic epics and sacred myths." to "Roughly 85% of the oldest Uruk clay tablets are mundane temple receipts tracking barley rations, sheep herds, and beer allotments; literature like Gilgamesh came centuries later."
                    ),
                    StoryCard(
                        id = "era1_sumer_c3",
                        chapterLabel = "III · Codified Law",
                        heading = "Hammurabi's Stele in Babylon",
                        dateStamp = "c. 1754 BCE",
                        narrative = "Centuries after Sumerian city-states rose, the Babylonian ruler Hammurabi unified much of Mesopotamia and carved 282 legal rulings onto a black basalt pillar placed in public view. Its clauses covered merchant contracts, irrigation neglect, doctors' fees, and family property—establishing that law stood visibly above private whims.",
                        primarySourceQuote = "That the strong might not injure the weak, in order to protect the widows and orphans, I have inscribed my precious words upon my stela.",
                        primarySourceAuthor = "Prologue to the Code of Hammurabi (c. 1754 BCE, Louvre Museum)",
                        globalContextNote = "Hammurabi built on earlier Sumerian legal codes such as Ur-Nammu's (c. 2100 BCE), which relied primarily on monetary fines.",
                        proScholarNote = "Legal historians emphasize that Hammurabi's penalties were explicitly stratified across three legal classes—awilum (landed elites), mushkenum (commoners), and wardum (enslaved persons)—meaning 'eye for an eye' applied strictly between social equals."
                    ),
                    StoryCard(
                        id = "era1_sumer_c4",
                        chapterLabel = "IV · Enduring Legacy",
                        heading = "Base-60 Time and Celestial Maps",
                        dateStamp = "c. 1600 BCE",
                        narrative = "Mesopotamian mathematicians calculated in base-60 because 60 divides cleanly by 2, 3, 4, 5, 6, 10, 12, and 15. Every time you glance at a 60-minute hour or measure a 360-degree circle, you are using a mental instrument refined by Babylonian scribes.",
                        primarySourceQuote = "Climb Uruk's wall and walk back and forth! Survey its foundations, examine the brickwork!",
                        primarySourceAuthor = "Standard Babylonian Epic of Gilgamesh, Tablet I (c. 1200 BCE, preserving older Sumerian tales)",
                        globalContextNote = "Babylonian eclipse tables later informed Greek, Indian, and Islamic astronomers across Eurasia.",
                        proScholarNote = "Clay tablet Plimpton 322 (c. 1800 BCE) lists precise Pythagorean number triples over a millennium before Pythagoras, demonstrating advanced sexagesimal geometry used in land surveying and canal engineering."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "era1_sumer_q1",
                        prompt = "Place these Mesopotamian breakthroughs in chronological order from earliest to latest:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("c1", "Irrigation canals nourish the city of Uruk", "c. 3500 BCE"),
                            ChronologyEventItem("c2", "Kushim signs proto-cuneiform barley ledgers", "c. 3100 BCE"),
                            ChronologyEventItem("c3", "Hammurabi inscribes his basalt law stele", "c. 1754 BCE")
                        ),
                        historianExplanation = "Urban irrigation came first, driving administrative needs that created cuneiform; Babylon's Code of Hammurabi followed over a millennium later."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era1_sumer_q2",
                        prompt = "Pair each Mesopotamian innovation with its primary purpose:",
                        pairs = listOf(
                            ConceptPair("p1", "Cuneiform reed stylus", "Wedge-shaped writing on clay"),
                            ConceptPair("p2", "Base-60 mathematics", "Dividing hours and circles cleanly"),
                            ConceptPair("p3", "Hammurabi's Stele", "Publicly visible legal rulings")
                        ),
                        historianExplanation = "Writing, standardized mathematics, and public law codes formed the administrative pillars of early Mesopotamian states."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era1_sumer_q3",
                        prompt = "What does the famous 'Kushim' tablet reveal about why writing first emerged in Uruk?",
                        excerpt = "\"29,086 measures of barley over 37 months. Signed: Kushim.\"",
                        options = listOf(
                            "Early writing was created to record royal genealogies and military treaties between city-states",
                            "Early writing began as religious hymns chanted by priests during seasonal flood festivals",
                            "Early writing evolved from temple accounting, inventory tracking, and institutional logistics"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Historians note that roughly 85% of the earliest Uruk tablets are administrative receipts and ration accounts—bureaucracy preceded literature by centuries.",
                        distractorNudges = mapOf(
                            0 to "Look at the content of the tablet itself: Kushim isn't bragging about a battle or royal bloodline—he is tallying barley across 37 months.",
                            1 to "Temples did run the economy, so scribes worked inside temple complexes, yet their earliest records were ledgers of goods rather than poetic hymns."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Cuneiform and the Invention of Writing",
                        authorOrInstitution = "Metropolitan Museum of Art · Heilbrunn Timeline",
                        note = "Archaeological overview of Uruk IV proto-cuneiform tablets."
                    ),
                    HistorianSource(
                        title = "A History of the Ancient Near East, ca. 3000–323 BC",
                        authorOrInstitution = "Marc Van De Mieroop (Columbia University)",
                        note = "Standard university synthesis on Sumerian urbanism and Babylonian law."
                    )
                )
            ),
            HistoryLesson(
                id = "era1_nile",
                eraId = "era_1",
                orderInEra = 3,
                title = "The Nile, Maat & Monumental Egypt",
                subtitle = "Seasonal floods, hieroglyphs, and skilled builders of Giza",
                region = "Northeast Africa",
                dateLabel = "c. 3100 – 1200 BCE",
                readMinutes = 3,
                xpReward = 100,
                hookQuestion = "How did a predictable annual flood sustain one of history's longest-lived civilizations?",
                overviewSummary = "Unlike the erratic Tigris and Euphrates, the Nile swelled each summer with clockwork regularity, depositing dark fertile silt across narrow valley banks. Around this rhythm grew a unified kingdom anchored in cosmic balance—Maat.",
                storyCards = listOf(
                    StoryCard(
                        id = "era1_nile_c1",
                        chapterLabel = "I · Gift of the Flood",
                        heading = "Three Seasons of the River",
                        dateStamp = "c. 3100 BCE",
                        narrative = "Ancient Egyptians divided their year into Inundation (Akhet), Emergence (Peret), and Harvest (Shemu). Because desert sands flanked the valley on both sides, the Nile doubled as both farm supplier and national highway: boats drifted north with the current and sailed south with prevailing winds.",
                        primarySourceQuote = "Hail to you, O Nile, who issues from the earth and comes to keep Egypt alive—bringing food and rich provisions, creating all good things.",
                        primarySourceAuthor = "Hymn to the Nile (Middle Kingdom literary tradition, c. 2000 BCE)",
                        globalContextNote = "Around 3100 BCE, Upper and Lower Egypt unified under early dynastic rulers such as Narmer, forming the first large territorial state.",
                        proScholarNote = "Egyptologists contrast the Nile's predictable late-summer monsoon-fed inundation with the volatile Tigris-Euphrates floods—helping explain why Egyptian political ideology prized cosmic equilibrium (Maat) and unified kingship.",
                        plainEnglishTakeaway = "The Nile acted as both fertilizer and two-way highway, letting Egypt unite into one kingdom far earlier than fragmented rivals."
                    ),
                    StoryCard(
                        id = "era1_nile_c2",
                        chapterLabel = "II · Builders of Giza",
                        heading = "Organized Crews, Not Mythic Chains",
                        dateStamp = "c. 2560 BCE",
                        narrative = "Excavations at the workers' town of Heit el-Ghurab near Giza transformed modern understanding of pyramid building. Archaeologists uncovered bakeries, cattle bones, medical care for healed fractures, and rotating crews of Egyptian farmers drafted during the flood season when fields lay underwater.",
                        primarySourceQuote = "Day 25: Inspector Merer spends the day with his phyle hauling limestone blocks from Tura South toward Akhet-Khufu.",
                        primarySourceAuthor = "Diary of Merer (c. 2560 BCE), papyrus logbooks discovered at Wadi al-Jarf",
                        globalContextNote = "The Wadi al-Jarf papyri are the oldest known papyrus documents ever found, offering an eyewitness logistics log of the Great Pyramid.",
                        proScholarNote = "Zooarchaeological analysis at Heit el-Ghurab shows workers consumed prime beef, sheep, and bread in state commissaries—demonstrating that Old Kingdom corvée labor functioned as a redistributive tax-and-ration system rather than chattel slavery.",
                        mythBust = "The Great Pyramids of Giza were built by whips and legions of enslaved foreign captives." to "Excavations of the Giza workers' town and Inspector Merer's papyrus logbooks prove rotating, well-fed crews of Egyptian citizens and skilled artisans built the pyramids during the annual flood season."
                    ),
                    StoryCard(
                        id = "era1_nile_c3",
                        chapterLabel = "III · Cosmology & Trade",
                        heading = "Hatshepsut's Voyage to Punt",
                        dateStamp = "c. 1470 BCE",
                        narrative = "During the New Kingdom, Pharaoh Hatshepsut—one of Egypt's most accomplished female monarchs—prioritized maritime diplomacy over constant warfare. Her Red Sea expedition to the Land of Punt (the Horn of Africa) returned with live myrrh trees, ebony, ivory, and gold, commemorated in relief carvings at Deir el-Bahari.",
                        globalContextNote = "Egypt also interacted closely with Nubia (Kush) to the south, sharing religious motifs, gold networks, and eventually royal dynasties.",
                        proScholarNote = "Hatshepsut's reliefs at Deir el-Bahari depict Queen Ati of Punt and exotic Red Sea marine species with botanical accuracy; later erasure of her cartouches under Thutmose III likely aimed to secure his son's succession rather than erase her military or economic record."
                    ),
                    StoryCard(
                        id = "era1_nile_c4",
                        chapterLabel = "IV · Script & Diplomacy",
                        heading = "Papyrus, Scribes & the First Peace Treaty",
                        dateStamp = "c. 1259 BCE",
                        narrative = "Marsh reeds pressed into flexible papyrus sheets allowed rapid record-keeping in cursive hieratic script. After the Battle of Kadesh, Ramesses II and Hittite King Hattusili III signed the Treaty of Kadesh—the earliest surviving international peace accord, inscribed in both Egyptian and Akkadian.",
                        globalContextNote = "A bronze replica of the Treaty of Kadesh hangs today at United Nations headquarters in New York.",
                        proScholarNote = "The Late Bronze Age 'Amarna Letters' (c. 1360–1332 BCE) show that pharaohs, Hittite kings, Babylon, and Mitanni already operated a formalized diplomatic club writing in Akkadian cuneiform and addressing one another as 'Great Brothers.'"
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era1_nile_q1",
                        prompt = "What did the 2013 discovery of Inspector Merer's papyrus logbook at Wadi al-Jarf prove about the Great Pyramid's construction?",
                        excerpt = "\"Inspector Merer spends the day with his phyle hauling limestone blocks from Tura South toward Akhet-Khufu.\"",
                        options = listOf(
                            "Foreign mercenary engineers from Mesopotamia supervised all Old Kingdom quarries",
                            "Organized, state-provisioned Egyptian work teams moved casing limestone by engineered Nile canals on tight schedules",
                            "Pyramid construction relied strictly on local Giza stone with no river transport required"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Published by Pierre Tallet, Merer's logbook proves sophisticated state bureaucracy, canal engineering, and organized Egyptian phyles built Khufu's pyramid.",
                        distractorNudges = mapOf(
                            0 to "Merer's team ('phyle') was an Egyptian labor crew operating under royal official Ankhhaf, not foreign contractors.",
                            2 to "Notice the quarry name in the excerpt: fine white casing limestone came from Tura across the Nile and traveled by boat right up to Giza's harbor."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era1_nile_q2",
                        prompt = "Connect each Egyptian milestone to its historical significance:",
                        pairs = listOf(
                            ConceptPair("e1", "Hatshepsut's Punt Expedition", "Red Sea trade for myrrh & ebony"),
                            ConceptPair("e2", "Treaty of Kadesh (1259 BCE)", "Earliest surviving peace treaty"),
                            ConceptPair("e3", "Papyrus marsh reeds", "Portable writing medium for scribes")
                        ),
                        historianExplanation = "Egypt paired monumental architecture with far-reaching diplomacy, Red Sea trade, and portable archival records."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era1_nile_q3",
                        prompt = "Order these milestones of Ancient Egypt chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("n1", "Unification of Upper and Lower Egypt", "c. 3100 BCE"),
                            ChronologyEventItem("n2", "Construction of the Great Pyramid at Giza", "c. 2560 BCE"),
                            ChronologyEventItem("n3", "Treaty of Kadesh signed with the Hittites", "c. 1259 BCE")
                        ),
                        historianExplanation = "Egypt's Old Kingdom pyramids stood already a thousand years old when New Kingdom pharaohs like Hatshepsut and Ramesses II ruled."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Red Sea Scrolls: How Ancient Papyri Reveal the Secrets of the Pyramids",
                        authorOrInstitution = "Pierre Tallet & Mark Lehner",
                        note = "Primary publication of the Wadi al-Jarf logbooks and Giza workers' village."
                    ),
                    HistorianSource(
                        title = "Ancient Egypt Collection & Gallery Notes",
                        authorOrInstitution = "British Museum · Department of Egypt and Sudan",
                        note = "Verified chronology of Old and New Kingdom statecraft."
                    )
                )
            ),
            HistoryLesson(
                id = "era1_indus",
                eraId = "era_1",
                orderInEra = 4,
                title = "Grid Cities of the Indus Valley",
                subtitle = "Urban sanitation, standardized weights, and an undeciphered script",
                region = "South Asia",
                dateLabel = "c. 2600 – 1900 BCE",
                readMinutes = 3,
                xpReward = 100,
                hookQuestion = "How did a civilization spanning a million square kilometers thrive without giant royal palaces?",
                overviewSummary = "Across modern Pakistan and northwestern India, the Harappan civilization built astonishingly uniform brick cities—Mohenjo-daro, Harappa, and Dholavira—prioritizing public water engineering and long-distance maritime trade.",
                storyCards = listOf(
                    StoryCard(
                        id = "era1_indus_c1",
                        chapterLabel = "I · Urban Design",
                        heading = "Baked Bricks and Covered Drains",
                        dateStamp = "c. 2500 BCE",
                        narrative = "Cities across the Indus basin shared an unmistakable architectural grammar: kiln-fired bricks molded to a precise 1:2:4 ratio, wide orthogonal avenues, private household wells, and brick-lined sewer channels running beneath streets with removable inspection slabs.",
                        globalContextNote = "At its height around 2200 BCE, the Indus Valley civilization covered a larger geographic footprint than Old Kingdom Egypt and Sumer combined.",
                        proScholarNote = "Unlike Mesopotamia's sun-dried mudbrick towns, Harappan builders fired bricks in kilns to withstand annual monsoon floods—requiring vast timber fuel networks and coordinated municipal standards across over a thousand kilometers.",
                        plainEnglishTakeaway = "Indus cities poured their wealth into public sanitation, clean wells, and standard bricks instead of giant royal tombs."
                    ),
                    StoryCard(
                        id = "era1_indus_c2",
                        chapterLabel = "II · Civic Equality?",
                        heading = "The Great Bath of Mohenjo-daro",
                        dateStamp = "c. 2400 BCE",
                        narrative = "Unlike Mesopotamia or Egypt, archaeologists have uncovered no massive tombs stuffed with royal treasure or colossal battle monuments in Indus cities. Instead, the centerpiece of Mohenjo-daro is the Great Bath—a waterproofed bitumen-lined brick pool likely used for communal ritual purification.",
                        primarySourceQuote = "Meluhha ships bring carnelian, lapis lazuli, ivory, and wood to the quays of Akkad.",
                        primarySourceAuthor = "Mesopotamian cuneiform trade inscription of Sargon of Akkad (c. 2300 BCE), widely identified by historians with the Indus region",
                        globalContextNote = "Indus carnelian beads and unicorn-motif steatite seals have been excavated in Oman, Bahrain, and royal tombs in Ur.",
                        proScholarNote = "Archaeologist Jonathan Mark Kenoyer cautions that lacking palaces does not mean total egalitarianism: house sizes, private wells, and luxury faience or gold ornaments still show clear wealth stratification managed by civic elites rather than autocratic pharaohs."
                    ),
                    StoryCard(
                        id = "era1_indus_c3",
                        chapterLabel = "III · Precision Trade",
                        heading = "Chert Cubes and Unbroken Mystery",
                        dateStamp = "c. 2200 BCE",
                        narrative = "Merchants from Gujarat to Punjab used identical polished chert cube weights following binary and decimal multiples, proving remarkably coordinated commercial standards. Over 4,000 miniature seals bear crisp Indus script symbols—yet because no bilingual Rosetta Stone has surfaced, the language remains undeciphered.",
                        globalContextNote = "The dockyard city of Lothal in Gujarat featured an engineered tidal basin linked to the Arabian Sea.",
                        proScholarNote = "Epigraphers note two hurdles to deciphering the Indus script: no bilingual text exists, and the average inscription is just four to five signs long—sparking debate over whether it encodes a Dravidian language, an Indo-Aryan tongue, or a non-linguistic guild-emblem system."
                    ),
                    StoryCard(
                        id = "era1_indus_c4",
                        chapterLabel = "IV · Ecological Shift",
                        heading = "Rivers Drying, Towns Adapting",
                        dateStamp = "c. 1900 BCE",
                        narrative = "Modern paleoclimate research shows the Harappan urban network did not vanish overnight from a single invasion. Instead, centuries of weakening monsoon rains and the drying of the Ghaggar-Hakra river system prompted residents to migrate eastward into smaller farming settlements across the Gangetic plains.",
                        globalContextNote = "Craft traditions—such as bead-drilling, cotton cultivation, and agricultural water harvesting—persisted across South Asia for millennia.",
                        proScholarNote = "Speleothem oxygen-isotope records from Meghalaya and Arabian Sea sediment cores confirm a sharp 4.2-kiloyear aridification event (c. 2200–1900 BCE) that stressed urban grain logistics simultaneously in Harappa, Akkad, and Old Kingdom Egypt.",
                        mythBust = "The Indus Valley cities were wiped out suddenly by invading chariot armies massacring Mohenjo-daro." to "Paleoclimate cores, river-channel mapping, and skeletal forensics show no citywide massacre; instead, a multi-century monsoon weakening and disrupted Gulf trade prompted gradual de-urbanization and eastward migration."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ConceptMatch(
                        id = "era1_indus_q1",
                        prompt = "Match each Indus Valley hallmark with what it reveals to archaeologists:",
                        pairs = listOf(
                            ConceptPair("i1", "1:2:4 fired bricks & covered sewers", "Coordinated civic urban planning"),
                            ConceptPair("i2", "Uniform chert weight cubes", "Standardized regional commerce"),
                            ConceptPair("i3", "Meluhha tablets in Akkad", "Arabian Sea trade with Mesopotamia")
                        ),
                        historianExplanation = "Standardized measurements and municipal drainage reveal deep civic coordination across hundreds of miles."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era1_indus_q2",
                        prompt = "According to modern archaeological and paleoclimate evidence, what best explains the decline of Mature Harappan cities around 1900 BCE?",
                        excerpt = null,
                        options = listOf(
                            "A single sudden invasion that burned Mohenjo-daro and ended South Asian farming",
                            "Internal civil wars between rival Harappan pharaohs competing for royal pyramid tombs",
                            "Multi-century monsoon weakening, drying river courses, and falling Gulf trade prompting gradual shift to smaller eastern towns"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Sediment cores and river-channel mapping demonstrate that climatic aridification and disrupted trade routes drove gradual de-urbanization rather than sudden annihilation.",
                        distractorNudges = mapOf(
                            0 to "Early 20th-century scholars proposed an invasion theory, but modern forensic studies of skeletons and stratigraphy found no evidence of a synchronized violent destruction.",
                            1 to "Remember the distinctive Harappan civic footprint: archaeologists have found no pharaonic royal tombs or rival warlord palaces in the Indus basin."
                        )
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era1_indus_q3",
                        prompt = "Arrange these phases of the Indus Valley civilization:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("id1", "Mature urban grid cities flourish at Mohenjo-daro & Harappa", "c. 2600 BCE"),
                            ChronologyEventItem("id2", "Akkadian records cite ships arriving from Meluhha", "c. 2300 BCE"),
                            ChronologyEventItem("id3", "Shift toward smaller eastern rural settlements", "c. 1900 BCE")
                        ),
                        historianExplanation = "Mature Harappan urbanism thrived for roughly 700 years before environmental shifts reshaped settlement patterns."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Ancient Cities of the Indus Valley Civilization",
                        authorOrInstitution = "Jonathan Mark Kenoyer (University of Wisconsin–Madison)",
                        note = "Field director of Harappa excavations on urban craft and trade."
                    ),
                    HistorianSource(
                        title = "Archaeological Ruins at Moenjodaro & Dholavira",
                        authorOrInstitution = "UNESCO World Heritage Centre",
                        note = "Verified conservation dossiers on water reservoirs and civic layout."
                    )
                )
            ),
            HistoryLesson(
                id = "era1_shang",
                eraId = "era_1",
                orderInEra = 5,
                title = "Oracle Bones & Bronze of the Shang",
                subtitle = "Early Chinese script, piece-mold bronze casting, and Mandate of Heaven",
                region = "East Asia",
                dateLabel = "c. 1600 – 771 BCE",
                readMinutes = 3,
                xpReward = 110,
                hookQuestion = "How did cracks in heated ox bones preserve the earliest surviving Chinese writing?",
                overviewSummary = "Along the Yellow River plain, the Shang dynasty forged magnificent ritual bronze vessels and recorded royal divinations on bone and turtle shell—scripts directly ancestral to modern Chinese characters.",
                storyCards = listOf(
                    StoryCard(
                        id = "era1_shang_c1",
                        chapterLabel = "I · Divination Archives",
                        heading = "Questions Carved in Bone",
                        dateStamp = "c. 1250 BCE",
                        narrative = "At Anyang, Shang diviners heated polished ox shoulder blades and turtle plastrons until stress cracks snapped across their surface. Scribes carved the date, question—about harvests, eclipses, royal health, or border campaigns—and the verified outcome directly onto the bone.",
                        primarySourceQuote = "Crack-making on day guisi: Que divined: 'In the next ten days there will be no disaster.' The king read the cracks and said: 'There will be harm.'",
                        primarySourceAuthor = "Shang Oracle Bone Inscription from Yinxu (c. 1200 BCE, Academia Sinica archive)",
                        globalContextNote = "Over 150,000 oracle bone fragments have been cataloged, containing more than 4,500 distinct characters—many structurally recognizable today.",
                        proScholarNote = "Historian David Keightley emphasized that oracle bones were already a mature, standardized script—meaning earlier perishable writing on bamboo or silk likely predated Anyang by centuries.",
                        plainEnglishTakeaway = "Shang diviners turned royal fortune-telling into a permanent written archive—giving us the earliest direct ancestors of modern Chinese characters."
                    ),
                    StoryCard(
                        id = "era1_shang_c2",
                        chapterLabel = "II · Master Metallurgy",
                        heading = "Piece-Mold Bronze Vessels",
                        dateStamp = "c. 1200 BCE",
                        narrative = "Rather than hammering metal sheets, Shang foundries engineered ceramic piece-molds fitted together with millimeter accuracy. Molten copper-tin-lead alloys poured into these molds produced monumental ritual tripods (ding) covered in intricate geometric reliefs—the largest weighing over 800 kilograms.",
                        globalContextNote = "Lady Fu Hao, a Shang royal consort and military general who commanded 13,000 troops, was buried in an intact tomb holding over 460 bronzes and 750 jades.",
                        proScholarNote = "Excavating Lady Fu Hao's unlooted tomb in 1976 transformed gender historiography of Bronze Age China: oracle bones independently confirm she led campaigns against the Qiang and presided over major ancestral rites."
                    ),
                    StoryCard(
                        id = "era1_shang_c3",
                        chapterLabel = "III · Political Philosophy",
                        heading = "The Zhou and the Mandate of Heaven",
                        dateStamp = "c. 1046 BCE",
                        narrative = "When the neighboring Zhou overthrew the Shang at the Battle of Muye, Zhou thinkers introduced a transformative political concept: Tianming—the Mandate of Heaven. Heaven granted rulership not by eternal birthright, but conditionally upon moral governance and care for the people.",
                        primarySourceQuote = "Heaven sees as my people see; Heaven hears as my people hear.",
                        primarySourceAuthor = "Book of Documents (Shangshu), Zhou political tradition",
                        globalContextNote = "The Mandate of Heaven framed Chinese dynastic legitimacy and historical writing for the next three thousand years.",
                        proScholarNote = "Politically, Tianming solved a major dilemma for the victorious Zhou: it justified toppling the revered Shang dynasty without destabilizing kingship itself, by framing dynastic turnover as cosmic accountability.",
                        mythBust = "The Mandate of Heaven meant Chinese emperors claimed unconditional, unchallengeable divine right like absolute monarchs." to "Tianming was explicitly conditional: floods, famine, or tyranny could be read as proof Heaven had withdrawn its mandate, legitimizing rebellion and a new dynasty."
                    ),
                    StoryCard(
                        id = "era1_shang_c4",
                        chapterLabel = "IV · Cultural Continuity",
                        heading = "Script Uniting Spoken Dialects",
                        dateStamp = "c. 800 BCE",
                        narrative = "Because logographic characters encoded meaning rather than strictly regional pronunciation, people speaking mutually unintelligible dialects across vast river basins could still read the same classical texts, decrees, and histories.",
                        globalContextNote = "Completing Era I unlocks Era II: Classical Worlds & Great Roads (600 BCE – 600 CE).",
                        proScholarNote = "This decoupling of written meaning from local spoken sound later allowed classical Chinese script to serve as an international diplomatic and scholarly medium across Korea, Japan, and Vietnam."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era1_shang_q1",
                        prompt = "What core political principle did the Zhou introduce through the Mandate of Heaven?",
                        excerpt = "\"Heaven sees as my people see; Heaven hears as my people hear.\"",
                        options = listOf(
                            "A ruling house holds eternal divine birthright regardless of famine or popular unrest",
                            "A ruler's legitimacy is conditional on ethical stewardship and can be lost through tyranny",
                            "Royal succession must be settled by village assemblies voting in public"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Tianming tied political authority to ethical stewardship, providing both an explanation for dynastic change and a moral check on rulers.",
                        distractorNudges = mapOf(
                            0 to "Look again at the quote: Heaven's judgment mirrors the welfare and perception of the people, which means an unjust dynasty forfeits Heaven's support.",
                            2 to "The Mandate of Heaven remained a monarchical theory rather than electoral democracy—accountability worked through moral legitimacy and dynastic replacement."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era1_shang_q2",
                        prompt = "Match each Shang or Zhou discovery to its historical meaning:",
                        pairs = listOf(
                            ConceptPair("s1", "Anyang Oracle Bones", "Earliest Chinese historical writing"),
                            ConceptPair("s2", "Tomb of Lady Fu Hao", "Evidence of a royal female general"),
                            ConceptPair("s3", "Piece-mold ceramic casting", "Monumental ritual bronze ding vessels")
                        ),
                        historianExplanation = "Archaeology at Yinxu (Anyang) confirmed that the Shang dynasty—once thought semi-legendary—was a literate Bronze Age state."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era1_shang_q3",
                        prompt = "Place these Early East Asian milestones in chronological order:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("sh1", "Shang royal capital flourishes at Yinxu (Anyang)", "c. 1250 BCE"),
                            ChronologyEventItem("sh2", "Lady Fu Hao leads campaigns and is interred with 460 bronzes", "c. 1200 BCE"),
                            ChronologyEventItem("sh3", "Zhou victory introduces the Mandate of Heaven", "c. 1046 BCE")
                        ),
                        historianExplanation = "Late Shang literacy and metallurgy peaked around 1250–1200 BCE, preceding the Zhou conquest in 1046 BCE."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Sources of Shang History: The Oracle-Bone Inscriptions",
                        authorOrInstitution = "David N. Keightley (UC Berkeley)",
                        note = "Definitive epigraphic study of Yinxu divination archives."
                    ),
                    HistorianSource(
                        title = "Yin Xu Archaeological Site",
                        authorOrInstitution = "UNESCO World Heritage Centre",
                        note = "Documentation of Shang bronze foundries and Lady Fu Hao's tomb."
                    )
                )
            )
        )
    )

    val era2 = HistoricalEra(
        id = "era_2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Classical Worlds & Great Roads",
        subtitle = "Civic assemblies, ethical edicts, and transcontinental silk routes",
        dateRange = "600 BCE – 600 CE",
        bannerResId = R.drawable.img_era_classical_1796654487363,
        artifactName = "Lion Capital Pillar Edict",
        artifactOrigin = "Sarnath, Maurya Empire · c. 250 BCE",
        artifactDescription = "Polished sandstone columns erected across South Asia broadcast ethical tolerance, wildlife protection, and public welfare in local scripts.",
        lessons = listOf(
            HistoryLesson(
                id = "era2_athens",
                eraId = "era_2",
                orderInEra = 1,
                title = "The Polis & Civic Debate in Athens",
                subtitle = "Direct democracy, limits of citizenship, and historical inquiry",
                region = "Mediterranean",
                dateLabel = "c. 508 – 323 BCE",
                readMinutes = 3,
                xpReward = 110,
                hookQuestion = "How did a hillside assembly of 6,000 citizens invent both public voting and critical history?",
                overviewSummary = "Across rugged Greek coastlines, independent city-states (poleis) experimented with monarchy, oligarchy, and—in Athens—direct citizen self-government, while thinkers pioneered evidence-based historical writing.",
                storyCards = listOf(
                    StoryCard(
                        id = "era2_athens_c1",
                        chapterLabel = "I · The Pnyx Assembly",
                        heading = "Demokratia: Power of the Demos",
                        dateStamp = "508 BCE",
                        narrative = "Following Cleisthenes' reforms, Athenian democracy placed lawmaking directly in the hands of the Assembly (Ekklesia), where any male citizen could speak and vote by raised hand. Most public officials and large juries were chosen by random lottery (sortition) using a bronze machine called a kleroterion to deter bribery.",
                        globalContextNote = "Historians emphasize an essential paradox: Athenian democracy was radical for free male citizens, yet excluded women, resident foreigners (metics), and enslaved laborers.",
                        proScholarNote = "Political theorist Josiah Ober notes that Cleisthenes deliberately reorganized Attica's ten civic tribes by mixing coastal, inland, and urban neighborhoods—forcing rival clans to cooperate inside the Council of 500.",
                        mythBust = "Athenian democracy worked like modern representative voting where citizens elected politicians to run the city." to "Athenians actually viewed elections as aristocratic because the rich won popularity contests—so they chose most officials and 501-person juries by random lottery (sortition) and voted directly on laws."
                    ),
                    StoryCard(
                        id = "era2_athens_c2",
                        chapterLabel = "II · Writing History",
                        heading = "Herodotus & Thucydides",
                        dateStamp = "c. 430 BCE",
                        narrative = "Before the 5th century BCE, past deeds were largely narrated as mythic legends or royal chronicles. Herodotus traveled widely across Egypt, Persia, and Greece interviewing eyewitnesses to record 'histories' (inquiries), while Thucydides analyzed the Peloponnesian War through human politics and verifiable speeches rather than divine intervention.",
                        primarySourceQuote = "I have written my work, not as an essay which is to win the applause of the moment, but as a possession for all time.",
                        primarySourceAuthor = "Thucydides, History of the Peloponnesian War, Book I (c. 411 BCE)",
                        globalContextNote = "Around this exact century—often called the Axial Age—Confucius taught in China, the Buddha in India, and Socrates in Athens.",
                        proScholarNote = "Modern classicists rehabilitate Herodotus alongside Thucydides: while Thucydides pioneered austere political-military analysis, Herodotus pioneered comparative cultural anthropology and recorded dissenting versions of events so readers could weigh evidence themselves."
                    ),
                    StoryCard(
                        id = "era2_athens_c3",
                        chapterLabel = "III · Hellenistic Crossroads",
                        heading = "Alexandria's Library of the Known World",
                        dateStamp = "c. 280 BCE",
                        narrative = "After Alexander of Macedon's campaigns linked Greece, Egypt, Persia, and northwestern India, cities like Alexandria became multilingual centers of science. There, chief librarian Eratosthenes measured Earth's circumference within roughly two percent accuracy using shadows cast at noon in two Egyptian cities.",
                        globalContextNote = "Hellenistic art blended Greek sculpture with Indian Buddhist iconography in Gandhara (modern Pakistan and Afghanistan).",
                        proScholarNote = "Alexandria's Mouseion functioned as a state-funded research institute where Ptolemaic rulers seized scrolls from docked ships to copy them—catalyzing Euclid's geometry, Archimedes' mechanics, and Hipparchus's star catalogs."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era2_athens_q1",
                        prompt = "How did classical Athens prevent wealthy factions from monopolizing routine public offices and law courts?",
                        excerpt = null,
                        options = listOf(
                            "Requiring every magistrate to pass a state philosophy examination administered by the Academy",
                            "Selecting most magistrates and large citizen juries by random lottery (sortition) via the kleroterion",
                            "Limiting all public offices to rotating military generals elected for ten-year terms"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Athenians regarded lottery selection (sortition) as the purest safeguard against bribery and faction, reserving elections primarily for specialized military generals (strategoi).",
                        distractorNudges = mapOf(
                            0 to "Civil service examinations were pioneered in Han and Tang China—Athens relied on random civic chance and public scrutiny instead.",
                            2 to "Generals were indeed elected (for one-year terms), but Athens intentionally kept routine courts and councils out of electoral campaigning."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era2_athens_q2",
                        prompt = "Pair each classical figure with their lasting contribution:",
                        pairs = listOf(
                            ConceptPair("a1", "Cleisthenes", "Democratic reforms in Athens"),
                            ConceptPair("a2", "Thucydides", "Evidence-based political history"),
                            ConceptPair("a3", "Eratosthenes", "Calculated Earth's circumference")
                        ),
                        historianExplanation = "Civic reform, critical historiography, and mathematical geography all blossomed between 508 and 200 BCE."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era2_athens_q3",
                        prompt = "Order these Mediterranean milestones chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("at1", "Cleisthenes establishes Athenian democratic institutions", "508 BCE"),
                            ChronologyEventItem("at2", "Thucydides chronicles the Peloponnesian War", "c. 411 BCE"),
                            ChronologyEventItem("at3", "Eratosthenes leads the Library of Alexandria", "c. 240 BCE")
                        ),
                        historianExplanation = "Classical Athenian democracy preceded the Hellenistic scientific era centered in Alexandria by more than two centuries."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Democracy and the Rhetoric of Reason",
                        authorOrInstitution = "Josiah Ober (Stanford University)",
                        note = "Institutional analysis of Athenian sortition and civic knowledge."
                    ),
                    HistorianSource(
                        title = "History of the Peloponnesian War",
                        authorOrInstitution = "Thucydides · Public Domain Translation",
                        note = "Primary classical historiographical treatise."
                    )
                )
            ),
            HistoryLesson(
                id = "era2_maurya",
                eraId = "era_2",
                orderInEra = 2,
                title = "Ashoka's Pillars & the Maurya Realm",
                subtitle = "From Kalinga's remorse to rock-carved edicts of Dhamma",
                region = "South Asia",
                dateLabel = "c. 322 – 185 BCE",
                readMinutes = 3,
                xpReward = 110,
                hookQuestion = "Why did one of antiquity's most powerful emperors carve a public apology for war into stone?",
                overviewSummary = "Founded by Chandragupta Maurya and expanded across nearly the entire Indian subcontinent, the Maurya Empire witnessed a startling philosophical turn under Emperor Ashoka after the bloody conquest of Kalinga.",
                storyCards = listOf(
                    StoryCard(
                        id = "era2_maurya_c1",
                        chapterLabel = "I · Subcontinental State",
                        heading = "Pataliputra and the Arthashastra",
                        dateStamp = "c. 322 BCE",
                        narrative = "From his timber-walled capital of Pataliputra on the Ganges, Chandragupta Maurya unified northern India through paved royal highways, standardized silver punch-marked coins, and a dense administrative treatise known as the Arthashastra detailing taxation, forestry, and diplomacy.",
                        primarySourceQuote = "The greatest city in India is Palimbothra, surrounded by a wooden wall pierced with loopholes for arrows and crowned with 570 towers.",
                        primarySourceAuthor = "Megasthenes, Indica (c. 300 BCE, preserved by Arrian & Strabo)",
                        globalContextNote = "The Greek ambassador Megasthenes visited Pataliputra around 300 BCE and marveled at its municipal boards managing sanitation, roads, and foreign travelers.",
                        proScholarNote = "Historian Romila Thapar models the Mauryan state not as a uniform modern bureaucracy, but as three concentric tiers: a tightly taxed metropolitan core (Magadha), strategic regional capitals (Taxila, Ujjain, Tosali), and semi-autonomous frontier forest zones."
                    ),
                    StoryCard(
                        id = "era2_maurya_c2",
                        chapterLabel = "II · Turning Point",
                        heading = "Remorse After Kalinga",
                        dateStamp = "c. 261 BCE",
                        narrative = "Chandragupta's grandson Ashoka waged a devastating war to annex coastal Kalinga (modern Odisha). Horrified by the tens of thousands killed and displaced, Ashoka embraced Buddhist ethics—Dhamma—and renounced aggressive military conquest in inscriptions placed along trade routes.",
                        primarySourceQuote = "Beloved-of-the-Gods, King Piyadasi, feels profound sorrow and regret for the slaughter, death, and deportation that occurred in conquering Kalinga.",
                        primarySourceAuthor = "Major Rock Edict XIII of Emperor Ashoka (c. 256 BCE)",
                        globalContextNote = "Ashoka's edicts were carved in Prakrit (Brahmi and Kharoshthi scripts) as well as Greek and Aramaic in Kandahar so diverse travelers could read them.",
                        proScholarNote = "Note Ashoka's political pragmatism: while mourning the Kalinga carnage, he never disbanded the Mauryan army, kept Kalinga annexed, and warned forest tribes in the very same edict that his forbearance had limits.",
                        mythBust = "After converting to Buddhism, Ashoka disbanded his army and imposed Buddhism as a mandatory state religion." to "Ashoka's Dhamma was an inclusive civic ethic—not forced conversion—that protected Brahmins, Jains, Buddhists, and Ajivikas alike while maintaining firm imperial security."
                    ),
                    StoryCard(
                        id = "era2_maurya_c3",
                        chapterLabel = "III · Pluralism in Stone",
                        heading = "Hospitals, Shade Trees & Religious Respect",
                        dateStamp = "c. 250 BCE",
                        narrative = "Ashoka's edicts record building shade groves, rest houses, wells, and medical clinics for both humans and animals along major roads. Crucially, Rock Edict XII urged mutual respect across all philosophical communities—Buddhists, Brahmins, Jains, and Ajivikas alike.",
                        primarySourceQuote = "Whoever praises his own sect while disparaging another's out of devotion to his own actually harms his own sect most grievously. Concord alone is commendable.",
                        primarySourceAuthor = "Major Rock Edict XII of Emperor Ashoka (c. 256 BCE)",
                        globalContextNote = "Ashoka dispatched cultural envoys to Sri Lanka, Central Asia, Egypt, and Greece, helping Buddhism spread across Asia.",
                        proScholarNote = "Because Ashoka signed his inscriptions simply as 'Devanampiya Piyadasi' ('Beloved of the Gods'), modern historians did not realize he was the legendary Buddhist emperor Ashoka until the Maski inscription linking both names was unearthed in 1915."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era2_maurya_q1",
                        prompt = "What core civic ethic does Ashoka's Major Rock Edict XII establish for a diverse empire?",
                        excerpt = "\"Whoever praises his own sect while disparaging another's... harms his own sect most grievously.\"",
                        options = listOf(
                            "Establishing Buddhism as the sole legally recognized faith across Mauryan provinces",
                            "Separating rival philosophical sects into strictly isolated provinces",
                            "Active religious pluralism, restraint in speech, and mutual respect among all communities"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Ashoka defined Dhamma as an inclusive civic ethic—compassion, restraint in speech, and concord among Buddhists, Brahmins, Jains, and Ajivikas alike.",
                        distractorNudges = mapOf(
                            0 to "Look closely at the edict's warning: Ashoka explicitly cautions against attacking other traditions out of devotion to one's own.",
                            1 to "Ashoka encouraged 'concord' and listening to one another's teachings rather than segregating communities."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era2_maurya_q2",
                        prompt = "Match each Maurya detail to its historical significance:",
                        pairs = listOf(
                            ConceptPair("m1", "Kalinga War (c. 261 BCE)", "Sparked Ashoka's turn toward nonviolence"),
                            ConceptPair("m2", "Brahmi, Greek & Aramaic edicts", "Public outreach across multilingual provinces"),
                            ConceptPair("m3", "Pataliputra", "Maurya imperial capital on the Ganges")
                        ),
                        historianExplanation = "Deciphering Ashoka's Brahmi script in 1837 by James Prinsep restored one of world history's defining ethical voices."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era2_maurya_q3",
                        prompt = "Order these Maurya Empire events from earliest to latest:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ma1", "Chandragupta Maurya founds the empire at Pataliputra", "c. 322 BCE"),
                            ChronologyEventItem("ma2", "Ashoka conquers Kalinga and expresses public remorse", "c. 261 BCE"),
                            ChronologyEventItem("ma3", "Stone pillars inscribed with Dhamma edicts erected", "c. 250 BCE")
                        ),
                        historianExplanation = "Ashoka's ethical pillar inscriptions were carved after his Kalinga transformation, shaping Indian symbols to this day."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Asoka and the Decline of the Mauryas",
                        authorOrInstitution = "Romila Thapar (Jawaharlal Nehru University)",
                        note = "Landmark historical analysis of Maurya administration and Dhamma."
                    ),
                    HistorianSource(
                        title = "The Edicts of King Asoka",
                        authorOrInstitution = "Ven. S. Dhammika · Open Historical Translation",
                        note = "Complete epigraphic translations of Major Rock and Pillar Edicts."
                    )
                )
            ),
            HistoryLesson(
                id = "era2_han",
                eraId = "era_2",
                orderInEra = 3,
                title = "Han Dynasty & the Silk Roads",
                subtitle = "Paper, civil exams, and caravans linking Chang'an to Rome",
                region = "East & Central Asia",
                dateLabel = "202 BCE – 220 CE",
                readMinutes = 3,
                xpReward = 110,
                hookQuestion = "How did an envoy captured for ten years accidentally open Eurasia's greatest trade network?",
                overviewSummary = "Across four centuries, the Han dynasty refined civil governance, invented true papermaking, and—through diplomatic missions into Central Asia—linked East Asia, India, Persia, and the Mediterranean via the Silk Roads.",
                storyCards = listOf(
                    StoryCard(
                        id = "era2_han_c1",
                        chapterLabel = "I · The Envoy's Odyssey",
                        heading = "Zhang Qian Ventures West",
                        dateStamp = "138 BCE",
                        narrative = "Emperor Wu of Han sent imperial envoy Zhang Qian westward to seek allies against nomadic Xiongnu confederations. Captured and detained for a decade, Zhang Qian escaped, crossed the Pamir Mountains into Fergana and Bactria, and returned to Chang'an with intelligence on Central Asian cities, swift horses, alfalfa, and grapes.",
                        globalContextNote = "The 'Silk Road' was never a single paved highway—it was a web of oasis caravan trails and maritime Indian Ocean ports where goods changed hands dozens of times.",
                        proScholarNote = "Historian Valerie Hansen notes that the modern label 'Silk Road' was only coined in 1877 by German geographer Ferdinand von Richthofen—and excavated oasis contracts show Sogdian merchants traded far more paper, spices, raisins, and horses than raw silk.",
                        mythBust = "The Silk Road was a single paved highway where Chinese merchants walked straight from Chang'an to Rome." to "It was a decentralized relay web of desert oases and Indian Ocean sea lanes—almost no single merchant traveled end-to-end; instead Sogdian, Kushan, Indian, Persian, and Arab traders passed goods across overlapping hubs."
                    ),
                    StoryCard(
                        id = "era2_han_c2",
                        chapterLabel = "II · Paper & Records",
                        heading = "Cai Lun and the Craft of Paper",
                        dateStamp = "105 CE",
                        narrative = "Early Chinese books were written on heavy bamboo slips or costly silk cloth. During the Eastern Han, court official Cai Lun codified an efficient papermaking formula blending mulberry bark, hemp waste, old rags, and fishnets—creating a lightweight, affordable medium that eventually revolutionized global literacy.",
                        primarySourceQuote = "I have examined the deeds and events of the past and investigated the principles behind their success and failure, to trace the links between Heaven and humanity.",
                        primarySourceAuthor = "Sima Qian, Shiji (Records of the Grand Historian, c. 94 BCE)",
                        globalContextNote = "Han scholar Sima Qian simultaneously authored the Shiji (Records of the Grand Historian), setting the gold standard for East Asian historiography.",
                        proScholarNote = "Archaeology at Fangmatan in Gansu unearthed coarse hemp-fiber paper maps from c. 179 BCE—showing Cai Lun's 105 CE triumph was standardizing and scaling an existing craft into smooth, ink-ready writing sheets."
                    ),
                    StoryCard(
                        id = "era2_han_c3",
                        chapterLabel = "III · Science & State",
                        heading = "Seismoscopes and Merit Recruitment",
                        dateStamp = "132 CE",
                        narrative = "Han governance established an Imperial Academy teaching classical ethics to train administrators beyond aristocratic families. In 132 CE, polymath Zhang Heng unveiled a bronze urn fitted with eight dragons and frogs—the world's earliest known seismoscope, capable of detecting distant earthquakes.",
                        globalContextNote = "Han silk reached Roman markets via Parthian and Kushan intermediaries, while Roman blown glass has been unearthed in Chinese and Korean tombs.",
                        proScholarNote = "Han statecraft quietly fused two rival philosophies: public Confucian ethics for moral legitimacy alongside Legalist taxation, census registers, and salt-and-iron monopolies to fund frontier defense."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "era2_han_q1",
                        prompt = "Arrange these Han Dynasty milestones in historical order:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("h1", "Zhang Qian departs Chang'an toward Central Asia", "138 BCE"),
                            ChronologyEventItem("h2", "Cai Lun presents refined papermaking to the Han court", "105 CE"),
                            ChronologyEventItem("h3", "Zhang Heng builds the first bronze seismoscope", "132 CE")
                        ),
                        historianExplanation = "Western Han diplomacy opened Eurasian links in the 2nd century BCE; Eastern Han science produced standardized paper and seismometry in the 2nd century CE."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era2_han_q2",
                        prompt = "Connect each Han innovator with their achievement:",
                        pairs = listOf(
                            ConceptPair("hc1", "Zhang Qian", "Mapped Central Asian oasis kingdoms"),
                            ConceptPair("hc2", "Cai Lun", "Standardized plant-fiber papermaking"),
                            ConceptPair("hc3", "Sima Qian", "Authored Records of the Grand Historian")
                        ),
                        historianExplanation = "Diplomacy, affordable paper, and rigorous historical record-keeping made Han culture deeply influential across Asia."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era2_han_q3",
                        prompt = "Why do historians describe the Silk Roads as a decentralized relay network rather than a single direct highway?",
                        excerpt = null,
                        options = listOf(
                            "Han and Roman customs officers operated joint passport checkpoints along one paved corridor",
                            "Goods, technologies, and religions passed across overlapping oasis trails and Indian Ocean sea lanes via regional intermediaries",
                            "Silk was traded strictly through annual diplomatic gift exchanges between emperors"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Very few individuals traveled the entire length; Sogdian, Kushan, Indian, Persian, and Arab merchants relayed spices, glass, silk, paper, and philosophies across overlapping routes.",
                        distractorNudges = mapOf(
                            0 to "Han China and Imperial Rome never shared a border or joint customs stations—Parthian and Kushan empires sat squarely between them.",
                            2 to "Diplomatic embassies mattered, yet excavated oasis contracts from Dunhuang and Turfan reveal bustling private commercial markets."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Silk Road: A New History",
                        authorOrInstitution = "Valerie Hansen (Yale University)",
                        note = "Evidence-based study drawing on excavated oasis documents from Dunhuang and Turfan."
                    ),
                    HistorianSource(
                        title = "Han Dynasty (206 B.C.–220 A.D.)",
                        authorOrInstitution = "Metropolitan Museum of Art · Heilbrunn Timeline",
                        note = "Curated essays on Han craft, statecraft, and Eurasian trade."
                    )
                )
            ),
            HistoryLesson(
                id = "era2_rome",
                eraId = "era_2",
                orderInEra = 4,
                title = "Rome: Republic, Law & Concrete",
                subtitle = "Civic balances, Mediterranean infrastructure, and late antique transition",
                region = "Mediterranean & Europe",
                dateLabel = "509 BCE – 476 CE",
                readMinutes = 3,
                xpReward = 110,
                hookQuestion = "How did Roman volcanic concrete outlast modern steel-reinforced piers by two thousand years?",
                overviewSummary = "Growing from a small hilltop town along the Tiber River into a tri-continental Mediterranean empire, Rome forged enduring traditions in civil law, urban engineering, and multicultural citizenship.",
                storyCards = listOf(
                    StoryCard(
                        id = "era2_rome_c1",
                        chapterLabel = "I · Mixed Constitution",
                        heading = "Twelve Tables and Checks on Power",
                        dateStamp = "450 BCE",
                        narrative = "After expelling their kings in 509 BCE, Romans crafted a Republic balancing aristocratic senators, elected consuls serving one-year terms, and Tribunes of the Plebs empowered to veto unfair acts. Publishing the Twelve Tables in the Forum ensured ordinary citizens knew their legal rights.",
                        primarySourceQuote = "Whatever the people last ordain shall be held as binding law.",
                        primarySourceAuthor = "Law of the Twelve Tables, Table XII (450 BCE, Roman Forum)",
                        globalContextNote = "Citizenship in Rome proved unusually elastic compared to Greek city-states; eventually in 212 CE, the Constitutio Antoniniana extended citizenship to nearly all free inhabitants across the empire.",
                        proScholarNote = "Greek observer Polybius marveled at Rome's 'mixed constitution,' yet historian Mary Beard notes that Republic voting assemblies were heavily weighted toward wealthier property classes—setting up the populist tensions that later tore the Republic apart."
                    ),
                    StoryCard(
                        id = "era2_rome_c2",
                        chapterLabel = "II · Engineering Empire",
                        heading = "Aqueducts, Roads & Self-Healing Concrete",
                        dateStamp = "c. 125 CE",
                        narrative = "Roman engineers blended lime with volcanic ash (pozzolana) to pour concrete that cured even underwater and actually strengthened over centuries—enabling the Pantheon's unreinforced dome and harbor piers still intact today. Over 80,000 kilometers of paved highways and gravity-fed aqueducts bound North Africa, Europe, and West Asia together.",
                        primarySourceQuote = "Compare, if you will, the idle Pyramids or the useless though famous works of the Greeks with so many indispensable structures carrying so many waters!",
                        primarySourceAuthor = "Sextus Julius Frontinus, Water Commissioner of Rome, De Aquaeductu (97 CE)",
                        globalContextNote = "Roman emperors hailed not just from Italy, but from Spain (Trajan, Hadrian), North Africa (Septimius Severus), and Syria.",
                        proScholarNote = "Materials scientists at MIT (2023) discovered that hot-mixing quicklime left tiny calcium-rich 'lime clasts' inside Roman concrete: when rain seeps into a crack, the clasts dissolve and recrystallize, literally self-healing the stone."
                    ),
                    StoryCard(
                        id = "era2_rome_c3",
                        chapterLabel = "III · Transformation, Not Total Vanishing",
                        heading = "East Endures as Byzantium",
                        dateStamp = "330 – 476 CE",
                        narrative = "When the Western Roman imperial office dissolved in 476 CE amid fiscal strain, civil wars, and Gothic and Vandal migrations, the Roman state did not end. Its eastern half—centered at Constantinople—thrived for another thousand years as the Byzantine Empire, preserving Roman law in Justinian's Corpus Juris Civilis.",
                        globalContextNote = "Completing Era II unlocks Era III: Crossroads of Knowledge (600 CE – 1450 CE).",
                        proScholarNote = "Historians of 'Late Antiquity' (following Peter Brown) treat 476 CE as a regional political restructuring in the West rather than a sudden collapse of civilization—Constantinople's citizens continued calling themselves 'Romans' (Rhomaioi) until 1453.",
                        mythBust = "The Roman Empire completely fell and vanished forever in 476 CE." to "Only the Western imperial office ended in 476 CE; the wealthier Eastern Roman Empire (Byzantium) ruled from Constantinople for another 977 years and codified the Roman civil law used across modern legal systems."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era2_rome_q1",
                        prompt = "What civic philosophy does Roman Water Commissioner Frontinus express when comparing Rome's aqueducts to Greek and Egyptian monuments?",
                        excerpt = "\"Compare... the idle Pyramids... with so many indispensable structures carrying so many waters!\"",
                        options = listOf(
                            "A preference for utilitarian public infrastructure serving daily urban life over purely monumental display",
                            "A claim that Roman architects lacked the geometry needed to construct stone pyramids",
                            "A criticism that Rome spent too much of its imperial treasury maintaining city water channels"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Romans prized utilitarian public works—aqueducts, sewers, paved roads, and harbors—as tangible proof of civic governance.",
                        distractorNudges = mapOf(
                            1 to "Frontinus isn't apologizing for Roman engineering—he is boasting that Rome's gravity-fed aqueducts were far more impressive because they served living citizens.",
                            2 to "As Rome's Water Commissioner (curator aquarum), Frontinus is defending aqueduct investment as 'indispensable,' not wasteful."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era2_rome_q2",
                        prompt = "Match each Roman institution or innovation with its role:",
                        pairs = listOf(
                            ConceptPair("r1", "Twelve Tables (450 BCE)", "Publicly codified early Roman law"),
                            ConceptPair("r2", "Pozzolana volcanic concrete", "Durable domes and maritime harbors"),
                            ConceptPair("r3", "Constantinople (Byzantium)", "Continued Roman state & law until 1453")
                        ),
                        historianExplanation = "Roman civil law and Byzantine continuity shaped legal systems across Europe, the Mediterranean, and beyond."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era2_rome_q3",
                        prompt = "Order these pivotal Roman milestones chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ro1", "Twelve Tables inscribed in the Roman Forum", "450 BCE"),
                            ChronologyEventItem("ro2", "Pantheon dome completed under Emperor Hadrian", "c. 125 CE"),
                            ChronologyEventItem("ro3", "Constantine inaugurates Constantinople as eastern capital", "330 CE")
                        ),
                        historianExplanation = "Roman governance evolved over nearly a millennium from early Republic to imperial Mediterranean superpower to Byzantine East."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "SPQR: A History of Ancient Rome",
                        authorOrInstitution = "Mary Beard (University of Cambridge)",
                        note = "Acclaimed modern synthesis on Roman citizenship, law, and daily life."
                    ),
                    HistorianSource(
                        title = "De Aquaeductu Urbis Romae",
                        authorOrInstitution = "Frontinus · Public Domain Historical Text",
                        note = "Primary engineering treatise on Rome's nine imperial aqueducts."
                    )
                )
            ),
            HistoryLesson(
                id = "era2_maya",
                eraId = "era_2",
                orderInEra = 5,
                title = "Maya Sky-Watchers & Zero",
                subtitle = "Rainforest hydrology, Venus calendars, and the shell-glyph zero",
                region = "Mesoamerica",
                dateLabel = "c. 250 BCE – 900 CE",
                readMinutes = 3,
                xpReward = 120,
                hookQuestion = "How did Maya mathematicians calculate Venus's orbit to within a single day in 500 years—without iron tools or glass lenses?",
                overviewSummary = "While Rome expanded across the Mediterranean and Han caravans crossed Central Asia, Maya city-states like Tikal, Palenque, and Calakmul engineered limestone water reservoirs in the tropical rainforest, invented a positional symbol for zero independently of Eurasia, and carved one of the world's richest phonetic-logographic scripts.",
                storyCards = listOf(
                    StoryCard(
                        id = "era2_maya_c1",
                        chapterLabel = "I · Rainforest Cities",
                        heading = "Limestone Pyramids & Engineered Reservoirs",
                        dateStamp = "c. 250 – 750 CE",
                        narrative = "Far from being isolated jungle temples, Classic Maya capitals like Tikal and Caracol were sprawling garden-cities of 60,000 to 100,000 people connected by raised white-limestone highways (sacbeob). Because the porous Yucatan bedrock lacked surface rivers, Maya engineers paved entire plazas at gentle slopes to funnel monsoon rainwater into sand-and-zeolite filtered reservoirs that sustained cities through six-month dry seasons.",
                        globalContextNote = "Modern airborne LiDAR scans beneath the Guatemalan canopy have revealed tens of thousands of terraced farms, canals, and defensive walls—doubling estimates of Maya urban scale.",
                        proScholarNote = "Archaeobotanical sampling at Tikal's Corriental reservoir revealed imported crystalline quartz sand and zeolite volcanic minerals—the earliest known municipal water-filtration system in the Western Hemisphere."
                    ),
                    StoryCard(
                        id = "era2_maya_c2",
                        chapterLabel = "II · Shell-Glyph Zero",
                        heading = "Base-20 Astronomy & Living Scripts",
                        dateStamp = "c. 36 BCE – 800 CE",
                        narrative = "Centuries before zero reached Europe, Mesoamerican scribes represented zero with an elegant stylized shell glyph inside a base-20 positional system. Using crossed sighting sticks from stepped observatories, Maya astronomers tracked solar eclipses, lunar months, and the 584-day cycle of Venus with astonishing precision—recording royal histories and celestial tables in bark-paper screenfold codices.",
                        primarySourceQuote = "On the day 9.9.2.4.8, K'inich Janaab Pakal ascended to the lordship of Lakamha' (Palenque), keeper of the sacred lineage and calendar.",
                        primarySourceAuthor = "Deciphered hieroglyphic inscription from the Temple of the Inscriptions, Palenque (7th century CE)",
                        globalContextNote = "Only four pre-colonial Maya bark-paper codices survived Spanish colonial burnings, making carved stone stelae and ceramic vessels priceless archives.",
                        proScholarNote = "Epigrapher Yuri Knorozov cracked the Maya script in the 1950s by proving it was logosyllabic—combining whole-word signs with phonetic syllable glyphs—unlocking over 85% of surviving Classic inscriptions today."
                    ),
                    StoryCard(
                        id = "era2_maya_c3",
                        chapterLabel = "III · Not a Disappearance",
                        heading = "Drought, Political Shift & Living Heritage",
                        dateStamp = "c. 800 – 950 CE",
                        narrative = "Popular myths claim the Maya 'mysteriously vanished'—historians know better. Between 800 and 950 CE, severe multi-decade droughts collided with escalating warfare among rival southern lowland kingdoms, collapsing faith in divine kings (Ajaw) who promised rain. People migrated north toward coastal trade hubs like Chichen Itza and Mayapan, and over six million Maya people still speak Maya languages across Mexico and Central America today.",
                        globalContextNote = "When Tikal's southern kings fell around 850 CE, Abbasid Baghdad's House of Wisdom was flourishing across the Atlantic.",
                        proScholarNote = "Stalagmite records from Yok Balum cave in Belize align closely with the final dated royal stelae in southern lowland capitals—confirming prolonged mega-droughts undermined divine kingship while northern coastal cities thrived.",
                        mythBust = "The Maya civilization mysteriously vanished without a trace around 900 CE." to "Only southern lowland royal dynasties collapsed during severe droughts and wars; northern cities like Chichen Itza and Mayapan flourished for centuries afterward, and over six million Maya people thrive today."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ConceptMatch(
                        id = "era2_maya_q1",
                        prompt = "Pair each Classic Maya achievement with its engineering or intellectual role:",
                        pairs = listOf(
                            ConceptPair("my1", "Shell glyph in base-20 math", "Independent invention of positional zero"),
                            ConceptPair("my2", "Sloped plazas & zeolite reservoirs", "Filtered rainwater storage for dry seasons"),
                            ConceptPair("my3", "Deciphered stone stelae & codices", "Exact Long Count dates & royal histories")
                        ),
                        historianExplanation = "Maya cities combined sophisticated hydrological engineering with some of the most precise pre-modern mathematics and astronomy on Earth."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era2_maya_q2",
                        prompt = "Arrange these Mesoamerican milestones chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("myo1", "Earliest Long Count calendar inscriptions appear with positional zero", "c. 36 BCE"),
                            ChronologyEventItem("myo2", "Palenque & Tikal reach their Classic architectural and scientific height", "c. 650 CE"),
                            ChronologyEventItem("myo3", "Southern lowland monarchies fracture amid severe multi-decade droughts", "c. 850–900 CE")
                        ),
                        historianExplanation = "Classic Maya civilization thrived for over six centuries before climate stress and political rivalry shifted power northward to Yucatan trade cities."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era2_maya_q3",
                        prompt = "Why do modern archaeologists reject the popular claim that the Maya 'mysteriously vanished' around 900 CE?",
                        excerpt = null,
                        options = listOf(
                            "Because northern Yucatan cities were conquered by Andean Inca armies before 900 CE",
                            "Because southern lowland kingships collapsed under multi-decade droughts and warfare while populations shifted north and millions of Maya descendants live today",
                            "Because the Maya were exclusively nomadic foragers who never built permanent stone cities"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Political collapse of specific divine kingships is not the disappearance of a people—Northern Yucatan cities flourished for centuries afterward, and Maya communities remain vibrant today.",
                        distractorNudges = mapOf(
                            0 to "The Inca Empire emerged in South America's Andes five centuries later (c. 1438 CE) and never invaded Mesoamerica.",
                            2 to "LiDAR surveys have revealed dense urban garden-cities of 60,000 to 100,000 inhabitants linked by paved limestone causeways."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Breaking the Maya Code",
                        authorOrInstitution = "Michael D. Coe (Yale University)",
                        note = "Classic history of how epigraphers deciphered Maya hieroglyphs and Long Count dates."
                    ),
                    HistorianSource(
                        title = "Ancient Maya Water Management & LiDAR Surveys",
                        authorOrInstitution = "National Geographic / PACUNAM Archaeological Consortium",
                        note = "Recent remote-sensing discoveries of Maya reservoirs, terraces, and urban highways."
                    )
                )
            )
        )
    )
}

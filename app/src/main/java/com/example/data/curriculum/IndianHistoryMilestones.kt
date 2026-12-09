package com.example.data.curriculum

import com.example.model.TimelineMilestone

object IndianHistoryMilestones {

    /**
     * 36 curated Subcontinental Timeline Milestones spanning c. 30,000 BCE to 2023 CE.
     * Every region string belongs to exactly one track in ChronoRegionTrack.indianTracks.
     */
    val milestones: List<TimelineMilestone> = listOf(
        // Era I — Prehistory, Harappa & Vedic-Shramana Crucible (6 milestones)
        TimelineMilestone(
            id = "ind_tm_bhimbetka",
            yearNumeric = -10000,
            yearLabel = "c. 30,000–8000 BCE",
            eraId = "ind_era1",
            eraTitle = "Prehistory, Harappa & The Vedic–Shramana Crucible",
            region = "Central India & Deccan",
            title = "Bhimbetka Rock-Shelter Art",
            summary = "Over 700 Vindhya sandstone overhangs preserve ochre murals of hunts, dances, and ecological memory across millennia.",
            parallelContext = "Ice Age artists were simultaneously painting Chauvet and Lascaux in Europe.",
            linkedLessonId = "ind_era1_prehistory"
        ),
        TimelineMilestone(
            id = "ind_tm_mehrgarh",
            yearNumeric = -7000,
            yearLabel = "c. 7000 BCE",
            eraId = "ind_era1",
            eraTitle = "Prehistory, Harappa & The Vedic–Shramana Crucible",
            region = "Indus & Northwest",
            title = "Mehrgarh Farming & First Dentistry",
            summary = "Bolan Pass villagers cultivate barley and cotton, herd zebu cattle, build mud-brick granaries, and drill molars with flint micro-drills.",
            parallelContext = "Neolithic settlements were rising in Anatolia (Çatalhöyük) and the Fertile Crescent.",
            linkedLessonId = "ind_era1_prehistory"
        ),
        TimelineMilestone(
            id = "ind_tm_harappa",
            yearNumeric = -2500,
            yearLabel = "c. 2600–1900 BCE",
            eraId = "ind_era1",
            eraTitle = "Prehistory, Harappa & The Vedic–Shramana Crucible",
            region = "Indus & Northwest",
            title = "Mohenjo-daro, Dholavira & Lothal Peak",
            summary = "Harappan cities standardize 1:2:4 bricks, covered street drains, binary chert weights, and maritime trade with Akkadian Mesopotamia.",
            parallelContext = "Egypt was raising the Great Pyramid of Giza while Sumerian city-states traded with Meluhha.",
            linkedLessonId = "ind_era1_harappa"
        ),
        TimelineMilestone(
            id = "ind_tm_rigveda",
            yearNumeric = -1500,
            yearLabel = "c. 1500–1000 BCE",
            eraId = "ind_era1",
            eraTitle = "Prehistory, Harappa & The Vedic–Shramana Crucible",
            region = "Indo-Gangetic Plains",
            title = "Composition of the Rigveda",
            summary = "Oral hymns of the Sapta Sindhu riverlands preserve early Sanskrit poetry, pastoral society, and consultative Sabha-Samiti assemblies.",
            parallelContext = "Shang Dynasty bronze-age kings ruled northern China and New Kingdom pharaohs ruled Egypt.",
            linkedLessonId = "ind_era1_vedic"
        ),
        TimelineMilestone(
            id = "ind_tm_shramana",
            yearNumeric = -528,
            yearLabel = "c. 560–483 BCE",
            eraId = "ind_era1",
            eraTitle = "Prehistory, Harappa & The Vedic–Shramana Crucible",
            region = "Magadha & Ganga Basin",
            title = "Mahavira, The Buddha & Shramana Ethics",
            summary = "Urbanization and punch-marked silver coins accompany radical vernacular ethical teachings of Ahimsa, Anekantavada, and the Middle Path.",
            parallelContext = "Axial Age peers Confucius in China and early Greek philosophers in Ionia questioned inherited custom.",
            linkedLessonId = "ind_era1_shramana"
        ),
        TimelineMilestone(
            id = "ind_tm_hydaspes",
            yearNumeric = -326,
            yearLabel = "326 BCE",
            eraId = "ind_era1",
            eraTitle = "Prehistory, Harappa & The Vedic–Shramana Crucible",
            region = "Punjab & Northwest",
            title = "Porus, Alexander & The Beas Mutiny",
            summary = "After clashing with Porus on the Jhelum, Alexander's monsoon-soaked veterans refuse to face the Nanda elephant corps beyond the Beas.",
            parallelContext = "Warring States kingdoms battled in China while Rome fought the Samnite Wars.",
            linkedLessonId = "ind_era1_magadha"
        ),

        // Era II — Classical Empires, Sangam South & Golden Networks (6 milestones)
        TimelineMilestone(
            id = "ind_tm_maurya_founding",
            yearNumeric = -321,
            yearLabel = "321 BCE",
            eraId = "ind_era2",
            eraTitle = "Classical Empires, Sangam South & Golden Networks",
            region = "Magadha & Ganga Basin",
            title = "Chandragupta Maurya Founds Pataliputra Empire",
            summary = "Overthrowing the Nandas, Chandragupta Maurya and Kautilya forge South Asia's first pan-subcontinental imperial administration.",
            parallelContext = "Seleucus Nicator consolidated Alexander's Asian domains before signing a treaty with Chandragupta.",
            linkedLessonId = "ind_era2_maurya"
        ),
        TimelineMilestone(
            id = "ind_tm_ashoka_kalinga",
            yearNumeric = -261,
            yearLabel = "c. 261–250 BCE",
            eraId = "ind_era2",
            eraTitle = "Classical Empires, Sangam South & Golden Networks",
            region = "Kalinga & Odisha",
            title = "Kalinga War & Ashoka's Stone Edicts",
            summary = "Haunted by Kalinga's carnage, Emperor Ashoka broadcasts his civic ethic of Dhamma on rocks and pillars in Brahmi, Kharoshthi, Greek, and Aramaic.",
            parallelContext = "Rome and Carthage fought the First Punic War while Qin Shi Huang was still decades away from unifying China.",
            linkedLessonId = "ind_era2_maurya"
        ),
        TimelineMilestone(
            id = "ind_tm_sangam_muziris",
            yearNumeric = 50,
            yearLabel = "c. 50–100 CE",
            eraId = "ind_era2",
            eraTitle = "Classical Empires, Sangam South & Golden Networks",
            region = "Tamilakam & Peninsular South",
            title = "Sangam Poetry & Yavana Pepper Fleets at Muziris",
            summary = "Tamilakam's Cheras, Cholas, and Pandyas flourish through secular Sangam literature and roaring monsoon trade draining Roman gold.",
            parallelContext = "Pliny the Elder lamented in 77 CE that Indian pepper and textiles drained 50 million Roman sesterces annually.",
            linkedLessonId = "ind_era2_sangam"
        ),
        TimelineMilestone(
            id = "ind_tm_kanishka",
            yearNumeric = 127,
            yearLabel = "c. 78–150 CE",
            eraId = "ind_era2",
            eraTitle = "Classical Empires, Sangam South & Golden Networks",
            region = "Indus & Northwest",
            title = "Kushana Crossroads & Gandhara–Mathura Art",
            summary = "Emperor Kanishka links India directly to the overland Silk Road, minting cosmopolitan gold dinaras and catalyzing anthropomorphic Buddha art.",
            parallelContext = "Hadrian ruled the Roman Empire and the Eastern Han controlled the Tarim Basin Silk Road.",
            linkedLessonId = "ind_era2_crossroads"
        ),
        TimelineMilestone(
            id = "ind_tm_aryabhata",
            yearNumeric = 499,
            yearLabel = "499 CE",
            eraId = "ind_era2",
            eraTitle = "Classical Empires, Sangam South & Golden Networks",
            region = "Magadha & Ganga Basin",
            title = "Aryabhata Proposes Earth's Rotation & Zero",
            summary = "At 23, Aryabhata completes the Aryabhatiya—calculating pi accurately, explaining eclipses scientifically, and advancing base-10 place value.",
            parallelContext = "Western Rome had fallen in 476 CE while Gupta-Vakataka workshops painted Ajanta and built Nalanda.",
            linkedLessonId = "ind_era2_gupta"
        ),
        TimelineMilestone(
            id = "ind_tm_pulakeshin_xuanzang",
            yearNumeric = 634,
            yearLabel = "618–642 CE",
            eraId = "ind_era2",
            eraTitle = "Classical Empires, Sangam South & Golden Networks",
            region = "Deccan & Karnataka",
            title = "Pulakeshin II Halts Harsha & Pallavas Carve Mamallapuram",
            summary = "Chalukya Pulakeshin II checks Harsha at the Narmada while Xuanzang studies at Nalanda and Pallava sculptors raise Mahabalipuram.",
            parallelContext = "Tang Dynasty China entered its golden age and the early Caliphate emerged in West Asia.",
            linkedLessonId = "ind_era2_postgupta"
        ),

        // Era III — Early Medieval Synthesis, Bhakti & The Sultanate (6 milestones)
        TimelineMilestone(
            id = "ind_tm_ellora_tripartite",
            yearNumeric = 760,
            yearLabel = "c. 760–850 CE",
            eraId = "ind_era3",
            eraTitle = "Early Medieval Synthesis, Bhakti & The Sultanate",
            region = "Western Deccan & Maharashtra",
            title = "Ellora Kailasa Monolith & Tripartite Struggle",
            summary = "Rashtrakuta sculptors excavate the Kailasa temple top-down from solid basalt while Palas, Pratiharas, and Rashtrakutas vie for Kannauj.",
            parallelContext = "Abbasid Baghdad was translating Indian Siddhanta astronomy into Arabic.",
            linkedLessonId = "ind_era3_tripartite"
        ),
        TimelineMilestone(
            id = "ind_tm_uttaramerur",
            yearNumeric = 921,
            yearLabel = "921 CE",
            eraId = "ind_era3",
            eraTitle = "Early Medieval Synthesis, Bhakti & The Sultanate",
            region = "Tamilakam & Peninsular South",
            title = "Uttaramerur Village Lottery Constitution",
            summary = "Chola temple walls record the Kudavolai palm-leaf lottery system for electing audited village irrigation and justice committees.",
            parallelContext = "Europe was deep in manorial feudalism while Tamil villages codified public audit rules in granite.",
            linkedLessonId = "ind_era3_chola"
        ),
        TimelineMilestone(
            id = "ind_tm_chola_srivijaya",
            yearNumeric = 1025,
            yearLabel = "1025 CE",
            eraId = "ind_era3",
            eraTitle = "Early Medieval Synthesis, Bhakti & The Sultanate",
            region = "Indian Ocean & Maritime",
            title = "Rajendra Chola's Blue-Water Expedition to Srivijaya",
            summary = "Chola fleets cross the Bay of Bengal to open Malacca trade lanes for Tamil guilds sailing to Song China.",
            parallelContext = "Song China was inventing movable type and paper money while Tamil temples stood in Quanzhou.",
            linkedLessonId = "ind_era3_chola"
        ),
        TimelineMilestone(
            id = "ind_tm_ahom_founding",
            yearNumeric = 1228,
            yearLabel = "1228 CE",
            eraId = "ind_era3",
            eraTitle = "Early Medieval Synthesis, Bhakti & The Sultanate",
            region = "Assam & Northeast",
            title = "Sukaphaa Founds the 600-Year Ahom Kingdom",
            summary = "Entering the Brahmaputra valley, the Ahoms establish the Paik system and Buranji historical chronicles, defending Assam for six centuries.",
            parallelContext = "Genghis Khan's Mongol Empire had just reshaped northern Eurasia while Iltutmish consolidated Delhi.",
            linkedLessonId = "ind_era3_vijayanagara"
        ),
        TimelineMilestone(
            id = "ind_tm_razia_alauddin",
            yearNumeric = 1303,
            yearLabel = "1236–1316 CE",
            eraId = "ind_era3",
            eraTitle = "Early Medieval Synthesis, Bhakti & The Sultanate",
            region = "Delhi & North India",
            title = "Razia Sultan & Alauddin Khalji's Mongol Shield",
            summary = "Delhi pioneers Iqta administration, witnesses sovereign female rule under Razia, and repels repeated Mongol invasions via price-controlled logistics.",
            parallelContext = "Mongols had sacked Baghdad (1258) and conquered Song China, making Delhi a sanctuary for scholars.",
            linkedLessonId = "ind_era3_sultanate"
        ),
        TimelineMilestone(
            id = "ind_tm_vijayanagara_bhakti",
            yearNumeric = 1336,
            yearLabel = "1336–1529 CE",
            eraId = "ind_era3",
            eraTitle = "Early Medieval Synthesis, Bhakti & The Sultanate",
            region = "Deccan & Karnataka",
            title = "Vijayanagara's Hampi & The Bhakti–Sufi Bloom",
            summary = "Hampi rises into a 500,000-person diamond metropolis while Kabir, Mirabai, Chishti Sufis, and Guru Nanak ignite India's vernacular renaissance.",
            parallelContext = "Ibn Battuta marveled at Delhi just before the Black Death struck Europe and the Mediterranean.",
            linkedLessonId = "ind_era3_vijayanagara"
        ),

        // Era IV — The Mughal World, Marathas & European Arrival (6 milestones)
        TimelineMilestone(
            id = "ind_tm_vasco_calicut",
            yearNumeric = 1498,
            yearLabel = "1498 CE",
            eraId = "ind_era4",
            eraTitle = "The Mughal World, Marathas & European Arrival",
            region = "Indian Ocean & Maritime",
            title = "Vasco da Gama Anchors at Calicut",
            summary = "Portuguese caravels round Africa into the Indian Ocean, introducing armed sea-pass tolls (cartaz) to Malabar spice ports.",
            parallelContext = "Columbus had reached the Caribbean six years earlier, beginning Europe's maritime pivot.",
            linkedLessonId = "ind_era4_companies"
        ),
        TimelineMilestone(
            id = "ind_tm_panipat_shershah",
            yearNumeric = 1526,
            yearLabel = "1526–1545 CE",
            eraId = "ind_era4",
            eraTitle = "The Mughal World, Marathas & European Arrival",
            region = "Delhi & North India",
            title = "First Battle of Panipat & Sher Shah's Rupiya",
            summary = "Babur's field artillery founds the Mughal dynasty, while Sher Shah Suri soon standardizes the silver Rupiya and upgrades the Grand Trunk Road.",
            parallelContext = "Suleiman the Magnificent expanded the Ottoman Empire and the Reformation reshaped Europe.",
            linkedLessonId = "ind_era4_babur_shershah"
        ),
        TimelineMilestone(
            id = "ind_tm_akbar_sulh",
            yearNumeric = 1580,
            yearLabel = "1556–1605 CE",
            eraId = "ind_era4",
            eraTitle = "The Mughal World, Marathas & European Arrival",
            region = "Delhi & North India",
            title = "Akbar's Dahsala Survey & Sulh-i-Kul",
            summary = "Akbar builds a coalition empire via Mansabdari ranks, Todar Mal's 10-year revenue survey, Rajput alliances, and Fatehpur Sikri's interfaith debates.",
            parallelContext = "Queen Elizabeth I chartered the English East India Company in 1600 during Akbar's final years.",
            linkedLessonId = "ind_era4_akbar"
        ),
        TimelineMilestone(
            id = "ind_tm_taj_economy",
            yearNumeric = 1648,
            yearLabel = "1611–1658 CE",
            eraId = "ind_era4",
            eraTitle = "The Mughal World, Marathas & European Arrival",
            region = "Delhi & North India",
            title = "Nur Jahan, Taj Mahal & 25% of World GDP",
            summary = "Mughal India's cottons, silks, and Hundi banks draw global silver bullion while Empress Nur Jahan and Shah Jahan shape imperial culture.",
            parallelContext = "The Peace of Westphalia ended Europe's Thirty Years' War the very year the Taj Mahal stood complete.",
            linkedLessonId = "ind_era4_zenith_crisis"
        ),
        TimelineMilestone(
            id = "ind_tm_shivaji_khalsa",
            yearNumeric = 1674,
            yearLabel = "1674–1699 CE",
            eraId = "ind_era4",
            eraTitle = "The Mughal World, Marathas & European Arrival",
            region = "Western Deccan & Maharashtra",
            title = "Shivaji's Coronation & Birth of the Sikh Khalsa",
            summary = "Chhatrapati Shivaji pioneers hill-fort Swarajya and an indigenous Konkan navy; in 1699 Guru Gobind Singh establishes the egalitarian Khalsa.",
            parallelContext = "In 1671, Ahom commander Lachit Borphukan defeated the Mughal river fleet at Saraighat in Assam.",
            linkedLessonId = "ind_era4_maratha_sikh"
        ),
        TimelineMilestone(
            id = "ind_tm_plassey_buxar",
            yearNumeric = 1757,
            yearLabel = "1757–1765 CE",
            eraId = "ind_era4",
            eraTitle = "The Mughal World, Marathas & European Arrival",
            region = "Bengal, East & Maritime",
            title = "Plassey, Buxar & The Bengal Diwani",
            summary = "Through court conspiracy at Plassey and victory at Buxar, the East India Company seizes Bengal's tax revenues—inverting India's trade surplus into colonial drain.",
            parallelContext = "The Seven Years' War raged globally while Mysore's Hyder Ali and Tipu Sultan prepared rocket-armed resistance.",
            linkedLessonId = "ind_era4_companies"
        ),

        // Era V — Colonial Transformation, 1857 & The Freedom Struggle (6 milestones)
        TimelineMilestone(
            id = "ind_tm_permanent_settlement",
            yearNumeric = 1793,
            yearLabel = "1793–1855 CE",
            eraId = "ind_era5",
            eraTitle = "Colonial Transformation, 1857 & The Freedom Struggle",
            region = "Bengal & Bihar",
            title = "Permanent Settlement, Deindustrialization & Santhal Hul",
            summary = "Rigid British cash-tax regimes and discriminatory textile tariffs impoverish artisans and peasants, triggering tribal uprisings like the 1855 Santhal Hul.",
            parallelContext = "Lancashire steam looms expanded in Britain while Indian handlooms faced punitive export tariffs.",
            linkedLessonId = "ind_era5_company_raj"
        ),
        TimelineMilestone(
            id = "ind_tm_phule_schools",
            yearNumeric = 1848,
            yearLabel = "1828–1856 CE",
            eraId = "ind_era5",
            eraTitle = "Colonial Transformation, 1857 & The Freedom Struggle",
            region = "Western Deccan & Maharashtra",
            title = "Savitribai Phule's Girls' School & Social Reform",
            summary = "Raja Ram Mohan Roy, Vidyasagar, and Jyotirao & Savitribai Phule challenge sati, caste hierarchy, and gender exclusion through schools and print.",
            parallelContext = "1848 also saw the Seneca Falls women's rights convention in New York and democratic revolutions across Europe.",
            linkedLessonId = "ind_era5_reform_inc"
        ),
        TimelineMilestone(
            id = "ind_tm_1857_uprising",
            yearNumeric = 1857,
            yearLabel = "1857–1858 CE",
            eraId = "ind_era5",
            eraTitle = "Colonial Transformation, 1857 & The Freedom Struggle",
            region = "Indo-Gangetic Plains",
            title = "The Great Uprising of 1857 & Crown Rule",
            summary = "Sepoys, peasants, Rani Lakshmibai, and Begum Hazrat Mahal shake British power across northern India, ending East India Company rule in 1858.",
            parallelContext = "The U.S. was hurtling toward Civil War while China endured the Taiping Rebellion.",
            linkedLessonId = "ind_era5_1857"
        ),
        TimelineMilestone(
            id = "ind_tm_swadeshi_1905",
            yearNumeric = 1905,
            yearLabel = "1885–1905 CE",
            eraId = "ind_era5",
            eraTitle = "Colonial Transformation, 1857 & The Freedom Struggle",
            region = "Bengal & Bihar",
            title = "INC Founding & The 1905 Swadeshi Boycott",
            summary = "Dadabhai Naoroji's Drain Theory and Curzon's Bengal Partition ignite India's first mass boycott of foreign goods and wave of national schools.",
            parallelContext = "Japan's 1905 victory over Russia inspired anti-colonial movements across Asia.",
            linkedLessonId = "ind_era5_reform_inc"
        ),
        TimelineMilestone(
            id = "ind_tm_dandi_1930",
            yearNumeric = 1930,
            yearLabel = "1930–1932 CE",
            eraId = "ind_era5",
            eraTitle = "Colonial Transformation, 1857 & The Freedom Struggle",
            region = "Pan-Indian / New Delhi",
            title = "The Dandi Salt March & Poona Pact",
            summary = "Gandhi's 241-mile march to the sea mobilizes millions in Civil Disobedience while Dr. Ambedkar forces caste justice onto the national center stage.",
            parallelContext = "The Great Depression rocked the global economy as non-violent mass resistance drew worldwide headlines.",
            linkedLessonId = "ind_era5_gandhi"
        ),
        TimelineMilestone(
            id = "ind_tm_quit_india_ina",
            yearNumeric = 1942,
            yearLabel = "1942–1946 CE",
            eraId = "ind_era5",
            eraTitle = "Colonial Transformation, 1857 & The Freedom Struggle",
            region = "Bengal, East & Maritime",
            title = "Quit India, Netaji's INA & RIN Mutiny",
            summary = "Underground 1942 resistance, Subhas Chandra Bose's Azad Hind forces, and the 1946 Navy mutiny strip away the final pillars of British rule.",
            parallelContext = "World War II bankrupted Britain and accelerated decolonization across Asia.",
            linkedLessonId = "ind_era5_independence"
        ),

        // Era VI — Partition, The Republic & Modern India (6 milestones)
        TimelineMilestone(
            id = "ind_tm_independence_1947",
            yearNumeric = 1947,
            yearLabel = "August 15, 1947",
            eraId = "ind_era6",
            eraTitle = "Partition, The Republic & Modern India",
            region = "Punjab & Northwest",
            title = "Tryst with Destiny, Partition & 565 States United",
            summary = "India attains midnight sovereignty amid Partition's displacement while Sardar Patel and V. P. Menon swiftly integrate 565 princely states.",
            parallelContext = "India's independence sparked a wave of Asian and African decolonization over the next two decades.",
            linkedLessonId = "ind_era6_partition_union"
        ),
        TimelineMilestone(
            id = "ind_tm_constitution_1950",
            yearNumeric = 1950,
            yearLabel = "1950–1956 CE",
            eraId = "ind_era6",
            eraTitle = "Partition, The Republic & Modern India",
            region = "Pan-Indian / New Delhi",
            title = "Republic Constitution, Universal Suffrage & Linguistic States",
            summary = "Dr. Ambedkar's Constitution abolishes untouchability, 173 million citizens vote in 1951–52, and the 1956 States Reorganization Act strengthens unity.",
            parallelContext = "India adopted full universal adult voting fifteen years before the 1965 U.S. Voting Rights Act.",
            linkedLessonId = "ind_era6_constitution"
        ),
        TimelineMilestone(
            id = "ind_tm_green_1971",
            yearNumeric = 1971,
            yearLabel = "1966–1971 CE",
            eraId = "ind_era6",
            eraTitle = "Partition, The Republic & Modern India",
            region = "Bengal, East & Maritime",
            title = "Green Revolution & The Liberation of Bangladesh",
            summary = "High-yield wheat ends India's famine vulnerability, Operation Flood transforms dairy cooperatives, and a 13-day 1971 war births independent Bangladesh.",
            parallelContext = "Cold War geopolitics peaked as India forged strategic autonomy in South Asia.",
            linkedLessonId = "ind_era6_green_1971"
        ),
        TimelineMilestone(
            id = "ind_tm_emergency_1977",
            yearNumeric = 1977,
            yearLabel = "1973–1977 CE",
            eraId = "ind_era6",
            eraTitle = "Partition, The Republic & Modern India",
            region = "Pan-Indian / New Delhi",
            title = "Basic Structure, Chipko & The 1977 Democratic Rebound",
            summary = "After the 21-month Emergency suspends civil liberties, Indian voters peacefully restore democracy at the ballot box alongside Chipko grassroots activism.",
            parallelContext = "While authoritarian regimes persisted across much of Asia and Latin America, Indian voters defended constitutional freedom.",
            linkedLessonId = "ind_era6_emergency_coalition"
        ),
        TimelineMilestone(
            id = "ind_tm_1991_reforms",
            yearNumeric = 1991,
            yearLabel = "July 1991",
            eraId = "ind_era6",
            eraTitle = "Partition, The Republic & Modern India",
            region = "Pan-Indian / New Delhi",
            title = "1991 Economic Liberalization & IT Boom",
            summary = "Responding to a balance-of-payments crisis, Narasimha Rao and Manmohan Singh dismantle the License Raj, catalyzing high growth and global software leadership.",
            parallelContext = "The USSR dissolved and the World Wide Web went public the very same year.",
            linkedLessonId = "ind_era6_1991_modern"
        ),
        TimelineMilestone(
            id = "ind_tm_chandrayaan_upi",
            yearNumeric = 2023,
            yearLabel = "2016–2023 CE",
            eraId = "ind_era6",
            eraTitle = "Partition, The Republic & Modern India",
            region = "South India & Mysore",
            title = "UPI Public Digital Rails & Chandrayaan-3 Lunar South Pole",
            summary = "Bengaluru-anchored ISRO soft-lands Chandrayaan-3 near the Moon's south pole as India's open UPI digital payments process billions monthly.",
            parallelContext = "India becomes the world's most populous democracy and a pioneer in frugal spaceflight and digital public infrastructure.",
            linkedLessonId = "ind_era6_1991_modern"
        )
    )
}

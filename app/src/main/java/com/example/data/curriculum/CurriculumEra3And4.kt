package com.example.data.curriculum

import com.example.R
import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistorianSource
import com.example.model.HistoricalEra
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard

internal object CurriculumEra3And4 {

    val era3 = HistoricalEra(
        id = "era_3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Crossroads of Knowledge",
        subtitle = "Libraries, printing, trans-Saharan gold, and Andean highways",
        dateRange = "600 CE – 1450 CE",
        bannerResId = R.drawable.img_era_crossroads_1796654484185,
        artifactName = "Brass Planispheric Astrolabe",
        artifactOrigin = "Baghdad & Al-Andalus · c. 950 CE",
        artifactDescription = "Engraved with celestial arcs and latitude plates, this handheld astronomical computer enabled scholars to tell time, chart stars, and navigate oceans.",
        lessons = listOf(
            HistoryLesson(
                id = "era3_baghdad",
                eraId = "era_3",
                orderInEra = 1,
                title = "Baghdad & the House of Wisdom",
                subtitle = "Algebra, optics, paper mills, and the great translation movement",
                region = "West Asia & North Africa",
                dateLabel = "762 – 1258 CE",
                readMinutes = 3,
                xpReward = 120,
                hookQuestion = "How did a circular city on the Tigris become the world's premier crossroads of Greek, Indian, and Persian science?",
                overviewSummary = "Founded by the Abbasid Caliphate in 762 CE, Baghdad drew Muslim, Christian, Jewish, and Sabian scholars together. Using newly arrived papermaking craft, they translated ancient treatises and launched original breakthroughs in mathematics and medicine.",
                storyCards = listOf(
                    StoryCard(
                        id = "era3_baghdad_c1",
                        chapterLabel = "I · City of Peace",
                        heading = "Paper Mills Meet Global Libraries",
                        dateStamp = "c. 795 CE",
                        narrative = "After papermaking spread westward along Central Asian routes from China to Samarkand, Baghdad opened large water-powered paper mills. Books became dramatically cheaper than sheepskin parchment, fueling bustling bookbinder markets and the famed Bayt al-Hikma (House of Wisdom).",
                        globalContextNote = "Meanwhile in Fez, Morocco (859 CE), Fatima al-Fihri founded al-Qarawiyyin, recognized by UNESCO as the oldest continually operating degree-granting institution.",
                        proScholarNote = "Historian Dimitri Gutas demonstrates that the Graeco-Arabic translation movement was not merely passive preservation—Abbasid patrons, physicians, and astronomers funded translations to fuel active scientific research and debate."
                    ),
                    StoryCard(
                        id = "era3_baghdad_c2",
                        chapterLabel = "II · Mathematics Reborn",
                        heading = "Al-Khwarizmi, Zero & Algebra",
                        dateStamp = "c. 820 CE",
                        narrative = "Central Asian scholar Muhammad ibn Musa al-Khwarizmi worked in Baghdad synthesizing Indian positional numerals (0–9) with systematic problem-solving methods. His treatise 'Kitab al-Jabr' gave the world the word 'algebra,' while the Latin rendering of his own name gave us 'algorithm.'",
                        primarySourceQuote = "What is easiest and most useful in arithmetic, such as men constantly require in cases of inheritance, legacies, partition, lawsuits, and trade.",
                        primarySourceAuthor = "Al-Khwarizmi, The Compendious Book on Calculation by Completion and Balancing (c. 820 CE)",
                        globalContextNote = "Hindu-Arabic numerals simplified calculation far beyond Roman numerals, later accelerating European banking and astronomy.",
                        proScholarNote = "Al-Khwarizmi's treatise explicitly bridged two scholarly worlds—combining Brahmagupta's Indian positional arithmetic with Greek geometric proofs to treat equations as an independent mathematical discipline.",
                        mythBust = "Medieval Islamic scholars merely copied and stored Greek manuscripts until the European Renaissance." to "Thinkers like Al-Khwarizmi, Ibn al-Haytham, and Ibn Sina critically tested ancient Greek theories, refuted errors in optics and medicine, and invented algebra and experimental methodology."
                    ),
                    StoryCard(
                        id = "era3_baghdad_c3",
                        chapterLabel = "III · Experimental Science",
                        heading = "Ibn al-Haytham and the Camera Obscura",
                        dateStamp = "c. 1021 CE",
                        narrative = "In Cairo and Basra, physicist Ibn al-Haytham (Alhazen) challenged ancient Greek theories that eyes shoot rays outward. Through dark-room pinhole experiments in his Book of Optics, he proved light travels in straight lines into the eye—championing controlled experimentation as the test of truth.",
                        globalContextNote = "Physician Ibn Sina (Avicenna) likewise wrote the Canon of Medicine (1025 CE), used as a standard medical textbook from Persia to European universities for five centuries.",
                        proScholarNote = "Ibn al-Haytham coined the principle of 'i'tibar' (controlled empirical verification), insisting that the seeker after truth must make themselves 'an enemy of all that they read' and test every claim by repeatable experiment."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ConceptMatch(
                        id = "era3_baghdad_q1",
                        prompt = "Match each scholar of the Islamic Golden Age to their breakthrough:",
                        pairs = listOf(
                            ConceptPair("b1", "Al-Khwarizmi", "Algebra & Hindu-Arabic numerals"),
                            ConceptPair("b2", "Ibn al-Haytham", "Experimental optics & theory of vision"),
                            ConceptPair("b3", "Ibn Sina (Avicenna)", "Encyclopedic Canon of Medicine")
                        ),
                        historianExplanation = "Scholars across Baghdad, Basra, Cairo, and Bukhara transformed mathematics, physics, and medicine through empirical inquiry."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era3_baghdad_q2",
                        prompt = "What practical motivation did Al-Khwarizmi highlight when introducing algebra in his treatise?",
                        excerpt = "\"...such as men constantly require in cases of inheritance, legacies, partition, lawsuits, and trade.\"",
                        options = listOf(
                            "Calculating mystical astrological omens restricted to court astronomers",
                            "Solving everyday legal, estate-division, surveying, and commercial problems systematically",
                            "Replacing Indian decimal numerals with Roman accounting tallies"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Al-Khwarizmi framed algebra as an accessible, practical toolkit for surveying land, dividing complex inheritances, and conducting fair trade.",
                        distractorNudges = mapOf(
                            0 to "Read the list of examples in his own preface: he points to lawsuits, legacies, and trade—everyday civic arithmetic rather than esoteric astrology.",
                            2 to "Al-Khwarizmi actually championed Indian decimal numerals (0–9) precisely because they made commercial calculation far simpler than Roman numerals."
                        )
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era3_baghdad_q3",
                        prompt = "Order these milestones of medieval scholarship chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("bg1", "Abbasid Caliphate founds Baghdad along the Tigris", "762 CE"),
                            ChronologyEventItem("bg2", "Al-Khwarizmi composes his foundational treatise on algebra", "c. 820 CE"),
                            ChronologyEventItem("bg3", "Ibn al-Haytham completes the experimental Book of Optics", "c. 1021 CE")
                        ),
                        historianExplanation = "Baghdad's translation and papermaking boom set the stage for centuries of original mathematics, astronomy, and optics."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The House of Wisdom: How Arabic Science Saved Ancient Knowledge",
                        authorOrInstitution = "Jim Al-Khalili · Historical Science Synthesis",
                        note = "Accessible academic overview of Abbasid astronomy, algebra, and optics."
                    ),
                    HistorianSource(
                        title = "Greek Thought, Arabic Culture",
                        authorOrInstitution = "Dimitri Gutas (Yale University)",
                        note = "Rigorous historical study of the Graeco-Arabic translation movement."
                    )
                )
            ),
            HistoryLesson(
                id = "era3_song",
                eraId = "era_3",
                orderInEra = 2,
                title = "Tang & Song: Print, Compass & Paper Money",
                subtitle = "China's medieval commercial and technological transformation",
                region = "East Asia",
                dateLabel = "618 – 1279 CE",
                readMinutes = 3,
                xpReward = 120,
                hookQuestion = "Why did Song China print paper currency and star charts four centuries before Europe's printing press?",
                overviewSummary = "During the cosmopolitan Tang and inventive Song dynasties, China experienced an unprecedented burst of urbanization, woodblock and movable-type printing, magnetic navigation, and maritime commerce.",
                storyCards = listOf(
                    StoryCard(
                        id = "era3_song_c1",
                        chapterLabel = "I · Early Print Culture",
                        heading = "Woodblocks & Bi Sheng's Movable Type",
                        dateStamp = "868 – 1040 CE",
                        narrative = "The Diamond Sutra—printed in 868 CE and preserved in the desert caves of Dunhuang—is the world's oldest surviving dated printed book. Around 1040 CE, artisan Bi Sheng crafted reusable fired-clay movable type, enabling Song workshops to print poetry, agricultural manuals, and medical guides by the tens of thousands.",
                        globalContextNote = "Affordable printed study guides broadened participation in China's merit-based civil service examinations.",
                        proScholarNote = "Historians note that woodblock printing remained more economical than movable type for Chinese's thousands of characters because carved blocks could be stored and reprinted on demand for centuries.",
                        mythBust = "Printing and paper money were first invented during Europe's early modern commercial boom." to "Tang China printed the Diamond Sutra in 868 CE, Bi Sheng invented movable type around 1040 CE, and Song China standardized state paper currency (Jiaozi) in 1024 CE—over four centuries before Gutenberg."
                    ),
                    StoryCard(
                        id = "era3_song_c2",
                        chapterLabel = "II · Ocean Navigation",
                        heading = "The Magnetic Compass and Watertight Hulls",
                        dateStamp = "1088 CE",
                        narrative = "Polymath Shen Kuo described magnetic needles pointing south in his 'Dream Pool Essays' (1088 CE), noting magnetic declination centuries before European navigators. Combined with sternpost rudders and watertight ship bulkheads, Song merchant junks sailed reliably across the South China Sea and Indian Ocean.",
                        primarySourceQuote = "Magicians rub the point of a needle with lodestone; then it is able to point to the south. Yet it always inclines slightly to the east.",
                        primarySourceAuthor = "Shen Kuo, Mengxi Bitan (Dream Pool Essays, 1088 CE)",
                        globalContextNote = "Chinese mariners also carried detailed star-altitude charts linking Guangzhou and Quanzhou to ports in Java, Sri Lanka, and Arabia.",
                        proScholarNote = "In the same work, Shen Kuo observed fossilized bamboo and seashells embedded in inland mountains, deducing both climate change and geological uplift over deep time—centuries before modern geology."
                    ),
                    StoryCard(
                        id = "era3_song_c3",
                        chapterLabel = "III · Urban Vitality",
                        heading = "Jiaozi Paper Currency & Bustling Kaifeng",
                        dateStamp = "1024 CE",
                        narrative = "Heavy strings of bronze coins slowed thriving Silk and tea merchants in Sichuan. Merchants began issuing promissory receipts called Jiaozi, which the Song government standardized in 1024 CE as the world's first state-backed paper currency—complete with anti-counterfeiting woodblock stamps and red ink seals.",
                        globalContextNote = "When Venetian traveler Marco Polo later visited Yuan-era China (built on Song foundations), Europeans barely believed his descriptions of paper money and coal-burning cities.",
                        proScholarNote = "Song China also experienced an early 'proto-industrial' boom: blast furnaces powered by coke and coal produced over 100,000 tons of iron annually—a volume Europe would not match until the 18th century."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era3_song_q1",
                        prompt = "What subtle geophysical phenomenon did Song polymath Shen Kuo document in 1088 CE?",
                        excerpt = "\"...it is able to point to the south. Yet it always inclines slightly to the east.\"",
                        options = listOf(
                            "That iron ships distorted lodestone needles unless hulls were built of bamboo",
                            "That magnetic needles reversed polarity during winter monsoons",
                            "Magnetic declination—the measurable offset between magnetic poles and true geographic poles"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Shen Kuo was the first writer in human history to record true magnetic declination, making open-ocean compass navigation far more accurate.",
                        distractorNudges = mapOf(
                            0 to "Shen Kuo observed this eastward angle on land using suspended needles in silk thread—it is a property of Earth's magnetic field, not ship hulls.",
                            1 to "Notice the word 'always' in his observation: the slight offset is steady by location rather than flipping every season."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era3_song_q2",
                        prompt = "Pair each Tang or Song innovation with its historical first:",
                        pairs = listOf(
                            ConceptPair("sn1", "Diamond Sutra (868 CE)", "Oldest dated surviving printed book"),
                            ConceptPair("sn2", "Bi Sheng (c. 1040 CE)", "Ceramic movable-type printing"),
                            ConceptPair("sn3", "Jiaozi (1024 CE)", "First state-issued paper currency")
                        ),
                        historianExplanation = "Printing, paper currency, and maritime compasses made Song China the most commercially dynamic economy of the 11th century."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era3_song_q3",
                        prompt = "Place these Chinese print and science milestones in chronological order:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("sg1", "Woodblock-printed Diamond Sutra produced in Tang China", "868 CE"),
                            ChronologyEventItem("sg2", "Song state standardizes Jiaozi paper money", "1024 CE"),
                            ChronologyEventItem("sg3", "Shen Kuo publishes compass declination in Dream Pool Essays", "1088 CE")
                        ),
                        historianExplanation = "Tang woodblock printing preceded Song financial and navigational breakthroughs by roughly two centuries."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Science and Civilisation in China",
                        authorOrInstitution = "Joseph Needham (Cambridge University Press)",
                        note = "Monumental scholarly catalog of Song printing, compasses, and engineering."
                    ),
                    HistorianSource(
                        title = "The Diamond Sutra (Or.8210/P.2)",
                        authorOrInstitution = "British Library · International Dunhuang Project",
                        note = "Open digital archive of the 868 CE woodblock scroll."
                    )
                )
            ),
            HistoryLesson(
                id = "era3_mali",
                eraId = "era_3",
                orderInEra = 3,
                title = "Mali & the Manuscripts of Timbuktu",
                subtitle = "Trans-Saharan caravans, Mansa Musa, and West African scholarship",
                region = "West Africa",
                dateLabel = "c. 1235 – 1600 CE",
                readMinutes = 3,
                xpReward = 120,
                hookQuestion = "Why did a medieval Spanish mapmaker place a West African emperor holding a golden orb at the heart of the 1375 Catalan Atlas?",
                overviewSummary = "Founded by Sundiata Keita along the fertile Niger River bend, the Mali Empire orchestrated the gold-and-salt trade across the Sahara and transformed Timbuktu into a celebrated center of libraries and law.",
                storyCards = listOf(
                    StoryCard(
                        id = "era3_mali_c1",
                        chapterLabel = "I · Oral Charter",
                        heading = "Sundiata Keita & the Kouroukan Fouga",
                        dateStamp = "c. 1235 CE",
                        narrative = "United by the Mandinka leader Sundiata Keita, the Mali Empire governed diverse farming, fishing, and herding communities across West Africa. Griots (jali)—master oral historians—preserved the Kouroukan Fouga (Manden Charter), proclaiming social peace, respect for travelers, and mutual obligations across clans.",
                        globalContextNote = "Salt mined at Saharan oases like Taghaza was traded nearly ounce-for-ounce for alluvial gold from Bambuk and Bure along the Niger.",
                        proScholarNote = "Historians cross-check griot oral epics against medieval Arabic chronicles (Ibn Khaldun, Ibn Battuta) and archaeology at Niani and Djenné—showing oral traditions preserve durable institutional memory."
                    ),
                    StoryCard(
                        id = "era3_mali_c2",
                        chapterLabel = "II · Global Fame",
                        heading = "Mansa Musa's 1324 Pilgrimage",
                        dateStamp = "1324 CE",
                        narrative = "When Emperor Mansa Musa journeyed from Mali across the Sahara to Cairo and Mecca with thousands of attendants, scholars, and camels laden with gold dust, his generosity temporarily depressed gold prices in Cairo for a decade—placing Mali permanently on Mediterranean and European world maps.",
                        primarySourceQuote = "Here are great store of doctors, judges, priests, and other learned men... and hither are brought diverse manuscripts or written books out of Barbary, which are sold for more money than any other merchandise.",
                        primarySourceAuthor = "Leo Africanus, Description of Africa (describing Timbuktu, c. 1526)",
                        globalContextNote = "On returning from Cairo, Mansa Musa brought architect Abu Ishaq al-Sahili to help build earthen mosques and centers of learning in Gao and Timbuktu.",
                        proScholarNote = "Modern economic historians note that Mansa Musa's pilgrimage was calculated statecraft: by showcasing Mali's vast gold supply directly in Mamluk Cairo, he attracted jurists, scholars, and direct Mediterranean trade partnerships."
                    ),
                    StoryCard(
                        id = "era3_mali_c3",
                        chapterLabel = "III · City of Books",
                        heading = "Sankore & Hundreds of Thousands of Manuscripts",
                        dateStamp = "c. 1400 – 1590 CE",
                        narrative = "Under Mali and its successor the Songhai Empire, Timbuktu's Sankore quarter housed dozens of scholar-led colleges and family libraries. Hundreds of thousands of surviving manuscripts—written in Arabic and West African Ajami scripts—cover astronomy, poetry, contract law, medicine, and conflict mediation.",
                        globalContextNote = "In 2012–2013, brave Timbuktu librarians and families smuggled over 350,000 manuscripts in metal trunks to safety in Bamako.",
                        proScholarNote = "Timbuktu scholarship thrived through decentralized family libraries and master-student ijaza certificates—a horizontal university ecosystem rather than a single state-run campus.",
                        mythBust = "Sub-Saharan Africa had no written historical archives before European colonial contact." to "Timbuktu, Djenné, and Gao alone preserve hundreds of thousands of medieval manuscripts in Arabic and local Ajami scripts spanning law, astronomy, medicine, and diplomacy."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era3_mali_q1",
                        prompt = "According to 16th-century traveler Leo Africanus, what import commanded the highest prices in Timbuktu's markets?",
                        excerpt = "\"...diverse manuscripts or written books... are sold for more money than any other merchandise.\"",
                        options = listOf(
                            "Saharan rock salt slabs hauled by camel from Taghaza",
                            "Scholarly books and hand-copied legal, astronomical, and literary manuscripts",
                            "Venetian glass beads and North African silk tapestries"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Far from being merely a gold-and-salt entrepôt, Timbuktu's intellectual economy prized scholarly manuscripts above every luxury commodity.",
                        distractorNudges = mapOf(
                            0 to "Salt was vital to the trans-Saharan economy, yet Leo Africanus specifically singles out another item that outsold every other merchandise in Timbuktu.",
                            2 to "Luxury textiles and glass did cross the Sahara, but re-read the excerpt: Timbuktu's scholars drove prices highest for written knowledge itself."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era3_mali_q2",
                        prompt = "Connect each West African cultural landmark with its role:",
                        pairs = listOf(
                            ConceptPair("ml1", "Griots (Jali)", "Master oral historians preserving royal charters"),
                            ConceptPair("ml2", "Catalan Atlas (1375)", "Depicts Mansa Musa as emblem of global wealth"),
                            ConceptPair("ml3", "Sankore libraries", "Hundreds of thousands of astronomy & law texts")
                        ),
                        historianExplanation = "West African history unites living oral traditions with vast written manuscript archives still studied today."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era3_mali_q3",
                        prompt = "Place these West African historical milestones in order:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ma_1", "Sundiata Keita unifies the Mali Empire", "c. 1235 CE"),
                            ChronologyEventItem("ma_2", "Mansa Musa's caravan visits Cairo en route to Mecca", "1324 CE"),
                            ChronologyEventItem("ma_3", "Abraham Cresques paints Mansa Musa on the Catalan Atlas", "1375 CE")
                        ),
                        historianExplanation = "Within a century of Sundiata's founding, Mansa Musa's pilgrimage made Mali famous across Africa, West Asia, and Europe."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Meanings of Timbuktu",
                        authorOrInstitution = "Shamil Jeppie & Souleymane Bachir Diagne (HSRC / CODESRIA)",
                        note = "Collaborative scholarship by African historians on Timbuktu's manuscript heritage."
                    ),
                    HistorianSource(
                        title = "Timbuktu World Heritage Dossier",
                        authorOrInstitution = "UNESCO World Heritage Centre",
                        note = "Conservation records of Sankore, Djinguereber, and Sidi Yahia."
                    )
                )
            ),
            HistoryLesson(
                id = "era3_inca",
                eraId = "era_3",
                orderInEra = 4,
                title = "Tawantinsuyu: Stone Roads & Knotted Quipu",
                subtitle = "Andean mountain engineering, reciprocity, and record-keeping without ink",
                region = "The Americas",
                dateLabel = "c. 1400 – 1533 CE",
                readMinutes = 3,
                xpReward = 120,
                hookQuestion = "How did the largest empire in the pre-Columbian Americas administer 10 million people across the Andes without wheels or alphabetic writing?",
                overviewSummary = "Stretching over 4,000 kilometers along South America's Pacific spine, the Inca Empire—Tawantinsuyu ('Four Parts Together')—mastered high-altitude agriculture, earthquake-proof masonry, suspension bridges, and knotted-cord data archives.",
                storyCards = listOf(
                    StoryCard(
                        id = "era3_inca_c1",
                        chapterLabel = "I · Vertical Ecology",
                        heading = "Terraces, Freeze-Dried Crops & Qullqa Warehouses",
                        dateStamp = "c. 1438 CE",
                        narrative = "Andean farmers turned steep mountain slopes into microclimate laboratories. Stone terraces (andenes) warmed frost-prone nights, enabling hundreds of varieties of potatoes, quinoa, and maize. Surpluses were freeze-dried into chuño and stored in thousands of ventilated hillside storehouses (qullqa) to feed communities during droughts.",
                        globalContextNote = "Rather than using currency taxes, the Inca relied on mit'a—rotational community labor paid back with state feasts, textiles, and disaster insurance.",
                        proScholarNote = "Anthropologist John Murra termed this Andean strategy the 'vertical archipelago': communities farmed stacked elevation zones from Pacific fisheries to high pastures so frost or drought in one zone never caused total starvation."
                    ),
                    StoryCard(
                        id = "era3_inca_c2",
                        chapterLabel = "II · Knotted Information",
                        heading = "Quipu: Base-10 Data in Cotton and Alpaca Fiber",
                        dateStamp = "c. 1460 CE",
                        narrative = "Trained accountants called quipucamayocs recorded censuses, tribute quotas, and storehouse inventories on quipus—clusters of dyed cotton or camelid cords tied in decimal knots, where knot style, color, and twist direction encoded exact numerical and administrative categories.",
                        primarySourceQuote = "They had such order and accuracy in their knotted cords that not a single pair of sandals or measure of grain went uncounted across the valleys.",
                        primarySourceAuthor = "Pedro Cieza de León, Crónica del Perú (1553), eyewitness Spanish chronicler",
                        globalContextNote = "Modern anthropologists and data scientists are still deciphering narrative and calendrical patterns encoded inside surviving museum quipus.",
                        proScholarNote = "Harvard's Khipu Database Project has shown that spin direction (S-ply vs. Z-ply) and knot handedness encoded binary administrative distinctions—making quipus a tactile three-dimensional database.",
                        mythBust = "Empires cannot administer millions of citizens or audit taxes without ink, paper, and coined money." to "Tawantinsuyu governed 10 million people across 4,000 kilometers of Andes using base-10 knotted cotton quipus, freeze-dried qullqa reserves, and rotational mit'a labor."
                    ),
                    StoryCard(
                        id = "era3_inca_c3",
                        chapterLabel = "III · Qhapaq Ñan",
                        heading = "The Great Andean Road and Chasqui Runners",
                        dateStamp = "c. 1490 CE",
                        narrative = "Over 30,000 kilometers of paved stone paths, cliff-carved staircases, and woven grass suspension bridges—the Qhapaq Ñan—linked Quito to central Chile. Relay runners (chasquis) stationed every few kilometers sprinted messages and quipus over 240 kilometers per day across 4,000-meter passes.",
                        globalContextNote = "Completing Era III unlocks Era IV: Oceans, Print & Revolutions (1450 – 1800).",
                        proScholarNote = "Inca ashlar masonry fitted polygonal granite blocks without mortar so tightly that walls flex and settle back intact during major Andean earthquakes—outlasting Spanish colonial brick buildings built atop them."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ConceptMatch(
                        id = "era3_inca_q1",
                        prompt = "Pair each Andean system with its function in Tawantinsuyu:",
                        pairs = listOf(
                            ConceptPair("in1", "Quipu knotted cords", "Base-10 census & warehouse accounting"),
                            ConceptPair("in2", "Qhapaq Ñan & Chasquis", "Mountain highway & rapid relay runners"),
                            ConceptPair("in3", "Qullqa storehouses", "Famine relief & freeze-dried food reserves")
                        ),
                        historianExplanation = "Andean engineering solved extreme altitude, seismic hazards, and long-distance logistics with extraordinary ingenuity."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era3_inca_q2",
                        prompt = "How did the Inca state mobilize public infrastructure, military service, and grain reserves without coined currency?",
                        excerpt = null,
                        options = listOf(
                            "By taxing merchant guilds in stamped gold ingots mined in Cusco",
                            "By selling state-owned terraced farms to private noble estates",
                            "Through mit'a—rotational community labor reciprocated with state feasts, textiles, and famine-relief reserves"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Andean political economy rested on reciprocity (ayni) and rotational public service (mit'a) rather than coined currency or private land markets.",
                        distractorNudges = mapOf(
                            0 to "Although the Andes were rich in gold and silver, the Inca valued precious metals for sacred and ceremonial art rather than circulating market coins.",
                            1 to "Inca land was divided communally among local ayllus, the Sun temple, and the state—not privatized to market landlords."
                        )
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era3_inca_q3",
                        prompt = "Order these milestones of Inca statecraft:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ic1", "Pachacuti rebuilds Cusco and expands Tawantinsuyu", "c. 1438 CE"),
                            ChronologyEventItem("ic2", "Qhapaq Ñan highway spans over 30,000 km across the Andes", "c. 1490 CE"),
                            ChronologyEventItem("ic3", "Pedro Cieza de León records eyewitness accounts of quipus", "1553 CE")
                        ),
                        historianExplanation = "Within a single century, Inca planners unified diverse Andean traditions into an extraordinary continental infrastructure."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Incas (2nd Edition)",
                        authorOrInstitution = "Terence N. D'Altroy (Columbia University)",
                        note = "Comprehensive archaeological synthesis of Inca economy, masonry, and roads."
                    ),
                    HistorianSource(
                        title = "Qhapaq Ñan, Andean Road System",
                        authorOrInstitution = "UNESCO World Heritage Centre",
                        note = "Six-nation heritage survey of pre-Hispanic mountain highways."
                    )
                )
            ),
            HistoryLesson(
                id = "era3_mongols",
                eraId = "era_3",
                orderInEra = 5,
                title = "The Mongol Web & Pax Mongolica",
                subtitle = "Steppe horsemen, Yam express passports, and the shock of Eurasian unity",
                region = "Eurasian Steppe",
                dateLabel = "1206 – 1368 CE",
                readMinutes = 3,
                xpReward = 130,
                hookQuestion = "How did a nomadic orphan from the Mongolian steppe wire China, Persia, and Eastern Europe into one superhighway—and accidentally trigger Europe's Renaissance?",
                overviewSummary = "In a single lifetime, Temüjin (Genghis Khan) and his successors built the largest contiguous land empire in human history. Their conquests were devastatingly brutal, yet once peace settled—the 'Pax Mongolica'—silk, paper money, astronomical charts, gunpowder, pasta-making ideas, and tragically plague bacilli raced across Eurasia at unprecedented speed.",
                storyCards = listOf(
                    StoryCard(
                        id = "era3_mon_c1",
                        chapterLabel = "I · Merit Over Bloodline",
                        heading = "Composite Bows & Decimal Discipline",
                        dateStamp = "1206 – 1227 CE",
                        narrative = "Born into exile after rivals murdered his father, Temüjin unified rival steppe tribes by shattering aristocratic clan loyalty. He reorganized armies into decimal units of 10, 100, 1,000, and 10,000—promoting commanders strictly by talent rather than noble birth. Armed with recurve horn-and-sinew bows and rapid siege engineers recruited from conquered Chinese and Persian cities, Mongol armies outmaneuvered kingdoms ten times their population.",
                        globalContextNote = "Under Mongol law (Yassa), looting before battle ended was punishable by death—keeping armies razor-focused while protecting skilled artisans, doctors, and scribes.",
                        proScholarNote = "Historian Thomas Allsen showed that Mongol courts acted as active 'cultural brokers'—deliberately relocating Persian astronomers to Beijing and Chinese cartographers and physicians to Tabriz."
                    ),
                    StoryCard(
                        id = "era3_mon_c2",
                        chapterLabel = "II · The Passport Highway",
                        heading = "Yam Relays, Paiza Tablets & Religious Pluralism",
                        dateStamp = "c. 1250 – 1330 CE",
                        narrative = "Once borders stabilized under Kublai Khan in China and the Ilkhanate in Persia, the Mongols built the Yam: thousands of relay stations spaced a day's ride apart where couriers swapped fresh horses to deliver dispatches 300 kilometers a day. Merchants carrying inscribed metal passports (paiza) could travel safely from Venice to Hangzhou, while imperial courts hosted tax-exempt Buddhist monks, Muslim astronomers, Nestorian Christians, and Daoist scholars side by side.",
                        primarySourceQuote = "A maiden carrying a nugget of gold on her head could wander safely from the land of sunrise to the land of sunset without fear of harm.",
                        primarySourceAuthor = "Contemporary Eurasian chroniclers describing the security of Pax Mongolica trade corridors (c. 1300 CE)",
                        globalContextNote = "Both Venetian traveler Marco Polo and Moroccan jurist Ibn Battuta relied on Mongol postal security and paper currency during their legendary journeys.",
                        proScholarNote = "Mongol religious tolerance was both spiritual and pragmatic: exempting clergy of every faith from taxation secured local prayers and administrative legitimacy across conquered multi-confessional societies.",
                        mythBust = "The Mongols were purely destructive raiders who left behind nothing but ruins and closed trade routes." to "Their conquests were brutally devastating, yet once Mongol khanates stabilized, Pax Mongolica postal relays (Yam), paiza passports, and merchant partnerships created the safest trans-Eurasian trade corridor in pre-modern history."
                    ),
                    StoryCard(
                        id = "era3_mon_c3",
                        chapterLabel = "III · The Unintended Ripple",
                        heading = "Global Connectivity & The Black Death",
                        dateStamp = "1346 – 1353 CE",
                        narrative = "Hyper-connectivity carried a terrifying hidden price. Alongside silk, compasses, and block-printing manuals, the same caravan relays and Black Sea ships transported Yersinia pestis fleas from Central Asian marmot populations into Crimea, Egypt, and Italy. The resulting Black Death killed roughly 30% to 50% of populations across Europe and the Middle East—shattering feudal serfdom, raising survivors' wages, and accelerating early modern social change.",
                        globalContextNote = "History's tightest networks always amplify both breakthroughs and shocks—a lesson linking 14th-century Silk Road caravans directly to modern global pandemics.",
                        proScholarNote = "Ancient DNA retrieved from 1338–1339 gravestones near Lake Issyk-Kul in Kyrgyzstan (published 2022) pinpointed the exact Central Asian origin of the Black Death's 'Big Bang' strain along Mongol trade paths."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ConceptMatch(
                        id = "era3_mon_q1",
                        prompt = "Match each Mongol institution with how it transformed Eurasia:",
                        pairs = listOf(
                            ConceptPair("mg1", "Yam horse-relay network", "Express 300 km/day imperial communications"),
                            ConceptPair("mg2", "Paiza metal passports", "Protected cross-border merchants & diplomats"),
                            ConceptPair("mg3", "Merit-based decimal armies", "Replaced aristocratic birthright with tactical skill")
                        ),
                        historianExplanation = "Mongol rule paired ruthless military organization with remarkably pragmatic logistics, trade protection, and religious tolerance."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era3_mon_q2",
                        prompt = "Order these turning points of the Mongol century:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("mgo1", "Steppe kurultai proclaims Temüjin as Genghis Khan", "1206 CE"),
                            ChronologyEventItem("mgo2", "Kublai Khan establishes the Yuan Dynasty linking China to Eurasian overland trade", "1271 CE"),
                            ChronologyEventItem("mgo3", "Plague travels along Black Sea trade corridors into the Mediterranean", "1347 CE")
                        ),
                        historianExplanation = "Unification on the steppe led to continental trade integration under the Yuan and Ilkhanate—whose corridors later transmitted the Black Death."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era3_mon_q3",
                        prompt = "Why do world historians treat the Mongol Empire as a profound paradox?",
                        excerpt = "\"A maiden carrying a nugget of gold on her head could wander safely from the land of sunrise to the land of sunset.\"",
                        options = listOf(
                            "Devastating conquests leveled major cities, yet subsequent Pax Mongolica security unified Eurasian trade, science, and diplomacy as never before",
                            "Mongol khans imposed a single mandatory state religion across China, Persia, and Russia to eliminate border wars",
                            "Mongol armies conquered cities solely by naval fleets while refusing to govern overland caravan routes"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Balanced historiography holds both truths at once: immense human suffering during conquest alongside unprecedented transcontinental exchange afterward.",
                        distractorNudges = mapOf(
                            1 to "Mongol rulers actually practiced pragmatic religious pluralism, granting tax exemptions to Buddhist, Muslim, Christian, and Daoist clergy alike.",
                            2 to "The Mongols were the premier continental steppe power—their Yam horse-relay system specifically guarded overland Eurasian caravans."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Secret History of the Mongols",
                        authorOrInstitution = "13th-Century Mongolian Chronicle (trans. Igor de Rachewiltz)",
                        note = "Primary indigenous narrative of Temüjin's rise and steppe diplomacy."
                    ),
                    HistorianSource(
                        title = "Genghis Khan and the Making of the Modern World",
                        authorOrInstitution = "Jack Weatherford / Comparative World History Synthesis",
                        note = "Accessible synthesis on Pax Mongolica postal relays, paper money, and trade."
                    )
                )
            )
        )
    )

    val era4 = HistoricalEra(
        id = "era_4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "Oceans, Print & Revolutions",
        subtitle = "Movable type, ecological exchange, maritime Asia, and rights",
        dateRange = "1450 – 1800",
        bannerResId = R.drawable.img_era_revolutions_1796654482524,
        artifactName = "Lead Alloy Movable Type Matrix",
        artifactOrigin = "Mainz, Holy Roman Empire · c. 1455",
        artifactDescription = "Cast rapidly in reusable hand molds and coated with oil-based ink, standardized metal letters cut the cost of copying books by over eighty percent.",
        lessons = listOf(
            HistoryLesson(
                id = "era4_gutenberg",
                eraId = "era_4",
                orderInEra = 1,
                title = "Ink & Metal: The Printing Revolution",
                subtitle = "From Korean Jikji to Mainz presses and scientific networks",
                region = "Europe & East Asia",
                dateLabel = "1377 – 1600",
                readMinutes = 3,
                xpReward = 130,
                hookQuestion = "Why did a goldsmith's hand-mold for casting metal letters reshape science, religion, and literacy across continents?",
                overviewSummary = "Building on East Asian paper and Korea's earlier metal movable type (the 1377 Jikji), Johannes Gutenberg combined oil-based ink, a screw press, and precision alloy molds in Mainz—igniting Europe's information explosion.",
                storyCards = listOf(
                    StoryCard(
                        id = "era4_gut_c1",
                        chapterLabel = "I · Global Lineage",
                        heading = "Korea's Jikji and Mainz's Workshop",
                        dateStamp = "1377 – 1455",
                        narrative = "Nearly eighty years before Gutenberg, Korean artisans of the Goryeo dynasty cast bronze movable type to print the Buddhist anthology 'Jikji' in 1377—the oldest extant book printed with metal movable type. In Mainz around 1450, Johannes Gutenberg adapted screw presses and an alloy of lead, tin, and antimony ideal for Europe's 26-letter alphabet.",
                        globalContextNote = "Because alphabetic languages needed only a few dozen reusable letter punches, mechanical typesetting scaled dramatically across European cities.",
                        proScholarNote = "Printing was a global convergence: Chinese rag paper (via Samarkand, Damascus, and Spain), Korean metal-type precedent, and Gutenberg's precision adjustable hand-mold and oil-based ink.",
                        mythBust = "Johannes Gutenberg invented the first metal movable type in human history in 1455." to "Korean Goryeo artisans printed the Buddhist text Jikji with cast metal movable type in 1377—78 years before Gutenberg's Bible—while Gutenberg fused precision type-casting molds with a mechanical screw press suited to Europe's phonetic alphabet."
                    ),
                    StoryCard(
                        id = "era4_gut_c2",
                        chapterLabel = "II · Speed of Ideas",
                        heading = "Twenty Million Volumes in Fifty Years",
                        dateStamp = "1455 – 1500",
                        narrative = "Before printing, copying a single Bible by hand took a monastic scribe over a year. By 1500, more than 250 European towns ran printing shops that had produced roughly 20 million books—anatomical atlases, star tables, vernacular translations, and civic pamphlets.",
                        primarySourceQuote = "It is a press, certainly, but a press from which shall flow in inexhaustible streams the most abundant and most marvelous liquor that has ever flowed to relieve the thirst of men.",
                        primarySourceAuthor = "Early Renaissance praise of printing, echoing humanist circles in Venice and Basel (c. 1500)",
                        globalContextNote = "Exact reproducible diagrams meant astronomers like Copernicus and anatomists like Vesalius could compare identical charts and correct errors collaboratively.",
                        proScholarNote = "Historian Elizabeth Eisenstein argued that print's deepest effect wasn't merely cheapness, but 'typographical fixity': every reader saw identical page numbers, maps, and errata sheets, making cumulative scientific correction possible."
                    ),
                    StoryCard(
                        id = "era4_gut_c3",
                        chapterLabel = "III · Scientific Method",
                        heading = "Journals, Peer Debate & Vernacular Literacy",
                        dateStamp = "c. 1665",
                        narrative = "Printed books gradually shifted from elite Latin into everyday local languages, broadening literacy among artisans and women. By 1665, the Royal Society launched 'Philosophical Transactions,' establishing published scientific peer review.",
                        globalContextNote = "Print also fueled intense religious debates during the Reformation, proving information revolutions transform politics as deeply as science.",
                        proScholarNote = "Because European power was politically fragmented into hundreds of competing principalities and free cities, censors in one jurisdiction could rarely suppress pamphlets printed across a nearby border."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "era4_gut_q1",
                        prompt = "Arrange these printing milestones from earliest to latest:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("g1", "Korean artisans print Jikji using bronze movable type", "1377"),
                            ChronologyEventItem("g2", "Gutenberg's Mainz workshop prints the 42-line Bible", "c. 1455"),
                            ChronologyEventItem("g3", "Over 20 million printed books circulate across Europe", "1500")
                        ),
                        historianExplanation = "Metal movable type began in Korea in the 14th century before Gutenberg's screw-press system accelerated alphabetic printing in Europe."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era4_gut_q2",
                        prompt = "Match each factor of the print revolution to its effect:",
                        pairs = listOf(
                            ConceptPair("gp1", "Goryeo Korea's Jikji (1377)", "Oldest surviving metal-type printed book"),
                            ConceptPair("gp2", "Identical printed diagrams", "Allowed scientists to verify & correct charts"),
                            ConceptPair("gp3", "Vernacular editions", "Expanded literacy beyond Latin scholars")
                        ),
                        historianExplanation = "Standardized diagrams and affordable vernacular books laid the foundation for modern science and public education."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era4_gut_q3",
                        prompt = "Why did mechanical movable-type printing scale explosively in 15th-century Europe compared with earlier eras?",
                        excerpt = null,
                        options = listOf(
                            "Monastic scriptoria had already shut down across Europe before 1450, leaving zero bookmakers",
                            "Combining durable alloy hand-molds, oil-based ink, cheap rag paper, and a small phonetic alphabet created huge economies of scale",
                            "A single unified European empire subsidized free printing presses in every parish"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Paper (originating in Han China and spreading via the Islamic world) plus Gutenberg's alloy mold and phonetic alphabet created an unprecedented production multiplier.",
                        distractorNudges = mapOf(
                            0 to "Hand-copying workshops actually thrived in 15th-century university towns—and initially competed directly with printed editions.",
                            2 to "Europe was politically fractured into hundreds of rival kingdoms and free cities; competitive commercial demand—not a single empire—drove the boom."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Printing Revolution in Early Modern Europe",
                        authorOrInstitution = "Elizabeth L. Eisenstein (University of Michigan)",
                        note = "Foundational study of print's impact on science and scholarship."
                    ),
                    HistorianSource(
                        title = "Baegun Hwasang Chorok Buljo Jikji Simche Yojeol",
                        authorOrInstitution = "UNESCO Memory of the World Register",
                        note = "Official documentation of the 1377 Korean metal movable-type edition."
                    )
                )
            ),
            HistoryLesson(
                id = "era4_columbian",
                eraId = "era_4",
                orderInEra = 2,
                title = "The Columbian Exchange",
                subtitle = "When two hemispheres reconnected—crops, silver, and human toll",
                region = "Global / Atlantic & Pacific",
                dateLabel = "1492 – 1700",
                readMinutes = 3,
                xpReward = 130,
                hookQuestion = "How did Andean potatoes and Mexican tomatoes end up defining Italian and Irish cuisine—at a staggering human cost?",
                overviewSummary = "After 1492, sustained oceanic voyages linked Afro-Eurasia and the Americas for the first time in over 10,000 years, triggering history's most dramatic biological, agricultural, and economic transformation.",
                storyCards = listOf(
                    StoryCard(
                        id = "era4_col_c1",
                        chapterLabel = "I · Biological Shock",
                        heading = "Old World Pathogens & Indigenous Resilience",
                        dateStamp = "1492 – 1600",
                        narrative = "Because Afro-Eurasian populations had lived for millennia beside domesticated cattle, pigs, and sheep, they carried endemic viruses like smallpox and measles. When European expeditions arrived in the Americas, virgin-soil epidemics alongside colonial warfare caused catastrophic Indigenous population losses—estimated by historians at 70% to 90% in many regions within a century.",
                        globalContextNote = "Despite immense devastation, Indigenous nations across the Americas preserved languages, botanical knowledge, and political agency that shape the hemisphere today.",
                        proScholarNote = "Historians like Andrés Reséndez emphasize that pathogens did not act in a vacuum: forced labor, land dispossession, and disrupted food harvests dramatically multiplied mortality during epidemics."
                    ),
                    StoryCard(
                        id = "era4_col_c2",
                        chapterLabel = "II · Global Pantry",
                        heading = "Crops That Fed the Planet",
                        dateStamp = "1500 – 1700",
                        narrative = "Domesticated by Indigenous American farmers over thousands of years, maize, potatoes, cassava, sweet potatoes, tomatoes, cacao, and chili peppers spread worldwide. High-calorie potatoes transformed northern European harvests, cassava bolstered West African food security, and sweet potatoes fed booming Ming and Qing China.",
                        primarySourceQuote = "The potato has become the bread of the poor and the shield against famine in cold climates where wheat fails.",
                        primarySourceAuthor = "18th-century European agricultural commentary on Andean Solanum tuberosum",
                        globalContextNote = "In return, horses, cattle, wheat, coffee, and sugarcane crossed westward into the Americas, reshaping Great Plains cultures and plantation economies.",
                        proScholarNote = "Climate researchers estimate that the catastrophic collapse of Indigenous American farming allowed vast forests to regrow across the Americas, measurably dipping atmospheric CO2 during the 'Little Ice Age' around 1610.",
                        mythBust = "Iconic 'traditional' dishes like Italian tomato pasta, spicy Indian chili curries, and Irish potatoes existed for millennia." to "Tomatoes, chili peppers, potatoes, maize, and cacao were all domesticated in the Americas and only entered European, African, and Asian cuisines after 1492."
                    ),
                    StoryCard(
                        id = "era4_col_c3",
                        chapterLabel = "III · First Global Currency",
                        heading = "Potosí Silver & the Manila Galleons",
                        dateStamp = "1571",
                        narrative = "Silver mined under brutal coerced labor at Potosí (Bolivia) and Zacatecas (Mexico) flowed eastward to Europe and westward across the Pacific via Manila Galleons directly to Ming China—creating the first truly planetary trade circuit, tragically intertwined with the transatlantic enslavement of over 12 million Africans.",
                        globalContextNote = "Historian Alfred Crosby coined the term 'Columbian Exchange' in 1972 to show how ecology and biology shaped modern world history as powerfully as kings.",
                        proScholarNote = "Ming China's 'Single Whip' tax reform (requiring taxes paid in silver) created insatiable Asian demand for Potosí silver—meaning Asian fiscal policy directly fueled Atlantic and Pacific commerce."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ConceptMatch(
                        id = "era4_col_q1",
                        prompt = "Match each item of the Columbian Exchange with its hemispheric origin:",
                        pairs = listOf(
                            ConceptPair("co1", "Potatoes, maize & cassava", "Domesticated in the Americas"),
                            ConceptPair("co2", "Horses, wheat & coffee", "Introduced from Afro-Eurasia"),
                            ConceptPair("co3", "Manila Galleons (1571)", "Linked American silver to Asian markets")
                        ),
                        historianExplanation = "Modern global diets—from spicy Sichuan chilies to Italian marinara—are direct legacies of Indigenous American agriculture."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era4_col_q2",
                        prompt = "Why did Afro-Eurasian diseases inflict catastrophic mortality across the Americas after 1492?",
                        excerpt = null,
                        options = listOf(
                            "Indigenous American societies lacked herbal medicine or public sanitation in cities like Tenochtitlan",
                            "Millennia of geographic separation meant Indigenous peoples lacked prior exposure to livestock-borne Old World pathogens, compounded by colonial disruption",
                            "Tropical climates in the Americas prevented European diseases from mutating into milder strains"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Immunological isolation—compounded by colonial displacement, warfare, and forced labor—caused the sharpest demographic crisis in recorded human history.",
                        distractorNudges = mapOf(
                            0 to "Spanish eyewitnesses actually marveled at Tenochtitlan's botanical gardens, aqueducts, and street sanitation—medical ignorance wasn't the driver.",
                            2 to "Smallpox and measles devastated highland Andean and temperate North American populations just as severely as tropical regions."
                        )
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era4_col_q3",
                        prompt = "Order these milestones of early global integration:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("cl1", "Atlantic voyages reconnect the Americas and Afro-Eurasia", "1492"),
                            ChronologyEventItem("cl2", "Andean silver mining expands at Potosí", "1545"),
                            ChronologyEventItem("cl3", "Manila Galleon route completes a continuous Pacific-Atlantic trade loop", "1571")
                        ),
                        historianExplanation = "With the founding of Manila in 1571, every inhabited continent except Australia was linked in continuous annual trade."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Columbian Exchange: Biological and Cultural Consequences of 1492",
                        authorOrInstitution = "Alfred W. Crosby (University of Texas)",
                        note = "Classic environmental history defining the hemispheric biological exchange."
                    ),
                    HistorianSource(
                        title = "1493: Uncovering the New World Columbus Created",
                        authorOrInstitution = "Charles C. Mann · Historical Synthesis",
                        note = "Accessible synthesis of Manila Galleons, global crops, and Atlantic labor."
                    )
                )
            ),
            HistoryLesson(
                id = "era4_asia_maritime",
                eraId = "era_4",
                orderInEra = 3,
                title = "Treasure Fleets & Edo Urban Culture",
                subtitle = "Zheng He's Indian Ocean diplomacy and Japan's flourishing peace",
                region = "East & Southeast Asia",
                dateLabel = "1405 – 1800",
                readMinutes = 3,
                xpReward = 130,
                hookQuestion = "How did Ming China launch wooden ships four times longer than Columbus's Santa María—and why did Edo Japan thrive during two centuries of regulated trade?",
                overviewSummary = "Early modern Asia was no passive backdrop to European voyaging: Ming treasure fleets sailed from Nanjing to East Africa, while Tokugawa Japan built one of the world's largest, most literate cities at Edo.",
                storyCards = listOf(
                    StoryCard(
                        id = "era4_asia_c1",
                        chapterLabel = "I · Indian Ocean Diplomacy",
                        heading = "Admiral Zheng He's Seven Voyages",
                        dateStamp = "1405 – 1433",
                        narrative = "Between 1405 and 1433, Muslim court admiral Zheng He commanded massive Ming Chinese fleets carrying up to 27,000 sailors, diplomats, and physicians across Southeast Asia, Calicut (India), Hormuz, Aden, and Malindi in East Africa—exchanging silk and porcelain for spices, pearls, and even a giraffe.",
                        primarySourceQuote = "We have traversed more than one hundred thousand li of immense water spaces... and behold the distant peoples of the oceans in peace.",
                        primarySourceAuthor = "Zheng He's Changle Stone Tablet Inscription (1431)",
                        globalContextNote = "After 1433, Ming officials redirected treasury funds toward northern frontier defenses and rebuilding the Grand Canal rather than overseas colonies.",
                        proScholarNote = "Historians note Zheng He's voyages were state tribute diplomacy—not colonial conquest—yet the fleets still projected decisive naval force, notably suppressing Palembang piracy and intervening in Sri Lankan succession."
                    ),
                    StoryCard(
                        id = "era4_asia_c2",
                        chapterLabel = "II · Edo Metropolis",
                        heading = "Woodblock Prints, Literacy & Ecological Forestry",
                        dateStamp = "1603 – 1800",
                        narrative = "Following decades of civil war, the Tokugawa shogunate ushered in over 250 years of peace in Japan. Edo (modern Tokyo) swelled past one million residents—larger than London or Paris—powered by high literacy, lending bookstores, Kabuki theater, and Ukiyo-e woodblock prints.",
                        globalContextNote = "Rather than total 'isolation,' Tokugawa Japan maintained active diplomatic and commercial gateways with Korea, the Ryukyu Kingdom, Chinese merchants, and Dutch traders at Nagasaki's Dejima island.",
                        proScholarNote = "The 'sankin-kotai' (alternate attendance) system required regional lords (daimyo) to travel regularly to Edo, inadvertently weaving a national highway network, postal service, and unified commercial market.",
                        mythBust = "Tokugawa Japan sealed itself off completely from the outside world for 250 years ('Sakoku')." to "Historians call the policy 'kaikin' (maritime restrictions): Japan actively conducted trade and diplomacy through four regulated gateways—Nagasaki (Chinese & Dutch), Tsushima (Korea), Satsuma (Ryukyu), and Matsumae (Ainu)."
                    ),
                    StoryCard(
                        id = "era4_asia_c3",
                        chapterLabel = "III · Forest Conservation",
                        heading = "Sustainable Silviculture in Tokugawa Japan",
                        dateStamp = "c. 1680",
                        narrative = "When rapid urban castle-building depleted Japan's mountain timber in the 1600s, Tokugawa administrators pioneered strict reforestation laws, cedar-sapling plantations, and community forestry manuals—turning an ecological crisis into lush regrown forests.",
                        globalContextNote = "Edo's dense recycling networks—for paper, ash, scrap iron, and organic fertilizer—made it one of pre-industrial history's most resource-efficient cities.",
                        proScholarNote = "Environmental historian Conrad Totman contrasts Tokugawa Japan's closed-loop silviculture with contemporary Europe's reliance on overseas colonial timber—proving early ecological policy could avert deforestation."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era4_asia_q1",
                        prompt = "How do modern historians characterize Tokugawa Japan's foreign policy (often oversimplified as 'isolation')?",
                        excerpt = null,
                        options = listOf(
                            "Total closure of all ports and diplomacy with every Asian and European state until 1853",
                            "State-controlled maritime gateways maintaining selective diplomacy and trade with Korea, China, Ryukyu, and the Dutch at Nagasaki",
                            "An aggressive colonial doctrine seizing spice islands across Southeast Asia"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Historians prefer 'maritime restrictions' (kaikin) over total isolation, highlighting vibrant 'Dutch Studies' (Rangaku) and active regional Asian diplomacy.",
                        distractorNudges = mapOf(
                            0 to "The term 'sakoku' (closed country) was actually coined much later—Korea, Ryukyu, China, and Dutch traders at Dejima all engaged in regulated exchange.",
                            2 to "Unlike European chartered companies, Tokugawa shoguns prioritized domestic peace and tightly regulated overseas voyages rather than building overseas colonies."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era4_asia_q2",
                        prompt = "Pair each early modern Asian achievement with its context:",
                        pairs = listOf(
                            ConceptPair("as1", "Zheng He's Fleets (1405–1433)", "Ming diplomatic voyages to India & East Africa"),
                            ConceptPair("as2", "Edo (Tokyo) c. 1720", "Over 1 million residents, woodblocks & high literacy"),
                            ConceptPair("as3", "Dejima, Nagasaki", "Regulated gateway for Dutch & scientific exchange")
                        ),
                        historianExplanation = "Early modern East Asia drove global manufacturing, maritime diplomacy, and urban print culture."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era4_asia_q3",
                        prompt = "Order these East Asian milestones chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ea1", "Zheng He sails Ming treasure fleets into the Indian Ocean", "1405"),
                            ChronologyEventItem("ea2", "Tokugawa Ieyasu establishes the Edo shogunate", "1603"),
                            ChronologyEventItem("ea3", "Tokugawa reforestation & forestry codes restore Japanese mountains", "c. 1680")
                        ),
                        historianExplanation = "Zheng He's voyages preceded the Tokugawa era by two centuries, illustrating Asia's diverse political choices."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Zheng He: China and the Oceans in the Early Ming Dynasty",
                        authorOrInstitution = "Edward L. Dreyer (University of Miami)",
                        note = "Primary archival history of the Ming treasure fleets."
                    ),
                    HistorianSource(
                        title = "The Green Archipelago: Forestry in Pre-Industrial Japan",
                        authorOrInstitution = "Conrad Totman (Yale University)",
                        note = "Environmental history of Tokugawa conservation and urban sustainability."
                    )
                )
            ),
            HistoryLesson(
                id = "era4_enlightenment",
                eraId = "era_4",
                orderInEra = 4,
                title = "Reason, Rights & Atlantic Revolutions",
                subtitle = "Constitutions, salons, and Haiti's universal freedom struggle",
                region = "Atlantic World",
                dateLabel = "1689 – 1804",
                readMinutes = 3,
                xpReward = 130,
                hookQuestion = "How did Enlightenment debates in coffeehouses and Caribbean sugar plantations redefine who counted as a free citizen?",
                overviewSummary = "Across the 18th-century Atlantic world, philosophers challenged divine-right monarchy in favor of popular sovereignty—sparking revolutions in North America, France, Latin America, and Haiti.",
                storyCards = listOf(
                    StoryCard(
                        id = "era4_enl_c1",
                        chapterLabel = "I · New Political Ideas",
                        heading = "Social Contracts & Separation of Powers",
                        dateStamp = "1689 – 1762",
                        narrative = "Thinkers such as John Locke, Montesquieu, Voltaire, and Jean-Jacques Rousseau argued that legitimate governments rest on the consent of the governed rather than royal birthright, and that dividing executive, legislative, and judicial powers guards against tyranny.",
                        globalContextNote = "Women hosted intellectual salons across Paris and London, while Olympe de Gouges (1791) and Mary Wollstonecraft (1792) argued boldly that universal rights must include women.",
                        proScholarNote = "Recent Atlantic historiography highlights that Enlightenment debates were not purely European armchair ideas: Indigenous critiques of European inequality and Caribbean anti-slavery resistance actively pushed thinkers to confront the meaning of natural rights."
                    ),
                    StoryCard(
                        id = "era4_enl_c2",
                        chapterLabel = "II · Revolutionary Constitutions",
                        heading = "Rights Declared—and Tested",
                        dateStamp = "1776 – 1789",
                        narrative = "The American Revolution (1776) and French Revolution (1789) enshrined written bills of rights and representative republics. Yet stark contradictions persisted: both republics initially excluded women from voting and tolerated slavery in their economies.",
                        primarySourceQuote = "Woman is born free and remains equal to man in rights. Social distinctions may be based only on common utility.",
                        primarySourceAuthor = "Olympe de Gouges, Declaration of the Rights of Woman and of the Female Citizen (1791)",
                        globalContextNote = "Across the Spanish Americas, figures like Simón Bolívar and José de San Martín soon drew on Enlightenment and local constitutional traditions to forge independent republics.",
                        proScholarNote = "Olympe de Gouges mirrored the 1789 Declaration article-by-article to prove its contradictions—and was guillotined during the 1793 Terror, illustrating the steep personal risk of demanding truly universal citizenship."
                    ),
                    StoryCard(
                        id = "era4_enl_c3",
                        chapterLabel = "III · Radical Universalism",
                        heading = "The Haitian Revolution (1791–1804)",
                        dateStamp = "1791 – 1804",
                        narrative = "In Saint-Domingue—France's wealthiest Caribbean colony—enslaved Africans led by Toussaint Louverture and Jean-Jacques Dessalines took the promise of universal liberty literally. Overcoming French, Spanish, and British armies, they proclaimed Haiti in 1804: the first independent Black republic and the first nation in the modern Atlantic to abolish slavery permanently.",
                        globalContextNote = "Completing Era IV unlocks Era V: Industrialization to Interconnected Earth (1800 – Present).",
                        proScholarNote = "Historian Michel-Rolph Trouillot noted that Haiti's victory terrified slaveholding empires so deeply that France forced Haiti to pay a crippling 'indemnity' in 1825 for lost plantation property—a debt that burdened Haiti's economy for over a century.",
                        mythBust = "The American and French Revolutions were the only revolutions that truly defined modern universal human rights." to "Both the US and France initially kept slavery intact; it was the Haitian Revolution (1791–1804) that first applied universal emancipation without racial exception."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era4_enl_q1",
                        prompt = "Why did Olympe de Gouges model her 1791 Declaration directly on the National Assembly's 1789 text?",
                        excerpt = "\"Woman is born free and remains equal to man in rights.\"",
                        options = listOf(
                            "To argue that France should return to aristocratic guild privileges under the Bourbon king",
                            "To defend excluding overseas colonies from the French National Assembly's laws",
                            "To expose the hypocrisy of proclaiming 'universal rights' while barring half the population from citizenship"
                        ),
                        correctIndex = 2,
                        historianExplanation = "De Gouges exposed the gap between revolutionary rhetoric of 'universal rights' and laws restricting civic participation, property, and voting to men.",
                        distractorNudges = mapOf(
                            0 to "Her language directly adopts revolutionary rights vocabulary ('born free and equal') to expand civic equality, not restore feudal privilege.",
                            1 to "De Gouges was actually an outspoken abolitionist too—her goal was widening universal rights, not narrowing them."
                        )
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era4_enl_q2",
                        prompt = "Match each 18th-century milestone with its historical breakthrough:",
                        pairs = listOf(
                            ConceptPair("en1", "Montesquieu", "Separation of government powers"),
                            ConceptPair("en2", "Olympe de Gouges (1791)", "Declaration of the Rights of Woman"),
                            ConceptPair("en3", "Haitian Revolution (1804)", "First modern republic founded by freed people")
                        ),
                        historianExplanation = "The Atlantic Revolutions were a connected conversation spanning Paris, Philadelphia, Port-au-Prince, and Caracas."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era4_enl_q3",
                        prompt = "Place these Atlantic Revolution milestones in chronological order:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("er1", "French National Assembly issues Declaration of the Rights of Man", "1789"),
                            ChronologyEventItem("er2", "Olympe de Gouges publishes Declaration of the Rights of Woman", "1791"),
                            ChronologyEventItem("er3", "Haiti declares independence as a free republic", "1804")
                        ),
                        historianExplanation = "Within fifteen turbulent years, revolutionary ideas echoed across both sides of the Atlantic, culminating in Haitian independence."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Avengers of the New World: The Story of the Haitian Revolution",
                        authorOrInstitution = "Laurent Dubois (University of Virginia)",
                        note = "Acclaimed study of Haitian universalism and Atlantic emancipation."
                    ),
                    HistorianSource(
                        title = "The Age of Revolution: 1789–1848",
                        authorOrInstitution = "Eric Hobsbawm",
                        note = "Classic historical framework connecting political and economic revolutions."
                    )
                )
            )
        )
    )
}

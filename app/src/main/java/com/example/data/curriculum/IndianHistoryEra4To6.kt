package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard

object IndianHistoryEra4To6 {

    val era4 = HistoricalEra(
        id = "ind_era4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "The Mughal World, Marathas & European Arrival",
        subtitle = "Silver rupees, Mansabdari governance, Maratha swarajya, and the seismic pivot at Plassey",
        dateRange = "1526 CE – 1757 CE",
        bannerResId = null,
        artifactName = "Standard Silver Rupiya of Sher Shah & Akbar",
        artifactOrigin = "Agra & Delhi Mints · c. 1545–1585 CE",
        artifactDescription = "Struck in 178 grains of pure silver, the standardized Rupiya united Indian taxation and commerce from Kabul to Bengal—and still gives modern India its currency name.",
        lessons = listOf(
            HistoryLesson(
                id = "ind_era4_babur_shershah",
                eraId = "ind_era4",
                orderInEra = 1,
                title = "Gunpowder, Panipat & Sher Shah's Road",
                subtitle = "Matchlocks and field artillery at Panipat, plus the five-year genius who invented the Rupiya",
                region = "Delhi & North India",
                dateLabel = "1526 – 1556 CE",
                readMinutes = 6,
                xpReward = 130,
                hookQuestion = "How did a tiny army of 12,000 defeat 100,000 troops at Panipat—and why did a rival Afghan general who ruled for just five years design the fiscal blueprint the Mughals copied for two centuries?",
                overviewSummary = "In 1526, Babur brought coordinated field artillery and Tulughma flanking tactics to Panipat; soon after, Sher Shah Suri ousted Humayun and built the Grand Trunk Road, standardized silver Rupiya currency, and scientific land-measurement taxation.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_bab_1",
                        chapterLabel = "CHAPTER I · TULUGHMA & CANNON",
                        heading = "Babur at Panipat (1526)",
                        dateStamp = "April 21, 1526",
                        narrative = "On the dusty plain of Panipat north of Delhi, Zahir-ud-din Babur—a Timurid prince from Fergana who kept an astonishingly candid autobiography, the Baburnama—faced Sultan Ibrahim Lodi's vastly larger force. Babur chained 700 wooden supply carts into a fortified barrier with gaps for Ottoman-trained matchlockmen and brass cannons, then swept mounted archers around Lodi's flanks in a pincer maneuver (Tulughma). Gunpowder warfare had permanently changed Indian battlefields.",
                        primarySourceQuote = "Hindustan is a country of few charms... yet its chief excellence is that it is a large country and has masses of gold and silver, and endless skilled workmen of every kind.",
                        primarySourceAuthor = "Emperor Babur · Baburnama (c. 1529)",
                        globalContextNote = "Babur's Mughal Empire rose alongside two other early-modern 'Gunpowder Empires': the Ottoman Empire in Anatolia and the Safavid Empire in Iran.",
                        proScholarNote = "Notice Babur's candor: he missed Central Asian melons yet marveled at India's artisan guilds—revealing how outsiders quickly saw India's unmatched manufacturing base."
                    ),
                    StoryCard(
                        id = "ind_c_bab_2",
                        chapterLabel = "CHAPTER II · FIVE YEARS OF GENIUS",
                        heading = "Sher Shah Suri's Highway and Silver Rupiya",
                        dateStamp = "1540 – 1545 CE",
                        narrative = "Babur's son Humayun was soon outsmarted and driven into Persian exile by a brilliant Bihar-based Afghan commander: Sher Shah Suri. Ruling Delhi for barely five years before dying in a siege explosion, Sher Shah achieved a century's worth of nation-building. He upgraded the 2,500-km Sadak-e-Azam (Grand Trunk Road) from Bengal to Peshawar lined with shade trees and fortified inns (sarais) every 8 km, launched horse-relay mail, struck the uniform silver Rupiya, and issued written land-tax receipts (patta and qabuliyat) protecting peasants from arbitrary extortion.",
                        globalContextNote = "Every rupee coin or note in South Asia today descends directly from Sher Shah Suri's 1542 standardized silver Rupiya.",
                        proScholarNote = "Sher Shah also restored Alauddin Khalji's horse-branding (dagh) and direct measurement of crop yields—creating the exact administrative engine Akbar's finance minister Todar Mal perfected."
                    ),
                    StoryCard(
                        id = "ind_c_bab_3",
                        chapterLabel = "CHAPTER III · THE RETURN",
                        heading = "Humayun's Persian Exile and Restoration",
                        dateStamp = "1540 – 1556 CE",
                        narrative = "Driven out of India, Humayun found refuge at Safavid Shah Tahmasp's court in Iran. When he finally recaptured Delhi in 1555 after the Suri dynasty fractured, he brought back Persian master painters Mir Sayyid Ali and Abd al-Samad—who merged delicate Persian brushwork with Indian color and naturalism to birth the Mughal miniature painting tradition. Months later, Humayun tripped on his library stairs, leaving a 13-year-old boy named Akbar to inherit a fragile realm.",
                        globalContextNote = "Humayun's Tomb in Delhi (commissioned by his widow Bega Begum) pioneered the symmetrical charbagh garden-mausoleum layout that culminated in the Taj Mahal.",
                        proScholarNote = "Early Mughal state formation was never purely military—it was an administrative fusion of Timurid lineage, Persian court culture, and Sher Shah Suri's Indian fiscal infrastructure."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_bab_1",
                        prompt = "Order the founding decades of the Mughal–Suri transition.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("bab_o1", "Babur wins First Battle of Panipat with artillery", "1526 CE"),
                            ChronologyEventItem("bab_o2", "Sher Shah Suri introduces Rupiya & Grand Trunk Road", "1540–1545 CE"),
                            ChronologyEventItem("bab_o3", "Humayun returns to Delhi with Persian miniature masters", "1555 CE")
                        ),
                        historianExplanation = "Military victory at Panipat only became a lasting empire once fused with Sher Shah's highway, currency, and land-revenue reforms."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_bab_2",
                        prompt = "Match each 16th-century innovation to its lasting impact.",
                        pairs = listOf(
                            ConceptPair("bab_m1", "Tulughma", "Flanking cavalry pincer paired with chained cannon carts"),
                            ConceptPair("bab_m2", "Rupiya", "Standardized silver coin unifying imperial trade"),
                            ConceptPair("bab_m3", "Sarais along GT Road", "Roadside inns doubling as postal relays & trade markets")
                        ),
                        historianExplanation = "Logistics, sound money, and safe highways tied northern India's markets together like never before."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_bab_3",
                        prompt = "Why do historians call Sher Shah Suri 'the administrative forerunner of Akbar'?",
                        excerpt = "Sher Shah replaced erratic tribute demands with surveyed fields, cash crop rates, uniform silver coins, and protected trade highways.",
                        options = listOf(
                            "Sher Shah signed a formal dynastic treaty willing his Suri throne directly to Akbar's regent Bairam Khan",
                            "Akbar directly adopted and scaled Sher Shah's land measurement, currency, and highway systems across the Mughal Empire",
                            "Sher Shah pioneered the Mansabdari Zat-and-Sawar cavalry ranks that Akbar later renamed",
                            "Sher Shah built Fatehpur Sikri and established the Ibadat Khana interfaith court that Akbar inherited"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Institutional continuity—not just battlefield conquest—made the Mughal state durable for generations.",
                        distractorNudges = mapOf(
                            0 to "The Suris and Mughals were bitter rivals who fought at Panipat II (1556)—continuity came from copying working institutions, not a dynastic treaty.",
                            2 to "The Mansabdari Zat-and-Sawar hierarchy was Akbar's own later innovation; Sher Shah's blueprint was land survey, silver Rupiya, and sarai highways.",
                            3 to "Fatehpur Sikri and the Ibadat Khana were built by Akbar in the 1570s, three decades after Sher Shah's death."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Baburnama", "Zahir-ud-din Babur (trans. Wheeler Thackston)", "One of world history's most candid royal memoirs."),
                    HistorianSource("The Mughal Empire", "John F. Richards", "Standard Cambridge economic and institutional history of the Mughals.")
                )
            ),
            HistoryLesson(
                id = "ind_era4_akbar",
                eraId = "ind_era4",
                orderInEra = 2,
                title = "Akbar's Architecture of Empire",
                subtitle = "Mansabdari ranks, Todar Mal's Dahsala tax, Rajput alliances, and Sulh-i-Kul",
                region = "Delhi & North India",
                dateLabel = "1556 – 1605 CE",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "How did an emperor who could neither read nor write build one of the richest, most inclusive, and best-administered states of the 16th-century world?",
                overviewSummary = "Across nearly five decades, Akbar transformed a shaky conquest into a subcontinental partnership through the Mansabdari officer system, Raja Todar Mal's ten-year Dahsala revenue survey, Rajput alliances, abolition of jizya, and his universal peace doctrine of Sulh-i-Kul.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_akb_1",
                        chapterLabel = "CHAPTER I · COALITION STATECRAFT",
                        heading = "Mansabdars and the Rajput Partnership",
                        dateStamp = "1562 – 1580 CE",
                        narrative = "Most conquerors tried to rule by crushing local elites. Akbar flipped the script. By marrying into Rajput houses like Amber (without forcing conversion) and appointing brilliant commanders such as Raja Man Singh and Raja Todar Mal to top imperial ranks, he turned proud adversaries into co-owners of the empire. Every noble—Iranian, Turani, Rajput, Afghan, or Indian Muslim—was ranked inside the unified Mansabdari hierarchy (Zat for personal rank, Sawar for cavalry quota) paid via transferable jagir revenue assignments.",
                        globalContextNote = "Akbar ruled simultaneously with Elizabeth I of England, Philip II of Spain, and Ming Emperor Wanli—commanding a population and GDP larger than all of Western Europe combined.",
                        proScholarNote = "Transferring jagirs every few years prevented Mansabdars from turning into hereditary local warlords, keeping supreme loyalty anchored to the throne."
                    ),
                    StoryCard(
                        id = "ind_c_akb_2",
                        chapterLabel = "CHAPTER II · SCIENTIFIC REVENUE",
                        heading = "Todar Mal's Dahsala and the Ain-i-Akbari",
                        dateStamp = "1580 – 1598 CE",
                        narrative = "Working with finance minister Raja Todar Mal, Akbar introduced the Zabti / Dahsala system: bamboo measuring rods linked with iron rings surveyed actual fields, classified soil fertility into four grades, and averaged ten years of crop yields and market prices so peasants knew their predictable cash tax owed in silver rupees—with automatic remissions during drought! Chronicler Abul Fazl compiled the empire's entire statistical atlas in the encyclopedic Ain-i-Akbari.",
                        primarySourceQuote = "No man should be interfered with on account of religion, and anyone is to be allowed to go over to a religion that pleases him.",
                        primarySourceAuthor = "Abul Fazl · Akbarnama & Imperial Decree of Sulh-i-Kul",
                        globalContextNote = "The Ain-i-Akbari documented crop prices, artisan wages, rainfall, and administrative statistics with precision rivaled nowhere else in the 16th century.",
                        proScholarNote = "Though dyslexic and non-literate, Akbar maintained a library of 24,000 manuscripts read aloud to him nightly and sponsored the Maktab Khana translation bureau rendering the Mahabharata (Razmnama) and Ramayana into Persian."
                    ),
                    StoryCard(
                        id = "ind_c_akb_3",
                        chapterLabel = "CHAPTER III · SULH-I-KUL",
                        heading = "Fatehpur Sikri's Hall of Debates",
                        dateStamp = "1575 – 1585 CE",
                        narrative = "In 1564 Akbar abolished the jizya poll tax on non-Muslims and the pilgrimage tax. At his red-sandstone capital Fatehpur Sikri, he built the Ibadat Khana ('House of Worship'), inviting Sunni and Shia jurists, Hindu pandits, Jain acharyas (like Hiravijaya Suri, who convinced Akbar to ban animal slaughter on sacred days), Zoroastrian priests, and Portuguese Jesuit fathers to debate theology until dawn. Out of those debates grew Sulh-i-Kul—'Absolute Peace with All'—making the state a neutral protector of every faith.",
                        globalContextNote = "While 16th-century Europe tore itself apart in bloody Wars of Religion, Akbar's court institutionalized interfaith debate as state policy.",
                        proScholarNote = "Akbar's Din-i-Ilahi (Tauhid-i-Ilahi) was never a forced new religion—it was a tiny spiritual fellowship of around 18 close courtiers pledging ethical discipline and loyalty to Sulh-i-Kul."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_akb_1",
                        prompt = "Sequence the milestones of Akbar's imperial architecture.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("akb_o1", "Akbar abolishes pilgrimage tax & jizya", "1563–1564 CE"),
                            ChronologyEventItem("akb_o2", "Ibadat Khana interfaith debates open at Fatehpur Sikri", "1575 CE"),
                            ChronologyEventItem("akb_o3", "Raja Todar Mal institutes 10-year Dahsala revenue system", "1580 CE")
                        ),
                        historianExplanation = "Akbar paired social inclusion early in his reign with institutional fiscal reform and intellectual pluralism."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_akb_2",
                        prompt = "Pair each Mughal institutional pillar with its function.",
                        pairs = listOf(
                            ConceptPair("akb_m1", "Mansabdari", "Unified rank & cavalry quota for imperial nobles"),
                            ConceptPair("akb_m2", "Dahsala (Zabti)", "Ten-year average crop survey for predictable cash tax"),
                            ConceptPair("akb_m3", "Sulh-i-Kul", "State policy of universal peace across all religions")
                        ),
                        historianExplanation = "Together these three pillars gave Mughal India a century of unmatched administrative stability."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_akb_3",
                        prompt = "Why was paying taxes in cash under Todar Mal's Dahsala system so transformative for India's economy?",
                        excerpt = "Peasants sold a share of their harvest in local qasba towns to obtain silver rupees for the revenue collector.",
                        options = listOf(
                            "It let villagers bypass merchant middlemen entirely by shipping raw grain straight to Delhi's imperial granaries",
                            "It replaced silver coinage with copper token bills backed by the Imperial Bank of Agra",
                            "It monetized rural villages, stimulated town markets, and drew massive inflows of global silver into India",
                            "It shifted the tax burden entirely off agriculture onto coastal European trading factories"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Cash revenue demand knit villages, artisan towns, bankers (sarrafs), and global silver flows into a single dynamic economy.",
                        distractorNudges = mapOf(
                            0 to "Look closely at the excerpt: peasants sold crops in local qasba markets to convert produce into silver coin rather than hauling grain to Delhi.",
                            1 to "Copper token currency was Muhammad bin Tughlaq's failed 14th-century experiment; Dahsala relied on pure silver rupees.",
                            3 to "Land revenue remained the backbone of Mughal state finance—commercializing rural harvests into cash."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Ain-i-Akbari", "Abul Fazl (trans. Blochmann & Jarrett)", "Primary statistical, administrative, and cultural encyclopedia of Akbar's empire."),
                    HistorianSource("Akbar and His India", "Irfan Habib", "Authoritative essays on Mughal agrarian science, technology, and Sulh-i-Kul.")
                )
            ),
            HistoryLesson(
                id = "ind_era4_zenith_crisis",
                eraId = "ind_era4",
                orderInEra = 3,
                title = "Mughal Zenith, Economy & Jagirdari Crisis",
                subtitle = "India as 25% of world GDP, Nur Jahan, the Taj Mahal, and why the Deccan overstretched the empire",
                region = "Delhi & North India",
                dateLabel = "1605 – 1707 CE",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "In 1700, Mughal India produced nearly a quarter of the entire world's manufactured goods—so how did its imperial center unravel within just thirty years after Aurangzeb?",
                overviewSummary = "Under Jahangir (with Empress Nur Jahan), Shah Jahan, and Aurangzeb, Mughal India reached peak architectural splendor and global textile dominance—yet prolonged Deccan wars, a shrinking pool of productive jagirs, and eroding coalition consensus triggered systemic crisis.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_zen_1",
                        chapterLabel = "CHAPTER I · WORKSHOP OF THE WORLD",
                        heading = "Textiles, Nur Jahan, and Shah Jahan's Marble",
                        dateStamp = "1605 – 1658 CE",
                        narrative = "In the 17th century, India was the globe's premier manufacturing workshop—generating roughly 24% of world GDP. Bengali Dhaka muslin ('woven air'), Gujarat chintz, and Coromandel calicoes clothed households from Japan to London, paid for with New World silver. At court, Jahangir's extraordinary Empress Nur Jahan issued royal decrees (farmans), minted coins in her own name, and traded indigo ships, while Shah Jahan raised the white-marble Taj Mahal and built Shahjahanabad (Old Delhi).",
                        primarySourceQuote = "Gold and silver, after circulating in every other quarter of the globe, come at length to be swallowed up, lost in some measure, in Hindoustan.",
                        primarySourceAuthor = "François Bernier · Travels in the Mogul Empire (c. 1665)",
                        globalContextNote = "Indian cottons were so wildly popular in 17th-century England that Parliament passed the Calico Acts to protect British wool weavers from Indian competition.",
                        proScholarNote = "Indigenous banking networks like the Jagat Seths and Hundi bills of exchange let merchants transfer huge sums safely across thousands of kilometers without carrying physical coin."
                    ),
                    StoryCard(
                        id = "ind_c_zen_2",
                        chapterLabel = "CHAPTER II · OVEREXTENSION",
                        heading = "Aurangzeb's 26-Year Deccan Quagmire",
                        dateStamp = "1658 – 1707 CE",
                        narrative = "Emperor Aurangzeb pushed Mughal borders to their widest territorial extent—annexing Bijapur (1686) and Golconda (1687). Yet he spent his final 26 years camped in the Deccan fighting relentless Maratha guerrilla warfare. Simultaneously, his reimposition of jizya (1679), alienation of Rathore Rajputs, and execution of Sikh Guru Tegh Bahadur (1675) fractured the multi-community coalition Akbar had painstakingly built.",
                        globalContextNote = "At the very same time Aurangzeb fought in the Deccan, Louis XIV of France was exhausting his treasury in endless European wars.",
                        proScholarNote = "Historians warn against reducing Mughal decline solely to Aurangzeb's personal piety—institutional economics played an equally decisive role."
                    ),
                    StoryCard(
                        id = "ind_c_zen_3",
                        chapterLabel = "CHAPTER III · THE JAGIRDARI CRUNCH",
                        heading = "Too Many Nobles, Too Few Fertile Fields",
                        dateStamp = "1680 – 1707 CE",
                        narrative = "To win over Deccan nobles during endless wars, Aurangzeb kept granting more and more Mansabdari ranks—until there simply weren't enough productive revenue lands (jagirs) left to pay them all! Faced with shorter tenures and squeezed incomes, jagirdars extracted harsher taxes from peasants, sparking agrarian revolts among Jats, Satnamis, Sikhs, and Marathas. When Aurangzeb died at 88 in 1707, regional governors in Bengal, Awadh, and Hyderabad quickly made themselves autonomous.",
                        primarySourceQuote = "One pomegranate and a hundred sick men—there are far too many claimants for every single jagir.",
                        primarySourceAuthor = "Bhimsen & Mughal Court Saying (late 17th century)",
                        globalContextNote = "Crucially, the 18th century was NOT an economic wasteland: regional successor states like Bengal, Mysore, and Pune remained vibrant commercial centers even as Delhi weakened.",
                        proScholarNote = "This famous debate—Aligarh School (agrarian/jagirdari crisis) vs. Revisionist School (thriving regional commercialization)—forms Era IV's Socratic Thesis Defense!"
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_zen_1",
                        prompt = "Sequence the 17th-century Mughal peak and crisis.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("zen_o1", "Empress Nur Jahan co-governs beside Jahangir", "1611–1627 CE"),
                            ChronologyEventItem("zen_o2", "Shah Jahan completes the Taj Mahal at Agra", "1648 CE"),
                            ChronologyEventItem("zen_o3", "Aurangzeb annexes Bijapur & Golconda amidst Deccan wars", "1686–1687 CE")
                        ),
                        historianExplanation = "Territorial expansion reached its maximum just as fiscal and political overstretch cracked the imperial core."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_zen_2",
                        prompt = "Match each 17th-century economic term to its meaning.",
                        pairs = listOf(
                            ConceptPair("zen_m1", "Hundi", "Indigenous bill of exchange enabling cashless long-distance credit"),
                            ConceptPair("zen_m2", "Jagirdari Crisis", "Shortage of fertile revenue lands to pay expanding nobles"),
                            ConceptPair("zen_m3", "Dhaka Muslin", "Ultra-fine Bengali cotton driving India's global export surplus")
                        ),
                        historianExplanation = "Understanding India's financial sophistication and fiscal bottlenecks explains both Mughal wealth and imperial fragmentation."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_zen_3",
                        prompt = "Why did European traveler François Bernier call India a 'sink' for the world's gold and silver?",
                        excerpt = "European merchants found few Western goods Indians wanted to buy, so they had to pay for spices and textiles in precious bullion.",
                        options = listOf(
                            "Mughal customs law required European companies to deposit half their ships' bullion as a permanent bond at Surat",
                            "European silver mines produced metal too impure for Amsterdam's banks, so merchants offloaded it in Asian ports",
                            "India lacked domestic iron and timber, forcing emperors to melt imported bullion into royal artillery",
                            "India's textiles, spices, and crafts outcompeted European goods, creating a massive global trade surplus paid in bullion"
                        ),
                        correctIndex = 3,
                        historianExplanation = "Until British colonial rule inverted trade flows in the late 18th century, India was the magnet of global precious metals.",
                        distractorNudges = mapOf(
                            0 to "Bullion flowed in because of market demand, not a mandatory 50% customs deposit—European woolens simply couldn't compete in India.",
                            1 to "New World silver from Potosí and Mexico was prized worldwide; Europe exported it to India out of trade necessity, not low quality.",
                            2 to "India had abundant iron and timber—its trade surplus came from unmatched textile and spice manufacturing."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Agrarian System of Mughal India", "Irfan Habib", "Classic economic analysis of the Jagirdari and agrarian crisis."),
                    HistorianSource("Empress: The Astonishing Reign of Nur Jahan", "Ruby Lal", "Groundbreaking biographical recovery of Nur Jahan's sovereignty.")
                )
            ),
            HistoryLesson(
                id = "ind_era4_maratha_sikh",
                eraId = "ind_era4",
                orderInEra = 4,
                title = "Shivaji, The Marathas & Regional Powers",
                subtitle = "Hill-fort swarajya, Peshwa expansion, the Sikh Khalsa, and Mysore's rocket pioneers",
                region = "Western Deccan & Maharashtra",
                dateLabel = "1650 – 1761 CE",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "As Delhi's grip loosened, which Indian powers stepped forward to reshape the subcontinent from the Sahyadri forts to Punjab and Mysore?",
                overviewSummary = "Chhatrapati Shivaji pioneered mobile hill-fort warfare, a Maratha navy, and Ashtapradhan governance; under the Peshwas, the Maratha Confederacy became India's dominant power alongside the Sikh Misls, Mysorean modernizers, and autonomous Bengal and Awadh.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_mar_1",
                        chapterLabel = "CHAPTER I · SWARAJYA IN THE SAHYADRIS",
                        heading = "Chhatrapati Shivaji's Hill Forts and Navy",
                        dateStamp = "1646 – 1680 CE",
                        narrative = "Raised in the rugged Western Ghats of Maharashtra, Shivaji Bhonsle turned geography into an asymmetric superpower. Using light, fast cavalry (Bargirs and Silahdars) striking from over 300 mountain forts (Ganimi Kava guerrilla warfare), he outmaneuvered vast imperial armies—and foreseeing European sea power, built India's strongest indigenous coastal navy at Sindhudurg and Vijaydurg! Crowned Chhatrapati at Raigad in 1674, he governed via an eight-minister council (Ashtapradhan), paid soldiers in cash, protected peasants, and strictly ordered respect for mosques and women during campaigns.",
                        primarySourceQuote = "A ruler who possesses a strong navy commands the sea; without sea power, coastal kingdoms remain forever vulnerable.",
                        primarySourceAuthor = "Ramachandrapant Amatya · Ajnapatra (Maratha Statecraft Treatise, 1715)",
                        globalContextNote = "Shivaji's coastal admiral Kanhoji Angre later defied British, Dutch, and Portuguese warships along the Konkan coast for decades.",
                        proScholarNote = "Shivaji funded Swarajya through surveyed land taxes inside core lands and two external levies—Chauth (25% protection tribute) and Sardeshmukhi (10%)—on neighboring territories."
                    ),
                    StoryCard(
                        id = "ind_c_mar_2",
                        chapterLabel = "CHAPTER II · FROM ATTTOCK TO CUTTACK",
                        heading = "Peshwa Expansion and Panipat (1761)",
                        dateStamp = "1720 – 1761 CE",
                        narrative = "Under dynamic Peshwas like Baji Rao I—who famously declared 'Strike the trunk of the withering tree, and the branches will fall of themselves'—the Maratha Confederacy (Gaekwads of Baroda, Holkars of Indore, Scindias of Gwalior, Bhonsles of Nagpur) carried its saffron banner from Odisha to Attock in Punjab. Yet in 1761, stretched far from supply lines and lacking northern allies, the Marathas suffered a devastating defeat against Afghan invader Ahmad Shah Abdali at the Third Battle of Panipat—leaving no single power strong enough to block the rising British East India Company.",
                        globalContextNote = "The Third Battle of Panipat (1761) occurred during the global Seven Years' War—the exact decade Britain was defeating France from Canada to Bengal.",
                        proScholarNote = "Far from disappearing after 1761, the Marathas recovered within ten years under Peshwa Madhavrao I and Mahadji Scindia, remaining Britain's toughest Indian rival until 1818."
                    ),
                    StoryCard(
                        id = "ind_c_mar_3",
                        chapterLabel = "CHAPTER III · PUNJAB & MYSORE",
                        heading = "The Sikh Khalsa and Tipu Sultan's Rockets",
                        dateStamp = "1699 – 1799 CE",
                        narrative = "Meanwhile, in 1699 at Anandpur Sahib, Guru Gobind Singh forged the Khalsa—a casteless brotherhood and sisterhood of saint-soldiers defending freedom of conscience—laying the foundation for Maharaja Ranjit Singh's formidable secular Punjab kingdom. Far to the south in Mysore, Hyder Ali and his son Tipu Sultan modernized their army, traded silk with France and Arabia, and unleashed iron-cased Mysorean war rockets that terrified British redcoats—later inspiring William Congreve's British rockets and the 'rockets' red glare' of the U.S. anthem!",
                        globalContextNote = "Mysorean iron-cylinder rockets achieved ranges over two kilometers—far ahead of contemporary European artillery rockets.",
                        proScholarNote = "Eighteenth-century India was not 'collapsing into chaos'—it was a dynamic arena of modernizing regional states competing right as European joint-stock armies intervened."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_mar_1",
                        prompt = "Sequence these pivotal 17th- and 18th-century milestones.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("mar_o1", "Shivaji crowned Chhatrapati at Raigad Fort", "1674 CE"),
                            ChronologyEventItem("mar_o2", "Guru Gobind Singh establishes the Sikh Khalsa", "1699 CE"),
                            ChronologyEventItem("mar_o3", "Third Battle of Panipat weakens Maratha hegemony", "1761 CE")
                        ),
                        historianExplanation = "Maratha and Sikh state-building reshaped post-Mughal India, while the catastrophe of Panipat created a fateful opening for the British Company."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_mar_2",
                        prompt = "Match each regional power with its hallmark innovation.",
                        pairs = listOf(
                            ConceptPair("mar_m1", "Shivaji's Swarajya", "Ashtapradhan ministers, hill forts & Konkan navy"),
                            ConceptPair("mar_m2", "Sikh Khalsa", "Egalitarian saint-soldier commonwealth in Punjab"),
                            ConceptPair("mar_m3", "Tipu Sultan's Mysore", "Iron-cased war rockets & state silk commerce")
                        ),
                        historianExplanation = "Indigenous 18th-century states actively innovated in administration, naval defense, and military technology."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_mar_3",
                        prompt = "Why did the Third Battle of Panipat (1761) prove so consequential even though Ahmad Shah Abdali returned to Afghanistan afterward?",
                        excerpt = "As historians quipped, Panipat did not decide who WOULD rule India—it decided who would NOT immediately unite it.",
                        options = listOf(
                            "It halted Maratha pan-Indian consolidation at the exact moment the British East India Company was entrenching itself in Bengal",
                            "It permanently dissolved the Peshwa office in Pune and ended Maratha rule across Maharashtra",
                            "It forged a lasting military alliance between Ahmad Shah Abdali and the British Company in Calcutta",
                            "It restored full centralized Mughal sovereignty from Kabul to Mysore under Shah Alam II"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Panipat drained Maratha leadership at a critical juncture, giving the British Company breathing room to turn Bengal into an imperial launchpad.",
                        distractorNudges = mapOf(
                            1 to "The Marathas actually rebounded within a decade under Peshwa Madhavrao I and Mahadji Scindia—Panipat delayed pan-Indian unity rather than erasing Maharashtra.",
                            2 to "Abdali withdrew to Kandahar after Panipat; he never allied with Calcutta to govern India.",
                            3 to "Shah Alam II remained politically weak and was soon forced to grant Bengal's Diwani to the East India Company in 1765."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The New Cambridge History of India: The Marathas", "Stewart Gordon", "Crisp institutional and military study of Shivaji and the Peshwa confederacy."),
                    HistorianSource("A History of the Sikhs", "Khushwant Singh", "Lively, thorough chronicle from Guru Nanak through the Khalsa and Ranjit Singh.")
                )
            ),
            HistoryLesson(
                id = "ind_era4_companies",
                eraId = "ind_era4",
                orderInEra = 5,
                title = "European Companies & The Road to Plassey",
                subtitle = "From Vasco da Gama's 1498 spice ships to a private corporation seizing Bengal's treasury",
                region = "Bengal, East & Maritime",
                dateLabel = "1498 – 1757 CE",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "How did a London-based joint-stock trading company—which arrived begging Mughal emperors for modest warehouse permits—end up conquering one of the richest provinces on Earth?",
                overviewSummary = "Beginning with Portuguese sea passes (cartaz) in 1498 and followed by Dutch, English, and French joint-stock companies, European rivalry merged with Bengal court conspiracies at Plassey (1757) and Buxar (1764)—turning a merchant firm into India's tax-collecting ruler.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_com_1",
                        chapterLabel = "CHAPTER I · ARMED MERCHANTS",
                        heading = "Portuguese Cartaz to Joint-Stock Factories",
                        dateStamp = "1498 – 1690 CE",
                        narrative = "When Vasco da Gama anchored off Calicut in 1498 seeking Malabar pepper, Indian Ocean trade had been largely open and unarmed. The Portuguese introduced cannon-armed caravels and the cartaz—a forced sea-pass toll—seizing Goa in 1510. Soon, far wealthier corporate rivals arrived: the Dutch VOC (1602), the English East India Company (1600), and the French Company (1664). For a full century they operated humbly as tenants inside fortified trading warehouses ('factories') at Surat, Madras, Bombay, and Calcutta.",
                        globalContextNote = "In 1741, Travancore's King Marthanda Varma crushed the Dutch VOC at the Battle of Colachel—the first major Asian battlefield defeat of a European colonial power!",
                        proScholarNote = "Notice the structural asymmetry: European firms had corporate charters allowing them to raise private armies, mint coin, and borrow cheaply in Amsterdam and London financial markets."
                    ),
                    StoryCard(
                        id = "ind_c_com_2",
                        chapterLabel = "CHAPTER II · CONSPIRACY IN MANGO GROVES",
                        heading = "Plassey (1757): The Bought Battle",
                        dateStamp = "June 23, 1757",
                        narrative = "Bengal in 1756 was India's wealthiest province, generating huge textile exports. When young Nawab Siraj-ud-Daulah objected to British merchants abusing duty-free passes (dastaks) and fortifying Calcutta without permission, war broke out. Yet the famous Battle of Plassey was barely a battle at all: Robert Clive secretly conspired with Bengal's richest bankers (the Jagat Seths) and Siraj's commander Mir Jafar, who stood idle with most of the Nawab's army while rain soaked Siraj's gunpowder. In a single afternoon, a private London company installed a puppet Nawab.",
                        primarySourceQuote = "I stand astonished at my own moderation.",
                        primarySourceAuthor = "Robert Clive · Parliamentary testimony on his vast personal plunder from Bengal's treasury",
                        globalContextNote = "Bengal's treasury instantly funded British armies against France in the Seven Years' War and reshaped global finance.",
                        proScholarNote = "Plassey proved that Indian bankers and disaffected courtiers initially thought they were merely replacing an unpopular Nawab—never imagining a trading company would seize sovereignty itself."
                    ),
                    StoryCard(
                        id = "ind_c_com_3",
                        chapterLabel = "CHAPTER III · THE DIWANI PIVOT",
                        heading = "Buxar (1764) and the Corporate Tax Collector",
                        dateStamp = "1764 – 1765 CE",
                        narrative = "Seven years later, the real military turning point arrived at the Battle of Buxar (1764), where disciplined Company sepoys defeated the combined armies of Bengal (Mir Qasim), Awadh (Shuja-ud-Daula), and the Mughal Emperor Shah Alam II. Under the Treaty of Allahabad (1765), the Company won the Diwani—the legal right to collect all land taxes of Bengal, Bihar, and Odisha. Suddenly, Britain no longer needed to ship silver to buy Indian goods: it bought Indian textiles using Indian peasants' own taxes!",
                        globalContextNote = "Within five years of the Company's unchecked tax extraction, the catastrophic Bengal Famine of 1770 killed roughly one-third of Bengal's population.",
                        proScholarNote = "Historian William Dalrymple calls the East India Company's takeover of Bengal the supreme corporate coup in world history—forcing Parliament to pass the Regulating Act of 1773."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_com_1",
                        prompt = "Trace the exact chain from maritime arrival to corporate empire.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("com_o1", "Vasco da Gama lands at Calicut", "1498 CE"),
                            ChronologyEventItem("com_o2", "Clive's conspiracy wins Battle of Plassey", "1757 CE"),
                            ChronologyEventItem("com_o3", "Battle of Buxar & Treaty of Allahabad grant Diwani", "1764–1765 CE")
                        ),
                        historianExplanation = "Plassey gave the Company political leverage in Bengal, while Buxar and the Diwani transformed it into a self-financing colonial state."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_com_2",
                        prompt = "Match each colonial turning point or term with its significance.",
                        pairs = listOf(
                            ConceptPair("com_m1", "Dastak", "Duty-free trade permit abused by private Company agents"),
                            ConceptPair("com_m2", "Diwani (1765)", "Right to collect Bengal, Bihar & Odisha land revenue"),
                            ConceptPair("com_m3", "Battle of Colachel (1741)", "Travancore's victory ending Dutch power in Kerala")
                        ),
                        historianExplanation = "Colonial conquest was neither instant nor inevitable—it hinged on fiscal privileges, Indian rivalries, and corporate military finance."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_com_3",
                        prompt = "Why did winning the Diwani of Bengal in 1765 completely invert India's centuries-old trade balance?",
                        excerpt = "Before 1765, the East India Company shipped tons of silver bullion from London to buy Indian textiles. After 1765, silver imports stopped.",
                        options = listOf(
                            "Parliament prohibited the export of silver from Britain under the Regulating Act of 1765",
                            "The Company used Bengal's own land-tax revenue to purchase Indian exports for Britain, draining wealth outward instead of bringing bullion in",
                            "Bengali weavers switched to accepting British woolen broadcloth in direct barter for Dhaka muslin",
                            "The Jagat Seth banking house forgave all Company debts in exchange for a monopoly on opium shipping"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Self-funded colonial extraction ended millennia of bullion inflows into India and bankrolled Britain's conquest of the rest of the subcontinent.",
                        distractorNudges = mapOf(
                            0 to "The Regulating Act came later (1773) and didn't cause the silver halt—the Company stopped shipping silver because it now collected Bengal's land taxes.",
                            2 to "British woolens still didn't sell in tropical Bengal; what changed was who paid for the cotton and silk.",
                            3 to "The Jagat Seths actually lost their financial autonomy once the Company took direct control of Bengal's treasury."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Anarchy: The Relentless Rise of the East India Company", "William Dalrymple", "Riveting narrative of Plassey, Buxar, and corporate imperialism."),
                    HistorianSource("From Plassey to Partition", "Sekhar Bandyopadhyay", "Balanced, crystal-clear university history of modern India.")
                )
            )
        )
    )

    val era5 = HistoricalEra(
        id = "ind_era5",
        romanNumeral = "V",
        orderIndex = 5,
        title = "Colonial Transformation, 1857 & The Freedom Struggle",
        subtitle = "The Economic Drain, the Great Uprising, social reformers, Satyagraha, and midnight sovereignty",
        dateRange = "1757 CE – 1947 CE",
        bannerResId = null,
        artifactName = "Wooden Charkha Spinning Wheel of Sabarmati",
        artifactOrigin = "Ahmedabad · c. 1920–1930 CE",
        artifactDescription = "A humble hand-cranked wooden wheel turned into an unmistakable emblem of economic self-reliance (Swadeshi), peasant dignity, and mass non-violent defiance.",
        lessons = listOf(
            HistoryLesson(
                id = "ind_era5_company_raj",
                eraId = "ind_era5",
                orderInEra = 1,
                title = "Land, Railways & The Economic Drain",
                subtitle = "Permanent Settlement, deindustrialization, Dadabhai Naoroji's math, and tribal uprisings",
                region = "Bengal & Bihar",
                dateLabel = "1757 – 1857 CE",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "How did Britain turn the world's largest exporter of finished textiles into a raw-material colony—and how did Indian economists prove the 'Drain of Wealth' using Britain's own ledgers?",
                overviewSummary = "Through Subsidiary Alliances, Doctrine of Lapse, and rigid land-tax regimes (Permanent Settlement, Ryotwari, Mahalwari), the Company Raj deindustrialized Indian weaving, built railways designed for raw-cotton extraction, and provoked widespread peasant and Adivasi resistance.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_raj_1",
                        chapterLabel = "CHAPTER I · LAND AS COMMODITY",
                        heading = "Permanent Settlement, Ryotwari, and Rural Debt",
                        dateStamp = "1793 – 1833 CE",
                        narrative = "For centuries, Indian land tax adjusted flexibly when monsoons failed. The British changed the rules completely: in Bengal (1793), Cornwallis's Permanent Settlement turned tax collectors (Zamindars) into private landlords who lost their estates at sunset if fixed cash taxes weren't paid! In Madras and Bombay, Ryotwari taxed individual peasants directly at punishing rates, while Mahalwari taxed whole northern villages. When harvests failed, peasants fell into lifelong moneylender debt and recurrent famines.",
                        globalContextNote = "At the very same moment, British tariff walls hit Indian handloom cloth with 70–80% duties while flooding Indian bazaars with duty-free Lancashire mill cloth.",
                        proScholarNote = "Between 1750 and 1900, India's share of global manufacturing output plunged from nearly 25% to under 2%—a dramatic structural reversal historians call colonial deindustrialization."
                    ),
                    StoryCard(
                        id = "ind_c_raj_2",
                        chapterLabel = "CHAPTER II · THE DRAIN THEORY",
                        heading = "Dadabhai Naoroji Audits the Empire",
                        dateStamp = "1867 – 1901 CE",
                        narrative = "Colonial officials claimed railways and English law were 'modernizing' India. Yet Indian economist Dadabhai Naoroji—the 'Grand Old Man of India' and first Indian elected to the British Parliament—cracked open Britain's own Treasury tables in Poverty and Un-British Rule in India. He proved that railway loans guaranteed 5% returns to London investors out of Indian taxes, railway lines ran straight from cotton and wheat districts to export ports rather than linking Indian factories, and massive 'Home Charges' drained billions out of India every decade.",
                        primarySourceQuote = "The drain consists of two elements: first, that arising from the remittances by European officials of their savings; and second, the unrequited export surplus paid out of Indian revenues.",
                        primarySourceAuthor = "Dadabhai Naoroji · Poverty and Un-British Rule in India (1901)",
                        globalContextNote = "Naoroji's Drain Theory gave India's early freedom movement a devastating, data-backed economic critique that imperial apologists could not dismiss.",
                        proScholarNote = "Alongside Naoroji, R. C. Dutt's Economic History of India documented how forced indigo, opium, and raw-cotton commercialization eroded local food-grain reserves."
                    ),
                    StoryCard(
                        id = "ind_c_raj_3",
                        chapterLabel = "CHAPTER III · FORGOTTEN REBELLIONS",
                        heading = "Santhal Hul, Birsa Munda, and Peasant Defiance",
                        dateStamp = "1770 – 1900 CE",
                        narrative = "Long before 1857, ordinary Indians fought back. In 1855, brothers Sidhu and Kanhu Murmu led tens of thousands of Adivasi Santhals in the Santhal Hul against forest dispossession, moneylenders, and railway contractors across Jharkhand and Bengal. Earlier came the Paika Rebellion of Odisha (1817) and Malabar's Pazhassi Raja; later came the Bengal Indigo Revolt (1859) and Birsa Munda's Ulgulan (1899). Resistance was never confined to palaces—it began in fields and forests.",
                        globalContextNote = "The Santhal uprising forced the colonial state to create a protected Santhal Parganas tenancy district—showing grassroots protest could bend imperial policy.",
                        proScholarNote = "Subaltern Studies historians (like Ranajit Guha) recovered these peasant and tribal movements as politically conscious struggles, not 'spontaneous riots.'"
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_raj_1",
                        prompt = "Sequence these milestones of Company economic transformation.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("raj_o1", "Cornwallis introduces Permanent Settlement in Bengal", "1793 CE"),
                            ChronologyEventItem("raj_o2", "First Indian passenger railway opens (Bombay–Thane)", "1853 CE"),
                            ChronologyEventItem("raj_o3", "Sidhu & Kanhu lead the Adivasi Santhal Hul", "1855 CE")
                        ),
                        historianExplanation = "Revenue extraction, infrastructure geared to export, and tribal dispossession all converged in the decades preceding 1857."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_raj_2",
                        prompt = "Match each colonial revenue or economic concept to its mechanism.",
                        pairs = listOf(
                            ConceptPair("raj_m1", "Permanent Settlement", "Fixed Zamindar cash tax with strict Sunset Law"),
                            ConceptPair("raj_m2", "Drain of Wealth", "Naoroji's proof of unrequited capital transfer to Britain"),
                            ConceptPair("raj_m3", "Subsidiary Alliance", "Princely states paid for British troops stationed inside them")
                        ),
                        historianExplanation = "Political annexation and fiscal architecture worked hand-in-glove to finance British rule with Indian resources."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_raj_3",
                        prompt = "Why did early Indian nationalists argue that colonial railways were NOT primarily built for Indian industrial growth?",
                        excerpt = "Freight tariffs charged far less to haul raw cotton to Bombay port than to move finished cloth between two inland Indian cities.",
                        options = listOf(
                            "Railway companies refused to hire Indian stationmasters or ticket collectors anywhere outside Calcutta",
                            "Track gauges were intentionally varied in every district so Indian passengers could never cross provincial borders",
                            "Guaranteed profits went to British investors, locomotives were imported from Britain, and routes prioritized troop movement and raw-material export",
                            "Rail lines were funded exclusively by British parliamentary grants rather than Indian tax revenues"
                        ),
                        correctIndex = 2,
                        historianExplanation = "While railways unintentionally helped knit Indian nationalists together later, their financial and geographical design originally served imperial extraction.",
                        distractorNudges = mapOf(
                            0 to "Indians were hired in lower railway grades; Naoroji's critique targeted capital drain, imported machinery, and port-bound freight pricing.",
                            1 to "Gauge variations came from cost-cutting on branch lines, not a ban on passenger travel—notice the freight-tariff evidence in the excerpt.",
                            3 to "Quite the opposite! Indian taxpayers guaranteed a 5% annual return to private London railway investors even when lines ran at a loss."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Poverty and Un-British Rule in India", "Dadabhai Naoroji", "Foundational primary economic audit of British colonial rule."),
                    HistorianSource("India's Struggle for Independence", "Bipan Chandra et al.", "Comprehensive analysis of colonial economics and early popular resistance.")
                )
            ),
            HistoryLesson(
                id = "ind_era5_1857",
                eraId = "ind_era5",
                orderInEra = 2,
                title = "The Great Uprising of 1857",
                subtitle = "Meerut's spark, Rani Lakshmibai, Begum Hazrat Mahal, and the end of Company rule",
                region = "Indo-Gangetic Plains",
                dateLabel = "1857 – 1858 CE",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "Was 1857 merely a 'Sepoy Mutiny' over rifle cartridges—or a sweeping civil and military earthquake that ended East India Company rule forever?",
                overviewSummary = "Triggered by greased Enfield cartridges at Barrackpore and Meerut, the 1857 Uprising united sepoys, dispossessed rulers like Rani Lakshmibai and Begum Hazrat Mahal, and angry Awadh peasants—shaking British rule to its core before Crown takeover in 1858.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_1857_1",
                        chapterLabel = "CHAPTER I · MORE THAN A CARTRIDGE",
                        heading = "Meerut to Delhi's Red Fort",
                        dateStamp = "May 10–11, 1857",
                        narrative = "New Enfield rifles required soldiers to bite paper cartridges widely rumored to be greased with cow and pig tallow—deeply offending both Hindu and Muslim sepoys. Yet cartridges were only the match tossed onto a powder keg packed with decades of peasant debt, Dalhousie's annexation of Awadh (1856), and humiliated soldier pay. After Mangal Pandey's defiance at Barrackpore, Meerut sepoys revolted on May 10, 1857, rode overnight to Delhi, and proclaimed aging Mughal poet-emperor Bahadur Shah Zafar as symbolic Emperor of Hindustan.",
                        primarySourceQuote = "Both Hindus and Muslims are being ruined under the tyranny and oppression of the treacherous English... rise up together for your faith and livelihood.",
                        primarySourceAuthor = "The Azamgarh Proclamation · Rebel Manifesto (August 1857)",
                        globalContextNote = "The Azamgarh Proclamation reveals sophisticated rebel appeals to artisans, merchants, landlords, and public servants—far beyond a narrow barracks protest.",
                        proScholarNote = "Notice how Hindus and Muslims marched side by side throughout 1857, with Bahadur Shah Zafar even banning cow slaughter inside Delhi during Eid to preserve unity."
                    ),
                    StoryCard(
                        id = "ind_c_1857_2",
                        chapterLabel = "CHAPTER II · COURAGE ACROSS THE PLAINS",
                        heading = "Rani Lakshmibai, Begum Hazrat Mahal & Kunwar Singh",
                        dateStamp = "1857 – 1858 CE",
                        narrative = "Across northern and central India, unforgettable leaders took command: Rani Lakshmibai of Jhansi—whose kingdom was seized under the Doctrine of Lapse—fought heroically on horseback to her death near Gwalior; Begum Hazrat Mahal organized Lucknow's long defense of Awadh; 80-year-old Kunwar Singh waged brilliant mobile warfare across Bihar; and Tatya Tope alongside Nana Saheb defied British columns for months. Yet vast regions like Punjab, Bengal, and South India stayed largely quiet, and British telegraph lines plus superior reinforcements slowly turned the tide.",
                        globalContextNote = "British general Hugh Rose admitted after Jhansi and Gwalior that Rani Lakshmibai was 'the bravest and best military leader of the rebels.'",
                        proScholarNote = "The Uprising's limits were structural: rebels lacked unified central command, modern telegraph networks, and a shared post-colonial constitutional vision."
                    ),
                    StoryCard(
                        id = "ind_c_1857_3",
                        chapterLabel = "CHAPTER III · THE 1858 WATERSHED",
                        heading = "Queen Victoria's Proclamation and 'Divide & Rule'",
                        dateStamp = "November 1, 1858",
                        narrative = "After brutal reprisals, Britain realized a private trading firm could no longer hold India. The Government of India Act (1858) abolished the East India Company and transferred India directly to the British Crown under a Viceroy. Queen Victoria promised to stop annexing princely states and avoid religious interference—yet privately, the Peel Commission reorganized the army along invented 'martial race' and communal lines, deliberately deepening caste and religious divisions to prevent another united uprising.",
                        globalContextNote = "1857 remains a classic Rashomon event in historiography: British officials called it a 'Sepoy Mutiny', V. D. Savarkar hailed it as the 'First War of Independence', and R. C. Majumdar called it a complex blend of regional uprisings.",
                        proScholarNote = "Studying 1857 through multiple lenses teaches why the exact same historical event acquires different labels depending on who holds power and what evidence they foreground."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_1857_1",
                        prompt = "Sequence the key events of the 1857–1858 watershed.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("r57_o1", "Annexation of Awadh inflames sepoy & peasant anger", "1856 CE"),
                            ChronologyEventItem("r57_o2", "Meerut sepoys march to Delhi; Azamgarh Proclamation", "May–Aug 1857"),
                            ChronologyEventItem("r57_o3", "Government of India Act transfers rule to British Crown", "1858 CE")
                        ),
                        historianExplanation = "Deep structural grievances erupted in 1857 and forced Britain to dismantle the East India Company completely."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_1857_2",
                        prompt = "Match each 1857 leader with their theater of resistance.",
                        pairs = listOf(
                            ConceptPair("r57_m1", "Rani Lakshmibai", "Jhansi & Gwalior"),
                            ConceptPair("r57_m2", "Begum Hazrat Mahal", "Lucknow & Awadh"),
                            ConceptPair("r57_m3", "Kunwar Singh", "Jagdishpur & Bihar")
                        ),
                        historianExplanation = "The uprising drew leadership from women rulers, octogenarian landlords, dispossessed princes, and ordinary peasant-soldiers."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_1857_3",
                        prompt = "Why does the Azamgarh Proclamation (August 1857) disprove the claim that 1857 was purely a narrow military mutiny?",
                        excerpt = "Its five sections explicitly address zamindars, merchants, public servants, weavers/artisans, and scholars ruined by British tariffs and policies.",
                        options = listOf(
                            "It was drafted by elected village panchayats across Madras and Bombay before the Meerut uprising began",
                            "It promised to establish a parliamentary republic modeled on the 1789 French Constitution",
                            "It demanded that the East India Company double sepoy pensions while leaving colonial tariffs intact",
                            "It shows rebels articulated broad economic and civic grievances uniting civilians and soldiers alike"
                        ),
                        correctIndex = 3,
                        historianExplanation = "Primary rebel documents demonstrate how military mutiny swiftly fused with widespread civilian economic revolt, especially in Awadh.",
                        distractorNudges = mapOf(
                            0 to "The proclamation came from the Awadh/northern rebel camp in August 1857—Madras and Bombay remained largely quiet during the uprising.",
                            1 to "Rebels rallied around the symbolic authority of Emperor Bahadur Shah Zafar rather than a French-style republic.",
                            2 to "Re-read the excerpt: it explicitly protested colonial tariffs ruining weavers, merchants, and landlords—not just military pay."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Last Mughal", "William Dalrymple", "Draws on previously untranslated Urdu Mutiny Papers from 1857 Delhi."),
                    HistorianSource("The Peasant and the Raj", "Eric Stokes", "Classic agrarian study of why specific regions joined or abstained in 1857.")
                )
            ),
            HistoryLesson(
                id = "ind_era5_reform_inc",
                eraId = "ind_era5",
                orderInEra = 3,
                title = "Social Reform & Early Nationalism",
                subtitle = "Savitribai Phule's schools, Raja Ram Mohan Roy, the INC, and the 1905 Swadeshi storm",
                region = "Bengal & Bihar",
                dateLabel = "1828 – 1915 CE",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "Before demanding freedom from Britain, why did India's boldest 19th-century pioneers first launch a revolution against caste oppression, child marriage, and women's exclusion at home?",
                overviewSummary = "From Raja Ram Mohan Roy, Ishwar Chandra Vidyasagar, Jyotirao and Savitribai Phule, and Sir Syed Ahmad Khan to the founding of the Indian National Congress (1885) and the 1905 Swadeshi Boycott, Indian thinkers forged both social conscience and modern political nationalism.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_ref_1",
                        chapterLabel = "CHAPTER I · CONSCIENCE BEFORE POWER",
                        heading = "Ram Mohan Roy, Vidyasagar & Savitribai Phule",
                        dateStamp = "1828 – 1873 CE",
                        narrative = "Nineteenth-century India experienced a blazing intellectual awakening. In Bengal, Raja Ram Mohan Roy founded the Brahmo Samaj (1828) and campaigned relentlessly to outlaw sati (1829), while Ishwar Chandra Vidyasagar used ancient texts to champion the Widow Remarriage Act (1856). In Pune, Jyotirao and Savitribai Phule—carrying a spare sari in her bag because orthodox hecklers threw mud at her on her walk to class—opened India's first modern girls' school in 1848 and founded Satyashodhak Samaj to dismantle caste privilege!",
                        primarySourceQuote = "Go, get education; be self-reliant, be industrious; work—gather wisdom and riches; all gets lost without knowledge.",
                        primarySourceAuthor = "Savitribai Phule · Kavya Phule (1854)",
                        globalContextNote = "Alongside them, Tarabai Shinde's fiery 1882 treatise Stri Purush Tulana offered one of the modern world's earliest feminist critiques of patriarchal double standards, while Sir Syed Ahmad Khan founded Aligarh to champion modern scientific education.",
                        proScholarNote = "Narayana Guru in Kerala ('One Caste, One Religion, One God for Humankind') and Swami Vivekananda's 1893 Chicago address further widened India's reform horizon across north and south."
                    ),
                    StoryCard(
                        id = "ind_c_ref_2",
                        chapterLabel = "CHAPTER II · THE NATIONAL STAGE",
                        heading = "1885: Moderates, Extremists & Swaraj",
                        dateStamp = "1885 – 1907 CE",
                        narrative = "In December 1885, 72 delegates from across India met in Bombay to found the Indian National Congress. Early Moderates (Dadabhai Naoroji, Gopal Krishna Gokhale, Pherozeshah Mehta) systematically exposed the Drain Theory through petitions, speeches, and the press. Soon a bolder generation—the Lal-Bal-Pal trio (Lala Lajpat Rai, Bal Gangadhar Tilak, Bipin Chandra Pal) and Aurobindo Ghosh—demanded mass mobilization and declared: 'Swaraj is my birthright, and I shall have it!'",
                        primarySourceQuote = "Swaraj is my birthright, and I shall have it!",
                        primarySourceAuthor = "Bal Gangadhar Tilak · Popularized across Swadeshi rallies",
                        globalContextNote = "Independent vernacular newspapers—Kesari, Amrita Bazar Patrika, The Hindu—turned dispersed provinces into one reading public debating national rights.",
                        proScholarNote = "Historians refute the simplistic 'Safety Valve' myth: Indian leaders consciously used retired official A. O. Hume as a 'lightning conductor' to prevent the British state from immediately crushing an all-India political body."
                    ),
                    StoryCard(
                        id = "ind_c_ref_3",
                        chapterLabel = "CHAPTER III · 1905 MASS PROTEST",
                        heading = "Partition of Bengal and the Swadeshi Movement",
                        dateStamp = "1905 – 1911 CE",
                        narrative = "When Viceroy Lord Curzon partitioned Bengal in 1905 along communal lines to weaken nationalist Calcutta, Bengal exploded into India's first mass boycott: the Swadeshi Movement. Women stopped wearing foreign glass bangles, students marched singing Rabindranath Tagore's Amar Sonar Bangla, people tied rakhis across Hindu-Muslim wrists in solidarity, and entrepreneurs opened Indian cotton mills, national colleges, and indigenous shipping lines—forcing Britain to annul the partition in 1911!",
                        globalContextNote = "The Swadeshi toolkit—boycott of foreign cloth, indigenous education, and constructive self-reliance—became the direct rehearsal for Gandhi's nationwide movements.",
                        proScholarNote = "Yet colonial 'Divide and Rule' also hardened in this decade: the 1909 Morley-Minto Reforms introduced separate communal electorates, planting institutional seeds of political polarization."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_ref_1",
                        prompt = "Sequence these milestones of social reform and early nationalism.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ref_o1", "Jyotirao & Savitribai Phule open girls' school in Pune", "1848 CE"),
                            ChronologyEventItem("ref_o2", "Indian National Congress founded in Bombay", "1885 CE"),
                            ChronologyEventItem("ref_o3", "Partition of Bengal sparks the Swadeshi Movement", "1905 CE")
                        ),
                        historianExplanation = "Social reform built the civic conscience and public sphere that empowered organized national politics and mass protest."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_ref_2",
                        prompt = "Match each trailblazer with their transformative contribution.",
                        pairs = listOf(
                            ConceptPair("ref_m1", "Savitribai Phule", "Pioneered girls' education & anti-caste reform in Pune"),
                            ConceptPair("ref_m2", "Raja Ram Mohan Roy", "Brahmo Samaj & campaign abolishing sati"),
                            ConceptPair("ref_m3", "Swadeshi Movement (1905)", "First mass boycott of British goods & national schools")
                        ),
                        historianExplanation = "Reformers and nationalists understood that lasting freedom demanded both social justice and economic self-reliance."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_ref_3",
                        prompt = "Why did Viceroy Curzon's 1905 Partition of Bengal backfire so dramatically against British intentions?",
                        excerpt = "Home Secretary Risley wrote privately: 'Bengal united is a power. Bengal divided will pull in several different ways.'",
                        options = listOf(
                            "Instead of quieting dissent, it radicalized students, women, and artisans into India's first mass boycott and indigenous enterprise wave",
                            "It prompted the British Parliament to immediately grant Dominion Status to Bengal in 1906",
                            "It triggered an armed mutiny inside the Calcutta garrison that forced Curzon to flee to Simla",
                            "It united the Moderate and Extremist wings of Congress into a permanent, conflict-free alliance"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Curzon's openly political carve-up turned polite elite petitioning into fiery public mobilization across India.",
                        distractorNudges = mapOf(
                            1 to "Britain did not grant Dominion Status in 1906; it annulled the partition only in 1911 while shifting the capital to Delhi.",
                            2 to "Swadeshi's main shockwave was mass civilian boycott, national schools, and indigenous enterprise—not a barracks mutiny.",
                            3 to "Actually, debates over how far to push the boycott led to the famous Surat Split between Moderates and Extremists in 1907!"
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Modern India 1885–1947", "Sumit Sarkar", "Incisive social-history classic on Swadeshi, caste reform, and early nationalism."),
                    HistorianSource("A Forgotten Liberator: The Life and Struggle of Savitribai Phule", "Braj Ranjan Mani & Pamela Sardar", "Primary poems and letters of India's pioneering woman educator.")
                )
            ),
            HistoryLesson(
                id = "ind_era5_gandhi",
                eraId = "ind_era5",
                orderInEra = 4,
                title = "Gandhi & The Mass Movements",
                subtitle = "Champaran, Jallianwala Bagh, the Salt March to Dandi, and Gandhi–Ambedkar debates",
                region = "Pan-Indian / New Delhi",
                dateLabel = "1915 – 1934 CE",
                readMinutes = 8,
                xpReward = 140,
                hookQuestion = "How did a thin lawyer in hand-spun cotton turn a pinch of seawater salt into a moral weapon that rattled the world's largest empire?",
                overviewSummary = "Returning from South Africa in 1915, Mohandas Karamchand Gandhi transformed an urban movement into a nationwide mass struggle through Satyagraha—from Champaran and Non-Cooperation to the iconic 1930 Dandi Salt March—even as Dr. B. R. Ambedkar and revolutionaries like Bhagat Singh broadened the meaning of freedom.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_gan_1",
                        chapterLabel = "CHAPTER I · SATYAGRAHA IN ACTION",
                        heading = "Champaran, Jallianwala Bagh & Non-Cooperation",
                        dateStamp = "1917 – 1922 CE",
                        narrative = "Returning from South Africa in 1915, Gandhi spent a year riding third-class trains to listen to ordinary India. First in Champaran (1917, backing indigo farmers), then in Kheda and Ahmedabad, he proved Satyagraha ('truth-force'—fearless non-violent civil resistance) worked. When the brutal Rowlatt Act and the 1919 Jallianwala Bagh massacre in Amritsar shocked the nation (prompting Tagore to renounce his knighthood), Gandhi launched the Non-Cooperation & Khilafat Movement (1920–22), drawing millions of peasants, students, and women into peaceful boycott until violence at Chauri Chaura led him to suspend it.",
                        primarySourceQuote = "The time has come when badges of honor make our shame glaring in the incongruous context of humiliation.",
                        primarySourceAuthor = "Rabindranath Tagore · Letter Renouncing British Knighthood (May 1919)",
                        globalContextNote = "Gandhi's disciplined non-violence later directly inspired Martin Luther King Jr. in the U.S. Civil Rights Movement and Nelson Mandela in South Africa.",
                        proScholarNote = "Alongside Gandhi's non-violent stream, young revolutionaries—Bhagat Singh, Chandrashekhar Azad, Surya Sen, Kalpana Datta—ignited youth imagination with fierce anti-imperialist and socialist ideals."
                    ),
                    StoryCard(
                        id = "ind_c_gan_2",
                        chapterLabel = "CHAPTER II · A PINCH OF SALT",
                        heading = "The 241-Mile Salt March to Dandi",
                        dateStamp = "March 12 – April 6, 1930",
                        narrative = "On January 26, 1930, Congress proclaimed Purna Swaraj (Complete Independence). Searching for a symbol every villager understood—rich or poor, Hindu, Muslim, or Christian—Gandhi chose the British tax monopoly on everyday salt. British officials laughed at first—until Gandhi and 78 volunteers walked 241 miles to the sea at Dandi, followed by journalists worldwide! Lifting natural crusted salt from the mud on April 6, 1930, he sparked nationwide Civil Disobedience: women like Sarojini Naidu and Kamaladevi Chattopadhyay led raids at Dharasana, while Khan Abdul Ghaffar Khan's non-violent Khudai Khidmatgars defied rifles in the Northwest Frontier.",
                        primarySourceQuote = "With this, I am shaking the foundations of the British Empire.",
                        primarySourceAuthor = "Mahatma Gandhi · Lifting salt on the shore of Dandi (April 6, 1930)",
                        globalContextNote = "Over 60,000 peaceful resisters filled colonial jails in months, shattering Britain's moral claim to rule by consent.",
                        proScholarNote = "Dandi was masterclass strategic communications: an ordinary kitchen necessity exposed the absurdity of imperial monopoly to the entire world press."
                    ),
                    StoryCard(
                        id = "ind_c_gan_3",
                        chapterLabel = "CHAPTER III · FREEDOM FOR WHOM?",
                        heading = "Dr. B. R. Ambedkar and the Poona Pact",
                        dateStamp = "1931 – 1932 CE",
                        narrative = "At the London Round Table Conferences, jurist and scholar Dr. B. R. Ambedkar posed the sharpest question of the freedom struggle: what good is political independence from Britain if Dalits remain trapped under caste untouchability at home? When Britain's 1932 Communal Award granted separate electorates to the Depressed Classes, Gandhi fasted in Yerwada Jail fearing permanent social fracture. The resulting Poona Pact (1932) kept joint electorates while dramatically expanding reserved seats—sparking a vital national reckoning on social democracy.",
                        primarySourceQuote = "Political tyranny is nothing compared to social tyranny, and a reformer who defies society is a more courageous man than a politician who defies government.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Annihilation of Caste (1936)",
                        globalContextNote = "The dialogue between Gandhi and Ambedkar ensured that independent India's freedom meant not just expelling foreign rulers, but outlawing untouchability in its Constitution.",
                        proScholarNote = "Recognizing the plural streams of India's freedom movement—Gandhian mass satyagraha, Ambedkarite social justice, revolutionary socialism, and peasant/labor unions—is the hallmark of Pro-level Indian history."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_gan_1",
                        prompt = "Order these defining episodes of the Gandhian mass era.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gan_o1", "Champaran Satyagraha backs Bihar indigo farmers", "1917 CE"),
                            ChronologyEventItem("gan_o2", "Jallianwala Bagh massacre shocks the subcontinent", "1919 CE"),
                            ChronologyEventItem("gan_o3", "Dandi Salt March launches Civil Disobedience", "1930 CE")
                        ),
                        historianExplanation = "In barely thirteen years, Indian nationalism expanded from conference halls into millions of rural and urban households."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_gan_2",
                        prompt = "Match each leader or pact with their historic role.",
                        pairs = listOf(
                            ConceptPair("gan_m1", "Sarojini Naidu", "Led non-violent Salt Satyagraha at Dharasana"),
                            ConceptPair("gan_m2", "Khan Abdul Ghaffar Khan", "Led non-violent Khudai Khidmatgars in NWFP"),
                            ConceptPair("gan_m3", "Poona Pact (1932)", "Gandhi–Ambedkar accord expanding reserved seats in joint electorates")
                        ),
                        historianExplanation = "Mass liberation drew strength from extraordinary women, frontier non-violent movements, and fearless social-justice advocates."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_gan_3",
                        prompt = "Why did choosing SALT as the target of Civil Disobedience in 1930 prove far smarter than protesting a complex tariff or constitutional clause?",
                        excerpt = "Every human being and farm animal needed salt daily, yet British law made it illegal for Indians to evaporate seawater on their own coastline.",
                        options = listOf(
                            "Salt taxes generated over 80% of the Raj's entire annual budget, so boycotting salt bankrupted Delhi within weeks",
                            "It united every class, gender, and community around an unmistakable, deeply felt everyday injustice anyone could peacefully defy",
                            "British courts had already ruled the salt monopoly unconstitutional, guaranteeing Gandhi an automatic legal victory",
                            "Coastal salt marches avoided drawing attention from foreign journalists while mobilizing only maritime provinces"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Gandhi's genius lay in choosing simple, tactile symbols—khadi cloth and coastal salt—that allowed millions to participate personally in resistance.",
                        distractorNudges = mapOf(
                            0 to "Salt tax was actually a small fraction (~4%) of imperial revenue—its power was moral and universal, not instant fiscal bankruptcy.",
                            2 to "The salt monopoly was strictly enforced colonial law; over 60,000 peaceful resisters were jailed for defying it.",
                            3 to "Dandi did the exact opposite: it galvanized inland provinces too and became a global front-page media spectacle."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Gandhi: The Years That Changed the World", "Ramachandra Guha", "Deeply researched narrative of Satyagraha, Dandi, and Gandhi–Ambedkar debates."),
                    HistorianSource("Annihilation of Caste", "Dr. B. R. Ambedkar", "Landmark primary text on social democracy and constitutional equality.")
                )
            ),
            HistoryLesson(
                id = "ind_era5_independence",
                eraId = "ind_era5",
                orderInEra = 5,
                title = "Quit India, INA & The Tryst with Destiny",
                subtitle = "1942 underground resistance, Subhas Chandra Bose's Azad Hind, the 1946 RIN mutiny, and August 1947",
                region = "Pan-Indian / New Delhi",
                dateLabel = "1935 – 1947 CE",
                readMinutes = 7,
                xpReward = 140,
                hookQuestion = "When World War II exhausted Britain, why did independence arrive in 1947—and why was that triumphant midnight shadowed by the tragedy of Partition?",
                overviewSummary = "The 1942 Quit India uprising, Subhas Chandra Bose's Indian National Army, the 1946 Royal Indian Navy mutiny, and Britain's post-war bankruptcy made colonial rule untenable—yet failed constitutional talks between Congress, the Muslim League, and Britain led to the Mountbatten Plan and independence alongside Partition.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_ind_1",
                        chapterLabel = "CHAPTER I · DO OR DIE",
                        heading = "Quit India (1942) and Underground Republics",
                        dateStamp = "August 8, 1942",
                        narrative = "When Viceroy Linlithgow dragged India into World War II in 1939 without consulting a single elected Indian leader, Congress ministries resigned. After the Cripps Mission stalled, Gandhi delivered his thunderous 'Do or Die' call on August 8, 1942. Within hours, Britain jailed the entire top leadership—yet ordinary citizens took over! Aruna Asaf Ali hoisted the tricolour in Bombay, Usha Mehta ran a secret Congress Radio, and villages in Satara, Ballia, and Tamluk declared parallel self-governing republics.",
                        primarySourceQuote = "We shall either free India or die in the attempt; we shall not live to see the perpetuation of our slavery.",
                        primarySourceAuthor = "Mahatma Gandhi · Quit India Speech, Gowalia Tank, Bombay (August 8, 1942)",
                        globalContextNote = "The following year, wartime grain hoarding and Winston Churchill's refusal of emergency shipping triggered the horrific 1943 Bengal Famine, claiming 2–3 million lives.",
                        proScholarNote = "Quit India proved to London that even with every senior leader locked in jail, colonial authority could only survive through costly wartime martial law."
                    ),
                    StoryCard(
                        id = "ind_c_ind_2",
                        chapterLabel = "CHAPTER II · AZAD HIND & RIN MUTINY",
                        heading = "Netaji's INA and the Collapse of Imperial Loyalty",
                        dateStamp = "1943 – 1946 CE",
                        narrative = "Escaping house arrest in Calcutta, Netaji Subhas Chandra Bose formed the Provisional Government of Azad Hind and reorganized the Indian National Army (INA) in Southeast Asia—complete with the all-women Rani of Jhansi Regiment led by Captain Lakshmi Sahgal—raising the Indian flag at Moirang in Manipur in 1944. When Britain put three INA officers (a Hindu, a Muslim, and a Sikh: Prem Sahgal, Shah Nawaz Khan, and Gurbaksh Singh Dhillon) on public trial at Delhi's Red Fort in 1945, India erupted in united outrage—followed by the February 1946 Royal Indian Navy Mutiny across 78 ships!",
                        globalContextNote = "British Prime Minister Clement Attlee later acknowledged that the erosion of loyalty inside the Indian armed forces—sparked by the INA trials and RIN Mutiny—left Britain unable to hold India by force.",
                        proScholarNote = "Independence came from the convergence of multiple pressures: decades of Gandhian delegitimization, 1942 mass defiance, INA/RIN erosion of the colonial military, and Britain's post-WWII fiscal collapse."
                    ),
                    StoryCard(
                        id = "ind_c_ind_3",
                        chapterLabel = "CHAPTER III · MIDNIGHT & SHADOW",
                        heading = "Cabinet Mission Failure and August 15, 1947",
                        dateStamp = "1946 – August 15, 1947",
                        narrative = "Could Partition have been avoided? In 1946, the Cabinet Mission proposed a loose, united federal India with autonomous provincial groupings—briefly accepted by both Congress and Muhammad Ali Jinnah's Muslim League before collapsing over disagreements on central powers. Communal violence exploded after Direct Action Day in Calcutta, Noakhali, and Bihar. Hastening exit by ten months, Viceroy Mountbatten drew the hurried Radcliffe Line—delivering jubilant sovereignty at midnight on August 15, 1947, even as millions prepared to flee across newly carved borders.",
                        primarySourceQuote = "Long years ago we made a tryst with destiny, and now the time comes when we shall redeem our pledge... At the stroke of the midnight hour, when the world sleeps, India will awake to life and freedom.",
                        primarySourceAuthor = "Jawaharlal Nehru · Constituent Assembly, New Delhi (August 14–15, 1947)",
                        globalContextNote = "India's 1947 independence triggered the domino collapse of European colonial empires across Asia and Africa over the next twenty years.",
                        proScholarNote = "While New Delhi celebrated on August 15, 1947, Mahatma Gandhi was absent—fasting and walking barefoot through riot-torn Calcutta to heal communal wounds."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_ind_1",
                        prompt = "Sequence the final five years leading to Indian independence.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ind_o1", "Quit India Movement erupts across India", "August 1942"),
                            ChronologyEventItem("ind_o2", "Red Fort INA Trials & Royal Indian Navy Mutiny", "1945–1946"),
                            ChronologyEventItem("ind_o3", "Midnight Tryst with Destiny & Independence", "August 15, 1947")
                        ),
                        historianExplanation = "Mass civil defiance and the collapse of military loyalty convinced post-war Britain that continued rule was impossible."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_ind_2",
                        prompt = "Match each 1940s movement or figure to their historic role.",
                        pairs = listOf(
                            ConceptPair("ind_m1", "Usha Mehta & Aruna Asaf Ali", "Underground radio & leadership during Quit India 1942"),
                            ConceptPair("ind_m2", "Rani of Jhansi Regiment", "All-women combat unit of Subhas Chandra Bose's INA"),
                            ConceptPair("ind_m3", "1946 Cabinet Mission", "Last major constitutional bid for a united federal India")
                        ),
                        historianExplanation = "Multiple streams of resistance and tense diplomatic negotiations shaped the final transfer of power."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_ind_3",
                        prompt = "Why did the British decision to try three INA officers (Sahgal, Shah Nawaz, and Dhillon) together at the Red Fort backfire?",
                        excerpt = "Defended by lawyers including Bhulabhai Desai and Jawaharlal Nehru, the Red Fort trials triggered massive inter-communal solidarity rallies.",
                        options = listOf(
                            "The military tribunal acquitted all three officers on opening day, embarrassing Viceroy Wavell",
                            "Public outrage convinced the Muslim League and Congress to permanently merge their election manifestos in 1946",
                            "Trying a Hindu, Muslim, and Sikh officer together united Indians across religious lines and shook loyalty within the British Indian armed forces",
                            "The trials forced Britain to recall all British officers from the Royal Indian Navy immediately"
                        ),
                        correctIndex = 2,
                        historianExplanation = "The Red Fort trials became a dramatic turning point that stripped away Britain's final pillar of coercive control—its Indian troops.",
                        distractorNudges = mapOf(
                            0 to "The court-martial actually convicted them, but massive public backlash forced Commander-in-Chief Auchinleck to remit their sentences.",
                            1 to "Despite astonishing street solidarity during the trials, Congress and the Muslim League still contested the 1945–46 elections on rival platforms.",
                            3 to "British officers remained in command of the RIN—which is precisely why ratings rose up in the February 1946 mutiny across 78 ships."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("India After Gandhi (Prologue) & From Plassey to Partition", "Ramachandra Guha & Sekhar Bandyopadhyay", "Balanced synthesis of 1942, INA, Cabinet Mission, and 1947."),
                    HistorianSource("The Great Partition", "Yasmin Khan", "Human-centered study of how hurried imperial exit amplified Partition's trauma.")
                )
            )
        )
    )

    val era6 = HistoricalEra(
        id = "ind_era6",
        romanNumeral = "VI",
        orderIndex = 6,
        title = "Partition, The Republic & Modern India",
        subtitle = "Integrating 565 states, the world's largest democracy, Green Revolution, 1991 reforms, and Mars orbit",
        dateRange = "1947 CE – Present",
        bannerResId = null,
        artifactName = "Calligraphed Original Constitution of India",
        artifactOrigin = "New Delhi · January 26, 1950",
        artifactDescription = "Hand-calligraphed by Prem Behari Narain Raizada and illuminated by Nandalal Bose's Santiniketan artists—launching universal adult franchise for 173 million citizens at once.",
        lessons = listOf(
            HistoryLesson(
                id = "ind_era6_partition_union",
                eraId = "ind_era6",
                orderInEra = 1,
                title = "Partition & Integrating 565 Princely States",
                subtitle = "Healing the world's largest migration and stitching a jigsaw map into one Republic",
                region = "Punjab & Northwest",
                dateLabel = "1947 – 1950 CE",
                readMinutes = 7,
                xpReward = 140,
                hookQuestion = "In August 1947, foreign observers predicted India would shatter into dozens of warring mini-states within five years—how did its leaders stitch 565 princely realms into one union?",
                overviewSummary = "Amid the trauma of Partition—displacing 14 million people across Punjab and Bengal—Deputy Prime Minister Sardar Vallabhbhai Patel and civil servant V. P. Menon negotiated Instruments of Accession uniting over 560 princely states into modern India.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_par_1",
                        chapterLabel = "CHAPTER I · HUMAN COST OF 1947",
                        heading = "The Radcliffe Line and Refugee Resettlement",
                        dateStamp = "August – December 1947",
                        narrative = "Sir Cyril Radcliffe, a British lawyer who had never set foot in India, was given just five weeks to slice Punjab and Bengal in two. Around 14 million people crossed the new border by foot caravans (kafilas) and overcrowded trains amid horrific communal violence that claimed up to a million lives. Yet alongside grief stood extraordinary grit: refugee rehabilitation townships like Faridabad and Nilokheri turned homeless families into builders of modern Indian commerce and industry.",
                        primarySourceQuote = "We must treat every refugee not as a burden on charity, but as a fellow citizen whose hands will help rebuild this nation.",
                        primarySourceAuthor = "Ministry of Rehabilitation Directive · Government of India (1948)",
                        globalContextNote = "Partition remains the largest rapid human migration in recorded history—comparable in scale to the post-WWII displacements of Europe.",
                        proScholarNote = "Oral history archives like the 1947 Partition Archive preserve firsthand testimonies showing both devastating violence and countless stories of neighbors risking their lives to shelter friends across faiths."
                    ),
                    StoryCard(
                        id = "ind_c_par_2",
                        chapterLabel = "CHAPTER II · THE IRON MAN'S DIPLOMACY",
                        heading = "Sardar Patel, V. P. Menon, and 565 States",
                        dateStamp = "1947 – 1948 CE",
                        narrative = "British India didn't cover the whole map—nearly 40% of the subcontinent belonged to 565 semi-autonomous princely states! When Britain declared its paramountcy lapsed, chaos loomed. Working tirelessly day and night, Sardar Vallabhbhai Patel and civil servant V. P. Menon blended patient diplomacy, democratic persuasion, and firm resolve—inviting princes to surrender defense, foreign affairs, and communications via the Instrument of Accession in return for honors and privy purses. Almost every state acceded peacefully before August 15!",
                        globalContextNote = "Historians routinely compare Patel's peaceful unification of 565 states to Bismarck's unification of Germany—accomplished with a fraction of the bloodshed.",
                        proScholarNote = "Three holdouts posed acute crises: Junagadh (resolved via plebiscite in Feb 1948), Hyderabad (integrated via Operation Polo in Sept 1948), and Jammu & Kashmir (whose Maharaja signed accession in Oct 1947 amid tribal invasion, sparking the first India–Pakistan conflict)."
                    ),
                    StoryCard(
                        id = "ind_c_par_3",
                        chapterLabel = "CHAPTER III · DEMOCRATIC HEALING",
                        heading = "The Assassination of Gandhi and Civil Peace",
                        dateStamp = "January 30, 1948",
                        narrative = "On January 30, 1948, Nathuram Godse assassinated Mahatma Gandhi at a prayer meeting in New Delhi. Shocked into solemn grief, the young nation rallied behind Nehru and Patel's commitment to a secular, inclusive republic where every minority enjoyed equal constitutional protection. By 1950, the princely patchwork had disappeared into unified Indian provinces.",
                        primarySourceQuote = "The light has gone out of our lives and there is darkness everywhere... Yet the light that shone in this country was no ordinary light.",
                        primarySourceAuthor = "Jawaharlal Nehru · All India Radio Broadcast (January 30, 1948)",
                        globalContextNote = "Unlike many post-colonial states that fell into military coups within a decade, India firmly subordinated its military to elected civilian authority from day one.",
                        proScholarNote = "The seamless creation of the all-India administrative services (IAS and IPS), championed by Patel as the 'steel frame' serving elected cabinets, kept federal governance intact across immense crises."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_par_1",
                        prompt = "Sequence the first dramatic milestones of independent India.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("par_o1", "Most of 565 princely states sign Instrument of Accession", "July–Aug 1947"),
                            ChronologyEventItem("par_o2", "Maharaja of Jammu & Kashmir signs Accession", "October 1947"),
                            ChronologyEventItem("par_o3", "Hyderabad integrated into the Indian Union", "September 1948")
                        ),
                        historianExplanation = "Rapid diplomatic integration prevented the Balkanization of South Asia during its most fragile year."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_par_2",
                        prompt = "Match each 1947–48 figure or document to its historic role.",
                        pairs = listOf(
                            ConceptPair("par_m1", "Sardar Patel & V. P. Menon", "Architects integrating 565 princely states"),
                            ConceptPair("par_m2", "Instrument of Accession", "Legal treaty joining princely states to the Union"),
                            ConceptPair("par_m3", "Radcliffe Line", "Hurried 1947 border dividing Punjab and Bengal")
                        ),
                        historianExplanation = "Understanding both the trauma of Partition and the brilliance of state integration explains how modern India's map came to be."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_par_3",
                        prompt = "Why was persuading princely rulers to cede just three powers (Defense, Foreign Affairs, Communications) in 1947 such a smart negotiating strategy?",
                        excerpt = "Patel reassured hesitant princes that they weren't losing dignity overnight, asking first only for the three powers the British Crown had already exercised.",
                        options = listOf(
                            "The Indian Independence Act legally prohibited New Delhi from ever assuming any fourth power over former princely territories",
                            "It enabled princely states to retain separate international embassies while joining India's customs union",
                            "It allowed the British Crown to keep collecting land revenue inside those states until 1950",
                            "It lowered immediate resistance and secured rapid accession before rival states could declare independence or fracture the country"
                        ),
                        correctIndex = 3,
                        historianExplanation = "Incremental, respectful diplomacy secured territorial unity first, paving the way for full democratic merger soon after.",
                        distractorNudges = mapOf(
                            0 to "No such permanent ban existed—once territorial unity was secured, princely states merged democratically into Indian provinces by 1950.",
                            1 to "Foreign Affairs was one of the exact three powers ceded to the Indian Union—princes could not run separate embassies.",
                            2 to "British paramountcy lapsed on August 15, 1947; Patel and Menon were replacing that void swiftly before fragmentation set in."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Story of the Integration of the Indian States", "V. P. Menon", "Firsthand insider account by Patel's right-hand negotiator."),
                    HistorianSource("India After Gandhi", "Ramachandra Guha", "Authoritative contemporary history of the Indian Republic.")
                )
            ),
            HistoryLesson(
                id = "ind_era6_constitution",
                eraId = "ind_era6",
                orderInEra = 2,
                title = "The Constitution & Linguistic Federalism",
                subtitle = "Ambedkar's Drafting Committee, universal voting for 173 million, and states built on language",
                region = "Pan-Indian / New Delhi",
                dateLabel = "1946 – 1964 CE",
                readMinutes = 7,
                xpReward = 140,
                hookQuestion = "Western pundits called universal voting in a newly independent, largely poor country 'the biggest gamble in history'—why did India's Constitution and linguistic states make it succeed?",
                overviewSummary = "Between 1946 and 1949, the Constituent Assembly—chaired by Rajendra Prasad with Dr. B. R. Ambedkar heading the Drafting Committee and 15 trailblazing women members—crafted a transformative charter of Fundamental Rights, launched the 1951–52 elections, and strengthened unity through the 1956 States Reorganization Act.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_con_1",
                        chapterLabel = "CHAPTER I · CHARTER OF EQUALITY",
                        heading = "Dr. Ambedkar and the 15 Women Framers",
                        dateStamp = "1946 – January 26, 1950",
                        narrative = "For nearly three years, 299 Constituent Assembly members—including 15 remarkable women such as Hansa Mehta (who also shaped the UN Universal Declaration of Human Rights!), Dakshayani Velayudhan (its sole Dalit woman member), and Begum Aizaz Rasul—debated every single clause openly. Led in drafting by Dr. B. R. Ambedkar, the Constitution took effect on January 26, 1950: abolishing untouchability (Article 17), guaranteeing free speech and equality before law, and boldly granting every adult citizen—woman or man, rich or landless—an equal vote from day one!",
                        primarySourceQuote = "On the 26th of January 1950, we are going to enter into a life of contradictions. In politics we will have equality and in social and economic life we will have inequality.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Final Address to the Constituent Assembly (November 25, 1949)",
                        globalContextNote = "India granted full universal adult suffrage in 1950—fifteen years before the U.S. Voting Rights Act of 1965 and twenty-one years before Switzerland gave women the federal vote!",
                        proScholarNote = "Ambedkar's warning about 'grammar of anarchy' urged citizens to defend constitutional methods and build 'social democracy' alongside political democracy."
                    ),
                    StoryCard(
                        id = "ind_c_con_2",
                        chapterLabel = "CHAPTER II · THE GREATEST ELECTION",
                        heading = "1951–52: 173 Million Voters Go to the Polls",
                        dateStamp = "1951 – 1952 CE",
                        narrative = "Chief Election Commissioner Sukumar Sen faced an unprecedented logistical challenge: registering 173 million voters (over 80% non-literate), printing pictographic party symbols on steel ballot boxes, and trekking ballots across Himalayan snow passes and desert villages. Critics scoffed it would fail—instead, women who initially registered only as 'wife of X' insisted on voting under their own names, turnout surged past 45%, and India launched the world's largest continuous democracy.",
                        globalContextNote = "Simultaneously, Nehru's governments built the Indian Institutes of Technology (IITs), Bhakra-Nangal Dam, CSIR labs, and India's atomic and space research foundations.",
                        proScholarNote = "Internationally, India championed Non-Alignment (NAM) alongside Yugoslavia, Egypt, and Indonesia—refusing to become a Cold War satellite of either Washington or Moscow."
                    ),
                    StoryCard(
                        id = "ind_c_con_3",
                        chapterLabel = "CHAPTER III · UNITY THROUGH DIVERSITY",
                        heading = "How Linguistic States Saved Federal Unity",
                        dateStamp = "1953 – 1956 CE",
                        narrative = "At first, top leaders worried that drawing state borders along regional languages might tear India apart. Yet after Potti Sriramulu's fast sparked the creation of Telugu-speaking Andhra (1953), the States Reorganization Act of 1956 redrew India's internal map along linguistic lines—Maharashtra, Gujarat, Tamil Nadu, Karnataka, Kerala, Bengal, and more. Far from breaking India, it had the exact opposite effect: once citizens could govern courts, schools, and assemblies in their own mother tongues, separatism evaporated and federalism flourished!",
                        globalContextNote = "Compare this to neighboring states that tried forcing a single national language—India's multilingual compromise became a global textbook model of democratic pluralism.",
                        proScholarNote = "Similarly, the 1960s Official Languages compromise kept both Hindi and English alongside 22 Scheduled Languages, preserving national administrative harmony."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_con_1",
                        prompt = "Sequence these foundational milestones of the Indian Republic.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("con_o1", "Constitution takes effect; India becomes a Republic", "January 26, 1950"),
                            ChronologyEventItem("con_o2", "First General Election with universal adult franchise", "1951–1952"),
                            ChronologyEventItem("con_o3", "States Reorganization Act creates linguistic states", "1956 CE")
                        ),
                        historianExplanation = "Constitutional rights, universal elections, and linguistic federalism locked India's democratic architecture firmly in place."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_con_2",
                        prompt = "Match each Republic builder with their historic role.",
                        pairs = listOf(
                            ConceptPair("con_m1", "Dr. B. R. Ambedkar", "Chair of the Constitutional Drafting Committee"),
                            ConceptPair("con_m2", "Sukumar Sen", "First Chief Election Commissioner managing 1951–52 polls"),
                            ConceptPair("con_m3", "Hansa Mehta", "Constituent Assembly framer & global human rights pioneer")
                        ),
                        historianExplanation = "Institution-builders turned idealistic freedom-movement promises into durable working machinery."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_con_3",
                        prompt = "Why did linguistic states after 1956 actually STRENGTHEN Indian national unity instead of weakening it?",
                        excerpt = "Citizens could read laws, petition officials, and educate children in Tamil, Marathi, Telugu, Bengali, or Kannada while sharing one Indian citizenship.",
                        options = listOf(
                            "Respecting regional languages removed cultural resentment and let citizens feel simultaneously proud of their state and their country",
                            "It granted each linguistic state its own separate citizenship and passport alongside federal taxation",
                            "It ended the need for a central Parliament by transferring defense and foreign policy to state assemblies",
                            "It automatically standardized every Indian language into a single shared script within ten years"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Accommodative federalism—channeling diversity into democratic representation—proved far more resilient than forced uniformity.",
                        distractorNudges = mapOf(
                            1 to "India maintained single national citizenship—citizens didn't get separate state passports, yet still gained cultural autonomy.",
                            2 to "Defense, foreign policy, and currency remained firmly Union powers; linguistic states governed local schools, courts, and administration.",
                            3 to "Each regional language kept its own rich script and literary heritage—unity grew from respecting difference, not erasing it."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Indian Constitution: Cornerstone of a Nation", "Granville Austin", "Classic narrative of the Constituent Assembly's debates and social vision."),
                    HistorianSource("How India Became Democratic", "Ornit Shani", "Brilliant study of how ordinary citizens and officials built universal suffrage in 1947–52.")
                )
            ),
            HistoryLesson(
                id = "ind_era6_green_1971",
                eraId = "ind_era6",
                orderInEra = 3,
                title = "Wars, Green Revolution & 1971",
                subtitle = "From 'ship-to-mouth' grain crises to M. S. Swaminathan's wheat harvest, White Revolution, and Bangladesh",
                region = "Punjab & Northwest",
                dateLabel = "1962 – 1974 CE",
                readMinutes = 7,
                xpReward = 140,
                hookQuestion = "In the mid-1960s, India faced border wars, two brutal droughts, and dire warnings of mass starvation—how did it become food self-sufficient and reshape South Asia's map within six years?",
                overviewSummary = "Tested by the 1962 Sino-Indian War, the 1965 conflict, and severe food shortages, India answered with Lal Bahadur Shastri's 'Jai Jawan, Jai Kisan', M. S. Swaminathan's Green Revolution, Verghese Kurien's Operation Flood dairy co-ops, and its decisive 1971 liberation campaign for Bangladesh.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_grn_1",
                        chapterLabel = "CHAPTER I · TRIAL BY FIRE",
                        heading = "1962, 1965, and 'Jai Jawan, Jai Kisan'",
                        dateStamp = "1962 – 1966 CE",
                        narrative = "The 1960s tested the young Republic to its limits. In October 1962, a brief, bitter border war with China in the Himalayas exposed India's military unpreparedness and triggered deep defense modernization. After Nehru's death in 1964, humble Prime Minister Lal Bahadur Shastri rallied the nation during the 1965 war with Pakistan AND back-to-back monsoon failures—coining the unforgettable slogan 'Jai Jawan, Jai Kisan' (Hail the Soldier, Hail the Farmer) and urging families to skip one meal a week so ships of foreign wheat wouldn't dictate India's sovereignty.",
                        primarySourceQuote = "Jai Jawan, Jai Kisan — the security of our borders and the abundance of our fields are two halves of national freedom.",
                        primarySourceAuthor = "Lal Bahadur Shastri · Public Address (1965)",
                        globalContextNote = "Relying on U.S. PL-480 food aid ('ship-to-mouth' survival) made Indian policymakers determined to achieve permanent agricultural self-reliance.",
                        proScholarNote = "Quietly in 1963, even amid budget tightness, scientist Vikram Sarabhai launched India's very first sounding rocket from a coastal church in Thumba, Kerala—birthing ISRO."
                    ),
                    StoryCard(
                        id = "ind_c_grn_2",
                        chapterLabel = "CHAPTER II · GREEN & WHITE REVOLUTIONS",
                        heading = "Swaminathan's Wheat and Amul's Cooperatives",
                        dateStamp = "1966 – 1975 CE",
                        narrative = "Partnering agricultural scientist M. S. Swaminathan with Norman Borlaug and Food Minister C. Subramaniam, India introduced high-yielding dwarf wheat and rice varieties alongside tube-well irrigation, fertilizers, and guaranteed Minimum Support Prices across Punjab, Haryana, and western UP. Wheat output tripled in a decade—ending India's century-long nightmare of colonial-era famines! Simultaneously, Verghese Kurien's Operation Flood (the White Revolution) empowered millions of small village dairy farmers through cooperatives like Amul, making India the world's #1 milk producer.",
                        globalContextNote = "The Green Revolution averted predicted famines for hundreds of millions, though historians and ecologists also note its real trade-offs: falling groundwater tables, regional imbalance, and soil salinity in Punjab.",
                        proScholarNote = "Notice the balanced Pro analysis: praising famine eradication while tracking ecological and regional inequalities prepares learners for real-world policy thinking."
                    ),
                    StoryCard(
                        id = "ind_c_grn_3",
                        chapterLabel = "CHAPTER III · 1971 & POKHRAN",
                        heading = "The Liberation of Bangladesh and Strategic Autonomy",
                        dateStamp = "1971 – 1974 CE",
                        narrative = "In 1971, a brutal military crackdown in East Pakistan drove nearly 10 million refugees into West Bengal, Assam, and Tripura. Prime Minister Indira Gandhi built patient diplomatic support (including the Indo-Soviet Treaty), backed the Mukti Bahini, and in December 1971, Field Marshal Sam Manekshaw led a lightning 13-day campaign ending in the surrender of 93,000 Pakistani troops at Dhaka and the birth of independent Bangladesh. Three years later, India's 1974 'Smiling Buddha' nuclear test at Pokhran signaled indigenous scientific capability.",
                        globalContextNote = "Despite intense Cold War pressure—including the U.S. Seventh Fleet sailing into the Bay of Bengal—India secured Bangladesh's independence and swiftly repatriated millions of refugees.",
                        proScholarNote = "The 1972 Simla Agreement established bilateral dialogue between India and Pakistan while transforming the Line of Control in Kashmir."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_grn_1",
                        prompt = "Sequence these pivotal geopolitical and economic milestones.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("grn_o1", "Sino-Indian Himalayan border war", "1962 CE"),
                            ChronologyEventItem("grn_o2", "Green Revolution high-yield wheat rollout begins", "1966–1967"),
                            ChronologyEventItem("grn_o3", "13-day war leads to independence of Bangladesh", "December 1971")
                        ),
                        historianExplanation = "Within one dramatic decade, India overcame wartime shocks and grain deficits to achieve food security and regional strategic stature."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_grn_2",
                        prompt = "Match each modern Indian pioneer with their breakthrough.",
                        pairs = listOf(
                            ConceptPair("grn_m1", "M. S. Swaminathan", "Led India's Green Revolution in wheat & rice"),
                            ConceptPair("grn_m2", "Verghese Kurien", "Operation Flood & Amul farmer dairy cooperatives"),
                            ConceptPair("grn_m3", "Vikram Sarabhai", "Founded India's civilian space program (ISRO)")
                        ),
                        historianExplanation = "Scientific institution-building transformed food security, rural livelihoods, and indigenous space technology."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_grn_3",
                        prompt = "What key ecological and economic trade-off do historians highlight when evaluating India's Green Revolution?",
                        excerpt = "While Punjab and Haryana saw soaring wheat yields that ended national grain imports, heavy chemical inputs and electric pumps strained water tables.",
                        options = listOf(
                            "It boosted coarse millets and rainfed pulses across dryland central India while causing wheat harvests in Punjab to stagnate",
                            "It permanently ended famine vulnerability, but concentrated early gains in irrigated northwestern states and depleted groundwater",
                            "It replaced smallholder family farms with state-owned collective farms modeled on Soviet kolkhozes",
                            "It achieved food surplus exclusively through organic composting without any synthetic fertilizers or tube wells"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Mature historical analysis holds two truths at once: celebrating lifesaving food sovereignty while diagnosing long-term ecological costs.",
                        distractorNudges = mapOf(
                            0 to "Actually the reverse happened: HYV wheat and rice soared in irrigated northwest belts while dryland millets and pulses lagged behind.",
                            2 to "India's Green Revolution worked through private family farms supported by public MSP procurement and credit, not Soviet collective farms.",
                            3 to "Re-read the excerpt: high-yielding dwarf seeds relied heavily on synthetic fertilizers and electric groundwater pumping."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("1971: A Global History of the Creation of Bangladesh", "Srinath Raghavan", "Masterful multi-archive account of diplomacy and war in 1971."),
                    HistorianSource("India After Gandhi", "Ramachandra Guha", "Clear narrative of the 1962–74 droughts, Green Revolution, and Operation Flood.")
                )
            ),
            HistoryLesson(
                id = "ind_era6_emergency_coalition",
                eraId = "ind_era6",
                orderInEra = 4,
                title = "The Emergency & Democratic Resilience",
                subtitle = "1975–77 suspension of rights, the Basic Structure doctrine, Chipko, and the rise of coalition democracy",
                region = "Pan-Indian / New Delhi",
                dateLabel = "1975 – 1990 CE",
                readMinutes = 7,
                xpReward = 140,
                hookQuestion = "When democracy was suspended for 21 months in 1975, how did ordinary Indian voters, village tree-huggers, and the Supreme Court prove democracy had grown unbreakable roots?",
                overviewSummary = "Following the 1973 Kesavananda Bharati Basic Structure verdict and Jayaprakash Narayan's protest movement, Indira Gandhi declared the 1975–77 Emergency—yet the 1977 election delivered a peaceful democratic rebuke, ushering in grassroots environmentalism (Chipko), Panchayati Raj, and multi-party coalition politics.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_eme_1",
                        chapterLabel = "CHAPTER I · CONSTITUTIONAL GUARDRAIL",
                        heading = "Kesavananda Bharati and the 1975 Emergency",
                        dateStamp = "1973 – 1977 CE",
                        narrative = "In 1973, a landmark 13-judge Supreme Court bench issued the Kesavananda Bharati verdict—ruling that Parliament may amend the Constitution, but can NEVER destroy its 'Basic Structure' (democracy, federalism, judicial review, secularism). Two years later, amid high inflation, Jayaprakash Narayan's 'Total Revolution' rallies, and an Allahabad High Court verdict disqualifying her election on technical grounds, Prime Minister Indira Gandhi invoked Article 352 on June 25, 1975. For 21 months, press censorship fell, over 100,000 political opponents were detained without trial, and forced sterilization drives sparked deep public outrage.",
                        primarySourceQuote = "The Constitution is not an instrument for the government to restrain the people; it is an instrument for the people to restrain the government.",
                        primarySourceAuthor = "Constitutional Principles invoked during the 1975–77 Rights Debates",
                        globalContextNote = "The Indian Express famously printed a blank editorial column in silent protest against Emergency press censorship.",
                        proScholarNote = "When Indira Gandhi unexpectedly called free elections in March 1977, Indian voters—including millions of rural and non-literate citizens—voted her out peacefully, handing power to the Janata Party coalition and passing the 44th Amendment to make future Emergencies far harder to declare."
                    ),
                    StoryCard(
                        id = "ind_c_eme_2",
                        chapterLabel = "CHAPTER II · GRASSROOTS MOVEMENTS",
                        heading = "Chipko Women and Deepening Civil Society",
                        dateStamp = "1973 – 1985 CE",
                        narrative = "Democracy in the 1970s and 1980s didn't only live inside Parliament—it pulsed in villages! In 1973–74 in the Himalayan hills of Uttarakhand, village women led by Gaura Devi walked out and literally hugged oak and ash trees (the Chipko Movement) to stop commercial loggers from triggering landslides and drying up mountain springs. Meanwhile, the Supreme Court invented Public Interest Litigation (PIL)—letting a simple postcard from an exploited laborer or prisoner trigger high-court justice!",
                        globalContextNote = "Chipko became a worldwide inspiration for grassroots eco-feminism and community forest rights.",
                        proScholarNote = "Together with the Right to Information roots in Rajasthan (MKSS) and later 73rd/74th Constitutional Amendments reserving one-third of local Panchayat seats for women, civil society steadily widened Indian democracy."
                    ),
                    StoryCard(
                        id = "ind_c_eme_3",
                        chapterLabel = "CHAPTER III · MULTI-PARTY INDIA",
                        heading = "From Single-Party Dominance to Mandal & Coalitions",
                        dateStamp = "1984 – 1990 CE",
                        narrative = "The 1980s also brought painful trials—separatist insurgencies in Punjab and Kashmir, the tragic 1984 assassination of Indira Gandhi and anti-Sikh violence, and the catastrophic Bhopal Gas Tragedy—alongside Rajiv Gandhi's computer and telecom push and lowering the voting age to 18. By 1989, single-party dominance ended for a generation: regional parties from Tamil Nadu, Bengal, Uttar Pradesh, and Bihar became federal partners, and the 1990 implementation of the Mandal Commission reshaped Indian politics by empowering Other Backward Classes (OBCs) in public institutions.",
                        globalContextNote = "Far from causing instability, India's shift toward federal coalition politics deepened democratic representation across castes, languages, and regions.",
                        proScholarNote = "Historian Yogendra Yadav calls this period India's 'Second Democratic Upsurge'—as historically marginalized communities surged into voter turnouts and state leadership."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_eme_1",
                        prompt = "Sequence these milestones of Indian constitutional resilience.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("eme_o1", "Supreme Court establishes Basic Structure Doctrine", "1973 CE"),
                            ChronologyEventItem("eme_o2", "21-month National Emergency suspends civil liberties", "1975–1977"),
                            ChronologyEventItem("eme_o3", "Voters deliver peaceful democratic handover; 44th Amendment", "1977–1978")
                        ),
                        historianExplanation = "Judicial guardrails and fearless voters together ensured the Emergency remained a warning rather than the end of Indian democracy."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_eme_2",
                        prompt = "Match each democratic milestone with its lasting legacy.",
                        pairs = listOf(
                            ConceptPair("eme_m1", "Kesavananda Bharati (1973)", "Protected Constitution's core Basic Structure from erasure"),
                            ConceptPair("eme_m2", "Chipko Movement", "Himalayan village women hugging trees to halt logging"),
                            ConceptPair("eme_m3", "Public Interest Litigation (PIL)", "Opened Supreme Court doors directly to vulnerable citizens")
                        ),
                        historianExplanation = "Courts, village movements, and voters collectively reinforced India's democratic fabric."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_eme_3",
                        prompt = "Why did the 1977 general election astonish political scientists around the world?",
                        excerpt = "Many Cold War theorists claimed poor, rural voters did not care about abstract civil liberties like press freedom or habeas corpus.",
                        options = listOf(
                            "The Supreme Court directly appointed the incoming Janata cabinet after annulling the 1977 ballot counts",
                            "Urban English-speaking metros alone swung the result while rural northern districts voted overwhelmingly to extend the Emergency",
                            "Millions of ordinary rural voters decisively rejected authoritarian rule at the ballot box, proving democratic values had taken deep root",
                            "It produced India's first permanent two-party system that prevented regional parties from ever entering Parliament"
                        ),
                        correctIndex = 2,
                        historianExplanation = "The 1977 verdict remains one of modern history's most powerful refutations of the myth that democracy is a luxury only for wealthy nations.",
                        distractorNudges = mapOf(
                            0 to "Power changed hands cleanly through the ballot box—the Election Commission and ordinary voters delivered the peaceful turnover.",
                            1 to "In fact, rural voters across the northern plains delivered the most dramatic rebuke to Emergency excesses!",
                            3 to "Rather than blocking regional parties, post-1977 politics paved the way for vibrant multi-party coalition federalism."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Emergency Chronicles", "Gyan Prakash", "Incisive history of 1975–77, civil resistance, and the 1977 democratic rebound."),
                    HistorianSource("Sixteen Stormy Days / Working a Democratic Constitution", "Granville Austin", "Authoritative analysis of Kesavananda Bharati and the 44th Amendment.")
                )
            ),
            HistoryLesson(
                id = "ind_era6_1991_modern",
                eraId = "ind_era6",
                orderInEra = 5,
                title = "1991 Liberalization to Digital India",
                subtitle = "The 47-ton gold pledge, dismantling the License Raj, IT boom, UPI public infrastructure, and Chandrayaan-3",
                region = "Pan-Indian / New Delhi",
                dateLabel = "1991 – Present",
                readMinutes = 7,
                xpReward = 145,
                hookQuestion = "In July 1991, India had barely two weeks of foreign exchange left to buy oil—how did one bold budget turn a near-default into a global technology, space, and digital-payments powerhouse?",
                overviewSummary = "Facing a severe 1991 balance-of-payments crisis, Prime Minister P. V. Narasimha Rao and Finance Minister Manmohan Singh dismantled the License Raj—unleashing private enterprise, software exports, poverty reduction, Digital Public Infrastructure (UPI), and landmark ISRO missions to Mars and the Moon's south pole.",
                storyCards = listOf(
                    StoryCard(
                        id = "ind_c_1991_1",
                        chapterLabel = "CHAPTER I · TWO WEEKS FROM DEFAULT",
                        heading = "July 1991: Opening the Windows of the Economy",
                        dateStamp = "July 24, 1991",
                        narrative = "In summer 1991, the Gulf War spiked oil prices and Soviet trade collapsed, draining India's foreign reserves to barely two weeks of imports—forcing the Reserve Bank to airlift 47 tons of gold to London as collateral! Crisis sparked courage. Prime Minister P. V. Narasimha Rao and Finance Minister Dr. Manmohan Singh seized the moment to dismantle the stifling 'License Raj'—ending industrial production permits, slashing sky-high tariffs, welcoming global investment, and quoting Victor Hugo in Parliament: 'No power on earth can stop an idea whose time has come.'",
                        primarySourceQuote = "No power on earth can stop an idea whose time has come... the emergence of India as a major economic power in the world happens to be one such idea.",
                        primarySourceAuthor = "Dr. Manmohan Singh · Union Budget Speech (July 24, 1991)",
                        globalContextNote = "The 1991 LPG reforms (Liberalization, Privatization, Globalization) lifted hundreds of millions out of extreme poverty over the next three decades.",
                        proScholarNote = "Notice the deep historical continuity: India's 1990s IT boom (Bengaluru, Hyderabad, Pune, Chennai) stood squarely on the shoulders of the IITs and public engineering colleges built in the 1950s–60s!"
                    ),
                    StoryCard(
                        id = "ind_c_1991_2",
                        chapterLabel = "CHAPTER II · RIGHTS & DIGITAL RAILS",
                        heading = "RTI, Rural Guarantees, and the UPI Revolution",
                        dateStamp = "2005 – Present",
                        narrative = "Post-1991 India paired market dynamism with bold public-interest innovations. Laws like the Right to Information Act (2005), Right to Education (2009), and rural employment guarantees expanded citizen accountability. Then came a quiet technological leap watched around the globe: India's open Digital Public Infrastructure (Aadhaar + UPI)—enabling street fruit vendors, rickshaw drivers, and students to send instant zero-fee digital payments directly between bank accounts, processing over 10 billion transactions a month!",
                        globalContextNote = "Whereas Silicon Valley built closed corporate payment networks, India engineered UPI as a public digital highway open to every bank and app.",
                        proScholarNote = "Balanced contemporary historians also highlight the urgent challenges ahead: climate heatwaves, air quality, job-rich manufacturing, and closing urban-rural inequality."
                    ),
                    StoryCard(
                        id = "ind_c_1991_3",
                        chapterLabel = "CHAPTER III · TO MARS AND THE LUNAR SOUTH POLE",
                        heading = "Mangalyaan, Chandrayaan-3 & A 5,000-Year Arc",
                        dateStamp = "2014 – Present",
                        narrative = "In 2014, ISRO's Mangalyaan orbiter reached Mars on its very first attempt for less than the budget of a Hollywood sci-fi movie. On August 23, 2023, Chandrayaan-3 touched down gently near the Moon's uncharted south pole—making India the first nation on Earth to land there! Pause and marvel at the five-millennium arc you have just traveled: from Harappan standardized brick drains and Aryabhata's spinning Earth to democratic spaceflight and a billion connected citizens writing the next chapter of world history.",
                        globalContextNote = "Today India is the world's most populous democracy, a leading pharmaceutical and software hub, and a decisive voice for the Global South.",
                        proScholarNote = "History is not a museum sealed behind glass—understanding the full 5,000-year Indian arc equips you to read every headline, policy debate, and global shift with clarity and depth."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "ind_ch_1991_1",
                        prompt = "Sequence these milestones of contemporary India.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("mod_o1", "1991 Budget dismantles License Raj & opens economy", "July 1991"),
                            ChronologyEventItem("mod_o2", "ISRO Mangalyaan enters Mars orbit on first try", "2014 CE"),
                            ChronologyEventItem("mod_o3", "Chandrayaan-3 lands near the Moon's south pole", "August 2023")
                        ),
                        historianExplanation = "Economic openness, public digital rails, and decades of scientific investment powered India's 21st-century ascent."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "ind_ch_1991_2",
                        prompt = "Match each post-1991 innovation with its real-world impact.",
                        pairs = listOf(
                            ConceptPair("mod_m1", "1991 LPG Reforms", "Ended industrial licensing & sparked growth and IT exports"),
                            ConceptPair("mod_m2", "UPI Public Rails", "Instant interoperable zero-fee payments for street & bank alike"),
                            ConceptPair("mod_m3", "Chandrayaan-3", "First spacecraft to soft-land near the Lunar south pole")
                        ),
                        historianExplanation = "Modern India's story blends private entrepreneurship with ambitious public digital and scientific infrastructure."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "ind_ch_1991_3",
                        prompt = "Why do economists point out that India's 1990s software boom depended on BOTH 1950s public policy AND 1991 liberalization?",
                        excerpt = "Decades of public investment in IITs and engineering colleges created skilled talent, while 1991 telecom and export reforms let private firms scale globally.",
                        options = listOf(
                            "The 1991 budget nationalized private software firms into a single state-run IIT consortium",
                            "Early 1950s Five-Year Plans had already eliminated all import tariffs on personal computers and satellites",
                            "Private IT companies funded and constructed the original IIT campuses in exchange for tax exemptions in 1991",
                            "Early public science-and-education institutions built human capital that 1991's open markets unlocked at global scale"
                        ),
                        correctIndex = 3,
                        historianExplanation = "Great history avoids simplistic either/or myths—modern breakthroughs almost always layer new reforms atop earlier institutional foundations.",
                        distractorNudges = mapOf(
                            0 to "1991 did the opposite of nationalization—it dismantled licensing controls so private firms could compete and export globally.",
                            1 to "Pre-1991 India kept steep tariffs and tight import quotas; it was 1991 reform that opened satellite links and hardware imports.",
                            2 to "The IITs were founded by the public state in the 1950s–60s, decades before private IT exporters scaled up in the 1990s."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Half-Lion: How P. V. Narasimha Rao Transformed India", "Vinay Sitapati", "Detailed behind-the-scenes history of the July 1991 crisis and reforms."),
                    HistorianSource("Rebooting India", "Nandan Nilekani & Viral Shah", "Primary architecture account of India's Digital Public Infrastructure.")
                )
            )
        )
    )
}

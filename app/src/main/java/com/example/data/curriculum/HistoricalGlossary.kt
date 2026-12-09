package com.example.data.curriculum

data class GlossaryEntry(
    val term: String,
    val aliases: List<String> = emptyList(),
    val plainDefinition: String,
    val whyItMatters: String,
    val eraAnchor: String
)

data class GlossaryTextMatch(
    val start: Int,
    val end: Int,
    val matchedText: String,
    val entry: GlossaryEntry
)

/**
 * Curated dictionary of 66+ foundational World & Indian History concepts for instant inline
 * lookup inside StoryCards. Designed to eliminate beginner friction without leaving the lesson.
 */
object HistoricalGlossary {

    val entries: List<GlossaryEntry> = listOf(
        GlossaryEntry(
            term = "Holocene",
            plainDefinition = "The warm, unusually stable climate epoch that began around 9700 BCE after the last Ice Age melted.",
            whyItMatters = "Predictable rainfall and milder seasons made planting wild grains reliable enough for permanent villages.",
            eraAnchor = "c. 9700 BCE – Present"
        ),
        GlossaryEntry(
            term = "Neolithic",
            aliases = listOf("Neolithic Revolution", "New Stone Age"),
            plainDefinition = "The transition from mobile hunting-and-gathering to settled agriculture, pottery, and domesticated livestock.",
            whyItMatters = "Stored food surpluses unlocked population booms, craft specialization, property, and eventually cities.",
            eraAnchor = "c. 10,000 – 4000 BCE"
        ),
        GlossaryEntry(
            term = "Domestication",
            aliases = listOf("domesticated"),
            plainDefinition = "Generations of selective planting or breeding that reshape wild plants and animals to depend on human care.",
            whyItMatters = "Wild grains that stayed on the stalk instead of shattering made mass harvesting possible across seven independent world regions.",
            eraAnchor = "c. 10,000 – 3000 BCE"
        ),
        GlossaryEntry(
            term = "Microliths",
            aliases = listOf("microlithic"),
            plainDefinition = "Tiny, razor-sharp geometric stone blades hafted into wooden handles to create sickles, arrows, and spears.",
            whyItMatters = "Composite microlith tools let Mesolithic communities harvest wild grasses and hunt agile game far more efficiently.",
            eraAnchor = "c. 35,000 – 6000 BCE"
        ),
        GlossaryEntry(
            term = "Chalcolithic",
            plainDefinition = "The 'Copper-Stone' transition period when farming villages began smelting copper while still using stone tools.",
            whyItMatters = "Metallurgy spurred long-distance trade for ores and paved the way for Bronze Age urban civilizations.",
            eraAnchor = "c. 5000 – 2000 BCE"
        ),
        GlossaryEntry(
            term = "Paleochannel",
            aliases = listOf("paleochannels"),
            plainDefinition = "The buried bed of an ancient river that has since dried up or shifted its course due to tectonics or climate change.",
            whyItMatters = "Satellite mapping of the Ghaggar-Hakra paleochannel explains why hundreds of Harappan towns stood along a now-dry corridor.",
            eraAnchor = "c. 3000 – 1900 BCE"
        ),
        GlossaryEntry(
            term = "Paleoclimate",
            plainDefinition = "The scientific reconstruction of ancient weather and rainfall patterns using lake sediments, stalagmites, and ice cores.",
            whyItMatters = "Paleoclimate records reveal how multi-decade droughts reshaped the Indus Valley and Classic Maya cities.",
            eraAnchor = "Archaeological Science"
        ),
        GlossaryEntry(
            term = "Cuneiform",
            aliases = listOf("proto-cuneiform"),
            plainDefinition = "The world's earliest writing system, formed by pressing a beveled reed stylus into damp clay to create wedge-shaped signs.",
            whyItMatters = "Born from barley ration ledgers in Uruk, cuneiform proved writing evolved from economic administration before poetry.",
            eraAnchor = "c. 3200 BCE · Mesopotamia"
        ),
        GlossaryEntry(
            term = "Alluvial",
            plainDefinition = "Rich mineral silt deposited across flat riverbanks whenever seasonal floodwaters overflow and recede.",
            whyItMatters = "Alluvial floodplains along the Tigris, Euphrates, Nile, Indus, and Yellow rivers yielded the grain surpluses that fed early cities.",
            eraAnchor = "River Valley Civilizations"
        ),
        GlossaryEntry(
            term = "Stele",
            aliases = listOf("stela", "stelae"),
            plainDefinition = "An upright carved stone slab or pillar erected in public view to announce laws, royal victories, or treaties.",
            whyItMatters = "Public stelae like Hammurabi's Code or Maya dynastic pillars projected authority and fixed records in durable stone.",
            eraAnchor = "c. 2500 BCE – 900 CE"
        ),
        GlossaryEntry(
            term = "Maat",
            plainDefinition = "The ancient Egyptian principle of cosmic balance, truth, justice, and orderly harmony between nature and society.",
            whyItMatters = "Pharaohs justified their rule not merely by military force, but by claiming to uphold Maat—keeping floods, justice, and harvests steady.",
            eraAnchor = "c. 3100 – 30 BCE · Egypt"
        ),
        GlossaryEntry(
            term = "Papyrus",
            aliases = listOf("papyri"),
            plainDefinition = "A lightweight writing sheet made by pressing cross-layered strips of Nile marsh reeds together.",
            whyItMatters = "Unlike heavy clay tablets, portable papyrus scrolls enabled sprawling administrative logs, literature, and Mediterranean diplomacy.",
            eraAnchor = "c. 2600 BCE · Egypt"
        ),
        GlossaryEntry(
            term = "Steatite",
            plainDefinition = "Soft soapstone easily carved into miniature intricate seals and then kiln-fired to become diamond-hard.",
            whyItMatters = "Over 4,000 Harappan steatite seals stamped clay tags on cargo bales, proving sophisticated brand identity and trade verification.",
            eraAnchor = "c. 2600 – 1900 BCE · Indus"
        ),
        GlossaryEntry(
            term = "Meluhha",
            plainDefinition = "The Sumerian and Akkadian name for a distant maritime trading partner widely identified by historians as the Indus Valley.",
            whyItMatters = "Mesopotamian tablets listing Meluhha ships carrying carnelian and ivory prove direct Bronze Age Arabian Sea commerce.",
            eraAnchor = "c. 2350 – 1900 BCE"
        ),
        GlossaryEntry(
            term = "Oracle Bones",
            aliases = listOf("oracle bone"),
            plainDefinition = "Ox shoulder blades and turtle plastrons heated to crack during Shang divination rituals and then inscribed with dates and questions.",
            whyItMatters = "They preserve the earliest surviving Chinese writing and confirmed the historical reality of the Shang dynasty.",
            eraAnchor = "c. 1250 BCE · Shang China"
        ),
        GlossaryEntry(
            term = "Mandate of Heaven",
            aliases = listOf("Tianming"),
            plainDefinition = "The Zhou political doctrine that Heaven grants a dynasty the right to rule only so long as it governs justly and cares for the people.",
            whyItMatters = "It introduced a conditional moral test for rulership that shaped Chinese political legitimacy for three millennia.",
            eraAnchor = "c. 1046 BCE · Zhou China"
        ),
        GlossaryEntry(
            term = "Logographic",
            plainDefinition = "A writing system in which each written character represents a word or unit of meaning rather than an individual spoken sound.",
            whyItMatters = "Logographic Chinese script allowed speakers of mutually unintelligible regional dialects to read the same laws and classics.",
            eraAnchor = "c. 1250 BCE – Present"
        ),
        GlossaryEntry(
            term = "Axial Age",
            plainDefinition = "A remarkable mid-first-millennium BCE window when thinkers across Greece, India, China, and West Asia independently questioned ritual tradition through ethics and reason.",
            whyItMatters = "Socrates, the Buddha, Mahavira, Confucius, and Laozi all emerged within generations of one another as cities and literacy spread.",
            eraAnchor = "c. 800 – 200 BCE"
        ),
        GlossaryEntry(
            term = "Polis",
            aliases = listOf("poleis"),
            plainDefinition = "An independent ancient Greek city-state comprising an urban center, surrounding farmland, and a self-governing body of citizens.",
            whyItMatters = "Rivalry among hundreds of poleis—like Athens and Sparta—turned Greece into a laboratory of political constitutions.",
            eraAnchor = "c. 800 – 323 BCE · Greece"
        ),
        GlossaryEntry(
            term = "Sortition",
            aliases = listOf("kleroterion"),
            plainDefinition = "Selecting public officials and jurors by random lottery rather than competitive elections.",
            whyItMatters = "Classical Athenians viewed sortition as the purest safeguard against wealthy oligarchs buying routine offices.",
            eraAnchor = "5th Century BCE · Athens"
        ),
        GlossaryEntry(
            term = "Demokratia",
            plainDefinition = "Literally 'rule by the people (demos)'—the Athenian system of direct citizen voting in open hillside assemblies.",
            whyItMatters = "It proved ordinary citizens could debate and pass laws directly, even though citizenship excluded women, foreigners, and enslaved people.",
            eraAnchor = "508 BCE · Athens"
        ),
        GlossaryEntry(
            term = "Historiography",
            aliases = listOf("historiographical"),
            plainDefinition = "The study of how history is written—how different historians select sources, interpret causes, and revise past conclusions.",
            whyItMatters = "Thinking historiographically moves you from memorizing dates to asking *how* we know what we know and whose voices are missing.",
            eraAnchor = "Historian's Craft"
        ),
        GlossaryEntry(
            term = "Primary Source",
            aliases = listOf("primary sources"),
            plainDefinition = "Direct firsthand evidence created during the period being studied—such as inscriptions, letters, tax ledgers, or artifacts.",
            whyItMatters = "Historians interrogate primary sources for bias and audience rather than accepting them at face value.",
            eraAnchor = "Historian's Craft"
        ),
        GlossaryEntry(
            term = "Hellenistic",
            plainDefinition = "The cosmopolitan era following Alexander's conquests when Greek language, science, and art blended with Egyptian, Persian, and Indian cultures.",
            whyItMatters = "Hellenistic centers like Alexandria and Gandhara fused Mediterranean geometry with Asian astronomy and Buddhist sculpture.",
            eraAnchor = "323 – 31 BCE"
        ),
        GlossaryEntry(
            term = "Satrapy",
            aliases = listOf("satrap", "satrapies"),
            plainDefinition = "A semi-autonomous imperial province governed by a royal official (satrap) responsible for collecting tribute and keeping order.",
            whyItMatters = "Pioneered by Achaemenid Persia, the satrapy system let vast multi-ethnic empires govern locally without crushing regional customs.",
            eraAnchor = "c. 550 – 330 BCE · Persia"
        ),
        GlossaryEntry(
            term = "Dhamma",
            aliases = listOf("Dharma"),
            plainDefinition = "In Ashoka's edicts, an inclusive civic ethic of compassion, truthfulness, religious respect, and non-violence across all communities.",
            whyItMatters = "Ashoka used Dhamma as a unifying moral language to hold a vast, religiously diverse empire together without constant coercion.",
            eraAnchor = "c. 260 BCE · Maurya India"
        ),
        GlossaryEntry(
            term = "Arthashastra",
            plainDefinition = "An ancient Indian treatise on statecraft, economics, taxation, intelligence, and diplomacy attributed to Kautilya.",
            whyItMatters = "It reveals how early South Asian states approached fiscal administration, guild regulation, and pragmatic diplomacy.",
            eraAnchor = "c. 3rd Century BCE – 3rd Century CE"
        ),
        GlossaryEntry(
            term = "Brahmi",
            plainDefinition = "The foundational ancient Indian phonetic script used in Ashoka's rock and pillar edicts.",
            whyItMatters = "Brahmi became the ancestor of almost every modern South and Southeast Asian writing system, from Devanagari to Tamil and Thai.",
            eraAnchor = "c. 3rd Century BCE · India"
        ),
        GlossaryEntry(
            term = "Silk Roads",
            aliases = listOf("Silk Road"),
            plainDefinition = "An interconnected relay network of Central Asian oasis caravan routes and Indian Ocean sea lanes linking East Asia, India, Persia, and the Mediterranean.",
            whyItMatters = "Far more than silk moved along these corridors: paper, zero, Buddhism, Islam, glass, and crops transformed Eurasia.",
            eraAnchor = "c. 130 BCE – 1453 CE"
        ),
        GlossaryEntry(
            term = "Pozzolana",
            plainDefinition = "Volcanic ash mixed with lime and seawater by Roman builders to create concrete that chemically self-heals cracks over centuries.",
            whyItMatters = "Pozzolana concrete made unreinforced domes like the Pantheon and saltwater harbor piers possible across the Mediterranean.",
            eraAnchor = "c. 200 BCE – 400 CE · Rome"
        ),
        GlossaryEntry(
            term = "Byzantium",
            aliases = listOf("Byzantine", "Byzantine Empire"),
            plainDefinition = "The Greek-speaking eastern half of the Roman Empire, centered at Constantinople, which endured a thousand years after Rome's western fall.",
            whyItMatters = "Byzantine jurists preserved Roman civil law (Corpus Juris Civilis) and classical manuscripts that later fueled the Renaissance.",
            eraAnchor = "330 – 1453 CE"
        ),
        GlossaryEntry(
            term = "Long Count",
            plainDefinition = "The Maya base-20 positional calendar counting exact days elapsed since a mythical creation anchor in 3114 BCE.",
            whyItMatters = "Paired with the shell-glyph zero, the Long Count allowed Maya astronomers to date royal reigns and planetary cycles with pinpoint precision.",
            eraAnchor = "c. 36 BCE – 900 CE · Mesoamerica"
        ),
        GlossaryEntry(
            term = "LiDAR",
            plainDefinition = "Airborne laser-scanning technology that penetrates dense forest canopies to map buried ruins, roads, and terraced fields.",
            whyItMatters = "LiDAR transformed Maya archaeology by proving rainforest capitals were dense, engineered garden-cities rather than empty ceremonial temples.",
            eraAnchor = "Modern Archaeological Tech"
        ),
        GlossaryEntry(
            term = "Feudalism",
            aliases = listOf("feudal"),
            plainDefinition = "A decentralized political and economic order in which regional lords held land grants in exchange for military service and local governance.",
            whyItMatters = "When central empires fragmented, land-grant networks kept local order while reducing royal cash taxation and urban coin circulation.",
            eraAnchor = "c. 500 – 1500 CE"
        ),
        GlossaryEntry(
            term = "Pax Mongolica",
            plainDefinition = "The era of relative overland peace, diplomatic passports (paiza), and secure relay stations across Eurasia under unified Mongol rule.",
            whyItMatters = "It lowered long-distance trade costs so dramatically that scholars, merchants, gunpowder, and printing circulated from China to Europe.",
            eraAnchor = "c. 1250 – 1350 CE"
        ),
        GlossaryEntry(
            term = "Mit'a",
            plainDefinition = "The Inca system of rotational public labor service owed by households to build roads, terraces, and state storehouses instead of paying coined taxes.",
            whyItMatters = "Mit'a built 40,000 km of Andean mountain roads without currency—though Spanish colonizers later twisted it into brutal forced silver mining.",
            eraAnchor = "c. 1438 – 1533 CE · Andes"
        ),
        GlossaryEntry(
            term = "Mercantilism",
            aliases = listOf("mercantilist"),
            plainDefinition = "An early modern economic doctrine treating global wealth as a fixed pie—pushing empires to hoard silver, charter monopolies, and control colonies.",
            whyItMatters = "Mercantilist rivalries fueled chartered joint-stock companies like the East India Company and reshaped global trade into colonial extraction.",
            eraAnchor = "c. 1500 – 1800 CE"
        ),
        GlossaryEntry(
            term = "Columbian Exchange",
            plainDefinition = "The permanent biological transfer of crops, livestock, people, and pathogens between Afro-Eurasia and the Americas after 1492.",
            whyItMatters = "Potatoes, maize, and chilies boosted Old World populations, while Afro-Eurasian diseases devastated Indigenous American societies.",
            eraAnchor = "Post-1492 CE"
        ),
        GlossaryEntry(
            term = "Kaikin",
            plainDefinition = "Tokugawa Japan's policy of 'maritime restrictions' controlling foreign trade through designated gateways like Nagasaki, Tsushima, and Satsuma.",
            whyItMatters = "Modern historians use kaikin instead of 'total isolation' because Japan stayed actively connected to Asian diplomacy and Dutch scientific texts.",
            eraAnchor = "1639 – 1853 CE · Japan"
        ),
        GlossaryEntry(
            term = "Rangaku",
            plainDefinition = "'Dutch Studies'—Japanese scholars' systematic translation of European anatomy, astronomy, and physics books imported via Nagasaki.",
            whyItMatters = "Rangaku built an internal scientific literacy that helped Japan industrialize rapidly during the 19th-century Meiji era.",
            eraAnchor = "17th – 19th Century · Japan"
        ),
        GlossaryEntry(
            term = "Magnetic Declination",
            plainDefinition = "The slight angle between magnetic north/south shown by a compass needle and true geographic poles.",
            whyItMatters = "First documented by Song scientist Shen Kuo in 1088 CE, correcting for declination made open-ocean navigation reliably accurate.",
            eraAnchor = "1088 CE · Song China"
        ),
        GlossaryEntry(
            term = "Sovereignty",
            aliases = listOf("Sovereign", "Popular Sovereignty"),
            plainDefinition = "The supreme, independent authority of a people or state to govern itself without external colonial or imperial control.",
            whyItMatters = "Popular sovereignty shifted legitimacy from monarchs to citizens—becoming the rallying cry of both Enlightenment revolutions and India's 'We, the People' Preamble.",
            eraAnchor = "Early Modern – Present"
        ),
        GlossaryEntry(
            term = "Decolonization",
            plainDefinition = "The 20th-century wave in which dozens of Asian, African, and Caribbean nations dismantled European empires to claim political independence.",
            whyItMatters = "It tripled the number of independent states in the UN and gave rise to the Non-Aligned Movement of the Global South.",
            eraAnchor = "1945 – 1975 CE"
        ),
        GlossaryEntry(
            term = "Shramana",
            plainDefinition = "Ancient Indian ascetic and philosophical movements—including Buddhism, Jainism, and Ajivikas—that questioned hereditary Vedic ritualism.",
            whyItMatters = "Shramana thinkers elevated personal ethics, non-violence (ahimsa), and karma, resonating deeply with urban merchants and artisans.",
            eraAnchor = "c. 6th Century BCE · India"
        ),
        GlossaryEntry(
            term = "Sreshthins",
            aliases = listOf("sreshthin", "shreni", "shrenis"),
            plainDefinition = "Wealthy urban merchant-bankers and craft guild leaders in ancient India who financed caravans, credit, and public endowments.",
            whyItMatters = "Guilds acted as self-governing banks and patrons of Buddhist stupas, rock-cut caves, and coastal trade networks.",
            eraAnchor = "c. 600 BCE – 600 CE · India"
        ),
        GlossaryEntry(
            term = "Janapada",
            aliases = listOf("Janapadas", "Mahajanapada", "Mahajanapadas"),
            plainDefinition = "Early territorial states and republics ('footholds of a people') that coalesced across northern India into sixteen major kingdoms.",
            whyItMatters = "Competition among the sixteen Mahajanapadas—especially resource-rich Magadha—birthed India's first standing armies and empires.",
            eraAnchor = "c. 600 – 320 BCE · India"
        ),
        GlossaryEntry(
            term = "Upanishads",
            plainDefinition = "Philosophical dialogues composed in late Vedic India exploring consciousness (Atman), cosmic unity (Brahman), and inner ethical realization.",
            whyItMatters = "They shifted religious focus from expensive fire sacrifices toward inward inquiry, laying core foundations of Indian philosophy.",
            eraAnchor = "c. 800 – 400 BCE · India"
        ),
        GlossaryEntry(
            term = "Sangam",
            plainDefinition = "Classical Tamil literary assemblies in southern India whose anthologies preserve poems by 473 diverse poets—including farmers, merchants, and women.",
            whyItMatters = "Unlike purely royal eulogies, Sangam poetry documents everyday ecology, maritime Roman trade, and lived social texture.",
            eraAnchor = "c. 300 BCE – 300 CE · South India"
        ),
        GlossaryEntry(
            term = "Prashasti",
            aliases = listOf("prashastis"),
            plainDefinition = "A formal Sanskrit court eulogy inscribed on stone pillars or copper plates praising a king's lineage and military triumphs.",
            whyItMatters = "Historians read prashastis critically—celebrating their chronology while cross-checking rival inscriptions for omitted defeats.",
            eraAnchor = "c. 300 – 1200 CE · India"
        ),
        GlossaryEntry(
            term = "Epigraphy",
            aliases = listOf("epigraphic"),
            plainDefinition = "The historical study and decipherment of ancient inscriptions carved onto stone, metal plates, coins, and temple walls.",
            whyItMatters = "Because paper decays in tropical climates, tens of thousands of Indian stone and copper-plate inscriptions form our bedrock evidence.",
            eraAnchor = "Historian's Craft"
        ),
        GlossaryEntry(
            term = "Monsoon",
            aliases = listOf("monsoons"),
            plainDefinition = "Reversing seasonal wind systems across the Indian Ocean that blow northeast in winter and southwest in summer.",
            whyItMatters = "Mastering monsoon wind timing turned the Indian Ocean into a predictable round-trip maritime highway linking Africa, Arabia, India, and China.",
            eraAnchor = "Indian Ocean World"
        ),
        GlossaryEntry(
            term = "Iqta",
            plainDefinition = "A transferable revenue-collection assignment granted by Delhi Sultans to military commanders in lieu of cash salaries.",
            whyItMatters = "Because iqtas were periodically rotated rather than hereditary, sultans initially kept provincial nobles accountable to the center.",
            eraAnchor = "c. 1206 – 1526 CE · Delhi Sultanate"
        ),
        GlossaryEntry(
            term = "Mansabdari",
            aliases = listOf("mansabdar", "mansabdars"),
            plainDefinition = "Akbar's graded Mughal civil-military ranking system assigning every imperial officer a numerical status (zat) and cavalry quota (sawar).",
            whyItMatters = "It integrated Rajput, Persian, Turani, and Indian nobles into one merit-audited imperial bureaucracy tied directly to the crown.",
            eraAnchor = "c. 1571 – 1707 CE · Mughal India"
        ),
        GlossaryEntry(
            term = "Sulh-i-Kul",
            plainDefinition = "'Universal Peace'—Emperor Akbar's state policy of impartial justice and open theological dialogue across all faiths.",
            whyItMatters = "Abolishing discriminatory taxes and convening interfaith debates helped stabilize a diverse empire of over 100 million people.",
            eraAnchor = "Late 16th Century · Mughal India"
        ),
        GlossaryEntry(
            term = "Bhakti",
            plainDefinition = "Devotional spiritual movements across India emphasizing direct personal love for the divine in vernacular everyday languages rather than elite priestly ritual.",
            whyItMatters = "Poet-saints like Kabir, Mirabai, Tukaram, and Andal democratized literature, challenged caste barriers, and shaped regional Indian languages.",
            eraAnchor = "c. 600 – 1700 CE · India"
        ),
        GlossaryEntry(
            term = "Sufi",
            aliases = listOf("Sufism"),
            plainDefinition = "The mystical dimension of Islam emphasizing inner devotion, poetry, music, charity (langar), and shared human compassion.",
            whyItMatters = "Sufi hospices (khanqahs) became cultural bridges across South Asia, blending Persian and local vernacular idioms.",
            eraAnchor = "c. 1100 – 1800 CE"
        ),
        GlossaryEntry(
            term = "Zamindari",
            aliases = listOf("zamindar", "zamindars"),
            plainDefinition = "A land-revenue arrangement formalized under British Permanent Settlement (1793) that made tax collectors hereditary landlords over peasant cultivators.",
            whyItMatters = "Fixed colonial tax demands drove rural indebtedness and famines, fueling agrarian movements and post-independence land reform.",
            eraAnchor = "1793 – 1951 CE · Colonial India"
        ),
        GlossaryEntry(
            term = "Drain of Wealth",
            plainDefinition = "Economist Dadabhai Naoroji's empirical demonstration that colonial taxes, home charges, and trade terms transferred Indian capital to Britain without equivalent return.",
            whyItMatters = "Economic nationalism armed the Indian independence movement with hard fiscal data rather than merely moral appeals.",
            eraAnchor = "Late 19th Century · Colonial India"
        ),
        GlossaryEntry(
            term = "Swaraj",
            plainDefinition = "Literally 'self-rule'—both political independence from colonial empire and ethical self-mastery grounded in local civic empowerment.",
            whyItMatters = "Swaraj united diverse strands of India's freedom struggle around the principle that governance belongs to the people themselves.",
            eraAnchor = "1906 – 1947 CE · Indian Freedom Movement"
        ),
        GlossaryEntry(
            term = "Satyagraha",
            plainDefinition = "'Truth-force'—Mahatma Gandhi's disciplined method of mass non-violent civil resistance against unjust laws.",
            whyItMatters = "From Champaran and the Salt March to global civil rights movements, Satyagraha transformed unarmed moral pressure into political power.",
            eraAnchor = "1906 – 1947 CE"
        ),
        GlossaryEntry(
            term = "Secularism",
            aliases = listOf("Secular"),
            plainDefinition = "A constitutional framework guaranteeing equal freedom of conscience and state impartiality toward all religions and non-believers.",
            whyItMatters = "In India's 1950 Constitution, principled secularism protected pluralism across a continent-sized democracy—affirmed as Basic Structure in S. R. Bommai (1994).",
            eraAnchor = "Modern Constitutionalism"
        ),
        GlossaryEntry(
            term = "Non-Aligned",
            aliases = listOf("Non-Alignment", "Bandung"),
            plainDefinition = "The post-1955 diplomatic strategy of newly independent Asian and African nations choosing cooperation without joining either Cold War superpower military bloc.",
            whyItMatters = "It preserved independent foreign policy space for the Global South while championing anti-colonial solidarity.",
            eraAnchor = "1955 – Present"
        ),
        GlossaryEntry(
            term = "Panchayat",
            aliases = listOf("Panchayati Raj", "Sabha", "Ur"),
            plainDefinition = "Local village or civic assembly traditions—from Chola stone-inscribed assemblies to modern constitutional local self-government.",
            whyItMatters = "Demonstrates a deep subcontinental heritage of grassroots irrigation, dispute resolution, and participatory governance.",
            eraAnchor = "Ancient – Modern India"
        ),
        GlossaryEntry(
            term = "Universal Adult Franchise",
            aliases = listOf("universal suffrage"),
            plainDefinition = "The right of every adult citizen to vote regardless of gender, wealth, literacy, caste, or religion.",
            whyItMatters = "India's 1951–52 election was the largest democratic experiment in history, granting full suffrage on day one rather than after decades of restriction.",
            eraAnchor = "1950 – Present"
        ),
        GlossaryEntry(
            term = "Bureaucracy",
            aliases = listOf("civil exams", "merit recruitment"),
            plainDefinition = "A structured body of salaried, record-keeping officials administering taxes, justice, and public works according to written rules.",
            whyItMatters = "From Han civil exams to Maurya municipal boards, professional bureaucracies let states outlast individual monarchs.",
            eraAnchor = "Classical – Modern"
        ),
        GlossaryEntry(
            term = "Beringia",
            plainDefinition = "The wide Ice Age land bridge connecting Siberia and Alaska when lower sea levels exposed the Bering Strait seafloor.",
            whyItMatters = "Coastal and inland routes across Beringia enabled Homo sapiens to settle North and South America over 15,000 years ago.",
            eraAnchor = "c. 20,000 – 13,000 BCE"
        ),
        // ─── Polity & Constitutional Law Glossary ───────────────────────────
        GlossaryEntry(
            term = "Constitutionalism",
            plainDefinition = "The principle that government power is not unlimited—it must operate strictly inside enforceable higher-law boundaries protecting citizens.",
            whyItMatters = "Having a paper constitution isn't enough; constitutionalism is what separates limited democratic rule from authoritarian 'rule by law.'",
            eraAnchor = "Constitutional Architecture"
        ),
        GlossaryEntry(
            term = "Entrenchment",
            aliases = listOf("entrenched"),
            plainDefinition = "Protecting core constitutional rules behind higher amendment thresholds—like supermajorities or state ratification—than ordinary statutes.",
            whyItMatters = "Entrenchment under Article 368 ensures passing political majorities cannot impulsively erase fundamental liberties or federal balance.",
            eraAnchor = "Article 368 · Polity"
        ),
        GlossaryEntry(
            term = "Basic Structure",
            aliases = listOf("Basic Structure Doctrine"),
            plainDefinition = "The Supreme Court doctrine (Kesavananda Bharati, 1973) that Parliament may amend the Constitution, but can never destroy its core identity—such as democracy, secularism, federalism, and judicial review.",
            whyItMatters = "It acts as India's ultimate constitutional firewall against abusive amendments that would hollow out democracy from within.",
            eraAnchor = "1973 · Kesavananda Bharati"
        ),
        GlossaryEntry(
            term = "Constituent Assembly",
            plainDefinition = "The 299-member deliberative body (1946–1949) elected to draft, debate, and adopt the Constitution of independent India.",
            whyItMatters = "Its 165 days of open, verbatim debates remain a primary window into the framers' democratic and social-justice intentions.",
            eraAnchor = "1946 – 1949 · New Delhi"
        ),
        GlossaryEntry(
            term = "Constitutional Morality",
            plainDefinition = "A civic commitment—invoked by Dr. Ambedkar—to uphold constitutional norms, peaceful procedures, and minority dignity even when majoritarian passions run hot.",
            whyItMatters = "Courts today cite constitutional morality to test laws against equal dignity rather than popular prejudice.",
            eraAnchor = "4 Nov 1948 · CAD Vol. VII"
        ),
        GlossaryEntry(
            term = "Preamble",
            plainDefinition = "The opening charter statement declaring 'We, the People of India' as sovereign and setting out the Republic's core values: Justice, Liberty, Equality, and Fraternity.",
            whyItMatters = "Recognized in Kesavananda Bharati (1973) as an integral part of the Constitution, it guides how judges interpret ambiguous Articles.",
            eraAnchor = "Adopted 26 Nov 1949"
        ),
        GlossaryEntry(
            term = "Republic",
            plainDefinition = "A state whose head of state (the President) is elected directly or indirectly by the people rather than inheriting office by monarchy.",
            whyItMatters = "In a republic, every public office is open to every citizen without hereditary privilege.",
            eraAnchor = "26 Jan 1950 · India"
        ),
        GlossaryEntry(
            term = "Fraternity",
            plainDefinition = "Civic solidarity and mutual respect among diverse citizens—paired in India's Preamble with individual dignity and national unity.",
            whyItMatters = "Dr. Ambedkar warned that without fraternity, liberty and equality remain fragile abstractions rather than lived democracy.",
            eraAnchor = "Preamble · 1949"
        ),
        GlossaryEntry(
            term = "Union of States",
            plainDefinition = "Article 1's deliberate description of India as an indestructible federal union formed without a treaty among sovereign states—and therefore carrying zero right of secession.",
            whyItMatters = "It balances genuine state legislative autonomy with strong safeguards for national territorial integrity.",
            eraAnchor = "Article 1 · Constitution"
        ),
        GlossaryEntry(
            term = "Quasi-Federal",
            plainDefinition = "Constitutional scholar K. C. Wheare's term for a federal system like India's that divides powers between Union and states yet tilts toward the center during emergencies and state reorganization.",
            whyItMatters = "Understanding India's union-tilted federalism explains why Article 3, All-India Services, and central emergency powers coexist with state assemblies.",
            eraAnchor = "Indian Federalism"
        ),
        GlossaryEntry(
            term = "Single Citizenship",
            plainDefinition = "A citizenship design where every resident holds one national Indian citizenship rather than separate national and state citizenships as in the United States.",
            whyItMatters = "It guarantees uniform political and civil mobility from Kashmir to Kanyakumari regardless of a citizen's state of birth.",
            eraAnchor = "Part II · Articles 5–11"
        ),
        GlossaryEntry(
            term = "Rule of Law",
            plainDefinition = "A. V. Dicey's principle that law—not arbitrary official whim—rules supreme, and every official and citizen answers before the same ordinary courts.",
            whyItMatters = "Embedded in Article 14, Rule of Law prevents governments from inventing special legal immunity for the powerful.",
            eraAnchor = "Article 14 · Polity"
        ),
        GlossaryEntry(
            term = "Substantive Equality",
            aliases = listOf("Equal Protection"),
            plainDefinition = "The principle that real fairness requires addressing deep historical and social disadvantages rather than treating unequal people identically on paper.",
            whyItMatters = "It anchors affirmative action under Articles 15 and 16 as a core expression of equality—not an exception to it.",
            eraAnchor = "Articles 14 – 16"
        ),
        GlossaryEntry(
            term = "Fundamental Rights",
            aliases = listOf("Part III"),
            plainDefinition = "The core enforceable liberties guaranteed to citizens and persons in Part III (Articles 12–35) of the Constitution, shielded directly by constitutional courts.",
            whyItMatters = "Any law inconsistent with Fundamental Rights is void under Article 13—turning liberties into hard legal checks on Parliament and executives.",
            eraAnchor = "Part III · Articles 12–35"
        ),
        GlossaryEntry(
            term = "Reasonable Restrictions",
            aliases = listOf("reasonable restriction"),
            plainDefinition = "Explicit, narrow, judicially reviewable grounds—like public order, sovereignty, or incitement—on which Parliament may proportionately bound Article 19 freedoms.",
            whyItMatters = "Because courts test whether every restriction is proportionate, the state cannot censor speech merely because criticism feels uncomfortable.",
            eraAnchor = "Article 19(2)–(6)"
        ),
        GlossaryEntry(
            term = "Procedure Established by Law",
            plainDefinition = "The textual phrase in Article 21 originally read narrowly in A. K. Gopalan (1950) to mean courts only checked whether a statute was properly enacted—not whether it was fair.",
            whyItMatters = "Its 1978 transformation in Maneka Gandhi is the single biggest turning point in Indian liberty jurisprudence.",
            eraAnchor = "Article 21 · 1950"
        ),
        GlossaryEntry(
            term = "Due Process",
            aliases = listOf("Golden Triangle"),
            plainDefinition = "The constitutional safeguard—imported into Article 21 by Maneka Gandhi (1978)—demanding that any law depriving life or liberty must be substantively fair, just, and non-arbitrary.",
            whyItMatters = "Uniting Articles 14, 19, and 21 into a 'Golden Triangle,' due process prevents harsh laws from hiding behind formal procedure.",
            eraAnchor = "1978 · Maneka Gandhi"
        ),
        GlossaryEntry(
            term = "Proportionality",
            aliases = listOf("Proportionality Test"),
            plainDefinition = "The four-step judicial ruler formalized in Puttaswamy (2017) testing whether a rights-limiting law is legal, serves a legitimate aim, is the least intrusive option, and balances liberty against harm.",
            whyItMatters = "It gives judges a disciplined, transparent method to police surveillance, internet shutdowns, and executive overreach.",
            eraAnchor = "2017 · Puttaswamy"
        ),
        GlossaryEntry(
            term = "Judicial Review",
            plainDefinition = "The constitutional power of the Supreme Court and High Courts to examine legislative Acts and executive orders and strike them down if they violate the Constitution.",
            whyItMatters = "Affirmed as Basic Structure in Minerva Mills (1980) and L. Chandra Kumar (1997), judicial review keeps every branch inside its constitutional boundaries.",
            eraAnchor = "Articles 13, 32 & 226"
        ),
        GlossaryEntry(
            term = "Separation of Powers",
            plainDefinition = "Dividing state authority across three distinct branches—Legislature (lawmaking), Executive (enforcement), and Judiciary (adjudication)—so no single branch monopolizes power.",
            whyItMatters = "India blends executive-legislative accountability in Parliament while insulating an independent judiciary to check both.",
            eraAnchor = "Constitutional Design"
        ),
        GlossaryEntry(
            term = "Writ",
            aliases = listOf("Writs", "Article 32"),
            plainDefinition = "A formal, fast-track written command issued by the Supreme Court (Art. 32) or a High Court (Art. 226) enforcing Fundamental Rights and restraining unlawful state action.",
            whyItMatters = "Dr. Ambedkar called Article 32 the Constitution's 'heart and soul' because rights without an enforceable writ are mere paper promises.",
            eraAnchor = "Articles 32 & 226"
        ),
        GlossaryEntry(
            term = "Habeas Corpus",
            plainDefinition = "Literally 'to have the body'—a writ ordering authorities or private captors to produce a detained person in court immediately so judges can test whether the detention is lawful.",
            whyItMatters = "It is personal liberty's fastest shield against illegal arrest or secret detention.",
            eraAnchor = "Prerogative Writ I"
        ),
        GlossaryEntry(
            term = "Mandamus",
            plainDefinition = "Literally 'we command'—a writ directing a public official, agency, or lower tribunal to perform a mandatory legal duty they have wrongfully refused or neglected.",
            whyItMatters = "Mandamus stops bureaucratic stonewalling by legally compelling public authorities to execute statutory duties.",
            eraAnchor = "Prerogative Writ II"
        ),
        GlossaryEntry(
            term = "Prohibition",
            plainDefinition = "A preventive writ issued by a higher court forbidding a lower court or tribunal from continuing a proceeding beyond its legal jurisdiction.",
            whyItMatters = "It halts jurisdictional overreach BEFORE an unlawful decision is finalized.",
            eraAnchor = "Prerogative Writ III"
        ),
        GlossaryEntry(
            term = "Certiorari",
            plainDefinition = "Literally 'to be certified'—a curative writ quashing a completed order of a lower court or tribunal that acted without jurisdiction or violated natural justice.",
            whyItMatters = "While Prohibition prevents an ongoing overstep, Certiorari erases an unlawful tribunal order after it has been passed.",
            eraAnchor = "Prerogative Writ IV"
        ),
        GlossaryEntry(
            term = "Quo Warranto",
            plainDefinition = "Literally 'by what authority?'—a writ requiring the holder of a public office to prove they legally qualify to occupy it.",
            whyItMatters = "Any interested citizen can invoke Quo Warranto to remove an unlawful usurper from a statutory or constitutional post.",
            eraAnchor = "Prerogative Writ V"
        ),
        GlossaryEntry(
            term = "Directive Principles",
            aliases = listOf("DPSP", "Directive Principles of State Policy", "Part IV"),
            plainDefinition = "Non-justiciable socio-economic and civic goals in Part IV (Articles 36–51) instructing governments to pursue welfare, fair wages, legal aid, and environmental stewardship.",
            whyItMatters = "Minerva Mills (1980) held that harmony between Part III Rights and Part IV Directives is one of the twin wheels of India's constitutional chariot.",
            eraAnchor = "Part IV · Articles 36–51"
        ),
        GlossaryEntry(
            term = "Collective Responsibility",
            aliases = listOf("Article 75", "Article 75(3)"),
            plainDefinition = "The core parliamentary principle under Article 75(3) that the entire Council of Ministers stands or falls together before the directly elected Lok Sabha.",
            whyItMatters = "Ministers may debate privately in Cabinet, yet must defend decisions publicly as one team—and resign together if they lose a Lok Sabha No-Confidence Motion.",
            eraAnchor = "Article 75(3) · Parliament"
        ),
        GlossaryEntry(
            term = "No-Confidence Motion",
            aliases = listOf("No-Confidence Motions"),
            plainDefinition = "A formal Lok Sabha floor test (requiring support from at least 50 MPs) asking whether the House still trusts the Prime Minister and Council of Ministers.",
            whyItMatters = "It needs zero stated grounds; if passed by a simple majority in the Lok Sabha, the entire Union ministry must resign immediately.",
            eraAnchor = "Lok Sabha Rule 198"
        ),
        GlossaryEntry(
            term = "Question Hour",
            aliases = listOf("Zero Hour"),
            plainDefinition = "The opening sixty minutes of a parliamentary sitting when MPs cross-examine Cabinet ministers through Starred oral questions and unscripted follow-ups (followed by informal Zero Hour urgent notices).",
            whyItMatters = "Question Hour makes Dr. Ambedkar's ideal of 'daily executive assessment' real on the public record.",
            eraAnchor = "Sansad Bhavan · 1952"
        ),
        GlossaryEntry(
            term = "Aid and Advice",
            aliases = listOf("Article 74"),
            plainDefinition = "Article 74's rule that the President exercises executive powers according to the Council of Ministers' binding advice—with a 44th Amendment right to return advice once for reconsideration.",
            whyItMatters = "It ensures elected representatives accountable to Lok Sabha—rather than an indirectly elected head of state—drive national policy.",
            eraAnchor = "Article 74 · 42nd & 44th Amendments"
        ),
        GlossaryEntry(
            term = "Pocket Veto",
            aliases = listOf("Article 111"),
            plainDefinition = "The President's quiet power under Article 111 to keep an ordinary bill pending indefinitely without signing or returning it, because the Constitution specifies no decision deadline.",
            whyItMatters = "Used famously by President Zail Singh on the 1986 Postal Bill, it gives India's President a 'deeper pocket' than the 10-day US presidential veto window.",
            eraAnchor = "Article 111 · 1986"
        ),
        GlossaryEntry(
            term = "Ordinance",
            aliases = listOf("Ordinances", "Article 123", "D. C. Wadhwa"),
            plainDefinition = "A temporary executive law carrying the full force of an Act of Parliament, promulgated by the President under Article 123 only when Parliament is in recess and urgent action is required.",
            whyItMatters = "Every Ordinance lapses six weeks after Parliament reassembles unless approved; D. C. Wadhwa (1987) branded serial re-promulgation a 'fraud on the Constitution.'",
            eraAnchor = "Article 123 · D. C. Wadhwa"
        ),
        GlossaryEntry(
            term = "Money Bill",
            aliases = listOf("Money Bills", "Article 110"),
            plainDefinition = "A bill certified by the Lok Sabha Speaker under Article 110 as dealing ONLY with Union taxation, borrowing, or Consolidated Fund spending.",
            whyItMatters = "Money Bills start solely in Lok Sabha and the Rajya Sabha gets just 14 days to suggest non-binding changes—making mislabeling non-tax laws a major bicameral controversy.",
            eraAnchor = "Article 110 · Parliament"
        ),
        GlossaryEntry(
            term = "Joint Sitting",
            aliases = listOf("Joint Sittings", "Article 108"),
            plainDefinition = "A rare combined session of both Lok Sabha and Rajya Sabha summoned by the President under Article 108 (and chaired by the Lok Sabha Speaker) to resolve a deadlock over an Ordinary Bill.",
            whyItMatters = "Used only three times in Indian history (1961, 1978, 2002), Joint Sittings are strictly forbidden for Money Bills and Constitutional Amendments.",
            eraAnchor = "Article 108 · Parliament"
        ),
        GlossaryEntry(
            term = "Standing Committee",
            aliases = listOf("Standing Committees", "DRSC", "DRSCs"),
            plainDefinition = "Permanent cross-party parliamentary panels—including 24 Department-Related Standing Committees (DRSCs)—that scrutinize bills, budgets, and ministries behind closed doors without rigid party whips.",
            whyItMatters = "Acting as 'mini-Parliaments,' committees summon independent experts and fix technical legal flaws away from televised grandstanding.",
            eraAnchor = "1993 Reform · Parliament"
        ),
        GlossaryEntry(
            term = "Tenth Schedule",
            aliases = listOf("Anti-Defection", "Anti-Defection Law", "52nd Amendment"),
            plainDefinition = "Inserted by the 52nd Amendment (1985) to halt 'Aaya Ram Gaya Ram' floor-crossing by disqualifying legislators who switch parties or vote against a party whip.",
            whyItMatters = "While curbing lone defections, it sparked a fierce democratic paradox by weakening MP independence on everyday policy bills while preserving 2/3rd mergers.",
            eraAnchor = "52nd Amendment · 1985"
        ),
        GlossaryEntry(
            term = "Party Whip",
            aliases = listOf("party whips", "three-line whip"),
            plainDefinition = "A formal written directive issued by a political party's chief whip instructing every party legislator exactly how to vote on the floor of the House.",
            whyItMatters = "Under Paragraph 2(1)(b) of India's Tenth Schedule, defying a party whip on ANY bill risks instant loss of one's elected seat.",
            eraAnchor = "Tenth Schedule · Para 2"
        ),
        GlossaryEntry(
            term = "Kihoto Hollohan",
            plainDefinition = "The landmark 1992 5-judge Supreme Court verdict upholding the Tenth Schedule while striking down Paragraph 7's court ban—ruling that a Speaker deciding defection petitions acts as a reviewable tribunal.",
            whyItMatters = "It ensured partisan Speakers cannot shield illegal or biased disqualification decisions from High Court and Supreme Court scrutiny.",
            eraAnchor = "1992 · Supreme Court"
        ),
        GlossaryEntry(
            term = "Integrated Judiciary",
            aliases = listOf("Article 131", "Article 143"),
            plainDefinition = "India's single unified court hierarchy—District Courts, State High Courts, and Supreme Court—enforcing both central and state laws without separate federal and state tracks.",
            whyItMatters = "It ensures consistent protection of Fundamental Rights nationwide while letting the Supreme Court act as exclusive federal umpire under Article 131.",
            eraAnchor = "Articles 124 – 147"
        ),
        GlossaryEntry(
            term = "Article 368",
            aliases = listOf("constituent power"),
            plainDefinition = "The constitutional clause setting out Parliament's tiered power and procedure to amend the Constitution—subject to Basic Structure limits since Kesavananda Bharati (1973).",
            whyItMatters = "Minerva Mills (1980) confirmed that limited amending power under Article 368 is itself an unamendable pillar of Indian constitutionalism.",
            eraAnchor = "Part XX · Article 368"
        ),
        GlossaryEntry(
            term = "Kesavananda Bharati",
            aliases = listOf("Golaknath"),
            plainDefinition = "The historic April 24, 1973 13-judge Supreme Court judgment (7–6) resolving a 22-year showdown after Shankari Prasad and Golaknath by creating the Basic Structure Doctrine.",
            whyItMatters = "It allowed Parliament to amend every Article—including Part III—while forbidding any amendment that destroys the Constitution's core democratic identity.",
            eraAnchor = "24 Apr 1973 · 13-Judge Bench"
        ),
        GlossaryEntry(
            term = "ADM Jabalpur",
            aliases = listOf("Internal Emergency", "Article 352"),
            plainDefinition = "The infamous 1976 Emergency-era Supreme Court judgment (4–1) holding that detainees had no Habeas Corpus standing while Article 21 was suspended—remembered for Justice H. R. Khanna's lone dissent.",
            whyItMatters = "Directly triggered the 44th Amendment (1978) making Articles 20–21 non-suspendable, and was formally overruled by Puttaswamy in 2017.",
            eraAnchor = "28 Apr 1976 · Habeas Corpus Case"
        ),
        GlossaryEntry(
            term = "42nd Amendment",
            aliases = listOf("Mini-Constitution"),
            plainDefinition = "The sweeping 1976 Emergency-era amendment—nicknamed the 'Mini-Constitution'—that added 'Socialist', 'Secular', 'Integrity', Fundamental Duties, binding Art. 74 advice, and tried to ban court review of amendments.",
            whyItMatters = "Its executive overreach prompted both the 44th Amendment's democratic rollback and Minerva Mills' (1980) invalidation of Article 368(4)–(5).",
            eraAnchor = "Nov 1976 · Emergency Era"
        ),
        GlossaryEntry(
            term = "44th Amendment",
            aliases = listOf("armed rebellion"),
            plainDefinition = "The 1978 post-Emergency constitutional recovery Act replacing 'internal disturbance' with 'armed rebellion,' requiring written Cabinet advice for Emergencies, and insulating Articles 20 and 21 permanently.",
            whyItMatters = "It also gave the President a one-time right to return Cabinet advice under Article 74, fortifying India against future executive abuse.",
            eraAnchor = "1978 · Constitutional Recovery"
        ),
        GlossaryEntry(
            term = "Collegium",
            aliases = listOf("Three Judges Cases"),
            plainDefinition = "India's judge-led appointment panel (Chief Justice plus four senior-most Supreme Court justices) forged in the Second (1993) and Third (1998) Judges Cases to interpret Article 124 'consultation' as binding concurrence.",
            whyItMatters = "Created to block political court-packing after the 1970s supersessions, it remains at the center of debates over judicial transparency.",
            eraAnchor = "1993 & 1998 · Art. 124"
        ),
        GlossaryEntry(
            term = "NJAC",
            aliases = listOf("National Judicial Appointments Commission", "99th Amendment"),
            plainDefinition = "The six-member National Judicial Appointments Commission created by the 99th Amendment (2014)—combining three senior judges, the Law Minister, and two eminent persons—to replace the Collegium.",
            whyItMatters = "Struck down 4–1 by the Supreme Court in October 2015 for compromising judicial primacy under Basic Structure, sparking Justice Chelameswar's famous transparency dissent.",
            eraAnchor = "16 Oct 2015 · 99th Amendment"
        ),
        GlossaryEntry(
            term = "Public Interest Litigation",
            aliases = listOf("PIL", "epistolary jurisdiction"),
            plainDefinition = "Judicial innovation pioneered by Justices Bhagwati and Krishna Iyer (Hussainara Khatoon, S. P. Gupta) allowing any public-spirited citizen—even via a letter or postcard—to move constitutional courts on behalf of marginalized groups.",
            whyItMatters = "PIL democratized Articles 32 and 226 for millions of vulnerable Indians, inspiring constitutional rights charters in South Africa and Kenya.",
            eraAnchor = "1979 – 1981 · Supreme Court"
        ),
        GlossaryEntry(
            term = "Locus Standi",
            plainDefinition = "The traditional legal rule requiring a petitioner to show direct personal injury before a court will hear their lawsuit.",
            whyItMatters = "Relaxing strict locus standi gave birth to Indian Public Interest Litigation (PIL), letting advocates defend undertrials, bonded laborers, and shared environments.",
            eraAnchor = "Constitutional Procedure"
        ),
        GlossaryEntry(
            term = "Judicial Activism",
            aliases = listOf("judicial deference"),
            plainDefinition = "Proactive judicial interpretation expanding constitutional remedies and issuing structural directions to protect rights when executives or legislatures fail to act.",
            whyItMatters = "Celebrated for landmark dignity rulings from Maneka Gandhi to Vishaka, yet balanced against judicial deference so unelected benches do not usurp elected policy.",
            eraAnchor = "Modern Indian Judiciary"
        ),
        GlossaryEntry(
            term = "Seventh Schedule",
            aliases = listOf("Article 246", "Union List", "State List", "Concurrent List"),
            plainDefinition = "The constitutional ledger under Article 246 dividing lawmaking subjects into three lists: the Union List (defense, currency, banking), State List (police, public health, agriculture), and Concurrent List (education, forests, criminal law).",
            whyItMatters = "It forms the backbone of Indian federalism; whenever Union and State laws clash on a Concurrent subject, Union law prevails under Article 254 unless the State law gets presidential assent.",
            eraAnchor = "Article 246 · Seventh Schedule"
        ),
        GlossaryEntry(
            term = "Residuary Powers",
            aliases = listOf("Article 248"),
            plainDefinition = "Lawmaking authority over any novel subject not listed in the Union, State, or Concurrent Lists—such as cybercrime, space law, or digital taxation—vested exclusively in Parliament under Article 248.",
            whyItMatters = "Modeled on Canada rather than the US (where states keep unlisted powers), Article 248 gave India's Union decisive adaptability over emerging technologies.",
            eraAnchor = "Article 248 · Federalism"
        ),
        GlossaryEntry(
            term = "Asymmetric Federalism",
            aliases = listOf("Article 371", "Sixth Schedule"),
            plainDefinition = "A constitutional design granting tailored institutional protections, customary-law autonomy, or special councils to specific states and tribal regions rather than enforcing identical one-size-fits-all rules.",
            whyItMatters = "Provisions like Article 371(A)–(J) and Sixth Schedule Autonomous District Councils helped hold India's immense linguistic and ethnic diversity together democratically.",
            eraAnchor = "Article 371 · Sixth Schedule"
        ),
        GlossaryEntry(
            term = "Article 356",
            aliases = listOf("President's Rule", "President’s Rule"),
            plainDefinition = "The emergency clause allowing the Union government to suspend an elected State Cabinet and place a State under direct central administration if its constitutional machinery has broken down.",
            whyItMatters = "Invoked over a hundred times between 1950 and 1994—often for partisan ends—until S. R. Bommai subjected every proclamation to judicial review and mandatory floor tests.",
            eraAnchor = "Article 356 · Union-State Relations"
        ),
        GlossaryEntry(
            term = "Floor Test",
            aliases = listOf("floor tests"),
            plainDefinition = "An open, recorded confidence vote held inside the State Legislative Assembly (or Lok Sabha) to verify objectively whether a Chief Minister or Prime Minister commands a legislative majority.",
            whyItMatters = "In S. R. Bommai (1994), the Supreme Court mandated that a government's majority must be tested strictly on the Assembly floor—never in a Governor's private drawing room.",
            eraAnchor = "S. R. Bommai · 1994"
        ),
        GlossaryEntry(
            term = "S. R. Bommai",
            aliases = listOf("Bommai", "Bommai judgment"),
            plainDefinition = "The landmark 1994 nine-judge Supreme Court verdict declaring federalism and secularism part of the Basic Structure and curbing arbitrary use of Article 356.",
            whyItMatters = "It empowered courts to restore a wrongfully dissolved State Assembly, transforming President's Rule from a routine political weapon into a rare constitutional last resort.",
            eraAnchor = "1994 · 9-Judge Bench"
        ),
        GlossaryEntry(
            term = "Sarkaria Commission",
            aliases = listOf("Punchhi Commission"),
            plainDefinition = "The landmark Union-State Relations Commission chaired by Justice R. S. Sarkaria (1983–1988)—later complemented by the Punchhi Commission (2007)—that mapped reforms to keep Governors non-partisan and federalism cooperative.",
            whyItMatters = "Its blueprint directly shaped the Supreme Court's S. R. Bommai safeguards and led to the permanent Inter-State Council in 1990.",
            eraAnchor = "1983 – 1988 · Federal Reform"
        ),
        GlossaryEntry(
            term = "Finance Commission",
            aliases = listOf("Article 280", "Fifteenth Finance Commission"),
            plainDefinition = "An independent quasi-judicial constitutional body appointed every five years under Article 280 to recommend how central tax revenues are shared vertically with States and horizontally among States.",
            whyItMatters = "Because the Union collects most buoyant taxes while States fund schools, hospitals, and police, Article 280 prevents fiscal federalism from becoming partisan patronage.",
            eraAnchor = "Article 280 · Fiscal Federalism"
        ),
        GlossaryEntry(
            term = "Horizontal Devolution",
            aliases = listOf("vertical devolution"),
            plainDefinition = "The Finance Commission formula dividing the States' collective share of central taxes among individual States using weighted criteria like income distance, population, forest cover, and demographic performance.",
            whyItMatters = "It balances equity for poorer regions against incentives for wealthier or population-stabilizing States—the heart of India's fiscal cohesion.",
            eraAnchor = "Article 280 · Tax Sharing"
        ),
        GlossaryEntry(
            term = "GST Council",
            aliases = listOf("Article 279A", "101st Amendment"),
            plainDefinition = "The constitutional federal council created by the 101st Amendment (2016) under Article 279A—chaired by the Union Finance Minister with every State Finance Minister—governing India's unified Goods and Services Tax.",
            whyItMatters = "With the Union holding 1/3rd voting weight, States holding 2/3rds, and decisions requiring a 3/4th majority, neither tier can unilaterally alter national indirect taxes.",
            eraAnchor = "101st Amendment · 2016"
        ),
        GlossaryEntry(
            term = "Pooled Sovereignty",
            aliases = listOf("cooperative federalism"),
            plainDefinition = "The constitutional arrangement where both the Union and States voluntarily surrender unilateral tax or policy power into a shared decision-making forum like the GST Council.",
            whyItMatters = "In Mohit Minerals (2022), the Supreme Court clarified that GST Council recommendations remain persuasive—preserving Parliament and State Assemblies' simultaneous legislative autonomy.",
            eraAnchor = "Article 246A & 279A"
        ),
        GlossaryEntry(
            term = "Inter-State Council",
            aliases = listOf("Article 263", "Article 262", "NITI Aayog"),
            plainDefinition = "The permanent constitutional coordination forum under Article 263—established in 1990 on Sarkaria Commission advice—uniting the Prime Minister and all Chief Ministers to resolve inter-state policy disputes.",
            whyItMatters = "Alongside Article 262 river-water tribunals and NITI Aayog's Governing Council, it supplies institutional dialogue channels so regional friction does not fracture national unity.",
            eraAnchor = "Article 263 · 1990"
        ),
        GlossaryEntry(
            term = "Article 324",
            aliases = listOf("Election Commission", "ECI"),
            plainDefinition = "The constitutional clause vesting the superintendence, direction, and control of Parliament, State Assembly, Presidential, and Vice-Presidential elections in an independent Election Commission of India (ECI).",
            whyItMatters = "Insulated by Supreme Court-level removal protection for the Chief Election Commissioner, Article 324 enables peaceful democratic power transfers across nearly one billion voters.",
            eraAnchor = "Article 324 · Part XV"
        ),
        GlossaryEntry(
            term = "Model Code of Conduct",
            aliases = listOf("MCC"),
            plainDefinition = "A consensus-based code of electoral ethics enforced by the Election Commission from the moment election dates are announced, barring ruling governments from announcing new schemes or misusing official machinery.",
            whyItMatters = "Though non-statutory, its vigorous enforcement since the 1990s leveled the playing field between incumbents and challengers across India.",
            eraAnchor = "Electoral Integrity · ECI"
        ),
        GlossaryEntry(
            term = "VVPAT",
            aliases = listOf("Voter-Verified Paper Audit Trail", "EVM", "EVMs"),
            plainDefinition = "Voter-Verified Paper Audit Trail—a printer attached to an Electronic Voting Machine (EVM) that displays a physical paper slip for seven seconds before dropping it into a sealed audit box.",
            whyItMatters = "Combined with non-networked EVMs and random VVPAT cross-tallies, it anchors voter verifiability and public trust in high-scale elections.",
            eraAnchor = "Electoral Technology · ECI"
        ),
        GlossaryEntry(
            term = "Electoral Bonds",
            aliases = listOf("ADR v. Union of India"),
            plainDefinition = "Anonymous bearer instruments introduced in 2018 allowing individuals and corporations to donate unlimited funds to political parties without public disclosure—unanimously struck down in February 2024.",
            whyItMatters = "A 5-judge Supreme Court bench held that anonymous corporate funding violated voters' Article 19(1)(a) right to know who finances the parties seeking their vote.",
            eraAnchor = "Feb 2024 · Supreme Court"
        ),
        GlossaryEntry(
            term = "CAG",
            aliases = listOf("Comptroller and Auditor General", "Article 148"),
            plainDefinition = "India's supreme public auditor under Article 148, enjoying Supreme Court-judge removal security and barred from post-retirement government jobs so it can audit Union and State accounts without fear.",
            whyItMatters = "Dr. Ambedkar called the CAG 'probably the most important officer in the Constitution' because financial accountability guards every rupee of taxpayers' money.",
            eraAnchor = "Article 148 · Watchdogs"
        ),
        GlossaryEntry(
            term = "Public Accounts Committee",
            aliases = listOf("PAC"),
            plainDefinition = "A 22-member cross-party parliamentary committee (15 Lok Sabha, 7 Rajya Sabha)—conventionally chaired by an Opposition MP since 1967—that examines CAG audit reports and summons ministry secretaries.",
            whyItMatters = "Because the CAG cannot prosecute or pass budgets itself, the PAC acts as its parliamentary sword, turning dry audit findings into democratic executive accountability.",
            eraAnchor = "Parliamentary Audit · PAC"
        ),
        GlossaryEntry(
            term = "UPSC",
            aliases = listOf("Union Public Service Commission", "Article 315", "All-India Services"),
            plainDefinition = "The independent constitutional recruiting body under Article 315 selecting officers for the All-India Services (IAS, IPS, IFoS) and Central Services strictly through merit-based open examinations.",
            whyItMatters = "By insulating civil-service recruitment from political patronage, UPSC enables a permanent, non-partisan bureaucracy able to serve successive rival governments.",
            eraAnchor = "Articles 315 – 323"
        ),
        GlossaryEntry(
            term = "Right to Information",
            aliases = listOf("RTI", "RTI Act"),
            plainDefinition = "The landmark 2005 statutory empowerment—rooted in Article 19(1)(a)—giving every Indian citizen the enforceable right to inspect public files and demand official replies within 30 days.",
            whyItMatters = "Born from Rajasthan's grassroots MKSS public audits, RTI converted ordinary citizens into everyday watchdogs over ration shops, budgets, and ministries.",
            eraAnchor = "RTI Act · 2005"
        ),
        GlossaryEntry(
            term = "Gram Sabha",
            aliases = listOf("Article 243A"),
            plainDefinition = "The permanent constitutional village assembly under Article 243A comprising every registered voter in a village Panchayat, empowered to approve local budgets, select welfare beneficiaries, and conduct social audits.",
            whyItMatters = "Unlike Parliament or State Assemblies, the Gram Sabha practices direct democracy—putting village residents face-to-face with their elected Sarpanch.",
            eraAnchor = "Article 243A · 73rd Amendment"
        ),
        GlossaryEntry(
            term = "73rd Amendment",
            aliases = listOf("74th Amendment", "Panchayati Raj", "Eleventh Schedule", "Twelfth Schedule", "3Fs"),
            plainDefinition = "The landmark 1992 constitutional amendments (paired with the 74th for cities) elevating rural Panchayats and urban Municipalities to a mandatory third tier of democracy with regular elections and 1/3rd reservation for women.",
            whyItMatters = "They empowered over three million elected grassroots leaders—nearly half women—though real local autonomy still depends on States devolving the '3Fs': Funds, Functions, and Functionaries.",
            eraAnchor = "Part IX & IXA · 1992"
        ),
        GlossaryEntry(
            term = "State Capacity",
            aliases = listOf("infrastructural power", "Weberian state"),
            plainDefinition = "A state's practical administrative ability to collect taxes fairly, enforce law impartially, secure territory, and deliver public services across every district—distinct from regime type.",
            whyItMatters = "As Max Weber and Francis Fukuyama showed, high state capacity determines whether constitutional promises actually translate into safe streets, schools, and clean water.",
            eraAnchor = "Weber & Mann · State Theory"
        ),
        GlossaryEntry(
            term = "Polyarchy",
            aliases = listOf("public contestation", "associational autonomy"),
            plainDefinition = "Robert Dahl's empirical benchmark for real-world democracy ('rule by the many'), requiring both inclusive adult participation AND free public contestation backed by independent media and opposition autonomy.",
            whyItMatters = "It shatters the 'electoralist fallacy' by proving elections without free speech, independent news, and genuine opposition odds do not constitute democracy.",
            eraAnchor = "Robert A. Dahl · 1971"
        ),
        GlossaryEntry(
            term = "Illiberal Democracy",
            aliases = listOf("constitutional liberalism"),
            plainDefinition = "Fareed Zakaria's term for political systems that hold competitive popular elections while eroding constitutional liberalism—weakening independent courts, press freedom, and minority rights.",
            whyItMatters = "It highlights why selecting leaders by majority vote and limiting what winners can do to critics are two distinct democratic pillars.",
            eraAnchor = "Fareed Zakaria · 1997"
        ),
        GlossaryEntry(
            term = "Majoritarian Democracy",
            aliases = listOf("Majoritarian"),
            plainDefinition = "Arend Lijphart's winner-take-all democratic pole concentrating power in a single-party cabinet backed by a bare parliamentary majority so rulers can govern decisively and voters know clearly whom to blame.",
            whyItMatters = "Excels at speed and clarity of accountability, yet can alienate permanent demographic minorities in deeply segmented societies.",
            eraAnchor = "Arend Lijphart · 1999"
        ),
        GlossaryEntry(
            term = "Consensus Democracy",
            aliases = listOf("Consociational", "consociationalism"),
            plainDefinition = "Arend Lijphart's power-sharing democratic pole dispersing authority across multiparty coalitions, proportional representation, federalism, and independent courts so as many communities as possible govern together.",
            whyItMatters = "Across 36 democracies, Lijphart found consensus systems matched majoritarian economic performance while delivering higher representation, turnout, and peace in diverse nations.",
            eraAnchor = "Arend Lijphart · 1999"
        ),
        GlossaryEntry(
            term = "Competitive Authoritarianism",
            aliases = listOf("hybrid regime", "hybrid regimes"),
            plainDefinition = "Steven Levitsky and Lucan Way's category for modern hybrid regimes where multiparty elections and courts remain legal, yet incumbents systematically tilt state media, tax audits, and election referees.",
            whyItMatters = "It explains why twenty-first-century democratic erosion usually happens through subtle legal and financial tilting rather than open military coups.",
            eraAnchor = "Levitsky & Way · 2010"
        ),
        GlossaryEntry(
            term = "Selectorate Theory",
            aliases = listOf("winning coalition"),
            plainDefinition = "Bruce Bueno de Mesquita's political-survival model comparing the size of a ruler's essential 'winning coalition' (W) against the broader 'selectorate' (S) to predict governance quality.",
            whyItMatters = "When W is tiny, leaders stay in power cheaply via crony payoffs; when W is millions of voters, building broad public goods like schools and roads is the smartest survival strategy.",
            eraAnchor = "Bueno de Mesquita · 2003"
        ),
        GlossaryEntry(
            term = "Dual Legitimacy",
            aliases = listOf("dual democratic legitimacy", "temporal rigidity"),
            plainDefinition = "Juan Linz's diagnosis of presidential systems where voters separately elect both President and legislature—allowing each branch to claim a direct popular mandate during paralyzing deadlocks.",
            whyItMatters = "Paired with fixed, unbreakable calendars ('temporal rigidity'), dual legitimacy creates recurring budget shutdowns and heightened breakdown risk in polarized republics.",
            eraAnchor = "Juan J. Linz · 1990"
        ),
        GlossaryEntry(
            term = "Cohabitation",
            aliases = listOf("semi-presidentialism", "semi-presidential"),
            plainDefinition = "The French Fifth Republic arrangement occurring when a directly elected President must share executive power with a Prime Minister backed by a rival opposition majority in Parliament.",
            whyItMatters = "By shifting daily domestic legislation to the opposition Prime Minister, cohabitation prevents American-style gridlock inside semi-presidential constitutions.",
            eraAnchor = "French Fifth Republic · 1958"
        ),
        GlossaryEntry(
            term = "First-Past-the-Post",
            aliases = listOf("FPTP", "single-member plurality"),
            plainDefinition = "A single-winner constituency voting rule (used in the US, UK, India, and Canada) awarding the seat to whichever candidate finishes first—even with far under 50% of votes.",
            whyItMatters = "FPTP creates strong local MP links and majoritarian seat bonuses, while generating high shares of 'wasted votes' and squeezing nationally dispersed third parties.",
            eraAnchor = "Electoral Engineering"
        ),
        GlossaryEntry(
            term = "Duverger's Law",
            aliases = listOf("mechanical effect", "psychological effect", "M+1 rule"),
            plainDefinition = "Maurice Duverger's famous finding that single-member plurality (FPTP) districts push competition toward two viable parties via mechanical seat penalties and strategic voter psychology.",
            whyItMatters = "Because it operates district by district, geographically concentrated regional parties in India, Canada, or Scotland can still win strong national representation.",
            eraAnchor = "Maurice Duverger · 1951"
        ),
        GlossaryEntry(
            term = "Gerrymandering",
            aliases = listOf("packing and cracking"),
            plainDefinition = "The partisan manipulation of geographic constituency boundaries—'packing' rivals into a few lopsided seats and 'cracking' them across others—to manufacture extra seats without winning extra votes.",
            whyItMatters = "Independent boundary commissions (like India's Delimitation Commission or Canada's commissions) and proportional ballots are the primary constitutional cures.",
            eraAnchor = "1812 – Present · Redistricting"
        ),
        GlossaryEntry(
            term = "Proportional Representation",
            aliases = listOf("Party-List PR", "D'Hondt", "Sainte-Laguë"),
            plainDefinition = "An electoral family translating each party's share of popular votes directly into a matching share of parliamentary seats inside multi-member or nationwide districts.",
            whyItMatters = "Used across most of Europe and Latin America, PR eliminates gerrymandering and wasted votes while typically producing multi-party coalition cabinets.",
            eraAnchor = "Comparative Electoral Systems"
        ),
        GlossaryEntry(
            term = "Mixed-Member Proportional",
            aliases = listOf("MMP", "Second Vote"),
            plainDefinition = "Germany's 1949 two-vote hybrid (adopted by New Zealand in 1996) giving every voter one local district ballot AND one compensatory party-list ballot that sets each party's fair total seat share.",
            whyItMatters = "Widely admired by political scientists for pairing direct neighborhood accountability with proportional national fairness.",
            eraAnchor = "Germany 1949 & NZ 1996"
        ),
        GlossaryEntry(
            term = "Single Transferable Vote",
            aliases = listOf("STV", "Instant-Runoff Voting", "IRV", "ranked-choice"),
            plainDefinition = "A multi-winner ranked-choice ballot (used in Ireland and Australia's Senate) letting voters rank individual candidates 1, 2, 3 and transferring surplus and eliminated votes proportionally.",
            whyItMatters = "Delivers proportional fairness without forcing voters to accept closed party lists fixed by party bosses.",
            eraAnchor = "Ireland 1922 & Australia"
        ),
        GlossaryEntry(
            term = "Electoral Threshold",
            aliases = listOf("5% threshold", "legal threshold"),
            plainDefinition = "The minimum percentage of national votes (commonly 4%–5% in Germany, Sweden, and New Zealand) a party must clear to receive proportional parliamentary seats.",
            whyItMatters = "Engineered directly from the 1919 Weimar Republic's fragmentation crisis to filter out micro-splinter factions while preserving fair multiparty representation.",
            eraAnchor = "Postwar Electoral Reform · 1949"
        ),
        GlossaryEntry(
            term = "Veto Player",
            aliases = listOf("Veto Players", "institutional veto player", "partisan veto player"),
            plainDefinition = "George Tsebelis's unifying concept for any individual or collective actor—institutional (President, Senate) or partisan (coalition party)—whose agreement is required to change existing policy.",
            whyItMatters = "More veto players separated by wider ideological distance lock in policy stability and protect minorities, while raising the risk of legislative gridlock.",
            eraAnchor = "George Tsebelis · 2002"
        ),
        GlossaryEntry(
            term = "Minimum Winning Coalition",
            aliases = listOf("kingmaker", "minority cabinet"),
            plainDefinition = "William Riker's game-theoretic prediction that office-seeking parties form the smallest parliamentary alliance able to cross 50%—containing zero surplus partners to dilute cabinet posts.",
            whyItMatters = "Explains why small pivotal centrist 'kingmaker' parties often secure powerful cabinet ministries far disproportionate to their raw vote share.",
            eraAnchor = "William H. Riker · 1962"
        ),
        GlossaryEntry(
            term = "Westminster Model",
            aliases = listOf("Westminster"),
            plainDefinition = "The British-origin parliamentary majoritarian archetype pairing single-member FPTP elections, a cohesive single-party cabinet, parliamentary sovereignty, and a formal Loyal Opposition.",
            whyItMatters = "Served as the historic template across the Commonwealth—though countries like India, Canada, and New Zealand later adapted it heavily with federalism, judicial review, or MMP.",
            eraAnchor = "United Kingdom · Parliamentary Tradition"
        ),
        GlossaryEntry(
            term = "Parliamentary Fusion",
            aliases = listOf("constructive vote of no confidence", "constructive no-confidence"),
            plainDefinition = "The defining feature of parliamentary democracies where the Prime Minister and Cabinet emerge from—and depend continuously on the confidence of—the elected legislature.",
            whyItMatters = "Eliminates executive-legislative deadlock, and when paired with Germany's Article 67 constructive vote of no confidence, prevents revolving-door instability.",
            eraAnchor = "Comparative Executives"
        ),
        GlossaryEntry(
            term = "Coming-Together Federalism",
            aliases = listOf("coming-together"),
            plainDefinition = "Alfred Stepan's federal origin type (exemplified by the US, Switzerland, and Australia) where previously sovereign states voluntarily pool defense and commerce while constitutionally constraining the central government.",
            whyItMatters = "Coming-together federations typically feature symmetrical state powers and strong territorial Senates designed to protect smaller founding units.",
            eraAnchor = "Alfred Stepan · 1999"
        ),
        GlossaryEntry(
            term = "Holding-Together Federalism",
            aliases = listOf("holding-together"),
            plainDefinition = "Alfred Stepan's federal origin type (exemplified by India, Belgium, and Spain) where a diverse unitary state decentralizes entrenched—often asymmetric—autonomy downward to hold multicultural regions together democratically.",
            whyItMatters = "Explains why modern multinational democracies grant bespoke regional safeguards rather than enforcing uniform one-size-fits-all centralization.",
            eraAnchor = "Alfred Stepan · 1999"
        ),
        GlossaryEntry(
            term = "Devolution",
            aliases = listOf("unitary devolution", "Sewel Convention"),
            plainDefinition = "The statutory delegation of legislative and budgetary powers from a sovereign central parliament to regional assemblies (such as Scotland and Wales under the UK's 1998 Devolution Acts).",
            whyItMatters = "Unlike true federalism's constitutional lock, devolved authority legally remains subject to the central parliament's ultimate statutory supremacy.",
            eraAnchor = "UK Devolution · 1998"
        ),
        GlossaryEntry(
            term = "Asymmetric Bicameralism",
            aliases = listOf("Bundesrat", "Parliament Act"),
            plainDefinition = "A two-chamber legislative design (as in the UK House of Lords or Indian Rajya Sabha) where the directly elected lower house holds final authority over budgets and cabinets while the upper house revises or delays legislation.",
            whyItMatters = "Delivers 'sober second thought' and territorial review without causing American-style bicameral budget shutdowns.",
            eraAnchor = "Bicameral Architecture"
        ),
        GlossaryEntry(
            term = "Malapportionment",
            aliases = listOf("degressive proportionality"),
            plainDefinition = "A structural mismatch between population and legislative seats—most vivid in equal-per-state Senates like the US and Brazil, where a small-state voter carries dozens of times the voting weight of a megastate voter.",
            whyItMatters = "Protects small regions from being outvoted while measurably tilting fiscal transfers and complicating majority-rule legitimacy.",
            eraAnchor = "Samuels & Snyder · 2001"
        ),
        GlossaryEntry(
            term = "Diffuse Judicial Review",
            aliases = listOf("Marbury v. Madison", "concrete review"),
            plainDefinition = "The American-origin model (also used in India, Japan, and Canada) empowering ANY ordinary trial or appellate judge to strike down an unconstitutional statute inside a live concrete lawsuit.",
            whyItMatters = "Embeds constitutional protection throughout the everyday court system, paired with appeals ascending to a generalist Supreme Court.",
            eraAnchor = "Marbury v. Madison · 1803"
        ),
        GlossaryEntry(
            term = "Concentrated Judicial Review",
            aliases = listOf("Kelsenian", "Constitutional Court", "abstract review"),
            plainDefinition = "Hans Kelsen's European model (Austria 1920, Germany 1949, South Africa 1996) vesting exclusive power to annul unconstitutional statutes in ONE specialized Constitutional Court staffed on fixed non-renewable terms.",
            whyItMatters = "Prevents ordinary trial judges from invalidating statutes and often allows 'abstract review' petitions by opposition lawmakers before harm occurs.",
            eraAnchor = "Hans Kelsen · 1920"
        ),
        GlossaryEntry(
            term = "Parliamentary Sovereignty",
            aliases = listOf("weak-form review", "Declaration of Incompatibility"),
            plainDefinition = "The classic British constitutional principle (A. V. Dicey) that elected Parliament holds supreme legal authority—modernized in the UK, New Zealand, and Canada via 'weak-form' dialogic review where courts flag rights clashes without permanent vetoes.",
            whyItMatters = "Offers a democratic middle path addressing the 'counter-majoritarian difficulty' of unelected judges overturning elected lawmakers.",
            eraAnchor = "Commonwealth Constitutionalism"
        ),
        GlossaryEntry(
            term = "Credible Commitment",
            aliases = listOf("time inconsistency", "instrument independence"),
            plainDefinition = "The institutional strategy of insulating long-term rules—especially central bank interest rates (Fed, ECB, BoE, RBI)—from short-term pre-election manipulation so markets and citizens trust low-inflation promises.",
            whyItMatters = "Solves Kydland and Prescott's time-inconsistency trap, anchoring economic stability across election cycles.",
            eraAnchor = "Kydland & Prescott · 1977"
        ),
        GlossaryEntry(
            term = "Democratic Deficit",
            aliases = listOf("principal-agent problem"),
            plainDefinition = "The accountability gap arising when insulated unelected agencies—such as central banks, independent regulators, or supranational bodies—make high-stakes distributional choices distant from direct voter control.",
            whyItMatters = "Healthy democracies bridge this gap by anchoring clear statutory mandates in parliament and requiring transparent public minutes and legislative testimony.",
            eraAnchor = "Modern Regulatory State"
        ),
        GlossaryEntry(
            term = "Executive Aggrandizement",
            aliases = listOf("democratic backsliding", "autocratic legalism"),
            plainDefinition = "Nancy Bermeo's term for the primary modern mode of democratic erosion: freely elected leaders incrementally dismantle courts, media, and watchdogs through formal legal statutes rather than sudden military coups.",
            whyItMatters = "Because elections stay open and changes arrive step by step, executive aggrandizement demands early vigilance over institutional referees.",
            eraAnchor = "Nancy Bermeo · 2016"
        ),
        GlossaryEntry(
            term = "Affective Polarization",
            aliases = listOf("pernicious polarization", "social sorting"),
            plainDefinition = "Shanto Iyengar's concept describing when partisan identity hardens into tribal out-group hostility—causing citizens to view rival voters as existential enemies rather than fellow citizens with different policy ideas.",
            whyItMatters = "Deep affective polarization makes voters willing to excuse democratic norm-breaking just to keep the opposing camp out of power.",
            eraAnchor = "Shanto Iyengar · 2012 – 2019"
        ),
        GlossaryEntry(
            term = "Mutual Toleration",
            aliases = listOf("loyal opposition"),
            plainDefinition = "Levitsky and Ziblatt's first unwritten democratic guardrail: accepting political rivals as legitimate constitutional competitors who have an equal right to campaign and govern when they win fairly.",
            whyItMatters = "When mutual toleration collapses, losing an election feels like existential ruin—tempting parties to subvert rules rather than concede.",
            eraAnchor = "Levitsky & Ziblatt · 2018"
        ),
        GlossaryEntry(
            term = "Institutional Forbearance",
            aliases = listOf("forbearance"),
            plainDefinition = "Levitsky and Ziblatt's second unwritten democratic guardrail: deliberately refraining from deploying extreme legal prerogatives (court-packing, serial decrees, budget shutdowns) to the hilt even when technically permitted by text.",
            whyItMatters = "Acts as the essential shock absorber keeping written constitutions from shattering under tactical escalation.",
            eraAnchor = "Levitsky & Ziblatt · 2018"
        ),
        GlossaryEntry(
            term = "Constitutional Hardball",
            aliases = listOf("hardball"),
            plainDefinition = "Mark Tushnet's term for playing strictly within technical constitutional clauses while shattering long-standing conventions—such as blocking judicial seats or mid-decade redistricting—to lock political rivals out of power.",
            whyItMatters = "Triggers tit-for-tat institutional arms races that erode democratic legitimacy even without breaking literal legal text.",
            eraAnchor = "Mark Tushnet · 2004"
        ),
        GlossaryEntry(
            term = "Militant Democracy",
            aliases = listOf("streitbare Demokratie", "potentiality"),
            plainDefinition = "Karl Loewenstein's 1937 post-Weimar doctrine arguing that constitutional democracies must proactively defend themselves—through eternity clauses and court-monopolized bans on anti-constitutional parties—against movements sworn to abolish democracy.",
            whyItMatters = "Contrasts sharply with US First Amendment speech absolutism while requiring strict independent-court thresholds so incumbents cannot abuse party bans.",
            eraAnchor = "Karl Loewenstein · 1937"
        ),
        GlossaryEntry(
            term = "Eternity Clause",
            aliases = listOf("Article 79(3)", "Ewigkeitsklausel"),
            plainDefinition = "An explicit constitutional lock—prototyped by Article 79(3) of Germany's 1949 Basic Law—placing foundational principles like human dignity, federalism, and democracy permanently beyond even unanimous legislative amendment.",
            whyItMatters = "Now found in over 40% of modern constitutions and intellectually linked to India's judge-built Basic Structure Doctrine.",
            eraAnchor = "Bonn Basic Law · 1949"
        ),
        GlossaryEntry(
            term = "Citizens' Assembly",
            aliases = listOf("Citizens' Assemblies", "mini-public", "mini-publics", "vTaiwan"),
            plainDefinition = "A modern deliberative innovation—pioneered nationally by Ireland in 2016—selecting everyday citizens randomly by sortition to hear neutral experts and craft consensus recommendations on polarizing constitutional issues.",
            whyItMatters = "Breaks partisan parliamentary deadlocks by creating calm, evidence-based deliberation outside rigid party whips.",
            eraAnchor = "Ireland · 2016 – Present"
        ),
        GlossaryEntry(
            term = "Participatory Budgeting",
            aliases = listOf("Porto Alegre"),
            plainDefinition = "A municipal democratic innovation launched in Porto Alegre, Brazil (1989) enabling neighborhood residents to deliberate and vote directly on real public-works and capital-investment funds.",
            whyItMatters = "Adopted by over 7,000 cities globally, it deepens democratic accountability between elections when paired with real budgets and strong state capacity.",
            eraAnchor = "Porto Alegre · 1989"
        ),
        GlossaryEntry(
            term = "Weberian Bureaucracy",
            aliases = listOf("merit bureaucracy", "embedded autonomy"),
            plainDefinition = "Max Weber's rational-legal civil service model built on open competitive merit exams, career tenure insulated from partisan firing, and impersonal written rules—defeating 19th-century spoils patronage.",
            whyItMatters = "Provides the neutral, high-capacity administrative backbone that sustains impartial law enforcement and economic development across changing cabinets.",
            eraAnchor = "Max Weber · 1922"
        ),
        // ─── Constitutionalism & Rule of Law Glossary ────────────────────────
        GlossaryEntry(
            term = "Rule by Law",
            plainDefinition = "The instrumental use of formally enacted statutes as a one-way weapon for rulers to command subjects while exempting the state itself from independent legal limits.",
            whyItMatters = "Distinguishes authoritarian regimes that print legal codes from genuine Rule of Law systems where officials stand beneath regular law.",
            eraAnchor = "Rule of Law Theory"
        ),
        GlossaryEntry(
            term = "Thin Rule of Law",
            aliases = listOf("formal legality"),
            plainDefinition = "A strictly procedural conception of the Rule of Law—championed by Joseph Raz—requiring public, clear, prospective, consistently enforced rules without judging their moral content.",
            whyItMatters = "Explains why formal clarity alone can coexist with oppressive laws, prompting modern jurists to pair procedural legality with human-rights guarantees.",
            eraAnchor = "Joseph Raz · 1977"
        ),
        GlossaryEntry(
            term = "Thick Rule of Law",
            aliases = listOf("substantive Rule of Law"),
            plainDefinition = "Lord Tom Bingham's substantive conception uniting clear, non-arbitrary legal procedures with enforceable protection for fundamental human rights, fair trials, and international legal duties.",
            whyItMatters = "Ensures the Rule of Law cannot be twisted into a mask for slavery, apartheid, or arbitrary persecution.",
            eraAnchor = "Tom Bingham · 2010"
        ),
        GlossaryEntry(
            term = "Inner Morality of Law",
            aliases = listOf("Fuller's eight canons", "eight canons"),
            plainDefinition = "Lon Fuller's eight formal requirements for rules to count as genuine law: generality, publicity, prospectivity, clarity, non-contradiction, possibility, stability, and congruence with official action.",
            whyItMatters = "Demonstrates that secret, retroactive, or self-contradictory decrees fail as law by stripping citizens of the ability to guide their own conduct.",
            eraAnchor = "Lon L. Fuller · 1964"
        ),
        GlossaryEntry(
            term = "Fiduciary Trust",
            aliases = listOf("fiduciary power", "public trust"),
            plainDefinition = "John Locke's constitutional principle that government does not own sovereignty—it holds delegated authority conditionally as a trustee strictly for protecting citizens' rights and welfare.",
            whyItMatters = "Underpins constitutional impeachment, public-trust environmental rulings, and the people's right to replace abusive governments without collapsing society.",
            eraAnchor = "John Locke · 1689"
        ),
        GlossaryEntry(
            term = "Social Contract",
            aliases = listOf("social compact"),
            plainDefinition = "The foundational Enlightenment thought experiment—debated by Hobbes, Locke, and Rousseau—testing political legitimacy by asking what state authority free and equal rational persons would consent to.",
            whyItMatters = "Replaced hereditary Divine Right of Kings with citizen consent as the universal yardstick of legitimate constitutional government.",
            eraAnchor = "1651 – 1762 · Enlightenment"
        ),
        GlossaryEntry(
            term = "Counter-Majoritarian Difficulty",
            aliases = listOf("counter-majoritarian"),
            plainDefinition = "Alexander Bickel's classic phrase naming the democratic tension that arises whenever unelected judges invalidate a statute passed by an elected legislative majority.",
            whyItMatters = "Drives every modern debate over judicial restraint, representation-reinforcement, and weak-form constitutional review.",
            eraAnchor = "Alexander Bickel · 1962"
        ),
        GlossaryEntry(
            term = "Precommitment",
            aliases = listOf("Ulysses precommitment", "self-binding"),
            plainDefinition = "Jon Elster's strategy—modeled on Ulysses tying himself to the mast—where a sober democratic society entrenches rights and supermajority hurdles in calm times to restrain future panicked majorities.",
            whyItMatters = "Explains how constitutional barriers actually enable long-term democracy by stopping transient 51% majorities from rigging future elections.",
            eraAnchor = "Jon Elster · 1979"
        ),
        GlossaryEntry(
            term = "Dead Hand Paradox",
            aliases = listOf("Dead Hand"),
            plainDefinition = "Thomas Jefferson's democratic objection questioning why a constitution drafted and entrenched by past framers should outvote living generations.",
            whyItMatters = "Highlights why durable constitutions balance stability with realistic tiered amendment paths rather than locking societies in 18th-century amber.",
            eraAnchor = "Thomas Jefferson · 1789"
        ),
        GlossaryEntry(
            term = "Originalism",
            aliases = listOf("Original Public Meaning", "originalist"),
            plainDefinition = "A method of constitutional interpretation—championed by Justice Antonin Scalia—anchoring judges to what an informed ordinary citizen would have understood the text to mean at ratification.",
            whyItMatters = "Aims to restrain judicial subjectivity and force major constitutional changes through democratic amendment rather than courtroom invention.",
            eraAnchor = "Antonin Scalia · Modern US Law"
        ),
        GlossaryEntry(
            term = "Living Constitutionalism",
            aliases = listOf("living constitutionalist", "moral reading"),
            plainDefinition = "An interpretive approach holding that broad constitutional principles like equality and dignity must be applied dynamically to modern realities rather than frozen in framers' historical blind spots.",
            whyItMatters = "Enables enduring charters to protect digital privacy, gender equality, and novel rights without collapsing under rigid 18th-century assumptions.",
            eraAnchor = "Comparative Jurisprudence"
        ),
        GlossaryEntry(
            term = "Living Tree Doctrine",
            aliases = listOf("Living Tree"),
            plainDefinition = "Lord Sankey's famous metaphor from Edwards v. Canada (1929) describing a constitution as 'a living tree capable of growth and expansion within its natural limits.'",
            whyItMatters = "Balances purposive constitutional evolution with disciplined respect for textual and structural boundaries.",
            eraAnchor = "Edwards v. Canada · 1929"
        ),
        GlossaryEntry(
            term = "Negative Liberty",
            plainDefinition = "Isaiah Berlin's concept of 'freedom from' external coercion or state interference—such as free speech, religious conscience, and protection against warrantless arrest.",
            whyItMatters = "Forms the classical defensive shield of constitutional bills of rights against overreaching governments.",
            eraAnchor = "Isaiah Berlin · 1958"
        ),
        GlossaryEntry(
            term = "Positive Liberty",
            aliases = listOf("Positive Rights"),
            plainDefinition = "Isaiah Berlin's concept of 'freedom to' direct one's own life—linked in modern constitutionalism to socioeconomic capacities like education, health, and shelter.",
            whyItMatters = "Prompts transformative constitutions like India's and South Africa's to pair civil liberties with enforceable dignity and welfare duties.",
            eraAnchor = "Isaiah Berlin · 1958"
        ),
        GlossaryEntry(
            term = "Rights as Trumps",
            plainDefinition = "Ronald Dworkin's famous principle that fundamental individual rights override ordinary utilitarian majority preferences, just as a trump card defeats higher ordinary suits.",
            whyItMatters = "Prevents democratic majorities from sacrificing a lone dissenter's or minority's core dignity merely for convenience or popularity.",
            eraAnchor = "Ronald Dworkin · 1977"
        ),
        GlossaryEntry(
            term = "Least Restrictive Means",
            aliases = listOf("minimal impairment"),
            plainDefinition = "Step 3 (Necessity) of the global Proportionality test, requiring courts to strike down any rights-limiting law if a narrower, less intrusive measure could achieve the exact same public goal.",
            whyItMatters = "Stops states from using blanket internet blackouts or mass surveillance when targeted, warrant-backed tools work just as effectively.",
            eraAnchor = "Alexy & R. v. Oakes · 1986"
        ),
        GlossaryEntry(
            term = "Legal Positivism",
            aliases = listOf("positivist"),
            plainDefinition = "The school of jurisprudence—modernized by H. L. A. Hart—holding that whether a rule counts as valid law depends on social facts of enactment, not its moral merit.",
            whyItMatters = "Promotes clear-eyed civic honesty: recognizing a wicked statute as 'valid law, yet morally intolerable to obey' sharpens resistance to injustice.",
            eraAnchor = "H. L. A. Hart · 1961"
        ),
        GlossaryEntry(
            term = "Rule of Recognition",
            plainDefinition = "H. L. A. Hart's master secondary rule specifying the shared social criteria officials use to identify which enactments count as valid law in a legal system.",
            whyItMatters = "In modern constitutional democracies, placing entrenched human rights inside the Rule of Recognition makes rights-violating statutes legally void.",
            eraAnchor = "H. L. A. Hart · 1961"
        ),
        GlossaryEntry(
            term = "Radbruch Formula",
            aliases = listOf("statutory lawlessness"),
            plainDefinition = "Gustav Radbruch's 1946 post-Nazi legal doctrine holding that while ordinary imperfect laws bind courts for certainty, extreme and intolerable statutory injustice loses all legal validity.",
            whyItMatters = "Used by German and European courts to prosecute both Nazi informers and East German Berlin Wall shoot-to-kill commanders.",
            eraAnchor = "Gustav Radbruch · 1946"
        ),
        GlossaryEntry(
            term = "Culture of Justification",
            plainDefinition = "South African scholar Etienne Mureinik's ideal of constitutionalism where every exercise of public power must be openly justified by persuasive public reasons and evidence rather than bare authority.",
            whyItMatters = "Captures the democratic spirit behind structured Proportionality review and Grootboom socioeconomic accountability.",
            eraAnchor = "Etienne Mureinik · 1994"
        ),
        GlossaryEntry(
            term = "Separability Thesis",
            plainDefinition = "The core analytical claim of Legal Positivism that there is no necessary conceptual connection between a rule's legal validity and its moral justice.",
            whyItMatters = "Anchors the landmark 1958 Hart–Fuller debate over how postwar courts should judge atrocities committed under valid dictatorial statutes.",
            eraAnchor = "Hart–Fuller Debate · 1958"
        ),
        GlossaryEntry(
            term = "State of Exception",
            plainDefinition = "Carl Schmitt's famous concept describing an existential crisis in which an executive claims authority to suspend ordinary constitutional norms and rights to preserve the state.",
            whyItMatters = "Exposes why unchecked emergency powers—unless restrained by courts and sunset clauses—are the fastest legal bridge to dictatorship.",
            eraAnchor = "Carl Schmitt · 1922"
        ),
        GlossaryEntry(
            term = "Supermajoritarian Escalator",
            plainDefinition = "Yale scholar Bruce Ackerman's constitutional safeguard requiring progressively higher parliamentary majorities (50% → 60% → 70% → 80%) to renew emergency powers at short intervals.",
            whyItMatters = "Lets states act swiftly in sudden crises while ensuring emergency decrees expire automatically once panic cools and cross-party consensus fades.",
            eraAnchor = "Bruce Ackerman · 2004"
        ),
        GlossaryEntry(
            term = "Harm Principle",
            plainDefinition = "John Stuart Mill's foundational liberal boundary holding that society may coerce an individual's speech or conduct solely to prevent concrete harm to others—never merely to punish offense.",
            whyItMatters = "Protects fearless political dissent, scientific inquiry, and minority viewpoints from majoritarian censorship.",
            eraAnchor = "John Stuart Mill · 1859"
        ),
        GlossaryEntry(
            term = "Imminent Lawless Action",
            aliases = listOf("Brandenburg standard", "Brandenburg v. Ohio"),
            plainDefinition = "The strict US Supreme Court free-speech test (1969) protecting even radical advocacy unless it is deliberately directed to inciting immediate unlawful acts and likely to produce them.",
            whyItMatters = "Separates abstract ideological debate from urgent mobilization to violence, creating the world's most speech-protective incitement bar.",
            eraAnchor = "Brandenburg v. Ohio · 1969"
        ),
        GlossaryEntry(
            term = "Vagueness Doctrine",
            aliases = listOf("Void for Vagueness", "chilling effect"),
            plainDefinition = "The constitutional rule invalidating speech or criminal laws written in blurry, subjective terms—like 'annoying' or 'grossly offensive'—that leave citizens guessing what is lawful.",
            whyItMatters = "Used by India's Supreme Court in Shreya Singhal (2015) to strike down Section 66A and stop vague online laws from chilling democratic debate.",
            eraAnchor = "Shreya Singhal · 2015"
        ),
        GlossaryEntry(
            term = "Natural Justice",
            plainDefinition = "The ancient common-law minimum standards of procedural fairness binding courts, tribunals, and administrative agencies whenever decisions affect citizens' rights or livelihoods.",
            whyItMatters = "Distilled into no bias (nemo judex) and right to be heard (audi alteram partem), it prevents arbitrary bureaucratic railroading.",
            eraAnchor = "Common-Law Adjudication"
        ),
        GlossaryEntry(
            term = "Nemo Judex in Causa Sua",
            aliases = listOf("rule against bias"),
            plainDefinition = "Literally 'no one should be a judge in their own cause'—the first pillar of Natural Justice voiding any decision tainted by financial, personal, or apparent institutional bias.",
            whyItMatters = "Anchored both Lord Hewart's Sussex Justices rule ('justice must be seen to be done') and Hans Kelsen's 1931 rebuttal against executive self-policing.",
            eraAnchor = "Natural Justice · Pillar I"
        ),
        GlossaryEntry(
            term = "Audi Alteram Partem",
            aliases = listOf("right to be heard"),
            plainDefinition = "Literally 'hear the other side'—the second pillar of Natural Justice guaranteeing prior notice of charges and a fair opportunity to respond before adverse state action.",
            whyItMatters = "Stops officials, tribunals, and automated systems from stripping liberty, licenses, or benefits behind closed doors.",
            eraAnchor = "Natural Justice · Pillar II"
        ),
        GlossaryEntry(
            term = "Ex Post Facto Law",
            aliases = listOf("ex post facto", "retroactive criminal law"),
            plainDefinition = "A retroactive criminal statute that punishes an act that was lawful when committed, or increases the penalty after the offense occurred.",
            whyItMatters = "Strictly barred by Article 20(1) of India's Constitution, the US Constitution, and Lon Fuller's prospectivity canon as essential to personal security.",
            eraAnchor = "Criminal Due Process"
        ),
        GlossaryEntry(
            term = "Veil of Ignorance",
            aliases = listOf("Original Position"),
            plainDefinition = "John Rawls's celebrated thought experiment asking citizens to choose constitutional rules without knowing their future wealth, caste, race, talent, or social position.",
            whyItMatters = "Eliminates self-serving bias and explains why rational framers prioritize equal basic liberties alongside fair safeguards for the vulnerable.",
            eraAnchor = "John Rawls · 1971"
        ),
        GlossaryEntry(
            term = "Difference Principle",
            plainDefinition = "John Rawls's second rule of distributive justice holding that social and economic inequalities are justified only when they work to the greatest benefit of the least-advantaged.",
            whyItMatters = "Reconciles dynamic economic incentives with constitutional egalitarianism without requiring flat uniformity.",
            eraAnchor = "John Rawls · 1971"
        ),
        GlossaryEntry(
            term = "Eminent Domain",
            aliases = listOf("Article 300A"),
            plainDefinition = "The state's lawful authority to acquire private property for a public purpose—bounded by statutory procedure, fair hearing, and just compensation rather than arbitrary confiscation.",
            whyItMatters = "Balances vital public infrastructure and land reform against Rule of Law security of tenure under Article 300A and comparative property clauses.",
            eraAnchor = "Property & Constitutional Law"
        ),
        GlossaryEntry(
            term = "Transformative Constitutionalism",
            plainDefinition = "Karl Klare's term for modern constitutions—like India (1950), Colombia (1991), and South Africa (1996)—engineered to dismantle entrenched caste, racial, and gender hierarchies through peaceful law.",
            whyItMatters = "Expands constitutionalism beyond preserving an existing order into an active democratic project of equal dignity.",
            eraAnchor = "Karl Klare · 1998"
        ),
        GlossaryEntry(
            term = "Horizontal Rights",
            aliases = listOf("horizontal application", "Drittwirkung"),
            plainDefinition = "Enforcing constitutional liberties and equality duties not only vertically against the State, but also against private actors, social exclusions, or dominant corporate gatekeepers.",
            whyItMatters = "Embedded in India's Articles 15(2) and 17, South Africa's Section 8(2), and German Drittwirkung to confront private domination.",
            eraAnchor = "India 1950 & South Africa 1996"
        ),
        GlossaryEntry(
            term = "Constitutional Borrowing",
            aliases = listOf("migration of constitutional ideas", "dialogical interpretation"),
            plainDefinition = "The cross-border travel and adaptation of constitutional doctrines—such as German Proportionality and India's Basic Structure Doctrine—through persuasive global judicial dialogue.",
            whyItMatters = "Uses foreign rulings as a reflective mirror to sharpen domestic reasoning while respecting local democratic authority.",
            eraAnchor = "Sujit Choudhry · 2006"
        ),
        GlossaryEntry(
            term = "Legal Transplant",
            aliases = listOf("Frankenstate", "Frankenstates"),
            plainDefinition = "Importing a legal rule or institution from one constitutional system into another—which can misfire without local adaptation or be abused by autocrats assembling deceptive 'Frankenstates.'",
            whyItMatters = "Reminds comparativists to evaluate how borrowed rules interact with local party systems, courts, and civic norms.",
            eraAnchor = "Comparative Law · 2013"
        ),
        GlossaryEntry(
            term = "Digital Constitutionalism",
            plainDefinition = "The 21st-century movement extending classic constitutional values—privacy, transparency, proportionality, and fair appeal—to restrain both state surveillance and quasi-state digital platforms.",
            whyItMatters = "Expressed through India's Puttaswamy ruling, the EU GDPR, Digital Services Act, and AI Act to protect citizenship in the algorithmic age.",
            eraAnchor = "2017 – Present"
        ),
        GlossaryEntry(
            term = "Algorithmic Due Process",
            aliases = listOf("Technological Due Process"),
            plainDefinition = "Danielle Citron's framework applying Natural Justice to automated software and AI—requiring explainable decision criteria, independent bias audits, and human-in-the-loop appeal.",
            whyItMatters = "Prevents opaque black-box scoring from stripping welfare, bail, credit, or online speech without a fair chance to contest errors.",
            eraAnchor = "AI & Rule of Law"
        ),
        GlossaryEntry(
            term = "Informational Privacy",
            aliases = listOf("informational self-determination"),
            plainDefinition = "An individual's constitutional right to control personal data, behavioral profiles, and biometric identity—recognized as the core of human dignity in K. S. Puttaswamy (2017).",
            whyItMatters = "Protects the quiet autonomous space citizens need to think freely, organize, and dissent without pervasive state or corporate tracking.",
            eraAnchor = "Puttaswamy · 2017"
        ),
        GlossaryEntry(
            term = "Constitutional Patriotism",
            aliases = listOf("Verfassungspatriotismus"),
            plainDefinition = "Jürgen Habermas's vision of pluralistic civic solidarity anchored in shared commitment to equal constitutional rights and fair democratic procedures rather than ethnic or cultural homogeneity.",
            whyItMatters = "Offers diverse modern democracies a principled bond that welcomes honest self-critique whenever reality falls short of constitutional ideals.",
            eraAnchor = "Jürgen Habermas · 1986"
        ),
        // ─── Governance & Global Institutions Glossary ───────────────────────
        GlossaryEntry(
            term = "Street-Level Bureaucrat",
            aliases = listOf("street-level bureaucrats", "street-level bureaucracy"),
            plainDefinition = "Michael Lipsky's term for frontline public workers—teachers, beat police officers, nurses, and tax clerks—whose daily triage decisions under resource limits effectively define what public policy means in practice.",
            whyItMatters = "Explains why top-down laws stall unless governments also reform frontline workloads, training, and local incentives.",
            eraAnchor = "Michael Lipsky · 1980"
        ),
        GlossaryEntry(
            term = "Flailing State",
            aliases = listOf("flailing states"),
            plainDefinition = "Economist Lant Pritchett's diagnosis of states whose elite national institutions (central banks, election boards, space agencies) perform brilliantly while routine district offices fail to deliver basic services reliably.",
            whyItMatters = "Separates episodic national logistical successes from the harder daily challenge of building local administrative capacity.",
            eraAnchor = "Lant Pritchett · 2009"
        ),
        GlossaryEntry(
            term = "Cobra Effect",
            aliases = listOf("perverse incentive", "perverse incentives"),
            plainDefinition = "An unintended policy backfire—named after colonial Delhi's cobra bounty that spurred snake breeding—where poorly designed incentives worsen the very problem a government tried to solve.",
            whyItMatters = "Reminds policymakers to model human responses and run small field pilots before rolling out nationwide subsidies or penalties.",
            eraAnchor = "Public Policy Design"
        ),
        GlossaryEntry(
            term = "Randomized Controlled Trial (RCT)",
            aliases = listOf("Randomized Controlled Trials", "RCT", "RCTs"),
            plainDefinition = "An experimental policy evaluation method—popularized by Nobel laureates Banerjee, Duflo, and Kremer—randomly assigning communities to treatment and control groups to isolate what truly works.",
            whyItMatters = "Replaces ideological guesswork with hard causal evidence before spending billions scaling social programs.",
            eraAnchor = "Banerjee, Duflo & Kremer · 2019"
        ),
        GlossaryEntry(
            term = "Delegated Legislation",
            aliases = listOf("subordinate legislation", "administrative rulemaking"),
            plainDefinition = "Technical rules, safety standards, and tariffs issued by expert ministries or independent regulators under authority granted by a parent parliamentary statute.",
            whyItMatters = "Allows modern states to regulate fast-moving telecom, finance, and drug safety markets—while demanding notice-and-comment transparency and judicial oversight.",
            eraAnchor = "Modern Administrative State"
        ),
        GlossaryEntry(
            term = "Regulatory Capture",
            aliases = listOf("captured regulator", "revolving door"),
            plainDefinition = "Nobel economist George Stigler's warning that regulated industries can co-opt the very agencies meant to police them—using lobbying, technical dominance, and post-retirement jobs to block competitors.",
            whyItMatters = "Demonstrates why independent regulators require public consultations, reasoned written orders, and strict cooling-off periods.",
            eraAnchor = "George Stigler · 1971"
        ),
        GlossaryEntry(
            term = "Digital Public Infrastructure (DPI)",
            aliases = listOf("Digital Public Infrastructure", "DPI", "India Stack", "X-Road"),
            plainDefinition = "Open, interoperable digital rails—such as identity verification, real-time payments (UPI), and encrypted data exchange (Estonia's X-Road)—built as shared public utilities rather than closed private monopolies.",
            whyItMatters = "Slashes transaction friction and expands inclusion at population scale when paired with strong privacy laws and offline human fallbacks.",
            eraAnchor = "Estonia & India · 2001 – Present"
        ),
        GlossaryEntry(
            term = "Revenue Expenditure",
            aliases = listOf("Revex", "revenue spending"),
            plainDefinition = "Recurring government outlays—such as civil-service salaries, pensions, interest payments, and routine subsidies—that keep the state running without creating lasting physical or financial assets.",
            whyItMatters = "Borrowing heavily to fund routine Revenue Expenditure crowds out productive public investment and burdens future taxpayers.",
            eraAnchor = "Public Finance"
        ),
        GlossaryEntry(
            term = "Capital Expenditure",
            aliases = listOf("Capex", "capital spending"),
            plainDefinition = "Government spending that builds long-lived public assets—highways, railways, power grids, labs, schools, and hospitals—or reduces long-term liabilities.",
            whyItMatters = "Generates a far higher multi-year economic multiplier than routine consumption spending, boosting future productivity and tax revenues.",
            eraAnchor = "Public Finance"
        ),
        GlossaryEntry(
            term = "Fiscal Deficit",
            plainDefinition = "The gap between a government's total annual expenditure and its non-borrowing receipts—representing the total new debt the state must borrow that year.",
            whyItMatters = "Tracks sovereign borrowing sustainability, inflation risk, and how much private credit government borrowing absorbs.",
            eraAnchor = "FRBM & Macroeconomics"
        ),
        GlossaryEntry(
            term = "Primary Deficit",
            plainDefinition = "A government's Fiscal Deficit minus interest payments on previously accumulated debt—revealing whether current-year policy spending exceeds current revenues on its own.",
            whyItMatters = "Separates inherited debt-service burdens from today's active fiscal discipline.",
            eraAnchor = "Public Finance"
        ),
        GlossaryEntry(
            term = "Consolidated Fund",
            aliases = listOf("Consolidated Fund of India"),
            plainDefinition = "The central treasury account into which all tax revenues, loans, and repayments flow—governed by the constitutional rule that no money may be withdrawn without legislative Appropriation Act approval.",
            whyItMatters = "Operationalizes Parliament's historic 'power of the purse' over executive spending.",
            eraAnchor = "Article 266 · Public Finance"
        ),
        GlossaryEntry(
            term = "Budget Guillotine",
            aliases = listOf("guillotine"),
            plainDefinition = "A parliamentary procedure putting all remaining undiscussed ministerial spending demands to an immediate block vote when the scheduled budget debate deadline expires.",
            whyItMatters = "Reveals a real-world oversight gap when sprawling budgets pass without detailed line-by-line legislative scrutiny.",
            eraAnchor = "Parliamentary Budget Procedure"
        ),
        GlossaryEntry(
            term = "Rent-Seeking",
            aliases = listOf("economic rents"),
            plainDefinition = "Capturing wealth through monopoly licenses, rigged public tenders, or political favoritism rather than creating new economic value or competing fairly.",
            whyItMatters = "Explains how unchecked regulatory monopolies distort markets and fuel systemic corruption (Klitgaard's C = M + D − A).",
            eraAnchor = "Public Choice Economics"
        ),
        GlossaryEntry(
            term = "Ombudsman",
            aliases = listOf("Lokpal", "Lokayukta"),
            plainDefinition = "An independent public-grievance watchdog—originating in Sweden in 1809 and adapted in India as the Lokpal and Lokayuktas—empowered to investigate administrative abuse and corruption outside regular ministries.",
            whyItMatters = "Gives ordinary citizens a low-cost, impartial channel to challenge bureaucratic maladministration and bribery.",
            eraAnchor = "Sweden 1809 · Lokpal 2013"
        ),
        GlossaryEntry(
            term = "Exit, Voice, and Loyalty",
            aliases = listOf("Exit and Voice", "Hirschman"),
            plainDefinition = "Albert O. Hirschman's framework contrasting market 'Exit' (leaving a failing provider for a rival) with civic 'Voice' (protesting, petitioning, and organizing to fix a shared institution from within).",
            whyItMatters = "Shows why public schools and clinics deteriorate rapidly when affluent citizens quietly Exit instead of strengthening collective Voice.",
            eraAnchor = "Albert O. Hirschman · 1970"
        ),
        GlossaryEntry(
            term = "Social Audit",
            aliases = listOf("social audits"),
            plainDefinition = "A formal community-led verification process in which citizens cross-check official government financial records, work orders, and muster rolls directly against physical projects on the ground.",
            whyItMatters = "Catches ghost workers, fake bills, and substandard public works that distant top-down paper audits routinely miss.",
            eraAnchor = "MGNREGA & Grassroots Governance"
        ),
        GlossaryEntry(
            term = "Jan Sunwai",
            aliases = listOf("public hearing"),
            plainDefinition = "Open village public hearings—pioneered by Rajasthan's Mazdoor Kisan Shakti Sangathan (MKSS) in 1994—where official public-works records are read aloud so residents can verify wages and materials face-to-face.",
            whyItMatters = "Catalyzed India's 2005 Right to Information Act and turned transparency into a tangible tool for rural workers.",
            eraAnchor = "Rajasthan · 1994"
        ),
        GlossaryEntry(
            term = "Social Capital",
            aliases = listOf("bridging social capital", "bonding social capital"),
            plainDefinition = "Robert Putnam's concept of the horizontal civic networks, voluntary associations, and norms of mutual trust that enable communities to solve shared public problems—especially when 'bridging' across diverse groups.",
            whyItMatters = "Explains why two regions with identical constitutions and budgets often achieve dramatically different quality of public governance.",
            eraAnchor = "Robert Putnam · 1993"
        ),
        GlossaryEntry(
            term = "Fourth Estate",
            aliases = listOf("investigative journalism", "public sphere"),
            plainDefinition = "An independent, pluralistic press acting as an unofficial fourth branch of accountability—investigating state power, exposing corruption, and sustaining an informed democratic public sphere.",
            whyItMatters = "When local newsrooms collapse or succumb to partisan ad-capture, municipal corruption and sovereign borrowing costs rise measurably.",
            eraAnchor = "Democratic Public Sphere"
        ),
        // ─── International Law & Global Commons Glossary (Modules III–IV) ─────
        GlossaryEntry(
            term = "Westphalian Sovereignty",
            aliases = listOf("Peace of Westphalia", "territorial sovereignty"),
            plainDefinition = "The foundational 1648 international-law norm recognizing each state's exclusive domestic authority within fixed territorial borders, formal legal equality, and protection against foreign interference.",
            whyItMatters = "Forms the baseline grammar of modern diplomacy—and remains in constant creative tension with human-rights law and economic interdependence.",
            eraAnchor = "Münster & Osnabrück · 1648"
        ),
        GlossaryEntry(
            term = "Responsibility to Protect (R2P)",
            aliases = listOf("Responsibility to Protect", "R2P"),
            plainDefinition = "The 2005 UN World Summit principle reframing sovereignty as a duty to protect populations from genocide, war crimes, ethnic cleansing, and crimes against humanity—with UNSC collective action as a last resort.",
            whyItMatters = "Challenges absolute non-intervention during mass atrocities while fueling intense debate over selective enforcement and mission creep.",
            eraAnchor = "UN World Summit · 2005"
        ),
        GlossaryEntry(
            term = "Chapter VII",
            aliases = listOf("Chapter 7"),
            plainDefinition = "The binding enforcement chapter of the UN Charter empowering the Security Council to determine threats to peace, impose mandatory sanctions, or authorize collective military force.",
            whyItMatters = "Separates legally binding Security Council mandates from non-binding General Assembly recommendations and consent-based peacekeeping.",
            eraAnchor = "UN Charter · 1945"
        ),
        GlossaryEntry(
            term = "P5 Veto",
            aliases = listOf("Security Council veto", "Article 27"),
            plainDefinition = "The power under UN Charter Article 27(3) allowing any one of the five permanent Security Council members (US, UK, France, Russia, China) to block a substantive resolution with a negative vote.",
            whyItMatters = "Designed as a realist safety valve keeping superpowers inside the UN, yet repeatedly deadlocks Council responses and permanent-seat reform.",
            eraAnchor = "UN Charter Art. 27 · 1945"
        ),
        GlossaryEntry(
            term = "Jus Cogens",
            aliases = listOf("peremptory norm", "peremptory norms"),
            plainDefinition = "A supreme, unbreakable rule of international law—such as the prohibition of genocide, slavery, torture, and aggression—from which no state or treaty may ever derogate (Vienna Convention Art. 53).",
            whyItMatters = "Acts as international law's universal constitutional floor, rendering any conflicting treaty legally void from birth.",
            eraAnchor = "Vienna Convention · 1969"
        ),
        GlossaryEntry(
            term = "Pacta Sunt Servanda",
            plainDefinition = "The bedrock Latin principle codified in Vienna Convention Article 26 meaning 'agreements must be kept'—requiring every treaty in force to be performed in good faith.",
            whyItMatters = "Sustains trust across thousands of trade, aviation, climate, and diplomatic treaties even without a world police force.",
            eraAnchor = "Vienna Convention Art. 26 · 1969"
        ),
        GlossaryEntry(
            term = "Customary International Law",
            aliases = listOf("opinio juris"),
            plainDefinition = "Unwritten binding international law formed when widespread, consistent state practice merges with opinio juris—states' conviction that the practice is legally required.",
            whyItMatters = "Binds states even when they have not signed a particular treaty, as affirmed in ICJ Statute Article 38 and Nicaragua v. United States (1986).",
            eraAnchor = "ICJ Statute Art. 38 · 1945"
        ),
        GlossaryEntry(
            term = "Complementarity (ICC)",
            aliases = listOf("Complementarity", "Rome Statute"),
            plainDefinition = "The Rome Statute rule (Articles 1 & 17) making the International Criminal Court strictly a court of last resort—authorized to prosecute individuals only when domestic courts are genuinely unwilling or unable to act.",
            whyItMatters = "Preserves national judicial primacy while nudging countries to strengthen domestic war-crimes accountability.",
            eraAnchor = "Rome Statute · 1998"
        ),
        GlossaryEntry(
            term = "Supranationalism",
            aliases = listOf("pooled sovereignty", "supranational"),
            plainDefinition = "A deep model of regional integration—exemplified by the European Union—where member states pool legislative and judicial authority in shared institutions whose rules override conflicting domestic laws.",
            whyItMatters = "Generates unmatched single-market scale and global regulatory influence ('the Brussels Effect'), while sharpening democratic debates over national sovereignty.",
            eraAnchor = "European Union · 1957 – Present"
        ),
        GlossaryEntry(
            term = "Direct Effect (EU Law)",
            aliases = listOf("Direct Effect", "Van Gend en Loos"),
            plainDefinition = "The landmark doctrine established by the CJEU in Van Gend en Loos (1963) allowing ordinary citizens and businesses to invoke European treaty rights directly in their own national courts.",
            whyItMatters = "Transformed European economic treaties into a constitutionalized legal order enforced from the bottom up by domestic judges.",
            eraAnchor = "CJEU · 1963"
        ),
        GlossaryEntry(
            term = "Minilateralism",
            aliases = listOf("minilateral"),
            plainDefinition = "Issue-focused diplomacy bringing together the smallest coalition of key states—such as the Quad, G20, BRICS+, or I2U2—needed to solve a targeted regional or global problem quickly.",
            whyItMatters = "Delivers pragmatic speed when 193-nation universal bodies stall, though critics warn against sidelining smaller excluded nations.",
            eraAnchor = "21st-Century Diplomacy"
        ),
        GlossaryEntry(
            term = "Special Drawing Rights (SDRs)",
            aliases = listOf("Special Drawing Rights", "SDRs"),
            plainDefinition = "An international reserve asset created by the IMF in 1969, valued against a five-currency basket (USD, EUR, CNY, JPY, GBP), that central banks can exchange for hard currency during crises.",
            whyItMatters = "Provides vital global liquidity buffers—such as the $650 billion 2021 pandemic allocation—without requiring individual countries to borrow at punitive market rates.",
            eraAnchor = "IMF · 1969"
        ),
        GlossaryEntry(
            term = "Most-Favoured-Nation (MFN)",
            aliases = listOf("Most-Favoured-Nation", "MFN"),
            plainDefinition = "GATT Article I's core WTO non-discrimination rule requiring any tariff cut or trade privilege granted to one member to be extended immediately and unconditionally to all WTO members.",
            whyItMatters = "Prevents discriminatory tariff wars by locking equal baseline market access across more than 160 trading nations.",
            eraAnchor = "GATT 1947 · WTO 1995"
        ),
        GlossaryEntry(
            term = "Appellate Body",
            aliases = listOf("WTO Appellate Body"),
            plainDefinition = "The seven-member standing appeals court of the World Trade Organization's Dispute Settlement System—paralyzed since December 2019 due to blocked judicial appointments.",
            whyItMatters = "Its loss of quorum weakened binding global trade adjudication just as industrial subsidies, export controls, and friend-shoring surged.",
            eraAnchor = "WTO · 1995 – 2019"
        ),
        GlossaryEntry(
            term = "Polycentric Governance",
            aliases = listOf("polycentric", "Elinor Ostrom"),
            plainDefinition = "Nobel laureate Elinor Ostrom's empirical model showing that shared natural and global commons thrive through nested, overlapping local, national, and international authorities rather than a single central dictator.",
            whyItMatters = "Refutes Hardin's fatalistic Tragedy of the Commons and provides the institutional blueprint behind multi-level climate action.",
            eraAnchor = "Elinor Ostrom · 1990"
        ),
        GlossaryEntry(
            term = "Common But Differentiated Responsibilities (CBDR)",
            aliases = listOf("CBDR-RC", "CBDR", "Common But Differentiated Responsibilities"),
            plainDefinition = "The core UNFCCC climate-equity principle recognizing that while all nations share a duty to protect the climate, wealthier historic emitters hold greater mitigation and financing responsibilities.",
            whyItMatters = "Anchors North–South climate diplomacy, finance commitments, and Loss and Damage negotiations from Rio (1992) through Paris (2015).",
            eraAnchor = "UNFCCC · 1992"
        ),
        GlossaryEntry(
            term = "Nationally Determined Contributions (NDCs)",
            aliases = listOf("Nationally Determined Contributions", "NDCs", "NDC"),
            plainDefinition = "Self-designed national climate action plans submitted by all 195 Paris Agreement parties—reviewed transparently and upgraded every five years through the treaty's ambition 'ratchet mechanism.'",
            whyItMatters = "Enabled near-universal participation after Kyoto's rigid top-down caps stalled.",
            eraAnchor = "Paris Agreement · 2015"
        ),
        GlossaryEntry(
            term = "Multistakeholder Governance",
            aliases = listOf("ICANN", "IETF"),
            plainDefinition = "A decentralized internet-governance model uniting technical engineers, non-profit registries, businesses, civil society, and governments to maintain open global protocols rather than state-only control.",
            whyItMatters = "Sustained a single interoperable global internet—now contested by state-led 'cyber-sovereignty' walls and splintered digital rules.",
            eraAnchor = "Global Internet Architecture"
        ),
        GlossaryEntry(
            term = "Outer Space Treaty",
            aliases = listOf("OST", "non-appropriation"),
            plainDefinition = "The landmark 1967 UN treaty banning nuclear weapons in orbit, barring national sovereignty claims over the Moon or planets (Article II), and making states legally liable for private launches (Article VI).",
            whyItMatters = "Remains humanity's foundational orbital constitution—now tested by 10,000-satellite mega-constellations and lunar resource plans.",
            eraAnchor = "United Nations · 1967"
        ),
        GlossaryEntry(
            term = "Multipolarity",
            aliases = listOf("multipolar", "multipolar order"),
            plainDefinition = "An international system in which economic, technological, and strategic power is distributed across multiple major centers rather than one hegemon or two rigid Cold War superpowers.",
            whyItMatters = "Drives agile multi-alignment diplomacy, minilateral coalitions, and renewed emphasis on domestic state resilience.",
            eraAnchor = "21st-Century Global Order"
        ),
        GlossaryEntry(
            term = "Sovereign Compute",
            aliases = listOf("compute governance"),
            plainDefinition = "National or federated public AI supercomputing clusters and open datasets built so countries and researchers can train and audit frontier AI without exclusive dependence on foreign tech monopolies.",
            whyItMatters = "Connects AI safety, equitable Global South participation, and strategic digital autonomy.",
            eraAnchor = "Frontier AI Governance · 2020s"
        ),
        // ── Logic, Reason & Epistemology (Philosophy Modules I–II) ──
        GlossaryEntry(
            term = "Validity",
            aliases = listOf("valid argument", "deductive validity"),
            plainDefinition = "A structural property of a deductive argument where it is logically impossible for all premises to be true while the conclusion is false—regardless of whether the premises are actually true.",
            whyItMatters = "Separating logical form from factual truth lets you audit reasoning architecture cleanly before debating evidence.",
            eraAnchor = "Aristotle · Prior Analytics"
        ),
        GlossaryEntry(
            term = "Soundness",
            aliases = listOf("sound argument"),
            plainDefinition = "The gold standard of deductive proof: an argument that is both deductively valid in structure and built exclusively on factually true premises.",
            whyItMatters = "A valid argument with false premises can still be completely false; only soundness guarantees a true conclusion.",
            eraAnchor = "Formal Logic · Foundations"
        ),
        GlossaryEntry(
            term = "Modus Ponens",
            plainDefinition = "The fundamental valid conditional rule: If P then Q; P is true; therefore Q must be true.",
            whyItMatters = "Powers everyday forward deduction, legal rule application, and automated software inference engines.",
            eraAnchor = "Stoic Propositional Logic"
        ),
        GlossaryEntry(
            term = "Modus Tollens",
            plainDefinition = "The valid falsification rule: If P then Q; Q is false; therefore P must be false.",
            whyItMatters = "Forms the logical backbone of scientific falsification—when a theory's predicted consequence fails, the hypothesis is put on trial.",
            eraAnchor = "Stoic Logic & Falsification"
        ),
        GlossaryEntry(
            term = "Problem of Induction",
            aliases = listOf("Hume's Problem of Induction"),
            plainDefinition = "David Hume's 1748 challenge showing that generalizing from past observations to future events cannot be proved deductively, and proving it by past success is circular.",
            whyItMatters = "Reveals why empirical science and machine learning are always probabilistic and defeasible rather than deductively certain.",
            eraAnchor = "David Hume · 1748"
        ),
        GlossaryEntry(
            term = "Abduction",
            aliases = listOf("Inference to the Best Explanation", "abductive reasoning"),
            plainDefinition = "Charles Sanders Peirce's mode of reasoning that selects the simplest, most coherent hypothesis explaining a set of surprising clues or symptoms.",
            whyItMatters = "Drives medical diagnostics, criminal forensics, and scientific hypothesis generation whenever deduction cannot supply the answer.",
            eraAnchor = "C. S. Peirce · 19th Century"
        ),
        GlossaryEntry(
            term = "Motte-and-Bailey",
            aliases = listOf("Motte and Bailey"),
            plainDefinition = "A rhetorical bait-and-switch where a speaker advances a bold, controversial claim (the Bailey) and retreats to an obvious, uncontroversial truism (the Motte) whenever challenged.",
            whyItMatters = "Recognizing this two-step keeps public debates honest by pinning speakers to the claim they actually want to defend.",
            eraAnchor = "Nicholas Shackel · 2005"
        ),
        GlossaryEntry(
            term = "Necessary vs. Sufficient Condition",
            aliases = listOf("necessary condition", "sufficient condition"),
            plainDefinition = "A necessary condition must be present for an outcome (oxygen for fire), whereas a sufficient condition guarantees the outcome all by itself (being a square guarantees being a rectangle).",
            whyItMatters = "Confusing what is required with what is enough causes major errors in law, medicine, and policy design.",
            eraAnchor = "Analytical Method"
        ),
        GlossaryEntry(
            term = "Reductio ad Absurdum",
            plainDefinition = "A classic proof technique that temporarily assumes a claim is true and derives a logical contradiction or undeniable absurdity, proving the original assumption must be false.",
            whyItMatters = "Used from Euclid and Socrates to modern mathematics and Supreme Court oral arguments to stress-test principles cleanly.",
            eraAnchor = "Socratic & Euclidean Method"
        ),
        GlossaryEntry(
            term = "Steel-Manning",
            aliases = listOf("steel-man", "Principle of Charity"),
            plainDefinition = "Reconstructing the strongest, clearest, most charitable version of an opponent's argument before critiquing it—the opposite of attacking a weak strawman.",
            whyItMatters = "Anchored in Donald Davidson's Principle of Charity, steel-manning turns argument from tribal point-scoring into genuine discovery.",
            eraAnchor = "Davidson & Dennett"
        ),
        GlossaryEntry(
            term = "Justified True Belief (JTB)",
            aliases = listOf("Justified True Belief", "JTB"),
            plainDefinition = "Plato's classic tripartite analysis defining knowledge as a belief that is simultaneously held, factually true, and backed by good reasons.",
            whyItMatters = "Served as Western epistemology's baseline for 2,300 years until Gettier showed luck can satisfy all three conditions without knowledge.",
            eraAnchor = "Plato · Meno & Theaetetus"
        ),
        GlossaryEntry(
            term = "Gettier Problem",
            aliases = listOf("Gettier case", "Gettier counterexample"),
            plainDefinition = "Edmund Gettier's 1963 three-page critique proving Justified True Belief is insufficient for knowledge because a justified belief can end up true purely by accident.",
            whyItMatters = "Launched modern anti-luck epistemology, Safety conditions, Reliabilism, and Virtue Epistemology.",
            eraAnchor = "Edmund Gettier · 1963"
        ),
        GlossaryEntry(
            term = "Epistemic Luck",
            plainDefinition = "Accidentally arriving at a true belief—like checking a stopped clock at the exact minute it shows—when you could easily have been wrong.",
            whyItMatters = "Distinguishes genuine cognitive achievement and reliable skill from lucky guesses or accidentally right AI hallucinations.",
            eraAnchor = "Post-Gettier Epistemology"
        ),
        GlossaryEntry(
            term = "Pyrrhonism",
            aliases = listOf("epoché", "Pyrrhonian skepticism"),
            plainDefinition = "Ancient Greek therapeutic skepticism holding that because equally persuasive arguments oppose every dogmatic claim, suspending judgment (epoché) brings intellectual calm.",
            whyItMatters = "Teaches intellectual humility when evidence is genuinely deadlocked rather than rushing into overconfident dogma.",
            eraAnchor = "Pyrrho & Sextus Empiricus"
        ),
        GlossaryEntry(
            term = "Cogito Ergo Sum",
            aliases = listOf("Cogito", "I think, therefore I am"),
            plainDefinition = "René Descartes' indubitable bedrock conclusion in Meditations II: even if an Evil Demon deceives every sensory belief, the act of doubting proves the thinker exists.",
            whyItMatters = "Became the defining emblem of modern rationalist foundationalism and radical philosophical doubt.",
            eraAnchor = "René Descartes · 1641"
        ),
        GlossaryEntry(
            term = "A Priori vs. A Posteriori",
            aliases = listOf("a priori", "a posteriori"),
            plainDefinition = "Knowledge justified independently of sensory experience (a priori, like '2 + 2 = 4') versus knowledge that requires empirical observation (a posteriori, like 'water boils at 100°C').",
            whyItMatters = "Maps the central fault line between Rationalists, Empiricists, and Kant's critical synthesis.",
            eraAnchor = "Modern Epistemology"
        ),
        GlossaryEntry(
            term = "Synthetic A Priori",
            plainDefinition = "Immanuel Kant's revolutionary category of truths—such as geometry and universal causality—that expand real knowledge yet hold necessarily because the mind structures experience through them.",
            whyItMatters = "Bridged Rationalism and Empiricism in Kant's 1781 Critique of Pure Reason via his Copernican Revolution.",
            eraAnchor = "Immanuel Kant · 1781"
        ),
        GlossaryEntry(
            term = "Agrippa's Trilemma",
            aliases = listOf("Münchhausen Trilemma"),
            plainDefinition = "The classic regress puzzle showing that asking 'why?' for every justification seems to force an infinite chain, a circular loop, or an arbitrary dogmatic stop.",
            whyItMatters = "Drives the entire modern debate between Foundationalism, Coherentism, and Susan Haack's Foundherentism.",
            eraAnchor = "Agrippa · 1st Century CE"
        ),
        GlossaryEntry(
            term = "Foundationalism",
            aliases = listOf("Modest Foundationalism"),
            plainDefinition = "The view that justified beliefs rest like a building on basic, non-inferential beliefs (such as direct sensory experience)—with modest versions allowing even foundations to be revised.",
            whyItMatters = "Halts Agrippa's infinite regress while anchoring human thought directly to the external world.",
            eraAnchor = "Descartes to Modest Epistemology"
        ),
        GlossaryEntry(
            term = "Coherentism",
            aliases = listOf("Foundherentism"),
            plainDefinition = "The view that beliefs justify one another as an interlocking web rather than a pyramid; Susan Haack's Foundherentism merges this crossword web with direct experiential clues.",
            whyItMatters = "Explains how scientific peer review and journalism cross-check fallible evidence without succumbing to detached echo chambers.",
            eraAnchor = "Neurath & Susan Haack"
        ),
        GlossaryEntry(
            term = "Reliabilism",
            aliases = listOf("Process Reliabilism"),
            plainDefinition = "Alvin Goldman's externalist theory holding that a belief is justified if it is produced by a cognitive process—like sharp vision or calibrated measurement—that reliably yields truth.",
            whyItMatters = "Explains how children, animals, and everyday observers hold real knowledge without reciting formal philosophical proofs.",
            eraAnchor = "Alvin Goldman · 1979"
        ),
        // ── Logic, Reason & Epistemology (Philosophy Modules III–IV) ──
        GlossaryEntry(
            term = "Demarcation Problem",
            plainDefinition = "The core philosophy-of-science question of how to draw a principled boundary between genuine empirical science and pseudoscience or unfalsifiable ideology.",
            whyItMatters = "Protects medicine, public policy, and inquiry from theories that wear scientific jargon while dodging risky empirical tests.",
            eraAnchor = "Karl Popper · 1934"
        ),
        GlossaryEntry(
            term = "Falsifiability",
            aliases = listOf("falsifiable"),
            plainDefinition = "Karl Popper's criterion that a claim is genuinely scientific only if it makes risky predictions that specify what observable evidence could prove it wrong.",
            whyItMatters = "Shifts scientific rigor from hunting cheap confirmations to surviving severe, pre-specified attempts at refutation.",
            eraAnchor = "Logic of Scientific Discovery · 1934"
        ),
        GlossaryEntry(
            term = "Duhem-Quine Thesis",
            aliases = listOf("confirmation holism"),
            plainDefinition = "The insight that no scientific hypothesis ever faces an experimental test alone—it is always tested bundled with auxiliary assumptions about instruments, measurements, and background laws.",
            whyItMatters = "Explains why astronomers kept Newton when Uranus wobbled and discovered Neptune instead of naively scrapping gravity.",
            eraAnchor = "Duhem (1906) & Quine (1951)"
        ),
        GlossaryEntry(
            term = "Paradigm Shift",
            aliases = listOf("paradigm", "scientific revolution"),
            plainDefinition = "Thomas Kuhn's term for a revolutionary transition—triggered by crisis-level anomalies—in which a scientific community replaces its foundational framework, exemplars, and core concepts.",
            whyItMatters = "Explains historic leaps from Ptolemy to Copernicus, Newton to Einstein, and static continents to plate tectonics.",
            eraAnchor = "Thomas S. Kuhn · 1962"
        ),
        GlossaryEntry(
            term = "Incommensurability",
            plainDefinition = "Kuhn's thesis that rival scientific paradigms define key concepts and standards so differently that there is no purely neutral, theory-free measuring stick to compare them mechanically.",
            whyItMatters = "Spurred Kuhn's shared epistemic values and Imre Lakatos's progressive research programmes to defend rational comparison across revolutions.",
            eraAnchor = "Structure of Scientific Revolutions · 1962"
        ),
        GlossaryEntry(
            term = "Pramāṇa",
            aliases = listOf("Pramāṇas", "Pramana"),
            plainDefinition = "Classical Indian epistemology's foundational term for a valid, reliable instrument or source of veridical knowledge (pramā)—such as perception, inference, comparison, or trustworthy testimony.",
            whyItMatters = "Organized two millennia of rigorous Indian philosophical debates across Nyāya, Buddhist, Jain, and Cārvāka schools.",
            eraAnchor = "Nyāya Sūtra · c. 2nd c. CE"
        ),
        GlossaryEntry(
            term = "Pratyakṣa",
            aliases = listOf("Pratyaksha"),
            plainDefinition = "Direct sensory perception—the foundational Pramāṇa accepted by every classical Indian philosophical school, and the sole valid knowledge source recognized by Cārvāka materialists.",
            whyItMatters = "Anchors Indian epistemology directly in observable empirical contact with the world.",
            eraAnchor = "Classical Indian Epistemology"
        ),
        GlossaryEntry(
            term = "Anumāna",
            aliases = listOf("Anumana", "Pañcāvayava"),
            plainDefinition = "Structured inference in Indian Nyāya logic, formalized through a five-step proof (Pañcāvayava) uniting a claim, observed sign (smoke), universal rule with real example, application, and conclusion.",
            whyItMatters = "Bridges formal deductive validity with real-world empirical corroboration.",
            eraAnchor = "Nyāya Sūtra & Vātsyāyana"
        ),
        GlossaryEntry(
            term = "Vyāpti",
            aliases = listOf("Vyapti", "invariable concomitance"),
            plainDefinition = "The universal, exception-free relationship linking an observed sign (like smoke) to an inferred property (like fire) that makes Nyāya inference reliable.",
            whyItMatters = "Cārvāka's challenge to proving universal vyāpti from finite observations anticipated David Hume's Problem of Induction by over a millennium.",
            eraAnchor = "Nyāya & Navya-Nyāya Logic"
        ),
        GlossaryEntry(
            term = "Śabda",
            aliases = listOf("Shabda", "āpta"),
            plainDefinition = "Valid knowledge gained through the verbal testimony of a competent, truthful, non-deceptive expert (āpta)—recognized by Nyāya as an irreducible Pramāṇa.",
            whyItMatters = "Anticipates modern analytic social epistemology's recognition that human knowledge depends heavily on trustworthy testimony.",
            eraAnchor = "Nyāya Sūtra 1.1.7"
        ),
        GlossaryEntry(
            term = "Anekāntavāda",
            aliases = listOf("Anekantavada", "many-sidedness"),
            plainDefinition = "The foundational Jain epistemological doctrine holding that complex reality has many distinct aspects, so rigid one-sided dogmatism (ekānta) always misses vital dimensions of truth.",
            whyItMatters = "Cultivates intellectual non-violence (ahimsa) and disciplined perspective-taking without collapsing into lazy relativism.",
            eraAnchor = "Classical Jain Philosophy"
        ),
        GlossaryEntry(
            term = "Syādvāda",
            aliases = listOf("Syadvada", "Saptabhaṅgī"),
            plainDefinition = "Jain sevenfold conditional predication requiring thinkers to qualify claims with syāt ('from a specific standpoint, time, place, and aspect') to dissolve false contradictions.",
            whyItMatters = "Teaches analytical precision by forcing speakers to specify exact boundary conditions before calling a rival flatly wrong.",
            eraAnchor = "Jain Logic · Mallisena"
        ),
        GlossaryEntry(
            term = "Bayesian Credence",
            aliases = listOf("credences", "Bayes' Theorem", "Bayesian updating"),
            plainDefinition = "A numerical degree of belief between 0% and 100% updated mathematically via Bayes' Theorem by combining starting base rates (priors) with diagnostic likelihood ratios of new evidence.",
            whyItMatters = "Replaces rigid binary certainty with calibrated probabilistic judgment across medicine, forecasting, and machine learning.",
            eraAnchor = "Thomas Bayes (1763) & Frank Ramsey (1926)"
        ),
        GlossaryEntry(
            term = "Dutch Book Argument",
            aliases = listOf("Dutch Book"),
            plainDefinition = "Frank Ramsey and Bruno de Finetti's proof that anyone whose numerical beliefs violate the axioms of probability can be offered a combo of individually fair bets that guarantees a sure financial loss.",
            whyItMatters = "Proves probability axioms are the exact logical laws of consistency for partial belief under uncertainty.",
            eraAnchor = "Ramsey (1926) & de Finetti (1937)"
        ),
        GlossaryEntry(
            term = "Sense vs. Reference",
            aliases = listOf("Sinn", "Bedeutung", "Sense and Reference"),
            plainDefinition = "Gottlob Frege's 1892 distinction between the external object a term points to (Reference / Bedeutung) and the conceptual angle or mode of presentation through which we grasp it (Sense / Sinn).",
            whyItMatters = "Explains why 'Morning Star = Evening Star' is an informative astronomical discovery even though both names refer to Venus.",
            eraAnchor = "Gottlob Frege · 1892"
        ),
        GlossaryEntry(
            term = "Language Game",
            aliases = listOf("Language Games", "meaning is use"),
            plainDefinition = "Ludwig Wittgenstein's concept in Philosophical Investigations showing that words gain meaning not as static dictionary labels, but through their living, rule-governed social use.",
            whyItMatters = "Transformed philosophy of language, linguistics, and cognitive science by grounding meaning in shared public practices.",
            eraAnchor = "Ludwig Wittgenstein · 1953"
        ),
        GlossaryEntry(
            term = "Epistemic Bubble vs. Echo Chamber",
            aliases = listOf("Epistemic Bubble", "Echo Chamber"),
            plainDefinition = "C. Thi Nguyen's distinction between a passive network that merely omits outside voices (epistemic bubble) and an active structure that pre-emptively discredits all outsiders as hostile liars (echo chamber).",
            whyItMatters = "Explains why sharing facts pops bubbles easily yet often backfires inside echo chambers until personal trust is rebuilt.",
            eraAnchor = "C. Thi Nguyen · 2020"
        ),
        GlossaryEntry(
            term = "Testimonial Injustice",
            plainDefinition = "Miranda Fricker's term for the epistemic harm inflicted when identity prejudice causes a listener to unfairly deflate a speaker's credibility before evaluating their evidence.",
            whyItMatters = "Harms not only the silenced speaker, but also the listener and community by blocking accurate evidence from public view.",
            eraAnchor = "Miranda Fricker · 2007"
        ),
        GlossaryEntry(
            term = "Hermeneutical Injustice",
            plainDefinition = "Miranda Fricker's term for a structural gap in society's shared interpretive vocabulary that prevents people from naming, understanding, or communicating a real lived experience.",
            whyItMatters = "Shows why coining shared public concepts—like workplace harassment or postpartum depression—expands collective knowledge and justice.",
            eraAnchor = "Miranda Fricker · 2007"
        ),
        GlossaryEntry(
            term = "Symbol Grounding Problem",
            aliases = listOf("Symbol Grounding", "confabulation"),
            plainDefinition = "Stevan Harnad's challenge asking how abstract symbols inside a formal or statistical AI system anchor intrinsically to real-world meaning rather than merely pointing to other symbols.",
            whyItMatters = "Explains why fluent Large Language Models can smoothly confabulate fake facts unless tethered to verifiable tools and human auditing.",
            eraAnchor = "Stevan Harnad · 1990"
        ),
        GlossaryEntry(
            term = "Virtue Epistemology",
            aliases = listOf("intellectual virtues", "intellectual humility"),
            plainDefinition = "A contemporary framework uniting Ernest Sosa's reliable cognitive competence (apt belief) with Linda Zagzebski's truth-loving character traits—intellectual humility, courage, and open-mindedness.",
            whyItMatters = "Solves both Gettier luck and smart 'myside bias' by anchoring analytical rigor in honest, lifelong intellectual character.",
            eraAnchor = "Sosa (1991) & Zagzebski (1996)"
        ),
        GlossaryEntry(
            term = "Eudaimonia",
            aliases = listOf("human flourishing"),
            plainDefinition = "Aristotle's highest human good—often translated as 'flourishing' or 'living well'—defined as active, lifelong exercise of rational and moral excellence rather than a fleeting pleasant mood.",
            whyItMatters = "Shifts ethics from chasing isolated pleasure spikes to cultivating a coherent, resilient, well-lived human life.",
            eraAnchor = "Aristotle · Nicomachean Ethics"
        ),
        GlossaryEntry(
            term = "Phronēsis",
            aliases = listOf("Phronesis", "practical wisdom"),
            plainDefinition = "Aristotle's master intellectual virtue of situational moral judgment—knowing how to read concrete stakes, emotions, and timing to choose the right action for the right reason.",
            whyItMatters = "Explains why moral checklists fail without seasoned human discernment when unprecedented real-world dilemmas strike.",
            eraAnchor = "Aristotle · c. 350 BCE"
        ),
        GlossaryEntry(
            term = "Doctrine of the Mean",
            aliases = listOf("Golden Mean"),
            plainDefinition = "Aristotle's principle that each virtue of character sits at a context-calibrated sweet spot between two vices—deficiency and excess (such as courage between cowardice and recklessness).",
            whyItMatters = "Clarifies that virtue is neither passive moderation nor rigid arithmetic, but targeted excellence relative to each situation.",
            eraAnchor = "Aristotle · Nicomachean Ethics"
        ),
        GlossaryEntry(
            term = "Categorical Imperative",
            aliases = listOf("Formula of Humanity", "Universal Law"),
            plainDefinition = "Immanuel Kant's unconditional supreme moral law: act only on maxims you can consistently will as universal laws, and always treat humanity as an end in itself—never merely as a means.",
            whyItMatters = "Establishes inviolable human dignity and informed consent as non-negotiable barriers against exploitation and instrumental abuse.",
            eraAnchor = "Immanuel Kant · 1785"
        ),
        GlossaryEntry(
            term = "Prima Facie Duty",
            aliases = listOf("prima facie duties", "W. D. Ross"),
            plainDefinition = "W. D. Ross's concept of a genuinely binding moral obligation (such as promise-keeping, reparation, or non-maleficence) that holds unless outweighed by an even more urgent competing duty.",
            whyItMatters = "Rescues deontology from rigid absolutism by explaining how to resolve real-world moral conflicts without erasing moral residue.",
            eraAnchor = "W. D. Ross · 1930"
        ),
        GlossaryEntry(
            term = "Act vs. Rule Consequentialism",
            aliases = listOf("Act Utilitarianism", "Rule Utilitarianism"),
            plainDefinition = "The core divide in consequentialist ethics: Act Consequentialism judges every individual choice directly by its net outcomes, whereas Rule Consequentialism judges actions by generally beneficial institutional rules.",
            whyItMatters = "Explains how utilitarians like Mill defend stable rights, free speech, and hospital trust against short-sighted case-by-case sacrifices.",
            eraAnchor = "Bentham (1789) & Mill (1861)"
        ),
        GlossaryEntry(
            term = "Experience Machine",
            aliases = listOf("Robert Nozick"),
            plainDefinition = "Robert Nozick's 1974 thought experiment asking whether you would plug permanently into a neuro-virtual tank simulating a lifetime of guaranteed bliss while never truly doing or connecting with anything real.",
            whyItMatters = "Most people's refusal refutes pure hedonism, proving humans value authentic agency, truth, and genuine relationships beyond subjective feelings.",
            eraAnchor = "Robert Nozick · 1974"
        ),
        GlossaryEntry(
            term = "Contractualism",
            aliases = listOf("Reasonable Rejectability", "T. M. Scanlon"),
            plainDefinition = "T. M. Scanlon's normative framework defining an act as wrong if it is disallowed by principles that no affected individual could reasonably reject as a basis for informed, unforced general agreement.",
            whyItMatters = "Blocks utilitarian aggregation of trivial gains across millions from overriding catastrophic burdens on a single vulnerable person.",
            eraAnchor = "T. M. Scanlon · 1998"
        ),
        GlossaryEntry(
            term = "Ethics of Care",
            aliases = listOf("Care Ethics", "Carol Gilligan"),
            plainDefinition = "A relational moral tradition—pioneered by Carol Gilligan, Nel Noddings, and Joan Tronto—grounding ethics in attentiveness, responsiveness, and responsibility toward vulnerable, interdependent human beings.",
            whyItMatters = "Corrects the blind spot of autonomous-contractor theories by placing childhood dependency, caregiving, illness, and disability at the center of justice.",
            eraAnchor = "Carol Gilligan · 1982"
        ),
        GlossaryEntry(
            term = "Euthyphro Dilemma",
            aliases = listOf("Euthyphro"),
            plainDefinition = "Plato's foundational metaethical question: is an act morally good because the gods command it (making morality arbitrary), or do the gods command it because it is already independently good?",
            whyItMatters = "Tests every authority-based ethic—religious or political—by separating raw power to command from objective moral justification.",
            eraAnchor = "Plato · c. 399 BCE"
        ),
        GlossaryEntry(
            term = "Is–Ought Gap",
            aliases = listOf("Is-Ought Gap", "Hume's Guillotine", "Hume's Law"),
            plainDefinition = "David Hume's 1739 logical barrier proving that purely descriptive statements about how the world 'is' can never deductively establish a prescriptive 'ought' without an explicit normative premise.",
            whyItMatters = "Exposes hidden value assumptions smuggled into evolutionary, historical, or purely data-driven policy claims.",
            eraAnchor = "David Hume · 1739"
        ),
        GlossaryEntry(
            term = "Open Question Argument",
            aliases = listOf("Naturalistic Fallacy"),
            plainDefinition = "G. E. Moore's 1903 test showing that for any natural property N (like pleasure or survival), asking 'X has N, but is X actually good?' remains genuinely open—so 'good' cannot simply mean N.",
            whyItMatters = "Launched modern analytic metaethics by separating empirical science from conceptual analysis of moral value.",
            eraAnchor = "G. E. Moore · 1903"
        ),
        GlossaryEntry(
            term = "Moral Realism",
            aliases = listOf("Non-Naturalist Realism", "Naturalist Realism"),
            plainDefinition = "The metaethical view that moral claims express genuine beliefs, some of which are objectively true independently of human opinions, cultural polls, or personal desires.",
            whyItMatters = "Grounds universal human rights and explains how entire societies can be genuinely mistaken and make real moral progress.",
            eraAnchor = "Analytic Metaethics"
        ),
        GlossaryEntry(
            term = "Error Theory",
            aliases = listOf("J. L. Mackie"),
            plainDefinition = "J. L. Mackie's 1977 anti-realist thesis holding that ordinary moral language tries to state objective, categorically binding facts—but because no such facts exist in nature, all positive moral assertions are systematically false.",
            whyItMatters = "Poses one of the sharpest naturalistic challenges to moral realism while raising the question of what follows for everyday ethics.",
            eraAnchor = "J. L. Mackie · 1977"
        ),
        GlossaryEntry(
            term = "Argument from Queerness",
            aliases = listOf("queerness"),
            plainDefinition = "J. L. Mackie's ontological and epistemological objection that objective moral values would be metaphysically bizarre ('queer') entities with built-in magnetic pull ('to-be-pursuedness') undetectable by empirical science.",
            whyItMatters = "Forces moral realists and constructivists to explain clearly how normative reasons fit into a scientific worldview.",
            eraAnchor = "J. L. Mackie · 1977"
        ),
        GlossaryEntry(
            term = "Emotivism",
            aliases = listOf("Expressivism", "Frege-Geach Problem"),
            plainDefinition = "The non-cognitivist theory (A. J. Ayer, C. L. Stevenson) that moral utterances do not report true-or-false facts, but instead express emotional approval or disapproval ('Hurrah!' / 'Boo!')—challenged by the Frege-Geach logical embedding problem.",
            whyItMatters = "Explains why moral judgment is tightly linked to motivation, while sparking modern quasi-realism to recover moral logic.",
            eraAnchor = "A. J. Ayer · 1936"
        ),
        GlossaryEntry(
            term = "Metaethical Constructivism",
            aliases = listOf("Kantian Constructivism", "Christine Korsgaard"),
            plainDefinition = "The metaethical middle path (Christine Korsgaard, John Rawls) arguing that objective moral truths are neither mind-independent cosmic objects nor arbitrary whims, but standards generated by the rational structure of practical agency.",
            whyItMatters = "Offers universal, binding moral objectivity without invoking metaphysically spooky entities.",
            eraAnchor = "Korsgaard · 1996"
        ),
        GlossaryEntry(
            term = "Value Pluralism",
            aliases = listOf("Objective Value Pluralism", "Isaiah Berlin"),
            plainDefinition = "Isaiah Berlin's thesis that multiple genuinely objective human goods—such as liberty, equality, mercy, and loyalty—can irreducibly conflict, preventing any single utopian formula while still forbidding universal evils like cruelty.",
            whyItMatters = "Allows democratic societies to honor real cultural diversity and tragic trade-offs without sliding into 'anything-goes' moral relativism.",
            eraAnchor = "Isaiah Berlin · 1958"
        ),
        GlossaryEntry(
            term = "Akrasia",
            aliases = listOf("weakness of will"),
            plainDefinition = "Acting intentionally against one's own better judgment—knowingly choosing a worse option even while sincerely endorsing the better one, analyzed by Plato, Aristotle, and Donald Davidson.",
            whyItMatters = "Reveals why knowing what is right is never enough without habit design, emotional training, and supportive social environments.",
            eraAnchor = "Aristotle · Moral Psychology"
        ),
        GlossaryEntry(
            term = "Moral Luck",
            aliases = listOf("Resultant Luck", "Control Principle"),
            plainDefinition = "The unsettling paradox (Bernard Williams & Thomas Nagel, 1976) that we judge people morally different because of factors outside their control—like two identically drunk drivers where only one happens to hit a pedestrian.",
            whyItMatters = "Exposes a deep collision between ideal fairness (only judging what we control) and how criminal law and human conscience actually work.",
            eraAnchor = "Williams & Nagel · 1976"
        ),
        GlossaryEntry(
            term = "Moral Saints",
            aliases = listOf("Susan Wolf"),
            plainDefinition = "Susan Wolf's 1982 critique arguing that a life devoted exclusively to maximizing moral perfection—whether utilitarian or Kantian—would crowd out humor, art, friendship, and vibrant personal ideals.",
            whyItMatters = "Reminds ethicists that morality is an indispensable boundary and compass within a full human life, not a tyrannical erasure of individuality.",
            eraAnchor = "Susan Wolf · 1982"
        ),
        GlossaryEntry(
            term = "Svadharma",
            aliases = listOf("sādhāraṇa dharma"),
            plainDefinition = "In classical Indian ethics, contextual role duty tied to one's vocation and social station—contrasted with sādhāraṇa dharma, universal moral duties like truthfulness and non-harm binding every human being.",
            whyItMatters = "Exposes the timeless tragic tension explored in the Bhagavad Gītā when institutional obligations collide with universal conscience.",
            eraAnchor = "Bhagavad Gītā · c. 200 BCE"
        ),
        GlossaryEntry(
            term = "Niṣkāma Karma",
            aliases = listOf("Niskama Karma", "desireless action"),
            plainDefinition = "The Bhagavad Gītā's ethic of performing principled action wholeheartedly while releasing anxious, egoistic clinging to personal praise, profit, or victory.",
            whyItMatters = "Offers a disciplined middle way between selfish reward-chasing and passive withdrawal from civic responsibility.",
            eraAnchor = "Bhagavad Gītā 2.47"
        ),
        GlossaryEntry(
            term = "Lokasaṃgraha",
            aliases = listOf("Lokasamgraha", "welfare of the world"),
            plainDefinition = "Literally 'holding the world together'—the Bhagavad Gītā's outward civic standard directing principled action toward social cohesion, mutual trust, and shared public welfare.",
            whyItMatters = "Inspired Tilak, Gandhi, and modern Indian civic ethics by uniting personal integrity with public solidarity.",
            eraAnchor = "Bhagavad Gītā 3.20"
        ),
        GlossaryEntry(
            term = "Nīti vs. Nyāya",
            aliases = listOf("Niti vs. Nyaya", "nīti", "nyāya"),
            plainDefinition = "Amartya Sen's distinction from classical Sanskrit jurisprudence between nīti (pure institutional rule-correctness and strict duty) and nyāya (realized human lives and actual consequences in the world).",
            whyItMatters = "Reframes Krishna versus Arjuna—and modern theories of justice—around preventing concrete human suffering rather than perfecting abstract rules alone.",
            eraAnchor = "Amartya Sen · 2009"
        ),
        GlossaryEntry(
            term = "Karuṇā",
            aliases = listOf("Karuna", "mettā", "sīla"),
            plainDefinition = "Active Buddhist compassion—paired with mettā (loving-kindness) and sīla (ethical discipline)—cultivating the fearless resolve to alleviate suffering wherever it arises.",
            whyItMatters = "Culminates in Śāntideva's Nalanda proof that suffering has no permanent ego-owner and ought to be prevented regardless of whose body feels it.",
            eraAnchor = "Buddhist Ethics & Śāntideva"
        ),
        GlossaryEntry(
            term = "Ahiṃsā",
            aliases = listOf("Ahimsa", "aparigraha"),
            plainDefinition = "Jainism's supreme ethical law (ahiṃsā paramo dharmaḥ) commanding radical non-violence in thought, speech, and bodily deed toward every living creature (jīva), paired with non-possessiveness (aparigraha).",
            whyItMatters = "Pioneered universal animal and ecological ethics millennia ago and inspired modern non-violent civil rights movements worldwide.",
            eraAnchor = "Mahāvīra · Ācārāṅga Sūtra"
        ),
        GlossaryEntry(
            term = "Ren (Confucian)",
            aliases = listOf("Confucian ren", "humaneness"),
            plainDefinition = "Confucius's highest moral virtue—warm humaneness, sympathetic empathy, and reciprocity ('do not impose on others what you do not desire') nurtured inside family and civic relationships.",
            whyItMatters = "Anchors East Asian virtue ethics in concrete relational care rather than solitary abstract individualism.",
            eraAnchor = "Confucius · Analects"
        ),
        GlossaryEntry(
            term = "Li (Ritual Propriety)",
            aliases = listOf("ritual propriety"),
            plainDefinition = "Confucian social choreography—shared customs, music, manners, and civic ceremonies that embody inner humaneness (ren) and sculpt moral character through daily habit.",
            whyItMatters = "Demonstrates how everyday social norms sustain civic trust far more deeply than harsh coercive policing alone.",
            eraAnchor = "Confucius & Xunzi"
        ),
        GlossaryEntry(
            term = "Jian Ai (Impartial Care)",
            aliases = listOf("Jian Ai", "impartial universal care"),
            plainDefinition = "Mozi's fifth-century BCE consequentialist principle demanding impartial concern for every family and state equally—rejecting Confucian graded family favoritism as a root cause of war.",
            whyItMatters = "Launched Asia's earliest systematic consequentialism over two millennia before Jeremy Bentham.",
            eraAnchor = "Mozi · c. 430 BCE"
        ),
        GlossaryEntry(
            term = "Ubuntu",
            aliases = listOf("umuntu ngumuntu ngabantu"),
            plainDefinition = "Southern African relational ethic ('a person is a person through other persons') holding that full moral humanity flourishes through solidarity, shared identity, dignity, and restorative justice.",
            whyItMatters = "Guided South Africa's Truth and Reconciliation Commission and its 1995 Constitutional Court abolition of the death penalty.",
            eraAnchor = "Desmond Tutu & Thaddeus Metz"
        ),
        GlossaryEntry(
            term = "Oikeiōsis",
            aliases = listOf("Oikeiosis", "Hierocles' circles", "cosmopolis"),
            plainDefinition = "The Stoic developmental process of 'making familiar'—modeled by Hierocles' concentric circles—systematically pulling family, neighbors, strangers, and all humanity inward into one shared cosmopolis.",
            whyItMatters = "Bridges warm local loyalty with universal cosmopolitan human rights across borders.",
            eraAnchor = "Hierocles & Marcus Aurelius"
        ),
        GlossaryEntry(
            term = "Principlism",
            aliases = listOf("Four Principles", "Beneficence", "Non-Maleficence"),
            plainDefinition = "Tom Beauchamp and James Childress's landmark bioethical framework balancing four co-equal prima facie norms: Autonomy, Beneficence, Non-Maleficence ('do no harm'), and Justice.",
            whyItMatters = "Gives clinicians, hospital boards, and pandemic triage panels a transparent shared moral compass.",
            eraAnchor = "Beauchamp & Childress · 1979"
        ),
        GlossaryEntry(
            term = "Informed Consent",
            aliases = listOf("Nuremberg Code", "Belmont Report"),
            plainDefinition = "Voluntary, uncoerced authorization by a competent patient or research participant after clear disclosure and genuine comprehension of material risks and alternatives.",
            whyItMatters = "Forged by the 1947 Nuremberg Code and 1979 Belmont Report to end medical paternalism and shield vulnerable subjects from exploitation.",
            eraAnchor = "Nuremberg (1947) & Belmont (1979)"
        ),
        GlossaryEntry(
            term = "Germline Editing",
            aliases = listOf("CRISPR germline", "somatic editing"),
            plainDefinition = "Altering the DNA of human embryos, eggs, or sperm so genetic changes pass permanently to every future descendant—contrasted with non-heritable somatic gene therapy for one consenting patient.",
            whyItMatters = "Raises profound bioethical concerns over non-consent of the unborn, irreversible off-target risk, and biological inequality.",
            eraAnchor = "CRISPR Bioethics · 2012 – Present"
        ),
        GlossaryEntry(
            term = "Speciesism",
            aliases = listOf("expanding moral circle"),
            plainDefinition = "The arbitrary moral bias (coined by Richard Ryder and popularized by Peter Singer) of discounting a sentient being's suffering solely because it belongs to a non-human biological species.",
            whyItMatters = "Challenges factory farming and widens modern ethics around sentience—the capacity to suffer and flourish.",
            eraAnchor = "Peter Singer · 1975"
        ),
        GlossaryEntry(
            term = "Non-Identity Problem",
            aliases = listOf("Repugnant Conclusion"),
            plainDefinition = "Derek Parfit's 1984 population-ethics puzzle showing that major climate or energy policies alter which specific future individuals are ever born—complicating narrow 'worse-off victim' harm definitions.",
            whyItMatters = "Proves our moral obligations to future generations require broader impersonal or baseline-dignity standards beyond individual victim identity.",
            eraAnchor = "Derek Parfit · 1984"
        ),
        GlossaryEntry(
            term = "Perfect Moral Storm",
            aliases = listOf("intergenerational buck-passing"),
            plainDefinition = "Stephen Gardiner's 2011 diagnosis of climate change as a convergence of three ethical traps—global spatial asymmetry, intergenerational buck-passing onto the unborn, and thin moral theories inviting delay.",
            whyItMatters = "Explains why smart, decent societies still rationalize climate procrastination unless anchored by durable intergenerational institutions.",
            eraAnchor = "Stephen M. Gardiner · 2011"
        ),
        GlossaryEntry(
            term = "Value Alignment",
            aliases = listOf("Goodhart's Law", "reward hacking"),
            plainDefinition = "The technical and political challenge of ensuring powerful AI systems act reliably in accordance with plural human values rather than gaming narrow proxy metrics (Goodhart's Law / reward hacking).",
            whyItMatters = "Demonstrates that specifying what humanity genuinely values is a democratic moral problem, never purely a coding problem.",
            eraAnchor = "Wiener (1960) & AI Ethics"
        ),
        GlossaryEntry(
            term = "Responsibility Gap",
            aliases = listOf("fairness impossibility"),
            plainDefinition = "Andreas Matthias's 2004 diagnosis of the accountability vacuum when self-learning autonomous systems cause unforeseen harms that neither programmers nor operators directly intended.",
            whyItMatters = "Drives modern AI governance toward strict deployer liability, contestability rights, and mandatory human oversight in high-stakes decisions.",
            eraAnchor = "Andreas Matthias · 2004"
        ),
        GlossaryEntry(
            term = "Reflective Equilibrium",
            aliases = listOf("Wide Reflective Equilibrium"),
            plainDefinition = "John Rawls's self-correcting ethical method—expanded by Norman Daniels—working back and forth between general moral principles, concrete considered judgments, global traditions, and empirical facts until they cohere.",
            whyItMatters = "Provides disciplined ethical reasoning without relying on rigid dogmas or unexamined gut prejudices.",
            eraAnchor = "John Rawls · 1971"
        ),
        GlossaryEntry(
            term = "Moral Uncertainty",
            aliases = listOf("moral hedging"),
            plainDefinition = "The decision-theoretic framework (Lockhart; MacAskill, Bykvist & Ord) for choosing responsibly when genuinely uncertain which fundamental ethical theory is true—favoring robust options and avoiding catastrophic moral error.",
            whyItMatters = "Combines epistemic humility with practical courage, guarding against ethical fanaticism under real-world complexity.",
            eraAnchor = "MacAskill, Bykvist & Ord · 2020"
        ),
        GlossaryEntry(
            term = "Ontology",
            aliases = listOf("ontological commitment"),
            plainDefinition = "The branch of metaphysics investigating what fundamentally exists and how entities fall into basic categories—disciplined by W. V. O. Quine's rule that 'to be is to be the value of a bound variable.'",
            whyItMatters = "Decides whether numbers, properties, minds, and quantum fields belong in our core inventory of reality.",
            eraAnchor = "Parmenides to Quine"
        ),
        GlossaryEntry(
            term = "Hylomorphism",
            aliases = listOf("matter and form"),
            plainDefinition = "Aristotle's metaphysical doctrine (from hylē, matter, and morphē, form) holding that concrete physical substances are unified compounds of matter organized by an active immanent form.",
            whyItMatters = "Bridges Plato's transcendent Forms and raw materialism while shaping classical biology, medieval thought, and modern philosophy of mind.",
            eraAnchor = "Aristotle · Metaphysics"
        ),
        GlossaryEntry(
            term = "Problem of Universals",
            aliases = listOf("Nominalism", "Ockham's Razor"),
            plainDefinition = "The enduring metaphysical debate over whether shared repeatable properties (like 'redness' or 'negative charge') exist as real abstract entities (Realism) or are merely shared names for concrete particulars (Nominalism).",
            whyItMatters = "Underpins debates over mathematical Platonism, natural laws, and scientific simplicity (Ockham's Razor).",
            eraAnchor = "Plato, Aristotle & Ockham"
        ),
        GlossaryEntry(
            term = "Ship of Theseus",
            aliases = listOf("Leibniz's Law"),
            plainDefinition = "Plutarch's and Hobbes's classic persistence paradox: if every rotting plank of a ship is gradually replaced—and the discarded original planks are reassembled into a second ship—which one is the original?",
            whyItMatters = "Exposes the tension between material composition and structural continuity in identity over time.",
            eraAnchor = "Plutarch & Hobbes"
        ),
        GlossaryEntry(
            term = "Psychological Continuity",
            aliases = listOf("Animalism", "Relation R"),
            plainDefinition = "John Locke's criterion holding that personal identity across time tracks overlapping chains of consciousness, memory, and character—opposed by Eric Olson's biological Animalism and refined by Derek Parfit's Relation R.",
            whyItMatters = "Governs moral responsibility across decades, dementia care ethics, and mind-uploading debates.",
            eraAnchor = "Locke (1690) & Parfit (1984)"
        ),
        GlossaryEntry(
            term = "Anattā",
            aliases = listOf("Anatta", "no-self", "anātman"),
            plainDefinition = "The foundational Buddhist metaphysical doctrine (illustrated by the chariot analogy in the Milindapañha) denying any permanent, unchanging ego-substance behind our flowing stream of mental and physical events.",
            whyItMatters = "Converges strikingly with David Hume's bundle theory and Derek Parfit's reductionist account of personal identity.",
            eraAnchor = "Early Buddhism · c. 500 BCE"
        ),
        GlossaryEntry(
            term = "A-Series vs. B-Series",
            aliases = listOf("A-series", "B-series"),
            plainDefinition = "J. M. E. McTaggart's 1908 distinction between dynamic tensed time (past, present, future) and tenseless permanent ordering ('earlier than,' 'simultaneous with,' 'later than').",
            whyItMatters = "Supplies the exact vocabulary for modern debates between commonsense Presentism and relativistic physics.",
            eraAnchor = "J. M. E. McTaggart · 1908"
        ),
        GlossaryEntry(
            term = "Eternalism (Block Universe)",
            aliases = listOf("Block Universe", "Eternalism", "Presentism"),
            plainDefinition = "The four-dimensional spacetime view that past, present, and future events all exist equally—contrasted with Presentism (only the present exists) and strongly supported by Einstein's relativity of simultaneity.",
            whyItMatters = "Aligns metaphysics of time with Minkowski spacetime while preserving causal agency along human worldlines.",
            eraAnchor = "Minkowski (1908) & Putnam (1967)"
        ),
        GlossaryEntry(
            term = "Modal Realism",
            aliases = listOf("Possible Worlds", "Ersatz Realism"),
            plainDefinition = "David Lewis's audacious 1986 thesis that every logically possible world exists concretely as a causally isolated universe—contrasted with Ersatz Realism, which models possible worlds as abstract mathematical blueprints.",
            whyItMatters = "Provides the semantic engine behind modal logic, necessity, and counterfactual causation across philosophy and science.",
            eraAnchor = "David Lewis · 1986"
        ),
        GlossaryEntry(
            term = "Principle of Sufficient Reason",
            aliases = listOf("PSR", "Brute Fact", "constant conjunction"),
            plainDefinition = "G. W. Leibniz's foundational rationalist axiom that every contingent truth or existent must have an adequate explanation—driving the ultimate cosmological fork between a Necessary Ground and Bertrand Russell's Brute Fact.",
            whyItMatters = "Frames humanity's deepest question: 'Why is there something rather than nothing?'",
            eraAnchor = "G. W. Leibniz · 1714"
        ),
        GlossaryEntry(
            term = "Substance Dualism",
            aliases = listOf("res cogitans", "res extensa", "Property Dualism"),
            plainDefinition = "René Descartes' view that reality consists of two wholly distinct kinds of substance—unextended thinking mind (res cogitans) and spatially extended physical matter (res extensa)—later softened into Property Dualism.",
            whyItMatters = "Launched the modern Mind-Body Problem and provoked centuries of physicalist, functionalist, and monist responses.",
            eraAnchor = "René Descartes · 1641"
        ),
        GlossaryEntry(
            term = "Interaction Problem",
            aliases = listOf("Causal Closure", "Epiphenomenalism"),
            plainDefinition = "Princess Elisabeth of Bohemia's decisive 1643 objection to Descartes: if physical motion requires spatial contact and momentum transfer, how can an immaterial, unextended mind causally move physical matter?",
            whyItMatters = "Reinforced by the conservation of energy, it remains the single strongest objection against Cartesian Substance Dualism.",
            eraAnchor = "Princess Elisabeth · 1643"
        ),
        GlossaryEntry(
            term = "Floating Man",
            aliases = listOf("Avicenna's Floating Man"),
            plainDefinition = "Ibn Sīnā's (Avicenna's) c. 1020 CE thought experiment of a newly created adult suspended in empty air with zero sensory input who still directly affirms his own conscious self-existence without affirming any bodily organ.",
            whyItMatters = "Anticipated Descartes' Cogito by six centuries and pioneered introspective arguments for mind-body distinctness.",
            eraAnchor = "Ibn Sīnā (Avicenna) · c. 1020 CE"
        ),
        GlossaryEntry(
            term = "Multiple Realizability",
            aliases = listOf("multiply realizable"),
            plainDefinition = "Hilary Putnam's 1967 insight that the exact same mental state (like pain or belief) can be implemented across radically different physical substrates—human neurons, octopus nervous systems, or engineered circuits.",
            whyItMatters = "Overturned strict brain-type identity theory and laid the foundation for computational cognitive science.",
            eraAnchor = "Hilary Putnam · 1967"
        ),
        GlossaryEntry(
            term = "Functionalism",
            aliases = listOf("Mind-Brain Identity Theory", "Ghost in the Machine"),
            plainDefinition = "The leading philosophy-of-mind paradigm defining mental states not by their physical ingredients, but by their causal-functional role linking sensory inputs, internal states, and behavioral outputs.",
            whyItMatters = "Models mind as substrate-neutral architecture while provoking Ned Block's Absent Qualia and Searle's Chinese Room critiques.",
            eraAnchor = "Putnam & Cognitive Science"
        ),
        GlossaryEntry(
            term = "Chinese Room",
            aliases = listOf("Strong AI", "Systems Reply"),
            plainDefinition = "John Searle's 1980 thought experiment of an English speaker locked in a room following a rulebook to pass fluent Chinese notes without understanding Chinese—arguing syntax (symbol rules) never suffices for semantics (meaning).",
            whyItMatters = "Remains the central philosophical stress test for whether Large Language Models truly understand language.",
            eraAnchor = "John Searle · 1980"
        ),
        GlossaryEntry(
            term = "Qualia",
            aliases = listOf("Mary's Room", "what it is like"),
            plainDefinition = "The intrinsic, first-person subjective qualities of conscious experience—the raw felt sting of pain, smell of coffee, or redness of a tomato—spotlighted by Thomas Nagel's bat and Frank Jackson's Mary's Room.",
            whyItMatters = "Defines the exact subjective dimension that third-person physical diagrams struggle to capture.",
            eraAnchor = "Nagel (1974) & Jackson (1982)"
        ),
        GlossaryEntry(
            term = "Hard Problem of Consciousness",
            aliases = listOf("Hard Problem", "Illusionism", "Cartesian Theater"),
            plainDefinition = "David Chalmers' 1995 name for the mystery of WHY physical brain processing feels like anything from the inside at all—contrasted with functional 'Easy Problems' and challenged by Daniel Dennett's Illusionism.",
            whyItMatters = "Organizes modern consciousness science, neuroethics, and debates over animal and machine sentience.",
            eraAnchor = "David Chalmers · 1995"
        ),
        GlossaryEntry(
            term = "Philosophical Zombie",
            aliases = listOf("p-zombies", "p-zombie"),
            plainDefinition = "A hypothetical creature physically and behaviorally identical to a human being molecule-for-molecule, yet completely dark inside with zero conscious subjective experience.",
            whyItMatters = "Used by Chalmers to test whether physical facts alone logically entail conscious experience.",
            eraAnchor = "David Chalmers · 1996"
        ),
        GlossaryEntry(
            term = "Panpsychism",
            aliases = listOf("Russellian Panpsychism", "Combination Problem", "Integrated Information Theory"),
            plainDefinition = "The Russellian Monist proposal that elementary physical constituents carry ultra-rudimentary intrinsic experiential qualities—avoiding emergence from zero while confronting William James's Combination Problem.",
            whyItMatters = "Re-emerged as a serious analytic alternative alongside Global Workspace Theory and Integrated Information Theory.",
            eraAnchor = "Russell (1927) to Contemporary Mind"
        ),
        GlossaryEntry(
            term = "Extended Mind Thesis",
            aliases = listOf("Extended Mind", "Parity Principle"),
            plainDefinition = "Andy Clark and David Chalmers's 1998 thesis (illustrated by Inga and Otto's notebook) holding that whenever external tools reliably play the exact same functional cognitive role as biological memory, they form part of the mind.",
            whyItMatters = "Reshapes cognitive science, disability ethics, and digital privacy law around smartphones and AI copilots.",
            eraAnchor = "Clark & Chalmers · 1998"
        ),
        GlossaryEntry(
            term = "Causal Determinism",
            aliases = listOf("Laplace's Demon", "fatalism"),
            plainDefinition = "The thesis that every event—including human choices—is necessitated by prior physical states combined with the laws of nature, distinct from fatalism's claim that outcomes happen regardless of our choices.",
            whyItMatters = "Sets the foundational premise of the modern free-will debate from Spinoza and Laplace to contemporary physics.",
            eraAnchor = "Spinoza (1677) & Laplace (1814)"
        ),
        GlossaryEntry(
            term = "Consequence Argument",
            aliases = listOf("Rule Beta"),
            plainDefinition = "Peter van Inwagen's formal modal argument that if determinism is true, our acts are consequences of the distant past and the laws of nature; since neither is up to us, our actions cannot be up to us either.",
            whyItMatters = "Supplies the sharpest modern proof of incompatibilism between determinism and the ability to do otherwise.",
            eraAnchor = "Peter van Inwagen · 1983"
        ),
        GlossaryEntry(
            term = "Hard Incompatibilism",
            aliases = listOf("Basic Argument", "causa sui", "Quarantine Model"),
            plainDefinition = "The position championed by Galen Strawson and Derk Pereboom holding that basic desert moral responsibility is impossible under both determinism and quantum randomness, motivating forward-looking rehabilitation over retributive blame.",
            whyItMatters = "Challenges retributive criminal justice with a humane public-health quarantine model of accountability.",
            eraAnchor = "Strawson (1994) & Pereboom (2001)"
        ),
        GlossaryEntry(
            term = "Compatibilism",
            aliases = listOf("classical compatibilism", "reasons-responsiveness"),
            plainDefinition = "The view—stretching from Stoic Chrysippus, Hobbes, and Hume to Harry Frankfurt and Fischer & Ravizza—that free will and moral responsibility are fully compatible with causal determinism when actions flow from uncoerced, reasons-responsive agency.",
            whyItMatters = "Remains the majority view among contemporary analytic philosophers and underpins legal standards of mens rea.",
            eraAnchor = "Stoics & Hume to Contemporary Philosophy"
        ),
        GlossaryEntry(
            term = "Second-Order Volition",
            aliases = listOf("second-order volitions", "first-order desires", "hierarchical mesh"),
            plainDefinition = "Harry Frankfurt's concept of wanting a particular first-order desire to be the effective will that moves one to act—distinguishing reflective persons from unreflective 'wantons.'",
            whyItMatters = "Explains why a willing and an unwilling addict can perform the same act yet differ radically in internal freedom.",
            eraAnchor = "Harry Frankfurt · 1971"
        ),
        GlossaryEntry(
            term = "Frankfurt Cases",
            aliases = listOf("Frankfurt-style counterexamples", "Principle of Alternative Possibilities"),
            plainDefinition = "Thought experiments featuring a dormant neuroscientific counterfactual intervener (Black) who would force Jones to act only if Jones wavered—showing Jones remains morally responsible when choosing on his own despite having no alternative.",
            whyItMatters = "Refuted the long-standing assumption that moral responsibility requires the ability to do otherwise.",
            eraAnchor = "Harry Frankfurt · 1969"
        ),
        GlossaryEntry(
            term = "Libertarianism (Free Will)",
            aliases = listOf("Self-Forming Actions", "Luck Objection", "agent-causal"),
            plainDefinition = "The incompatibilist doctrine that humans possess genuine indeterministic free will—defended through Robert Kane's quantum-amplified Self-Forming Actions or agent-causal powers—while answering the Luck Objection.",
            whyItMatters = "Articulates the strongest philosophical defense of ultimate origination in human decision-making.",
            eraAnchor = "Reid (1788) to Robert Kane (1996)"
        ),
        GlossaryEntry(
            term = "Readiness Potential",
            aliases = listOf("Libet experiment", "free won't"),
            plainDefinition = "The slow negative EEG voltage buildup recorded roughly 550 milliseconds before spontaneous wrist flexes in Benjamin Libet's 1983 experiments—later reinterpreted by Aaron Schurger as stochastic neural noise crossing a threshold.",
            whyItMatters = "Cautions against simplistic claims that neuroscience has disproved conscious human deliberation.",
            eraAnchor = "Libet (1983) & Schurger (2012)"
        ),
        GlossaryEntry(
            term = "Reactive Attitudes",
            aliases = listOf("participant reactive attitudes", "objective attitude"),
            plainDefinition = "P. F. Strawson's term for interpersonal emotions like gratitude, resentment, indignation, and forgiveness that constitute human moral community—contrasted with the clinical, detached 'objective attitude.'",
            whyItMatters = "Reframed responsibility from an abstract metaphysical property into an indispensable structure of social life.",
            eraAnchor = "P. F. Strawson · 1962"
        ),
        GlossaryEntry(
            term = "Intentionality",
            aliases = listOf("epoché", "phenomenological bracketing"),
            plainDefinition = "Edmund Husserl's principle (revived from Franz Brentano) that consciousness is never an empty box but is always directed 'about' an object—studied systematically by suspending naive assumptions via the phenomenological epoché.",
            whyItMatters = "Laid the methodological bedrock for twentieth-century phenomenology, cognitive science, and philosophy of mind.",
            eraAnchor = "Franz Brentano & Edmund Husserl · 1900"
        ),
        GlossaryEntry(
            term = "Dasein",
            aliases = listOf("Being-in-the-World", "Being-toward-death"),
            plainDefinition = "Martin Heidegger's term ('being-there') for the human mode of existence—an entity whose own Being is constantly at issue for itself, already immersed in practical Being-in-the-World and oriented by finite Being-toward-death.",
            whyItMatters = "Dissolved Descartes's isolated subject-object split by grounding philosophy in lived temporal engagement.",
            eraAnchor = "Martin Heidegger · 1927"
        ),
        GlossaryEntry(
            term = "Ready-to-Hand",
            aliases = listOf("Zuhanden", "present-at-hand", "Vorhanden"),
            plainDefinition = "Heidegger's distinction between encountering tools transparently in skillful use (ready-to-hand / Zuhanden, like a swinging hammer) versus staring at broken objects as detached physical masses (present-at-hand / Vorhanden).",
            whyItMatters = "Transformed human-computer interaction, design theory, and embodied robotics.",
            eraAnchor = "Martin Heidegger · Being and Time (1927)"
        ),
        GlossaryEntry(
            term = "Thrownness",
            aliases = listOf("Geworfenheit", "das Man"),
            plainDefinition = "Heidegger's name (Geworfenheit) for finding ourselves already delivered into a body, language, history, and social norms ('the They' / das Man) we never chose—yet still responsible for projecting future possibilities.",
            whyItMatters = "Captures the universal human tension between inherited social conditioning and authentic self-authorship.",
            eraAnchor = "Martin Heidegger · 1927"
        ),
        GlossaryEntry(
            term = "Leap of Faith",
            aliases = listOf("dizziness of freedom", "spheres of existence"),
            plainDefinition = "Søren Kierkegaard's inward existential commitment—moving beyond aesthetic pleasure and universal ethical duty into passionate, subjectively appropriated truth despite the absence of objective deductive certainty.",
            whyItMatters = "Launched modern existentialism by insisting that personal commitment cannot be outsourced to abstract systems.",
            eraAnchor = "Søren Kierkegaard · 1843–1846"
        ),
        GlossaryEntry(
            term = "Amor Fati",
            aliases = listOf("love of fate"),
            plainDefinition = "Friedrich Nietzsche's formula for existential greatness: not merely enduring necessity or wishing the past were different, but wholeheartedly affirming every joy and hardship that forged one's life.",
            whyItMatters = "Offers a life-affirming counter-ideal to both passive nihilism and escapist otherworldly consolation.",
            eraAnchor = "Friedrich Nietzsche · 1882–1888"
        ),
        GlossaryEntry(
            term = "Eternal Recurrence",
            aliases = listOf("Death of God", "Last Man"),
            plainDefinition = "Nietzsche's existential stress-test from The Gay Science (§341): asking whether you would collapse in despair or rejoice if a demon declared you must relive your exact life—every pain and triumph—innumerable times.",
            whyItMatters = "Replaces external metaphysical absolutes after the 'Death of God' with an uncompromising test of lived value.",
            eraAnchor = "Friedrich Nietzsche · 1882"
        ),
        GlossaryEntry(
            term = "Existence Precedes Essence",
            aliases = listOf("condemned to be free"),
            plainDefinition = "Jean-Paul Sartre's defining existentialist formula: unlike a paper-knife designed from a blueprint, human beings exist first with no fixed innate essence and define who they become solely through their choices.",
            whyItMatters = "Strips away deterministic excuses while placing full authorship of identity squarely on lived action.",
            eraAnchor = "Jean-Paul Sartre · 1945"
        ),
        GlossaryEntry(
            term = "Bad Faith (Mauvaise Foi)",
            aliases = listOf("Bad Faith", "mauvaise foi"),
            plainDefinition = "Sartre's diagnosis of self-deception in which a conscious agent denies their own freedom by pretending to be merely a fixed social role or passive object—exemplified by the overly mechanical café waiter.",
            whyItMatters = "Provides a razor-sharp lens for diagnosing bureaucratic conformity and evasion of personal agency.",
            eraAnchor = "Jean-Paul Sartre · Being and Nothingness (1943)"
        ),
        GlossaryEntry(
            term = "Situated Freedom",
            aliases = listOf("Ethics of Ambiguity"),
            plainDefinition = "Simone de Beauvoir's crucial corrective to Sartre: while humans possess ontological freedom, real-world political, economic, and gender oppression concretely restricts practical agency, making liberation an interdependent ethical project.",
            whyItMatters = "Bridges existential philosophy with feminist theory, civil rights, and structural justice.",
            eraAnchor = "Simone de Beauvoir · 1947–1949"
        ),
        GlossaryEntry(
            term = "The Absurd",
            aliases = listOf("Myth of Sisyphus", "lucid revolt"),
            plainDefinition = "Albert Camus's term not for the universe alone, but for the collision between humanity's relentless hunger for ultimate meaning and the silent, indifferent cosmos—answered neither by despair nor evasion, but by lucid revolt.",
            whyItMatters = "Redefines human dignity as defiant solidarity and vivid presence even without cosmic guarantees.",
            eraAnchor = "Albert Camus · 1942"
        ),
        GlossaryEntry(
            term = "The View from Nowhere",
            aliases = listOf("Fitting Fulfillment", "stereoscopic vision"),
            plainDefinition = "Thomas Nagel's phrase for the irreconcilable yet fruitful tension between our detached, objective scientific view of the universe and our irreducibly first-person subjective perspective—paired with Susan Wolf's Fitting Fulfillment view of meaning.",
            whyItMatters = "Synthesizes ontology, consciousness, agency, and existential purpose into a mature stereoscopic philosophy of life.",
            eraAnchor = "Nagel (1986) & Wolf (2010)"
        ),
        GlossaryEntry(
            term = "Darśana",
            aliases = listOf("darśanas"),
            plainDefinition = "Sanskrit term ('vision' or 'philosophical viewpoint') denoting a systematic classical Indian school of philosophy integrating ontology, epistemology (pramāṇa), logic, and a path to human flourishing.",
            whyItMatters = "Highlights that Indian philosophy treats rigorous rational inquiry as a transformative way of seeing reality.",
            eraAnchor = "Classical Indian Philosophy"
        ),
        GlossaryEntry(
            term = "Āstika vs. Nāstika",
            aliases = listOf("Āstika", "Nāstika", "Śramaṇa"),
            plainDefinition = "Classical India's primary philosophical division: Āstika ('affirming') orthodox schools accept the epistemic authority of the Vedas (Sāṃkhya, Yoga, Nyāya, Vaiśeṣika, Mīmāṃsā, Vedānta), whereas Nāstika heterodox Śramaṇa schools (Buddhism, Jainism, Cārvāka, Ājīvika) reject Vedic authority.",
            whyItMatters = "Clarifies that 'orthodox' in India depended on Vedic authority rather than belief in a creator god—non-theistic Sāṃkhya is Āstika.",
            eraAnchor = "c. 600 BCE – 1400 CE"
        ),
        GlossaryEntry(
            term = "Brahman",
            aliases = listOf("Nirguṇa Brahman", "Saguṇa Brahman", "Tat Tvam Asi"),
            plainDefinition = "In the Upaniṣads and Vedānta, the ultimate, infinite ground of reality underlying the entire cosmos—debated as qualityless non-dual awareness (Nirguṇa Brahman in Advaita) versus personal supreme reality (Saguṇa Brahman in Viśiṣṭādvaita and Dvaita).",
            whyItMatters = "Forms the centerpiece of two millennia of Upaniṣadic metaphysics and comparative philosophy of consciousness.",
            eraAnchor = "Principal Upaniṣads · c. 700 BCE"
        ),
        GlossaryEntry(
            term = "Ātman",
            aliases = listOf("Atman"),
            plainDefinition = "The innermost conscious witness or true self in Upaniṣadic and orthodox Indian philosophy—identified with Brahman in Advaita Vedānta and explicitly rejected by Buddhist Anattā (no-self).",
            whyItMatters = "Anchors the great South Asian debate over whether conscious awareness has a permanent underlying subject.",
            eraAnchor = "Upaniṣads & Vedānta"
        ),
        GlossaryEntry(
            term = "Advaita Vedānta",
            aliases = listOf("Advaita", "Māyā", "adhyāsa"),
            plainDefinition = "Ādi Śaṅkara's radical non-dualist ('not-two') school of Vedānta holding that ultimate reality is undivided Nirguṇa Brahman, while everyday multiplicity is Māyā—provisionally real appearance projected by superimposition (adhyāsa), like mistaking a rope for a snake.",
            whyItMatters = "Stands as one of history's most subtle non-dualist systems while still defending empirical realism in daily life.",
            eraAnchor = "Ādi Śaṅkara · c. 788 – 820 CE"
        ),
        GlossaryEntry(
            term = "Viśiṣṭādvaita",
            aliases = listOf("Qualified Non-Dualism", "Dvaita"),
            plainDefinition = "Rāmānuja's 'qualified non-dualism' holding that individual conscious souls and physical matter are genuinely real, forming the living body (śarīra) of a personal Brahman—later pushed further into eternal fivefold distinction by Madhva's Dvaita.",
            whyItMatters = "Anticipated modern intentionality theories of consciousness while preserving realism and devotional ethics within Vedānta.",
            eraAnchor = "Rāmānuja (c. 1100) & Madhva (13th c.)"
        ),
        GlossaryEntry(
            term = "Puruṣa & Prakṛti",
            aliases = listOf("Puruṣa", "Prakṛti", "Sāṃkhya"),
            plainDefinition = "Sāṃkhya philosophy's foundational dualism dividing pure, inactive witnessing consciousness (Puruṣa) from dynamic, self-evolving material nature (Prakṛti)—crucially placing intellect, ego, and sensory mind on the material side.",
            whyItMatters = "Offers a non-Cartesian philosophy of mind that distinguishes cognitive machinery from pure witness awareness.",
            eraAnchor = "Kapila & Īśvarakṛṣṇa · c. 350 CE"
        ),
        GlossaryEntry(
            term = "Guṇas",
            aliases = listOf("Sattva", "Rajas", "Tamas"),
            plainDefinition = "In Sāṃkhya and Yoga, the three fundamental energetic strands weaving all of material Prakṛti: Sattva (clarity and balance), Rajas (restless activity and passion), and Tamas (inertia and heaviness).",
            whyItMatters = "Provides classical India's unified framework linking physical nature, emotional temperament, and contemplative psychology.",
            eraAnchor = "Sāṃkhyakārikā & Yoga Sūtras"
        ),
        GlossaryEntry(
            term = "Pratītyasamutpāda",
            aliases = listOf("Dependent Origination", "Kṣaṇikavāda"),
            plainDefinition = "The core Buddhist causal law ('when this exists, that arises; when this ceases, that ceases') holding that every phenomenon emerges solely through interdependent conditions—extended by Abhidharma into universal momentariness (Kṣaṇikavāda).",
            whyItMatters = "Replaces static substance metaphysics with a dynamic, relational web of mutually conditioning processes.",
            eraAnchor = "Early Buddhism · c. 500 BCE"
        ),
        GlossaryEntry(
            term = "Śūnyatā",
            aliases = listOf("Madhyamaka"),
            plainDefinition = "Nāgārjuna's central Madhyamaka concept: not pessimistic nothingness, but every phenomenon's emptiness of independent, self-sufficient essence (svabhāva)—strictly equivalent to Dependent Origination and the Middle Way.",
            whyItMatters = "Reshaped East Asian Buddhism and resonates today with relational physics and anti-essentialist philosophy of language.",
            eraAnchor = "Nāgārjuna · c. 200 CE"
        ),
        GlossaryEntry(
            term = "Svabhāva",
            aliases = listOf("intrinsic essence"),
            plainDefinition = "Literally 'own-being'—a fixed, permanent, self-caused intrinsic essence independent of external conditions; Nāgārjuna proved that if things possessed svabhāva, change and causation would be impossible.",
            whyItMatters = "Pinpoints the exact metaphysical target of Buddhist Madhyamaka critique.",
            eraAnchor = "Abhidharma & Madhyamaka · c. 200 CE"
        ),
        GlossaryEntry(
            term = "Catuṣkoṭi",
            aliases = listOf("tetralemma"),
            plainDefinition = "Classical Indian four-cornered logical structure testing four exhaustive possibilities—(1) is, (2) is not, (3) both is and is not, (4) neither is nor is not—wielded by Nāgārjuna to dissolve dogmatic metaphysical extremes.",
            whyItMatters = "Widely studied in contemporary non-classical and paraconsistent logic alongside Graham Priest's formal analyses.",
            eraAnchor = "Early Buddhism & Nāgārjuna · c. 200 CE"
        ),
        GlossaryEntry(
            term = "Cārvāka (Lokāyata)",
            aliases = listOf("Cārvāka", "Lokāyata", "Niyati"),
            plainDefinition = "Classical India's radical materialist and empiricist school trusting only direct sensory perception (pratyakṣa), denying souls, karma, and rebirth, and comparing emergent consciousness to alcohol fermenting from four physical elements.",
            whyItMatters = "Refutes the myth of a monolithically spiritual ancient India and anticipates Humean induction skepticism and physicalism.",
            eraAnchor = "c. 600 BCE – 1380 CE"
        ),
        GlossaryEntry(
            term = "Junzi",
            aliases = listOf("Zhengming", "Rectification of Names"),
            plainDefinition = "Confucius's transformed ideal of the 'exemplary person'—redefining nobility from aristocratic birth to lifelong moral cultivation in benevolence (ren), ritual grace (li), and truthful alignment of roles (Zhengming).",
            whyItMatters = "Established meritocratic character ethics at the center of East Asian political and educational culture.",
            eraAnchor = "Confucius · Analects (c. 500 BCE)"
        ),
        GlossaryEntry(
            term = "Li & Qi (Neo-Confucian)",
            aliases = listOf("Li and Qi", "Zhixing Heyi", "Liangzhi"),
            plainDefinition = "Song-dynasty thinker Zhu Xi's dual cosmological framework uniting coherent ordering principle (Li) with dynamic psychophysical vital energy (Qi)—later challenged by Ming philosopher Wang Yangming's Unity of Knowledge and Action (Zhixing Heyi).",
            whyItMatters = "Anchored Chinese, Korean, and Japanese ethics, cosmology, and civil-service scholarship for over six centuries.",
            eraAnchor = "Zhu Xi (12th c.) & Wang Yangming (16th c.)"
        ),
        GlossaryEntry(
            term = "Wu Wei",
            aliases = listOf("non-coercive action"),
            plainDefinition = "Daoism's signature principle of 'effortless, non-coercive action'—not passive laziness, but zero-friction attunement to reality's natural grain, illustrated by water carving stone and Zhuangzi's Cook Ding.",
            whyItMatters = "Offers a timeless counterweight to coercive micromanagement in statecraft, craft mastery, and cognitive flow.",
            eraAnchor = "Daodejing & Zhuangzi · c. 400 – 300 BCE"
        ),
        GlossaryEntry(
            term = "Ziran",
            aliases = listOf("self-so-ness", "Xuanxue"),
            plainDefinition = "Daoist 'spontaneous naturalness' or 'self-so-ness'—the flourishing of persons and ecosystems unfolding organically from their own inner rhythm without artificial forcing, later systematized in Wang Bi's Xuanxue metaphysics.",
            whyItMatters = "Forms Daoism's normative benchmark for both personal authenticity and unforced ecological harmony.",
            eraAnchor = "Laozi to Wang Bi · c. 400 BCE – 249 CE"
        ),
        GlossaryEntry(
            term = "Fa / Shu / Shi (Legalism)",
            aliases = listOf("Legalism", "Fajia"),
            plainDefinition = "Han Feizi's realist triad of impersonal statecraft: publicly codified uniform law (Fa), bureaucratic performance audits (Shu), and structural positional power residing in the office (Shi).",
            whyItMatters = "Forged China's first unified empire under Qin and shaped the enduring administrative backbone of East Asian governance.",
            eraAnchor = "Shang Yang & Han Feizi · c. 350 – 233 BCE"
        ),
        GlossaryEntry(
            term = "Kōan",
            aliases = listOf("kōans", "Platform Sutra"),
            plainDefinition = "A concise, paradoxical Chan/Zen encounter dialogue—rooted in Tang–Song masters after Huineng's Platform Sutra—designed as dialectical shock therapy to shatter clinging to rigid conceptual dualisms.",
            whyItMatters = "Demonstrates how Zen trains direct wakeful insight rather than accumulating purely abstract textbook labels.",
            eraAnchor = "Tang & Song Chan · c. 700 – 1228 CE"
        ),
        GlossaryEntry(
            term = "Uji (Being-Time)",
            aliases = listOf("Being-Time", "Uji", "Shōbōgenzō"),
            plainDefinition = "Japanese Sōtō Zen master Eihei Dōgen's revolutionary concept in Shōbōgenzō (1240) rejecting time as an empty container flowing past static things—declaring that every phenomenon IS time itself unfolding.",
            whyItMatters = "Anticipated twentieth-century phenomenology of lived temporality nearly seven centuries before Heidegger.",
            eraAnchor = "Eihei Dōgen · 1240 CE"
        ),
        GlossaryEntry(
            term = "Basho (Absolute Nothingness)",
            aliases = listOf("Basho", "Logic of Place", "Absolute Nothingness"),
            plainDefinition = "Kyoto School founder Nishida Kitarō's 'Logic of Place'—identifying the unobjectifiable experiential clearing (Absolute Nothingness / zettai mu) within which the split between knowing subject and known object appears.",
            whyItMatters = "Built the twentieth century's premier philosophical bridge between East Asian Zen and Western phenomenology.",
            eraAnchor = "Nishida Kitarō · 1911 – 1926"
        ),
        GlossaryEntry(
            term = "Falsafa",
            aliases = listOf("Bayt al-Ḥikma", "House of Wisdom"),
            plainDefinition = "Classical Islamicate rational philosophy—catalyzed by the Abbasid Translation Movement around Baghdad's Bayt al-Ḥikma—that creatively synthesized Aristotelian, Neoplatonic, Persian, and Indian inquiry in Arabic.",
            whyItMatters = "Transformed philosophy into an international Arabic-language enterprise whose concepts directly reshaped medieval Latin and Jewish thought.",
            eraAnchor = "Abbasid Baghdad · c. 800 – 1200 CE"
        ),
        GlossaryEntry(
            term = "Kalām",
            aliases = listOf("Kalām Cosmological Argument", "al-Madīna al-Fāḍila"),
            plainDefinition = "Islamic dialectical theology—developed by Muʿtazilite and Ashʿarite thinkers—using rigorous rational argumentation over atomism, divine justice, and temporal origination (including al-Kindī's finitude proofs of the cosmos).",
            whyItMatters = "Forged a dynamic intellectual rivalry and cross-pollination with falsafa over causation, divine attributes, and political order.",
            eraAnchor = "Classical Islamicate World · c. 750 – 1150 CE"
        ),
        GlossaryEntry(
            term = "Essence vs. Existence",
            aliases = listOf("Māhiyyah", "Wujūd"),
            plainDefinition = "Ibn Sīnā's foundational modal distinction separating what a thing is (its essence or māhiyyah, e.g., a phoenix) from whether it actually exists (its existence or wujūd), showing that contingent beings need an external cause to exist.",
            whyItMatters = "Became a cornerstone of both Islamic metaphysics and Latin Scholasticism via Thomas Aquinas.",
            eraAnchor = "Ibn Sīnā (Avicenna) · c. 1020 CE"
        ),
        GlossaryEntry(
            term = "Wājib al-Wujūd",
            aliases = listOf("Necessary Existent", "Burhān al-Ṣiddīqīn"),
            plainDefinition = "Ibn Sīnā's 'Necessary Existent'—the unique reality whose essence IS its existence, proved in his Burhān al-Ṣiddīqīn ('Proof of the Truthful') purely from the modal structure of contingency rather than physical motion.",
            whyItMatters = "Recast natural theology around necessity and contingency, influencing Maimonides, Aquinas, Duns Scotus, and Spinoza.",
            eraAnchor = "Ibn Sīnā · Al-Ishārāt & Al-Shifāʾ · c. 1027 CE"
        ),
        GlossaryEntry(
            term = "Occasionalism",
            aliases = listOf("Tahāfut al-Falāsifa", "Ashʿarite Occasionalism"),
            plainDefinition = "The metaphysical doctrine championed by al-Ghazālī in Tahāfut al-Falāsifa (1095) holding that observable regularity—like fire burning cotton—is a divinely sustained habit rather than a logically necessary causal bond inside matter.",
            whyItMatters = "Anticipated David Hume's critique of necessary connection by nearly seven centuries while safeguarding miracles and divine agency.",
            eraAnchor = "Al-Ghazālī · 1095 CE"
        ),
        GlossaryEntry(
            term = "Decisive Treatise",
            aliases = listOf("Faṣl al-Maqāl", "Taʾwīl"),
            plainDefinition = "Ibn Rushd's landmark legal-philosophical treatise (Faṣl al-Maqāl, 1179) arguing that demonstrative philosophy is not merely permitted but obligatory for capable scholars, and that scripture and reason harmonize via allegorical interpretation (taʾwīl).",
            whyItMatters = "Articulated one of history's sharpest defenses of the unity of truth against anti-philosophical dogmatism.",
            eraAnchor = "Ibn Rushd (Averroes) · 1179 CE"
        ),
        GlossaryEntry(
            term = "ʿAṣabiyyah",
            aliases = listOf("Asabiyyah", "Muqaddimah"),
            plainDefinition = "Ibn Khaldūn's sociological concept in the Muqaddimah (1377) denoting the organic group solidarity that empowers cohesive peripheral groups to build dynasties—before urban luxury gradually erodes cohesion over three to four generations.",
            whyItMatters = "Inaugurated empirical philosophy of history and structural sociology centuries before modern social science.",
            eraAnchor = "Ibn Khaldūn · 1377 CE"
        ),
        GlossaryEntry(
            term = "Ishrāq (Illuminationism)",
            aliases = listOf("Ishrāq", "Knowledge by Presence"),
            plainDefinition = "Suhrawardī's philosophy of Illuminationism replacing Aristotelian substance-matter ontology with a graduated hierarchy of light and anchoring epistemology in direct, non-representational 'knowledge by presence' (al-ʿilm al-ḥuḍūrī).",
            whyItMatters = "Launched a vibrant Persian philosophical tradition bridging analytic rigor with experiential immediacy.",
            eraAnchor = "Shihāb al-Dīn al-Suhrawardī · 1186 CE"
        ),
        GlossaryEntry(
            term = "Aṣālat al-Wujūd",
            aliases = listOf("Primacy of Existence", "Tashkīk al-Wujūd"),
            plainDefinition = "Mullā Ṣadrā's ontological revolution declaring that concrete existence (wujūd) is fundamentally real and dynamically graded by intensity (tashkīk), whereas static essences (māhiyyāt) are merely mental abstractions.",
            whyItMatters = "Reversed centuries of essentialist metaphysics and opened the door to dynamic process ontology in the Safavid School of Isfahan.",
            eraAnchor = "Mullā Ṣadrā · Al-Asfār al-Arbaʿa · c. 1628 CE"
        ),
        GlossaryEntry(
            term = "Substantial Motion",
            aliases = listOf("al-ḥaraka al-jawhariyya", "Transcendent Theosophy"),
            plainDefinition = "Mullā Ṣadrā's bold break with Aristotle arguing that change penetrates not only surface accidents like color or position, but the very substance of material and psychic beings in continuous evolutionary unfolding.",
            whyItMatters = "Reframed the cosmos and human consciousness as living processes rather than static blocks, prefiguring modern process philosophy.",
            eraAnchor = "Mullā Ṣadrā · Safavid Isfahan · c. 1628 CE"
        ),
        GlossaryEntry(
            term = "Hatata",
            aliases = listOf("ḥatäta", "Zera Yacob"),
            plainDefinition = "The 1667 Geʿez philosophical treatise ('Inquiry') composed by Ethiopian thinker Zera Yacob, deploying independent rational examination to defend universal human equality, women's dignity, and religious toleration.",
            whyItMatters = "Demonstrates an independent early-modern African rationalist enlightenment contemporaneous with Descartes and Spinoza.",
            eraAnchor = "Zera Yacob · Ethiopia · 1667 CE"
        ),
        GlossaryEntry(
            term = "Sage Philosophy",
            aliases = listOf("Philosophic Sagacity", "philosophic sages"),
            plainDefinition = "Kenyan philosopher Henry Odera Oruka's field-tested research program distinguishing folk sages who transmit communal custom from critical 'philosophic sages' who rationally interrogate and revise inherited norms.",
            whyItMatters = "Refuted the colonial myth that oral African societies lacked individual critical philosophy.",
            eraAnchor = "Henry Odera Oruka · Kenya · 1970s – 1990"
        ),
        GlossaryEntry(
            term = "Conceptual Decolonization",
            aliases = listOf("Kwasi Wiredu"),
            plainDefinition = "Ghanaian philosopher Kwasi Wiredu's method of testing inherited philosophical concepts (like mind, truth, and personhood) across indigenous languages such as Akan to expose hidden European conceptual assumptions.",
            whyItMatters = "Provides a rigorous linguistic and analytic tool for freeing global philosophy from unexamined Eurocentrism.",
            eraAnchor = "Kwasi Wiredu · 1980 – 1996"
        ),
        GlossaryEntry(
            term = "Akan Personhood",
            aliases = listOf("onipa", "Moderate Communitarianism"),
            plainDefinition = "The West African philosophical model—debated by Ifeanyi Menkiti and Kwame Gyekye—holding that full moral personhood (onipa) is achieved through communal responsibility while preserving individual autonomy and rights.",
            whyItMatters = "Challenges hyper-atomistic Western individualism with a nuanced balance of community belonging and personal agency.",
            eraAnchor = "Menkiti & Gyekye · 1984 – 1997"
        ),
        GlossaryEntry(
            term = "Philosophy of Liberation",
            aliases = listOf("ego conquiro", "Transmodernity"),
            plainDefinition = "Enrique Dussel's Latin American ethical-political philosophy critiquing modernity's colonial underside ('ego conquiro' preceding 'ego cogito') and calling for pluriversal 'transmodernity' from the standpoint of excluded communities.",
            whyItMatters = "Reframed modern philosophy's geography by linking epistemology directly to colonial history and global justice.",
            eraAnchor = "Enrique Dussel · 1970s – 2013"
        ),
        GlossaryEntry(
            term = "Conscientização",
            aliases = listOf("Banking Model", "critical consciousness"),
            plainDefinition = "Brazilian philosopher Paulo Freire's Pedagogy of the Oppressed (1968) concept of dialogical critical awakening—rejecting the passive 'banking model' of education so learners co-investigate and transform social reality.",
            whyItMatters = "Reshaped global philosophy of education, literacy movements, and participatory democratic practice.",
            eraAnchor = "Paulo Freire · 1968"
        ),
        GlossaryEntry(
            term = "Teotl",
            aliases = listOf("tlamatinime", "neltiliztli"),
            plainDefinition = "In Nahua (Aztec) process metaphysics as reconstructed by James Maffie from tlamatinime ('knowers of things'), the single dynamic, self-generating sacred energy continuously weaving the cosmos rather than a static personal deity.",
            whyItMatters = "Reveals a sophisticated pre-Columbian process pantheism centered on balance and rootedness (neltiliztli).",
            eraAnchor = "Nahua Tlamatinime · c. 1400 – 1521 CE"
        ),
        GlossaryEntry(
            term = "Nepantla",
            aliases = listOf("tlalticpac"),
            plainDefinition = "A Nahua philosophical concept—revived in Chicana feminist thought by Gloria Anzaldúa—naming the dynamic, creative 'in-between' balance amid tension on slippery earth (tlalticpac), rather than rigid either/or binaries.",
            whyItMatters = "Offers a powerful relational model for navigating ethical balance, hybrid identity, and borderland epistemology.",
            eraAnchor = "Nahua Thought & Gloria Anzaldúa · 1500s / 1987"
        ),
        GlossaryEntry(
            term = "Sumak Kawsay (Buen Vivir)",
            aliases = listOf("Sumak Kawsay", "Buen Vivir", "Pachamama"),
            plainDefinition = "Andean Kichwa philosophy of 'harmonious collective living' grounded in reciprocity (ayni) among human communities and living ecological systems (Pachamama), rejecting GDP-only extractive growth and inspiring constitutional rights of nature.",
            whyItMatters = "Became a real-world constitutional benchmark (Ecuador 2008, Bolivia 2009) for post-extractive ecological ethics.",
            eraAnchor = "Andean Thought & Ecuador Constitution · 2008"
        ),
        GlossaryEntry(
            term = "Relational Ontology",
            aliases = listOf("Honorable Harvest", "grammar of animacy"),
            plainDefinition = "An Indigenous and ecological philosophical framework—articulated by thinkers like Vine Deloria Jr., Kyle Powys Whyte, and Robin Wall Kimmerer—holding that land, rivers, and nonhuman species are reciprocal kin rather than inert property.",
            whyItMatters = "Reshapes climate justice, environmental law, and sustainability ethics around mutual kinship and intergenerational duty.",
            eraAnchor = "Indigenous Philosophy · 20th – 21st Century"
        ),
        GlossaryEntry(
            term = "Fusion Philosophy",
            aliases = listOf("Rooted Cosmopolitanism", "cross-cultural philosophy"),
            plainDefinition = "Mark Siderits's and Jonardon Ganeri's constructive method of bringing concepts from multiple global traditions to bear jointly on live philosophical puzzles—paired with Kwame Anthony Appiah's rooted cosmopolitanism.",
            whyItMatters = "Moves comparative philosophy beyond museum curation into genuinely collaborative, planetary problem-solving.",
            eraAnchor = "Appiah, Siderits & Ganeri · 2006 – 2016"
        )
    )

    private data class CompiledPattern(
        val regex: Regex,
        val entry: GlossaryEntry
    )

    private val compiledPatterns: List<CompiledPattern> by lazy {
        entries
            .flatMap { entry ->
                (listOf(entry.term) + entry.aliases).map { variant -> variant to entry }
            }
            .sortedByDescending { it.first.length }
            .map { (variant, entry) ->
                CompiledPattern(
                    regex = Regex("(?iu)(?<![\\p{L}\\p{N}_])${Regex.escape(variant)}(?![\\p{L}\\p{N}_])"),
                    entry = entry
                )
            }
    }

    /**
     * Finds non-overlapping glossary matches in [text], returning at most one match per distinct
     * concept (up to [maxMatches]) so the reading experience stays calm and uncluttered.
     */
    fun findMatches(text: String, maxMatches: Int = 5): List<GlossaryTextMatch> {
        if (text.isBlank()) return emptyList()
        val found = mutableListOf<GlossaryTextMatch>()
        val usedEntries = mutableSetOf<String>()
        val occupiedRanges = mutableListOf<IntRange>()

        for (pattern in compiledPatterns) {
            if (found.size >= maxMatches) break
            if (pattern.entry.term in usedEntries) continue
            val match = pattern.regex.find(text) ?: continue
            val range = match.range
            val overlaps = occupiedRanges.any { existing ->
                range.first <= existing.last && existing.first <= range.last
            }
            if (!overlaps) {
                usedEntries.add(pattern.entry.term)
                occupiedRanges.add(range)
                found.add(
                    GlossaryTextMatch(
                        start = range.first,
                        end = range.last + 1,
                        matchedText = match.value,
                        entry = pattern.entry
                    )
                )
            }
        }
        return found.sortedBy { it.start }
    }
}

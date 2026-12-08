package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistorianSource
import com.example.model.HistoricalEra
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.TimelineMilestone

internal object CurriculumEra5AndTimeline {

    val era5 = HistoricalEra(
        id = "era_5",
        romanNumeral = "V",
        orderIndex = 5,
        title = "Industrial to Interconnected Earth",
        subtitle = "Steam engines, human rights, decolonization, and orbital horizons",
        dateRange = "1800 – Present",
        bannerResId = null, // Rendered with bespoke archival celestial-meridian Canvas engraving
        artifactName = "Golden Voyager Record Disc",
        artifactOrigin = "Earth · Launched 1977",
        artifactDescription = "Gold-plated copper phonograph carrying greetings in 55 human languages, Bach, Javanese gamelan, and Peruvian panpipes beyond our solar system.",
        lessons = listOf(
            HistoryLesson(
                id = "era5_industrial",
                eraId = "era_5",
                orderInEra = 1,
                title = "Steam, Steel & the Clock",
                subtitle = "How fossil energy reshaped cities, labor, and planetary time",
                region = "Global / Britain to Japan",
                dateLabel = "1769 – 1900",
                readMinutes = 3,
                xpReward = 140,
                hookQuestion = "How did railway timetables invent standardized time zones across the entire planet?",
                overviewSummary = "Harnessing coal and steam power unlocked energy beyond muscle, wind, and water for the first time in human history—accelerating manufacturing, railroads, public health reform, and modern climate change.",
                storyCards = listOf(
                    StoryCard(
                        id = "era5_ind_c1",
                        chapterLabel = "I · Energy Breakthrough",
                        heading = "James Watt's Condenser & Factory Towns",
                        dateStamp = "1769 – 1830",
                        narrative = "James Watt's separate-condenser steam engine dramatically increased fuel efficiency, allowing factories to move away from riverbanks into sprawling urban hubs like Manchester, Osaka, and Pittsburgh. Mechanized spinning and weaving slashed textile costs while transforming artisan home workshops into timed factory shifts.",
                        globalContextNote = "Industrialization also spurred rapid urbanization, prompting workers to organize unions for 8-hour workdays, child labor bans, and clean municipal water."
                    ),
                    StoryCard(
                        id = "era5_ind_c2",
                        chapterLabel = "II · Shrinking Space",
                        heading = "Railroads, Telegraphs & Standard Time",
                        dateStamp = "1844 – 1884",
                        narrative = "Before railways, every town set its clock by its own local solar noon. High-speed trains on single tracks made conflicting local clocks dangerous, prompting railway networks—and the 1884 International Meridian Conference—to divide Earth into 24 coordinated time zones while undersea telegraph cables carried news across oceans in minutes.",
                        primarySourceQuote = "Time and space are no longer what they were: messages cross the Atlantic faster than a letter once crossed a single county.",
                        primarySourceAuthor = "19th-century press reflection following the 1866 transatlantic telegraph cable",
                        globalContextNote = "During Japan's Meiji Restoration (1868), engineers combined rapid railway, shipyard, and universal school building to industrialize within a single generation."
                    ),
                    StoryCard(
                        id = "era5_ind_c3",
                        chapterLabel = "III · Germ Theory & Longevity",
                        heading = "Clean Water, Vaccines & the Anthropocene",
                        dateStamp = "1854 – 1900",
                        narrative = "In 1854, physician John Snow mapped London's Broad Street cholera outbreak to a contaminated water pump, launching modern epidemiology. Alongside Louis Pasteur's germ theory, sanitation doubled global life expectancy over the next century—even as rising coal and oil combustion began altering Earth's atmospheric carbon balance.",
                        globalContextNote = "Atmospheric scientist Eunice Newton Foote demonstrated in 1856 that carbon dioxide traps solar heat—the earliest experimental note of the greenhouse effect."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ConceptMatch(
                        id = "era5_ind_q1",
                        prompt = "Connect each 19th-century innovation with its global impact:",
                        pairs = listOf(
                            ConceptPair("id1", "Railroad schedules (1884)", "Created standardized global time zones"),
                            ConceptPair("id2", "John Snow's cholera map (1854)", "Launched modern public-health epidemiology"),
                            ConceptPair("id3", "Eunice Foote (1856)", "First demonstrated CO2 heat trapping")
                        ),
                        historianExplanation = "The 19th century fused mechanical speed, public health breakthroughs, and early climate science."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era5_ind_q2",
                        prompt = "What practical problem forced nations to adopt standardized global time zones in the late 1800s?",
                        excerpt = null,
                        options = listOf(
                            "Coordinating fast railway timetables safely across towns that previously kept separate solar noon times",
                            "Replacing mechanical clocks with sundials",
                            "Limiting telegraph cables to daytime hours"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Local solar times differed by minutes between neighboring towns, making coordinated rail safety impossible without standardized time zones."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era5_ind_q3",
                        prompt = "Order these industrial-age milestones chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("in_1", "John Snow traces London cholera to polluted water", "1854"),
                            ChronologyEventItem("in_2", "First permanent transatlantic telegraph cable connects continents", "1866"),
                            ChronologyEventItem("in_3", "International Meridian Conference establishes global time zones", "1884")
                        ),
                        historianExplanation = "Public health, instant electrical communication, and synchronized global time transformed everyday human life within thirty years."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Birth of the Modern World, 1780–1914",
                        authorOrInstitution = "C. A. Bayly (University of Cambridge)",
                        note = "Global history linking European, Asian, and African industrial transformations."
                    ),
                    HistorianSource(
                        title = "Circumstances Affecting the Heat of the Sun's Rays (1856)",
                        authorOrInstitution = "Eunice Newton Foote · AAAS Archive",
                        note = "Primary scientific paper documenting carbon dioxide's warming effect."
                    )
                )
            ),
            HistoryLesson(
                id = "era5_rights",
                eraId = "era_5",
                orderInEra = 2,
                title = "Abolition & Global Suffrage",
                subtitle = "Grassroots movements expanding who holds a voice",
                region = "Global",
                dateLabel = "1787 – 1965",
                readMinutes = 3,
                xpReward = 140,
                hookQuestion = "Which country became the first self-governing nation in the world to grant women the right to vote in 1893?",
                overviewSummary = "Across the 19th and 20th centuries, formerly enslaved authors, tireless petitioners, and international women's networks dismantled legal slavery and won universal suffrage across continents.",
                storyCards = listOf(
                    StoryCard(
                        id = "era5_rig_c1",
                        chapterLabel = "I · Voices Against Slavery",
                        heading = "Testimony, Petitions & Emancipation",
                        dateStamp = "1789 – 1888",
                        narrative = "Abolition was driven powerfully by Black writers and organizers—including Olaudah Equiano, Frederick Douglass, Sojourner Truth, and Harriet Tubman—alongside mass consumer boycotts of slave-grown sugar and petitions signed by hundreds of thousands. Legal emancipation progressed from Haiti (1804) and Britain's colonies (1833) to the United States (1865) and Brazil's Golden Law (1888).",
                        primarySourceQuote = "Power concedes nothing without a demand. It never did and it never will.",
                        primarySourceAuthor = "Frederick Douglass, West India Emancipation Speech (1857)",
                        globalContextNote = "Even after legal abolition, former enslaved communities had to organize for generations to secure land, schooling, and equal voting rights."
                    ),
                    StoryCard(
                        id = "era5_rig_c2",
                        chapterLabel = "II · Votes for Women",
                        heading = "From New Zealand's Petition to Global Suffrage",
                        dateStamp = "1893 – 1950",
                        narrative = "Led by Kate Sheppard and Māori and Pākehā campaigners who glued together a 270-meter petition bearing nearly 32,000 signatures, New Zealand granted women parliamentary voting rights in 1893—followed by Finland (1906), Norway (1913), the UK & US (1918–1920), Turkey (1934), and India's universal adult franchise at independence (1950).",
                        globalContextNote = "Indian constitutional drafter B. R. Ambedkar insisted on universal suffrage from Day One regardless of gender, caste, or literacy—a bold democratic leap for 173 million voters in 1951."
                    ),
                    StoryCard(
                        id = "era5_rig_c3",
                        chapterLabel = "III · Universal Charter",
                        heading = "The 1948 Declaration of Human Rights",
                        dateStamp = "1948",
                        narrative = "In the aftermath of World War II and the Holocaust, a remarkably diverse UN drafting committee—including Eleanor Roosevelt (USA), Hansa Mehta (India), Peng Chun Chang (China), and Charles Malik (Lebanon)—authored the Universal Declaration of Human Rights. At Hansa Mehta's insistence, Article 1 was revised from 'All men' to 'All human beings are born free and equal.'",
                        globalContextNote = "The UDHR has been translated into more than 500 languages—the most translated document in human history."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era5_rig_q1",
                        prompt = "What pivotal change did Indian delegate Hansa Mehta champion while drafting Article 1 of the 1948 Universal Declaration of Human Rights?",
                        excerpt = null,
                        options = listOf(
                            "Changing 'All men' to 'All human beings are born free and equal in dignity and rights'",
                            "Restricting voting rights to property owners",
                            "Removing freedom of education from the charter"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Hansa Mehta warned that 'all men' had historically been used to exclude women—her revision embedded gender-inclusive language into international human rights law."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era5_rig_q2",
                        prompt = "Pair each human rights milestone with its nation or leader:",
                        pairs = listOf(
                            ConceptPair("rg1", "New Zealand (1893)", "First self-governing nation with women's vote"),
                            ConceptPair("rg2", "Brazil's Lei Áurea (1888)", "Final nation in the Americas to abolish slavery"),
                            ConceptPair("rg3", "Frederick Douglass", "Abolitionist orator & statesman")
                        ),
                        historianExplanation = "Expanding human rights was a truly multi-continental effort propelled by ordinary citizens organizing petitions, presses, and laws."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era5_rig_q3",
                        prompt = "Place these global rights milestones in chronological order:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("ri1", "Brazil passes the Golden Law abolishing slavery", "1888"),
                            ChronologyEventItem("ri2", "New Zealand enacts women's suffrage after mass petition", "1893"),
                            ChronologyEventItem("ri3", "United Nations adopts the Universal Declaration of Human Rights", "1948")
                        ),
                        historianExplanation = "Abolition, suffrage, and post-1945 universal human rights built successively on one another's legal language."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "A World Made New: Eleanor Roosevelt and the Universal Declaration",
                        authorOrInstitution = "Mary Ann Glendon (Harvard Law School)",
                        note = "Detailed archival account of Mehta, Chang, Malik, and Roosevelt's drafting."
                    ),
                    HistorianSource(
                        title = "Women's Suffrage Petition (1893)",
                        authorOrInstitution = "Archives New Zealand · UNESCO Memory of the World",
                        note = "Preserved 270-meter petition that secured women's voting rights."
                    )
                )
            ),
            HistoryLesson(
                id = "era5_world_wars",
                eraId = "era_5",
                orderInEra = 3,
                title = "The Shattered Century: 1914–1949",
                subtitle = "Total war, the collapse of empires, nuclear dawn, and the United Nations",
                region = "Europe, Asia & Global",
                dateLabel = "1914 – 1949",
                readMinutes = 3,
                xpReward = 145,
                hookQuestion = "How did thirty-one years of industrialized war dismantle centuries-old empires and force humanity to invent international law?",
                overviewSummary = "Between 1914 and 1945, the same factories, railways, and chemistry that powered the Industrial Revolution were turned into total war across Europe, Asia, Africa, and the Pacific. Out of unimaginable tragedy—trenches, the Holocaust, and Hiroshima—emerged the collapse of European empires, the nuclear age, and the 1945 founding of the United Nations.",
                storyCards = listOf(
                    StoryCard(
                        id = "era5_ww_c1",
                        chapterLabel = "I · The Tinderbox",
                        heading = "Alliances, Industrial Trenches & A Global War",
                        dateStamp = "1914 – 1918",
                        narrative = "When an assassin's bullet struck Archduke Franz Ferdinand in Sarajevo in June 1914, rigid European military alliances pulled continent after continent into industrialized slaughter. Machine guns, poison gas, and artillery froze the Western Front into mud trenches, while over four million colonial soldiers from India, Africa, Indochina, and the Caribbean fought across Europe, Mesopotamia, and East Africa. By 1918, four giant empires—Russian, Austro-Hungarian, Ottoman, and German—had shattered.",
                        globalContextNote = "The 1918 influenza pandemic rode troopships home across every continent, infecting a third of humanity and exposing how tightly war had wired the globe."
                    ),
                    StoryCard(
                        id = "era5_ww_c2",
                        chapterLabel = "II · Depression & Total War",
                        heading = "Fascism, Global Resistance & The Holocaust",
                        dateStamp = "1929 – 1945",
                        narrative = "The 1929 Great Depression shattered fragile democracies and fueled militant ultranationalism in Germany, Italy, and Imperial Japan. From Japan's invasion of China in 1937 and Germany's assault on Poland in 1939 to Stalingrad, Normandy, and the Pacific, World War II became history's deadliest conflict—claiming over 70 million lives, including six million Jews and millions of others systematically murdered by the Nazi regime in the Holocaust.",
                        primarySourceQuote = "We the peoples of the United Nations, determined to save succeeding generations from the scourge of war, which twice in our lifetime has brought untold sorrow to mankind...",
                        primarySourceAuthor = "Preamble to the Charter of the United Nations, signed in San Francisco (June 26, 1945)",
                        globalContextNote = "Women stepped into factories, intelligence codebreaking at Bletchley Park, and field medicine worldwide—permanently transforming post-war labor and civic life."
                    ),
                    StoryCard(
                        id = "era5_ww_c3",
                        chapterLabel = "III · Atomic Dawn",
                        heading = "Hiroshima, The UN & The Cold War Hinge",
                        dateStamp = "1945 – 1949",
                        narrative = "In August 1945, atomic bombs destroyed Hiroshima and Nagasaki, proving science had crossed a threshold where human conflict could threaten civilization itself. Exhausted European powers could no longer hold distant colonies, opening the door to global decolonization—while the United States and Soviet Union entered a four-decade Cold War standoff, bounded by new institutions like the United Nations and Geneva Conventions.",
                        globalContextNote = "Understanding 1914–1949 explains the modern world map: NATO, the UN Security Council, nuclear deterrence, and post-colonial independence all began here."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "era5_ww_q1",
                        prompt = "Sequence these defining turning points of the early 20th century:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("wwo1", "Assassination in Sarajevo triggers World War I across global empires", "1914"),
                            ChronologyEventItem("wwo2", "Global Great Depression destabilizes interwar democracies", "1929"),
                            ChronologyEventItem("wwo3", "United Nations Charter is signed in San Francisco as WWII concludes", "1945")
                        ),
                        historianExplanation = "Historians often study 1914–1945 as one connected crisis: World War I shattered old empires, economic collapse fueled extremism, and World War II forced a new international order."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era5_ww_q2",
                        prompt = "Match each post-1945 consequence with what drove it:",
                        pairs = listOf(
                            ConceptPair("wwp1", "United Nations Charter (1945)", "Institutional safeguard against total war"),
                            ConceptPair("wwp2", "Collapse of European imperial treasuries", "Accelerated Asian & African decolonization"),
                            ConceptPair("wwp3", "Hiroshima & Nagasaki (August 1945)", "Entered humanity into the nuclear deterrence age")
                        ),
                        historianExplanation = "World War II ended European global hegemony and launched simultaneously the UN era, the Cold War, and global decolonization."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "era5_ww_q3",
                        prompt = "Why does the 1945 United Nations Charter begin with the words 'We the peoples' rather than 'We the kings'?",
                        excerpt = "\"We the peoples of the United Nations, determined to save succeeding generations from the scourge of war...\"",
                        options = listOf(
                            "To ground international law and peace in shared human dignity and popular sovereignty after two catastrophic wars",
                            "Because all national governments had been permanently dissolved in 1945",
                            "To exclude Asian and African nations from future membership"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Drafted amid the rubble of 1945, the Charter linked lasting peace directly to fundamental human rights and self-determination."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The World in Depression & The Age of Extremes",
                        authorOrInstitution = "Eric Hobsbawm / Comparative 20th-Century Historiography",
                        note = "Synthesis connecting the two World Wars, economic crisis, and the collapse of empires."
                    ),
                    HistorianSource(
                        title = "Charter of the United Nations (1945)",
                        authorOrInstitution = "United Nations Dag Hammarskjöld Archive",
                        note = "Primary founding treaty establishing modern international law and peace diplomacy."
                    )
                )
            ),
            HistoryLesson(
                id = "era5_decolonization",
                eraId = "era_5",
                orderInEra = 4,
                title = "Decolonization & New Nations",
                subtitle = "Independence across Asia and Africa and the Bandung spirit",
                region = "Asia & Africa",
                dateLabel = "1945 – 1975",
                readMinutes = 3,
                xpReward = 140,
                hookQuestion = "How did over 80 new sovereign nations emerge in just three decades after 1945?",
                overviewSummary = "In 1945, roughly a third of humanity lived under colonial rule. Through nonviolent civil resistance, diplomacy, and liberation struggles across Asia, Africa, and the Caribbean, colonized peoples remade the political map of Earth.",
                storyCards = listOf(
                    StoryCard(
                        id = "era5_dec_c1",
                        chapterLabel = "I · Asian Independence",
                        heading = "Satyagraha, Sovereignty & Partition's Lessons",
                        dateStamp = "1945 – 1949",
                        narrative = "Mass movements in Indonesia (proclaimed 1945), the Philippines (1946), and British India (1947) ended centuries of European imperial rule in Asia. Mohandas Gandhi's strategy of satyagraha (nonviolent mass civil disobedience) inspired freedom movements worldwide, even as the tragic human upheaval of Partition underscored the deep wounds left by colonial borders.",
                        globalContextNote = "Between 1945 and 1970, United Nations membership more than doubled as newly independent states claimed seats as sovereign equals."
                    ),
                    StoryCard(
                        id = "era5_dec_c2",
                        chapterLabel = "II · Bandung 1955",
                        heading = "Twenty-Nine Nations Forge a Third Path",
                        dateStamp = "1955",
                        narrative = "In April 1955, leaders of 29 Asian and African nations—representing more than half the world's population—convened in Bandung, Indonesia. Rejecting both colonialism and automatic Cold War alignment, they affirmed self-determination, cultural exchange, and peaceful coexistence, sowing seeds for the Non-Aligned Movement.",
                        primarySourceQuote = "This is the first intercontinental conference of coloured peoples in the history of mankind... Let a new Asia and a new Africa be born!",
                        primarySourceAuthor = "President Sukarno, Opening Address at the Bandung Conference (April 18, 1955)",
                        globalContextNote = "Delegates at Bandung included Jawaharlal Nehru, Zhou Enlai, Gamal Abdel Nasser, and observers from African liberation movements."
                    ),
                    StoryCard(
                        id = "era5_dec_c3",
                        chapterLabel = "III · Year of Africa",
                        heading = "Ghana 1957 to Africa's 1960 Turning Point",
                        dateStamp = "1957 – 1960",
                        narrative = "In 1957, Kwame Nkrumah led Ghana to become the first sub-Saharan African colony to achieve independence. Just three years later—celebrated as the 'Year of Africa' (1960)—seventeen African nations achieved sovereignty, launching ambitious campaigns in public schools, universities, music, and pan-African cooperation.",
                        globalContextNote = "The long struggle against racial apartheid finally concluded in 1994 when Nelson Mandela became South Africa's first democratically elected president."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era5_dec_q1",
                        prompt = "What shared diplomatic vision united the 29 Asian and African nations meeting at Bandung in 1955?",
                        excerpt = "\"This is the first intercontinental conference of coloured peoples... Let a new Asia and a new Africa be born!\"",
                        options = listOf(
                            "Ending colonialism, affirming national sovereignty, and cooperating outside Cold War military blocs",
                            "Restoring European imperial trade monopolies",
                            "Dissolving the United Nations General Assembly"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Bandung gave political voice to the newly independent Global South, articulating non-alignment and anti-colonial solidarity."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era5_dec_q2",
                        prompt = "Pair each decolonization turning point with its year and role:",
                        pairs = listOf(
                            ConceptPair("dc1", "Bandung Conference (1955)", "29 Asian & African nations affirm solidarity"),
                            ConceptPair("dc2", "Ghana (1957)", "First sub-Saharan colony to win independence"),
                            ConceptPair("dc3", "1960 ('Year of Africa')", "17 African nations achieve sovereignty")
                        ),
                        historianExplanation = "Post-1945 decolonization represents one of the fastest, most sweeping geopolitical transformations in world history."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era5_dec_q3",
                        prompt = "Order these decolonization milestones chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("de1", "India and Pakistan achieve independence from British rule", "1947"),
                            ChronologyEventItem("de2", "Asian-African Conference meets in Bandung, Indonesia", "1955"),
                            ChronologyEventItem("de3", "Seventeen African nations gain independence in the 'Year of Africa'", "1960")
                        ),
                        historianExplanation = "South and Southeast Asian independence inspired and accelerated African liberation movements throughout the 1950s and 1960s."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "The Darker Nations: A People's History of the Third World",
                        authorOrInstitution = "Vijay Prashad",
                        note = "Historical account of Bandung, non-alignment, and post-colonial nation building."
                    ),
                    HistorianSource(
                        title = "Decolonization: A Short History",
                        authorOrInstitution = "Jan C. Jansen & Jürgen Osterhammel (Princeton University Press)",
                        note = "Comparative global history of 20th-century imperial endings."
                    )
                )
            ),
            HistoryLesson(
                id = "era5_digital",
                eraId = "era_5",
                orderInEra = 5,
                title = "Pale Blue Dot & Open Knowledge",
                subtitle = "Computing, spaceflight, vaccines, and humanity's shared commons",
                region = "Global & Orbital",
                dateLabel = "1945 – Present",
                readMinutes = 3,
                xpReward = 150,
                hookQuestion = "How did a 1968 photograph from lunar orbit—and an open protocol written at CERN—change how humanity sees itself?",
                overviewSummary = "In a single human lifetime, humanity eradicated smallpox worldwide, placed footsteps on the Moon, invented the open World Wide Web, and began confronting planetary stewardship together.",
                storyCards = listOf(
                    StoryCard(
                        id = "era5_dig_c1",
                        chapterLabel = "I · Global Public Health",
                        heading = "Eradicating Smallpox Together",
                        dateStamp = "1967 – 1980",
                        narrative = "For thousands of years, smallpox claimed hundreds of millions of lives. Even at the height of the Cold War, scientists and health workers from the Soviet Union, United States, India, Ethiopia, and dozens of nations collaborated through the World Health Organization—using ring vaccination to declare smallpox officially eradicated in 1980, the first human disease wiped off Earth.",
                        globalContextNote = "Cooperative global science also produced the 1987 Montreal Protocol, successfully healing Earth's protective ozone layer."
                    ),
                    StoryCard(
                        id = "era5_dig_c2",
                        chapterLabel = "II · Overview Effect",
                        heading = "Earthrise & the Golden Record",
                        dateStamp = "1968 – 1977",
                        narrative = "When Apollo 8 rounded the Moon on December 24, 1968, astronaut William Anders photographed a fragile blue-and-white Earth rising above stark gray lunar dust—a borderless image that galvanized the modern environmental movement. Nine years later, Voyager carried humanity's music and greetings toward interstellar space.",
                        primarySourceQuote = "We came all this way to explore the Moon, and the most important thing is that we discovered the Earth.",
                        primarySourceAuthor = "William Anders, Apollo 8 Astronaut (reflecting on the 1968 Earthrise photograph)",
                        globalContextNote = "Orbital navigation and calculation depended on trailblazing mathematicians including Katherine Johnson, Dorothy Vaughan, and Mary Jackson at NASA."
                    ),
                    StoryCard(
                        id = "era5_dig_c3",
                        chapterLabel = "III · Open Commons",
                        heading = "Transistors, Open Protocols & Shared Learning",
                        dateStamp = "1989 – Present",
                        narrative = "From Ada Lovelace's 1843 algorithm and Alan Turing's logic to silicon microchips, computing transformed daily life. In 1989 at CERN, Tim Berners-Lee invented the World Wide Web—and crucially persuaded CERN in 1993 to release its protocols royalty-free to all humanity, enabling open-source software, free encyclopedias, and global classrooms.",
                        globalContextNote = "You have reached the final chapter of Chronicle's five-era journey—a living story still written every day by learners around the world."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.SourceQuestion(
                        id = "era5_dig_q1",
                        prompt = "What decision by Tim Berners-Lee and CERN in 1993 allowed the World Wide Web to grow into a universal public commons?",
                        excerpt = null,
                        options = listOf(
                            "Releasing Web protocols into the public domain royalty-free for anyone to build upon",
                            "Restricting hypertext exclusively to lunar spacecraft",
                            "Charging per-word license fees to universities"
                        ),
                        correctIndex = 0,
                        historianExplanation = "Making HTTP and HTML open and royalty-free prevented proprietary lock-in and sparked open-source education worldwide."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "era5_dig_q2",
                        prompt = "Pair each modern milestone with its collaborative breakthrough:",
                        pairs = listOf(
                            ConceptPair("dg1", "WHO Campaign (1980)", "First complete eradication of a human disease"),
                            ConceptPair("dg2", "Apollo 8 'Earthrise' (1968)", "Borderless view inspiring planetary stewardship"),
                            ConceptPair("dg3", "CERN Web Release (1993)", "Royalty-free open internet commons")
                        ),
                        historianExplanation = "Modern history proves that when nations share science openly—from vaccines to open protocols—humanity achieves the extraordinary."
                    ),
                    HistoryChallenge.ChronologyOrder(
                        id = "era5_dig_q3",
                        prompt = "Order these late-20th-century milestones chronologically:",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("di1", "Apollo 8 captures the 'Earthrise' photograph", "1968"),
                            ChronologyEventItem("di2", "World Health Organization certifies smallpox eradicated", "1980"),
                            ChronologyEventItem("di3", "CERN places World Wide Web software in the public domain", "1993")
                        ),
                        historianExplanation = "Space exploration, global public health, and open digital networks reshaped humanity within a single quarter-century."
                    )
                ),
                sources = listOf(
                    HistorianSource(
                        title = "Smallpox and Its Eradication",
                        authorOrInstitution = "Frank Fenner et al. · World Health Organization Open Archive",
                        note = "Official public health history of the global ring-vaccination triumph."
                    ),
                    HistorianSource(
                        title = "Weaving the Web",
                        authorOrInstitution = "Tim Berners-Lee · Historical Primary Account",
                        note = "Origin of open HTTP/HTML standards at CERN."
                    )
                )
            )
        )
    )

    val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "tm_neolithic",
            yearNumeric = -10000,
            yearLabel = "c. 10,000 BCE",
            eraId = "era_1",
            eraTitle = "Dawn of Civilizations",
            region = "East Africa & Fertile Crescent",
            title = "Holocene Thaw & The Neolithic Farming Dawn",
            summary = "As Ice Age glaciers retreat, human communities independently domesticate wild grains, rice, maize, and squash—creating stored surplus and the first permanent villages.",
            parallelContext = "Hunter-gatherer builders in Anatolia erect the monumental carved stone pillars of Göbekli Tepe.",
            linkedLessonId = "era1_neolithic"
        ),
        TimelineMilestone(
            id = "tm_uruk",
            yearNumeric = -3200,
            yearLabel = "c. 3200 BCE",
            eraId = "era_1",
            eraTitle = "Dawn of Civilizations",
            region = "Mesopotamia",
            title = "Proto-Cuneiform Tablets at Uruk",
            summary = "Temple administrators press wedge-shaped barley and livestock accounts into clay—launching recorded human history.",
            parallelContext = "In Northeast Africa, Upper and Lower Egypt are consolidating along the Nile valley.",
            linkedLessonId = "era1_sumer"
        ),
        TimelineMilestone(
            id = "tm_giza",
            yearNumeric = -2560,
            yearLabel = "c. 2560 BCE",
            eraId = "era_1",
            eraTitle = "Dawn of Civilizations",
            region = "Northeast Africa",
            title = "Great Pyramid of Giza & Merer's Logbook",
            summary = "Rotating Egyptian work crews quarry Tura limestone and ferry blocks up engineered Nile canals to build Khufu's monument.",
            parallelContext = "Across the Arabian Sea, Harappan builders are laying out baked-brick grid streets at Mohenjo-daro.",
            linkedLessonId = "era1_nile"
        ),
        TimelineMilestone(
            id = "tm_mohenjo",
            yearNumeric = -2500,
            yearLabel = "c. 2500 BCE",
            eraId = "era_1",
            eraTitle = "Dawn of Civilizations",
            region = "South Asia",
            title = "Mature Indus Grid Cities & Covered Sewers",
            summary = "Mohenjo-daro, Harappa, and Dholavira flourish with standardized chert weights, public baths, and covered drainage.",
            parallelContext = "Mesopotamian cuneiform texts begin referencing cargo ships arriving from 'Meluhha.'",
            linkedLessonId = "era1_indus"
        ),
        TimelineMilestone(
            id = "tm_hammurabi",
            yearNumeric = -1754,
            yearLabel = "c. 1754 BCE",
            eraId = "era_1",
            eraTitle = "Dawn of Civilizations",
            region = "Mesopotamia",
            title = "Code of Hammurabi Inscribed in Babylon",
            summary = "282 commercial, civic, and family laws carved onto black basalt establish publicly visible written jurisprudence.",
            parallelContext = "Minoan palace workshops thrive on Crete while early Bronze Age settlements grow along China's Yellow River.",
            linkedLessonId = "era1_sumer"
        ),
        TimelineMilestone(
            id = "tm_hatshepsut",
            yearNumeric = -1470,
            yearLabel = "c. 1470 BCE",
            eraId = "era_1",
            eraTitle = "Dawn of Civilizations",
            region = "Northeast Africa",
            title = "Pharaoh Hatshepsut's Expedition to Punt",
            summary = "Egyptian Red Sea vessels return from the Horn of Africa with live myrrh trees, ebony, and frankincense.",
            parallelContext = "The Shang Dynasty is expanding bronze metallurgy across northern China.",
            linkedLessonId = "era1_nile"
        ),
        TimelineMilestone(
            id = "tm_oracle_bones",
            yearNumeric = -1250,
            yearLabel = "c. 1250 BCE",
            eraId = "era_1",
            eraTitle = "Dawn of Civilizations",
            region = "East Asia",
            title = "Shang Oracle Bones & Lady Fu Hao's Bronzes",
            summary = "Divination records carved onto ox bones at Yinxu preserve the earliest surviving Chinese script and historical calendar.",
            parallelContext = "In the eastern Mediterranean, Ramesses II and the Hittites sign the Treaty of Kadesh (1259 BCE).",
            linkedLessonId = "era1_shang"
        ),
        TimelineMilestone(
            id = "tm_mandate",
            yearNumeric = -1046,
            yearLabel = "1046 BCE",
            eraId = "era_1",
            eraTitle = "Dawn of Civilizations",
            region = "East Asia",
            title = "Zhou Dynasty & the Mandate of Heaven",
            summary = "Zhou philosophers articulate conditional moral legitimacy—rulers govern only so long as they uphold justice.",
            parallelContext = "Phoenician mariners carry consonant alphabets across Mediterranean trading ports.",
            linkedLessonId = "era1_shang"
        ),
        TimelineMilestone(
            id = "tm_athens",
            yearNumeric = -508,
            yearLabel = "508 BCE",
            eraId = "era_2",
            eraTitle = "Classical Worlds & Great Roads",
            region = "Mediterranean",
            title = "Cleisthenes Reforms Athenian Democracy",
            summary = "Citizen assemblies and random lottery sortition place civic lawmaking directly in public hands.",
            parallelContext = "Just one year earlier (509 BCE), Rome established its Republic; Confucius was teaching in Lu, China.",
            linkedLessonId = "era2_athens"
        ),
        TimelineMilestone(
            id = "tm_twelve_tables",
            yearNumeric = -450,
            yearLabel = "450 BCE",
            eraId = "era_2",
            eraTitle = "Classical Worlds & Great Roads",
            region = "Mediterranean",
            title = "Rome Publishes the Twelve Tables",
            summary = "Roman civil statutes are displayed in the Forum so plebeians and patricians alike can cite public law.",
            parallelContext = "Herodotus is traveling across Egypt and Persia interviewing witnesses for his Histories.",
            linkedLessonId = "era2_rome"
        ),
        TimelineMilestone(
            id = "tm_ashoka",
            yearNumeric = -256,
            yearLabel = "c. 256 BCE",
            eraId = "era_2",
            eraTitle = "Classical Worlds & Great Roads",
            region = "South Asia",
            title = "Emperor Ashoka's Edicts of Dhamma",
            summary = "Following the Kalinga war, Ashoka carves multilingual edicts promoting nonviolence, hospitals, and religious pluralism.",
            parallelContext = "In Egypt, Eratosthenes measures Earth's circumference at the Library of Alexandria.",
            linkedLessonId = "era2_maurya"
        ),
        TimelineMilestone(
            id = "tm_zhang_qian",
            yearNumeric = -138,
            yearLabel = "138 BCE",
            eraId = "era_2",
            eraTitle = "Classical Worlds & Great Roads",
            region = "East & Central Asia",
            title = "Zhang Qian Opens Silk Road Diplomacy",
            summary = "Han envoy Zhang Qian journeys across Central Asia, weaving diplomatic and caravan routes linking Chang'an westward.",
            parallelContext = "Rome has just become the dominant Mediterranean power after defeating Carthage.",
            linkedLessonId = "era2_han"
        ),
        TimelineMilestone(
            id = "tm_paper",
            yearNumeric = 105,
            yearLabel = "105 CE",
            eraId = "era_2",
            eraTitle = "Classical Worlds & Great Roads",
            region = "East & Central Asia",
            title = "Cai Lun Standardizes Papermaking",
            summary = "Plant-fiber pulp sheets create a light, affordable writing surface that eventually spreads from China to Baghdad and Europe.",
            parallelContext = "Emperor Trajan's engineers are building stone bridges, aqueducts, and forums across the Roman Empire.",
            linkedLessonId = "era2_han"
        ),
        TimelineMilestone(
            id = "tm_pantheon",
            yearNumeric = 125,
            yearLabel = "c. 125 CE",
            eraId = "era_2",
            eraTitle = "Classical Worlds & Great Roads",
            region = "Mediterranean",
            title = "Roman Concrete & the Pantheon Dome",
            summary = "Volcanic pozzolana concrete allows Rome's unreinforced oculus dome to span 43 meters—still intact nearly 1,900 years later.",
            parallelContext = "Seven years later (132 CE), Han scientist Zhang Heng unveils the first bronze seismoscope in Luoyang.",
            linkedLessonId = "era2_rome"
        ),
        TimelineMilestone(
            id = "tm_maya_zero",
            yearNumeric = 650,
            yearLabel = "c. 650 CE",
            eraId = "era_2",
            eraTitle = "Classical Worlds & Great Roads",
            region = "Mesoamerica",
            title = "Classic Maya Observatories & Shell-Glyph Zero",
            summary = "Maya mathematicians and engineers at Palenque and Tikal pair base-20 positional zero with rainwater filtration reservoirs and exact Venus calendars.",
            parallelContext = "Across the Atlantic, Tang China flourishes and early Islamic caliphates expand across the Mediterranean.",
            linkedLessonId = "era2_maya"
        ),
        TimelineMilestone(
            id = "tm_baghdad",
            yearNumeric = 820,
            yearLabel = "c. 820 CE",
            eraId = "era_3",
            eraTitle = "Crossroads of Knowledge",
            region = "West Asia & North Africa",
            title = "Al-Khwarizmi's Algebra in Baghdad",
            summary = "Working amid Baghdad's House of Wisdom and water-powered paper mills, Al-Khwarizmi systematizes algebra and Hindu-Arabic numerals.",
            parallelContext = "Tang China is flourishing as a cosmopolitan hub, while Maya astronomers calculate Venus cycles in Mesoamerica.",
            linkedLessonId = "era3_baghdad"
        ),
        TimelineMilestone(
            id = "tm_diamond_sutra",
            yearNumeric = 868,
            yearLabel = "868 CE",
            eraId = "era_3",
            eraTitle = "Crossroads of Knowledge",
            region = "East Asia",
            title = "Printing of the Diamond Sutra",
            summary = "Woodblock artisans in Tang China print the oldest surviving dated printed book, preserved in Dunhuang.",
            parallelContext = "Fatima al-Fihri's al-Qarawiyyin mosque-library has just been founded in Fez, Morocco (859 CE).",
            linkedLessonId = "era3_song"
        ),
        TimelineMilestone(
            id = "tm_optics",
            yearNumeric = 1021,
            yearLabel = "1021 CE",
            eraId = "era_3",
            eraTitle = "Crossroads of Knowledge",
            region = "West Asia & North Africa",
            title = "Ibn al-Haytham's Book of Optics",
            summary = "Through dark-room experiments, Ibn al-Haytham proves vision occurs when light enters the eye, pioneering experimental physics.",
            parallelContext = "Three years later (1024 CE), Song China issues Jiaozi—the world's first state paper money.",
            linkedLessonId = "era3_baghdad"
        ),
        TimelineMilestone(
            id = "tm_shen_kuo",
            yearNumeric = 1088,
            yearLabel = "1088 CE",
            eraId = "era_3",
            eraTitle = "Crossroads of Knowledge",
            region = "East Asia",
            title = "Shen Kuo Documents Magnetic Compass Declination",
            summary = "Song scientist Shen Kuo explains magnetic navigation needles, fossils, and Bi Sheng's movable-type printing.",
            parallelContext = "The University of Bologna is formally coalescing as Europe's oldest university.",
            linkedLessonId = "era3_song"
        ),
        TimelineMilestone(
            id = "tm_mongols",
            yearNumeric = 1206,
            yearLabel = "1206 – 1347 CE",
            eraId = "era_3",
            eraTitle = "Crossroads of Knowledge",
            region = "Eurasian Steppe",
            title = "Pax Mongolica & The Yam Express Highway",
            summary = "Temüjin unites the steppe and creates a transcontinental corridor of horse relays, passports, and trade linking China, Persia, and Eastern Europe.",
            parallelContext = "In West Africa, Mali rises under Sundiata Keita while Venice and Genoa expand Mediterranean shipping.",
            linkedLessonId = "era3_mongols"
        ),
        TimelineMilestone(
            id = "tm_mansa_musa",
            yearNumeric = 1324,
            yearLabel = "1324 CE",
            eraId = "era_3",
            eraTitle = "Crossroads of Knowledge",
            region = "West Africa",
            title = "Mansa Musa's Pilgrimage & Timbuktu's Rise",
            summary = "Mali's emperor journeys across the Sahara with scholars and gold, spurring Sankore's libraries and placing Mali on global maps.",
            parallelContext = "In Mesoamerica, the Mexica found Tenochtitlan on Lake Texcoco in 1325 CE.",
            linkedLessonId = "era3_mali"
        ),
        TimelineMilestone(
            id = "tm_jikji",
            yearNumeric = 1377,
            yearLabel = "1377",
            eraId = "era_4",
            eraTitle = "Oceans, Print & Revolutions",
            region = "East Asia",
            title = "Korean Metal Movable Type Prints Jikji",
            summary = "Goryeo artisans cast bronze movable type nearly eight decades before Gutenberg's press in Mainz.",
            parallelContext = "Two years earlier (1375), Abraham Cresques painted Mansa Musa onto the Catalan Atlas in Majorca.",
            linkedLessonId = "era4_gutenberg"
        ),
        TimelineMilestone(
            id = "tm_zheng_he",
            yearNumeric = 1405,
            yearLabel = "1405",
            eraId = "era_4",
            eraTitle = "Oceans, Print & Revolutions",
            region = "East & Southeast Asia",
            title = "Zheng He Launches the Ming Treasure Fleets",
            summary = "Seven grand maritime expeditions sail across the Indian Ocean from Nanjing to Calicut, Hormuz, and East Africa.",
            parallelContext = "In the Andes, Inca urban planners are preparing to expand Tawantinsuyu from Cusco.",
            linkedLessonId = "era4_asia_maritime"
        ),
        TimelineMilestone(
            id = "tm_inca_roads",
            yearNumeric = 1438,
            yearLabel = "c. 1438",
            eraId = "era_3",
            eraTitle = "Crossroads of Knowledge",
            region = "The Americas",
            title = "Tawantinsuyu & the Qhapaq Ñan Highway",
            summary = "Pachacuti transforms Cusco and builds a 30,000-kilometer Andean road network tracked with knotted quipus.",
            parallelContext = "In Germany, Johannes Gutenberg is experimenting with hand-cast metal letter molds.",
            linkedLessonId = "era3_inca"
        ),
        TimelineMilestone(
            id = "tm_gutenberg",
            yearNumeric = 1455,
            yearLabel = "c. 1455",
            eraId = "era_4",
            eraTitle = "Oceans, Print & Revolutions",
            region = "Europe & East Asia",
            title = "Gutenberg's Press Ignites Print Culture",
            summary = "Reusable alloy type and screw presses slash book prices, rapidly circulating science, maps, and vernacular literature.",
            parallelContext = "Ottoman Constantinople (1453) becomes a thriving Eurasian imperial capital under Mehmed II.",
            linkedLessonId = "era4_gutenberg"
        ),
        TimelineMilestone(
            id = "tm_columbian",
            yearNumeric = 1492,
            yearLabel = "1492 – 1571",
            eraId = "era_4",
            eraTitle = "Oceans, Print & Revolutions",
            region = "Global / Atlantic & Pacific",
            title = "Columbian Exchange & Manila Galleons",
            summary = "Sustained transoceanic routes link hemispheres—spreading American crops worldwide amid devastating epidemics and coerced labor.",
            parallelContext = "Timbuktu's Sankore manuscript academies are at their intellectual peak under the Songhai Empire.",
            linkedLessonId = "era4_columbian"
        ),
        TimelineMilestone(
            id = "tm_edo",
            yearNumeric = 1603,
            yearLabel = "1603",
            eraId = "era_4",
            eraTitle = "Oceans, Print & Revolutions",
            region = "East & Southeast Asia",
            title = "Tokugawa Peace & Edo's Million-Person City",
            summary = "Japan enters 250 years of peace marked by thriving woodblock arts, public literacy, and pioneering forest conservation.",
            parallelContext = "In London, William Shakespeare is staging Hamlet; in Delhi, the Mughal Empire flourishes under Akbar.",
            linkedLessonId = "era4_asia_maritime"
        ),
        TimelineMilestone(
            id = "tm_haiti",
            yearNumeric = 1804,
            yearLabel = "1804",
            eraId = "era_4",
            eraTitle = "Oceans, Print & Revolutions",
            region = "Atlantic World",
            title = "Independence of Haiti",
            summary = "Following a thirteen-year revolution led by formerly enslaved people, Haiti becomes the first free Black republic in the modern Atlantic.",
            parallelContext = "In Britain, Richard Trevithick runs the first steam-powered railway locomotive on rails.",
            linkedLessonId = "era4_enlightenment"
        ),
        TimelineMilestone(
            id = "tm_timezones",
            yearNumeric = 1884,
            yearLabel = "1884",
            eraId = "era_5",
            eraTitle = "Industrial to Interconnected Earth",
            region = "Global / Britain to Japan",
            title = "Standardized Planetary Time Zones",
            summary = "Railway timetables and undersea telegraph lines prompt the International Meridian Conference to synchronize 24 global time zones.",
            parallelContext = "Four years later (1888), Brazil passes the Golden Law abolishing slavery across the empire.",
            linkedLessonId = "era5_industrial"
        ),
        TimelineMilestone(
            id = "tm_suffrage",
            yearNumeric = 1893,
            yearLabel = "1893",
            eraId = "era_5",
            eraTitle = "Industrial to Interconnected Earth",
            region = "Global",
            title = "New Zealand Enacts Women's Suffrage",
            summary = "After a 270-meter petition signed by 32,000 women, New Zealand becomes the first self-governing nation with women's voting rights.",
            parallelContext = "Railroads, trade unions, and anti-colonial newspapers are expanding civic participation worldwide.",
            linkedLessonId = "era5_rights"
        ),
        TimelineMilestone(
            id = "tm_world_wars",
            yearNumeric = 1945,
            yearLabel = "1914 – 1945",
            eraId = "era_5",
            eraTitle = "Industrial to Interconnected Earth",
            region = "Europe, Asia & Global",
            title = "End of World War II & Founding of the United Nations",
            summary = "Following thirty-one years of industrialized global war and the nuclear dawn, fifty nations sign the UN Charter to build a framework for peace and sovereignty.",
            parallelContext = "Anti-colonial leaders across Asia and Africa prepare the final push to end European colonial empires.",
            linkedLessonId = "era5_world_wars"
        ),
        TimelineMilestone(
            id = "tm_udhr",
            yearNumeric = 1948,
            yearLabel = "1948",
            eraId = "era_5",
            eraTitle = "Industrial to Interconnected Earth",
            region = "Global",
            title = "Universal Declaration of Human Rights",
            summary = "A multinational committee including Hansa Mehta, Eleanor Roosevelt, Peng Chun Chang, and Charles Malik drafts a global human rights charter.",
            parallelContext = "India, Pakistan, Indonesia, and Burma have just achieved independence from colonial rule.",
            linkedLessonId = "era5_rights"
        ),
        TimelineMilestone(
            id = "tm_bandung",
            yearNumeric = 1955,
            yearLabel = "1955",
            eraId = "era_5",
            eraTitle = "Industrial to Interconnected Earth",
            region = "Asia & Africa",
            title = "The Bandung Conference",
            summary = "Twenty-nine Asian and African nations meet in Indonesia to champion decolonization, sovereignty, and non-alignment.",
            parallelContext = "Two years later, Ghana becomes the first sub-Saharan African colony to win independence (1957).",
            linkedLessonId = "era5_decolonization"
        ),
        TimelineMilestone(
            id = "tm_earthrise",
            yearNumeric = 1968,
            yearLabel = "1968",
            eraId = "era_5",
            eraTitle = "Industrial to Interconnected Earth",
            region = "Global & Orbital",
            title = "Apollo 8 Captures 'Earthrise'",
            summary = "Humanity sees Earth hanging fragile and borderless above the lunar horizon, inspiring global environmental awareness.",
            parallelContext = "WHO medical teams across continents are one year into the decisive global campaign to eradicate smallpox.",
            linkedLessonId = "era5_digital"
        ),
        TimelineMilestone(
            id = "tm_web",
            yearNumeric = 1993,
            yearLabel = "1993",
            eraId = "era_5",
            eraTitle = "Industrial to Interconnected Earth",
            region = "Global & Orbital",
            title = "CERN Releases the World Wide Web Royalty-Free",
            summary = "Open protocols place the architecture of global hypertext in the public domain, launching open education worldwide.",
            parallelContext = "One year later (1994), South Africa holds its first non-racial democratic election.",
            linkedLessonId = "era5_digital"
        )
    )
}

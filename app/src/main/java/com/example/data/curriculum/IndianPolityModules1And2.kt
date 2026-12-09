package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object IndianPolityModules1And2 {

    val module1 = HistoricalEra(
        id = "pol_mod1",
        romanNumeral = "I",
        orderIndex = 1,
        title = "The Constitutional Compact",
        subtitle = "Constitutionalism, the Constituent Assembly, the Preamble, and why India is a Union of States",
        dateRange = "1946 – 1950",
        bannerResId = null,
        artifactName = "Calligraphed Original Constitution of India",
        artifactOrigin = "New Delhi · 26 Nov 1949",
        artifactDescription = "Hand-calligraphed by Prem Behari Narain Raizada in italic script and illuminated by Nandalal Bose's Santiniketan artists—preserved in helium-filled cases inside Parliament.",
        lessons = listOf(
            HistoryLesson(
                id = "pol_m1_constitutionalism",
                eraId = "pol_mod1",
                orderInEra = 1,
                title = "What Makes a Constitution More Than a Law?",
                subtitle = "Constitutionalism vs. mere legality, entrenchment, and why India wrote the world's longest charter",
                region = "Constitutional Architecture",
                dateLabel = "1946 – 1950",
                readMinutes = 6,
                xpReward = 130,
                hookQuestion = "Almost every dictatorship on Earth has a written constitution—so what actually separates genuine constitutionalism from a rulebook written to serve those in power?",
                overviewSummary = "A constitution does more than organize offices: true constitutionalism legally binds the rulers themselves through entrenchment, separation of powers, and judicial review—and India's framers deliberately encoded detailed safeguards to anchor a diverse, newly free republic.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_con_1",
                        chapterLabel = "CHAPTER I · POWER UNDER LAW",
                        heading = "Constitutionalism vs. Mere Legality",
                        dateStamp = "1949 – 1950",
                        narrative = "Having a written document called a constitution does not automatically make a state free. Authoritarian regimes routinely pass harsh decrees while following their own paper procedures—that is mere 'rule by law.' True constitutionalism flips the arrow: it sets hard upper limits on what even an elected parliamentary majority may do to a lone citizen. By placing higher law above ordinary statutes, a constitution turns power from an unchecked personal privilege into a revocable public trust.",
                        primarySourceQuote = "However good a Constitution may be, it is sure to turn out bad because those who are called to work it happen to be a bad lot.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Closing Speech (25 Nov 1949)",
                        globalContextNote = "The UK relies on an uncodified constitution built on parliamentary conventions, whereas the US (1787), Germany (1949), and India (1950) rely on entrenched written charters.",
                        proScholarNote = "Constitutional theorist Madhav Khosla emphasizes that India's Constitution was not merely a restraint on an existing state, but a pedagogical instrument designed to construct democratic citizenship itself.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "A constitution is just a rulebook telling citizens what laws to obey.",
                            "Its primary target is the STATE—binding parliaments, police, and presidents so ordinary majorities cannot erase fundamental liberties."
                        ),
                        plainEnglishTakeaway = "Ordinary laws limit citizens; constitutionalism limits the government itself."
                    ),
                    StoryCard(
                        id = "pol_c_con_2",
                        chapterLabel = "CHAPTER II · ENTRENCHMENT",
                        heading = "Why Constitutions Are Harder to Change",
                        dateStamp = "Article 368 · 1950",
                        narrative = "If Parliament could erase free speech with the same simple 51% vote used to change a road toll, rights would evaporate during the first political panic. That is why constitutions use entrenchment—deliberately higher amendment thresholds. Yet make a charter too rigid, and generations feel trapped by the dead. Article 368 of India's Constitution therefore strikes a calibrated balance: routine administrative tweaks need a simple majority, core provisions require a two-thirds special majority, and federal clauses require half the states' consent.",
                        globalContextNote = "The US Constitution is extraordinarily rigid (just 27 amendments in 235+ years), while South Africa's 1996 Constitution mirrors India's tiered flexibility.",
                        proScholarNote = "Under Article 368(2), constitutional amendments touching federal distribution (Seventh Schedule, Supreme Court, presidential election) require ratification by at least half of all state legislatures.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Entrenchment slows down impulsive changes so core rules survive passing political storms."
                    ),
                    StoryCard(
                        id = "pol_c_con_3",
                        chapterLabel = "CHAPTER III · THE LONGEST CHARTER",
                        heading = "Why India Wrote 395 Articles Instead of Seven",
                        dateStamp = "26 Jan 1950",
                        narrative = "Critics sometimes tease India's Constitution for its massive original size—395 Articles and 8 Schedules compared to the US Constitution's crisp seven Articles. Yet the framers had urgent, practical reasons. First, India drafted a single charter covering both the Union and every state. Second, the Assembly refused to leave administrative rules, elections, and minority protections to unwritten custom in a young democracy still learning constitutional habits—encoding explicit guardrails from the Election Commission to federal tax sharing.",
                        primarySourceQuote = "Constitutional morality is not a natural sentiment. It has to be cultivated. We must realize that our people have yet to learn it.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. VII (4 Nov 1948)",
                        globalContextNote = "Unlike the 1787 US charter—which left voting rules and state structures to separate state constitutions—post-1945 charters like India's and Germany's Basic Law spell out rights and administrative bodies in detail.",
                        proScholarNote = "Ambedkar explicitly borrowed George Grote's phrase 'constitutional morality' in CAD Vol. VII to explain why administrative details from the Government of India Act 1935 were codified directly into the text.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "India's Constitution is long on purpose: it spells out rules for both Union and states so nothing vital is left to guesswork."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_con_1",
                        prompt = "Order the key constitutional milestones from drafting design to enforcement.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_con_o1", "Government of India Act supplies administrative blueprint", "1935"),
                            ChronologyEventItem("pol_con_o2", "Ambedkar presents Draft Constitution invoking constitutional morality", "Nov 1948"),
                            ChronologyEventItem("pol_con_o3", "Entrenched Constitution enters into force as Republic of India", "26 Jan 1950")
                        ),
                        historianExplanation = "India adapted existing administrative machinery into a sovereign, rights-anchored constitutional republic."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_con_2",
                        prompt = "Match each constitutional foundation with its exact institutional role.",
                        pairs = listOf(
                            ConceptPair("pol_con_m1", "Constitutionalism", "Limiting state authority under enforceable higher law"),
                            ConceptPair("pol_con_m2", "Entrenchment (Art. 368)", "Requiring supermajorities to amend core charter rules"),
                            ConceptPair("pol_con_m3", "Constitutional Morality", "Habitual respect for democratic norms and minority rights")
                        ),
                        historianExplanation = "Textual entrenchment and civic constitutional morality work together to keep democracy self-correcting."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_con_3",
                        prompt = "Why did Dr. Ambedkar argue in November 1948 that India had to codify detailed administrative provisions inside the Constitution itself?",
                        excerpt = "Democracy in India is only a top-dressing on an Indian soil, which is essentially undemocratic... Without constitutional morality, an executive could subvert the charter without changing its form.",
                        options = listOf(
                            "British colonial officials legally mandated that India copy all 321 sections of the 1935 Act verbatim",
                            "In a young democracy lacking centuries of unwritten convention, leaving administrative structures to ordinary legislative majorities risked executive abuse",
                            "The Constituent Assembly intended to prevent any future Parliament from ever passing ordinary statutory laws",
                            "Indian states refused to join the Union unless the Constitution eliminated all independent courts and elections"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Codifying administrative and electoral guardrails insulated India's infant republic from easy capture by transient majorities.",
                        distractorNudges = mapOf(
                            0 to "The Constituent Assembly was sovereign and free to discard the 1935 Act—it retained administrative detail by deliberate choice.",
                            2 to "Parliament passes thousands of ordinary statutes; the Assembly only entrenched core institutional machinery like elections and judiciary.",
                            3 to "States actually negotiated strong constitutional protections and independent institutions, not their elimination."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("India's Founding Moment", "Madhav Khosla", "Sharp philosophical study of how India's framers designed constitutionalism for mass democracy."),
                    HistorianSource("Introduction to the Constitution of India", "Durga Das Basu", "Authoritative foundational commentary on constitutional design and Article 368.")
                )
            ),
            HistoryLesson(
                id = "pol_m1_assembly",
                eraId = "pol_mod1",
                orderInEra = 2,
                title = "Inside the Constituent Assembly",
                subtitle = "299 framers amid Partition, Dr. Ambedkar, B.N. Rau, and Granville Austin's 'seamless web'",
                region = "Constituent Assembly & Parliament",
                dateLabel = "Dec 1946 – Nov 1949",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "Drafted while Partition refugees flooded Delhi and 565 princely states hung in the balance, how did 299 deliberators forge one of the 20th century's most durable democratic charters?",
                overviewSummary = "Across 165 days of public debate over nearly three years, the Constituent Assembly—guided by B.N. Rau's comparative drafts, Dr. Ambedkar's Drafting Committee, and 15 women framers—wove Granville Austin's 'seamless web' uniting national integrity, democracy, and social revolution.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_asm_1",
                        chapterLabel = "CHAPTER I · THE HALL OF DEBATE",
                        heading = "299 Minds, 165 Days, Zero Closed Doors",
                        dateStamp = "9 Dec 1946 – 26 Nov 1949",
                        narrative = "Formed under the 1946 Cabinet Mission Plan, the Constituent Assembly first met on December 9, 1946, with Dr. Rajendra Prasad soon elected its permanent President. After Partition shrank membership from 389 to 299, delegates worked for 2 years, 11 months, and 18 days—scrutinizing 7,635 tabled amendments and debating 2,473 on the floor. Crucially, the Assembly operated by consensus and public persuasion: press galleries stayed open, and minority voices like Begum Aizaz Rasul, Jaipal Singh Munda, and Dakshayani Velayudhan spoke directly into the record.",
                        primarySourceQuote = "I have come here to represent the most ancient people of India... You cannot teach democracy to the tribal people; you have to learn democratic ways from them.",
                        primarySourceAuthor = "Jaipal Singh Munda · Constituent Assembly Debates, Vol. I (19 Dec 1946)",
                        globalContextNote = "Whereas the 1787 Philadelphia Convention locked its windows and met in strict secrecy, India's Constituent Assembly published daily verbatim debates for citizens and newspapers to critique.",
                        proScholarNote = "Constitutional Adviser Sir B. N. Rau—a jurist who later served on the International Court of Justice—traveled to the US, UK, Ireland, and Canada to prepare the 243-clause Initial Draft before Ambedkar's seven-member Drafting Committee refined it.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        mythBust = Pair(
                            "India's Constitution is just a copy-paste of British and American laws.",
                            "Constituent Assembly Debates prove deliberate structural adaptation—combining British parliamentary accountability with American-style judicial review, Irish social directives, and Canadian union-tilted federalism."
                        ),
                        plainEnglishTakeaway = "India's framers didn't blindly copy foreign charters—they debated every clause in public and adapted tools to Indian realities."
                    ),
                    StoryCard(
                        id = "pol_c_asm_2",
                        chapterLabel = "CHAPTER II · THE ARCHITECTS",
                        heading = "Dr. Ambedkar's Drafting Committee and Consensus",
                        dateStamp = "29 Aug 1947 – 1949",
                        narrative = "On August 29, 1947, the Assembly appointed a seven-member Drafting Committee chaired by Dr. B. R. Ambedkar alongside jurists Alladi Krishnaswami Ayyar, N. Gopalaswami Ayyangar, K. M. Munshi, Syed Mohammad Saadullah, B. L. Mitter (succeeded by N. Madhava Rau), and D. P. Khaitan (succeeded by T. T. Krishnamachari). Despite being a fierce critic of Congress for decades, Ambedkar was invited to lead the drafting because Nehru and Patel wanted unmatched legal mastery—and his razor-sharp floor replies shaped almost every clause.",
                        primarySourceQuote = "The Assembly has not merely produced a legal document; it has chosen the path of constitutional method to achieve our social and economic objectives.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. XI (25 Nov 1949)",
                        globalContextNote = "Post-apartheid South Africa's 1994–96 Constitutional Assembly drew heavily on India's inclusive, consensus-driven committee model to bridge deep historical divides.",
                        proScholarNote = "T. T. Krishnamachari famously remarked in CAD Vol. VII that owing to illness, absence, and other duties among members, the burden of drafting fell overwhelmingly on Dr. Ambedkar's shoulders—earning him recognition as Chief Architect.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "Putting a lifelong critic and Dalit jurist at the helm of the Drafting Committee turned the Constitution into a charter of inclusion."
                    ),
                    StoryCard(
                        id = "pol_c_asm_3",
                        chapterLabel = "CHAPTER III · THE SEAMLESS WEB",
                        heading = "Granville Austin's Three Strands",
                        dateStamp = "26 Nov 1949",
                        narrative = "Historian Granville Austin famously described India's Constitution as a 'seamless web' woven from three interdependent strands: national unity and integrity, representative democracy, and a sweeping social revolution to end caste hierarchy and poverty. Pull any single strand too hard, and the fabric tears. Focus only on unity without democracy, and you get authoritarianism; protect liberty without social uplift, and formal votes leave millions trapped in feudal subordination. Every constitutional debate since 1950 is a negotiation among these three strands.",
                        globalContextNote = "Unlike the 18th-century US charter, which largely left existing social hierarchies intact at founding, India's 1950 charter explicitly launched a constitutional social revolution from day one.",
                        proScholarNote = "Austin's triad—Unity, Democracy, Social Revolution—maps directly onto the Constitution's structure: Part I & XI (Union), Part V–VI & XV (Parliamentary Democracy & Elections), and Part III–IV (Rights & Social Justice).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "India's Constitution tries to balance three goals at once: keeping the nation united, keeping it democratic, and lifting citizens out of inequality."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_asm_1",
                        prompt = "Sequence the drafting timeline of the Constitution of India.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_asm_o1", "Constituent Assembly holds its first sitting in New Delhi", "9 Dec 1946"),
                            ChronologyEventItem("pol_asm_o2", "Drafting Committee appointed with Dr. B. R. Ambedkar as Chair", "29 Aug 1947"),
                            ChronologyEventItem("pol_asm_o3", "Assembly adopts and signs the final Constitution", "26 Nov 1949")
                        ),
                        historianExplanation = "Nearly three years of exhaustive, open deliberation bridged the turmoil of 1946–47 to constitutional adoption."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_asm_2",
                        prompt = "Match each Constituent Assembly figure or framework with their contribution.",
                        pairs = listOf(
                            ConceptPair("pol_asm_m1", "Sir B. N. Rau", "Constitutional Adviser who prepared the comparative initial draft"),
                            ConceptPair("pol_asm_m2", "Dr. B. R. Ambedkar", "Chair of the seven-member Drafting Committee"),
                            ConceptPair("pol_asm_m3", "Granville Austin's Seamless Web", "Interlocking strands of Unity, Democracy, and Social Revolution")
                        ),
                        historianExplanation = "Comparative legal scholarship, visionary drafting, and consensus politics fused inside the Assembly."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_asm_3",
                        prompt = "Why does Granville Austin argue that India's Constituent Assembly pursued 'accommodation' rather than simple majority rule?",
                        excerpt = "Rather than ramming through partisan drafts on 51% votes, leaders like Nehru, Patel, Prasad, and Ambedkar repeatedly deferred contentious clauses until compromise language satisfied diverse regions and minorities.",
                        options = listOf(
                            "British parliamentary law forbade the Constituent Assembly from ever taking recorded roll-call votes",
                            "Because the Constitution had to command enduring legitimacy across linguistic, religious, and princely divides, broad consensus mattered more than narrow voting wins",
                            "Congress held fewer than half the seats in the Assembly after Partition and needed opposition coalitions to pass every clause",
                            "Accommodative drafting allowed provinces to opt out of Fundamental Rights whenever local assemblies disagreed"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Broad consensus—Austin's 'decision-making by accommodation'—gave the 1950 Constitution deep cross-community legitimacy.",
                        distractorNudges = mapOf(
                            0 to "The Assembly was sovereign and could vote on amendments whenever needed—it chose consensus by political wisdom, not British compulsion.",
                            2 to "Congress held an overwhelming majority after Partition, yet still deliberately recruited non-Congress jurists like Ambedkar and sought consensus.",
                            3 to "Fundamental Rights applied uniformly across the Union; accommodation worked through careful drafting, not opt-outs from rights."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("The Indian Constitution: Cornerstone of a Nation", "Granville Austin", "The definitive narrative of the Constituent Assembly and its 'seamless web'."),
                    HistorianSource("Constituent Assembly Debates (Volumes I–XII)", "Lok Sabha Secretariat", "Verbatim primary transcripts of every speech and amendment from 1946 to 1949.")
                )
            ),
            HistoryLesson(
                id = "pol_m1_preamble",
                eraId = "pol_mod1",
                orderInEra = 3,
                title = "Decoding the Preamble",
                subtitle = "Sovereign, Secular, Democratic Republic—and the Berubari vs. Kesavananda Bharati turn",
                region = "Preamble & Philosophy",
                dateLabel = "1946 – 1976",
                readMinutes = 6,
                xpReward = 135,
                hookQuestion = "Is the Preamble merely an inspiring poem printed on Page One—or is it a legally enforceable compass that even Parliament cannot erase?",
                overviewSummary = "Rooted in Nehru's 1946 Objectives Resolution, the Preamble anchors sovereignty in 'We, the People of India' and defines the Republic's moral horizon—evolving in judicial doctrine from Berubari (1960) to Kesavananda Bharati (1973) and the 42nd Amendment (1976).",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_pre_1",
                        chapterLabel = "CHAPTER I · WE, THE PEOPLE",
                        heading = "Five Pillars of the Indian State",
                        dateStamp = "13 Dec 1946 – 26 Nov 1949",
                        narrative = "Opening with 'WE, THE PEOPLE OF INDIA,' the Preamble locates ultimate sovereignty neither in a monarch nor in Parliament, but in the citizenry itself. Its five defining adjectives specify the nature of the polity: Sovereign (no external master), Socialist (reducing stark inequality through democratic means), Secular (equal respect and freedom for all faiths and non-belief), Democratic (accountable elected rule), and Republic (an elected head of state rather than a hereditary crown). Every word carries a precise constitutional weight.",
                        primarySourceQuote = "WE, THE PEOPLE OF INDIA, having solemnly resolved to constitute India into a SOVEREIGN SOCIALIST SECULAR DEMOCRATIC REPUBLIC...",
                        primarySourceAuthor = "Preamble to the Constitution of India (adopted 26 Nov 1949; amended 1976)",
                        globalContextNote = "The US Preamble begins 'We the People' to establish popular sovereignty; France's 1958 Constitution emphasizes 'Liberty, Equality, Fraternity'—three ideals India's framers consciously paired with Justice.",
                        proScholarNote = "The Preamble grew directly out of Jawaharlal Nehru's Objectives Resolution (moved 13 Dec 1946, adopted 22 Jan 1947). Note that 'Socialist', 'Secular', and 'Integrity' were added once—by the 42nd Constitutional Amendment Act, 1976.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "India only became a secular country in 1976 when the word 'Secular' was inserted into the Preamble.",
                            "Articles 15, 25–28 already embedded equal religious freedom and non-discrimination in 1950; as S. R. Bommai (1994) confirmed, the 42nd Amendment merely made an existing Basic Structure principle explicit."
                        ),
                        plainEnglishTakeaway = "The Preamble is the Constitution's one-page identity card: power comes from the people, and the state must stay free, equal, and secular."
                    ),
                    StoryCard(
                        id = "pol_c_pre_2",
                        chapterLabel = "CHAPTER II · THE TRINITY",
                        heading = "Justice, Liberty, Equality & Fraternity",
                        dateStamp = "25 Nov 1949",
                        narrative = "Next, the Preamble states the Republic's four objectives: Justice (social, economic, and political), Liberty (of thought, expression, belief, faith, and worship), Equality (of status and opportunity), and Fraternity (assuring the dignity of the individual and the unity and integrity of the Nation). Dr. Ambedkar warned that Liberty, Equality, and Fraternity form an inseparable union of trinity: liberty without equality produces the supremacy of the few over the many, while equality without liberty kills individual initiative—and without fraternity, neither lasts.",
                        primarySourceQuote = "Liberty cannot be divorced from equality, equality cannot be divorced from liberty. Nor can liberty and equality be divorced from fraternity.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Closing Speech (25 Nov 1949)",
                        globalContextNote = "While the 1789 French Revolution popularized 'Liberty, Equality, Fraternity,' India's framers deliberately placed 'Justice—social, economic, and political' first, reflecting the 1917–1940s era of welfare constitutionalism.",
                        proScholarNote = "Notice how Fraternity links two ideals together: 'the dignity of the individual' AND 'the unity and integrity of the Nation'—meaning national unity cannot be purchased by trampling individual dignity.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Ambedkar's insight: Liberty, Equality, and Fraternity are a three-legged stool—remove any one leg and democracy tips over."
                    ),
                    StoryCard(
                        id = "pol_c_pre_3",
                        chapterLabel = "CHAPTER III · LEGAL STATUS",
                        heading = "Berubari (1960) to Kesavananda Bharati (1973)",
                        dateStamp = "1960 – 1973",
                        narrative = "For over a decade, judges argued whether the Preamble was legally part of the Constitution. In In Re Berubari Union (1960), the Supreme Court said the Preamble was a 'key to the minds of the makers'—useful for interpreting vague clauses, yet NOT strictly part of the Constitution. Thirteen years later, in the historic 13-judge Kesavananda Bharati v. State of Kerala (1973) verdict, the Court reversed course: the Preamble IS an integral part of the Constitution, can be amended under Article 368, yet its core ideals belong to the untouchable Basic Structure.",
                        globalContextNote = "Similarly, France's Constitutional Council turned the 1789 Declaration referenced in its Preamble into binding constitutional law in its famous 1971 Freedom of Association ruling.",
                        proScholarNote = "Though the Preamble itself is neither a standalone source of legislative power nor a direct prohibition, LIC of India v. Consumer Education & Research Centre (1995) reaffirmed it as an integral interpretive compass alongside Kesavananda Bharati.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Today the Preamble is legally part of the Constitution—not a standalone court claim, but the guiding lens for reading every Article."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_pre_1",
                        prompt = "Order the key milestones in the evolution of India's Preamble.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_pre_o1", "Nehru moves the Objectives Resolution in the Assembly", "13 Dec 1946"),
                            ChronologyEventItem("pol_pre_o2", "Berubari Union opinion holds Preamble is not part of the charter", "1960"),
                            ChronologyEventItem("pol_pre_o3", "Kesavananda Bharati holds Preamble is integral & anchors Basic Structure", "1973"),
                            ChronologyEventItem("pol_pre_o4", "42nd Amendment inserts 'Socialist', 'Secular' & 'Integrity'", "1976")
                        ),
                        historianExplanation = "Judicial doctrine gradually elevated the Preamble from an interpretive preface into the philosophical core of the Basic Structure."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_pre_2",
                        prompt = "Match each Preamble principle with its precise constitutional meaning.",
                        pairs = listOf(
                            ConceptPair("pol_pre_m1", "Republic", "Head of State is elected rather than a hereditary monarch"),
                            ConceptPair("pol_pre_m2", "Sovereign", "Independent authority free from external legal subordination"),
                            ConceptPair("pol_pre_m3", "Fraternity", "Shared civic solidarity protecting individual dignity & unity")
                        ),
                        historianExplanation = "Each adjective in the Preamble translates a political principle into an institutional commitment."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_pre_3",
                        prompt = "What precise shift did Kesavananda Bharati (1973) introduce regarding the Preamble compared to Berubari Union (1960)?",
                        excerpt = "Chief Justice Sikri held that the Constitution should be read and interpreted in the light of the grand and noble vision expressed in the Preamble.",
                        options = listOf(
                            "It ruled that the Preamble can directly strike down ordinary Acts of Parliament even when no specific Article is violated",
                            "It ruled that the Preamble can never be amended under any circumstance, nullifying the 42nd Amendment in advance",
                            "It recognized the Preamble as an integral part of the Constitution—amendable under Article 368 only so long as its Basic Structure elements remain intact",
                            "It downgraded the Preamble to a ceremonial introduction with no interpretive value in Supreme Court cases"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Kesavananda Bharati integrated the Preamble into the Constitution while shielding its foundational values through the Basic Structure doctrine.",
                        distractorNudges = mapOf(
                            0 to "The Preamble is a vital interpretive compass, not an independent source of enforceable prohibitions separate from the Constitution's Articles.",
                            1 to "Kesavananda actually confirmed the Preamble CAN be amended under Art. 368—which is how the 1976 42nd Amendment stood—provided Basic Structure is preserved.",
                            3 to "That describes the opposite of Kesavananda—even Berubari (1960) treated it as an interpretive key, and Kesavananda elevated it further."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Kesavananda Bharati v. State of Kerala (1973) 4 SCC 225", "Supreme Court of India", "Landmark 13-judge judgment establishing the Preamble's integral status and Basic Structure."),
                    HistorianSource("Shorter Constitution of India", "Durga Das Basu", "Detailed case-by-case treatise on the Preamble and constitutional interpretation.")
                )
            ),
            HistoryLesson(
                id = "pol_m1_citizenship_union",
                eraId = "pol_mod1",
                orderInEra = 4,
                title = "Union of States & The Idea of Citizenship",
                subtitle = "Article 1's 'Union of States', Article 3's internal map-making power, and single citizenship",
                region = "Union, States & Citizenship",
                dateLabel = "Articles 1 – 11",
                readMinutes = 7,
                xpReward = 140,
                hookQuestion = "Why does Article 1 deliberately avoid the word 'Federation'—and how can India's Parliament redraw state borders with a simple majority when the US Congress cannot?",
                overviewSummary = "Article 1 declares India a 'Union of States'—an indestructible union forged without a state-level right of secession—while Article 3 empowers flexible internal state reorganization and Part II establishes single national citizenship to build one common civic identity.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_uni_1",
                        chapterLabel = "CHAPTER I · ARTICLE 1",
                        heading = "Why 'Union of States' Instead of 'Federation'?",
                        dateStamp = "Article 1 · 1948–1950",
                        narrative = "Article 1 opens with a famous sentence: 'India, that is Bharat, shall be a Union of States.' Even though India's structure is federal—dividing powers between Union and state governments—Dr. Ambedkar carefully explained why the Drafting Committee rejected the word 'Federation.' First, unlike the United States, the Indian Union was not created by an agreement among pre-existing sovereign states. Second, because it was not born from a voluntary pact, no state possesses a legal right to secede. India is, in short, an 'indestructible Union of destructible states.'",
                        primarySourceQuote = "Though the country and the people may be divided into different States for convenience of administration, the country is one integral whole.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. VII (4 Nov 1948)",
                        globalContextNote = "The United States is an 'indestructible Union of indestructible states' (Texas v. White, 1869): Congress cannot split or merge a state without that state legislature's own consent.",
                        proScholarNote = "Constitutional scholar K. C. Wheare famously termed India 'quasi-federal'—federal in normal operation yet unitary-tilted in emergencies and territorial reorganization. Notice also that Article 1(3) distinguishes 'Territory of India' (wider, including Union Territories) from 'Union of States.'",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Because India is called a 'Union of States,' Indian states are mere administrative municipalities with no constitutional autonomy.",
                            "State legislatures hold exclusive constitutional lawmaking domains under List II of the Seventh Schedule, and S. R. Bommai (1994) affirmed federalism as part of the Basic Structure."
                        ),
                        plainEnglishTakeaway = "Calling India a 'Union of States' means states have real constitutional power, but zero right to break away."
                    ),
                    StoryCard(
                        id = "pol_c_uni_2",
                        chapterLabel = "CHAPTER II · ARTICLE 3",
                        heading = "Redrawing the Internal Map Without Breaking the Union",
                        dateStamp = "Articles 2 – 4 · 1956 – Present",
                        narrative = "In 1950, India's map was a patchwork left over from British provinces and 565 princely realms. Article 3 gave Parliament an extraordinary safety valve: by ordinary simple majority (after Presidential recommendation and consulting the affected state's legislature, whose view is NOT binding), Parliament can form new states, merge territories, or alter boundaries and names. Crucially, Article 4 clarifies such laws are NOT constitutional amendments under Article 368. That flexibility enabled the 1956 linguistic reorganization and newer states like Uttarakhand, Jharkhand, Chhattisgarh, and Telangana.",
                        primarySourceQuote = "Parliament may by law form a new State by separation of territory from any State or by uniting two or more States.",
                        primarySourceAuthor = "Article 3(a), Constitution of India (1950)",
                        globalContextNote = "Canada and Australia require complex constitutional consent to redraw provincial borders; India's Article 3 flexibility defused linguistic tensions before they hardened into separatism.",
                        proScholarNote = "Key nuance from Berubari Union (1960): Article 3 only covers INTERNAL reorganization—ceding Indian territory to a foreign country requires a formal Article 368 constitutional amendment (as done in the 100th Amendment, 2015, for the India–Bangladesh Land Boundary Agreement).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Article 3 lets Parliament adjust state borders cleanly—helping India accommodate regional identities without fracturing the country."
                    ),
                    StoryCard(
                        id = "pol_c_uni_3",
                        chapterLabel = "CHAPTER III · SINGLE CITIZENSHIP",
                        heading = "One Civic Passport From Kashmir to Kanyakumari",
                        dateStamp = "Articles 5 – 11 · 1950 & 1955",
                        narrative = "An American is simultaneously a citizen of the United States AND a citizen of California or Texas—historically enabling states to grant uneven privileges. India's framers deliberately rejected dual federal-state citizenship. Part II (Articles 5–11) established single Indian citizenship, leaving Parliament under Article 11 to pass the comprehensive Citizenship Act, 1955 (governing birth, descent, registration, naturalization, and incorporation of territory). Whether born in Assam, Kerala, or Gujarat, every citizen enjoys equal civil and political rights across the entire Republic.",
                        globalContextNote = "Like the UK and Canada—and unlike the US and Switzerland—India combines federal state governments with a single unified national citizenship.",
                        proScholarNote = "Articles 5–8 solved the urgent 1950 question of who became a citizen at commencement amidst Partition migrations, while Article 9 terminates Indian citizenship upon voluntary acquisition of a foreign citizenship (OCI cards confer lifelong residency privileges, not dual political citizenship).",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Single citizenship ensures a resident of any Indian state has the exact same rights to move, work, and vote anywhere in India."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_uni_1",
                        prompt = "Sequence these territorial and citizenship milestones of the Republic.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_uni_o1", "Part II (Articles 5–11) establishes commencement citizenship", "26 Jan 1950"),
                            ChronologyEventItem("pol_uni_o2", "Parliament enacts the comprehensive Citizenship Act under Art. 11", "1955"),
                            ChronologyEventItem("pol_uni_o3", "States Reorganisation Act redraws India's map via Article 3", "1956"),
                            ChronologyEventItem("pol_uni_o4", "100th Amendment ratifies India–Bangladesh Land Boundary Agreement", "2015")
                        ),
                        historianExplanation = "Flexible internal reorganization and unified citizenship worked together to stabilize India's post-Partition geography."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_uni_2",
                        prompt = "Match each constitutional provision with its exact rule.",
                        pairs = listOf(
                            ConceptPair("pol_uni_m1", "Article 1", "Names 'India, that is Bharat' an indestructible Union of States"),
                            ConceptPair("pol_uni_m2", "Article 3", "Allows Parliament to redraw internal state borders by simple majority"),
                            ConceptPair("pol_uni_m3", "Article 11", "Empowers Parliament to regulate acquisition & termination of citizenship")
                        ),
                        historianExplanation = "Distinguishing Article 3 internal adjustments from Article 368 cessions is a classic test of constitutional literacy."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_uni_3",
                        prompt = "In In Re Berubari Union (1960), what crucial constitutional boundary did the Supreme Court draw around Parliament's Article 3 power?",
                        excerpt = "Article 3 empowers Parliament to diminish the area of any State internally, yet it does not authorize ceding Indian territory to a foreign state by simple legislative majority.",
                        options = listOf(
                            "Parliament must secure unanimous approval from all state assemblies before creating any new internal state",
                            "Ceding sovereign Indian territory to a foreign country cannot be done under Article 3 alone; it requires a formal constitutional amendment under Article 368",
                            "Parliament may neither alter internal state boundaries nor exchange foreign enclaves without a national referendum",
                            "Article 3 applies only to Union Territories and never to full linguistic states"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Simple-majority laws under Article 3 govern internal borders; ceding territory to another nation demands the higher threshold of Article 368.",
                        distractorNudges = mapOf(
                            0 to "For internal state creation, Parliament only consults the affected state legislature and is not bound by its view—no unanimous approval is required.",
                            2 to "India's Constitution does not require a national referendum; it requires an Article 368 special-majority amendment for external cession.",
                            3 to "Article 3 explicitly covers full states—it was used to form Andhra, Maharashtra, Gujarat, and Telangana."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Constituent Assembly Debates, Vol. VII", "Dr. B. R. Ambedkar", "Classic explanation of 'Union of States' vs. 'Federation' on 4 November 1948."),
                    HistorianSource("The Oxford Handbook of the Indian Constitution", "Sujit Choudhry, Madhav Khosla & Pratap Bhanu Mehta", "Scholarly essays on asymmetric federalism, Article 3, and citizenship.")
                )
            )
        )
    )

    val module2 = HistoricalEra(
        id = "pol_mod2",
        romanNumeral = "II",
        orderIndex = 2,
        title = "Rights, Writs & Constitutional Conscience",
        subtitle = "Equality, reasonable restrictions, Article 21's revolution, the Five Writs, and Part III vs. Part IV",
        dateRange = "Articles 12 – 51A",
        bannerResId = null,
        artifactName = "Article 32 Writ Seal of the Supreme Court",
        artifactOrigin = "New Delhi · 28 Jan 1950",
        artifactDescription = "Inscribed with 'Yato Dharmastato Jayah' (Where there is Dharma, there is Victory), the Supreme Court's writ jurisdiction empowers any citizen to challenge unlawful state action directly.",
        lessons = listOf(
            HistoryLesson(
                id = "pol_m2_equality_freedom",
                eraId = "pol_mod2",
                orderInEra = 1,
                title = "Equality & Reasonable Restrictions",
                subtitle = "Articles 14–19: Rule of Law vs. Equal Protection, substantive equality, and bounded free speech",
                region = "Fundamental Rights & Courts",
                dateLabel = "Articles 14 – 19",
                readMinutes = 7,
                xpReward = 135,
                hookQuestion = "If Article 14 promises every person 'equality before the law,' why does the Constitution allow targeted reservations—and why isn't free speech under Article 19(1)(a) absolute?",
                overviewSummary = "Part III opens with a sophisticated vision of equality (Articles 14–18) pairing British Rule of Law with American Equal Protection and substantive social uplift, followed by Article 19's six civic freedoms calibrated by explicit, judicially reviewable 'reasonable restrictions.'",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_eq_1",
                        chapterLabel = "CHAPTER I · TWO HALVES OF ARTICLE 14",
                        heading = "Rule of Law Meets Substantive Equality",
                        dateStamp = "Articles 14 – 18 · 1950",
                        narrative = "Article 14 fuses two distinct legal traditions in a single sentence: 'equality before the law' (A. V. Dicey's British negative rule that no official stands above the law) and 'equal protection of the laws' (from the US 14th Amendment, demanding that equals be treated equally and unequals not be forced through identical hurdles). Treating a first-generation learner from a marginalized village identically to a billionaire's heir isn't fairness—it freezes inequality. That is why Articles 15 and 16 authorize affirmative uplift alongside Article 17's historic abolition of untouchability.",
                        primarySourceQuote = "The State shall not deny to any person equality before the law or the equal protection of the laws within the territory of India.",
                        primarySourceAuthor = "Article 14, Constitution of India (1950)",
                        globalContextNote = "Notice Article 14 protects 'any person' (including non-citizens), whereas Article 19's political freedoms protect 'all citizens'—a careful distinction shared with Germany's Basic Law.",
                        proScholarNote = "Early courts applied the 'intelligible differentia + rational nexus' test (State of West Bengal v. Anwar Ali Sarkar, 1952); E. P. Royappa (1974) expanded Article 14 further, holding that 'arbitrariness is the sworn enemy of equality'—reinforced in Shayara Bano (2017) via 'manifest arbitrariness.'",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Affirmative action and reservations under Articles 15–16 are exceptions that contradict the Right to Equality.",
                            "In State of Kerala v. N. M. Thomas (1976) and Indra Sawhney (1992), the Supreme Court held that affirmative measures are a facet OF substantive equality—not a contradiction to it."
                        ),
                        plainEnglishTakeaway = "True equality doesn't mean blind sameness; it means zero arbitrary privilege AND fair pathways for those held back by history."
                    ),
                    StoryCard(
                        id = "pol_c_eq_2",
                        chapterLabel = "CHAPTER II · ARTICLE 19",
                        heading = "Six Freedoms and the Discipline of Reasonable Restrictions",
                        dateStamp = "Article 19(1)–(6) · 1950 & 1951",
                        narrative = "Article 19(1) guarantees Indian citizens six core democratic liberties: speech and expression, peaceful assembly, forming associations, free movement, residence anywhere in India, and choosing any profession. Unlike the US First Amendment—which looks absolute on paper and relies on judges to invent unwritten limits—India's framers listed exact, exhaustive grounds for 'reasonable restrictions' right inside Article 19(2) to 19(6): sovereignty, security of the State, public order, decency, contempt of court, defamation, and incitement to an offense.",
                        primarySourceQuote = "Freedom of speech and of the press lay at the foundation of all democratic organisations, for without free political discussion no public education is possible.",
                        primarySourceAuthor = "Justice Patanjali Sastri · Romesh Thappar v. State of Madras (1950)",
                        globalContextNote = "Germany's Basic Law and the European Convention on Human Rights likewise spell out explicit, proportionate restriction clauses rather than pretending rights never collide.",
                        proScholarNote = "When Romesh Thappar (1950) struck down a press ban because 'public safety' wasn't in the original Art. 19(2), Parliament enacted the First Amendment (1951)—adding 'public order', 'friendly relations with foreign states', and crucially inserting the word 'reasonable' so courts can strike down disproportionate curbs.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Article 19 limits the limits: government cannot invent random excuses to censor speech—it must fit an exact listed ground AND prove reasonableness in court."
                    ),
                    StoryCard(
                        id = "pol_c_eq_3",
                        chapterLabel = "CHAPTER III · THE MODERN TEST",
                        heading = "Shreya Singhal (2015): Speech in the Digital Age",
                        dateStamp = "24 Mar 2015",
                        narrative = "How do courts tell legitimate speech apart from dangerous incitement? In Shreya Singhal v. Union of India (2015), the Supreme Court struck down Section 66A of the Information Technology Act, which had jailed citizens over 'annoying' or 'inconvenient' online posts. Drawing a crystal-clear line between three concepts—discussion, advocacy, and incitement—the Court ruled that government may step in ONLY when speech crosses into direct incitement to disorder, never because an idea feels unpopular or offensive to officials.",
                        globalContextNote = "Shreya Singhal echoed the US Supreme Court's Brandenburg v. Ohio (1969) 'imminent lawless action' standard while anchoring it squarely in India's Article 19(2) text.",
                        proScholarNote = "Justice Rohinton Nariman's judgment applied the doctrine of 'chilling effect' and vagueness: overbroad criminal speech statutes violate Article 19(1)(a) even if authorities promise to apply them selectively.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Discussion and even unpopular advocacy are protected free speech; only direct incitement or narrow listed harms can be restricted."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_eq_1",
                        prompt = "Sequence these landmark developments in Indian equality and free speech law.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_eq_o1", "Romesh Thappar strikes down Madras press ban under Art. 19", "1950"),
                            ChronologyEventItem("pol_eq_o2", "First Amendment inserts 'public order' & 'reasonable' in Art. 19(2)", "1951"),
                            ChronologyEventItem("pol_eq_o3", "E. P. Royappa declares arbitrariness the antithesis of Art. 14", "1974"),
                            ChronologyEventItem("pol_eq_o4", "Shreya Singhal strikes down Sec. 66A IT Act protecting online speech", "2015")
                        ),
                        historianExplanation = "Across seven decades, courts sharpened both equality and free-speech doctrines against arbitrary state power."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_eq_2",
                        prompt = "Pair each constitutional concept with its governing Article or ruling.",
                        pairs = listOf(
                            ConceptPair("pol_eq_m1", "Article 17", "Abolishes untouchability and forbids its practice in any form"),
                            ConceptPair("pol_eq_m2", "Article 19(2)", "Lists exhaustive, judicially reviewable grounds restricting speech"),
                            ConceptPair("pol_eq_m3", "Shreya Singhal (2015)", "Distinguished discussion & advocacy from punishable incitement")
                        ),
                        historianExplanation = "Knowing both the constitutional text and key Supreme Court tests turns slogans into juristic reasoning."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_eq_3",
                        prompt = "Why did inserting the single word 'reasonable' into Article 19(2) via the First Amendment (1951) become a crucial shield for citizens?",
                        excerpt = "Even while widening restriction grounds to include 'public order,' Parliament qualified every curb under Article 19(2) with the word 'reasonable.'",
                        options = listOf(
                            "It authorized police officers to define reasonableness on the spot without waiting for judicial review",
                            "It empowered independent courts to evaluate whether a state restriction is proportionate and narrowly tailored rather than accepting Parliament's word blindly",
                            "It transferred all free-speech disputes out of High Courts directly to the Election Commission",
                            "It exempted emergency ordinances from ever having to show any connection to public order"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Because 'reasonable' is an objective legal standard, courts can strike down overbroad or disproportionate speech curbs.",
                        distractorNudges = mapOf(
                            0 to "Reasonableness is judged objectively by constitutional courts—never left to unchecked executive discretion.",
                            2 to "The Election Commission supervises polls; enforcing Fundamental Rights belongs to High Courts (Art. 226) and the Supreme Court (Art. 32).",
                            3 to "Reasonable restrictions require a direct, proximate nexus to a listed Art. 19(2) ground, as later enforced in Superintendent, Central Prison v. Ram Manohar Lohia (1960)."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Offend, Shock, or Disturb: Free Speech under the Indian Constitution", "Gautam Bhatia", "Crisp analysis of Romesh Thappar, the First Amendment, and Shreya Singhal."),
                    HistorianSource("Constitutional Law of India", "H. M. Seervai", "Classic doctrinal commentary on Articles 14–19 and equal protection.")
                )
            ),
            HistoryLesson(
                id = "pol_m2_life_liberty",
                eraId = "pol_mod2",
                orderInEra = 2,
                title = "Article 21: From Procedure to Dignity",
                subtitle = "The transformation from A.K. Gopalan (1950) to Maneka Gandhi (1978) and Puttaswamy (2017)",
                region = "Supreme Court & Writs",
                dateLabel = "1950 – 2017",
                readMinutes = 7,
                xpReward = 140,
                hookQuestion = "How did a single 22-word sentence in Article 21 grow from a narrow technical clause into India's most powerful guardian of privacy, clean air, and human dignity?",
                overviewSummary = "Originally read narrowly in A. K. Gopalan (1950) as deferring to any validly passed statute, Article 21 underwent a constitutional revolution in Maneka Gandhi (1978)—importing fair, just, and reasonable due process and culminating in the 9-judge Puttaswamy (2017) Right to Privacy verdict.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_a21_1",
                        chapterLabel = "CHAPTER I · THE NARROW START",
                        heading = "A. K. Gopalan (1950): 'Procedure Established by Law'",
                        dateStamp = "19 May 1950",
                        narrative = "Article 21 reads with stark simplicity: 'No person shall be deprived of his life or personal liberty except according to procedure established by law.' Notice the framers borrowed 'procedure established by law' from Japan's 1946 Constitution—deliberately avoiding America's 'due process' out of fear judges might block land reforms. Months into the Republic, in A. K. Gopalan v. State of Madras (1950), a divided Supreme Court read those words literally: as long as Parliament passed a law following legislative procedure, courts would not ask whether the detention law itself was fair!",
                        primarySourceQuote = "No person shall be deprived of his life or personal liberty except according to procedure established by law.",
                        primarySourceAuthor = "Article 21, Constitution of India (1950)",
                        globalContextNote = "During the 1930s 'Lochner era,' US judges used substantive due process to strike down minimum-wage laws; US Justice Felix Frankfurter personally advised B. N. Rau against including 'due process' in India's draft.",
                        proScholarNote = "Justice Fazl Ali wrote a prophetic lone dissent in A. K. Gopalan (1950), arguing that Articles 19 and 21 are intertwined and 'procedure' must imply natural justice—a dissent that became binding law 28 years later.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        mythBust = Pair(
                            "The Indian Constitution never had any concept of 'due process' because the words don't appear in Article 21.",
                            "After Maneka Gandhi (1978), Supreme Court jurisprudence permanently imported substantive fairness—requiring every Article 21 law to be 'fair, just, and reasonable,' effectively establishing due process."
                        ),
                        plainEnglishTakeaway = "In 1950, Article 21 only checked whether officials followed a written rule—even if the rule itself was harsh."
                    ),
                    StoryCard(
                        id = "pol_c_a21_2",
                        chapterLabel = "CHAPTER II · THE 1978 PIVOT",
                        heading = "Maneka Gandhi (1978) and the Golden Triangle",
                        dateStamp = "25 Jan 1978",
                        narrative = "After the dark experience of the 1975–77 Emergency—when ADM Jabalpur (1976) infamously suspended Habeas Corpus—the Supreme Court rebuilt India's liberty shield in Maneka Gandhi v. Union of India (1978). Challenging the sudden impounding of her passport without a hearing, Maneka Gandhi's case led a 7-judge bench to overturn Gopalan's silo approach. Articles 14, 19, and 21 form an interconnected 'Golden Triangle': any procedure restricting life or liberty MUST be 'right, just, and fair—not fanciful, oppressive, or arbitrary.'",
                        primarySourceQuote = "The procedure cannot be arbitrary, unfair or unreasonable... It must answer the test of reasonableness under Article 14 and Article 19.",
                        primarySourceAuthor = "Justice P. N. Bhagwati · Maneka Gandhi v. Union of India (1978)",
                        globalContextNote = "Much like Germany's Federal Constitutional Court elevating 'human dignity' (Article 1 of the Basic Law) after Nazism, India's post-Emergency Court turned Article 21 into a fortress of dignity.",
                        proScholarNote = "Following Maneka Gandhi, courts read 'life' not as mere animal existence (echoing Munn v. Illinois), unlocking implied rights to livelihood (Olga Tellis, 1985), clean environment (Subhash Kumar, 1991), speedy trial (Hussainara Khatoon, 1979), and elementary education (later codified as Article 21A).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Maneka Gandhi linked Articles 14, 19, and 21 into one 'Golden Triangle': a law taking away liberty must be fair, not just formally passed."
                    ),
                    StoryCard(
                        id = "pol_c_a21_3",
                        chapterLabel = "CHAPTER III · PRIVACY & PROPORTIONALITY",
                        heading = "K. S. Puttaswamy (2017): Dignity in a Digital Republic",
                        dateStamp = "24 Aug 2017",
                        narrative = "Four decades later, a unanimous 9-judge bench in Justice K. S. Puttaswamy v. Union of India (2017) delivered a landmark 21st-century milestone: the Right to Privacy is an intrinsic part of life and personal liberty under Article 21—and explicitly buried ADM Jabalpur (1976) forever. Crucially, Puttaswamy gave courts a crisp four-step Proportionality Test for any state intrusion on rights: (1) backed by a valid law, (2) pursuing a legitimate state aim, (3) necessary and least intrusive, and (4) balanced against the harm to liberty.",
                        primarySourceQuote = "Life and personal liberty are inalienable to human existence... Privacy is the constitutional core of human dignity.",
                        primarySourceAuthor = "Justice D. Y. Chandrachud · K. S. Puttaswamy v. Union of India (2017)",
                        globalContextNote = "Puttaswamy's four-part proportionality test aligns Indian constitutional review with South Africa, Canada (R. v. Oakes), and the European Court of Human Rights.",
                        proScholarNote = "The Puttaswamy judgment also laid the doctrinal foundation for Navtej Singh Johar (2018) decriminalizing consensual adult same-sex relations—showing how Article 21 protects decisional autonomy alongside informational privacy.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Puttaswamy made privacy a fundamental right and gave judges a clear 4-step proportionality ruler to test surveillance or state overreach."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_a21_1",
                        prompt = "Trace the dramatic doctrinal evolution of Article 21.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_a21_o1", "A. K. Gopalan adopts literal 'procedure established by law'", "1950"),
                            ChronologyEventItem("pol_a21_o2", "ADM Jabalpur suspends Habeas Corpus during the Emergency", "1976"),
                            ChronologyEventItem("pol_a21_o3", "Maneka Gandhi unites Arts. 14, 19 & 21 in the Golden Triangle", "1978"),
                            ChronologyEventItem("pol_a21_o4", "9-judge Puttaswamy bench affirms Privacy & Proportionality", "2017")
                        ),
                        historianExplanation = "Article 21's arc shows how constitutional law learns from historical trauma to deepen safeguards for human dignity."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_a21_2",
                        prompt = "Match each Article 21 milestone with its constitutional principle.",
                        pairs = listOf(
                            ConceptPair("pol_a21_m1", "Golden Triangle", "Interlocking reading of Articles 14, 19, and 21"),
                            ConceptPair("pol_a21_m2", "Justice H. R. Khanna's Dissent", "Defended life & liberty during Emergency in ADM Jabalpur (1976)"),
                            ConceptPair("pol_a21_m3", "Puttaswamy (2017)", "Recognized Privacy as fundamental & set the Proportionality Test")
                        ),
                        historianExplanation = "Both bold dissents and 9-judge benches forged India's living jurisprudence of dignity."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_a21_3",
                        prompt = "Why was replacing A. K. Gopalan's silo reading with Maneka Gandhi's 'Golden Triangle' so decisive for citizen liberty?",
                        excerpt = "In Gopalan, Articles 19 and 21 lived in separate watertight compartments; in Maneka Gandhi, a law curtailing liberty had to satisfy Article 14's bar on arbitrariness AND Article 19's reasonableness.",
                        options = listOf(
                            "It transferred the power to issue passports from the executive branch directly to the Supreme Court",
                            "It ensured Parliament could no longer strip away liberty merely by passing a harsh statute in proper form—the law's substance and procedure both had to be fair and non-arbitrary",
                            "It abolished preventive detention laws permanently across every Indian state",
                            "It limited Article 21 protections exclusively to Indian citizens while excluding foreign residents"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Bridging Articles 14, 19, and 21 closed the loophole where a formally valid yet oppressive statute could escape judicial scrutiny.",
                        distractorNudges = mapOf(
                            0 to "Executive authorities still issue passports; Maneka Gandhi required fair hearing and non-arbitrary reasons before impounding one.",
                            2 to "Preventive detention still exists under Article 22, though now policed far more strictly under fair-procedure standards.",
                            3 to "Article 21 protects 'any person'—citizens and non-citizens alike—both before and after Maneka Gandhi."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Justice K. S. Puttaswamy v. Union of India (2017) 10 SCC 1", "Supreme Court of India", "Unanimous 9-judge benchmark on privacy, dignity, and proportionality."),
                    HistorianSource("Working a Democratic Constitution", "Granville Austin", "Rich constitutional history of Gopalan, ADM Jabalpur, and the post-1977 judicial renaissance.")
                )
            ),
            HistoryLesson(
                id = "pol_m2_writs_remedies",
                eraId = "pol_mod2",
                orderInEra = 3,
                title = "The Heart & Soul: Article 32 & The Five Writs",
                subtitle = "Why rights without remedies are paper promises—decoding Habeas Corpus to Quo Warranto",
                region = "Supreme Court & Writs",
                dateLabel = "Articles 32 & 226",
                readMinutes = 7,
                xpReward = 140,
                hookQuestion = "When asked to name the single most important Article in the entire Constitution, why didn't Dr. Ambedkar pick free speech or equality—but instead chose Article 32?",
                overviewSummary = "Rights without an enforceable courtroom remedy are mere paper declarations; Article 32 makes the right to approach the Supreme Court itself a Fundamental Right, arming constitutional courts (alongside High Courts under Article 226) with five precision writs.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_wrt_1",
                        chapterLabel = "CHAPTER I · THE REMEDY RIGHT",
                        heading = "Why Ambedkar Called Article 32 'Heart and Soul'",
                        dateStamp = "9 Dec 1948 · Article 32",
                        narrative = "Imagine a Constitution boasting glowing rights to speech, religion, and liberty—yet offering no court empowered to stop a police officer or minister who breaks them. That is why Article 32 is itself a Fundamental Right inside Part III! Any citizen whose Fundamental Right is violated may petition the Supreme Court directly, without climbing years of lower-court appeals. And High Courts hold an even broader writ power under Article 226—enforcing both Fundamental Rights and ordinary statutory legal rights.",
                        primarySourceQuote = "If I was asked to name any particular article in this Constitution as the most important—an article without which this Constitution would be a nullity—I could not refer to any other article except this one. It is the very soul of the Constitution and the very heart of it.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Debates, Vol. VII (9 Dec 1948)",
                        globalContextNote = "The ancient English common-law maxim 'Ubi jus ibi remedium' ('where there is a right, there must be a remedy') was elevated by India's framers into a guaranteed constitutional right—part of the Basic Structure (L. Chandra Kumar, 1997).",
                        proScholarNote = "Key exam & scholar distinction: Supreme Court jurisdiction under Article 32 is strictly for Fundamental Rights (and cannot be declined when proved), whereas High Court jurisdiction under Article 226 covers BOTH Fundamental Rights and 'any other purpose' (ordinary legal rights), making Art. 226 wider in territorial/subject scope!",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Because the Supreme Court is the highest court, its writ power under Article 32 is wider than a High Court's writ power under Article 226.",
                            "Actually, High Courts have a WIDER subject-matter writ jurisdiction under Article 226—they can issue writs for both Fundamental Rights AND ordinary statutory rights, whereas Article 32 is reserved for Fundamental Rights."
                        ),
                        plainEnglishTakeaway = "Article 32 turns rights from nice slogans into courtroom shields you can actually enforce."
                    ),
                    StoryCard(
                        id = "pol_c_wrt_2",
                        chapterLabel = "CHAPTER II · LIBERTY & DUTY",
                        heading = "Habeas Corpus & Mandamus",
                        dateStamp = "Prerogative Writs I–II",
                        narrative = "The first two writs protect personal freedom and compel public duty. Habeas Corpus ('to have the body') is liberty's ultimate emergency siren: if police or even a private person detains someone unlawfully, a court orders the detainee produced physically before a judge—and sets them free if no lawful basis exists. Mandamus ('we command') directs a public official, municipality, or lower tribunal to perform a mandatory legal duty they have wrongfully refused to carry out.",
                        globalContextNote = "Habeas Corpus traces back to medieval English law and the 1679 Habeas Corpus Act; the US Constitution (Art. I, Sec. 9) forbids suspending it except in rebellion or invasion.",
                        proScholarNote = "Precision limits: Habeas Corpus can be issued against BOTH public authorities and private individuals holding someone illegally; Mandamus, however, cannot be issued against private individuals (unless performing public statutory duties), the President, or state Governors in their personal official immunities (Art. 361).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Habeas Corpus frees someone unlawfully locked up; Mandamus orders a reluctant public official to do their legal job."
                    ),
                    StoryCard(
                        id = "pol_c_wrt_3",
                        chapterLabel = "CHAPTER III · CHECKING EXCESS POWER",
                        heading = "Prohibition, Certiorari & Quo Warranto",
                        dateStamp = "Prerogative Writs III–V",
                        narrative = "The final three writs keep tribunals and officeholders strictly inside their legal lanes. Prohibition ('to forbid') stops a lower court or tribunal MID-PROCEEDING from exceeding its jurisdiction—prevention before damage happens. Certiorari ('to be certified') steps in AFTER an order is passed, quashing a tribunal's unlawful decision for jurisdictional error or breach of natural justice. Finally, Quo Warranto ('by what authority?') asks an officeholder to prove their legal title to a public office—preventing unqualified usurpation.",
                        primarySourceQuote = "Prohibition prevents the unlawful assumption of jurisdiction before judgment; Certiorari cures it by quashing the order once made.",
                        primarySourceAuthor = "Supreme Court Doctrinal Principle · Hari Vishnu Kamath v. Ahmad Ishaque (1955)",
                        globalContextNote = "In the United States, 'certiorari' is primarily how the Supreme Court selects appeals to hear, whereas in Indian and British public law it specifically quashes unlawful judicial or quasi-judicial orders.",
                        proScholarNote = "Notice standing (locus standi): while Mandamus or Certiorari generally require an aggrieved party (broadened via Public Interest Litigation since S. P. Gupta, 1981), Quo Warranto may be filed by ANY interested citizen challenging unlawful occupation of a substantive statutory or constitutional office.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Prohibition stops a tribunal before it oversteps; Certiorari cancels a bad order afterward; Quo Warranto challenges someone holding public office illegally."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_wrt_1",
                        prompt = "Sequence these milestones of constitutional writ remedies.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_wrt_o1", "Ambedkar calls Draft Article 25 (now Art. 32) 'heart and soul'", "9 Dec 1948"),
                            ChronologyEventItem("pol_wrt_o2", "Supreme Court inaugurates writ jurisdiction in New Delhi", "28 Jan 1950"),
                            ChronologyEventItem("pol_wrt_o3", "PIL expands writ standing for disadvantaged citizens (S. P. Gupta)", "1981"),
                            ChronologyEventItem("pol_wrt_o4", "L. Chandra Kumar holds judicial review under Arts. 32 & 226 is Basic Structure", "1997")
                        ),
                        historianExplanation = "From individual writs to Public Interest Litigation, Articles 32 and 226 evolved into accessible engines of constitutional accountability."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_wrt_2",
                        prompt = "Match each constitutional writ to the exact problem it solves.",
                        pairs = listOf(
                            ConceptPair("pol_wrt_m1", "Habeas Corpus", "Orders release of a person held in unlawful detention"),
                            ConceptPair("pol_wrt_m2", "Mandamus", "Commands a public officer to perform a mandatory legal duty"),
                            ConceptPair("pol_wrt_m3", "Quo Warranto", "Challenges a person's legal authority to hold a public office")
                        ),
                        historianExplanation = "Each of the five writs targets a distinct abuse—illegal detention, official inaction, jurisdictional overreach, or unlawful officeholding."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_wrt_3",
                        prompt = "A district revenue tribunal has ALREADY issued a final order violating natural justice without hearing the affected farmer. Which writ is specifically designed to quash that completed order?",
                        excerpt = "While both Prohibition and Certiorari discipline lower courts and quasi-judicial bodies, timing determines which remedy applies.",
                        options = listOf(
                            "Prohibition, because it retroactively cancels completed administrative decrees",
                            "Quo Warranto, because any procedural error voids the judge's appointment to office",
                            "Certiorari, because it operates curatively to quash an unlawful order already passed by a lower tribunal",
                            "Habeas Corpus, because every unfair land-revenue ruling constitutes physical imprisonment"
                        ),
                        correctIndex = 2,
                        historianExplanation = "Prohibition is preventive (halting an ongoing proceeding); Certiorari is curative (quashing an unlawful order already delivered).",
                        distractorNudges = mapOf(
                            0 to "Prohibition only halts an ONGOING proceeding before final judgment—once the order is issued, Certiorari is the writ that quashes it.",
                            1 to "Quo Warranto questions whether someone legally holds a public office at all, not whether a lawful tribunal made an erroneous ruling.",
                            3 to "Habeas Corpus remedies unlawful physical detention, not a completed tribunal order on revenue or property."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Constituent Assembly Debates, Vol. VII", "Dr. B. R. Ambedkar", "Famous 9 December 1948 speech naming Article 32 the Constitution's heart and soul."),
                    HistorianSource("Introduction to the Constitution of India", "Durga Das Basu", "Canonical breakdown of the five prerogative writs under Articles 32 and 226.")
                )
            ),
            HistoryLesson(
                id = "pol_m2_dpsp_tension",
                eraId = "pol_mod2",
                orderInEra = 4,
                title = "Rights vs. Directives: The Great Constitutional Tension",
                subtitle = "Part III vs. Part IV: Champakam Dorairajan (1951), Golaknath, Kesavananda, and Minerva Mills (1980)",
                region = "Rights & Directive Principles",
                dateLabel = "1951 – 1980",
                readMinutes = 7,
                xpReward = 145,
                hookQuestion = "What happens when a government's promise to build social welfare (Part IV) collides head-on with an individual's enforceable Fundamental Right (Part III)?",
                overviewSummary = "Part III guarantees immediately enforceable Fundamental Rights while Part IV (Directive Principles of State Policy) sets non-justiciable socio-economic goals for governance—sparking a thirty-year tug-of-war from Champakam Dorairajan (1951) to Minerva Mills (1980), which declared harmony between both parts the Constitution's bedrock.",
                storyCards = listOf(
                    StoryCard(
                        id = "pol_c_dpsp_1",
                        chapterLabel = "CHAPTER I · TWO COMPASSES",
                        heading = "Justiciable Rights vs. Non-Justiciable Directives",
                        dateStamp = "Articles 36 – 51 · 1950",
                        narrative = "In 1950, newly independent India could immediately guarantee free speech or equal trials in court, yet lacked the treasury to guarantee a living wage, free legal aid, and universal healthcare overnight. Inspired by Ireland's 1937 Constitution, the framers split rights into two halves: Part III (Fundamental Rights—immediately enforceable in court) and Part IV (Directive Principles of State Policy—explicitly non-justiciable under Article 37, yet 'fundamental in the governance of the country' as the moral blueprint for lawmakers).",
                        primarySourceQuote = "The principles therein laid down are nevertheless fundamental in the governance of the country and it shall be the duty of the State to apply these principles in making laws.",
                        primarySourceAuthor = "Article 37, Constitution of India (1950)",
                        globalContextNote = "Ireland's 1937 Constitution pioneered non-justiciable Directive Principles, whereas South Africa's 1996 Constitution went a step further by making housing and healthcare progressively justiciable.",
                        proScholarNote = "Part IV weaves together three ideological streams: Socialistic principles (Arts. 38, 39, 41–43A—equal pay, welfare, legal aid), Gandhian principles (Arts. 40, 43, 46—village panchayats, cottage industries), and Liberal-Intellectual principles (Arts. 44, 45, 50, 51—Uniform Civil Code, separation of judiciary from executive).",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        mythBust = Pair(
                            "Because Directive Principles aren't enforceable in court, they are just decorative wish-lists with zero real impact.",
                            "Courts routinely read Part IV INTO Article 21 to enforce concrete rights (like free elementary education, later elevated to Art. 21A, and free legal aid), and major laws from Panchayati Raj to MGNREGA directly implement Part IV."
                        ),
                        plainEnglishTakeaway = "Part III protects what the state must NOT take from you today; Part IV charts the fairer society the state MUST build over time."
                    ),
                    StoryCard(
                        id = "pol_c_dpsp_2",
                        chapterLabel = "CHAPTER II · THE THIRTY-YEAR CLASH",
                        heading = "Champakam Dorairajan (1951) to the 42nd Amendment",
                        dateStamp = "1951 – 1976",
                        narrative = "Conflict erupted almost immediately. In State of Madras v. Champakam Dorairajan (1951), the Supreme Court held that Directive Principles must 'run as subsidiary' to Fundamental Rights—triggering the First Amendment to protect reservation and land-reform statutes. The tug-of-war escalated: in Golaknath (1967) the Court barred Parliament from abridging Fundamental Rights at all; Parliament answered with the 24th and 25th Amendments (inserting Article 31C); Kesavananda Bharati (1973) invented Basic Structure; and during the Emergency, the 42nd Amendment (1976) tried to place ALL Directives above Articles 14 and 19!",
                        globalContextNote = "Every constitutional democracy faces this structural tension between elected legislatures pursuing economic redistribution and courts guarding individual liberty—echoing the 1930s US New Deal clash.",
                        proScholarNote = "Notice the exact trajectory of Article 31C: the 25th Amendment (1971) shielded laws implementing Art. 39(b)-(c) (equitable resource distribution) from Arts. 14 & 19; the 42nd Amendment (1976) tried expanding that shield to ALL of Part IV—which the Supreme Court struck down in Minerva Mills (1980).",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "For 30 years, Parliament and the Supreme Court fought over which mattered more: sweeping welfare reforms or individual rights."
                    ),
                    StoryCard(
                        id = "pol_c_dpsp_3",
                        chapterLabel = "CHAPTER III · THE CHARIOT'S TWO WHEELS",
                        heading = "Minerva Mills (1980): Harmony as Basic Structure",
                        dateStamp = "31 Jul 1980",
                        narrative = "In Minerva Mills v. Union of India (1980), Chief Justice Y. V. Chandrachud finally settled the thirty-year war with an unforgettable metaphor: the Indian Constitution is founded on the bedrock of the balance between Part III and Part IV. Giving absolute primacy to one over the other is like breaking one wheel of a chariot. Striking down the 42nd Amendment's blanket override of Fundamental Rights and its attempt to abolish judicial review of amendments, Minerva Mills locked 'limited amending power' and 'harmony between Rights and Directives' permanently into the Basic Structure.",
                        primarySourceQuote = "To give absolute primacy to one over the other is to disturb the harmony of the Constitution. This harmony and balance between fundamental rights and directive principles is an essential feature of the basic structure.",
                        primarySourceAuthor = "Chief Justice Y. V. Chandrachud · Minerva Mills v. Union of India (1980)",
                        globalContextNote = "Minerva Mills' doctrine of 'limited amending power' has since been cited by constitutional courts across South Asia, Africa, and Latin America to defend democracy against abusive constitutional amendments.",
                        proScholarNote = "Meanwhile, the 42nd Amendment also added Part IVA (Article 51A—Fundamental Duties, recommended by the Swaran Singh Committee), reminding citizens that constitutional liberty pairs with civic responsibility—though duties remain non-justiciable unless backed by statute.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Minerva Mills settled the battle: neither welfare goals nor individual freedoms can erase the other—both wheels must turn together."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "pol_ch_dpsp_1",
                        prompt = "Order the landmark turning points in the Part III vs. Part IV tug-of-war.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("pol_dpsp_o1", "Champakam Dorairajan holds Part IV subsidiary to Part III", "1951"),
                            ChronologyEventItem("pol_dpsp_o2", "25th Amendment inserts Article 31C protecting Art. 39(b)-(c)", "1971"),
                            ChronologyEventItem("pol_dpsp_o3", "42nd Amendment tries to place all Directives above Arts. 14 & 19", "1976"),
                            ChronologyEventItem("pol_dpsp_o4", "Minerva Mills restores harmony between Part III & Part IV as Basic Structure", "1980")
                        ),
                        historianExplanation = "Over three decades of constitutional friction, India matured from strict hierarchy into harmonious balance."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "pol_ch_dpsp_2",
                        prompt = "Match each constitutional part or case with its exact role.",
                        pairs = listOf(
                            ConceptPair("pol_dpsp_m1", "Article 37", "Declares Directives non-justiciable yet fundamental to governance"),
                            ConceptPair("pol_dpsp_m2", "Article 51A (Part IVA)", "Lists Fundamental Duties of citizens added via 42nd Amendment"),
                            ConceptPair("pol_dpsp_m3", "Minerva Mills (1980)", "Protected harmony of Part III & IV plus limited amending power")
                        ),
                        historianExplanation = "Rights, Directives, and Duties form three complementary layers of India's constitutional conscience."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "pol_ch_dpsp_3",
                        prompt = "Why did the Supreme Court in Minerva Mills (1980) strike down Section 4 of the 42nd Amendment even though it claimed to advance social welfare?",
                        excerpt = "Section 4 sought to immunize laws implementing ANY Directive Principle from challenges under Articles 14 (equality) and 19 (fundamental freedoms).",
                        options = listOf(
                            "The Court ruled that Directive Principles are merely optional foreign borrowings with no place in Indian governance",
                            "Giving blanket immunity to all Part IV laws would effectively repeal Articles 14 and 19 whenever Parliament invoked welfare—destroying the Basic Structure balance between Part III and Part IV",
                            "Parliament lacked quorum when passing the 42nd Amendment in 1976",
                            "The Court held that only state legislatures—never Parliament—may enact Directive Principle legislation"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Goals in Part IV must be achieved without destroying the democratic means guaranteed in Part III—means and ends are inseparable in constitutionalism.",
                        distractorNudges = mapOf(
                            0 to "Minerva Mills praised Part IV deeply—calling Part III and Part IV the two wheels of one chariot, not dismissing Directives.",
                            2 to "The 42nd Amendment was invalidated on substantive Basic Structure grounds, not a procedural quorum defect.",
                            3 to "Both Parliament and state legislatures are charged with applying Directive Principles under Article 36–37."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Minerva Mills Ltd. v. Union of India (1980) 3 SCC 625", "Supreme Court of India", "Definitive judgment balancing Fundamental Rights, Directives, and limited amending power."),
                    HistorianSource("The Transformative Constitution", "Gautam Bhatia", "Incisive analysis of how Part III and Part IV together reshape social and civic equality.")
                )
            )
        )
    )
}

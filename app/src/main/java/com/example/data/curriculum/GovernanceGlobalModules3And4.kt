package com.example.data.curriculum

import com.example.model.ChronologyEventItem
import com.example.model.ConceptPair
import com.example.model.HistoricalEra
import com.example.model.HistorianSource
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.StoryCard
import com.example.model.StoryVisualKind

object GovernanceGlobalModules3And4 {

    val module3 = HistoricalEra(
        id = "gov_mod3",
        romanNumeral = "III",
        orderIndex = 3,
        title = "Sovereignty & International Law",
        subtitle = "The UN Charter, Global Courts & Security Order",
        dateRange = "1648 – Present",
        bannerResId = null,
        artifactName = "Treaty of Westphalia & UN Charter Seal",
        artifactOrigin = "Münster, San Francisco & The Hague · 1648 – Present",
        artifactDescription = "From the 1648 Peace of Westphalia and the 1945 UN Charter to ICJ and ICC jurisprudence, European pooled sovereignty, ASEAN consensus, and 21st-century minilateral diplomacy.",
        lessons = listOf(
            // ── LESSON 9 ────────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m3_westphalia_sovereignty",
                eraId = "gov_mod3",
                orderInEra = 1,
                title = "Westphalian Sovereignty vs. Modern Interdependence",
                subtitle = "1648 territorial equality, Responsibility to Protect (R2P), and Realism vs. Liberal Institutionalism & Constructivism",
                region = "Global Order & Institutions",
                dateLabel = "1648 – 2005 · Westphalia to R2P",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "If every country is legally sovereign inside its own borders, what happens when a supply chain collapses, a pandemic crosses oceans, or a regime commits mass atrocities against its own people?",
                overviewSummary = "Trace the birth of the sovereign state system from the 1648 Peace of Westphalia to 21st-century Responsibility to Protect (R2P) and the three major lenses of international relations.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_wes_1",
                        chapterLabel = "CHAPTER I · THE 1648 ARCHITECTURE",
                        heading = "How Westphalia Invented the Map of Sovereign States",
                        dateStamp = "Peace of Westphalia · 24 October 1648",
                        narrative = "After thirty years of devastating religious wars tore Central Europe apart, diplomats met in Münster and Osnabrück in 1648 to end the bloodshed. Their pragmatic bargain—the Peace of Westphalia—forged the foundational grammar of modern international politics: territorial sovereignty. Each state recognized rival rulers' exclusive domestic authority within fixed borders, formal legal equality regardless of size, and a strict norm of non-intervention in internal religious or constitutional affairs. That framework tamed imperial wars of religion and later became decolonizing nations' strongest legal shield against foreign meddling.",
                        primarySourceQuote = "That there shall be a Christian and Universal Peace, and a perpetual, true, and sincere Amity... and that every one of the Electors, Princes and States shall be established and confirmed in their ancient Rights, Prerogatives, Liberties, and free exercise of Territorial Right.",
                        primarySourceAuthor = "Treaty of Osnabrück · Peace of Westphalia (24 October 1648)",
                        globalContextNote = "While Westphalia codified European territorial states, Asian, African, and Latin American nations only gained full sovereign equality centuries later through 20th-century decolonization and the 1955 Bandung Conference's Five Principles of Peaceful Coexistence.",
                        proScholarNote = "Political scientist Stephen Krasner (Sovereignty: Organized Hypocrisy, 1999) distinguishes four dimensions of sovereignty—Westphalian (non-interference), domestic (effective control), international legal (recognition), and interdependence sovereignty (border flow control)—showing states routinely trade one dimension for another.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "Westphalian sovereignty means a nation can legally do anything inside its borders with zero international legal limits.",
                            "Modern international law qualifies domestic authority through binding human-rights treaties, jus cogens bans on genocide and torture, and the 2005 UN Responsibility to Protect (R2P) framework."
                        ),
                        plainEnglishTakeaway = "The 1648 Peace of Westphalia established territorial borders and non-intervention as global baseline rules, though modern trade and human-rights law constantly test where borders stop."
                    ),
                    StoryCard(
                        id = "gov_c_wes_2",
                        chapterLabel = "CHAPTER II · SOVEREIGNTY AS RESPONSIBILITY",
                        heading = "From Untouchable Borders to R2P After Rwanda and Srebrenica",
                        dateStamp = "UN World Summit Outcome · 2005",
                        narrative = "In the 1990s, genocides in Rwanda and Srebrenica exposed a haunting flaw in absolute non-intervention: could sovereignty serve as a legal shield while a government massacres its own citizens? In 2005, all UN member states unanimously endorsed the Responsibility to Protect (R2P), reframing sovereignty not as absolute ownership over people, but as a duty to protect populations from genocide, war crimes, ethnic cleansing, and crimes against humanity. Yet controversy surged after NATO's 2011 Libya intervention expanded into regime change—deepening Global South caution about selective enforcement.",
                        primarySourceQuote = "Each individual State has the responsibility to protect its populations from genocide, war crimes, ethnic cleansing and crimes against humanity... We are prepared to take collective action, in a timely and decisive manner, through the Security Council.",
                        primarySourceAuthor = "UN General Assembly · 2005 World Summit Outcome Document (Paras. 138–139)",
                        globalContextNote = "Following the 2011 Libya fallout, Brazil proposed 'Responsibility While Protecting' (RwP), urging strict proportionality, UNSC reporting, and peaceful prevention before any military force is ever authorized.",
                        proScholarNote = "R2P rests on three sequential pillars articulated by UN Secretary-General Ban Ki-moon (2009): Pillar I (state's primary protection duty), Pillar II (international assistance and capacity-building), and Pillar III (timely, decisive collective UNSC action only when a state manifestly fails).",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Responsibility to Protect reframed sovereignty as a duty to safeguard citizens from mass atrocities—yet real-world geopolitics keeps its enforcement fiercely contested."
                    ),
                    StoryCard(
                        id = "gov_c_wes_3",
                        chapterLabel = "CHAPTER III · THREE LENSES OF GLOBAL ORDER",
                        heading = "Realism, Liberal Institutionalism & Constructivism",
                        dateStamp = "Hans Morgenthau, Keohane & Nye, Alexander Wendt",
                        narrative = "Why do sovereign states sometimes fight brutal wars and other times obey intricate aviation, postal, and trade rules? International relations scholars answer through three competing lenses. Realists like Hans Morgenthau and Kenneth Waltz argue global politics is an anarchic self-help arena where survival and balance of power rule. Liberal Institutionalists like Robert Keohane and Joseph Nye counter that 'complex interdependence' and shared institutions lower transaction costs and sustain cooperation. Constructivists like Alexander Wendt add that shared norms and identities—not hardware alone—define who states view as friend or foe.",
                        globalContextNote = "Compare why the United States treats Britain's nuclear arsenal calmly while viewing a rival's single warhead as an existential threat: Constructivism shows shared identity and norms shape security perceptions as powerfully as raw weapons.",
                        proScholarNote = "Keohane's After Hegemony (1984) proved international regimes endure even when a dominant superpower declines because multilateral rules provide credible information, lower bargaining friction, and raise reputational costs of cheating.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Realism explains power rivalry, Liberal Institutionalism explains durable treaties and trade rules, and Constructivism explains how evolving norms reshape state behavior."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_wes_1",
                        prompt = "Order these milestones in the evolution of state sovereignty chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_wes_o1", "Peace of Westphalia codifies territorial sovereignty and non-intervention in Europe", "1648"),
                            ChronologyEventItem("gov_wes_o2", "Robert Keohane and Joseph Nye publish Power and Interdependence framing complex interdependence", "1977"),
                            ChronologyEventItem("gov_wes_o3", "UN World Summit unanimously endorses the three-pillar Responsibility to Protect (R2P) norm", "2005")
                        ),
                        historianExplanation = "Sovereignty evolved from 17th-century territorial autonomy through 20th-century economic interdependence toward 21st-century conditional responsibility against mass atrocities."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_wes_2",
                        prompt = "Match each international-relations lens with its core explanatory driver.",
                        pairs = listOf(
                            ConceptPair("gov_wes_m1", "Realism", "International anarchy, self-help survival, and strategic balance of power"),
                            ConceptPair("gov_wes_m2", "Liberal Institutionalism", "Complex interdependence and multilateral treaties that reduce cheating and bargaining costs"),
                            ConceptPair("gov_wes_m3", "Constructivism", "Shared norms, legal identities, and social beliefs shaping how states define interests")
                        ),
                        historianExplanation = "Master analysts combine all three lenses—checking material power balances, institutional incentives, and evolving normative taboos."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_wes_3",
                        prompt = "According to the 2005 World Summit Outcome and Stephen Krasner's sovereignty framework, why has R2P proved far harder to apply in practice than to endorse on paper?",
                        excerpt = "We are prepared to take collective action, in a timely and decisive manner, through the Security Council... should peaceful means be inadequate and national authorities manifestly fail to protect their populations.",
                        options = listOf(
                            "Because the 2005 Outcome document permanently abolished territorial borders and national parliaments",
                            "Because Pillar III enforcement still requires UN Security Council authorization—colliding with great-power vetoes and Global South fears of selective regime-change interventions",
                            "Because R2P applies solely to maritime trade disputes rather than mass atrocities",
                            "Because Peace of Westphalia treaties remain legally superior to the 1945 UN Charter"
                        ),
                        correctIndex = 1,
                        historianExplanation = "R2P did not bypass the UN Security Council; Pillar III military action still depends on P5 consensus, and post-2011 Libya tensions sharpened fears of mission creep.",
                        distractorNudges = mapOf(
                            0 to "R2P actually affirms the state as the primary protector under Pillar I rather than abolishing states.",
                            2 to "R2P is strictly limited to four mass-atrocity crimes: genocide, war crimes, ethnic cleansing, and crimes against humanity.",
                            3 to "UN Charter Article 103 makes Charter obligations prevail over all other international agreements."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Treaties of Münster & Osnabrück", "Peace of Westphalia (1648)", "Foundational European diplomatic settlement anchoring territorial sovereignty."),
                    HistorianSource("Politics Among Nations & Power and Interdependence", "Hans Morgenthau (1948) & Keohane & Nye (1977)", "Cornerstone texts of Classical Realism and Liberal Institutionalism."),
                    HistorianSource("Sovereignty: Organized Hypocrisy & 2005 World Summit Outcome", "Stephen Krasner (1999) & UNGA Res. 60/1 (2005)", "Dissect multi-dimensional sovereignty and codify the three-pillar R2P framework.")
                )
            ),

            // ── LESSON 10 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m3_un_security_council",
                eraId = "gov_mod3",
                orderInEra = 2,
                title = "Inside the United Nations: UNGA, UNSC & The Veto",
                subtitle = "UN Charter Articles 2(4), 27 & 51, Chapter VII enforcement, peacekeeping vs. peace enforcement, and P5 reform deadlocks",
                region = "Global Order & Institutions",
                dateLabel = "1945 – Present · San Francisco Charter to Reform",
                readMinutes = 6,
                xpReward = 155,
                hookQuestion = "Why can 190 nations vote overwhelmingly together in the UN General Assembly—yet a single vote by one of five capitals can legally halt binding Security Council action?",
                overviewSummary = "Decode the 1945 UN Charter's power bargain: Article 2(4) ban on aggression, Article 51 self-defense, Chapter VII binding resolutions, the Article 27 P5 veto, and why UNSC reform remains deadlocked.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_uns_1",
                        chapterLabel = "CHAPTER I · THE 1945 CHARTER BARGAIN",
                        heading = "Outlawing Conquest While Keeping Great Powers Inside the Tent",
                        dateStamp = "UN Charter · Signed 26 June 1945",
                        narrative = "After the League of Nations collapsed into World War II, fifty nations gathered in San Francisco in 1945 to engineer a tougher successor. The UN Charter achieved a historic legal revolution in Article 2(4): outlawing wars of conquest and the threat or use of force across borders—permitting force only in individual or collective self-defense (Article 51) or when authorized by the Security Council under Chapter VII. To ensure victorious superpowers would not walk out as they had from the League, the founders split authority between a democratic General Assembly (UNGA) and a binding 15-member Security Council (UNSC).",
                        primarySourceQuote = "All Members shall refrain in their international relations from the threat or use of force against the territorial integrity or political independence of any state, or in any other manner inconsistent with the Purposes of the United Nations.",
                        primarySourceAuthor = "Charter of the United Nations · Article 2(4) (26 June 1945)",
                        globalContextNote = "Under UN Charter Article 25 and Chapter VII, UNSC sanctions, arms embargoes, and military mandates are legally binding on all 193 member states—whereas UNGA resolutions carry immense normative weight but remain recommendatory.",
                        proScholarNote = "When the UNSC deadlocked during the 1950 Korean War, the UNGA adopted the 'Uniting for Peace' resolution (Res. 377A), asserting authority to convene emergency special sessions—revived in 2022 after Russia's veto over Ukraine.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "A UN General Assembly resolution passed by 140+ countries automatically creates binding international sanctions or military mandates.",
                            "Only the UN Security Council acting under Chapter VII can impose legally binding sanctions or authorize force; UNGA resolutions establish powerful diplomatic legitimacy and evidence of customary norms, not direct enforcement."
                        ),
                        plainEnglishTakeaway = "The UN Charter pairs a universal General Assembly for global voice with a binding Security Council—anchored in Article 2(4)'s historic ban on territorial conquest."
                    ),
                    StoryCard(
                        id = "gov_c_uns_2",
                        chapterLabel = "CHAPTER II · ARTICLE 27 & THE VETO",
                        heading = "How Five Permanent Seats Freeze—and Protect—the Council",
                        dateStamp = "UN Charter Article 27(3) · P5 Veto Power",
                        narrative = "At the heart of the Security Council sits Article 27(3): any substantive resolution requires nine affirmative votes AND no negative vote ('concurring votes') from the five permanent members—the United States, United Kingdom, France, Russia, and China. Designed as a realist circuit-breaker so the UN would never vote to launch World War III against a nuclear superpower, the veto also paralyzes the Council whenever a P5 member or its close ally is a party to a conflict. Meanwhile, 'blue helmet' peacekeeping (invented creatively between Chapters VI and VII) requires host-state consent and impartiality, unlike forceful Chapter VII peace enforcement.",
                        primarySourceQuote = "Decisions of the Security Council on all other matters shall be made by an affirmative vote of nine members including the concurring votes of the permanent members.",
                        primarySourceAuthor = "Charter of the United Nations · Article 27(3) (as amended 1965)",
                        globalContextNote = "During the Suez Crisis (1956), Dag Hammarskjöld and Lester Pearson pioneered armed UN Peacekeeping (UNEF I)—dubbed 'Chapter Six and a Half'—to monitor ceasefires with consent rather than fight a war.",
                        proScholarNote = "Through consistent Council practice upheld by the ICJ's 1971 Namibia Advisory Opinion, a P5 abstention does NOT count as a veto under Article 27(3)—only an explicit 'No' blocks a substantive draft.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "The P5 veto acts as a nuclear-era safety valve preventing superpower collapse of the UN, but repeatedly blocks decisive action whenever permanent members' strategic interests clash."
                    ),
                    StoryCard(
                        id = "gov_c_uns_3",
                        chapterLabel = "CHAPTER III · THE 1945 FREEZE & REFORM DEADLOCK",
                        heading = "Why Reforming the Security Council Is Nearly Impossible",
                        dateStamp = "G4, Ezulwini Consensus & Uniting for Consensus",
                        narrative = "Look at the Security Council's five permanent seats in the 2020s: zero permanent seats for Africa's 54 nations, zero for Latin America, and zero for India—the world's most populous democracy and a top peacekeeping contributor. Yet reform has stalled for decades because Charter Article 108 requires both a two-thirds UNGA vote AND ratification by all five current P5 members—giving existing incumbents a veto over their own dilution. Competing blocs deepen the impasse: the G4 (India, Brazil, Germany, Japan) and Africa's Ezulwini Consensus seek new permanent seats, while 'Uniting for Consensus' rivals prefer only renewable elected seats.",
                        globalContextNote = "In 2022, Liechtenstein led the UNGA's 'Veto Initiative' (Res. 76/262)—requiring any P5 state casting a veto to appear before the full 193-member General Assembly within ten days to publicly justify its block.",
                        proScholarNote = "The UNSC has been enlarged only once in its history—in 1965, when non-permanent elected seats grew from 6 to 10 (total 15) to reflect Asian and African decolonization—without adding a single permanent seat.",
                        visualKind = StoryVisualKind.TIMELINE_SCALE,
                        plainEnglishTakeaway = "The UNSC mirrors 1945 power realities rather than the 21st-century world, yet Article 108's P5 ratification hurdle and regional rivalries keep permanent-seat reform deadlocked."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_uns_1",
                        prompt = "Order these milestones in United Nations security governance chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_uns_o1", "UN Charter signed in San Francisco establishing Article 2(4), Chapter VII, and the P5 veto", "1945"),
                            ChronologyEventItem("gov_uns_o2", "Charter amendment expands non-permanent UNSC seats from 6 to 10 after decolonization", "1965"),
                            ChronologyEventItem("gov_uns_o3", "UNGA adopts the Veto Initiative requiring P5 states to explain every veto publicly before all 193 nations", "2022")
                        ),
                        historianExplanation = "Although the Council expanded elected seats in 1965 and added reputational transparency via the 2022 Veto Initiative, permanent P5 seats have remained frozen since 1945."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_uns_2",
                        prompt = "Match each UN Charter mechanism with its exact legal function.",
                        pairs = listOf(
                            ConceptPair("gov_uns_m1", "Article 2(4)", "Prohibits the threat or use of force against any state's territorial integrity"),
                            ConceptPair("gov_uns_m2", "Chapter VII", "Empowers the UNSC to impose legally binding sanctions or authorize collective force"),
                            ConceptPair("gov_uns_m3", "Article 108", "Requires a 2/3 UNGA vote plus ratification by all five P5 members to amend the Charter")
                        ),
                        historianExplanation = "Understanding Articles 2(4), 27, 51, 108, and Chapter VII lets you read every UN crisis headline with constitutional precision."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_uns_3",
                        prompt = "How did UN practice—confirmed by the ICJ's 1971 Namibia opinion—interpret the phrase 'including the concurring votes of the permanent members' in Article 27(3)?",
                        excerpt = "Decisions of the Security Council on all other matters shall be made by an affirmative vote of nine members including the concurring votes of the permanent members.",
                        options = listOf(
                            "Any P5 abstention automatically kills the resolution just like a 'No' vote",
                            "A P5 voluntary abstention does NOT block adoption—only an explicit negative vote ('No') functions as a veto",
                            "A P5 veto applies equally to routine procedural scheduling votes and General Assembly debates",
                            "Two permanent members must vote 'No' together to block a Chapter VII mandate"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Through long-standing Council custom endorsed by the ICJ in 1971, abstaining lets a P5 member withhold endorsement without paralyzing Council action.",
                        distractorNudges = mapOf(
                            0 to "If abstentions counted as vetoes, many historic UNSC resolutions—including key 2011 and 2024 mandates—could never have passed.",
                            2 to "Article 27(2) explicitly exempts procedural matters from the P5 veto, and there is no veto in the UNGA.",
                            3 to "A single permanent member casting an explicit 'No' is legally sufficient to veto any substantive resolution."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Charter of the United Nations", "San Francisco Conference (1945)", "Constitutional charter establishing the UNGA, UNSC, Article 2(4), Article 51, and Chapter VII."),
                    HistorianSource("Namibia Advisory Opinion", "International Court of Justice (1971)", "Confirmed that P5 abstentions do not operate as vetoes under Article 27(3)."),
                    HistorianSource("The Parliament of Man & UNGA Res. 76/262", "Paul Kennedy (2006) & UNGA Veto Initiative (2022)", "Trace the history of UNSC peacekeeping, reform blocs (G4, Ezulwini), and veto accountability.")
                )
            ),

            // ── LESSON 11 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m3_icj_icc_treaties",
                eraId = "gov_mod3",
                orderInEra = 3,
                title = "International Law Without a World Police: ICJ, ICC & Treaties",
                subtitle = "ICJ Statute Art. 38, Vienna Convention (1969), Customary Law & Jus Cogens, ICJ state disputes vs. ICC Rome Statute complementarity",
                region = "Global Order & Institutions",
                dateLabel = "1945 – 1998 · The Hague, Vienna & Rome",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Without a world legislature or global police force, why do nations still obey thousands of treaties daily—and what separates the ICJ from the ICC in The Hague?",
                overviewSummary = "Master the sources of international law under ICJ Statute Article 38—treaties, custom, and jus cogens—and distinguish the ICJ's state-to-state docket from the ICC's individual criminal jurisdiction.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_icj_1",
                        chapterLabel = "CHAPTER I · SOURCES OF INTERNATIONAL LAW",
                        heading = "Treaties, Custom & Unbreakable Jus Cogens Norms",
                        dateStamp = "ICJ Statute Art. 38 & Vienna Convention (1969)",
                        narrative = "Skeptics often dismiss international law because no global sheriff arrests prime ministers. Yet as jurist Louis Henkin observed, 'almost all nations observe almost all principles of international law almost all of the time'—out of reciprocity, reputation, and domestic incorporation. Article 38 of the ICJ Statute lists the primary sources: explicit treaties governed by the 1969 Vienna Convention's core rule pacta sunt servanda ('agreements must be kept'); Customary International Law formed when widespread state practice merges with opinio juris (belief of legal duty); and supreme peremptory norms—jus cogens—forbidding genocide, slavery, torture, and aggression.",
                        primarySourceQuote = "Every treaty in force is binding upon the parties to it and must be performed by them in good faith. A treaty is void if, at the time of its conclusion, it conflicts with a peremptory norm of general international law.",
                        primarySourceAuthor = "Vienna Convention on the Law of Treaties · Articles 26 & 53 (23 May 1969)",
                        globalContextNote = "Even a state that never signs a treaty banning torture or slavery remains legally bound because those prohibitions are jus cogens—sitting above ordinary treaties the way a constitution sits above statutes.",
                        proScholarNote = "Unlike treaties, Customary International Law binds all states except a 'persistent objector' who explicitly and continuously objected while the custom was forming—though no state can ever persistently object to a jus cogens norm.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "The International Court of Justice (ICJ) and the International Criminal Court (ICC) are the same UN court that jails presidents and dictators.",
                            "They are completely separate courts in The Hague: the ICJ is a UN organ deciding legal disputes BETWEEN STATES (never jailing individuals), while the ICC is an independent treaty court prosecuting INDIVIDUALS for atrocity crimes."
                        ),
                        plainEnglishTakeaway = "International law rests on binding treaties, widespread custom backed by legal conviction, and unbreakable jus cogens rules—enforced mainly through reciprocity, domestic courts, and reputational pressure."
                    ),
                    StoryCard(
                        id = "gov_c_icj_2",
                        chapterLabel = "CHAPTER II · THE WORLD COURT (ICJ)",
                        heading = "Judging Disputes Between States by Consent",
                        dateStamp = "Peace Palace, The Hague · Est. 1945",
                        narrative = "Sitting in the Peace Palace in The Hague, the 15-judge International Court of Justice is the UN's principal judicial organ. It hears two kinds of cases: contentious disputes between sovereign states—such as maritime borders, diplomatic immunity, or treaty breaches like Kulbhushan Jadhav (India v. Pakistan, 2019)—and non-binding Advisory Opinions requested by UN bodies. Crucially, the ICJ has no automatic compulsory jurisdiction: states must consent via treaty clauses, special agreements, or optional declarations. Compliance depends on diplomatic legitimacy and, in rare extremes, UNSC enforcement under Charter Article 94.",
                        globalContextNote = "In Nicaragua v. United States (1986), the ICJ ruled unlawful intervention violated Customary International Law even when treaty jurisdiction was barred—proving custom operates independently alongside treaties.",
                        proScholarNote = "Under ICJ Statute Article 41, the Court can issue legally binding 'provisional measures' to prevent irreparable harm while a multi-year case proceeds—as confirmed in LaGrand (Germany v. US, 2001) and applied in recent Genocide Convention cases.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "The ICJ settles legal disputes between governments based on state consent, building authoritative legal clarity even when enforcement depends on diplomatic and political will."
                    ),
                    StoryCard(
                        id = "gov_c_icj_3",
                        chapterLabel = "CHAPTER III · THE ICC & COMPLEMENTARITY",
                        heading = "Holding Individuals Accountable as a Court of Last Resort",
                        dateStamp = "Rome Statute · Adopted 17 July 1998",
                        narrative = "Inspired by the Nuremberg and Tokyo trials, 120 nations adopted the 1998 Rome Statute creating the International Criminal Court—the first permanent treaty court prosecuting individuals for genocide, crimes against humanity, war crimes, and aggression. Rather than replacing national judges, the ICC operates on the principle of Complementarity: it may step in ONLY when a state's domestic courts are genuinely 'unwilling or unable' to investigate. Because the ICC is a treaty body outside the UN, non-parties—including the United States, China, Russia, and India—generally fall outside its reach unless crimes occur on a member state's territory or the UNSC refers the case.",
                        primarySourceQuote = "An International Criminal Court is hereby established. It shall be a permanent institution and shall have the power to exercise its jurisdiction over persons for the most serious crimes of international concern, and shall be complementary to national criminal jurisdictions.",
                        primarySourceAuthor = "Rome Statute of the International Criminal Court · Article 1 (17 July 1998)",
                        globalContextNote = "Because the ICC has no police force of its own, arrest warrants rely entirely on its 120+ member states to detain indicted officials when they travel abroad—creating sharp collisions between legal duty and diplomatic pragmatism.",
                        proScholarNote = "Complementarity (Rome Statute Article 17) incentivizes 'positive complementarity': nations modernize domestic war-crimes statutes and military-justice courts so their own judges retain primary jurisdiction over serious violations.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "The ICC prosecutes individual atrocity suspects only when national courts fail to act, but non-membership by major powers and reliance on state arrests limit its reach."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_icj_1",
                        prompt = "Order these milestones in modern international law and courts chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_icj_o1", "ICJ Statute Article 38 codifies treaties, custom, and general principles for the World Court", "1945"),
                            ChronologyEventItem("gov_icj_o2", "Vienna Convention on the Law of Treaties codifies pacta sunt servanda and jus cogens", "1969"),
                            ChronologyEventItem("gov_icj_o3", "Rome Statute establishes the permanent International Criminal Court anchored in complementarity", "1998")
                        ),
                        historianExplanation = "Postwar international law first organized state-to-state adjudication (1945), then codified treaty law (1969), and finally created a permanent court for individual criminal accountability (1998)."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_icj_2",
                        prompt = "Match each international-law doctrine with its precise legal meaning.",
                        pairs = listOf(
                            ConceptPair("gov_icj_m1", "Pacta Sunt Servanda", "Binding treaties in force must be performed by parties in good faith"),
                            ConceptPair("gov_icj_m2", "Jus Cogens", "Peremptory norm—like the ban on genocide or torture—from which no treaty may ever derogate"),
                            ConceptPair("gov_icj_m3", "Complementarity", "ICC rule allowing prosecution only when national courts are genuinely unwilling or unable to act")
                        ),
                        historianExplanation = "These three pillars anchor treaty stability, universal moral floors, and the balance between sovereign domestic courts and international criminal justice."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_icj_3",
                        prompt = "Why did the drafters of the 1998 Rome Statute make the ICC 'complementary to national criminal jurisdictions' rather than supreme over domestic courts?",
                        excerpt = "It shall be a permanent institution and shall have the power to exercise its jurisdiction over persons for the most serious crimes of international concern, and shall be complementary to national criminal jurisdictions.",
                        options = listOf(
                            "Because the ICC only reviews commercial tariffs and leaves all war crimes to the WTO",
                            "To respect sovereign national legal systems as the primary enforcers of justice while keeping the ICC as a backstop strictly when domestic courts are unwilling or unable to prosecute",
                            "Because international judges are legally barred from reviewing evidence gathered by UN investigators",
                            "To give P5 Security Council members automatic immunity from all domestic prosecution"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Complementarity preserves sovereign judicial primacy and encourages states to strengthen domestic accountability, reserving limited ICC capacity for genuine impunity gaps.",
                        distractorNudges = mapOf(
                            0 to "Commercial tariffs belong to the WTO; the ICC handles core atrocity crimes under the Rome Statute.",
                            2 to "ICC prosecutors routinely evaluate evidence from states, NGOs, and UN fact-finding commissions.",
                            3 to "Rome Statute Article 27 explicitly rejects official-capacity immunity for heads of state under ICC jurisdiction."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Statute of the ICJ & Vienna Convention on the Law of Treaties", "United Nations (1945 & 1969)", "Authoritative codifications of Article 38 sources, pacta sunt servanda, and jus cogens."),
                    HistorianSource("Rome Statute of the International Criminal Court", "UN Diplomatic Conference, Rome (1998)", "Founding treaty establishing individual atrocity jurisdiction and complementarity."),
                    HistorianSource("How Nations Behave", "Louis Henkin (1979)", "Classic analysis explaining why sovereign states comply with most international law without a world police.")
                )
            ),

            // ── LESSON 12 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m3_regional_blocs",
                eraId = "gov_mod3",
                orderInEra = 4,
                title = "Pooled Sovereignty: EU, ASEAN, AU & Minilateralism",
                subtitle = "Supranationalism & Van Gend en Loos direct effect, ASEAN Way consensus, African Union Art. 4(h), and Quad/BRICS+/G20 minilateralism",
                region = "Policy Design & Regulation",
                dateLabel = "1957 – Present · Brussels, Jakarta, Addis Ababa & G20",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Why can a single court in Luxembourg strike down a national law in France or Germany—while Southeast Asian leaders resolve disputes through quiet consensus without binding courts?",
                overviewSummary = "Compare deep supranational pooled sovereignty in the European Union against intergovernmental consensus in ASEAN and the African Union, and understand the rise of nimble 21st-century minilateralism.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_reg_1",
                        chapterLabel = "CHAPTER I · SUPRANATIONAL POOLED SOVEREIGNTY",
                        heading = "How the European Union Built a Legal Order Above States",
                        dateStamp = "Van Gend en Loos (1963) & Costa v. ENEL (1964)",
                        narrative = "Determined to make another European war economically impossible, six nations pooled coal, steel, and trade governance in the 1950s—evolving into today's 27-member European Union. Unlike ordinary international organizations, the EU is deeply supranational: member states deliberately delegate lawmaking to shared institutions (European Commission, Parliament, and Council) and submit to the Court of Justice of the EU (CJEU). In two seismic rulings—Van Gend en Loos (1963) and Costa v. ENEL (1964)—the CJEU established Direct Effect and Primacy: ordinary citizens can invoke EU treaties directly in domestic courts, overriding conflicting national statutes.",
                        primarySourceQuote = "The Community constitutes a new legal order of international law for the benefit of which the states have limited their sovereign rights, albeit within limited fields, and the subjects of which comprise not only Member States but also their nationals.",
                        primarySourceAuthor = "Court of Justice of the European Communities · Van Gend en Loos (5 February 1963)",
                        globalContextNote = "Brexit (2016–2020) illustrated the enduring political tension of pooled sovereignty: gaining frictionless single-market scale and regulatory clout ('the Brussels Effect') requires accepting binding supranational rules and courts.",
                        proScholarNote = "Constitutional scholar Joseph Weiler ('The Transformation of Europe', 1991) showed how the CJEU's judicial doctrines—direct effect, supremacy, and preliminary references from local courts—quietly constitutionalized European trade treaties into a federal-like legal system.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "Every regional bloc—the EU, ASEAN, AU, and BRICS—operates like a mini-federation with a shared currency and supreme regional court.",
                            "Only the EU exercises deep supranational pooled sovereignty with binding direct-effect law; ASEAN, the AU, and BRICS+ remain largely intergovernmental, prioritizing national sovereignty and flexible consensus."
                        ),
                        plainEnglishTakeaway = "The European Union pooled national sovereignty into a binding supranational legal order where citizens can enforce EU rules directly inside domestic courts."
                    ),
                    StoryCard(
                        id = "gov_c_reg_2",
                        chapterLabel = "CHAPTER II · ASEAN WAY & AFRICAN NON-INDIFFERENCE",
                        heading = "Intergovernmental Consensus Across Asia and Africa",
                        dateStamp = "ASEAN (1967) & African Union Constitutive Act (2000)",
                        narrative = "Outside Europe, post-colonial nations fiercely guarded hard-won sovereignty—forging very different regional architectures. Founded in 1967 amid Cold War proxy wars, ASEAN embraced the 'ASEAN Way': informal diplomacy, strict non-interference, and consensus decision-making without binding supranational courts—preserving decades of interstate peace among ten hugely diverse states, though often struggling to act decisively during internal crises like Myanmar. Meanwhile, the African Union (2002) broke strikingly from old non-interference in Article 4(h), enshrining a collective right of 'non-indifference' to intervene against war crimes, genocide, and unconstitutional coups.",
                        primarySourceQuote = "The right of the Union to intervene in a Member State pursuant to a decision of the Assembly in respect of grave circumstances, namely: war crimes, genocide and crimes against humanity.",
                        primarySourceAuthor = "Constitutive Act of the African Union · Article 4(h) (11 July 2000)",
                        globalContextNote = "The AU's African Continental Free Trade Area (AfCFTA, launched 2021) aims to knit 54 nations into the world's largest free-trade zone by member count without surrendering national parliaments to a Brussels-style bureaucracy.",
                        proScholarNote = "Scholar Amitav Acharya (Constructing a Security Community in Southeast Asia) demonstrates that the ASEAN Way succeeds as a trust-building security community precisely because flexible informal norms lower entry barriers for rival regimes.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "ASEAN's quiet consensus and the African Union's Article 4(h) non-indifference clause show how regions tailor institutional design to post-colonial history rather than copying Europe."
                    ),
                    StoryCard(
                        id = "gov_c_reg_3",
                        chapterLabel = "CHAPTER III · THE RISE OF MINILATERALISM",
                        heading = "Coalitions of the Willing When 193-Nation Bodies Stall",
                        dateStamp = "G20, Quad, BRICS+ & I2U2 · 2008 – Present",
                        narrative = "When universal 193-state treaties bog down in vetoes and consensus gridlock, modern diplomacy increasingly turns to 'minilateralism'—compact, purpose-built coalitions gathering the smallest number of key states needed to solve a specific problem. From the G20 coordinating the 2008 financial rescue and the 2023 New Delhi African Union admission, to the Indo-Pacific Quad (India, US, Japan, Australia) on maritime awareness and vaccines, to expanded BRICS+ and I2U2 (India–Israel–UAE–US) infrastructure corridors, minilateral groupings deliver speed and flexibility—yet raise sharp questions about democratic legitimacy for excluded smaller nations.",
                        globalContextNote = "India's contemporary 'multi-alignment' diplomacy exemplifies minilateral agility: participating simultaneously in the Quad, BRICS+, G20, and Shanghai Cooperation Organisation without binding Cold War military alliances.",
                        proScholarNote = "Political scientist Moisés Naím popularized 'minilateralism' (2009) as bringing together 'the magic number' of critical actors; critics like Stewart Patrick caution that overlapping clubs ('à la carte multilateralism') can fragment universal legal standards if not anchored back to UN norms.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        plainEnglishTakeaway = "Minilateral coalitions like the Quad, G20, and BRICS+ bypass universal gridlock for rapid results, trading broad universal legitimacy for pragmatic speed."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_reg_1",
                        prompt = "Order these milestones in regional integration and pooled sovereignty chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_reg_o1", "CJEU decides Van Gend en Loos, establishing Direct Effect of European law for individual citizens", "1963"),
                            ChronologyEventItem("gov_reg_o2", "Bangkok Declaration founds ASEAN grounded in consensus and non-interference", "1967"),
                            ChronologyEventItem("gov_reg_o3", "African Union Constitutive Act codifies Article 4(h) 'non-indifference' against mass atrocities", "2000")
                        ),
                        historianExplanation = "Across four decades, Europe deepened supranational law while Southeast Asia institutionalized consensus diplomacy and Africa codified collective atrocity non-indifference."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_reg_2",
                        prompt = "Match each regional-governance concept with its exact institutional feature.",
                        pairs = listOf(
                            ConceptPair("gov_reg_m1", "Supranationalism", "Member states pool binding authority in shared courts and bodies whose law overrides conflicting national statutes"),
                            ConceptPair("gov_reg_m2", "ASEAN Way", "Intergovernmental informality, quiet consultation, consensus, and non-interference"),
                            ConceptPair("gov_reg_m3", "Minilateralism", "Small, issue-focused coalitions like the Quad or I2U2 pursuing fast coordination outside 193-nation gridlock")
                        ),
                        historianExplanation = "Institutional design along the supranational–intergovernmental–minilateral spectrum reflects a constant trade-off between enforcement teeth, sovereignty protection, and speed."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_reg_3",
                        prompt = "Why did the CJEU's 1963 Van Gend en Loos judgment represent a constitutional revolution compared to classic international treaties?",
                        excerpt = "The Community constitutes a new legal order of international law for the benefit of which the states have limited their sovereign rights... and the subjects of which comprise not only Member States but also their nationals.",
                        options = listOf(
                            "Because it abolished national elections across Europe and placed tariffs under the UN Security Council",
                            "Because it empowered individual citizens and firms to enforce European treaty rights directly in their own domestic courts against conflicting national laws",
                            "Because it banned the European Union from signing trade agreements with non-European countries",
                            "Because it required unanimous approval from every national citizen before any customs rule took effect"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Traditional treaties create obligations only between governments; Van Gend en Loos turned ordinary citizens and domestic courts into decentralized enforcers of EU law.",
                        distractorNudges = mapOf(
                            0 to "Member states kept national parliaments and elections while pooling specific enumerated competencies.",
                            2 to "The EU's common commercial policy explicitly negotiates unified external trade agreements.",
                            3 to "Direct effect operates through domestic judicial enforcement of already-ratified treaties, not citizen unanimity."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Van Gend en Loos (Case 26/62) & Costa v. ENEL (Case 6/64)", "Court of Justice of the European Union (1963–1964)", "Landmark rulings creating direct effect and supremacy of EU law."),
                    HistorianSource("Constitutive Act of the African Union & ASEAN Charter", "AU (2000) & ASEAN (2007)", "Primary charters contrasting African non-indifference (Art. 4(h)) with ASEAN consensus norms."),
                    HistorianSource("The Transformation of Europe & Minilateralism", "J. H. H. Weiler (1991) & Moisés Naím (2009)", "Foundational analyses of European legal constitutionalization and 21st-century diplomatic coalitions.")
                )
            )
        )
    )

    val module4 = HistoricalEra(
        id = "gov_mod4",
        romanNumeral = "IV",
        orderIndex = 4,
        title = "Global Commons & 21st-Century Order",
        subtitle = "Trade, Climate, Digital & AI Governance",
        dateRange = "1944 – Present",
        bannerResId = null,
        artifactName = "Bretton Woods Charter & Paris Climate Ledger",
        artifactOrigin = "Bretton Woods, Geneva, Paris & Global Commons · 1944 – Present",
        artifactDescription = "From the 1944 Bretton Woods monetary architecture and WTO trade law to Elinor Ostrom's polycentric climate commons, orbital and AI governance, and multi-level citizenship in a multipolar century.",
        lessons = listOf(
            // ── LESSON 13 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m4_bretton_woods_wto",
                eraId = "gov_mod4",
                orderInEra = 1,
                title = "Bretton Woods to WTO: Governing Global Money & Trade",
                subtitle = "IMF weighted quotas & SDRs, World Bank development finance, GATT/WTO MFN & National Treatment, Appellate Body paralysis, and friend-shoring",
                region = "Public Finance & Budgets",
                dateLabel = "1944 – Present · Bretton Woods to Geneva",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Unlike the UN's 'one nation, one vote,' why do votes at the IMF follow economic weight—and why has the WTO's supreme trade appeals court stood empty since 2019?",
                overviewSummary = "Unpack the post-1944 global economic rulebook: IMF quotas and SDRs, World Bank lending, WTO non-discrimination rules (MFN & National Treatment), the Appellate Body crisis, and the return of industrial policy.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_bwt_1",
                        chapterLabel = "CHAPTER I · BRETTON WOODS & QUOTA POWER",
                        heading = "How 1944 Built the IMF, World Bank & Weighted Governance",
                        dateStamp = "Bretton Woods Conference · July 1944",
                        narrative = "Haunted by the 1930s Great Depression—when beggar-thy-neighbor tariffs and currency crashes fueled fascism—44 Allied nations met in Bretton Woods, New Hampshire in 1944. Guided by John Maynard Keynes and Harry Dexter White, they founded the International Monetary Fund (IMF) to stabilize balance-of-payments crises and the World Bank to finance reconstruction and development. Unlike the UNGA's one-state-one-vote rule, Bretton Woods votes track financial quotas—giving wealthy founders (especially the US's 16.5% veto over 85% supermajority decisions) outsized leverage, sparking fierce Global South demands for quota reform and fair access to Special Drawing Rights (SDRs).",
                        primarySourceQuote = "The purposes of the International Monetary Fund are to promote international monetary cooperation... to facilitate the expansion and balanced growth of international trade, and to give confidence to members by making the general resources of the Fund temporarily available to them under adequate safeguards.",
                        primarySourceAuthor = "Articles of Agreement of the International Monetary Fund · Article I (22 July 1944)",
                        globalContextNote = "Created in 1969, IMF Special Drawing Rights (SDRs) act as an international reserve asset based on a five-currency basket (USD, EUR, CNY, JPY, GBP)—deployed at a record $650 billion in 2021 to cushion pandemic liquidity shocks.",
                        proScholarNote = "During the 1980s–90s, IMF 'Structural Adjustment Programs' (SAPs) drew sharp criticism from Nobel economist Joseph Stiglitz (Globalization and Its Discontents, 2002) for imposing austerity and rapid capital-account liberalization that worsened downturns in Latin America and East Asia.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        mythBust = Pair(
                            "The IMF prints its own global paper currency that replaces national central banks and votes on an equal one-country-one-vote basis.",
                            "The IMF issues reserve claims (SDRs) strictly among central banks—not everyday currency—and allocates voting power through weighted financial quotas rather than equal one-state-one-vote rules."
                        ),
                        plainEnglishTakeaway = "The 1944 Bretton Woods institutions stabilized global finance through weighted quota voting, leaving a lasting tension between creditor safeguards and equitable Global South voice."
                    ),
                    StoryCard(
                        id = "gov_c_bwt_2",
                        chapterLabel = "CHAPTER II · GATT TO WTO NON-DISCRIMINATION",
                        heading = "MFN, National Treatment & Binding Trade Adjudication",
                        dateStamp = "GATT (1947) & Marrakesh Agreement (1995)",
                        narrative = "To stop trade wars from spiraling again, nations signed the 1947 General Agreement on Tariffs and Trade (GATT), slashing average industrial tariffs from over 40% to under 5% before launching the World Trade Organization (WTO) in 1995. Two constitutional pillars anchor WTO trade law: Most-Favoured-Nation (MFN)—grant one member a lower tariff and you must extend it equally to all 160+ members—and National Treatment—once foreign goods clear customs, domestic taxes and regulations cannot discriminate against them. Uniquely in global law, the WTO created a binding two-tier Dispute Settlement System backed by authorized retaliatory tariffs.",
                        primarySourceQuote = "Any advantage, favour, privilege or immunity granted by any contracting party to any product originating in or destined for any other country shall be accorded immediately and unconditionally to the like product originating in or destined for the territories of all other contracting parties.",
                        primarySourceAuthor = "General Agreement on Tariffs and Trade (GATT) · Article I:1 (30 October 1947)",
                        globalContextNote = "Notice the clever counter-intuitive phrasing of 'Most-Favoured-Nation': despite sounding exclusive, MFN actually enforces equal non-discrimination across all WTO members—with narrow exceptions for regional FTAs (Art. XXIV) and developing-country preferences.",
                        proScholarNote = "Economist Dani Rodrik's 'Globalization Trilemma' (2011) proves nations can simultaneously pick only TWO of three goals: hyper-globalization, national sovereignty, and democratic domestic politics—explaining why deep WTO rules clash with national industrial and food-security policies.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        plainEnglishTakeaway = "WTO law tamed tariff wars through MFN and National Treatment non-discrimination backed by binding dispute panels—the strongest judicialized enforcement in international economics."
                    ),
                    StoryCard(
                        id = "gov_c_bwt_3",
                        chapterLabel = "CHAPTER III · APPELLATE CRISIS & GEOECONOMICS",
                        heading = "The Return of Industrial Policy, Export Controls & Friend-Shoring",
                        dateStamp = "2019 – Present · Geoeconomic Fragmentation",
                        narrative = "Since December 2019, the WTO's crown jewel—its seven-member Appellate Body—has been legally paralyzed because the United States blocked new judicial appointments over allegations of judicial overreach and inability to police state-backed subsidies. Into that vacuum stepped a new geoeconomic era: major powers invoke GATT Article XXI 'national security exceptions' to impose semiconductor export controls, green-tech domestic subsidies (like the US IRA and India's PLI schemes), and 'friend-shoring' supply chains with trusted allies. Some members created an interim appeals workaround (MPIA), yet global trade now navigates a hybrid world of strategic rivalry alongside partial rules.",
                        globalContextNote = "The rise of the BRICS New Development Bank (Shanghai) and the Asian Infrastructure Investment Bank (AIIB) reflects emerging economies building parallel development-finance channels alongside the World Bank and IMF.",
                        proScholarNote = "Legal scholars Henry Farrell and Abraham Newman ('Weaponized Interdependence', 2019) show how states controlling global financial hubs (like SWIFT) or semiconductor chokepoints convert neutral economic networks into tools of coercive statecraft.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "With the WTO Appellate Body stalled and security-driven subsidies surging, global commerce has shifted from pure market efficiency toward resilient, geopolitically hedged 'friend-shoring.'"
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_bwt_1",
                        prompt = "Order these milestones in global monetary and trade governance chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_bwt_o1", "Bretton Woods Conference establishes the IMF and World Bank with quota-weighted voting", "1944"),
                            ChronologyEventItem("gov_bwt_o2", "Marrakesh Agreement launches the World Trade Organization with a binding Dispute Settlement Body", "1995"),
                            ChronologyEventItem("gov_bwt_o3", "WTO Appellate Body loses quorum as judicial appointments deadlock amid rising industrial policy", "2019")
                        ),
                        historianExplanation = "Postwar economic multilateralism peaked with the 1995 WTO judicialized trade system before geoeconomic rivalry and subsidy disputes stalled its Appellate Body in 2019."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_bwt_2",
                        prompt = "Match each international economic rule with its precise institutional meaning.",
                        pairs = listOf(
                            ConceptPair("gov_bwt_m1", "Most-Favoured-Nation (MFN)", "Tariff reductions granted to one WTO member must be extended equally to all members"),
                            ConceptPair("gov_bwt_m2", "Special Drawing Rights (SDRs)", "IMF supplementary reserve asset backed by a five-currency basket to aid central-bank liquidity"),
                            ConceptPair("gov_bwt_m3", "National Treatment", "Once foreign goods clear customs, domestic taxes and regulations may not treat them worse than local goods")
                        ),
                        historianExplanation = "These core rules explain how global finance cushions liquidity shocks and how trade law separates fair competition from hidden protectionism."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_bwt_3",
                        prompt = "According to Dani Rodrik's 'Globalization Trilemma' and the 2019 WTO Appellate Body crisis, what fundamental governance tension drives today's return to industrial policy?",
                        excerpt = "Any advantage, favour, privilege or immunity granted by any contracting party... shall be accorded immediately and unconditionally to the like product originating in or destined for the territories of all other contracting parties.",
                        options = listOf(
                            "Because WTO rules legally prohibit sovereign countries from collecting domestic income taxes",
                            "Because hyper-globalized trade rules collide with democratic demands for domestic jobs, green subsidies, food security, and national-security supply chains",
                            "Because the IMF ordered all member states to abolish international shipping and maritime trade",
                            "Because Most-Favoured-Nation rules apply exclusively to digital cryptocurrencies"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Rodrik's Trilemma captures why voters and states reclaim domestic policy space—via green subsidies, PLI schemes, and security export controls—when hyper-globalization squeezes domestic resilience.",
                        distractorNudges = mapOf(
                            0 to "WTO rules govern cross-border trade discrimination, not sovereign domestic income-tax authority.",
                            2 to "The IMF's Article I mandate explicitly promotes the expansion and balanced growth of international trade.",
                            3 to "GATT Article I MFN has governed physical merchandise trade since 1947."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("IMF Articles of Agreement & GATT 1947 / Marrakesh Agreement", "Bretton Woods (1944) & WTO (1995)", "Founding legal instruments of global finance and non-discriminatory trade."),
                    HistorianSource("The Globalization Paradox", "Dani Rodrik (2011)", "Formulates the political trilemma between hyper-globalization, sovereignty, and democracy."),
                    HistorianSource("Weaponized Interdependence", "Henry Farrell & Abraham Newman (2019)", "Explains how central financial and tech chokepoints reshape 21st-century geoeconomics.")
                )
            ),

            // ── LESSON 14 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m4_climate_commons",
                eraId = "gov_mod4",
                orderInEra = 2,
                title = "Governing the Global Commons: Climate Treaties & CBDR",
                subtitle = "Hardin's Tragedy vs. Elinor Ostrom's polycentric commons, UNFCCC & CBDR-RC, Kyoto caps vs. Paris NDCs & ratchet, and Loss & Damage finance",
                region = "Policy Design & Regulation",
                dateLabel = "1968 – Present · Rio, Kyoto, Paris & COP Finance",
                readMinutes = 6,
                xpReward = 160,
                hookQuestion = "Why did the 1997 Kyoto Protocol's legally binding emission caps fail to cover most global pollution—while the 2015 Paris Agreement brought 195 nations aboard using voluntary national pledges?",
                overviewSummary = "Contrast Garrett Hardin's Tragedy of the Commons with Nobel laureate Elinor Ostrom's polycentric governance, and trace climate diplomacy from UNFCCC CBDR-RC and Kyoto to Paris NDCs and Loss & Damage.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_cli_1",
                        chapterLabel = "CHAPTER I · HARDIN VS. ELINOR OSTROM",
                        heading = "Can Shared Resources Survive Without a World Dictator?",
                        dateStamp = "Garrett Hardin (1968) & Elinor Ostrom (1990)",
                        narrative = "In 1968, biologist Garrett Hardin warned of the 'Tragedy of the Commons': whenever users share an open pasture, fishery, or atmosphere, each gains all the profit of over-using it while splitting the damage with everyone else—predicting inevitable ruin unless either privatized or ruled by a central Leviathan. Nobel laureate Elinor Ostrom shattered that fatalism in Governing the Commons (1990). Studying centuries-old irrigation systems, forests, and fisheries from Japan and Nepal to Switzerland, she proved communities successfully govern shared resources through 'polycentric governance'—nested local, national, and global rules combining transparent monitoring, graduated sanctions, and trust.",
                        primarySourceQuote = "Neither the state nor the market is uniformly successful in enabling individuals to sustain long-term, productive use of natural resource systems... Polycentric systems are characterized by multiple governing authorities at differing scales rather than a monocentric unit.",
                        primarySourceAuthor = "Elinor Ostrom · Governing the Commons (1990) & Polycentric Systems (2010)",
                        globalContextNote = "The 1987 Montreal Protocol banning ozone-depleting CFCs remains international environmental law's greatest success—pairing clear scientific proof, affordable chemical substitutes, and a dedicated Multilateral Fund helping developing nations transition.",
                        proScholarNote = "Ostrom identified eight empirical design principles for durable commons governance—including clearly defined boundaries, local rule-making participation, accountable monitoring, graduated sanctions, and nested enterprises—directly informing multi-level climate governance.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "The Paris Agreement imposes binding international carbon taxes and fines on any country that misses its emission target.",
                            "Paris intentionally avoided top-down Kyoto-style emission penalties; instead, it makes PROCEDURAL duties legally binding—requiring transparent reporting, 5-year Global Stocktakes, and progressively stronger national pledges (NDCs)."
                        ),
                        plainEnglishTakeaway = "Elinor Ostrom disproved the inevitability of commons collapse, showing that transparent monitoring and nested polycentric institutions—not a single global dictator—can sustain shared planetary resources."
                    ),
                    StoryCard(
                        id = "gov_c_cli_2",
                        chapterLabel = "CHAPTER II · KYOTO TO PARIS & CBDR-RC",
                        heading = "Historical Equity Meets Bottom-Up Ambition",
                        dateStamp = "UNFCCC (1992), Kyoto (1997) & Paris Agreement (2015)",
                        narrative = "Climate diplomacy wrestles with a profound justice question: wealthy industrialized nations emitted the bulk of cumulative historical carbon, while developing nations still need affordable energy to lift millions out of poverty. The 1992 UNFCCC enshrined Common But Differentiated Responsibilities and Respective Capabilities (CBDR-RC). Yet the 1997 Kyoto Protocol's rigid top-down caps bound only rich Annex I nations—prompting US rejection and leaving major rising emitters uncovered. The 2015 Paris Agreement pivoted brilliantly: ALL 195 nations submit self-chosen Nationally Determined Contributions (NDCs), paired with legally binding transparency reviews and a 5-year 'ratchet mechanism' requiring every new pledge to aim higher.",
                        primarySourceQuote = "Each Party's successive nationally determined contribution will represent a progression beyond the Party's then current nationally determined contribution and reflect its highest possible ambition, reflecting its common but differentiated responsibilities and respective capabilities.",
                        primarySourceAuthor = "Paris Agreement under the UNFCCC · Article 4(3) (12 December 2015)",
                        globalContextNote = "India's International Solar Alliance (ISA) and domestic renewable surges illustrate how polycentric technology cost curves—plummeting solar and battery prices—turn climate pledges from pure sacrifice into industrial opportunity.",
                        proScholarNote = "Legal scholar Daniel Bodansky highlights Paris's 'hybrid architecture': binding procedural obligations (reporting, Global Stocktake, submitting NDCs) combined with non-binding substantive emission outcomes to maximize universal participation.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "The Paris Agreement traded Kyoto's narrow top-down caps for universal bottom-up national pledges (NDCs), anchored in equity (CBDR-RC), transparent stocktakes, and a 5-year ambition ratchet."
                    ),
                    StoryCard(
                        id = "gov_c_cli_3",
                        chapterLabel = "CHAPTER III · CLIMATE FINANCE & LOSS AND DAMAGE",
                        heading = "Who Pays for Adaptation, Transition & Irreversible Harm?",
                        dateStamp = "COP27/COP28 Loss & Damage Fund · 2022 – Present",
                        narrative = "For low-lying Pacific islands, drought-struck African farmers, and coastal deltas facing rising seas, cutting future emissions is no longer enough—climate damage is already here. Modern climate negotiations therefore hinge on climate finance: fulfilling and expanding wealthy nations' $100B+ annual commitments toward trillions in clean-energy investment, adaptation grants rather than debt-trapping loans, and the historic Loss and Damage Fund operationalized at COP28 in 2023. Simultaneously, border policies like the EU's Carbon Border Adjustment Mechanism (CBAM) test the sharp boundary between legitimate climate protection and disguised green protectionism.",
                        globalContextNote = "Small Island Developing States (AOSIS) fought for over thirty years—from Vanuatu's 1991 proposal to COP28 in Dubai—to secure a dedicated Loss and Damage Fund recognizing climate impacts beyond adaptation.",
                        proScholarNote = "Economist Nicholas Stern and Amar Bhattacharya show that reforming Multilateral Development Banks (MDBs) to de-risk private green capital in emerging markets is essential to close the multi-trillion-dollar Global South clean-transition financing gap.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "Effective global climate governance pairs emission-cutting NDCs with equitable climate finance, Loss and Damage solidarity, and transparent guardrails against green trade barriers."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_cli_1",
                        prompt = "Order these milestones in global environmental and climate governance chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_cli_o1", "Montreal Protocol coordinates global phase-out of ozone-depleting CFCs", "1987"),
                            ChronologyEventItem("gov_cli_o2", "Kyoto Protocol imposes top-down binding emission caps exclusively on industrialized Annex I states", "1997"),
                            ChronologyEventItem("gov_cli_o3", "Paris Agreement establishes universal bottom-up NDCs, Global Stocktakes, and a 5-year ambition ratchet", "2015")
                        ),
                        historianExplanation = "Climate law learned from both Montreal's finance-backed phase-out and Kyoto's participation deadlock to design Paris's universal hybrid NDC framework."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_cli_2",
                        prompt = "Match each climate-commons governance term with its precise meaning.",
                        pairs = listOf(
                            ConceptPair("gov_cli_m1", "Polycentric Governance", "Elinor Ostrom's multi-level model combining local, national, and global authorities with shared monitoring"),
                            ConceptPair("gov_cli_m2", "CBDR-RC", "Equity principle recognizing shared climate duty alongside differing historical emissions and economic capabilities"),
                            ConceptPair("gov_cli_m3", "Nationally Determined Contribution (NDC)", "Self-chosen national climate action pledge upgraded every five years under the Paris ratchet mechanism")
                        ),
                        historianExplanation = "These concepts capture the scientific, institutional, and distributional justice core of 21st-century planetary governance."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_cli_3",
                        prompt = "How does Article 4(3) of the Paris Agreement reconcile universal participation with the UNFCCC principle of CBDR-RC?",
                        excerpt = "Each Party's successive nationally determined contribution will represent a progression beyond the Party's then current nationally determined contribution and reflect its highest possible ambition, reflecting its common but differentiated responsibilities and respective capabilities.",
                        options = listOf(
                            "By exempting all developing countries permanently from submitting any climate plans or emission data",
                            "By requiring every nation to submit progressively stronger self-tailored NDCs under transparent review while respecting differing national capacities and development contexts",
                            "By allowing the UN Security Council to seize national coal plants without state consent",
                            "By requiring every nation regardless of income to achieve identical per-capita carbon caps by 2020"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Paris replaces Kyoto's rigid binary firewall with universal procedural obligations paired with differentiated national ambition and progression over time.",
                        distractorNudges = mapOf(
                            0 to "Unlike Kyoto, Paris requires ALL 195 parties—developed and developing alike—to submit and transparently report NDCs.",
                            2 to "Paris operates through transparent peer review, finance, and domestic law—never UNSC asset seizures.",
                            3 to "Identical immediate caps would contradict CBDR-RC and historical-emissions equity."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Governing the Commons", "Elinor Ostrom (1990)", "Nobel-winning empirical refutation of Hardin's Tragedy of the Commons via polycentric institutions."),
                    HistorianSource("UNFCCC (1992) & Paris Agreement (2015)", "United Nations Climate Framework", "Primary treaties establishing CBDR-RC, NDCs, the 5-year ratchet, and Global Stocktakes."),
                    HistorianSource("The Paris Climate Change Agreement: A New Hope?", "Daniel Bodansky (AJIL, 2016)", "Definitive legal analysis of Paris's hybrid binding-procedure / flexible-pledge design.")
                )
            ),

            // ── LESSON 15 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m4_cyber_ai_governance",
                eraId = "gov_mod4",
                orderInEra = 3,
                title = "Governing Borders Without Geography: Cyber, Space & AI",
                subtitle = "Multistakeholder ICANN/IETF vs. cyber-sovereignty, Tallinn Manual, 1967 Outer Space Treaty vs. Artemis Accords, and global AI risk & sovereign compute",
                region = "Digital Public Infrastructure",
                dateLabel = "1967 – Present · Cyberspace, Orbit & Frontier AI",
                readMinutes = 6,
                xpReward = 165,
                hookQuestion = "How do you apply 17th-century territorial borders to submarine fiber cables, 10,000 private satellites in low-Earth orbit, and frontier AI models trained across continents?",
                overviewSummary = "Explore governance across three borderless frontiers: multistakeholder internet vs. cyber-sovereignty, the 1967 Outer Space Treaty vs. commercial orbit, and emerging global AI safety and sovereign compute rules.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_cyb_1",
                        chapterLabel = "CHAPTER I · CYBERSPACE & THE SPLINTERNET",
                        heading = "Multistakeholder Internet vs. Cyber-Sovereignty",
                        dateStamp = "ICANN, IETF, Budapest Convention & Tallinn Manual",
                        narrative = "For its first three decades, the global internet ran not through a UN treaty ministry, but through 'multistakeholder governance': technical engineers (IETF), non-profit domain coordinators (ICANN), businesses, civil society, and governments collaborating on open protocols. Today that open model faces a rival vision—'cyber-sovereignty'—where states assert strict territorial firewalls, data-localization mandates, and UN-level state control over digital networks. Meanwhile, cross-border cybercrime and state-backed infrastructure attacks strain treaties like the 2001 Budapest Convention, prompting legal experts in the Tallinn Manual (2013/2017) to map how existing UN Charter and humanitarian laws apply to cyber operations.",
                        globalContextNote = "The 'attribution problem' complicates cyber deterrence: unlike a ballistic missile with a clear launch pad, covert hackers route attacks through compromised servers across five continents, making legal proof of state responsibility extraordinarily hard.",
                        proScholarNote = "Governance scholar Milton Mueller (Networks and States, 2010) analyzes how ICANN's 2016 IANA transition removed direct US Commerce Department oversight to protect multistakeholder legitimacy against state-led ITU takeover bids.",
                        visualKind = StoryVisualKind.MIGRATION_TRADE_ARC,
                        mythBust = Pair(
                            "Cyberspace and outer space are completely lawless 'Wild West' zones where no international treaties or legal rules apply.",
                            "Both domains are governed by foundational legal frameworks—the 1967 Outer Space Treaty explicitly applies international law in orbit, while the UN GGE and Tallinn Manual affirm that the UN Charter and sovereignty norms bind state conduct in cyberspace."
                        ),
                        plainEnglishTakeaway = "Internet governance is caught between open multistakeholder coordination and state-led cyber-sovereignty—raising the risk of a fragmented 'splinternet.'"
                    ),
                    StoryCard(
                        id = "gov_c_cyb_2",
                        chapterLabel = "CHAPTER II · ORBITAL COMMONS & NEW SPACE",
                        heading = "The 1967 Outer Space Treaty Meets Mega-Constellations",
                        dateStamp = "Outer Space Treaty · 27 January 1967",
                        narrative = "At the height of the Cold War Moon race, the United States, Soviet Union, and United Kingdom struck a remarkable constitutional bargain in the 1967 Outer Space Treaty (OST): banning nuclear weapons in orbit, declaring space the 'province of all mankind,' forbidding national sovereignty claims over the Moon or planets (non-appropriation), and holding states legally liable for private companies launching from their soil. Yet the 1967 treaty never envisioned private mega-constellations of 10,000+ satellites, Kessler-syndrome orbital debris, or commercial lunar mining—spurring rival norms like the US-led Artemis Accords (joined by India and 40+ nations) versus the Sino-Russian lunar station pact.",
                        primarySourceQuote = "Outer space, including the moon and other celestial bodies, is not subject to national appropriation by claim of sovereignty, by means of use or occupation, or by any other means.",
                        primarySourceAuthor = "Treaty on Principles Governing the Activities of States in the Exploration and Use of Outer Space · Article II (27 January 1967)",
                        globalContextNote = "Because Article VI of the Outer Space Treaty holds national governments internationally responsible for 'non-governmental entities,' every private rocket startup must obtain domestic licensing, collision-avoidance, and debris-mitigation clearance.",
                        proScholarNote = "Space-law scholars highlight a looming tension in OST Article II: while states cannot claim lunar territory, national laws (US 2015, Luxembourg 2017) and Artemis Accords Section 10 argue extracting mined lunar water-ice—like catching fish in international waters—does not constitute territorial appropriation.",
                        visualKind = StoryVisualKind.PRIMARY_ARTIFACT,
                        plainEnglishTakeaway = "The 1967 Outer Space Treaty kept nuclear weapons and territorial flags off the Moon, but commercial mega-constellations and lunar resource plans urgently demand updated orbital traffic and debris rules."
                    ),
                    StoryCard(
                        id = "gov_c_cyb_3",
                        chapterLabel = "CHAPTER III · FRONTIER AI & SOVEREIGN COMPUTE",
                        heading = "Risk Tiers, Safety Summits & Who Controls the Intelligence Layer",
                        dateStamp = "Bletchley (2023), EU AI Act (2024) & Seoul Commitments",
                        narrative = "Frontier artificial intelligence presents governance's fastest-moving borderless challenge: models trained on global data can revolutionize medical discovery—or amplify cyberweapons, disinformation, and automated discrimination. Three competing regulatory models are crystallizing worldwide. The European Union enacted the 2024 AI Act using binding risk tiers (banning unacceptable social scoring while auditing high-risk medical, credit, and foundation models); the United States and UK pair agile AI Safety Institutes with compute-threshold reporting; and emerging powers like India champion 'AI for All'—investing in public 'sovereign compute' and multilingual open datasets so intelligence infrastructure does not become a two-country monopoly.",
                        primarySourceQuote = "For the first time, nations across the world agree that frontier AI poses potentially catastrophic risks that are inherently international in nature and are best addressed through international cooperation.",
                        primarySourceAuthor = "The Bletchley Declaration by Countries Attending the AI Safety Summit (1 November 2023)",
                        globalContextNote = "Compare the EU's 'Brussels Effect'—where strict European privacy and AI rules become de facto global corporate standards—with China's state-directed algorithm registry and India's DPI-inspired public AI compute mission.",
                        proScholarNote = "AI-governance researchers emphasize 'compute governance' (tracking frontier GPU clusters and semiconductor supply chains) as the most verifiable physical chokepoint for international safety verification—analogous to fissile-material monitoring at the IAEA.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        plainEnglishTakeaway = "Global AI governance balances innovation, public safety, and equitable access through risk-tiered regulation, safety institutes, and public investments in sovereign compute."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_cyb_1",
                        prompt = "Order these milestones in borderless technology and orbital governance chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_cyb_o1", "Outer Space Treaty bans orbital nuclear weapons and territorial claims over celestial bodies", "1967"),
                            ChronologyEventItem("gov_cyb_o2", "Budapest Convention establishes the first major international treaty on cross-border cybercrime cooperation", "2001"),
                            ChronologyEventItem("gov_cyb_o3", "European Union adopts the world's first comprehensive risk-tiered AI Act", "2024")
                        ),
                        historianExplanation = "International governance repeatedly adapts—often after rapid technical leaps—from Cold War orbital treaties to cybercrime conventions and 21st-century AI risk law."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_cyb_2",
                        prompt = "Match each frontier-governance concept with its exact institutional meaning.",
                        pairs = listOf(
                            ConceptPair("gov_cyb_m1", "Multistakeholder Governance", "Collaborative technical rule-making uniting engineers (IETF), nonprofits (ICANN), firms, civil society, and states"),
                            ConceptPair("gov_cyb_m2", "Non-Appropriation (OST Art. II)", "Prohibition barring any nation from claiming territorial sovereignty over the Moon or celestial bodies"),
                            ConceptPair("gov_cyb_m3", "Sovereign Compute", "Domestic public or federated AI supercomputing capacity ensuring equitable access and strategic autonomy")
                        ),
                        historianExplanation = "These concepts explain who sets the rules for internet routing, satellite orbits, and frontier AI infrastructure."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_cyb_3",
                        prompt = "Under Article VI and Article II of the 1967 Outer Space Treaty, why cannot a private billionaire space company simply bypass governments and claim ownership of a lunar crater?",
                        excerpt = "Outer space, including the moon and other celestial bodies, is not subject to national appropriation by claim of sovereignty, by means of use or occupation, or by any other means.",
                        options = listOf(
                            "Because the Outer Space Treaty bans all private companies from building rockets or communications satellites",
                            "Because Article II bars territorial appropriation 'by any other means' and Article VI makes national governments legally responsible for authorizing and continuously supervising all private space actors",
                            "Because the International Criminal Court automatically owns every asteroid in the solar system",
                            "Because ICANN controls physical launch pads under the Budapest Convention"
                        ),
                        correctIndex = 1,
                        historianExplanation = "The Outer Space Treaty intentionally makes states the legal gatekeepers and liability bearers for private space firms, preventing private flags from circumventing non-appropriation.",
                        distractorNudges = mapOf(
                            0 to "Private companies operate legally in space under national authorization and supervision—as seen with commercial telecom and launch firms.",
                            2 to "The ICC prosecutes individual human-rights atrocity crimes on Earth, not celestial property.",
                            3 to "ICANN coordinates internet domain names, not physical orbital launch authorizations."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Outer Space Treaty (1967) & Artemis Accords (2020)", "United Nations & Multilateral Space Partners", "Core legal framework for orbital non-appropriation, state liability, and lunar norms."),
                    HistorianSource("Tallinn Manual 2.0 on the International Law Applicable to Cyber Operations", "NATO CCDCOE / Michael Schmitt (2017)", "Authoritative legal synthesis mapping UN Charter and sovereignty rules onto cyberspace."),
                    HistorianSource("EU AI Act (2024) & Bletchley/Seoul AI Declarations", "European Union & Global AI Safety Summits (2023–2024)", "Foundational regulatory and diplomatic blueprints for risk-tiered frontier AI governance.")
                )
            ),

            // ── LESSON 16 ───────────────────────────────────────────────────
            HistoryLesson(
                id = "gov_m4_multipolar_capstone",
                eraId = "gov_mod4",
                orderInEra = 4,
                title = "The Multipolar Order: Citizens in a Connected World",
                subtitle = "Capstone synthesis: multi-level citizenship across municipalities, constitutions, comparative institutions & global rules in a multipolar century",
                region = "Global Order & Institutions",
                dateLabel = "2020s – Future · Polity & Governance Capstone",
                readMinutes = 6,
                xpReward = 175,
                hookQuestion = "When a single shock—a pandemic, chip shortage, heatwave, or AI disruption—hits your hometown from halfway across the globe, which layer of power actually holds the levers, and how can an ordinary citizen audit them?",
                overviewSummary = "Synthesize the entire Polity curriculum—linking domestic state capacity, constitutional rights, comparative institutional design, and global multilateralism into a practical blueprint for multi-level citizenship.",
                storyCards = listOf(
                    StoryCard(
                        id = "gov_c_cap2_1",
                        chapterLabel = "CHAPTER I · SHOCKS IN A MULTIPOLAR WORLD",
                        heading = "Why Domestic Resilience and Global Rules Are Inseparable",
                        dateStamp = "The 21st-Century Multipolar Reality",
                        narrative = "Neither the unipolar 1990s nor a neatly split Cold War describes our century. We live in a multipolar world where multiple major powers—the United States, China, the European Union, India, and assertive middle powers across Asia, Africa, and Latin America—compete and cooperate simultaneously. When borderless shocks strike—a novel virus, maritime chokepoint disruption, extreme heatwave, or algorithmic deepfake wave—no country can seal itself off completely, yet no global treaty can save a nation that lacks domestic state capacity. Global resilience begins inside capable local clinics, transparent national budgets, and trustworthy courts.",
                        primarySourceQuote = "The destiny of nations is shaped not only by the treaties signed in distant capitals, but by the daily capacity of their institutions and the vigilant conscience of their citizens.",
                        primarySourceAuthor = "Chronicle Comparative Governance Synthesis · After Ambedkar, Ostrom & Sen",
                        globalContextNote = "During COVID-19, countries succeeded best not merely by wealth, but by uniting three layers: honest global scientific data-sharing, rapid national regulatory capacity, and high-trust local public-health delivery.",
                        proScholarNote = "Political scientist Robert Putnam's classic 'Two-Level Games' model (1988) demonstrates that every national leader negotiates simultaneously at two tables—Level I (international diplomats) and Level II (domestic parliaments, voters, and courts)—proving domestic politics and global diplomacy continuously shape each other.",
                        visualKind = StoryVisualKind.INSTITUTIONAL_BALANCE,
                        mythBust = Pair(
                            "In a globalized multipolar era, local municipal elections, national budgets, and domestic courts no longer matter because global elites decide everything.",
                            "Even global treaties only take real effect when enacted by national parliaments, funded in domestic budgets, enforced by independent courts, and audited by local citizens—making domestic institutions MORE vital, not less."
                        ),
                        plainEnglishTakeaway = "In a multipolar world of cross-border shocks, global treaties and domestic state capacity reinforce each other—neither can succeed without the other."
                    ),
                    StoryCard(
                        id = "gov_c_cap2_2",
                        chapterLabel = "CHAPTER II · THE FOUR-LAYER POLITY ARCHITECTURE",
                        heading = "Connecting Constitutions, Systems, Law & Global Order",
                        dateStamp = "Chronicle Polity Capstone Map",
                        narrative = "Step back and view the complete architecture you have mastered across Chronicle's Polity discipline. Layer 1—Constitutionalism & Rule of Law—sets the supreme moral and procedural boundaries protecting human dignity against arbitrary power. Layer 2—Comparative Political Systems—engineers electoral rules, federalism, and veto checks that keep representation fair and peaceful. Layer 3—Domestic Governance—turns written laws into lived services through capable street-level bureaucrats, honest budgets, open DPI, and Jan Sunwai social audits. Layer 4—Global Institutions—manages borderless trade, security, climate, and AI commons where no lone nation suffices.",
                        primarySourceQuote = "However good a Constitution may be, it is sure to turn out bad because those who are called to work it, happen to be a bad lot. However bad a Constitution may be, it may turn out to be good if those who are called to work it, happen to be a good lot.",
                        primarySourceAuthor = "Dr. B. R. Ambedkar · Constituent Assembly Closing Speech (25 November 1949)",
                        globalContextNote = "From subsidiarity in the European Union to India's 73rd/74th Panchayat amendments and Elinor Ostrom's nested commons, every durable democracy obeys one geometric rule: solve problems at the lowest capable level, and coordinate upward only where borders spill over.",
                        proScholarNote = "This mirrors the constitutional principle of Subsidiarity (Treaty on European Union Article 5(3))—guarding local democratic agency while authorizing higher federal or global governance strictly for transboundary collective-action problems.",
                        visualKind = StoryVisualKind.CAUSAL_RIPPLE,
                        plainEnglishTakeaway = "Constitutional rights, comparative institutions, capable local governance, and global cooperation form one nested four-layer ecosystem—guided by subsidiarity."
                    ),
                    StoryCard(
                        id = "gov_c_cap2_3",
                        chapterLabel = "CHAPTER III · MULTI-LEVEL CITIZENSHIP",
                        heading = "How Informed Citizens Audit Power at Every Scale",
                        dateStamp = "From Spectator to Constitutional Steward",
                        narrative = "Armed with institutional literacy, you no longer read politics as mere personality drama or partisan noise—you see the underlying machinery. When a city road crumbles, you check ward budgets and social-audit records. When an executive decree bypasses debate, you apply proportionality, natural justice, and separation-of-powers checks. When a global summit pledges climate funds or AI safety rules, you inspect whether procedural transparency, domestic capacity, and citizen voice back the headline. Democracy—from a village Gram Sabha to the global commons—survives only when informed citizens treat constitutional accountability as a daily craft.",
                        globalContextNote = "Around the world, open-budget portals, citizens' assemblies, investigative newsrooms, and transnational rights networks prove that ordinary people armed with data and institutional literacy remain the ultimate fourth-branch guardian.",
                        proScholarNote = "Amartya Sen (The Idea of Justice, 2009) defines democracy fundamentally as 'government by public reasoning'—meaning informed, cross-cutting citizen scrutiny is not an optional accessory to institutions, but their living engine.",
                        visualKind = StoryVisualKind.CIVILIZATION_COMPARISON,
                        plainEnglishTakeaway = "True civic mastery means auditing power across every layer—local ward, national budget and court, and global treaty—turning passive spectatorship into active public reasoning."
                    )
                ),
                challenges = listOf(
                    HistoryChallenge.ChronologyOrder(
                        id = "gov_ch_cap2_1",
                        prompt = "Order these foundational syntheses of constitutional stewardship and multi-level governance chronologically.",
                        eventsInCorrectOrder = listOf(
                            ChronologyEventItem("gov_cap2_o1", "Dr. B. R. Ambedkar reminds the Constituent Assembly that constitutional survival depends on the people who work it", "1949"),
                            ChronologyEventItem("gov_cap2_o2", "Robert Putnam publishes the 'Two-Level Games' model linking domestic politics and international diplomacy", "1988"),
                            ChronologyEventItem("gov_cap2_o3", "Amartya Sen defines democracy as 'government by public reasoning' in The Idea of Justice", "2009")
                        ),
                        historianExplanation = "Across six decades, constitutional framers, political scientists, and economists converged on one truth: formal institutions endure only when coupled with active domestic and global public reasoning."
                    ),
                    HistoryChallenge.ConceptMatch(
                        id = "gov_ch_cap2_2",
                        prompt = "Match each multi-level governance principle with its exact analytical role.",
                        pairs = listOf(
                            ConceptPair("gov_cap2_m1", "Subsidiarity", "Solving public problems at the most local capable level and scaling upward only for cross-border spillovers"),
                            ConceptPair("gov_cap2_m2", "Two-Level Games", "Robert Putnam's model showing leaders must satisfy international counterparts and domestic legislatures simultaneously"),
                            ConceptPair("gov_cap2_m3", "Multipolarity", "Global power distribution shared across multiple major centers rather than one superpower or two rigid Cold War blocs")
                        ),
                        historianExplanation = "Subsidiarity, two-level diplomacy, and multipolar navigation tie together local, national, and international governance."
                    ),
                    HistoryChallenge.SourceQuestion(
                        id = "gov_ch_cap2_3",
                        prompt = "Synthesizing Dr. Ambedkar's 1949 warning with Robert Putnam's Two-Level Games and Elinor Ostrom's polycentricity, what is the strongest conclusion about 21st-century governance?",
                        excerpt = "However good a Constitution may be, it is sure to turn out bad because those who are called to work it, happen to be a bad lot.",
                        options = listOf(
                            "Written constitutions and international treaties are completely worthless and should be replaced by informal personal rule",
                            "Durable governance depends on nesting well-designed constitutional and global rules with capable domestic administration and vigilant, informed citizen voice at every scale",
                            "Only a single centralized world government can manage municipal schools, national budgets, and climate policy",
                            "Domestic courts and local budgets have zero connection to international trade, climate, or AI treaties"
                        ),
                        correctIndex = 1,
                        historianExplanation = "Well-engineered rules, capable administration, global coordination, and active public reasoning reinforce one another across every tier of modern polity.",
                        distractorNudges = mapOf(
                            0 to "Ambedkar championed constitutional design fiercely—his point was that great texts ALSO require ethical institutions and active civic fidelity.",
                            2 to "Ostrom's polycentricity and subsidiarity prove over-centralization fails; nested multi-level governance outperforms monolithic control.",
                            3 to "Putnam's Two-Level Games shows global treaties only work when financed, litigated, and implemented domestically."
                        )
                    )
                ),
                sources = listOf(
                    HistorianSource("Diplomacy and Domestic Politics: The Logic of Two-Level Games", "Robert D. Putnam (International Organization, 1988)", "Foundational model connecting domestic institutions with international treaty bargaining."),
                    HistorianSource("The Idea of Justice", "Amartya Sen (2009)", "Articulates democracy as continuous public reasoning across local and global scales."),
                    HistorianSource("Constituent Assembly Closing Address & Treaty on European Union Art. 5", "Dr. B. R. Ambedkar (1949) & EU Subsidiarity Clause", "Anchor civic constitutional stewardship and multi-level subsidiarity.")
                )
            )
        )
    )
}

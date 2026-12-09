package com.example.data.curriculum

import android.content.Context
import android.util.Log
import com.example.model.CausalDominoCard
import com.example.model.CausalDominoData
import com.example.model.CausalRole
import com.example.model.ConstraintDilemmaData
import com.example.model.DilemmaOption
import com.example.model.ForensicPhrase
import com.example.model.ForensicSourceLabData
import com.example.model.ForensicTagType
import com.example.model.GlobalTimeSlice
import com.example.model.LessonEnrichment
import com.example.model.LivingLegacyBridge
import com.example.model.RashomonAccount
import com.example.model.RashomonBriefingData
import com.example.model.SocraticThesisData
import com.example.model.ThesisArgumentPiece
import org.json.JSONArray
import org.json.JSONObject

data class LoadedContentPack(
    val packId: String = "chronicle-core-world-history",
    val packVersion: String = "2.0.0",
    val license: String = "CC-BY-SA-4.0 / Open Education",
    val enrichmentsByLessonId: Map<String, LessonEnrichment> = emptyMap(),
    val globalTimeSlices: List<GlobalTimeSlice> = emptyList(),
    val thesisByEraId: Map<String, SocraticThesisData> = emptyMap()
)

object ContentPackLoader {
    private const val TAG = "ContentPackLoader"
    const val CORE_WORLD_PACK_ASSET = "packs/core_pack_v2.json"
    const val INDIAN_HISTORY_PACK_ASSET = "packs/indian_history_pack_v1.json"
    const val INDIAN_POLITY_PACK_ASSET = "packs/indian_polity_pack_v1.json"
    const val COMPARATIVE_POLITY_PACK_ASSET = "packs/comparative_polity_pack_v1.json"
    const val CONSTITUTIONAL_THEORY_PACK_ASSET = "packs/constitutional_theory_pack_v1.json"
    const val GOVERNANCE_GLOBAL_PACK_ASSET = "packs/governance_global_pack_v1.json"
    const val LOGIC_EPISTEMOLOGY_PACK_ASSET = "packs/logic_epistemology_pack_v1.json"
    const val ETHICS_MORAL_PACK_ASSET = "packs/ethics_moral_pack_v1.json"
    const val METAPHYSICS_MIND_PACK_ASSET = "packs/metaphysics_mind_pack_v1.json"
    const val GLOBAL_PHILOSOPHY_PACK_ASSET = "packs/global_philosophy_pack_v1.json"

    private val cacheByAssetPath = java.util.concurrent.ConcurrentHashMap<String, LoadedContentPack>()

    fun getPack(context: Context? = null): LoadedContentPack =
        loadPack(context, CORE_WORLD_PACK_ASSET)

    fun getPackForCourse(context: Context? = null, courseId: String): LoadedContentPack {
        val assetPath = CourseRegistry.subtopicById(courseId)?.packAssetPath
            ?.takeIf { it.isNotBlank() }
            ?: CORE_WORLD_PACK_ASSET
        return loadPack(context, assetPath)
    }

    fun loadAllLivePacks(context: Context): Map<String, LoadedContentPack> =
        CourseRegistry.liveCourses.associate { course ->
            course.id to loadPack(context, course.packAssetPath)
        }

    fun loadPack(context: Context?, assetPath: String): LoadedContentPack {
        cacheByAssetPath[assetPath]?.let { return it }
        if (context == null) return LoadedContentPack()
        return synchronized(this) {
            cacheByAssetPath[assetPath]?.let { return it }
            val loaded = parseFromAssets(context.applicationContext, assetPath)
            cacheByAssetPath[assetPath] = loaded
            loaded
        }
    }

    private fun parseFromAssets(context: Context, assetPath: String): LoadedContentPack {
        return try {
            val rawJson = context.assets.open(assetPath).bufferedReader().use { it.readText() }
            parseFromJsonString(rawJson)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse bundled content pack: $assetPath", e)
            LoadedContentPack()
        }
    }

    fun parseFromJsonString(rawJson: String): LoadedContentPack {
        val root = JSONObject(rawJson)

        val slices = parseTimeSlices(root.optJSONArray("globalTimeSlices"))
        val theses = parseThesisDefenses(root.optJSONArray("eraThesisDefenses"))
            .associateBy { it.eraId }
        val enrichments = parseLessonEnrichments(root.optJSONArray("lessonEnrichments"))
            .associateBy { it.lessonId }

        return LoadedContentPack(
            packId = root.optString("packId", "chronicle-core-world-history"),
            packVersion = root.optString("packVersion", "2.0.0"),
            license = root.optString("license", "CC-BY-SA-4.0"),
            enrichmentsByLessonId = enrichments,
            globalTimeSlices = slices,
            thesisByEraId = theses
        )
    }

    private fun parseTimeSlices(array: JSONArray?): List<GlobalTimeSlice> {
        if (array == null) return emptyList()
        val list = mutableListOf<GlobalTimeSlice>()
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            val trackObj = obj.optJSONObject("trackEvents")
            val trackMap = mutableMapOf<String, String>()
            if (trackObj != null) {
                val keys = trackObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    trackMap[key] = trackObj.optString(key)
                }
            }
            list.add(
                GlobalTimeSlice(
                    id = obj.getString("id"),
                    yearNumeric = obj.getInt("yearNumeric"),
                    yearLabel = obj.getString("yearLabel"),
                    sliceTitle = obj.getString("sliceTitle"),
                    populationCenters = obj.getString("populationCenters"),
                    dominantTechnologies = obj.getString("dominantTechnologies"),
                    activeTradeCorridors = obj.getString("activeTradeCorridors"),
                    trackEvents = trackMap
                )
            )
        }
        return list.sortedBy { it.yearNumeric }
    }

    private fun parseThesisDefenses(array: JSONArray?): List<SocraticThesisData> {
        if (array == null) return emptyList()
        val list = mutableListOf<SocraticThesisData>()
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            list.add(
                SocraticThesisData(
                    eraId = obj.getString("eraId"),
                    debatePrompt = obj.getString("debatePrompt"),
                    schoolsContext = obj.getString("schoolsContext"),
                    claims = parseThesisPieces(obj.optJSONArray("claims")),
                    evidenceOptions = parseThesisPieces(obj.optJSONArray("evidenceOptions")),
                    rebuttalOptions = parseThesisPieces(obj.optJSONArray("rebuttalOptions"))
                )
            )
        }
        return list
    }

    private fun parseThesisPieces(array: JSONArray?): List<ThesisArgumentPiece> {
        if (array == null) return emptyList()
        val list = mutableListOf<ThesisArgumentPiece>()
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            list.add(
                ThesisArgumentPiece(
                    id = obj.getString("id"),
                    slot = obj.getString("slot"),
                    label = obj.getString("label"),
                    rigorPoints = obj.getInt("rigorPoints"),
                    feedback = obj.getString("feedback"),
                    linkedLessonId = obj.optString("linkedLessonId", "").ifBlank { null }
                )
            )
        }
        return list
    }

    private fun parseLessonEnrichments(array: JSONArray?): List<LessonEnrichment> {
        if (array == null) return emptyList()
        val list = mutableListOf<LessonEnrichment>()
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            val tagsArray = obj.optJSONArray("themeTags")
            val tags = buildList {
                if (tagsArray != null) {
                    for (t in 0 until tagsArray.length()) add(tagsArray.getString(t))
                }
            }
            val bridgeObj = obj.getJSONObject("modernBridge")
            val bridge = LivingLegacyBridge(
                headline = bridgeObj.getString("headline"),
                modernConnection = bridgeObj.getString("modernConnection"),
                everydayExample = bridgeObj.getString("everydayExample")
            )

            list.add(
                LessonEnrichment(
                    lessonId = obj.getString("lessonId"),
                    masteryTier = obj.optInt("masteryTier", 1),
                    themeTags = tags,
                    yearStart = obj.optInt("yearStart", 0),
                    yearEnd = obj.optInt("yearEnd", 0),
                    modernBridge = bridge,
                    audioBriefingScript = obj.optString("audioBriefingScript", ""),
                    causalDomino = obj.optJSONObject("causalDomino")?.let(::parseCausalDomino),
                    forensicLab = obj.optJSONObject("forensicLab")?.let(::parseForensicLab),
                    dilemma = obj.optJSONObject("dilemma")?.let(::parseDilemma),
                    rashomon = obj.optJSONObject("rashomon")?.let(::parseRashomon),
                    codexConceptTitle = obj.optString("codexConceptTitle", ""),
                    codexConceptSummary = obj.optString("codexConceptSummary", "")
                )
            )
        }
        return list
    }

    private fun parseCausalDomino(obj: JSONObject): CausalDominoData {
        val chainArray = obj.getJSONArray("orderedChain")
        val cards = buildList {
            for (i in 0 until chainArray.length()) {
                val c = chainArray.getJSONObject(i)
                val roleName = c.getString("role")
                val role = CausalRole.entries.firstOrNull { it.name == roleName } ?: CausalRole.TRIGGER
                add(
                    CausalDominoCard(
                        id = c.getString("id"),
                        title = c.getString("title"),
                        role = role,
                        explanation = c.getString("explanation")
                    )
                )
            }
        }
        return CausalDominoData(
            id = obj.getString("id"),
            catalystTitle = obj.getString("catalystTitle"),
            catalystDate = obj.getString("catalystDate"),
            orderedChain = cards,
            socraticSynthesis = obj.getString("socraticSynthesis")
        )
    }

    private fun parseForensicLab(obj: JSONObject): ForensicSourceLabData {
        val phrasesArray = obj.getJSONArray("phrases")
        val phrases = buildList {
            for (i in 0 until phrasesArray.length()) {
                val p = phrasesArray.getJSONObject(i)
                val tagName = p.getString("correctTag")
                val tag = ForensicTagType.entries.firstOrNull { it.name == tagName } ?: ForensicTagType.FACTUAL_CLAIM
                add(
                    ForensicPhrase(
                        id = p.getString("id"),
                        phrase = p.getString("phrase"),
                        correctTag = tag,
                        explanation = p.getString("explanation")
                    )
                )
            }
        }
        return ForensicSourceLabData(
            id = obj.getString("id"),
            documentTitle = obj.getString("documentTitle"),
            documentOrigin = obj.getString("documentOrigin"),
            fullExcerpt = obj.getString("fullExcerpt"),
            phrases = phrases,
            historianTakeaway = obj.getString("historianTakeaway")
        )
    }

    private fun parseDilemma(obj: JSONObject): ConstraintDilemmaData {
        val constraintsArray = obj.getJSONArray("constraints")
        val constraints = buildList {
            for (i in 0 until constraintsArray.length()) add(constraintsArray.getString(i))
        }
        val optionsArray = obj.getJSONArray("options")
        val options = buildList {
            for (i in 0 until optionsArray.length()) {
                val o = optionsArray.getJSONObject(i)
                add(
                    DilemmaOption(
                        id = o.getString("id"),
                        label = o.getString("label"),
                        tradeOffSummary = o.getString("tradeOffSummary"),
                        consequence = o.getString("consequence"),
                        matchedHistoricalChoice = o.getBoolean("matchedHistoricalChoice")
                    )
                )
            }
        }
        return ConstraintDilemmaData(
            id = obj.getString("id"),
            roleTitle = obj.getString("roleTitle"),
            setting = obj.getString("setting"),
            scenario = obj.getString("scenario"),
            constraints = constraints,
            options = options,
            historicalOutcome = obj.getString("historicalOutcome")
        )
    }

    private fun parseRashomon(obj: JSONObject): RashomonBriefingData {
        val accountsArray = obj.getJSONArray("accounts")
        val accounts = buildList {
            for (i in 0 until accountsArray.length()) {
                val a = accountsArray.getJSONObject(i)
                add(
                    RashomonAccount(
                        id = a.getString("id"),
                        speakerRole = a.getString("speakerRole"),
                        vantagePoint = a.getString("vantagePoint"),
                        accountText = a.getString("accountText")
                    )
                )
            }
        }
        val optArray = obj.getJSONArray("divergenceOptions")
        val options = buildList {
            for (i in 0 until optArray.length()) add(optArray.getString(i))
        }
        return RashomonBriefingData(
            id = obj.getString("id"),
            eventTitle = obj.getString("eventTitle"),
            dateLabel = obj.getString("dateLabel"),
            accounts = accounts,
            factualConsensus = obj.getString("factualConsensus"),
            valueDivergencePrompt = obj.getString("valueDivergencePrompt"),
            divergenceOptions = options,
            correctDivergenceIndex = obj.getInt("correctDivergenceIndex"),
            historianSynthesis = obj.getString("historianSynthesis")
        )
    }
}

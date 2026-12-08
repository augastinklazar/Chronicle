# Chronicle 10x — Master Upgrade Specification (Google AI Studio Neon)

> **Usage Note:** Paste this specification into **Google AI Studio Neon** against the existing `augastinklazar/chronicle` Android repository (`Kotlin`, `Jetpack Compose`, `Room`, `Firebase/Firestore`). Execute the work in the exact phase order below so schema migrations, security rules, UI wiring, and unit tests stay green at every step.

---

## 0. System Context & Non-Negotiable Constraints

You are upgrading **Chronicle**, an offline-first Android World History learning app built with Kotlin, Jetpack Compose, Room, and Firebase/Firestore. The app already has a v2 structural foundation (`core_pack_v2.json`, `FsrsScheduler.kt`, `LessonProLabBlocks.kt`, `ThesisDefenseScreen.kt`, `AudioBriefingPlayer.kt`, `CodexVisualComponents.kt`).

**Strict Guardrails:**
1. **Preserve the Editorial Aesthetic:** Keep the "Scholar's Desk & Living Museum" identity (`Playfair Display`, `Plus Jakarta Sans`, `JetBrains Mono`), era-adaptive color palettes in `Theme.kt`, subtle haptics, and zero-clutter reading mode. Do **not** add countdown timers, hearts/lives, childish mascots, or noisy arcade gamification.
2. **Offline-First Integrity:** Every new feature must work 100% offline via Room + bundled assets (`app/src/main/assets/packs/core_pack_v2.json`) and sync incrementally when authenticated.
3. **Safe Schema Evolution:** Do not use destructive migrations. Provide an explicit Room `MIGRATION_2_3` for any new tables/columns.
4. **Build & Test Discipline:** Every phase must compile cleanly and pass all unit tests (`./gradlew testDebugUnitTest`) and Firestore rule tests (`firestore.test.js`).

---

## Phase 1: Critical Logic Bugs & Data Integrity Fixes

### 1.1 Fix FSRS Scheduling & Dead Initialization Branch
* **Target Files:**
  * `app/src/main/java/com/example/data/local/FsrsScheduler.kt`
  * `app/src/main/java/com/example/data/ChronicleRepository.kt`
* **Requirements:**
  1. In `ChronicleRepository.seedCodexAndCausalForLesson()`, change initial seeding of `CodexMemoryEntity` from `reps = 1` to **`reps = 0`** so newly unlocked concepts properly enter the initial-learning branch on their first review.
  2. Upgrade `FsrsScheduler.kt` from its custom linear multiplier to the **standard FSRS-4.5 (17-weight) algorithm** using the canonical default parameters (`w[0..16]`), implementing:
     * Initial stability $S_0(G) = w_{G-1}$ and initial difficulty $D_0(G) = w_4 - (G - 3) \cdot w_5$ (clamped to $[1.0, 10.0]$).
     * Retrievability $R(t, S) = (1 + \text{FACTOR} \cdot t / S)^{\text{DECAY}}$ with `DECAY = -0.5` and `FACTOR = 19.0 / 81.0`.
     * Standard post-recall stability $S'_r(D, S, R, G)$, post-lapse stability $S'_f(D, S, R)$, and mean-reverting difficulty update $D'$.
     * Next interval calculation targeting `desiredRetention = 0.90`.

### 1.2 Prevent Infinite XP / Telemetry Farming in Socratic Thesis Defense
* **Target Files:**
  * `app/src/main/java/com/example/data/local/ChronicleEntities.kt`
  * `app/src/main/java/com/example/data/local/ChronicleDao.kt`
  * `app/src/main/java/com/example/data/local/ChronicleDatabase.kt`
  * `app/src/main/java/com/example/data/ChronicleRepository.kt`
  * `app/src/main/java/com/example/ui/screens/JourneyMapScreen.kt`
* **Requirements:**
  1. Add a new Room entity `ThesisDefenseEntity` (table: `thesis_defenses`):
     * `eraId: String` (`@PrimaryKey`)
     * `bestRigorScore: Int`
     * `attempts: Int`
     * `completedAtEpochMs: Long`
     * `selectedClaimId: String`
     * `selectedEvidenceId: String`
     * `selectedRebuttalId: String`
  2. Bump `ChronicleDatabase` from version `2` to version `3` and implement `MIGRATION_2_3` creating `thesis_defenses`.
  3. Update `ChronicleRepository.recordThesisDefense(eraId: String, rigorScore: Int, ...)`:
     * Look up existing `ThesisDefenseEntity` by `eraId`.
     * Award full XP, `synthesisScore` boost, and increment `thesesDefendedCount` **only on the first successful defense** for that `eraId`.
     * On subsequent replays, award XP/telemetry delta **only if `rigorScore > existing.bestRigorScore`** (proportional to improvement), and never increment `thesesDefendedCount` again for the same era.
  4. In `JourneyMapScreen.kt`, gate the **Tier 5 Socratic Thesis Defense** CTA on `eraState.isMastered` (all lessons in the era completed). If the era is unlocked but not yet mastered, display the card as locked with a clear progress indicator (e.g., *"Complete all 4 lessons in this era to unlock the Tier 5 Thesis Defense"*), or optionally allow a clearly labeled **"Preview Mode (No XP)"** toggle.

### 1.3 Fix Forensic Lab Substring Mismatches
* **Target File:** `app/src/main/assets/packs/core_pack_v2.json`
* **Requirements:**
  1. Fix `fp_s1` in `era1_sumer` and `fp_d1` in `era5_digital` so that every `phrase` value in `forensicLab.phrases` is an **exact, case-sensitive substring** of its parent `fullExcerpt`.
  2. Upgrade `ForensicLabBlockView` in `LessonProLabBlocks.kt` to render the `fullExcerpt` using `AnnotatedString` with inline highlight spans for discovered/tagged phrases (color-coded by tag: *Author Bias*, *Target Audience*, *Economic Motive*, *Factual Claim*), in addition to the interactive chip selectors.

---

## Phase 2: Close UI Wiring, Navigation & Cloud Sync Gaps

### 2.1 Activate the `CausalLinkEntity` Pipeline in the UI
* **Target Files:**
  * `app/src/main/java/com/example/ui/screens/ArchiveScreen.kt`
  * `app/src/main/java/com/example/ui/components/CodexVisualComponents.kt`
  * `app/src/main/java/com/example/viewmodel/ChronicleViewModel.kt`
* **Requirements:**
  1. `uiState.causalLinks` is already populated in `ChronicleViewModel`—wire it into the UI in two places:
     * **Personal Codex (`ArchiveScreen.kt`):** Add a **"Causal Web"** tab/section alongside the FSRS Review Queue and Scholar Notebook. Render unlocked directed edges (`Cause -> Effect`) grouped by era/theme with relationship labels (e.g., *Immediate Trigger*, *Structural Precondition*, *Long-Term Ripple*) and tap-to-inspect cards linking back to the relevant Codex concepts.
     * **Knowledge Constellation (`CodexVisualComponents.kt`):** Draw subtle connecting edges between related lesson nodes when a thematic thread (e.g., *Trade & Networks*, *Science & Print*) is active.

### 2.2 Unlock Non-Linear Exploration for Curious Beginners
* **Target Files:**
  * `app/src/main/java/com/example/ui/screens/JourneyMapScreen.kt`
  * `app/src/main/java/com/example/data/ChronicleRepository.kt`
* **Requirements:**
  1. Relax the rigid v1 linear era lock (`previousEraCompleted`) so that:
     * **Lesson 1 (Tier 1 Orientation)** of every era—or any lesson matching an active **Knowledge Constellation** thematic filter—is directly playable without forcing the learner to finish every prior era first.
     * Keep a clear **"Recommended Path"** badge on the next sequential lesson so complete beginners still have an effortless guided track, while curious learners can jump across eras by theme.

### 2.3 Complete Cross-Device Cloud Sync (Firestore)
* **Target Files:**
  * `app/src/main/java/com/example/data/cloud/CloudSyncDataSource.kt`
  * `app/src/main/java/com/example/data/ChronicleRepository.kt`
  * `firestore.rules`
  * `firebase-blueprint.json`
  * `firestore.test.js`
* **Requirements:**
  1. Sync `thesesDefendedCount` and `thesis_defenses` records to Firestore (`/users/{uid}/thesisDefenses/{eraId}`).
  2. Sync `codex_memory` FSRS states to `/users/{uid}/codex/{conceptId}` and `source_annotations` to `/users/{uid}/annotations/{annotationId}` using last-write-wins (`updatedAtEpochMs`) conflict resolution.
  3. Update `firestore.rules` with strict per-user ownership checks, schema validation, and numeric bounds for the new subcollections, and add corresponding allow/deny test cases in `firestore.test.js`.

---

## Phase 3: Content Depth Expansion (Zero-to-Pro Completeness)

### 3.1 Expand `core_pack_v2.json` to 100% Lesson Lab Coverage
* **Target File:** `app/src/main/assets/packs/core_pack_v2.json`
* **Requirements:**
  1. **Pro Reasoning Labs (20/20 Lessons):** Currently 11 of 20 lessons have zero Pro Labs. Add at least **one rich Pro Reasoning Lab** to every single lesson across Eras 1–5 so all 20 lessons feature interactive reasoning beyond classic checkpoints. Ensure every Era contains all four archetypes:
     * **Causal Domino Chain** (4–5 ordered cards distinguishing preconditions, triggers, and ripple effects, with Socratic feedback per misplacement)
     * **Primary Source Forensic Lab** (authentic translated excerpt with 3–4 exact-substring phrases tagged for bias, motive, audience, or claim)
     * **Constraint-Based Dilemma** (3 realistic historical choices with explicit trade-offs + *"What History Actually Chose"* reveal)
     * **Rashomon Multi-Perspective Brief** (2–3 distinct historical viewpoints + fact-agreement vs. value-divergence prompt)
  2. **Synchronized Chrono-Atlas (`globalTimeSlices`):** Expand from 6 slices to **14 Global Time Slices** spanning `3000 BCE` to `2000 CE` (e.g., `3000 BCE`, `1200 BCE`, `500 BCE`, `200 BCE`, `100 CE`, `500 CE`, `800 CE`, `1250 CE`, `1492 CE`, `1650 CE`, `1789 CE`, `1860 CE`, `1919 CE`, `1969 CE`), each comparing all 3 pinned region tracks with population centers, dominant technologies, and active trade corridors.
  3. **90-Second Audio Micro-Narratives:** Expand `audioBriefingScript` across all 20 lessons from ~65 words to **180–220 words (~80–95 seconds of spoken TTS)** written in vivid, jargon-free narrative prose suitable for hands-free commute listening.
  4. **Codex-Powered Socratic Thesis Defense (`ThesisDefenseScreen.kt` + `core_pack_v2.json`):** Expand each era's Claim, Evidence, and Rebuttal slots from 2 static choices to **4 nuanced choices** (1 strong/rigorous, 1 partially valid/overgeneralized, 1 anachronistic/unsupported, 1 counter-school interpretation). Visually tag Evidence options that correspond to concepts/sources the learner has already unlocked in their **Personal Codex** (`Unlocked in Codex` badge).

---

## Phase 4: Automated Test Suite & Verification

* **Target Files:**
  * `app/src/test/java/com/example/ExampleRobolectricTest.kt`
  * `app/src/test/java/com/example/FsrsSchedulerTest.kt` *(new)*
  * `app/src/test/java/com/example/ContentPackIntegrityTest.kt` *(new)*
  * `app/src/test/java/com/example/ChronicleMigrationTest.kt` *(new)*
* **Requirements:**
  1. **Fix Baseline Test:** Update `ExampleRobolectricTest.kt` to assert `"Chronicle: World History"` (matching `res/values/strings.xml`) instead of `"My Application"`.
  2. **Add `FsrsSchedulerTest.kt`:** Verify initial stability/difficulty when `reps == 0`, interval growth across `Again / Hard / Good / Easy` ratings, lapse handling, and difficulty clamping to `[1.0, 10.0]`.
  3. **Add `ContentPackIntegrityTest.kt`:** Parse `core_pack_v2.json` and assert:
     * All 20 lesson IDs exist and match `WorldHistoryCatalog`.
     * 20/20 lessons have at least 1 Pro Lab, a non-empty `livingLegacy`, and an `audioBriefingScript` of at least 150 words.
     * Every `forensicLab.phrases[].phrase` is an exact substring of `forensicLab.fullExcerpt`.
     * At least 12 `globalTimeSlices` exist in chronological order.
     * Every era's Thesis Defense has at least 3 options per slot (Claim, Evidence, Rebuttal).
  4. **Add `ChronicleMigrationTest.kt`:** Verify Room `MIGRATION_1_2` and `MIGRATION_2_3` preserve existing user progress and properly initialize `thesis_defenses`.

---

## Acceptance Checklist (Confirm Before Finishing)
- [ ] `./gradlew testDebugUnitTest` passes with 0 failures.
- [ ] `firestore.test.js` passes all security rule assertions including `codex`, `annotations`, and `thesisDefenses`.
- [ ] Completing a lesson seeds `CodexMemoryEntity` with `reps = 0` and populates `causal_links`, which render live in `ArchiveScreen`.
- [ ] Replaying an era's Thesis Defense does not grant infinite XP or inflate `thesesDefendedCount`.
- [ ] All 20 lessons have interactive Pro Labs, ~90-second audio briefings, and valid inline-highlighted forensic excerpts.
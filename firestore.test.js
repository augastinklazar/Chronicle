const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_scholar_1";
const BOB_UID = "bob_scholar_2";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validCreatePayload(uid, overrides = {}) {
  const past = new Date(Date.now() - 2000);
  return {
    userId: uid,
    completedLessonIds: ["era1_sumer"],
    bookmarkedSourceIds: ["era1_sumer_s2"],
    totalXp: 120,
    currentStreakDays: 1,
    longestStreakDays: 1,
    lastActivityEpochDay: 20400,
    chronologyScore: 25,
    causalityScore: 20,
    geographyScore: 15,
    sourceAnalysisScore: 30,
    synthesisScore: 10,
    activeTier: 2,
    thesesDefendedCount: 1,
    createdAt: past,
    updatedAt: past,
    ...overrides,
  };
}

function validCodexPayload(conceptId, overrides = {}) {
  return {
    conceptId,
    lessonId: "era1_sumer",
    eraId: "era_1",
    title: "Cuneiform & Base-60 Ledgers",
    summary: "Sumerian clay accounting evolved into writing.",
    stability: 3.7145,
    difficulty: 5.1618,
    elapsedDays: 0,
    lastReviewEpochDay: 20400,
    nextReviewEpochDay: 20404,
    lapses: 0,
    reps: 1,
    updatedAtEpochMs: 1700000000000,
    ...overrides,
  };
}

function validAnnotationPayload(annotationId, overrides = {}) {
  return {
    annotationId,
    lessonId: "era1_sumer",
    lessonTitle: "Sumer & Cuneiform",
    sourceTitle: "Prologue to the Code of Hammurabi",
    excerpt: "inscribed 282 rulings in public stone",
    tagType: "Target Audience",
    note: "Public display signaled royal legitimacy.",
    createdAtEpochMs: 1700000000000,
    updatedAtEpochMs: 1700000001000,
    ...overrides,
  };
}

function validThesisPayload(eraId, overrides = {}) {
  return {
    eraId,
    bestRigorScore: 95,
    attempts: 1,
    completedAtEpochMs: 1700000000000,
    selectedClaimId: "e1_c1",
    selectedEvidenceId: "e1_e1",
    selectedRebuttalId: "e1_r1",
    updatedAtEpochMs: 1700000000000,
    ...overrides,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write /users/{userId} or subcollections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set(validCreatePayload(ALICE_UID))
  );
  await assertFails(unauthDb.collection("users").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("codex").doc("codex_era1_sumer").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("annotations").doc("ann_1").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("thesisDefenses").doc("era_1").get()
  );
});

test("Owner can CRUD progress, codex, annotations, and thesisDefenses subcollections", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const userDoc = aliceDb.collection("users").doc(ALICE_UID);

  await assertSucceeds(userDoc.set(validCreatePayload(ALICE_UID)));
  await assertSucceeds(userDoc.get());

  await assertSucceeds(
    userDoc.update({
      completedLessonIds: ["era1_sumer", "era1_nile"],
      bookmarkedSourceIds: ["era1_sumer_s2"],
      totalXp: 240,
      currentStreakDays: 2,
      longestStreakDays: 2,
      lastActivityEpochDay: 20401,
      chronologyScore: 45,
      causalityScore: 40,
      geographyScore: 35,
      sourceAnalysisScore: 55,
      synthesisScore: 30,
      activeTier: 3,
      thesesDefendedCount: 2,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Subcollection: codex
  const codexRef = userDoc.collection("codex").doc("codex_era1_sumer");
  await assertSucceeds(codexRef.set(validCodexPayload("codex_era1_sumer")));
  await assertSucceeds(userDoc.collection("codex").get());

  // Subcollection: annotations
  const annRef = userDoc.collection("annotations").doc("ann_sumer_1");
  await assertSucceeds(annRef.set(validAnnotationPayload("ann_sumer_1")));
  await assertSucceeds(userDoc.collection("annotations").get());

  // Subcollection: thesisDefenses
  const thesisRef = userDoc.collection("thesisDefenses").doc("era_1");
  await assertSucceeds(thesisRef.set(validThesisPayload("era_1")));
  await assertSucceeds(userDoc.collection("thesisDefenses").get());

  await assertSucceeds(codexRef.delete());
  await assertSucceeds(annRef.delete());
  await assertSucceeds(thesisRef.delete());
  await assertSucceeds(userDoc.delete());
});

test("Rejects cross-user subcollection access, ghost fields, out-of-range scores, and invalid bounds", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const bobDoc = ctx.firestore().collection("users").doc(BOB_UID);
    await bobDoc.set(validCreatePayload(BOB_UID));
    await bobDoc.collection("codex").doc("codex_era1_sumer").set(validCodexPayload("codex_era1_sumer"));
    await bobDoc.collection("annotations").doc("ann_1").set(validAnnotationPayload("ann_1"));
    await bobDoc.collection("thesisDefenses").doc("era_1").set(validThesisPayload("era_1"));
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobUser = aliceDb.collection("users").doc(BOB_UID);
  const aliceUser = aliceDb.collection("users").doc(ALICE_UID);

  // Cross-user denials
  await assertFails(bobUser.get());
  await assertFails(bobUser.collection("codex").doc("codex_era1_sumer").get());
  await assertFails(bobUser.collection("annotations").doc("ann_1").get());
  await assertFails(bobUser.collection("thesisDefenses").doc("era_1").get());
  await assertFails(
    bobUser.collection("thesisDefenses").doc("era_1").set(validThesisPayload("era_1"))
  );

  // Listing /users collection is denied
  await assertFails(aliceDb.collection("users").get());

  // Invalid bounds on subcollections
  await assertFails(
    aliceUser
      .collection("codex")
      .doc("codex_era1_sumer")
      .set(validCodexPayload("codex_era1_sumer", { difficulty: 15.0 }))
  );
  await assertFails(
    aliceUser
      .collection("thesisDefenses")
      .doc("era_1")
      .set(validThesisPayload("era_1", { bestRigorScore: 150 }))
  );
  await assertFails(
    aliceUser
      .collection("thesisDefenses")
      .doc("era_1")
      .set(validThesisPayload("era_1", { eraId: "era_2" }))
  );
  await assertFails(
    aliceUser
      .collection("annotations")
      .doc("ann_1")
      .set(validAnnotationPayload("ann_1", { extraField: "hack" }))
  );

  // Ghost fields & immutable createdAt on parent doc
  await assertFails(
    aliceUser.set(validCreatePayload(ALICE_UID, { isAdmin: true }))
  );
  await assertFails(
    aliceUser.set(validCreatePayload(ALICE_UID, { activeTier: 9 }))
  );
  await assertSucceeds(aliceUser.set(validCreatePayload(ALICE_UID)));
  await assertFails(
    aliceUser.update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

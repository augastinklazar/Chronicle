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
    createdAt: past,
    updatedAt: past,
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

test("Unauthenticated users cannot read or write /users/{userId}", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set(validCreatePayload(ALICE_UID))
  );
  await assertFails(unauthDb.collection("users").get());
});

test("Owner can create, read, partially update (including 5-axis telemetry), and delete own progress document", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const docRef = aliceDb.collection("users").doc(ALICE_UID);

  await assertSucceeds(docRef.set(validCreatePayload(ALICE_UID)));
  await assertSucceeds(docRef.get());

  // Mirror Kotlin partial update preserving userId & createdAt
  await assertSucceeds(
    docRef.update({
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
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  await assertSucceeds(docRef.delete());
});

test("Rejects list queries, cross-user reads/writes, ghost fields, future timestamps, immutable mutations, and out-of-range telemetry", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx
      .firestore()
      .collection("users")
      .doc(BOB_UID)
      .set(validCreatePayload(BOB_UID));
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();

  // Cross-user get, update, delete must fail
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).update({
      totalXp: 999,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertFails(aliceDb.collection("users").doc(BOB_UID).delete());

  // Listing /users collection is denied
  await assertFails(aliceDb.collection("users").get());

  // Shadow/ghost field injection rejected
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .set(validCreatePayload(ALICE_UID, { isAdmin: true }))
  );

  // @DocumentId `id` field injection rejected
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .set(validCreatePayload(ALICE_UID, { id: ALICE_UID }))
  );

  // Future timestamp rejected
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .set(
        validCreatePayload(ALICE_UID, {
          updatedAt: new Date(Date.now() + 60000),
        })
      )
  );

  // Out-of-range activeTier rejected
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .set(validCreatePayload(ALICE_UID, { activeTier: 9 }))
  );

  // Negative telemetry score rejected
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .set(validCreatePayload(ALICE_UID, { synthesisScore: -10 }))
  );

  // Immutable createdAt mutation rejected
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validCreatePayload(ALICE_UID))
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Negative XP rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      totalXp: -50,
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

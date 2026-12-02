const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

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

function validUserProfile(uid, ts) {
  return {
    userId: uid,
    displayName: "Azmi Sora",
    email: "azmi@example.com",
    photoUrl: "https://example.com/avatar.png",
    selectedLanguage: "jp",
    highestJpLevel: "N5",
    highestKrLevel: "TOPIK 1",
    totalXp: 120,
    currentStreak: 3,
    masteredCount: 15,
    completedGrammarCount: 4,
    createdAt: ts,
    updatedAt: ts,
  };
}

function validLeaderboardEntry(uid, ts) {
  return {
    userId: uid,
    displayName: "Azmi Sora",
    photoUrl: "https://example.com/avatar.png",
    visibility: "PUBLIC",
    highestJpLevel: "N4",
    highestKrLevel: "TOPIK 2",
    totalXp: 350,
    currentStreak: 5,
    masteredCount: 32,
    completedGrammarCount: 8,
    createdAt: ts,
    updatedAt: ts,
  };
}

test("Unauthenticated user cannot read or write /users or /leaderboard", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).set(validUserProfile(ALICE_UID, past)));

  await assertFails(unauthDb.collection("leaderboard").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("leaderboard").where("visibility", "==", "PUBLIC").get()
  );
  await assertFails(
    unauthDb.collection("leaderboard").doc(ALICE_UID).set(validLeaderboardEntry(ALICE_UID, past))
  );
});

test("User profile: owner create, partial update, and optional null-omitted payload succeed; cross-user & PII leaks fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Create with all fields
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validUserProfile(ALICE_UID, created))
  );

  // Owner read succeeds
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());

  // Cross-user read & write fail
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ totalXp: 9999 }));
  await assertFails(aliceDb.collection("users").get());

  // Partial update keeping userId and createdAt unchanged (mirrors Kotlin updateUserMap)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "Azmi JLPT N4",
      email: "azmi@example.com",
      photoUrl: "https://example.com/avatar.png",
      selectedLanguage: "kr",
      highestJpLevel: "N4",
      highestKrLevel: "TOPIK 1",
      totalXp: 280,
      currentStreak: 4,
      masteredCount: 24,
      completedGrammarCount: 6,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt or userId tampering
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      userId: BOB_UID,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject @DocumentId "id" field on new document
  const bobProfileWithId = { ...validUserProfile(BOB_UID, created), id: BOB_UID };
  await assertFails(bobDb.collection("users").doc(BOB_UID).set(bobProfileWithId));

  // Optional fields omitted (photoUrl, email omitted) still succeed
  const minimalBob = {
    userId: BOB_UID,
    displayName: "Bob Learner",
    selectedLanguage: "kr",
    highestJpLevel: "N5",
    highestKrLevel: "TOPIK 1",
    totalXp: 50,
    currentStreak: 1,
    masteredCount: 3,
    completedGrammarCount: 1,
    createdAt: created,
    updatedAt: created,
  };
  await assertSucceeds(bobDb.collection("users").doc(BOB_UID).set(minimalBob));
});

test("Leaderboard: owner create/update without PII succeeds, filtered query succeeds, unfiltered query & invalid payloads fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Reject email PII inside leaderboard
  const withEmailPii = { ...validLeaderboardEntry(ALICE_UID, created), email: "leak@example.com" };
  await assertFails(aliceDb.collection("leaderboard").doc(ALICE_UID).set(withEmailPii));

  // Reject @DocumentId "id" field
  const withIdField = { ...validLeaderboardEntry(ALICE_UID, created), id: ALICE_UID };
  await assertFails(aliceDb.collection("leaderboard").doc(ALICE_UID).set(withIdField));

  // Reject tampered future timestamp
  await assertFails(
    aliceDb
      .collection("leaderboard")
      .doc(ALICE_UID)
      .set(validLeaderboardEntry(ALICE_UID, new Date(Date.now() + 60000)))
  );

  // Valid create by Alice
  await assertSucceeds(
    aliceDb.collection("leaderboard").doc(ALICE_UID).set(validLeaderboardEntry(ALICE_UID, created))
  );

  // Valid minimal create by Bob (no photoUrl)
  await assertSucceeds(
    bobDb.collection("leaderboard").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob",
      visibility: "PUBLIC",
      highestJpLevel: "N5",
      highestKrLevel: "TOPIK 3",
      totalXp: 510,
      currentStreak: 7,
      masteredCount: 40,
      completedGrammarCount: 10,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Alice partial update succeeds (mirrors exact Kotlin updateLbMap including compressed avatar data URI)
  await assertSucceeds(
    aliceDb.collection("leaderboard").doc(ALICE_UID).update({
      displayName: "Azmi Sora",
      photoUrl: "data:image/jpeg;base64,/9j/4AAQSkZJRgABAQAAAQABAAD/2wBDAAgGBgcGBQgHBwcJCQgKDBQNDAsLDBkSEw8U",
      visibility: "PUBLIC",
      highestJpLevel: "N3",
      highestKrLevel: "TOPIK 2",
      totalXp: 700,
      currentStreak: 6,
      masteredCount: 50,
      completedGrammarCount: 12,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject oversized photoUrl (> 24000 chars)
  await assertFails(
    aliceDb.collection("leaderboard").doc(ALICE_UID).update({
      photoUrl: "data:image/jpeg;base64," + "A".repeat(25000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Bob cannot modify Alice's leaderboard entry
  await assertFails(
    bobDb.collection("leaderboard").doc(ALICE_UID).update({
      totalXp: 0,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject negative XP or invalid level enum
  await assertFails(
    aliceDb.collection("leaderboard").doc(ALICE_UID).update({
      totalXp: -10,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("leaderboard").doc(ALICE_UID).update({
      highestJpLevel: "N0",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Exact Kotlin query with visibility == "PUBLIC" succeeds
  await assertSucceeds(
    aliceDb.collection("leaderboard").where("visibility", "==", "PUBLIC").get()
  );

  // Unfiltered collection list fails
  await assertFails(aliceDb.collection("leaderboard").get());
});

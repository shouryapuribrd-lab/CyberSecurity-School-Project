const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_user_123";
const BOB_UID = "bob_user_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function aliceProfile(overrides = {}) {
  const past = new Date(Date.now() - 5000);
  return {
    userId: ALICE_UID,
    displayName: "Aarav Sharma",
    preferredLanguage: "en",
    darkModeEnabled: true,
    totalScore: 100,
    completedModuleIds: ["cyber_basics"],
    completedLabIds: ["password_lab"],
    unlockedBadgeIds: ["first_step"],
    quizCount: 1,
    bestQuizPercent: 80,
    createdAt: past,
    updatedAt: past,
    ...overrides,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: { rules, host: emulatorHost, port: emulatorPort },
  });
});

after(async () => {
  if (testEnv) await testEnv.cleanup();
});

beforeEach(async () => {
  if (testEnv) await testEnv.clearFirestore();
});

test("Unauthenticated users cannot read or write any user document", async () => {
  const unauth = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauth.collection("users").doc(ALICE_UID).get());
  await assertFails(unauth.collection("users").doc(ALICE_UID).set(aliceProfile()));
  await assertFails(unauth.collection("users").doc(ALICE_UID).collection("quiz_attempts").get());
});

test("Owner can create and partially update profile; ghost fields and immutable mutations fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const profileRef = aliceDb.collection("users").doc(ALICE_UID);

  await assertSucceeds(profileRef.set(aliceProfile()));

  await assertSucceeds(
    profileRef.update({
      preferredLanguage: "hi",
      darkModeEnabled: false,
      totalScore: 150,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt mutation
  await assertFails(
    profileRef.update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject ghost field injection
  await assertFails(
    profileRef.update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject future timestamp tampering
  await assertFails(
    profileRef.update({
      totalScore: 200,
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject @DocumentId `id` field in payload on create
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("quiz_attempts").doc("att_bad").set({
      id: "att_bad",
      userId: ALICE_UID,
      level: "beginner",
      score: 8,
      totalQuestions: 10,
      percentage: 80,
      durationSec: 60,
      createdAt: new Date(Date.now() - 1000),
    })
  );
});

test("Cross-user isolation blocks Bob from reading or modifying Alice's data", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await db.collection("users").doc(ALICE_UID).set(aliceProfile());
    await db.collection("users").doc(ALICE_UID).collection("feedback").doc("fb_1").set({
      userId: ALICE_UID,
      category: "suggestion",
      subject: "Great lab",
      message: "Helpful UPI safety scenarios.",
      rating: 5,
      createdAt: new Date(Date.now() - 5000),
    });
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ totalScore: 9999 }));
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("feedback").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("quiz_attempts").get());
});

test("Owner can log and list quiz attempts, activities, and feedback; updates are immutable", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const past = new Date(Date.now() - 1000);

  const attRef = aliceDb.collection("users").doc(ALICE_UID).collection("quiz_attempts").doc("att_1");
  await assertSucceeds(
    attRef.set({
      userId: ALICE_UID,
      level: "intermediate",
      score: 9,
      totalQuestions: 12,
      percentage: 75,
      durationSec: 120,
      createdAt: past,
    })
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("quiz_attempts").get());
  await assertFails(attRef.update({ score: 12 }));

  const actRef = aliceDb.collection("users").doc(ALICE_UID).collection("activities").doc("act_1");
  await assertSucceeds(
    actRef.set({
      userId: ALICE_UID,
      title: "Completed UPI Safety module",
      category: "module",
      scoreDelta: 50,
      createdAt: past,
    })
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("activities").get());

  const fbRef = aliceDb.collection("users").doc(ALICE_UID).collection("feedback").doc("fb_1");
  await assertSucceeds(
    fbRef.set({
      userId: ALICE_UID,
      category: "content",
      subject: "Helpline 1930 guide",
      message: "Very clear steps and official portal link.",
      rating: 5,
      createdAt: past,
    })
  );
  await assertFails(fbRef.update({ rating: 1 }));
});

test("Validation rejects out-of-range scores, invalid enums, and empty user listings", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const past = new Date(Date.now() - 1000);

  await assertFails(aliceDb.collection("users").get());
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("quiz_attempts").doc("att_over").set({
      userId: ALICE_UID,
      level: "beginner",
      score: 15,
      totalQuestions: 10,
      percentage: 100,
      durationSec: 30,
      createdAt: past,
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("feedback").doc("fb_short").set({
      userId: ALICE_UID,
      category: "bug",
      subject: "Hi",
      message: "No",
      rating: 6,
      createdAt: past,
    })
  );
});

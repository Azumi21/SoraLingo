package com.example.data.remote

import android.content.Context
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class CloudLeaderboardRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth,
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    fun observeLeaderboard(): Flow<List<LeaderboardEntry>> =
        db.collection("leaderboard")
            .whereEqualTo("visibility", "PUBLIC")
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(
                    LeaderboardEntry::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ).sortedWith(
                    compareByDescending<LeaderboardEntry> { it.totalXp }
                        .thenByDescending { it.masteredCount }
                        .thenByDescending { it.currentStreak }
                        .thenBy { it.displayName.lowercase() }
                )
            }

    suspend fun fetchUserProfile(userId: String): Result<UserProfileCloud?> =
        try {
            val uid = auth.currentUser?.uid
                ?: error("User must be signed in with Google before reading profile.")
            check(uid == userId) { "Signed-in user changed; refusing cross-user read." }
            val snap = db.collection("users").document(userId).get().await()
            val profile = if (snap.exists()) {
                snap.toObject(
                    UserProfileCloud::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            } else {
                null
            }
            Result.success(profile)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, "users/$userId")
            Result.failure(e)
        }

    suspend fun syncAccountAndLeaderboard(
        userId: String,
        displayName: String,
        email: String?,
        photoUrl: String?,
        selectedLanguage: String,
        highestJpLevel: String,
        highestKrLevel: String,
        totalXp: Int,
        currentStreak: Int,
        masteredCount: Int,
        completedGrammarCount: Int,
    ): Result<Unit> =
        try {
            val uid = auth.currentUser?.uid
                ?: error("User must be signed in with Google before writing.")
            check(uid == userId) { "Signed-in user changed; refusing cross-user write." }

            val safeName = displayName.trim().take(80).ifBlank { "Pelajar SoraLingo" }
            val safeEmail = email?.trim()?.take(120)?.takeIf { it.isNotEmpty() }
            val safePhoto = photoUrl?.trim()?.take(500)?.takeIf { it.isNotEmpty() }
            val safeLang = if (selectedLanguage in VALID_LANGUAGES) selectedLanguage else "jp"
            val safeJp = if (highestJpLevel in VALID_JP_LEVELS) highestJpLevel else "N5"
            val safeKr = if (highestKrLevel in VALID_KR_LEVELS) highestKrLevel else "TOPIK 1"
            val safeXp = totalXp.coerceIn(0, 10_000_000)
            val safeStreak = currentStreak.coerceIn(0, 36_500)
            val safeMastered = masteredCount.coerceIn(0, 10_000)
            val safeGrammar = completedGrammarCount.coerceIn(0, 1_000)

            // 1. Private user profile at /users/{userId}
            val userDocRef = db.collection("users").document(userId)
            val userSnap = userDocRef.get().await()
            if (!userSnap.exists()) {
                val createUserMap = mapOf(
                    "userId" to userId,
                    "displayName" to safeName,
                    "email" to safeEmail,
                    "photoUrl" to safePhoto,
                    "selectedLanguage" to safeLang,
                    "highestJpLevel" to safeJp,
                    "highestKrLevel" to safeKr,
                    "totalXp" to safeXp,
                    "currentStreak" to safeStreak,
                    "masteredCount" to safeMastered,
                    "completedGrammarCount" to safeGrammar,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ).filterValues { it != null }
                userDocRef.set(createUserMap).await()
            } else {
                val updateUserMap = mapOf(
                    "displayName" to safeName,
                    "email" to safeEmail,
                    "photoUrl" to safePhoto,
                    "selectedLanguage" to safeLang,
                    "highestJpLevel" to safeJp,
                    "highestKrLevel" to safeKr,
                    "totalXp" to safeXp,
                    "currentStreak" to safeStreak,
                    "masteredCount" to safeMastered,
                    "completedGrammarCount" to safeGrammar,
                    "updatedAt" to FieldValue.serverTimestamp(),
                ).filterValues { it != null }
                userDocRef.update(updateUserMap).await()
            }

            // 2. Public leaderboard entry at /leaderboard/{userId} (ZERO PII - no email)
            val lbDocRef = db.collection("leaderboard").document(userId)
            val lbSnap = lbDocRef.get().await()
            if (!lbSnap.exists()) {
                val createLbMap = mapOf(
                    "userId" to userId,
                    "displayName" to safeName,
                    "photoUrl" to safePhoto,
                    "visibility" to "PUBLIC",
                    "highestJpLevel" to safeJp,
                    "highestKrLevel" to safeKr,
                    "totalXp" to safeXp,
                    "currentStreak" to safeStreak,
                    "masteredCount" to safeMastered,
                    "completedGrammarCount" to safeGrammar,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ).filterValues { it != null }
                lbDocRef.set(createLbMap).await()
            } else {
                val updateLbMap = mapOf(
                    "displayName" to safeName,
                    "photoUrl" to safePhoto,
                    "visibility" to "PUBLIC",
                    "highestJpLevel" to safeJp,
                    "highestKrLevel" to safeKr,
                    "totalXp" to safeXp,
                    "currentStreak" to safeStreak,
                    "masteredCount" to safeMastered,
                    "completedGrammarCount" to safeGrammar,
                    "updatedAt" to FieldValue.serverTimestamp(),
                ).filterValues { it != null }
                lbDocRef.update(updateLbMap).await()
            }

            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "users/$userId & leaderboard/$userId")
            Result.failure(e)
        }

    companion object {
        private val VALID_LANGUAGES = setOf("jp", "kr")
        private val VALID_JP_LEVELS = setOf("N5", "N4", "N3", "N2", "N1")
        private val VALID_KR_LEVELS = setOf(
            "TOPIK 1", "TOPIK 2", "TOPIK 3", "TOPIK 4", "TOPIK 5", "TOPIK 6"
        )
    }
}

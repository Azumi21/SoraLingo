package com.example.data.remote

import android.content.Context
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Source
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.tasks.await

class CloudLeaderboardRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth,
) {
    private val syncMutex = Mutex()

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
            val docRef = db.collection("users").document(userId)
            val snap = getAuthoritativeSnapshot(docRef)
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
    ): Result<Unit> = syncMutex.withLock {
        try {
            performSync(
                userId = userId,
                displayName = displayName,
                email = email,
                photoUrl = photoUrl,
                selectedLanguage = selectedLanguage,
                highestJpLevel = highestJpLevel,
                highestKrLevel = highestKrLevel,
                totalXp = totalXp,
                currentStreak = currentStreak,
                masteredCount = masteredCount,
                completedGrammarCount = completedGrammarCount,
            )
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseFirestoreException) {
            if (e.code == FirebaseFirestoreException.Code.PERMISSION_DENIED) {
                // Refresh Google/Firebase ID token once and retry in case session token was stale
                val refreshed = runCatching {
                    auth.currentUser?.getIdToken(true)?.await()
                }.isSuccess
                if (refreshed) {
                    try {
                        performSync(
                            userId = userId,
                            displayName = displayName,
                            email = email,
                            photoUrl = photoUrl,
                            selectedLanguage = selectedLanguage,
                            highestJpLevel = highestJpLevel,
                            highestKrLevel = highestKrLevel,
                            totalXp = totalXp,
                            currentStreak = currentStreak,
                            masteredCount = masteredCount,
                            completedGrammarCount = completedGrammarCount,
                        )
                        return@withLock Result.success(Unit)
                    } catch (retryErr: CancellationException) {
                        throw retryErr
                    } catch (retryErr: Exception) {
                        handleFirestoreError(retryErr, OperationType.WRITE, "users/$userId & leaderboard/$userId")
                        return@withLock Result.failure(retryErr)
                    }
                }
            }
            handleFirestoreError(e, OperationType.WRITE, "users/$userId & leaderboard/$userId")
            Result.failure(e)
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "users/$userId & leaderboard/$userId")
            Result.failure(e)
        }
    }

    suspend fun deleteAccountData(userId: String): Result<Unit> = syncMutex.withLock {
        try {
            val currentUser = auth.currentUser
                ?: error("User must be signed in with Google before deleting account data.")
            check(currentUser.uid == userId) { "Signed-in user changed; refusing cross-user delete." }

            db.collection("leaderboard").document(userId).delete().await()
            db.collection("users").document(userId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, "users/$userId & leaderboard/$userId")
            Result.failure(e)
        }
    }

    private suspend fun performSync(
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
    ) {
        val currentUser = auth.currentUser
            ?: error("User must be signed in with Google before writing.")
        check(currentUser.uid == userId) { "Signed-in user changed; refusing cross-user write." }

        val safeName = displayName.trim().take(80).ifBlank { "Pelajar SoraLingo" }
        val safeEmail = email?.trim()?.take(120)?.takeIf { it.isNotEmpty() }
        val safePhoto = photoUrl?.trim()?.take(24000)?.takeIf { it.isNotEmpty() }
        val safeLang = if (selectedLanguage in VALID_LANGUAGES) selectedLanguage else "jp"
        val safeJp = if (highestJpLevel in VALID_JP_LEVELS) highestJpLevel else "N5"
        val safeKr = if (highestKrLevel in VALID_KR_LEVELS) highestKrLevel else "TOPIK 1"
        val safeXp = totalXp.coerceIn(0, 10_000_000)
        val safeStreak = currentStreak.coerceIn(0, 36_500)
        val safeMastered = masteredCount.coerceIn(0, 10_000)
        val safeGrammar = completedGrammarCount.coerceIn(0, 1_000)

        // 1. Private user profile at /users/{userId}
        val userDocRef = db.collection("users").document(userId)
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
        ).filterValues { it != null } as Map<String, Any>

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
        ).filterValues { it != null } as Map<String, Any>

        upsertDocument(userDocRef, createUserMap, updateUserMap)

        // 2. Public leaderboard entry at /leaderboard/{userId} (ZERO PII - no email)
        val lbDocRef = db.collection("leaderboard").document(userId)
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
        ).filterValues { it != null } as Map<String, Any>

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
        ).filterValues { it != null } as Map<String, Any>

        upsertDocument(lbDocRef, createLbMap, updateLbMap)
    }

    private suspend fun getAuthoritativeSnapshot(docRef: DocumentReference): DocumentSnapshot =
        try {
            docRef.get(Source.SERVER).await()
        } catch (e: FirebaseFirestoreException) {
            if (e.code == FirebaseFirestoreException.Code.UNAVAILABLE) {
                docRef.get().await()
            } else {
                throw e
            }
        }

    private suspend fun upsertDocument(
        docRef: DocumentReference,
        createMap: Map<String, Any>,
        updateMap: Map<String, Any>,
    ) {
        val snap = getAuthoritativeSnapshot(docRef)
        if (!snap.exists() || snap.get("createdAt") == null) {
            try {
                docRef.set(createMap).await()
            } catch (e: FirebaseFirestoreException) {
                if (e.code == FirebaseFirestoreException.Code.PERMISSION_DENIED ||
                    e.code == FirebaseFirestoreException.Code.ALREADY_EXISTS
                ) {
                    val serverSnap = getAuthoritativeSnapshot(docRef)
                    if (serverSnap.exists() && serverSnap.get("createdAt") != null) {
                        docRef.update(updateMap).await()
                    } else {
                        throw e
                    }
                } else {
                    throw e
                }
            }
        } else {
            docRef.update(updateMap).await()
        }
    }

    companion object {
        private val VALID_LANGUAGES = setOf("jp", "kr")
        private val VALID_JP_LEVELS = setOf("N5", "N4", "N3", "N2", "N1")
        private val VALID_KR_LEVELS = setOf(
            "TOPIK 1", "TOPIK 2", "TOPIK 3", "TOPIK 4", "TOPIK 5", "TOPIK 6"
        )
    }
}

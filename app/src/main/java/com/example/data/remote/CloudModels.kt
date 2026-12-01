package com.example.data.remote

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class UserProfileCloud(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val email: String? = null,
    val photoUrl: String? = null,
    val selectedLanguage: String = "jp",
    val highestJpLevel: String = "N5",
    val highestKrLevel: String = "TOPIK 1",
    val totalXp: Long = 0L,
    val currentStreak: Long = 0L,
    val masteredCount: Long = 0L,
    val completedGrammarCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null,
)

@Keep
@IgnoreExtraProperties
data class LeaderboardEntry(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val photoUrl: String? = null,
    val visibility: String = "PUBLIC",
    val highestJpLevel: String = "N5",
    val highestKrLevel: String = "TOPIK 1",
    val totalXp: Long = 0L,
    val currentStreak: Long = 0L,
    val masteredCount: Long = 0L,
    val completedGrammarCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null,
)

sealed interface CloudUiState<out T> {
    data object Loading : CloudUiState<Nothing>
    data class Success<T>(val data: T) : CloudUiState<T>
    data class Error(val message: String) : CloudUiState<Nothing>
}

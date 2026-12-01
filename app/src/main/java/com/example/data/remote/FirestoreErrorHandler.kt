package com.example.data.remote

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import org.json.JSONArray
import org.json.JSONObject

enum class OperationType {
    CREATE,
    UPDATE,
    DELETE,
    GET,
    LIST,
    WRITE,
}

fun handleFirestoreError(
    error: Exception,
    operationType: OperationType,
    path: String?,
) {
    val auth = runCatching { Firebase.auth }.getOrNull()
    val user = runCatching { auth?.currentUser }.getOrNull()

    val providerArray = JSONArray()
    user?.providerData?.forEach { info ->
        providerArray.put(
            JSONObject().apply {
                put("providerId", info.providerId)
                put("displayName", info.displayName ?: "")
                put("email", info.email ?: "")
                put("photoUrl", info.photoUrl?.toString() ?: "")
            }
        )
    }

    val payload = JSONObject().apply {
        put("error", error.localizedMessage ?: error.toString())
        put("operationType", operationType.name.lowercase())
        put("path", path ?: "")
        put(
            "authInfo",
            JSONObject().apply {
                put("userId", user?.uid ?: "")
                put("email", user?.email ?: "")
                put("emailVerified", user?.isEmailVerified ?: false)
                put("isAnonymous", user?.isAnonymous ?: false)
                put("providerInfo", providerArray)
            }
        )
    }
    Log.e("FirestoreError", "Firestore Error: $payload", error)
}

fun friendlyFirestoreMessage(error: Throwable): String {
    val fsError = generateSequence(error) { it.cause }
        .filterIsInstance<FirebaseFirestoreException>()
        .firstOrNull()
    return when (fsError?.code) {
        FirebaseFirestoreException.Code.PERMISSION_DENIED ->
            "Akses peringkat ditolak. Pastikan akun Google kamu masih aktif."
        FirebaseFirestoreException.Code.UNAVAILABLE ->
            "Koneksi ke server peringkat sedang offline. Menampilkan data terakhir jika tersedia."
        FirebaseFirestoreException.Code.UNAUTHENTICATED ->
            "Sesi login telah berakhir. Silakan masuk kembali dengan akun Google."
        else -> fsError?.localizedMessage ?: error.localizedMessage ?: "Gagal memuat data peringkat."
    }
}

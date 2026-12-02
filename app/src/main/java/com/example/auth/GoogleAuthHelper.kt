package com.example.auth

import android.content.Context
import android.util.Log
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.NoCredentialException
import com.example.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

private const val TAG = "GoogleAuthHelper"

internal fun FirebaseAuth.authStateFlow(): Flow<FirebaseUser?> = callbackFlow {
    val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
        trySend(firebaseAuth.currentUser)
    }
    addAuthStateListener(listener)
    awaitClose { removeAuthStateListener(listener) }
}

object GoogleAuthHelper {

    suspend fun attemptAutoSignIn(
        context: Context,
        auth: FirebaseAuth = Firebase.auth,
    ): Boolean {
        if (auth.currentUser != null) return true
        return try {
            val serverClientId = context.getString(R.string.default_web_client_id)
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(true)
                .setServerClientId(serverClientId)
                .setAutoSelectEnabled(true)
                .build()
            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            val credentialManager = CredentialManager.create(context)
            val result = credentialManager.getCredential(context = context, request = request)
            val credential = result.credential
            if (credential is CustomCredential &&
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
            ) {
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                val firebaseCred = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
                auth.signInWithCredential(firebaseCred).await()
                true
            } else {
                false
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: NoCredentialException) {
            false
        } catch (e: GetCredentialCancellationException) {
            Log.d(TAG, "Auto sign-in cancelled by user", e)
            false
        } catch (e: Exception) {
            Log.w(TAG, "Auto sign-in skipped", e)
            false
        }
    }

    suspend fun signInWithGoogleExplicit(
        context: Context,
        auth: FirebaseAuth = Firebase.auth,
    ): Result<FirebaseUser> =
        try {
            val serverClientId = context.getString(R.string.default_web_client_id)
            val signInWithGoogleOption = GetSignInWithGoogleOption.Builder(serverClientId).build()
            val request = GetCredentialRequest.Builder()
                .addCredentialOption(signInWithGoogleOption)
                .build()

            val credentialManager = CredentialManager.create(context)
            val result = credentialManager.getCredential(context = context, request = request)
            val credential = result.credential

            if (credential is CustomCredential &&
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
            ) {
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                val firebaseCredential = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
                val authResult = auth.signInWithCredential(firebaseCredential).await()
                val user = authResult.user
                    ?: return Result.failure(IllegalStateException("Akun Google tidak mengembalikan data pengguna."))
                Result.success(user)
            } else {
                Result.failure(IllegalStateException("Kredensial yang dipilih bukan akun Google."))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: GetCredentialCancellationException) {
            Result.failure(Exception("Masuk dengan akun Google dibatalkan.", e))
        } catch (e: NoCredentialException) {
            Result.failure(
                Exception(
                    "Akun Google belum ditemukan di perangkat ini. Pastikan perangkat memiliki akun Google dan Layanan Google Play aktif.",
                    e
                )
            )
        } catch (e: GoogleIdTokenParsingException) {
            Log.e(TAG, "Invalid Google ID token", e)
            Result.failure(Exception("Token akun Google tidak valid. Silakan coba lagi.", e))
        } catch (e: GetCredentialException) {
            Log.e(TAG, "Credential Manager error", e)
            Result.failure(Exception(e.localizedMessage ?: "Gagal terhubung ke akun Google.", e))
        } catch (e: Exception) {
            Log.e(TAG, "Firebase Google sign-in error", e)
            Result.failure(Exception(e.localizedMessage ?: "Gagal masuk ke SoraLingo.", e))
        }

    suspend fun signOutCleanly(
        context: Context,
        auth: FirebaseAuth = Firebase.auth,
    ) {
        withContext(NonCancellable) {
            runCatching {
                CredentialManager.create(context)
                    .clearCredentialState(ClearCredentialStateRequest())
            }
            auth.signOut()
        }
    }

    suspend fun reauthenticateWithGoogle(
        context: Context,
        auth: FirebaseAuth = Firebase.auth,
    ): Result<Unit> =
        try {
            val user = auth.currentUser
                ?: return Result.failure(IllegalStateException("Tidak ada akun Google yang aktif."))
            val serverClientId = context.getString(R.string.default_web_client_id)
            val signInWithGoogleOption = GetSignInWithGoogleOption.Builder(serverClientId).build()
            val request = GetCredentialRequest.Builder()
                .addCredentialOption(signInWithGoogleOption)
                .build()

            val credentialManager = CredentialManager.create(context)
            val result = credentialManager.getCredential(context = context, request = request)
            val credential = result.credential

            if (credential is CustomCredential &&
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
            ) {
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                val firebaseCredential = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
                user.reauthenticate(firebaseCredential).await()
                Result.success(Unit)
            } else {
                Result.failure(IllegalStateException("Kredensial yang dipilih bukan akun Google."))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: GetCredentialCancellationException) {
            Result.failure(Exception("Verifikasi ulang akun Google dibatalkan.", e))
        } catch (e: Exception) {
            Log.e(TAG, "Google reauthentication failed", e)
            Result.failure(Exception(e.localizedMessage ?: "Gagal memverifikasi ulang akun Google.", e))
        }

    suspend fun deleteCurrentAuthUser(
        context: Context,
        auth: FirebaseAuth = Firebase.auth,
    ): Result<Unit> =
        try {
            val user = auth.currentUser
                ?: return Result.failure(IllegalStateException("Tidak ada akun Google yang aktif."))
            user.delete().await()
            withContext(NonCancellable) {
                runCatching {
                    CredentialManager.create(context)
                        .clearCredentialState(ClearCredentialStateRequest())
                }
                runCatching { auth.signOut() }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Failed to delete Firebase Auth user", e)
            Result.failure(e)
        }
}

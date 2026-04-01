package com.focuspulse.auth

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.focuspulse.data.remote.AuthResult
import com.focuspulse.data.remote.GoogleAuthProvider
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

/**
 * Android implementation of Google Auth using Credential Manager API.
 *
 * Setup required:
 * 1. Create OAuth 2.0 Client ID (Web type) in Google Cloud Console
 * 2. Enable Google Calendar API
 * 3. Set WEB_CLIENT_ID below
 * 4. Add SHA-1 fingerprint to Android OAuth client
 */
actual class GoogleAuthProvider {

    companion object {
        // TODO: Replace with your actual Web Client ID from Google Cloud Console
        // Go to: https://console.cloud.google.com/apis/credentials
        // Create OAuth 2.0 Client ID -> Web application type
        const val WEB_CLIENT_ID = "YOUR_WEB_CLIENT_ID.apps.googleusercontent.com"

        // Calendar read-only scope for accessing events
        const val CALENDAR_SCOPE = "https://www.googleapis.com/auth/calendar.readonly"
    }

    private var accessToken: String? = null
    private var userEmail: String? = null
    private var userName: String? = null

    actual suspend fun signIn(): Result<AuthResult> {
        return try {
            // NOTE: In production, you need an Activity context here.
            // This is typically wired via a ContextProvider or passed from the Activity.
            //
            // val credentialManager = CredentialManager.create(context)
            //
            // val googleIdOption = GetGoogleIdOption.Builder()
            //     .setServerClientId(WEB_CLIENT_ID)
            //     .setFilterByAuthorizedAccounts(false)
            //     .setAutoSelectEnabled(false)
            //     .build()
            //
            // val request = GetCredentialRequest.Builder()
            //     .addCredentialOption(googleIdOption)
            //     .build()
            //
            // val result = credentialManager.getCredential(context, request)
            // val credential = result.credential
            // val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
            //
            // // Exchange ID token for access token with calendar scope
            // // This requires a backend server OR using Google Auth Library
            // accessToken = exchangeIdTokenForAccessToken(googleIdTokenCredential.idToken)
            // userEmail = googleIdTokenCredential.id
            // userName = googleIdTokenCredential.displayName
            //
            // Result.success(AuthResult(
            //     accessToken = accessToken!!,
            //     email = userEmail!!,
            //     displayName = userName,
            // ))

            Result.failure(NotImplementedError(
                "Google Sign-In requires a valid WEB_CLIENT_ID. " +
                "Set it in GoogleAuthProvider.WEB_CLIENT_ID after creating " +
                "OAuth credentials at https://console.cloud.google.com/apis/credentials"
            ))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    actual fun getAccessToken(): String? = accessToken

    actual fun getUserEmail(): String? = userEmail

    actual fun isSignedIn(): Boolean = accessToken != null

    actual suspend fun signOut() {
        accessToken = null
        userEmail = null
        userName = null
    }
}

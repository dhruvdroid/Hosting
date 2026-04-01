package com.focuspulse.auth

import com.focuspulse.data.remote.AuthResult
import com.focuspulse.data.remote.GoogleAuthProvider

actual class GoogleAuthProvider {
    private var accessToken: String? = null
    private var userEmail: String? = null

    actual suspend fun signIn(): Result<AuthResult> {
        // TODO: Implement with Google Identity Services / Credential Manager
        // For MVP, this will be wired up with:
        // 1. CredentialManager.create(context)
        // 2. GetGoogleIdOption.Builder()
        //    .setServerClientId(WEB_CLIENT_ID)
        //    .setFilterByAuthorizedAccounts(false)
        //    .build()
        // 3. Request calendar.readonly scope via OAuth2
        //
        // Placeholder for development:
        return Result.failure(NotImplementedError("Google Sign-In not yet configured. Add your OAuth client ID."))
    }

    actual fun getAccessToken(): String? = accessToken

    actual fun getUserEmail(): String? = userEmail

    actual fun isSignedIn(): Boolean = accessToken != null

    actual suspend fun signOut() {
        accessToken = null
        userEmail = null
    }
}

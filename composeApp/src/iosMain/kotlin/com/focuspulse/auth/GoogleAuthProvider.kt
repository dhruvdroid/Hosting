package com.focuspulse.auth

import com.focuspulse.data.remote.AuthResult
import com.focuspulse.data.remote.GoogleAuthProvider

actual class GoogleAuthProvider {
    private var accessToken: String? = null
    private var userEmail: String? = null

    actual suspend fun signIn(): Result<AuthResult> {
        // TODO: Implement with Google Sign-In SDK for iOS
        // For MVP, this will be wired up with:
        // 1. GIDSignIn.sharedInstance.signIn(withPresenting:)
        // 2. Request calendar.readonly scope
        //
        // Placeholder for development:
        return Result.failure(NotImplementedError("Google Sign-In not yet configured for iOS."))
    }

    actual fun getAccessToken(): String? = accessToken

    actual fun getUserEmail(): String? = userEmail

    actual fun isSignedIn(): Boolean = accessToken != null

    actual suspend fun signOut() {
        accessToken = null
        userEmail = null
    }
}

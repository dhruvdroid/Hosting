package com.focuspulse.auth

import com.focuspulse.data.remote.AuthResult
import com.focuspulse.data.remote.GoogleAuthProvider

/**
 * iOS implementation of Google Auth using Google Sign-In SDK.
 *
 * Setup required:
 * 1. Add GoogleSignIn pod to iosApp/Podfile
 * 2. Create OAuth 2.0 Client ID (iOS type) in Google Cloud Console
 * 3. Enable Google Calendar API
 * 4. Add GoogleService-Info.plist to iosApp/iosApp/
 * 5. Configure URL schemes in Info.plist
 *
 * Podfile addition:
 *   pod 'GoogleSignIn', '~> 7.0'
 *
 * Info.plist URL schemes:
 *   Add reversed client ID from GoogleService-Info.plist
 */
actual class GoogleAuthProvider {

    companion object {
        // Calendar read-only scope
        const val CALENDAR_SCOPE = "https://www.googleapis.com/auth/calendar.readonly"
    }

    private var accessToken: String? = null
    private var userEmail: String? = null
    private var userName: String? = null

    actual suspend fun signIn(): Result<AuthResult> {
        return try {
            // NOTE: iOS Google Sign-In is typically triggered from Swift/ObjC side
            // and the result passed back to Kotlin via a callback or coroutine.
            //
            // In Swift (AppDelegate or ContentView):
            //   GIDSignIn.sharedInstance.signIn(
            //       withPresenting: rootViewController,
            //       hint: nil,
            //       additionalScopes: ["https://www.googleapis.com/auth/calendar.readonly"]
            //   ) { result, error in
            //       guard let user = result?.user, error == nil else { return }
            //       let token = user.accessToken.tokenString
            //       let email = user.profile?.email ?? ""
            //       let name = user.profile?.name
            //       // Pass back to Kotlin shared code
            //   }
            //
            // The bridge between Swift and Kotlin can use:
            // - A shared callback interface (expect/actual)
            // - Kotlin coroutines with suspendCoroutine

            Result.failure(NotImplementedError(
                "Google Sign-In for iOS requires GoogleSignIn SDK setup. " +
                "Add the GoogleSignIn pod and configure GoogleService-Info.plist. " +
                "See: https://developers.google.com/identity/sign-in/ios/start"
            ))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    actual fun getAccessToken(): String? = accessToken

    actual fun getUserEmail(): String? = userEmail

    actual fun isSignedIn(): Boolean = accessToken != null

    actual suspend fun signOut() {
        // GIDSignIn.sharedInstance.signOut()
        accessToken = null
        userEmail = null
        userName = null
    }
}

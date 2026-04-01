package com.focuspulse.data.remote

data class AuthResult(
    val accessToken: String,
    val email: String,
    val displayName: String?,
)

expect class GoogleAuthProvider {
    suspend fun signIn(): Result<AuthResult>
    fun getAccessToken(): String?
    fun getUserEmail(): String?
    fun isSignedIn(): Boolean
    suspend fun signOut()
}

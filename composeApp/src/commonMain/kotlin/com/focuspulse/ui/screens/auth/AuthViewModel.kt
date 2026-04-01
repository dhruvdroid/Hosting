package com.focuspulse.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focuspulse.data.remote.GoogleAuthProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val error: String? = null,
    val userName: String? = null,
)

class AuthViewModel(
    private val authProvider: GoogleAuthProvider,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        if (authProvider.isSignedIn()) {
            _uiState.value = AuthUiState(isAuthenticated = true)
        }
    }

    fun signIn() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            authProvider.signIn()
                .onSuccess { result ->
                    _uiState.value = AuthUiState(
                        isAuthenticated = true,
                        userName = result.displayName,
                    )
                }
                .onFailure { e ->
                    _uiState.value = AuthUiState(
                        error = e.message ?: "Sign-in failed",
                    )
                }
        }
    }
}

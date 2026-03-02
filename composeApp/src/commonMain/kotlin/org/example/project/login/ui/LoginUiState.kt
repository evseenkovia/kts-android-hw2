package org.example.project.login.ui

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isLoginButtonActive: Boolean = false,
    val error: String? = null,
    val isLoading: Boolean = false,
    val usernameError: Boolean = false,
    val passwordError: Boolean = false
)
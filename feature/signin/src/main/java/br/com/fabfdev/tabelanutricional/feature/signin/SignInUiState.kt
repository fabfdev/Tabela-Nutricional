package br.com.fabfdev.tabelanutricional.feature.signin

data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val keepConnected: Boolean = true,
    val isEmailError: Boolean = false,
    val isPasswordError: Boolean = false,
    val isLoading: Boolean = false,
)
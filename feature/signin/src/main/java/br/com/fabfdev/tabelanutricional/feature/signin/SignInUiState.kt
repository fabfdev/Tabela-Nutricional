package br.com.fabfdev.tabelanutricional.feature.signin

data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val keepConnected: Boolean = true,
    val emailError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false,
)
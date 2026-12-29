package br.com.fabfdev.tabelanutricional.feature.signin

sealed interface SignInEvent {
    data class EmailChanged(val value: String): SignInEvent
    data class PasswordChanged(val value: String): SignInEvent
    data class KeepConnectedChanged(val value: Boolean): SignInEvent
    data object Submit: SignInEvent
}

sealed interface SignInEffect {
    data object NavigateToHome: SignInEffect
}
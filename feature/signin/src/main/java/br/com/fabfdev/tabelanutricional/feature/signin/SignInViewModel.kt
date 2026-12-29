package br.com.fabfdev.tabelanutricional.feature.signin

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignInViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(SignInUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: SignInEvent) {
        when(event) {
            is SignInEvent.EmailChanged -> emailChanged(event.value)
            is SignInEvent.KeepConnectedChanged -> keepConnectedChanged(event.value)
            is SignInEvent.PasswordChanged -> passwordChanged(event.value)
            SignInEvent.Submit -> TODO()
        }
    }

    private fun emailChanged(email: String) {
        _uiState.update { it.copy(email = email, emailError = null) }
    }

    private fun passwordChanged(password: String) {
        _uiState.update { it.copy(password = password, passwordError = null) }
    }

    private fun keepConnectedChanged(keepConnected: Boolean) {
        _uiState.update { it.copy(keepConnected = keepConnected) }
    }

}
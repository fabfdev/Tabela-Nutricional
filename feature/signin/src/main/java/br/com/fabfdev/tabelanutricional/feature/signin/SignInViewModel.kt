package br.com.fabfdev.tabelanutricional.feature.signin

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fabfdev.tabelanutricional.core.domain.usecase.IsUserSignedInUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.UpdateUserSignedInUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

private val EMAIL_REGEX = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")

class SignInViewModel(
    isUserSignedInUseCase: IsUserSignedInUseCase,
    private val updateUserSignedInUseCase: UpdateUserSignedInUseCase,
): ViewModel() {

    private val _uiState = MutableStateFlow(SignInUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<SignInEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    val isSignedIn: StateFlow<Boolean?> = isUserSignedInUseCase()
        .take(1)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = null,
        )

    fun onEvent(event: SignInEvent) {
        when (event) {
            is SignInEvent.EmailChanged -> emailChanged(event.value)
            is SignInEvent.KeepConnectedChanged -> keepConnectedChanged(event.value)
            is SignInEvent.PasswordChanged -> passwordChanged(event.value)
            SignInEvent.Submit -> validateFields()
        }
    }

    private fun emailChanged(email: String) {
        _uiState.update { it.copy(email = email, isEmailError = false) }
    }

    private fun passwordChanged(password: String) {
        _uiState.update { it.copy(password = password, isPasswordError = false) }
    }

    private fun keepConnectedChanged(keepConnected: Boolean) {
        _uiState.update { it.copy(keepConnected = keepConnected) }
    }

    private fun validateFields() {
        val current = _uiState.value
        if (current.isLoading) return

        val isEmailValid = isEmailValid(current.email)
        val isPasswordValid = isPasswordValid(current.password)

        val canSignIn = isEmailValid && isPasswordValid

        if (canSignIn) {
            signIn()
        } else {
            _uiState.update {
                it.copy(
                    isEmailError = !isEmailValid,
                    isPasswordError = !isPasswordValid,
                    isLoading = false,
                )
            }
        }
    }

    private fun signIn() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            delay(3.seconds)
            updateUserSignedInUseCase(isSignedIn = true)
                .onSuccess { _effect.send(SignInEffect.NavigateToHome) }
                .onFailure { Log.d("SignInViewModel", it.message.toString()) }
        }
    }

    private fun isEmailValid(email: String): Boolean {
        return EMAIL_REGEX.matches(email)
    }

    private fun isPasswordValid(password: String): Boolean {
        return password.isNotBlank()
    }

}
package br.com.fabfdev.tabelanutricional.feature.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fabfdev.tabelanutricional.core.domain.usecase.GetHomeContentUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.UpdateUserSignedInUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getHomeContentUseCase: GetHomeContentUseCase,
    private val updateUserSignedInUseCase: UpdateUserSignedInUseCase,
): ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _effect = Channel<HomeEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: HomeEvent) {
        when(event) {
            HomeEvent.OnInit -> getHomeContent()
            HomeEvent.SignOut -> signOut()
        }
    }

    private fun getHomeContent() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getHomeContentUseCase().collect { homeContent ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        homeContent = homeContent,
                        userName = "Felipe"
                    )
                }
            }
        }
    }

    private fun signOut() {
        viewModelScope.launch {
            updateUserSignedInUseCase(false)
                .onSuccess { _effect.send(HomeEffect.NavigateToSignIn) }
                .onFailure { Log.d("HomeViewModel", it.message.toString()) }
        }
    }

}
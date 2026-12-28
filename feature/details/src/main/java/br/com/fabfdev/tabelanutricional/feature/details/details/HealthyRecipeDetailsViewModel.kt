package br.com.fabfdev.tabelanutricional.feature.details.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fabfdev.tabelanutricional.core.domain.usecase.GetHealthyRecipeByIdUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.IsHealthyRecipeFavoriteUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.UpdateHealthyRecipeFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HealthyRecipeDetailsViewModel(
    private val updateHealthyRecipeFavoriteUseCase: UpdateHealthyRecipeFavoriteUseCase,
    private val getHealthyRecipeByIdUseCase: GetHealthyRecipeByIdUseCase,
    private val isHealthyRecipeFavoriteUseCase: IsHealthyRecipeFavoriteUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HealthyRecipeDetailsUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: HealthyRecipeDetailsEvent) {
        when (event) {
            is HealthyRecipeDetailsEvent.FindHealthyRecipeById -> findHealthyRecipeId(id = event.id)
            HealthyRecipeDetailsEvent.OnBackPressed -> resetState()
            is HealthyRecipeDetailsEvent.UpdateIsFavorite -> updateIsFavorite(
                id = event.id,
                isFavorite = event.isFavorite
            )
        }
    }

    private fun findHealthyRecipeId(id: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val healthyRecipe = getHealthyRecipeByIdUseCase(id)
            val isFavorite = isHealthyRecipeFavoriteUseCase(id)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    healthyRecipe = healthyRecipe,
                    isFavorite = isFavorite
                )
            }
        }
    }

    private fun resetState() {
        _uiState.update { HealthyRecipeDetailsUiState() }
    }

    private fun updateIsFavorite(id: String, isFavorite: Boolean) {
        viewModelScope.launch {
            updateHealthyRecipeFavoriteUseCase(id, isFavorite)
        }
    }

}
package br.com.fabfdev.tabelanutricional.ui.screen.details

import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe

data class HealthyRecipeDetailsUiState(
    val isLoading: Boolean = false,
    val healthyRecipe: HealthyRecipe? = null,
    val isFavorite: Boolean = false,
)

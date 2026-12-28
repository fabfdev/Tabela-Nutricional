package br.com.fabfdev.tabelanutricional.feature.details.details

import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe

data class HealthyRecipeDetailsUiState(
    val isLoading: Boolean = false,
    val healthyRecipe: HealthyRecipe? = null,
    val isFavorite: Boolean = false,
)

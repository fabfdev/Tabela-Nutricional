package br.com.fabfdev.tabelanutricional.feature.search

import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe

data class SearchUiState(
    val isLoading: Boolean = false,
    val healthyRecipeList: List<HealthyRecipe> = emptyList(),
    val searchTerm: String = "",
)
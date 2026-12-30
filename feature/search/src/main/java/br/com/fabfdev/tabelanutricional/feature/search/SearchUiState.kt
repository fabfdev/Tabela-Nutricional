package br.com.fabfdev.tabelanutricional.feature.search

import br.com.fabfdev.tabelanutricional.core.domain.model.HomeContent

data class SearchUiState(
    val isLoading: Boolean = false,
    val homeContent: HomeContent? = null,
    val searchTerm: String = "",
)
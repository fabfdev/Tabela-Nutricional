package br.com.fabfdev.tabelanutricional.ui.screen.home

import br.com.fabfdev.tabelanutricional.core.domain.model.HomeContent

data class HomeUiState(
    val isLoading: Boolean = false,
    val homeContent: HomeContent? = null,
    val userName: String? = null,
)
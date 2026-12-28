package br.com.fabfdev.tabelanutricional.feature.home

sealed interface HomeEvent {
    data object OnInit: HomeEvent
}
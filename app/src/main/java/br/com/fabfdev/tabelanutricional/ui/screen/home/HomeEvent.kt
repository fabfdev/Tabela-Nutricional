package br.com.fabfdev.tabelanutricional.ui.screen.home

sealed interface HomeEvent {
    data object OnInit: HomeEvent
}
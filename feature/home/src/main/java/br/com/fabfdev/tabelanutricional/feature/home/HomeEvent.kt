package br.com.fabfdev.tabelanutricional.feature.home

sealed interface HomeEvent {
    data object OnInit: HomeEvent
    data object SignOut: HomeEvent
}

sealed interface HomeEffect {
    data object NavigateToSignIn: HomeEffect
}
package br.com.fabfdev.tabelanutricional.feature.search

sealed interface SearchEvent {
    data class SearchChanged(val term: String): SearchEvent
}
package br.com.fabfdev.tabelanutricional.feature.search

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SearchViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: SearchEvent) {
        when (event) {
            is SearchEvent.SearchChanged -> searchChanged(event.term)
        }
    }

    private fun searchChanged(term: String) {
        _uiState.update { it.copy(searchTerm = term) }
        println("term: $term")
    }

}
package br.com.fabfdev.tabelanutricional.feature.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fabfdev.tabelanutricional.core.domain.usecase.SearchContentUseCase
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class SearchViewModel(
    private val searchContentUseCase: SearchContentUseCase,
): ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeSearchTerms()
    }

    fun onEvent(event: SearchEvent) {
        when (event) {
            is SearchEvent.SearchChanged -> searchChanged(event.term)
        }
    }

    private fun searchChanged(term: String) {
        _uiState.update { it.copy(searchTerm = term) }
    }

    @OptIn(FlowPreview::class)
    private fun observeSearchTerms() {
        viewModelScope.launch {
            _uiState
                .map { it.searchTerm.trim() }
                .distinctUntilChanged()
                .debounce { term -> if (term.isEmpty()) 0L else 300L }
                .collectLatest { term -> search(term) }
        }
    }

    private suspend fun search(term: String) {
        if (term.isEmpty()) {
            _uiState.update {
                it.copy(
                    isLoading = false,
                    healthyRecipeList = emptyList(),
                )
            }
            return
        }

        _uiState.update { it.copy(isLoading = true) }

        delay(2.seconds)

        searchContentUseCase(term).collect { recipes ->
            _uiState.update {
                it.copy(
                    isLoading = false,
                    healthyRecipeList = recipes,
                )
            }
        }
    }

}
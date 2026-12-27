package br.com.fabfdev.tabelanutricional.ui.screen.home

import androidx.lifecycle.ViewModel
import br.com.fabfdev.tabelanutricional.domain.usecase.GetHomeContentUseCase

class HomeViewModel(
    private val getHomeContentUseCase: GetHomeContentUseCase,
): ViewModel() {
}
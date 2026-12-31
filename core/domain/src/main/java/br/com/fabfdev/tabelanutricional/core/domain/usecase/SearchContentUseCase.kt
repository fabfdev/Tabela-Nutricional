package br.com.fabfdev.tabelanutricional.core.domain.usecase

import br.com.fabfdev.tabelanutricional.core.domain.repository.HomeContentRepository
import kotlinx.coroutines.flow.flow

class SearchContentUseCase(
    private val homeContentRepository: HomeContentRepository,
) {

    // study case only
    operator fun invoke(term: String) = flow {
        emit(
            homeContentRepository.getHomeContent().healthyRecipeList.filter {
                it.name.lowercase().contains(term.lowercase())
            }.sortedBy { it.name }
        )
    }

}
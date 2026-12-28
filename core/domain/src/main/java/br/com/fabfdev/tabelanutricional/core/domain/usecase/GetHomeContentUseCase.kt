package br.com.fabfdev.tabelanutricional.core.domain.usecase

import br.com.fabfdev.tabelanutricional.core.domain.model.HomeContent
import br.com.fabfdev.tabelanutricional.core.domain.repository.HomeContentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetHomeContentUseCase(
    private val repository: HomeContentRepository,
) {

    operator fun invoke(): Flow<HomeContent> = flow {
        emit(repository.getHomeContent())
    }

}
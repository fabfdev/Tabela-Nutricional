package br.com.fabfdev.tabelanutricional.domain.usecase

import br.com.fabfdev.tabelanutricional.domain.model.HomeContent
import br.com.fabfdev.tabelanutricional.domain.repository.HomeContentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetHomeContentUseCase(
    private val homeContentRepository: HomeContentRepository,
) {

    operator fun invoke(): Flow<HomeContent> = flow {
        emit(homeContentRepository.getHomeContent())
    }

}
package br.com.fabfdev.tabelanutricional.core.domain.repository

import br.com.fabfdev.tabelanutricional.core.domain.model.HomeContent

interface HomeContentRepository {
    suspend fun getHomeContent(): HomeContent
}
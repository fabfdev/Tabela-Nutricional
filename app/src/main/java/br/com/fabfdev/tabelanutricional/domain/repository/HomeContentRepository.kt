package br.com.fabfdev.tabelanutricional.domain.repository

import br.com.fabfdev.tabelanutricional.domain.model.HomeContent

interface HomeContentRepository {
    suspend fun getHomeContent(): HomeContent
}
package br.com.fabfdev.tabelanutricional.core.data.datasource.mock

import br.com.fabfdev.tabelanutricional.core.data.datasource.WellnessNewsLocalDataSource
import br.com.fabfdev.tabelanutricional.core.model.WellnessNews

class MockWellnessNewsLocalDataSourceImpl : WellnessNewsLocalDataSource {
    override suspend fun getAllWellnessNews(): List<WellnessNews> = mockWellnessNews
}
package br.com.fabfdev.tabelanutricional.data.datasource.local

import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.mockWellnessNews
import br.com.fabfdev.tabelanutricional.core.model.WellnessNews

class MockWellnessNewsLocalDataSourceImpl : WellnessNewsLocalDataSource {
    override suspend fun getAllWellnessNews(): List<WellnessNews> = mockWellnessNews
}
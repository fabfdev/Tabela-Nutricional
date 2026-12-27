package br.com.fabfdev.tabelanutricional.data.datasource.local

import br.com.fabfdev.tabelanutricional.data.model.WellnessNews
import br.com.fabfdev.tabelanutricional.data.model.mock.mockWellnessNews

class MockWellnessNewsLocalDataSourceImpl: WellnessNewsLocalDataSource {
    override suspend fun getAllWellnessNews(): List<WellnessNews> = mockWellnessNews
}
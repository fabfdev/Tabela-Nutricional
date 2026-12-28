package br.com.fabfdev.tabelanutricional.core.data.datasource

import br.com.fabfdev.tabelanutricional.core.model.WellnessNews

interface WellnessNewsLocalDataSource {
    suspend fun getAllWellnessNews(): List<WellnessNews>
}
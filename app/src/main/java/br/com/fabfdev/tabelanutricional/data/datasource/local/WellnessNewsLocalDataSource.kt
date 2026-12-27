package br.com.fabfdev.tabelanutricional.data.datasource.local

import br.com.fabfdev.tabelanutricional.data.model.WellnessNews

interface WellnessNewsLocalDataSource {
    suspend fun getAllWellnessNews(): List<WellnessNews>
}
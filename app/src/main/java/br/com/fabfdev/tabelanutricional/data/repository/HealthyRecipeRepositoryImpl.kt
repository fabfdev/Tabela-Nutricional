package br.com.fabfdev.tabelanutricional.data.repository

import br.com.fabfdev.tabelanutricional.data.datasource.local.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.domain.repository.HealthyRecipeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HealthyRecipeRepositoryImpl(
    private val healthyRecipeLocalDataSource: HealthyRecipeLocalDataSource,
): HealthyRecipeRepository {
    override suspend fun getHealthyRecipeById(id: String): HealthyRecipe? = withContext(Dispatchers.IO) {
        return@withContext healthyRecipeLocalDataSource.getHealthyRecipeById(id)
    }
}
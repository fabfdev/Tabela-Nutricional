package br.com.fabfdev.tabelanutricional.core.data.repository

import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.data.datasource.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.core.domain.repository.HealthyRecipeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HealthyRecipeRepositoryImpl(
    private val healthyRecipeLocalDataSource: HealthyRecipeLocalDataSource,
) : HealthyRecipeRepository {
    override suspend fun getHealthyRecipeById(id: String): HealthyRecipe? =
        withContext(Dispatchers.IO) {
            return@withContext healthyRecipeLocalDataSource.getHealthyRecipeById(id)
        }

    override suspend fun checkIsFavorite(id: String): Boolean = withContext(Dispatchers.IO) {
        return@withContext healthyRecipeLocalDataSource.checkIsFavorite(id)
    }

    override suspend fun updateIfFavorite(id: String, isFavorite: Boolean) =
        withContext(Dispatchers.IO) {
            healthyRecipeLocalDataSource.updateIfFavorite(id, isFavorite)
        }
}
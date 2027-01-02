package br.com.fabfdev.tabelanutricional.core.data.repository

import br.com.fabfdev.tabelanutricional.core.data.datasource.local.database.HealthyRecipeDao
import br.com.fabfdev.tabelanutricional.core.data.datasource.local.database.HealthyRecipeEntity
import br.com.fabfdev.tabelanutricional.core.domain.repository.FavoriteRecipesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class FavoriteRecipesRepositoryImpl(
    private val healthyRecipeDao: HealthyRecipeDao,
): FavoriteRecipesRepository {
    override suspend fun isFavorite(id: UUID): Boolean = withContext(Dispatchers.IO) {
        return@withContext healthyRecipeDao.isFavorite(id)
    }

    override suspend fun setFavorite(id: UUID, isFavorite: Boolean) = withContext(Dispatchers.IO) {
        try {
            if (isFavorite) {
                healthyRecipeDao.insert(HealthyRecipeEntity(id = id))
            } else {
                healthyRecipeDao.deleteById(id)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
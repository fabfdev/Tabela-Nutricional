package br.com.fabfdev.tabelanutricional.core.data.datasource.mock

import br.com.fabfdev.tabelanutricional.core.data.datasource.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import java.util.UUID

class MockHealthyRecipeLocalDataSourceImpl : HealthyRecipeLocalDataSource {
    private val healthyFavoriteIdList = mutableListOf<String>()

    override suspend fun getAllHealthyRecipes(): List<HealthyRecipe> = mockHealthyRecipes

    override suspend fun getHealthyRecipeById(id: String): HealthyRecipe? {
        return mockHealthyRecipes.find { it.id == UUID.fromString(id) }
    }

    override suspend fun checkIsFavorite(id: String): Boolean {
        return healthyFavoriteIdList.contains(id)
    }

    override suspend fun updateIfFavorite(id: String, isFavorite: Boolean) {
        if (isFavorite) {
            healthyFavoriteIdList.add(id)
        } else {
            healthyFavoriteIdList.remove(id)
        }
    }
}
package br.com.fabfdev.tabelanutricional.core.data.datasource.mock

import br.com.fabfdev.tabelanutricional.core.data.datasource.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.core.domain.repository.FavoriteRecipesRepository
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import java.util.UUID

class MockHealthyRecipeLocalDataSourceImpl(
    private val favoriteRecipesRepository: FavoriteRecipesRepository,
) : HealthyRecipeLocalDataSource {

    override suspend fun getAllHealthyRecipes(): List<HealthyRecipe> = mockHealthyRecipes

    override suspend fun getHealthyRecipeById(id: String): HealthyRecipe? {
        return mockHealthyRecipes.find { it.id == UUID.fromString(id) }
    }

    override suspend fun checkIsFavorite(id: String): Boolean {
        return favoriteRecipesRepository.isFavorite(UUID.fromString(id))
    }

    override suspend fun updateIfFavorite(id: String, isFavorite: Boolean) {
        favoriteRecipesRepository.setFavorite(
            id = UUID.fromString(id),
            isFavorite = isFavorite,
        )
    }
}
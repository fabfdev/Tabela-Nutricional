package br.com.fabfdev.tabelanutricional.data.datasource.local

import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.data.model.mock.mockHealthyRecipes
import java.util.UUID

class MockHealthyRecipeLocalDataSourceImpl: HealthyRecipeLocalDataSource {
    override suspend fun getAllHealthyRecipes(): List<HealthyRecipe> = mockHealthyRecipes
    override suspend fun getHealthyRecipeById(id: String): HealthyRecipe? {
        return mockHealthyRecipes.find { it.id == UUID.fromString(id) }
    }
}
package br.com.fabfdev.tabelanutricional.data.datasource.local

import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.data.model.mock.mockHealthyRecipes

class MockHealthyRecipeLocalDataSourceImpl: HealthyRecipeLocalDataSource {
    override suspend fun getAllHealthyRecipes(): List<HealthyRecipe> = mockHealthyRecipes
}
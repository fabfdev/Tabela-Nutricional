package br.com.fabfdev.tabelanutricional.data.datasource.local

import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe

interface HealthyRecipeLocalDataSource {
    suspend fun getAllHealthyRecipes(): List<HealthyRecipe>
    suspend fun getHealthyRecipeById(id: String): HealthyRecipe?
    suspend fun checkIsFavorite(id: String): Boolean
    suspend fun updateIfFavorite(id: String, isFavorite: Boolean)
}
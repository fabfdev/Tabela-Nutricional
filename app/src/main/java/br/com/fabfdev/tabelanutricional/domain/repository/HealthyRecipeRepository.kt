package br.com.fabfdev.tabelanutricional.domain.repository

import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe

interface HealthyRecipeRepository {
    suspend fun getHealthyRecipeById(id: String): HealthyRecipe?
    suspend fun checkIsFavorite(id: String): Boolean
    suspend fun updateIfFavorite(id: String, isFavorite: Boolean)
}
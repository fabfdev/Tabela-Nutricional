package br.com.fabfdev.tabelanutricional.domain.repository

import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe

interface HealthyRecipeRepository {
    suspend fun getHealthyRecipeById(id: String): HealthyRecipe?
}
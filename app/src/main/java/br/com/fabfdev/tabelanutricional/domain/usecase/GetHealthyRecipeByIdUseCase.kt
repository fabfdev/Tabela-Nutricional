package br.com.fabfdev.tabelanutricional.domain.usecase

import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.domain.repository.HealthyRecipeRepository

class GetHealthyRecipeByIdUseCase(
    private val healthyRecipeRepository: HealthyRecipeRepository,
) {

    suspend operator fun invoke(id: String): HealthyRecipe? =
        healthyRecipeRepository.getHealthyRecipeById(id = id)

}
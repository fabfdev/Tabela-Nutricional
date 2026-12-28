package br.com.fabfdev.tabelanutricional.core.domain.usecase

import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.domain.repository.HealthyRecipeRepository

class GetHealthyRecipeByIdUseCase(
    private val repository: HealthyRecipeRepository,
) {

    suspend operator fun invoke(id: String): HealthyRecipe? =
        repository.getHealthyRecipeById(id = id)

}
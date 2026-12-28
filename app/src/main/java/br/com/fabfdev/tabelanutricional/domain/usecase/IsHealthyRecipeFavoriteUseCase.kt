package br.com.fabfdev.tabelanutricional.domain.usecase

import br.com.fabfdev.tabelanutricional.domain.repository.HealthyRecipeRepository

class IsHealthyRecipeFavoriteUseCase(
    private val repository: HealthyRecipeRepository
) {

    suspend operator fun invoke(id: String): Boolean {
        return repository.checkIsFavorite(id)
    }

}
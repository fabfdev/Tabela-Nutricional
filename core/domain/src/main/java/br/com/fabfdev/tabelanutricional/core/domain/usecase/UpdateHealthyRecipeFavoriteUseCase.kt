package br.com.fabfdev.tabelanutricional.core.domain.usecase

import br.com.fabfdev.tabelanutricional.core.domain.repository.HealthyRecipeRepository

class UpdateHealthyRecipeFavoriteUseCase(
    private val repository: HealthyRecipeRepository
) {

    suspend operator fun invoke(id: String, isFavorite: Boolean) {
        repository.updateIfFavorite(id, isFavorite)
    }

}
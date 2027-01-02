package br.com.fabfdev.tabelanutricional.core.domain.repository

import java.util.UUID

interface FavoriteRecipesRepository {
    suspend fun isFavorite(id: UUID): Boolean
    suspend fun setFavorite(id: UUID, isFavorite: Boolean)
}
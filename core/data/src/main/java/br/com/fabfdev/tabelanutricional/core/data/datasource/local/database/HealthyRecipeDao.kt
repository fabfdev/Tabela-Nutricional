package br.com.fabfdev.tabelanutricional.core.data.datasource.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import java.util.UUID

@Dao
interface HealthyRecipeDao {
    @Query("SELECT EXISTS(SELECT 1 FROM healthyrecipeentity WHERE id = :recipeId)")
    suspend fun isFavorite(recipeId: UUID): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: HealthyRecipeEntity)

    @Query("DELETE FROM healthyrecipeentity WHERE id = :recipeId")
    suspend fun deleteById(recipeId: UUID)
}
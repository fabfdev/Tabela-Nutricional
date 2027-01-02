package br.com.fabfdev.tabelanutricional.core.data.datasource.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity
data class HealthyRecipeEntity(
    @PrimaryKey
    val id: UUID,
)

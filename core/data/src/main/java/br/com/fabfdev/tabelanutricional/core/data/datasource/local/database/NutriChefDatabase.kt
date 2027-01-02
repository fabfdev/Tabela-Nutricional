package br.com.fabfdev.tabelanutricional.core.data.datasource.local.database

import androidx.room.Database
import androidx.room.RoomDatabase

internal const val NUTRICHEF_DATABASE_NAME = "nutrichef_db"
internal const val NUTRICHEF_DATABASE_VERSION = 1

@Database(
    entities = [HealthyRecipeEntity::class],
    version = NUTRICHEF_DATABASE_VERSION
)
abstract class NutriChefDatabase: RoomDatabase() {
    abstract fun healthyRecipeDao(): HealthyRecipeDao
}
package br.com.fabfdev.tabelanutricional.data.repository

import br.com.fabfdev.tabelanutricional.data.datasource.local.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.data.datasource.local.WellnessNewsLocalDataSource
import br.com.fabfdev.tabelanutricional.domain.model.HomeContent
import br.com.fabfdev.tabelanutricional.domain.repository.HomeContentRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

class HomeContentRepositoryImpl(
    private val healthyRecipeLocalDataSource: HealthyRecipeLocalDataSource,
    private val wellnessNewsLocalDataSource: WellnessNewsLocalDataSource,
): HomeContentRepository {
    override suspend fun getHomeContent(): HomeContent = withContext(Dispatchers.IO) {
        val healthyRecipeList = healthyRecipeLocalDataSource.getAllHealthyRecipes()
        val wellnessNewsList = wellnessNewsLocalDataSource.getAllWellnessNews()
        delay(1_000L.milliseconds)
        return@withContext HomeContent(
            healthyRecipeList = healthyRecipeList,
            wellnessNewsList = wellnessNewsList,
        )
    }
}
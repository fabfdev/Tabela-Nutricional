package br.com.fabfdev.tabelanutricional.core.data.repository

import br.com.fabfdev.tabelanutricional.core.data.datasource.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.datasource.WellnessNewsLocalDataSource
import br.com.fabfdev.tabelanutricional.core.domain.model.HomeContent
import br.com.fabfdev.tabelanutricional.core.domain.repository.HomeContentRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HomeContentRepositoryImpl(
    private val healthyRecipeLocalDataSource: HealthyRecipeLocalDataSource,
    private val wellnessNewsLocalDataSource: WellnessNewsLocalDataSource,
): HomeContentRepository {
    override suspend fun getHomeContent(): HomeContent = withContext(Dispatchers.IO) {
        val healthyRecipeList = healthyRecipeLocalDataSource.getAllHealthyRecipes()
        val wellnessNewsList = wellnessNewsLocalDataSource.getAllWellnessNews()
        return@withContext HomeContent(
            healthyRecipeList = healthyRecipeList,
            wellnessNewsList = wellnessNewsList,
        )
    }
}
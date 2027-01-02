package br.com.fabfdev.tabelanutricional.core.data.di

import androidx.room.Room
import br.com.fabfdev.tabelanutricional.core.data.datasource.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.datasource.SignInLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.datasource.WellnessNewsLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.datasource.local.SignInLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.core.data.datasource.local.database.HealthyRecipeDao
import br.com.fabfdev.tabelanutricional.core.data.datasource.local.database.NUTRICHEF_DATABASE_NAME
import br.com.fabfdev.tabelanutricional.core.data.datasource.local.database.NutriChefDatabase
import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.MockHealthyRecipeLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.MockWellnessNewsLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.core.data.repository.FavoriteRecipesRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.data.repository.HealthyRecipeRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.data.repository.HomeContentRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.data.repository.SignInRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.domain.repository.FavoriteRecipesRepository
import br.com.fabfdev.tabelanutricional.core.domain.repository.HealthyRecipeRepository
import br.com.fabfdev.tabelanutricional.core.domain.repository.HomeContentRepository
import br.com.fabfdev.tabelanutricional.core.domain.repository.SignInRepository
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataModule = module {
    single<NutriChefDatabase> {
        Room.databaseBuilder(
            androidApplication(),
            NutriChefDatabase::class.java,
            NUTRICHEF_DATABASE_NAME
        ).build()
    }
    single<HealthyRecipeDao> { get<NutriChefDatabase>().healthyRecipeDao() }
    single<SignInLocalDataSource> {
        SignInLocalDataSourceImpl(androidApplication())
    }
    singleOf(::MockHealthyRecipeLocalDataSourceImpl) {
        bind<HealthyRecipeLocalDataSource>()
    }
    singleOf(::MockWellnessNewsLocalDataSourceImpl) {
        bind<WellnessNewsLocalDataSource>()
    }
    singleOf(::HealthyRecipeRepositoryImpl) {
        bind<HealthyRecipeRepository>()
    }
    singleOf(::HomeContentRepositoryImpl) {
        bind<HomeContentRepository>()
    }
    single<SignInRepository> {
        SignInRepositoryImpl(get())
    }
    single<FavoriteRecipesRepository> {
        FavoriteRecipesRepositoryImpl(get())
    }
}
package br.com.fabfdev.tabelanutricional.core.data.di

import br.com.fabfdev.tabelanutricional.core.data.datasource.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.datasource.SignInLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.datasource.WellnessNewsLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.datasource.local.SignInLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.MockHealthyRecipeLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.MockWellnessNewsLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.core.data.repository.HealthyRecipeRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.data.repository.HomeContentRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.data.repository.SignInRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.domain.repository.HealthyRecipeRepository
import br.com.fabfdev.tabelanutricional.core.domain.repository.HomeContentRepository
import br.com.fabfdev.tabelanutricional.core.domain.repository.SignInRepository
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataModule = module {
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
}
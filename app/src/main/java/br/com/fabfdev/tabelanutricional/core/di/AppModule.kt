package br.com.fabfdev.tabelanutricional.core.di

import br.com.fabfdev.tabelanutricional.data.datasource.local.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.data.datasource.local.MockHealthyRecipeLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.data.datasource.local.MockWellnessNewsLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.data.datasource.local.WellnessNewsLocalDataSource
import br.com.fabfdev.tabelanutricional.data.repository.HomeContentRepositoryImpl
import br.com.fabfdev.tabelanutricional.domain.repository.HomeContentRepository
import br.com.fabfdev.tabelanutricional.domain.usecase.GetHealthyRecipeByIdUseCase
import br.com.fabfdev.tabelanutricional.domain.usecase.GetHomeContentUseCase
import br.com.fabfdev.tabelanutricional.ui.screen.details.HealthyRecipeDetailsViewModel
import br.com.fabfdev.tabelanutricional.ui.screen.home.HomeViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

object AppModule {
    val uiModule = module {
        viewModelOf(::HomeViewModel)
        viewModelOf(::HealthyRecipeDetailsViewModel)
    }
    val domainModule = module {
        factory { GetHomeContentUseCase(get()) }
        factory { GetHealthyRecipeByIdUseCase(get()) }
    }
    val dataModule = module {
        singleOf(::MockHealthyRecipeLocalDataSourceImpl) {
            bind<HealthyRecipeLocalDataSource>()
        }
        singleOf(::MockWellnessNewsLocalDataSourceImpl) {
            bind<WellnessNewsLocalDataSource>()
        }
        singleOf(::HomeContentRepositoryImpl) {
            bind<HomeContentRepository>()
        }
    }
}
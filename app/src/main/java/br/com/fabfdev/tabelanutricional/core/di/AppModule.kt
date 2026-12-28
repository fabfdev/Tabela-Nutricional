package br.com.fabfdev.tabelanutricional.core.di

import br.com.fabfdev.tabelanutricional.core.data.datasource.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.MockHealthyRecipeLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.MockWellnessNewsLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.core.data.datasource.WellnessNewsLocalDataSource
import br.com.fabfdev.tabelanutricional.core.data.repository.HealthyRecipeRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.data.repository.HomeContentRepositoryImpl
import br.com.fabfdev.tabelanutricional.core.domain.repository.HealthyRecipeRepository
import br.com.fabfdev.tabelanutricional.core.domain.repository.HomeContentRepository
import br.com.fabfdev.tabelanutricional.core.domain.usecase.GetHealthyRecipeByIdUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.GetHomeContentUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.IsHealthyRecipeFavoriteUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.UpdateHealthyRecipeFavoriteUseCase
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
        factory { IsHealthyRecipeFavoriteUseCase(get()) }
        factory { UpdateHealthyRecipeFavoriteUseCase(get()) }
    }
    val dataModule = module {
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
    }
}
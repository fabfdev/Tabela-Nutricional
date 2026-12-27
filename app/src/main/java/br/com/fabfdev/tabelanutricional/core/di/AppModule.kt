package br.com.fabfdev.tabelanutricional.core.di

import br.com.fabfdev.tabelanutricional.data.datasource.local.HealthyRecipeLocalDataSource
import br.com.fabfdev.tabelanutricional.data.datasource.local.MockHealthyRecipeLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.data.datasource.local.MockWellnessNewsLocalDataSourceImpl
import br.com.fabfdev.tabelanutricional.data.datasource.local.WellnessNewsLocalDataSource
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

object AppModule {
    val uiModule = module {

    }
    val domain = module {

    }
    val dataModule = module {
        singleOf(::MockHealthyRecipeLocalDataSourceImpl) {
            bind<HealthyRecipeLocalDataSource>()
        }
        singleOf(::MockWellnessNewsLocalDataSourceImpl) {
            bind<WellnessNewsLocalDataSource>()
        }
    }
}
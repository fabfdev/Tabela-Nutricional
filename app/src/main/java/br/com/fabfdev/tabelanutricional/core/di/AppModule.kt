package br.com.fabfdev.tabelanutricional.core.di

import br.com.fabfdev.tabelanutricional.ui.screen.details.HealthyRecipeDetailsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

object AppModule {
    val uiModule = module {
        viewModelOf(::HealthyRecipeDetailsViewModel)
    }
}
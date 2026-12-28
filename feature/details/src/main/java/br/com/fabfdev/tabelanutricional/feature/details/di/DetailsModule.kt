package br.com.fabfdev.tabelanutricional.feature.details.di

import br.com.fabfdev.tabelanutricional.feature.details.details.HealthyRecipeDetailsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val detailsModule = module {
    viewModelOf(::HealthyRecipeDetailsViewModel)
}
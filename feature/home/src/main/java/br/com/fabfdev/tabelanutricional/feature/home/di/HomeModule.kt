package br.com.fabfdev.tabelanutricional.feature.home.di

import br.com.fabfdev.tabelanutricional.feature.home.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val homeModule = module {
    viewModelOf(::HomeViewModel)
}
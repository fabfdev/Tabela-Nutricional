package br.com.fabfdev.tabelanutricional.feature.search.di

import br.com.fabfdev.tabelanutricional.feature.search.SearchViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val searchModule = module {
    viewModelOf(::SearchViewModel)
}
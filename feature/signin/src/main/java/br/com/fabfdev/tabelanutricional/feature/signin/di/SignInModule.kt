package br.com.fabfdev.tabelanutricional.feature.signin.di

import br.com.fabfdev.tabelanutricional.feature.signin.SignInViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val signInModule = module {
    viewModelOf(::SignInViewModel)
}
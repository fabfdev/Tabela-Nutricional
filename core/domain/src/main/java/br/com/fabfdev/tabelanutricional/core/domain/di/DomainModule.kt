package br.com.fabfdev.tabelanutricional.core.domain.di

import br.com.fabfdev.tabelanutricional.core.domain.usecase.GetHealthyRecipeByIdUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.GetHomeContentUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.IsHealthyRecipeFavoriteUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.IsUserSignedInUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.SearchContentUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.UpdateHealthyRecipeFavoriteUseCase
import br.com.fabfdev.tabelanutricional.core.domain.usecase.UpdateUserSignedInUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetHomeContentUseCase(get()) }
    factory { GetHealthyRecipeByIdUseCase(get()) }
    factory { IsHealthyRecipeFavoriteUseCase(get()) }
    factory { UpdateHealthyRecipeFavoriteUseCase(get()) }
    factory { IsUserSignedInUseCase(get()) }
    factory { UpdateUserSignedInUseCase(get()) }
    factory { SearchContentUseCase(get()) }
}
package br.com.fabfdev.tabelanutricional.core.domain.usecase

import br.com.fabfdev.tabelanutricional.core.domain.repository.SignInRepository

class IsUserSignedIn(
    private val signInRepository: SignInRepository,
) {

    operator fun invoke() = signInRepository.isSignedIn

}
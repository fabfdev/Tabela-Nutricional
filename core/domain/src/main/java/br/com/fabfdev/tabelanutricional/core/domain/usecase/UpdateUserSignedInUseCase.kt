package br.com.fabfdev.tabelanutricional.core.domain.usecase

import br.com.fabfdev.tabelanutricional.core.domain.repository.SignInRepository

class UpdateUserSignedInUseCase(
    private val signInRepository: SignInRepository,
) {
    suspend operator fun invoke(isSignedIn: Boolean) {
        signInRepository.setSignedIn(isSignedIn)
    }
}
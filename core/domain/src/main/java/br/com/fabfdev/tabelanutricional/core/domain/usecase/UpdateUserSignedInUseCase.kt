package br.com.fabfdev.tabelanutricional.core.domain.usecase

import br.com.fabfdev.tabelanutricional.core.domain.repository.SignInRepository

class UpdateUserSignedInUseCase(
    private val signInRepository: SignInRepository,
) {
    suspend operator fun invoke(isSignedIn: Boolean): Result<Unit> = try {
        signInRepository.setSignedIn(isSignedIn)
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
}
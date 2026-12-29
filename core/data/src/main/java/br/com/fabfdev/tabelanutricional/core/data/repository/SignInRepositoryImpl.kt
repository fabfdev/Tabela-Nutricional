package br.com.fabfdev.tabelanutricional.core.data.repository

import br.com.fabfdev.tabelanutricional.core.data.datasource.SignInLocalDataSource
import br.com.fabfdev.tabelanutricional.core.domain.repository.SignInRepository
import kotlinx.coroutines.flow.Flow

class SignInRepositoryImpl(
    private val signInLocalDataSource: SignInLocalDataSource,
): SignInRepository {

    override val isSignedIn: Flow<Boolean>
        get() = signInLocalDataSource.isSignedIn

    override suspend fun setSignedIn(value: Boolean) {
        signInLocalDataSource.setSignedIn(value)
    }

}
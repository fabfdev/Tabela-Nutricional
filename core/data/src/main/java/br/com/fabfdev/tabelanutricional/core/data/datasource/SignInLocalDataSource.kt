package br.com.fabfdev.tabelanutricional.core.data.datasource

import kotlinx.coroutines.flow.Flow

interface SignInLocalDataSource {
    val isSignedIn: Flow<Boolean>
    suspend fun setSignedIn(value: Boolean)
}
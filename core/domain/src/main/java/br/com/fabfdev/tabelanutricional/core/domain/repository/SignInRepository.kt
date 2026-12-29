package br.com.fabfdev.tabelanutricional.core.domain.repository

import kotlinx.coroutines.flow.Flow

interface SignInRepository {
    val isSignedIn: Flow<Boolean>
    suspend fun setSignedIn(value: Boolean)
}
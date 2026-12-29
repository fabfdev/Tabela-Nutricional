package br.com.fabfdev.tabelanutricional.core.data.datasource.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import br.com.fabfdev.tabelanutricional.core.data.datasource.SignInLocalDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val SIGN_IN_DATASTORE_NAME = "sign_in"
private val IS_SIGNED_IN = booleanPreferencesKey("is_signed_in")

class SignInLocalDataSourceImpl(
    private val context: Context,
): SignInLocalDataSource {

    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
        name = SIGN_IN_DATASTORE_NAME
    )

    override val isSignedIn: Flow<Boolean>
        get() = context.dataStore.data
            .map { it[IS_SIGNED_IN] ?: false }

    override suspend fun setSignedIn(value: Boolean) {
        context.dataStore.edit { it[IS_SIGNED_IN] = value }
    }

}
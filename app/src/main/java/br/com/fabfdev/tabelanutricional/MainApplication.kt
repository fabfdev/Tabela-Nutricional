package br.com.fabfdev.tabelanutricional

import android.app.Application
import br.com.fabfdev.tabelanutricional.core.data.di.dataModule
import br.com.fabfdev.tabelanutricional.core.di.AppModule.uiModule
import br.com.fabfdev.tabelanutricional.core.domain.di.domainModule
import br.com.fabfdev.tabelanutricional.feature.home.di.homeModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MainApplication)
            modules(dataModule, domainModule, homeModule, uiModule)
        }
    }

}
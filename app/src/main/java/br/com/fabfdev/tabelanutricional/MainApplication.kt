package br.com.fabfdev.tabelanutricional

import android.app.Application
import br.com.fabfdev.tabelanutricional.core.di.AppModule.dataModule
import br.com.fabfdev.tabelanutricional.core.di.AppModule.domainModule
import br.com.fabfdev.tabelanutricional.core.di.AppModule.uiModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MainApplication)
            modules(dataModule, domainModule, uiModule)
        }
    }

}
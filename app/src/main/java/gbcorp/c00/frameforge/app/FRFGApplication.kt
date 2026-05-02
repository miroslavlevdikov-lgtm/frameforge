package gbcorp.c00.frameforge.app

import android.app.Application
import gbcorp.c00.frameforge.app.di.dataModule
import gbcorp.c00.frameforge.app.di.dispatcherModule
import gbcorp.c00.frameforge.app.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class FRFGApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@FRFGApplication)
            modules(appModules)
        }
    }
}
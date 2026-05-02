package gbcorp.c00.frameforge.app.di

import gbcorp.c00.frameforge.app.data.datastore.SPRBTOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { SPRBTOnboardingPrefs(androidContext()) }
}
package gbcorp.c00.frameforge.app.di

import gbcorp.c00.frameforge.app.data.repository.FRFGBookingRepository
import gbcorp.c00.frameforge.app.data.repository.SPRBTOnboardingRepo
import gbcorp.c00.frameforge.app.data.repository.FRFGServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        SPRBTOnboardingRepo(
            sprbtOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { FRFGServiceRepository() }

    single{
        FRFGBookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}
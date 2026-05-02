package gbcorp.c00.frameforge.app.di

import gbcorp.c00.frameforge.app.ui.viewmodel.FRFGBookingViewModel
import gbcorp.c00.frameforge.app.ui.viewmodel.FRFGCheckoutViewModel
import gbcorp.c00.frameforge.app.ui.viewmodel.SPRBTOnboardingVM
import gbcorp.c00.frameforge.app.ui.viewmodel.FRFGServiceDetailsViewModel
import gbcorp.c00.frameforge.app.ui.viewmodel.FRFGServiceViewModel
import gbcorp.c00.frameforge.app.ui.viewmodel.SPRBTSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        SPRBTSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        SPRBTOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        FRFGServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        FRFGServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        FRFGBookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        FRFGCheckoutViewModel(
            bookingRepository = get(),
        )
    }
}
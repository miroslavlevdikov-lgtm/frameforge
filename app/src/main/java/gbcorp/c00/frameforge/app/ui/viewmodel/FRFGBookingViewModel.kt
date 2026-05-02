package gbcorp.c00.frameforge.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c00.frameforge.app.data.repository.FRFGBookingRepository
import gbcorp.c00.frameforge.app.data.repository.FRFGServiceRepository
import gbcorp.c00.frameforge.app.ui.state.FRFGBookingUiState
import gbcorp.c00.frameforge.app.ui.state.FRFGDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

class FRFGBookingViewModel(
    private val bookingRepository: FRFGBookingRepository,
    private val serviceRepository: FRFGServiceRepository,
) : ViewModel() {
    private val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")

    private val _bookingsState =
        MutableStateFlow<FRFGDataUiState<List<FRFGBookingUiState>>>(FRFGDataUiState.Initial)
    val bookingsState: StateFlow<FRFGDataUiState<List<FRFGBookingUiState>>>
        get() = _bookingsState.asStateFlow()

    init {
        observeBookings()
    }

    private fun observeBookings() {
        viewModelScope.launch {
            bookingRepository.observeAll().collect { bookings ->
                val mapped = bookings.mapNotNull { booking ->
                    serviceRepository.getById(booking.serviceId)?.let { service ->
                        FRFGBookingUiState(
                            serviceName = service.name,
                            bookingNumber = booking.bookingNumber,
                            customerFirstName = booking.customerFirstName,
                            customerLastName = booking.customerLastName,
                            timestamp = booking.timestamp.format(formatter)
                        )
                    }
                }

                _bookingsState.update {
                    FRFGDataUiState.from(mapped)
                }
            }
        }
    }

    fun cancelBooking(bookingNumber: String){
        viewModelScope.launch {
            bookingRepository.deleteByBookingNumber(bookingNumber)
        }
    }
}
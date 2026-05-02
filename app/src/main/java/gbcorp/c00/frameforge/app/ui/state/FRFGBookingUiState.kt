package gbcorp.c00.frameforge.app.ui.state

data class FRFGBookingUiState(
    val serviceName: String,
    val bookingNumber: String,
    val customerFirstName: String,
    val customerLastName: String,
    val timestamp: String,
)
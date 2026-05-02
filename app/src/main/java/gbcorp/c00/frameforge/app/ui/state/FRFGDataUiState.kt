package gbcorp.c00.frameforge.app.ui.state

sealed class FRFGDataUiState<out T> {

    object Initial : FRFGDataUiState<Nothing>()
    object Empty : FRFGDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : FRFGDataUiState<T>()

    companion object {
        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): FRFGDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}
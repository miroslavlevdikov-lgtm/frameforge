package gbcorp.c00.frameforge.app.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import gbcorp.c00.frameforge.app.ui.state.FRFGDataUiState

@Composable
fun <T> SPRBTContentWrapper(
    modifier: Modifier = Modifier,
    dataState: FRFGDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is FRFGDataUiState.Populated -> {
                dataPopulated()
            }

            FRFGDataUiState.Empty -> {
                dataEmpty()
            }

            FRFGDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}
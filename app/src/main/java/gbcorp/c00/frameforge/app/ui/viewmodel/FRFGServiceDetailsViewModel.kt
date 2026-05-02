package gbcorp.c00.frameforge.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c00.frameforge.app.data.model.ServiceModel
import gbcorp.c00.frameforge.app.data.repository.FRFGServiceRepository
import gbcorp.c00.frameforge.app.ui.state.FRFGDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FRFGServiceDetailsViewModel(
    private val serviceRepository: FRFGServiceRepository,
) : ViewModel() {
    private val _serviceState = MutableStateFlow<FRFGDataUiState<ServiceModel>>(FRFGDataUiState.Initial)
    val serviceState: StateFlow<FRFGDataUiState<ServiceModel>>
        get() = _serviceState.asStateFlow()

    fun observeServiceById(id: Int){
        viewModelScope.launch {
            serviceRepository.observeById(id).collect { service ->
                _serviceState.update {
                    FRFGDataUiState.from(service)
                }
            }
        }
    }
}
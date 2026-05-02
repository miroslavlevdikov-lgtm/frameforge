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

class FRFGServiceViewModel(
    private val serviceRepository: FRFGServiceRepository
) : ViewModel() {
    private val _servicesState =
        MutableStateFlow<FRFGDataUiState<List<ServiceModel>>>(FRFGDataUiState.Initial)
    val servicesState: StateFlow<FRFGDataUiState<List<ServiceModel>>>
        get() = _servicesState.asStateFlow()

    init {
        observeServices()
    }

    private fun observeServices() {
        viewModelScope.launch {
            serviceRepository.observeAll().collect { services ->
                _servicesState.update {
                    FRFGDataUiState.from(services)
                }
            }
        }
    }
}
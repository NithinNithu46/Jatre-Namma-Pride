package com.jatrenamma.app.presentation.screens.safety

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jatrenamma.app.domain.model.EmergencyContact
import com.jatrenamma.app.domain.model.ParkingZone
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.model.SafetyInfo
import com.jatrenamma.app.domain.repository.SafetyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class SafetyUiState(
    val isLoading: Boolean = false,
    val safetyInfo: List<SafetyInfo> = emptyList(),
    val emergencyContacts: List<EmergencyContact> = emptyList(),
    val parkingZones: List<ParkingZone> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class SafetyViewModel @Inject constructor(
    private val safetyRepository: SafetyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SafetyUiState())
    val uiState: StateFlow<SafetyUiState> = _uiState.asStateFlow()

    init {
        loadSafetyData()
    }

    fun loadSafetyData() {
        safetyRepository.getSafetyInfo()
            .onEach { resource ->
                when (resource) {
                    is Resource.Loading -> _uiState.update { it.copy(isLoading = true) }
                    is Resource.Success -> _uiState.update { it.copy(safetyInfo = resource.data, isLoading = false) }
                    is Resource.Error -> _uiState.update { it.copy(error = resource.message, isLoading = false) }
                }
            }.launchIn(viewModelScope)

        safetyRepository.getEmergencyContacts()
            .onEach { resource ->
                when (resource) {
                    is Resource.Success -> _uiState.update { it.copy(emergencyContacts = resource.data) }
                    is Resource.Error -> _uiState.update { it.copy(error = resource.message) }
                    else -> {}
                }
            }.launchIn(viewModelScope)

        safetyRepository.getParkingZones()
            .onEach { resource ->
                when (resource) {
                    is Resource.Success -> _uiState.update { it.copy(parkingZones = resource.data) }
                    is Resource.Error -> _uiState.update { it.copy(error = resource.message) }
                    else -> {}
                }
            }.launchIn(viewModelScope)
    }
}

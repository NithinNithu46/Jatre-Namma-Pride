package com.jatrenamma.app.presentation.screens.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jatrenamma.app.domain.model.MapMarkerItem
import com.jatrenamma.app.domain.model.MarkerType
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.MapRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class MapUiState(
    val isLoading: Boolean = false,
    val markers: List<MapMarkerItem> = emptyList(),
    val selectedMarker: MapMarkerItem? = null,
    val error: String? = null,
    val activeFilter: MarkerType? = null
)

@HiltViewModel
class MapViewModel @Inject constructor(
    private val mapRepository: MapRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    init {
        loadMarkers()
    }

    fun loadMarkers() {
        mapRepository.getMapMarkers()
            .onEach { resource ->
                when (resource) {
                    is Resource.Loading -> _uiState.update { it.copy(isLoading = true, error = null) }
                    is Resource.Success -> _uiState.update {
                        it.copy(isLoading = false, markers = resource.data, error = null)
                    }
                    is Resource.Error -> _uiState.update {
                        it.copy(isLoading = false, error = resource.message)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    fun selectMarker(marker: MapMarkerItem?) {
        _uiState.update { it.copy(selectedMarker = marker) }
    }

    fun setFilter(type: MarkerType?) {
        _uiState.update { it.copy(activeFilter = type) }
    }

    fun filteredMarkers(): List<MapMarkerItem> {
        val state = _uiState.value
        return if (state.activeFilter == null) state.markers
        else state.markers.filter { it.type == state.activeFilter }
    }
}

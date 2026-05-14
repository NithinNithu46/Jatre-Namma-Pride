package com.jatrenamma.app.presentation.screens.schedule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jatrenamma.app.domain.model.Event
import com.jatrenamma.app.domain.model.EventStatus
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.usecase.GetEventsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class ScheduleUiState(
    val isLoading: Boolean = false,
    val events: List<Event> = emptyList(),
    val ongoingEvents: List<Event> = emptyList(),
    val upcomingEvents: List<Event> = emptyList(),
    val completedEvents: List<Event> = emptyList(),
    val error: String? = null,
    val selectedFilter: EventStatus? = null
)

@HiltViewModel
class ScheduleViewModel @Inject constructor(
    private val getEventsUseCase: GetEventsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ScheduleUiState())
    val uiState: StateFlow<ScheduleUiState> = _uiState.asStateFlow()

    init {
        loadEvents()
    }

    fun loadEvents() {
        getEventsUseCase()
            .onEach { resource ->
                when (resource) {
                    is Resource.Loading -> _uiState.update { it.copy(isLoading = true, error = null) }
                    is Resource.Success -> {
                        val events = resource.data
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                events = events,
                                ongoingEvents = events.filter { e -> e.status == EventStatus.ONGOING },
                                upcomingEvents = events.filter { e -> e.status == EventStatus.UPCOMING },
                                completedEvents = events.filter { e -> e.status == EventStatus.COMPLETED },
                                error = null
                            )
                        }
                    }
                    is Resource.Error -> _uiState.update {
                        it.copy(isLoading = false, error = resource.message)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    fun setFilter(status: EventStatus?) {
        _uiState.update { it.copy(selectedFilter = status) }
    }

    fun filteredEvents(): List<Event> {
        val state = _uiState.value
        return when (state.selectedFilter) {
            EventStatus.ONGOING -> state.ongoingEvents
            EventStatus.UPCOMING -> state.upcomingEvents
            EventStatus.COMPLETED -> state.completedEvents
            null -> state.events
        }
    }
}

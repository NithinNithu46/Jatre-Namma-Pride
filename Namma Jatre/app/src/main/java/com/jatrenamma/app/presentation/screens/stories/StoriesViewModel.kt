package com.jatrenamma.app.presentation.screens.stories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jatrenamma.app.domain.model.CulturalStory
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.usecase.GetStoriesUseCase
import com.jatrenamma.app.domain.repository.StoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StoriesUiState(
    val isLoading: Boolean = false,
    val stories: List<CulturalStory> = emptyList(),
    val selectedStory: CulturalStory? = null,
    val error: String? = null
)

@HiltViewModel
class StoriesViewModel @Inject constructor(
    private val getStoriesUseCase: GetStoriesUseCase,
    private val storyRepository: StoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StoriesUiState())
    val uiState: StateFlow<StoriesUiState> = _uiState.asStateFlow()

    init {
        loadStories()
    }

    fun loadStories() {
        getStoriesUseCase()
            .onEach { resource ->
                when (resource) {
                    is Resource.Loading -> _uiState.update { it.copy(isLoading = true, error = null) }
                    is Resource.Success -> _uiState.update {
                        it.copy(isLoading = false, stories = resource.data, error = null)
                    }
                    is Resource.Error -> _uiState.update {
                        it.copy(isLoading = false, error = resource.message)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    fun loadStoryById(id: String) {
        viewModelScope.launch {
            when (val result = storyRepository.getStoryById(id)) {
                is Resource.Success -> _uiState.update { it.copy(selectedStory = result.data) }
                is Resource.Error -> _uiState.update { it.copy(error = result.message) }
                else -> {}
            }
        }
    }
}

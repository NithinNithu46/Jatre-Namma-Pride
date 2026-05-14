package com.jatrenamma.app.presentation.screens.lostfound

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jatrenamma.app.domain.model.LostFoundItem
import com.jatrenamma.app.domain.model.LostFoundStatus
import com.jatrenamma.app.domain.model.LostFoundType
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.LostFoundRepository
import com.jatrenamma.app.domain.usecase.GetLostFoundItemsUseCase
import com.jatrenamma.app.domain.usecase.ReportLostItemUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LostFoundUiState(
    val isLoading: Boolean = false,
    val items: List<LostFoundItem> = emptyList(),
    val error: String? = null,
    val isSubmitting: Boolean = false,
    val submitSuccess: Boolean = false,
    val submitError: String? = null
)

data class ReportFormState(
    val title: String = "",
    val description: String = "",
    val contactNumber: String = "",
    val lastSeenLocation: String = "",
    val reportedBy: String = "",
    val type: LostFoundType = LostFoundType.ITEM,
    val imageUri: Uri? = null,
    val titleError: String? = null,
    val descriptionError: String? = null,
    val contactError: String? = null
)

@HiltViewModel
class LostFoundViewModel @Inject constructor(
    private val getLostFoundItemsUseCase: GetLostFoundItemsUseCase,
    private val reportLostItemUseCase: ReportLostItemUseCase,
    private val repository: LostFoundRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LostFoundUiState())
    val uiState: StateFlow<LostFoundUiState> = _uiState.asStateFlow()

    private val _formState = MutableStateFlow(ReportFormState())
    val formState: StateFlow<ReportFormState> = _formState.asStateFlow()

    init {
        loadItems()
    }

    fun loadItems() {
        getLostFoundItemsUseCase()
            .onEach { resource ->
                when (resource) {
                    is Resource.Loading -> _uiState.update { it.copy(isLoading = true, error = null) }
                    is Resource.Success -> _uiState.update {
                        it.copy(isLoading = false, items = resource.data, error = null)
                    }
                    is Resource.Error -> _uiState.update {
                        it.copy(isLoading = false, error = resource.message)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    fun updateTitle(value: String) = _formState.update { it.copy(title = value, titleError = null) }
    fun updateDescription(value: String) = _formState.update { it.copy(description = value, descriptionError = null) }
    fun updateContact(value: String) = _formState.update { it.copy(contactNumber = value, contactError = null) }
    fun updateLocation(value: String) = _formState.update { it.copy(lastSeenLocation = value) }
    fun updateReportedBy(value: String) = _formState.update { it.copy(reportedBy = value) }
    fun updateType(type: LostFoundType) = _formState.update { it.copy(type = type) }
    fun updateImageUri(uri: Uri?) = _formState.update { it.copy(imageUri = uri) }

    private fun validateForm(): Boolean {
        val form = _formState.value
        var isValid = true
        if (form.title.isBlank()) {
            _formState.update { it.copy(titleError = "Title is required") }
            isValid = false
        }
        if (form.description.isBlank()) {
            _formState.update { it.copy(descriptionError = "Description is required") }
            isValid = false
        }
        if (form.contactNumber.isBlank()) {
            _formState.update { it.copy(contactError = "Contact number is required") }
            isValid = false
        } else if (!form.contactNumber.matches(Regex("^[0-9]{10}$"))) {
            _formState.update { it.copy(contactError = "Enter a valid 10-digit number") }
            isValid = false
        }
        return isValid
    }

    fun submitReport() {
        if (!validateForm()) return
        val form = _formState.value
        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true, submitError = null) }
            val item = LostFoundItem(
                title = form.title,
                description = form.description,
                contactNumber = form.contactNumber,
                lastSeenLocation = form.lastSeenLocation,
                reportedBy = form.reportedBy,
                type = form.type,
                status = LostFoundStatus.ACTIVE
            )
            when (val result = reportLostItemUseCase(item, form.imageUri)) {
                is Resource.Success -> {
                    _uiState.update { it.copy(isSubmitting = false, submitSuccess = true) }
                    _formState.value = ReportFormState()
                }
                is Resource.Error -> _uiState.update {
                    it.copy(isSubmitting = false, submitError = result.message)
                }
                else -> {}
            }
        }
    }

    fun markAsResolved(itemId: String) {
        viewModelScope.launch {
            repository.markAsResolved(itemId)
        }
    }

    fun resetSubmitState() {
        _uiState.update { it.copy(submitSuccess = false, submitError = null) }
    }
}

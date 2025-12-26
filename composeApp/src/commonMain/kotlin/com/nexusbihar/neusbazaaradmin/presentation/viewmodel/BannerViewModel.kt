package com.nexusbihar.neusbazaaradmin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.BannerModel
import com.nexusbihar.neusbazaaradmin.domain.usecases.AddBannerUseCase
import com.nexusbihar.neusbazaaradmin.presentation.screens.banner.AddBannerUiEvent
import com.nexusbihar.neusbazaaradmin.presentation.screens.banner.AddBannerUiState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Clock

class AddBannerViewModel(
    private val addBannerUseCase: AddBannerUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddBannerUiState())
    val uiState: StateFlow<AddBannerUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<AddBannerUiEvent>(
        replay = 0,
        extraBufferCapacity = 1
    )
    val events: SharedFlow<AddBannerUiEvent> = _events.asSharedFlow()

    fun updateName(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun onImageSelected(uri: String) {
        _uiState.update { it.copy(imageUrl = uri) }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    fun addBanner() {
        val state = _uiState.value

        if (!state.isFormValid) {
            _events.tryEmit(AddBannerUiEvent.ShowSnackBar("Please fill all fields"))
            return
        }

        viewModelScope.launch {
            val banner = BannerModel(
                name = state.name.trim(),
                image = state.imageUrl ?: "",
                date = Clock.System.now().toEpochMilliseconds()
            )

            addBannerUseCase(banner).collectLatest { result ->
                when (result) {
                    is ResultState.Loading -> {
                        _uiState.update { it.copy(isLoading = true, error = null) }
                    }

                    is ResultState.Success -> {
                        _uiState.update { it.copy(isLoading = false) }
                        _events.tryEmit(AddBannerUiEvent.ShowSnackBar("Banner added successfully!"))
                        kotlinx.coroutines.delay(500)
                        _events.tryEmit(AddBannerUiEvent.NavigateBack)
                    }

                    is ResultState.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                        _events.tryEmit(
                            AddBannerUiEvent.ShowSnackBar(
                                result.message ?: "Failed to add banner"
                            )
                        )
                    }
                }
            }
        }
    }
}
package com.nexusbihar.neusbazaaradmin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.ProductModel
import com.nexusbihar.neusbazaaradmin.domain.usecases.AddProductUseCase
import com.nexusbihar.neusbazaaradmin.presentation.screens.product.AddProductUiEvent
import com.nexusbihar.neusbazaaradmin.presentation.screens.product.AddProductUiState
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

class AddProductViewModel(
    private val addProductUseCase: AddProductUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddProductUiState())
    val uiState: StateFlow<AddProductUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<AddProductUiEvent>(
        replay = 0,
        extraBufferCapacity = 1
    )
    val events: SharedFlow<AddProductUiEvent> = _events.asSharedFlow()

    fun updateName(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun updateDescription(value: String) {
        _uiState.update { it.copy(description = value) }
    }

    fun updateCategory(value: String) {
        _uiState.update { it.copy(category = value) }
    }

    fun updatePrice(value: String) {
        // Allow only numbers and decimal point
        if (value.isEmpty() || value.matches(Regex("^\\d*\\.?\\d*$"))) {
            _uiState.update { it.copy(price = value) }
        }
    }

    fun updateFinalPrice(value: String) {
        // Allow only numbers and decimal point
        if (value.isEmpty() || value.matches(Regex("^\\d*\\.?\\d*$"))) {
            _uiState.update { it.copy(finalPrice = value) }
        }
    }

    fun updateAvailableUnits(value: String) {
        // Allow only integers
        if (value.isEmpty() || value.matches(Regex("^\\d+$"))) {
            _uiState.update { it.copy(availableUnits = value) }
        }
    }

    fun updateImageUrl(url: String) {
        _uiState.update { it.copy(imageUrl = url) }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    fun addProduct() {
        val state = _uiState.value

        // Validate form
        if (!state.isFormValid) {
            _events.tryEmit(AddProductUiEvent.ShowSnackBar("Please fill all fields"))
            return
        }

        // Validate prices
        val originalPrice = state.price.toDoubleOrNull()
        val finalPrice = state.finalPrice.toDoubleOrNull()

        if (originalPrice == null || originalPrice <= 0) {
            _events.tryEmit(AddProductUiEvent.ShowSnackBar("Invalid original price"))
            return
        }

        if (finalPrice == null || finalPrice <= 0) {
            _events.tryEmit(AddProductUiEvent.ShowSnackBar("Invalid final price"))
            return
        }

        if (finalPrice > originalPrice) {
            _events.tryEmit(AddProductUiEvent.ShowSnackBar("Final price cannot be greater than original price"))
            return
        }

        val units = state.availableUnits.toIntOrNull()
        if (units == null || units < 0) {
            _events.tryEmit(AddProductUiEvent.ShowSnackBar("Invalid available units"))
            return
        }

        viewModelScope.launch {
            val product = ProductModel(
                name = state.name.trim(),
                description = state.description.trim(),
                category = state.category.trim(),
                price = state.price,
                finalPrice = state.finalPrice,
                availableUnits = units,
                image = state.imageUrl ?: "",
                date = Clock.System.now().toEpochMilliseconds()
            )

            addProductUseCase(product).collectLatest { result ->
                when (result) {
                    is ResultState.Loading -> {
                        _uiState.update { it.copy(isLoading = true, error = null) }
                    }

                    is ResultState.Success -> {
                        _uiState.update { it.copy(isLoading = false) }
                        _events.tryEmit(AddProductUiEvent.ShowSnackBar("Product added successfully!"))
                        kotlinx.coroutines.delay(500)
                        _events.tryEmit(AddProductUiEvent.NavigateBack)
                    }

                    is ResultState.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                        _events.tryEmit(
                            AddProductUiEvent.ShowSnackBar(
                                result.message ?: "Failed to add product"
                            )
                        )
                    }
                }
            }
        }
    }

    fun onImageSelected(uri: String) {
        _uiState.update { it.copy(imageUrl = uri) }
        // handle additional processing (like compression) here
    }
}
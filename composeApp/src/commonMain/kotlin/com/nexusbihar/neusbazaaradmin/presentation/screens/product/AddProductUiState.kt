package com.nexusbihar.neusbazaaradmin.presentation.screens.product

data class AddProductUiState(
    val name: String = "",
    val description: String = "",
    val category: String = "",
    val price: String = "",
    val finalPrice: String = "",
    val availableUnits: String = "",
    val imageUrl: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val isFormValid: Boolean
        get() = name.isNotBlank() &&
                description.isNotBlank() &&
                category.isNotBlank() &&
                price.isNotBlank() &&
                finalPrice.isNotBlank() &&
                availableUnits.isNotBlank() &&
                !imageUrl.isNullOrEmpty()
}

sealed interface AddProductUiEvent {
    data class ShowSnackBar(val message: String) : AddProductUiEvent
    data object NavigateBack : AddProductUiEvent
}

package com.nexusbihar.neusbazaaradmin.presentation.screens.category

data class AddCategoryUiState(
    val name: String = "",
    val createdBy: String = "",
    val imageUrl: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val isFormValid: Boolean
        get() = name.isNotBlank() &&
                createdBy.isNotBlank() &&
                !imageUrl.isNullOrEmpty()
}

sealed interface AddCategoryUiEvent {
    data class ShowSnackBar(val message: String) : AddCategoryUiEvent
    data object NavigateBack : AddCategoryUiEvent
}

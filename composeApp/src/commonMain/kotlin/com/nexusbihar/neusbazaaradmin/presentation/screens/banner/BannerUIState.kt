package com.nexusbihar.neusbazaaradmin.presentation.screens.banner

data class AddBannerUiState(
    val name: String = "",
    val imageUrl: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val isFormValid: Boolean
        get() = name.isNotBlank() && !imageUrl.isNullOrEmpty()
}

sealed interface AddBannerUiEvent {
    data class ShowSnackBar(val message: String) : AddBannerUiEvent
    data object NavigateBack : AddBannerUiEvent
}

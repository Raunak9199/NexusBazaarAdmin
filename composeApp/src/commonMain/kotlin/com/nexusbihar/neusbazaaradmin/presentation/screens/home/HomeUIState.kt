package com.nexusbihar.neusbazaaradmin.presentation.screens.home

import com.nexusbihar.neusbazaaradmin.domain.models.UserModel

sealed interface HomeUiEvent {
    data class ShowSnackBar(val message: String) : HomeUiEvent
    object NavigateToLogin : HomeUiEvent
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val userData: UserModel? =null,
    val isLogout: Boolean = false
)

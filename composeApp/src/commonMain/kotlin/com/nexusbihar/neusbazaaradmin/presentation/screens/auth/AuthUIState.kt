package com.nexusbihar.neusbazaaradmin.presentation.screens.auth

//import com.nexusbihar.neusbazaaradmin.domain.models.AdminUser
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel

sealed interface SignupUiEvent {
    data class ShowSnackBar(val message: String) : SignupUiEvent
    object NavigateToLogin : SignupUiEvent
}

data class SignupScreenState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val password: String = "",
    val phoneNumber: String = "",
    val address: String = "",
    val profileImage: String = "",
    val role: String = "admin",

    val isLoading: Boolean =false,
    val error: String? = null,
    val userId: String? = null
)

sealed interface LoginUiEvent {
    data class ShowSnackBar(val message: String) : LoginUiEvent
    object NavigateToHome : LoginUiEvent
}
data class LoginScreenState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val userData: UserModel? =null,
)

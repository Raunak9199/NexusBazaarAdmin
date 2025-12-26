package com.nexusbihar.neusbazaaradmin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel
import com.nexusbihar.neusbazaaradmin.domain.usecases.SignupAdminUseCase
import com.nexusbihar.neusbazaaradmin.presentation.screens.auth.SignupScreenState
import com.nexusbihar.neusbazaaradmin.presentation.screens.auth.SignupUiEvent
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignupViewModel(
    private val signupUseCase: SignupAdminUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignupScreenState())
    val uiState: StateFlow<SignupScreenState> = _uiState

    private val _events = MutableSharedFlow<SignupUiEvent>()
    val events: SharedFlow<SignupUiEvent> = _events

    fun onFirstNameChange(value: String) {
        _uiState.update { it.copy(firstName = value, error = null) }
    }

    fun onLastNameChange(value: String) {
        _uiState.update { it.copy(lastName = value, error = null) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, error = null) }
    }

    fun onPasswordChange(value: String) {
        _uiState.update { it.copy(password = value, error = null) }
    }

    fun onPhoneChange(value: String) {
        _uiState.update { it.copy(phoneNumber = value, error = null) }
    }

    fun onAddressChange(value: String) {
        _uiState.update { it.copy(address = value, error = null) }
    }

    fun signup() {
        _uiState.update { it.copy(error = null) }

        val state = _uiState.value

        if (
            state.firstName.isBlank() ||
            state.lastName.isBlank() ||
            state.email.isBlank() ||
            state.password.isBlank() ||
            state.phoneNumber.isBlank()
        ) {
            _uiState.update {
                it.copy(error = "All fields are required")
            }
            return
        }

        val user = UserModel(
            firstName = state.firstName,
            lastName = state.lastName,
            email = state.email,
            phoneNumber = state.phoneNumber,
            address = state.address,
            profileImage = state.profileImage,
            role = state.role
        )

        viewModelScope.launch {
            signupUseCase(state.email, state.password, user).collect { result ->
                when (result) {
                    is ResultState.Loading -> {
                        _uiState.update { it.copy(isLoading = true, error = null) }
                    }

                    is ResultState.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                userId = result.data
                            )
                        }
                        _events.emit(
                            SignupUiEvent.ShowSnackBar("Signup successful 🎉")
                        )

//                        _events.emit(
//                            SignupUiEvent.NavigateToLogin
//                        )
                    }

                    is ResultState.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                        _events.emit(
                            SignupUiEvent.ShowSnackBar(result.message)
                        )
                    }
                }
            }
        }
    }
}

package com.nexusbihar.neusbazaaradmin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.usecases.LoginAdminUseCase
import com.nexusbihar.neusbazaaradmin.domain.usecases.LogoutAdminUseCase
import com.nexusbihar.neusbazaaradmin.presentation.screens.auth.LoginScreenState
import com.nexusbihar.neusbazaaradmin.presentation.screens.auth.LoginUiEvent
import com.nexusbihar.neusbazaaradmin.presentation.screens.home.HomeUiEvent
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginAdminUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginScreenState())
    val uiState: StateFlow<LoginScreenState> = _uiState

    private val _events = MutableSharedFlow<LoginUiEvent>(
        replay = 0, extraBufferCapacity = 1
    )
    val events: SharedFlow<LoginUiEvent> = _events

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, error = null) }
    }

    fun onPasswordChange(value: String) {
        _uiState.update { it.copy(password = value, error = null) }
    }

    fun login() {
        val state = _uiState.value

        if (state.email.isBlank() || state.password.isBlank()) {
            _uiState.update {
                it.copy(error = "Email & Password required")
            }
            return
        }

        viewModelScope.launch {
            loginUseCase(state.email, state.password).collect { result ->
                when (result) {
                    is ResultState.Loading -> {
                        _uiState.update {
                            it.copy(isLoading = true, error = null)
                        }
                    }

                    is ResultState.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                userData = result.data
                            )
                        }
//                        _events.tryEmit(LoginUiEvent.ShowSnackBar("Logged in successfully"))

                    }

                    is ResultState.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            }
        }
    }


}

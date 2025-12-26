package com.nexusbihar.neusbazaaradmin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.data.local.repo.UserLocalRepository
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel
import com.nexusbihar.neusbazaaradmin.domain.usecases.GetCurrentUserUseCase
import com.nexusbihar.neusbazaaradmin.domain.usecases.LogoutAdminUseCase
import com.nexusbihar.neusbazaaradmin.presentation.screens.home.HomeUiEvent
import com.nexusbihar.neusbazaaradmin.presentation.screens.home.HomeUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UserViewModel(
    private val userLocalRepository: UserLocalRepository,
    private val logoutAdminUseCase: LogoutAdminUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,

) : ViewModel() {

    private val _currentUser = MutableStateFlow<UserModel?>(null)
    val currentUser: StateFlow<UserModel?> = _currentUser

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    private val _events = MutableSharedFlow<HomeUiEvent>(
        replay = 0, extraBufferCapacity = 1
    )
    val events: SharedFlow<HomeUiEvent> = _events

    fun setUser(user: UserModel) {
        _currentUser.value = user
        userLocalRepository.saveUser(user)
    }

    init {
        loadUser()
    }

    fun clearUser() {
        _currentUser.value = null
        userLocalRepository.clearUser()
    }

    fun restoreUserFromDb(): Boolean {
        val user = userLocalRepository.getUser()
        return if (user != null) {
            _currentUser.value = user
            true
        } else {
            false
        }
    }

    fun loadUser() {
        viewModelScope.launch {
            getCurrentUserUseCase().collect { result ->
                when (result) {
                    is ResultState.Loading -> {
                        _uiState.update { it.copy(isLoading = true) }
                    }
                    is ResultState.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                userData = result.data
                            )
                        }
                        setUser(result.data)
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

    fun logout() {
        println("🔥 logout() CALLED")

        viewModelScope.launch {
            println("🔥 inside manual scope")

            logoutAdminUseCase().collectLatest { result ->
                when (result) {
                    is ResultState.Success -> {
                        println("🔥 logout success start")
                        _events.tryEmit(HomeUiEvent.ShowSnackBar("Logged out successfully"))
                        userLocalRepository.clearUser()
                        clearUser()
                        delay(1000)
                        _events.tryEmit(HomeUiEvent.NavigateToLogin)
                        println("🔥 logout success end")
                    }

                    is ResultState.Error -> {
                        println("🔥 logout error, ${result.message}")
                        _uiState.update {
                            it.copy(isLoading = false, error = result.message)
                        }
                        _events.tryEmit(HomeUiEvent.ShowSnackBar(result.message ?: "Logout failed"))
                    }

                    else -> {
                        println("🔥 logout else")
                        _uiState.update { it.copy(isLoading = false) }
                    }
                }
            }

        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

}

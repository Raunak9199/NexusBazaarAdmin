package com.nexusbihar.neusbazaaradmin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.AddCategoriesModel
import com.nexusbihar.neusbazaaradmin.domain.usecases.AddCategoryUseCase
import com.nexusbihar.neusbazaaradmin.presentation.screens.category.AddCategoryUiEvent
import com.nexusbihar.neusbazaaradmin.presentation.screens.category.AddCategoryUiState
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

class CategoriesViewModel(
    private val addCategoryUseCase: AddCategoryUseCase,
) : ViewModel(){

    private val _uiState = MutableStateFlow(AddCategoryUiState())
    val uiState: StateFlow<AddCategoryUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<AddCategoryUiEvent>(
        replay = 0,
        extraBufferCapacity = 1
    )
    val events: SharedFlow<AddCategoryUiEvent> = _events.asSharedFlow()

    fun updateName(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun updateCreatedBy(value: String) {
        _uiState.update { it.copy(createdBy = value) }
    }

    fun onImageSelected(uri: String) {
        _uiState.update { it.copy(imageUrl = uri) }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    fun addCategory(){
        val state = _uiState.value

        if(!state.isFormValid){
            _events.tryEmit(AddCategoryUiEvent.ShowSnackBar("Please fill all the fields"))
            return
        }

        viewModelScope.launch {
            val category = AddCategoriesModel(
                name = state.name.trim(),
                categoryImage = state.imageUrl ?: "",
                createdBy = state.createdBy.trim(),
                date = Clock.System.now().toEpochMilliseconds()
            )

            addCategoryUseCase(category).collectLatest { result->
                when(result){
                    is ResultState.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                        _events.tryEmit(
                            AddCategoryUiEvent.ShowSnackBar(
                                result.message ?: "Failed to add category"
                            )
                        )
                    }
                    is ResultState.Loading ->{
                        _uiState.update { it.copy(isLoading = true, error = null) }
                    }
                    is ResultState.Success<*> -> {
                        _uiState.update { it.copy(isLoading = false) }
                        _events.tryEmit(AddCategoryUiEvent.ShowSnackBar("Category added successfully!"))
                        kotlinx.coroutines.delay(500)
                        _events.tryEmit(AddCategoryUiEvent.NavigateBack)
                    }
                }
            }

        }
    }


}
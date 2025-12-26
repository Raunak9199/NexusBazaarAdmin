package com.nexusbihar.neusbazaaradmin.domain.usecases

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.AddCategoriesModel
import com.nexusbihar.neusbazaaradmin.domain.repository.CategoriesRepository
import kotlinx.coroutines.flow.Flow

class AddCategoryUseCase(
    private val repository: CategoriesRepository,
) {
    operator fun invoke(category: AddCategoriesModel): Flow<ResultState<String>> {
        return repository.addCategory(category)
    }
}

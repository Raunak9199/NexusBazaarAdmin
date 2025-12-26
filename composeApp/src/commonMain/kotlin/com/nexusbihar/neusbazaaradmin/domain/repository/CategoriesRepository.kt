package com.nexusbihar.neusbazaaradmin.domain.repository

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.AddCategoriesModel
import kotlinx.coroutines.flow.Flow

interface CategoriesRepository {
    fun addCategory(category: AddCategoriesModel) : Flow<ResultState<String>>
    fun getAllCategories() : Flow<ResultState<List<AddCategoriesModel>>>
    fun updateCategory(categoryId: String, category: AddCategoriesModel): Flow<ResultState<Boolean>>
    fun deleteCategory(categoryId: String): Flow<ResultState<Boolean>>
}
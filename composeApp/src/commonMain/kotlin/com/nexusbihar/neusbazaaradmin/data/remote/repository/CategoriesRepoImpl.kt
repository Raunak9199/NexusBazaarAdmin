package com.nexusbihar.neusbazaaradmin.data.remote.repository

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.AddCategoriesModel
import com.nexusbihar.neusbazaaradmin.domain.repository.CategoriesRepository
import dev.gitlive.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CategoryRepositoryImpl(
    private val firestore: FirebaseFirestore,
) : CategoriesRepository {
    override fun addCategory(category: AddCategoriesModel): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)

        try {
            val documentReference = firestore.collection("categories")
                .add(category)
            emit(ResultState.Success(documentReference.id))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to add category"))
        }
    }

    override fun getAllCategories(): Flow<ResultState<List<AddCategoriesModel>>> = flow {
        emit(ResultState.Loading)

        try {
            val snapshot = firestore.collection("categories")
                .get()

            val categories = snapshot.documents.map { doc ->
                doc.data(AddCategoriesModel.serializer())
            }

            emit(ResultState.Success(categories))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to fetch categories"))
        }
    }

    override fun updateCategory(
        categoryId: String,
        category: AddCategoriesModel,
    ): Flow<ResultState<Boolean>> = flow {
        emit(ResultState.Loading)

        try {
            firestore.collection("categories")
                .document(categoryId)
                .set(category)

            emit(ResultState.Success(true))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to update category"))
        }
    }

    override fun deleteCategory(categoryId: String): Flow<ResultState<Boolean>> = flow {
        emit(ResultState.Loading)

        try {
            firestore.collection("categories")
                .document(categoryId)
                .delete()

            emit(ResultState.Success(true))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to delete category"))
        }
    }
}
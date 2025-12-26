package com.nexusbihar.neusbazaaradmin.data.remote.repository

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.ProductModel
import com.nexusbihar.neusbazaaradmin.domain.repository.ProductRepository
import dev.gitlive.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ProductRepositoryImpl(
    private val firestore: FirebaseFirestore
) : ProductRepository {

    override fun addProduct(product: ProductModel): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)

        try {
            val documentReference = firestore.collection("products")
                .add(product)
            emit(ResultState.Success(documentReference.id))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to add product"))
        }
    }

    override fun getAllProducts(): Flow<ResultState<List<ProductModel>>> = flow {
        emit(ResultState.Loading)

        try {
            val snapshot = firestore.collection("products")
                .get()

            val products = snapshot.documents.map { doc ->
                doc.data(ProductModel.serializer())
            }

            emit(ResultState.Success(products))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to fetch products"))
        }
    }

    override fun updateProduct(
        productId: String,
        product: ProductModel
    ): Flow<ResultState<Boolean>> = flow {
        emit(ResultState.Loading)

        try {
            firestore.collection("products")
                .document(productId)
                .set(product)

            emit(ResultState.Success(true))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to update product"))
        }
    }

    override fun deleteProduct(productId: String): Flow<ResultState<Boolean>> = flow {
        emit(ResultState.Loading)

        try {
            firestore.collection("products")
                .document(productId)
                .delete()

            emit(ResultState.Success(true))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to delete product"))
        }
    }
}
package com.nexusbihar.neusbazaaradmin.domain.repository

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.ProductModel
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun addProduct(product: ProductModel): Flow<ResultState<String>>
    fun getAllProducts(): Flow<ResultState<List<ProductModel>>>
    fun updateProduct(productId: String, product: ProductModel): Flow<ResultState<Boolean>>
    fun deleteProduct(productId: String): Flow<ResultState<Boolean>>
}
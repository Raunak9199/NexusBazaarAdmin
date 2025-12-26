package com.nexusbihar.neusbazaaradmin.domain.usecases

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.ProductModel
import com.nexusbihar.neusbazaaradmin.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

class AddProductUseCase(
    private val repository: ProductRepository
) {
    operator fun invoke(product: ProductModel): Flow<ResultState<String>> {
        return repository.addProduct(product)
    }
}

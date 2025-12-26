package com.nexusbihar.neusbazaaradmin.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class ProductModel(
    val name: String = "",
    val description: String = "",
    val category: String = "",
    val price: String = "",
    val finalPrice: String = "",
    val availableUnits: Int = 0,
    val image: String = "",
    val date: Long = 0L
)

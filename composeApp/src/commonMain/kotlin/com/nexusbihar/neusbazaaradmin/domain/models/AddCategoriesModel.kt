package com.nexusbihar.neusbazaaradmin.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class AddCategoriesModel(
    val name: String = "",
    val categoryImage:String = "",
    val createdBy: String = "",
    val date: Long = 0L
)

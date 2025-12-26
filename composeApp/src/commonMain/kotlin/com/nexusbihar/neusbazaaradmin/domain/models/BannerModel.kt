package com.nexusbihar.neusbazaaradmin.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class BannerModel(
    val name: String = "",
    val image: String = "",
    val date: Long = 0L
)

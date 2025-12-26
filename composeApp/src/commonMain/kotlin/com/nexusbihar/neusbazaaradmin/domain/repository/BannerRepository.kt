package com.nexusbihar.neusbazaaradmin.domain.repository

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.BannerModel
import kotlinx.coroutines.flow.Flow

interface BannerRepository {
    fun addBanner(banner: BannerModel): Flow<ResultState<String>>
    fun getAllBanners(): Flow<ResultState<List<BannerModel>>>
    fun updateBanner(bannerId: String, banner: BannerModel): Flow<ResultState<Boolean>>
    fun deleteBanner(bannerId: String): Flow<ResultState<Boolean>>
}

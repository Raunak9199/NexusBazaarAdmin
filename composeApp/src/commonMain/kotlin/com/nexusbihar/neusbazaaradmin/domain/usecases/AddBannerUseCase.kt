package com.nexusbihar.neusbazaaradmin.domain.usecases

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.BannerModel
import com.nexusbihar.neusbazaaradmin.domain.repository.BannerRepository
import kotlinx.coroutines.flow.Flow

class AddBannerUseCase(
    private val repository: BannerRepository
) {
    operator fun invoke(banner: BannerModel): Flow<ResultState<String>> {
        return repository.addBanner(banner)
    }
}

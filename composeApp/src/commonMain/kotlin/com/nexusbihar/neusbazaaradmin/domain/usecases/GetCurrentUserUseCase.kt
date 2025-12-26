package com.nexusbihar.neusbazaaradmin.domain.usecases

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel
import com.nexusbihar.neusbazaaradmin.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class GetCurrentUserUseCase(
    private val repository: AuthRepository,
) {
    operator fun invoke(): Flow<ResultState<UserModel>> {
        return repository.fetchCurrentUser()
    }
}

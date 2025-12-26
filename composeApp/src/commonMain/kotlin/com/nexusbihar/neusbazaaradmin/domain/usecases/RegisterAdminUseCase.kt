package com.nexusbihar.neusbazaaradmin.domain.usecases

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel
import com.nexusbihar.neusbazaaradmin.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow


class SignupAdminUseCase(
    private val repository: AuthRepository
) {
    operator fun invoke(
        email: String,
        password: String,
        user: UserModel
    ): Flow<ResultState<String>> {
        return repository.registerUser(email, password, user)
    }
}

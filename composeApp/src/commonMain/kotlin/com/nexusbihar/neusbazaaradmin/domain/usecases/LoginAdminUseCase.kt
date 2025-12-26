package com.nexusbihar.neusbazaaradmin.domain.usecases

import com.nexusbihar.neusbazaaradmin.core.ResultState
//import com.nexusbihar.neusbazaaradmin.domain.models.AdminUser
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel
import com.nexusbihar.neusbazaaradmin.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow


class LoginAdminUseCase(
    private val repository: AuthRepository
) {
    operator fun invoke(
        email: String,
        password: String
    ): Flow<ResultState<UserModel>> {
        return repository.login(email, password)
    }
}

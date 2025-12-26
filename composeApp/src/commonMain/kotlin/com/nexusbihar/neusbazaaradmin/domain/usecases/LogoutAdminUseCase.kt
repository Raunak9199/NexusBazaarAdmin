package com.nexusbihar.neusbazaaradmin.domain.usecases

import com.nexusbihar.neusbazaaradmin.core.ResultState
//import com.nexusbihar.neusbazaaradmin.domain.models.AdminUser
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel
import com.nexusbihar.neusbazaaradmin.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow


class LogoutAdminUseCase(
    private val repository: AuthRepository
) {
    operator fun invoke(
    ): Flow<ResultState<Boolean>> {
        return repository.logout()
    }
}

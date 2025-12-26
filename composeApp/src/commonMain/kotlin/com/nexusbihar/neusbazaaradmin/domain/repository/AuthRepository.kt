package com.nexusbihar.neusbazaaradmin.domain.repository

import com.nexusbihar.neusbazaaradmin.core.ResultState
//import com.nexusbihar.neusbazaaradmin.domain.models.AdminUser
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    val currentUser: Flow<UserModel?>
    val isAuthenticated: Boolean
    val currentUserId: String

    fun login(
        email: String,
        password: String
    ): Flow<ResultState<UserModel>>

    fun registerUser(
        email: String,
        password: String,
        user: UserModel
    ): Flow<ResultState<String>>

    fun logout(): Flow<ResultState<Boolean>>

    fun fetchCurrentUser(): Flow<ResultState<UserModel>>
}

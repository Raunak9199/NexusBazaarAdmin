package com.nexusbihar.neusbazaaradmin.data.local.repo

import com.nexusbihar.neusbazaaradmin.data.local.db.Database
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel

class UserLocalRepository(
    private val database: Database
) {

    fun saveUser(user: UserModel) {
        database.userQueries.insertUser(
            id = user.email, // or uid
            firstName = user.firstName,
            lastName = user.lastName,
            email = user.email,
            phoneNumber = user.phoneNumber,
            address = user.address,
            profileImage = user.profileImage,
            role = user.role,
            createdAt = user.createdAt
        )
    }

    fun getUser(): UserModel? {
        return database.userQueries.selectAllUsers().executeAsOneOrNull()?.let {
            UserModel(
                firstName = it.firstName.orEmpty(),
                lastName = it.lastName.orEmpty(),
                email = it.email,
                phoneNumber = it.phoneNumber.orEmpty(),
                address = it.address.orEmpty(),
                profileImage = it.profileImage.orEmpty(),
                role = it.role.orEmpty(),
                createdAt = it.createdAt ?: 0L
            )
        }
    }

    fun clearUser() {
        database.userQueries.deleteAllUsers()
    }
}

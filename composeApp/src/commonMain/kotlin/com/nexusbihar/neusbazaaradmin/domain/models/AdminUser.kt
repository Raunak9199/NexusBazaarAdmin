package com.nexusbihar.neusbazaaradmin.domain.models

import dev.gitlive.firebase.auth.FirebaseUser
import kotlinx.serialization.Serializable
import kotlin.time.Clock


//data class AdminUser(
//    val id: String,
//    val name: String,
//    val email: String,
//    val role: String
//) {
//    companion object {
//        fun toAdminUser(userInfo: FirebaseUser): AdminUser {
//            return AdminUser(
//                id = userInfo.uid,
//                name = userInfo.displayName ?: "",
//                email = userInfo.email ?: "",
//                role = ""
//            )
//        }
//    }
//}

@Serializable
data class UserModel(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val address: String = "",
    val profileImage: String = "",
    val role: String = "admin",
    val createdAt: Long = Clock.System.now().toEpochMilliseconds()
){
    companion object {
        fun toUserModel(firebaseUser: FirebaseUser): UserModel {
            return UserModel(
//                firstName = firebaseUser.displayName?.substringBefore(" ") ?:  "",
//                lastName = firebaseUser.displayName?.substringAfter(" ", "") ?: "",
                email = firebaseUser.email ?: "",
                profileImage = firebaseUser.photoURL ?: "",
                role = "admin",
                phoneNumber = firebaseUser.phoneNumber ?: ""
            )
        }
    }
}
package com.nexusbihar.neusbazaaradmin.data.remote.repository

//import com.nexusbihar.neusbazaaradmin.domain.models.AdminUser
import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.UserModel
import com.nexusbihar.neusbazaaradmin.domain.repository.AuthRepository
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.firestore.DocumentSnapshot
import dev.gitlive.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.suspendCancellableCoroutine

class AuthRepoImpl(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
) : AuthRepository {

    override val currentUser: Flow<UserModel?> =
        auth.authStateChanged.map { userInfo ->
            userInfo?.let {
                UserModel(
                    it.displayName?.replaceBefore(" ", "") ?: "",
                    it.displayName?.replaceAfter(" ", "") ?: "",
                    it.email?:"",
                    it.phoneNumber?:"",
                    "",
                    it.photoURL?:"",
                )
            }
        }

    override val isAuthenticated: Boolean
        get() = auth.currentUser != null

    override val currentUserId: String
        get() = auth.currentUser?.uid.orEmpty()

    override fun login(
        email: String,
        password: String,
    ): Flow<ResultState<UserModel>> = flow {
        emit(ResultState.Loading)

        try {
            val result = auth.signInWithEmailAndPassword(email, password)
            val user = result.user ?: throw Exception("User not found")

            emit(ResultState.Success(UserModel.toUserModel(user)))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Login failed"))
        }
    }

    override fun registerUser(
        email: String,
        password: String,
        user: UserModel,
    ): Flow<ResultState<String>> = flow {

        emit(ResultState.Loading)

        try {
            // Create auth user
            val authResult = auth.createUserWithEmailAndPassword(email, password)
            val uid = authResult.user?.uid
                ?: throw Exception("User creation failed")

            // Save user in Firestore
            firestore.collection("users")
                .document(uid)
                .set(user)

            emit(ResultState.Success(uid))

        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Signup failed"))
        }
    }


    override fun logout(): Flow<ResultState<Boolean>> = flow {
        emit(ResultState.Loading)

        try {
            auth.signOut()
            println("🔥 logout success")

            emit(ResultState.Success(true))
        } catch (e: Exception) {
            println("🔥 logout error, ${e.message}")
            emit(ResultState.Error(e.message ?: "Logout failed"))
        }
    }


    override fun fetchCurrentUser(): Flow<ResultState<UserModel>> = flow {

        emit(ResultState.Loading)

        try {
            val firebaseUser = auth.currentUser
                ?: throw Exception("User not logged in")

            val snapshot = firestore
                .collection("users")
                .document(firebaseUser.uid)
                .get()   // ✅ suspend, KMP-safe

            if (!snapshot.exists) {
                emit(ResultState.Error("User data not found"))
                return@flow
            }

            val user = UserModel(
                email = snapshot.get<String>("email"),
                firstName = snapshot.get<String>("firstName"),
                lastName = snapshot.get<String>("lastName"),
                role = snapshot.get<String>("role"),
                phoneNumber = snapshot.get<String>("phoneNumber"),
                profileImage = snapshot.get<String>("profileImage"),
                address = snapshot.get<String>("address"),
                createdAt = snapshot.get<Long>("createdAt"),
            )

            emit(ResultState.Success(user))

        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to fetch user"))
        }
    }



}

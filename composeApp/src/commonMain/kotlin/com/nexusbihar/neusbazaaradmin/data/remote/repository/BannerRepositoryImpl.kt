package com.nexusbihar.neusbazaaradmin.data.remote.repository

import com.nexusbihar.neusbazaaradmin.core.ResultState
import com.nexusbihar.neusbazaaradmin.domain.models.BannerModel
import com.nexusbihar.neusbazaaradmin.domain.repository.BannerRepository
import dev.gitlive.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class BannerRepositoryImpl(
    private val firestore: FirebaseFirestore
) : BannerRepository {

    override fun addBanner(banner: BannerModel): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)

        try {
            val documentReference = firestore.collection("banners")
                .add(banner)
            emit(ResultState.Success(documentReference.id))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to add banner"))
        }
    }

    override fun getAllBanners(): Flow<ResultState<List<BannerModel>>> = flow {
        emit(ResultState.Loading)

        try {
            val snapshot = firestore.collection("banners")
                .get()

            val banners = snapshot.documents.map { doc ->
                doc.data(BannerModel.serializer())
            }

            emit(ResultState.Success(banners))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to fetch banners"))
        }
    }

    override fun updateBanner(
        bannerId: String,
        banner: BannerModel
    ): Flow<ResultState<Boolean>> = flow {
        emit(ResultState.Loading)

        try {
            firestore.collection("banners")
                .document(bannerId)
                .set(banner)

            emit(ResultState.Success(true))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to update banner"))
        }
    }

    override fun deleteBanner(bannerId: String): Flow<ResultState<Boolean>> = flow {
        emit(ResultState.Loading)

        try {
            firestore.collection("banners")
                .document(bannerId)
                .delete()

            emit(ResultState.Success(true))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Failed to delete banner"))
        }
    }
}

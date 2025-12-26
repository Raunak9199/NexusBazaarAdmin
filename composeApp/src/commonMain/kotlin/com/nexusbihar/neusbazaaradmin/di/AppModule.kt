package com.nexusbihar.neusbazaaradmin.di

import com.nexusbihar.neusbazaaradmin.data.local.db.Database
import com.nexusbihar.neusbazaaradmin.data.local.repo.UserLocalRepository
import com.nexusbihar.neusbazaaradmin.data.remote.repository.AuthRepoImpl
import com.nexusbihar.neusbazaaradmin.data.remote.repository.BannerRepositoryImpl
import com.nexusbihar.neusbazaaradmin.data.remote.repository.CategoryRepositoryImpl
import com.nexusbihar.neusbazaaradmin.data.remote.repository.ProductRepositoryImpl
import com.nexusbihar.neusbazaaradmin.domain.repository.AuthRepository
import com.nexusbihar.neusbazaaradmin.domain.repository.BannerRepository
import com.nexusbihar.neusbazaaradmin.domain.repository.CategoriesRepository
import com.nexusbihar.neusbazaaradmin.domain.repository.ProductRepository
import com.nexusbihar.neusbazaaradmin.domain.usecases.AddBannerUseCase
import com.nexusbihar.neusbazaaradmin.domain.usecases.AddCategoryUseCase
import com.nexusbihar.neusbazaaradmin.domain.usecases.AddProductUseCase
import com.nexusbihar.neusbazaaradmin.domain.usecases.GetCurrentUserUseCase
import com.nexusbihar.neusbazaaradmin.domain.usecases.LoginAdminUseCase
import com.nexusbihar.neusbazaaradmin.domain.usecases.LogoutAdminUseCase
import com.nexusbihar.neusbazaaradmin.domain.usecases.SignupAdminUseCase
import com.nexusbihar.neusbazaaradmin.presentation.viewmodel.AddBannerViewModel
import com.nexusbihar.neusbazaaradmin.presentation.viewmodel.AddProductViewModel
import com.nexusbihar.neusbazaaradmin.presentation.viewmodel.CategoriesViewModel
import com.nexusbihar.neusbazaaradmin.presentation.viewmodel.LoginViewModel
import com.nexusbihar.neusbazaaradmin.presentation.viewmodel.SignupViewModel
import com.nexusbihar.neusbazaaradmin.presentation.viewmodel.UserViewModel
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.firestore
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {

    // 🔥 Firebase (GitLive) — THIS WAS MISSING
    single { Firebase.auth }
    single { Firebase.firestore }

    // Repository
    single<AuthRepository> {
        AuthRepoImpl(
            auth = get(),
            firestore = get()
        )
    }
    singleOf(::Database)
    singleOf(::UserLocalRepository)
    single<ProductRepository> { ProductRepositoryImpl(get()) }
    single<BannerRepository> { BannerRepositoryImpl(get()) }
    single<CategoriesRepository> { CategoryRepositoryImpl(get()) }


    // UseCases
    factoryOf(::LoginAdminUseCase)
    factoryOf(::SignupAdminUseCase)
    factoryOf(::LogoutAdminUseCase)
    factoryOf(::GetCurrentUserUseCase)
    factoryOf(::AddProductUseCase)
    factoryOf(::AddBannerUseCase)
    factoryOf(::AddCategoryUseCase)
    //factory { SignupAdminUseCase(get()) }

    // ViewModels
    viewModelOf(::LoginViewModel)
    viewModelOf(::SignupViewModel)
    single {
        UserViewModel(
            userLocalRepository = get(),
            logoutAdminUseCase = get(),
            getCurrentUserUseCase = get()
        )
    }
    viewModelOf(::AddProductViewModel)
    viewModelOf(::AddBannerViewModel)
    viewModelOf(::CategoriesViewModel)
}

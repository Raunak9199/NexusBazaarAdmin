package com.nexusbihar.neusbazaaradmin.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.nexusbihar.neusbazaaradmin.presentation.screens.auth.LoginScreen
import com.nexusbihar.neusbazaaradmin.presentation.screens.auth.SignupScreen
import com.nexusbihar.neusbazaaradmin.presentation.screens.banner.AddBannerScreen
import com.nexusbihar.neusbazaaradmin.presentation.screens.category.AddCategoryScreen
import com.nexusbihar.neusbazaaradmin.presentation.screens.home.HomeScreen
import com.nexusbihar.neusbazaaradmin.presentation.screens.product.AddProductScreen
import com.nexusbihar.neusbazaaradmin.presentation.viewmodel.UserViewModel
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppNavigation(
    userViewModel: UserViewModel = koinViewModel(),
) {
    val navController = rememberNavController()
    val auth = remember { Firebase.auth }

    var isInitialized by remember { mutableStateOf(false) }
    var startDestination by remember {
        mutableStateOf<SubNavigation>(SubNavigation.LoginSignupScreen)
    }

    LaunchedEffect(Unit) {
        // Restore user from DB
        val hasLocalUser = userViewModel.restoreUserFromDb()
        val hasFirebaseAuth = auth.currentUser != null

        startDestination = if (hasLocalUser && hasFirebaseAuth) {
            SubNavigation.MainHomeScreen
        } else {
            if (hasLocalUser && !hasFirebaseAuth) {
                userViewModel.clearUser()
            }
            SubNavigation.LoginSignupScreen
        }

        isInitialized = true
    }

    // Show loading while determining auth state
    if (!isInitialized) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        navigation<SubNavigation.LoginSignupScreen>(
            startDestination = Screens.Login
        ) {
            composable<Screens.Login> {
                LoginScreen(navController = navController)
            }
            composable<Screens.Signup> {
                SignupScreen(navController = navController)
            }
        }

        navigation<SubNavigation.MainHomeScreen>(
            startDestination = Screens.Home
        ) {
            composable<Screens.Home> {
                HomeScreen(navController = navController)
            }
            composable<Screens.AddProductScreen> {
                AddProductScreen(navController = navController)
            }
            composable<Screens.AddBanner> {
                AddBannerScreen(navController = navController)
            }
            composable<Screens.AddCategory> {
                AddCategoryScreen(navController = navController)
            }

        }
    }
}

//@Composable
//fun AppNavigation(
//    userViewModel: UserViewModel = koinViewModel(),
//) {
//
//    val navController = rememberNavController()
//    val auth = remember { Firebase.auth }
//
//    // starting point based on login status
//    val startDestination = remember {
//        // First check local DB
//        val hasLocalUser = userViewModel.restoreUserFromDb()
//
//        // Then check Firebase auth
//        val hasFirebaseAuth = auth.currentUser != null
//
//        // User is logged in if BOTH conditions are true
//        if (hasLocalUser && hasFirebaseAuth) {
//            SubNavigation.MainHomeScreen
//        } else {
//            // Clear any stale data if mismatch
//            if (hasLocalUser && !hasFirebaseAuth) {
//                userViewModel.clearUser()
//            }
//            SubNavigation.LoginSignupScreen
//        }
//    }
////    val startDestination = if (auth.currentUser == null) {
////        SubNavigation.LoginSignupScreen
////    } else {
////        SubNavigation.MainHomeScreen
////    }
//
//
//    NavHost(
//        navController = navController,
//        startDestination = startDestination
//    ) {
//        // Auth Flow
//        navigation<SubNavigation.LoginSignupScreen>(startDestination = Screens.Login) {
//            composable<Screens.Login> {
//                LoginScreen(navController = navController)
//            }
//            composable<Screens.Signup> {
//                SignupScreen(navController = navController)
//            }
//        }
//
//        // Main App Flow
//        navigation<SubNavigation.MainHomeScreen>(startDestination = Screens.Home) {
//            composable<Screens.Home> {
//                HomeScreen(navController = navController)
//            }
//        }
//    }
//}



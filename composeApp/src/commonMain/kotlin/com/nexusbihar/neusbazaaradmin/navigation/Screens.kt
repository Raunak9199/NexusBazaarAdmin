package com.nexusbihar.neusbazaaradmin.navigation

import kotlinx.serialization.Serializable

sealed interface SubNavigation {
    @Serializable data object LoginSignupScreen : SubNavigation
    @Serializable data object MainHomeScreen : SubNavigation
}
@Serializable
sealed class Screens {
    @Serializable
    data object Home : Screens()

    @Serializable
    data object Login : Screens()

    @Serializable
    data object Signup : Screens()

    @Serializable
    data object AddProductScreen : Screens()

    @Serializable
    data object AddBanner : Screens()

    @Serializable
    data object AddCategory : Screens()

}

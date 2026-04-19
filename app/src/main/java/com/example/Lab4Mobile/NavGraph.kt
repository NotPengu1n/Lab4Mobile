package com.example.Lab4Mobile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.Lab4Mobile.Data
import com.example.Lab4Mobile.ui.screens.CategoriesScreen
import com.example.Lab4Mobile.ui.screens.PlaceCard
import com.example.Lab4Mobile.ui.screens.PlaceListScreen
import com.example.Lab4Mobile.ui.screens.AboutScreen
import com.example.Lab4Mobile.ui.screens.SettingsScreen

sealed class Screen(val route: String) {
    object Categories : Screen("categories")
    object PlaceList : Screen("placeList/{categoryId}") {
        fun passCategoryId(categoryId: Int) = "placeList/$categoryId"
    }
    object PlaceDetail : Screen("placeDetail/{placeId}") {
        fun passPlaceId(placeId: Int) = "placeDetail/$placeId"
    }

    object About : Screen("about")
    object Settings : Screen("settings")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Categories.route,
        modifier = modifier
    ) {
        composable(Screen.Categories.route) {
            CategoriesScreen(navController)
        }

        composable(
            route = Screen.PlaceList.route,
            arguments = listOf(
                navArgument("categoryId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: 0
            PlaceListScreen(navController, categoryId)
        }

        composable(
            route = Screen.PlaceDetail.route,
            arguments = listOf(
                navArgument("placeId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val placeId = backStackEntry.arguments?.getInt("placeId") ?: 0
            Data.getPlaceById(placeId)?.let { place ->
                PlaceCard(place)
            }
        }

        composable(Screen.About.route) {
            AboutScreen()
        }

        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}
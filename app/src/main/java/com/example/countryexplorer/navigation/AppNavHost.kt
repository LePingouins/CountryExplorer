package com.example.countryexplorer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.countryexplorer.ui.screens.CountryListScreen
import com.example.countryexplorer.ui.screens.CountryDetailsScreen
import com.example.countryexplorer.ui.screens.FavoritesScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            CountryListScreen(navController)
        }
        composable("favorites") {
            FavoritesScreen(navController)
        }
        composable("details/{countryName}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("countryName") ?: ""
            CountryDetailsScreen(navController, name)
        }
    }
}
package com.pauversildo.pauversiltv.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pauversildo.pauversiltv.screens.details_screen.DetailsScreen
import com.pauversildo.pauversiltv.screens.home_screen.HomeScreen

@Composable
fun MovieNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = MovieScreens.HomeScreen.name) {
        composable(MovieScreens.HomeScreen.name) {
            HomeScreen(navController)
        }
        composable(MovieScreens.DetailsScreen.name) {
            DetailsScreen(navController)
        }
    }
}
package com.example.chunksidea.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.chunksidea.ui.*

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier
    ) {

        composable(Routes.HOME) {
            HomeScreen(navController)
        }

        composable(Routes.GLASS) {
            GlassScreen(navController)
        }

        composable(Routes.POSTS) {
            LinkedInPostScreen(navController)
        }

        composable(Routes.MAP) {
            MapPreviewScreen(navController)
        }
    }
}

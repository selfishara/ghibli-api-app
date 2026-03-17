package com.example.apilistapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.apilistapp.ui.screen.detail.FilmDetailScreen
import com.example.apilistapp.ui.screen.favorite.FavoritesScreen
import com.example.apilistapp.ui.screen.home.FilmListScreen
import com.example.apilistapp.ui.screen.settings.SettingsScreen
import com.example.apilistapp.ui.screen.splash.SplashScreen
import com.example.apilistapp.ui.viewmodel.SettingsViewModel

/**
 * Composable que envuelve la navegación de la aplicación.
 */
@Composable
fun NavigationWrapper(
    // Controlador de navegación pasado desde MainScreen
    navController: NavHostController,
    settingsVm: SettingsViewModel
) {
    NavHost(
        // Controlador de navegación y inicio en SplashScreen
        navController = navController,
        startDestination = Destinations.Splash
    ) {

        // Pantalla de Splash
        composable(Destinations.Splash) {
            SplashScreen(
                onFinish = {
                    navController.navigate(Destinations.Home) {
                        popUpTo(Destinations.Splash) { inclusive = true }
                    }
                }
            )
        }

        // Pantalla principal con lista de películas
        composable(Destinations.Home) {
            FilmListScreen(
                settingsVm = settingsVm,
                onFilmClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }

        // Pantalla de películas favoritas
        composable(Destinations.Favorites) {
            FavoritesScreen()
        }

        // Pantalla de ajustes
        composable(Destinations.Settings) {
            SettingsScreen(vm = settingsVm)
        }

        // Pantalla de detalle de película con argumento filmId
        composable(
            route = Destinations.Detail,
            arguments = listOf(navArgument("filmId") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("filmId") ?: return@composable
            FilmDetailScreen(
                filmId = id,
                navController = navController
            )
        }
    }
}

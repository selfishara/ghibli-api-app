package com.example.apilistapp.ui.screen.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.apilistapp.ui.navigation.Destinations
import com.example.apilistapp.ui.navigation.NavigationItem
import com.example.apilistapp.ui.navigation.NavigationWrapper
import com.example.apilistapp.ui.viewmodel.SettingsViewModel

/**
 * Pantalla principal de la aplicación con navegación entre Home, Favoritos y Ajustes.
 * Contiene una BottomBar para cambiar entre las secciones principales.
 * Utiliza Navigation Component para gestionar la navegación.
 * @param settingsVm ViewModel de configuración para gestionar preferencias de usuario.
 */
@Composable
fun MainScreen(settingsVm: SettingsViewModel) {
    // control de navegación
    val navController = rememberNavController()

    // elementos de la barra de navegación inferior
    val items = listOf(
        NavigationItem("Home", Icons.Default.Home, Destinations.Home),
        NavigationItem("Favoritos", Icons.Default.Favorite, Destinations.Favorites),
        NavigationItem("Ajustes", Icons.Default.Settings, Destinations.Settings)
    )

    // ruta actual (para saber qué icono está activo)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold( // estructura básica de la pantalla
        bottomBar = {
            // BottomBar solo en pantallas principales
            val showBottomBar = currentRoute in listOf(
                Destinations.Home,
                Destinations.Favorites,
                Destinations.Settings
            )

            if (showBottomBar) {

                NavigationBar {
                    items.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Surface( //fondo de pantalla
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NavigationWrapper( //navegación entre pantallas
                navController = navController,
                settingsVm = settingsVm
            )
        }
    }
}

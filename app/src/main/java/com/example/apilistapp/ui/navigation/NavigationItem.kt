package com.example.apilistapp.ui.navigation

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Data class representing a navigation item in the app.
 * @param label The display label for the navigation item.
 * @param icon The icon associated with the navigation item.
 * @param route The navigation route as a string.
 */
data class NavigationItem(
    val label: String,
    val icon: ImageVector,
    val route: String    // string, no Destinations
)

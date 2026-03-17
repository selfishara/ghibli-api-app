package com.example.apilistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.apilistapp.ui.screen.home.MainScreen
import com.example.apilistapp.ui.theme.ApiListAppTheme
import com.example.apilistapp.ui.viewmodel.SettingsViewModel
/**
 * MainActivity:
 * - Punto de entrada de la app.
 * - Activa el SplashScreen del sistema.
 * - Inicia Compose (setContent).
 * - Aplica el tema (claro/oscuro) según SettingsViewModel.
 * - Muestra MainScreen, que contiene la BottomBar + navegación.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // SplashScreen pantalla que aparece mientras se prepara la app

        installSplashScreen()
        super.onCreate(savedInstanceState)

        // Dibuja detrás de system bars (status/navigation).
        enableEdgeToEdge()

        setContent {
            // ViewModel que gestiona preferencias (dark mode y show mode)
            val settingsVm: SettingsViewModel = viewModel()

            ApiListAppTheme(
                darkTheme = settingsVm.darkMode
            ) {
                MainScreen(settingsVm = settingsVm) // Pantalla principal con BottomBar y navegación
            }
        }
    }
}

/**
 * Preview: solo sirve para ver el tema en el editor.
 * No se navega ni se carga API aquí.
 */
@Preview(showBackground = true)
@Composable
fun MainPreview() {
    ApiListAppTheme {
        // Si quieres, podrías poner un Text("Preview") o una pantalla estática
    }
}

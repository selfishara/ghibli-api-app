package com.example.apilistapp.ui.screen.splash

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    // Callback cuando termina el splash
    onFinish: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(1200) //duración
        onFinish()
    }

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Studio Ghibli", style = MaterialTheme.typography.headlineMedium)
    }
}

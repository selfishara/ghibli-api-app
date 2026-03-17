package com.example.apilistapp.ui.screen.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.apilistapp.ui.viewmodel.FilmDetailViewModel

/**
 * Pantalla de detalle de una película.
 * Muestra información detallada y permite marcar/desmarcar como favorita.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmDetailScreen(
    filmId: String,
    navController: NavController,
    vm: FilmDetailViewModel = viewModel()
){
    LaunchedEffect(filmId) {
        vm.loadFilm(filmId)
    }

    val film = vm.film
    val isFav = vm.isFavorite

    Scaffold (
        topBar ={
            TopAppBar(
                title = {
                    Text(film?.title ?: "Detalle")
                },
                //flechita para volver a la lista
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {   // volver atrás
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                // botón de favorito
                actions ={
                    IconButton(onClick = {vm.toggleFavorite()}) {
                        Icon(
                            imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ){ padding ->
        Box (
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ){
            // Estados: cargando, error, datos
            when{
                vm.isLoading -> CircularProgressIndicator(Modifier.padding(16.dp))
                vm.errorMessage.isNotEmpty() -> Text(vm.errorMessage, Modifier.padding(16.dp))
                film != null ->{
                    Column(Modifier.padding(16.dp)){
                        AsyncImage(
                            model = film.movie_banner,
                            contentDescription = film.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(film.title, style = MaterialTheme.typography.headlineSmall)
                        Text("Director: ${film.director}")
                        Text("Año: ${film.release_date}")
                        Spacer(Modifier.height(12.dp))
                        Text(film.description)
                    }
                }
            }
        }
    }
}
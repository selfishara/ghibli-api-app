package com.example.apilistapp.ui.screen.favorite

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.apilistapp.data.local.entity.FavoriteFilmEntity
import com.example.apilistapp.ui.viewmodel.FavoriteViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    vm: FavoriteViewModel = viewModel()
) {
    // Cargar favoritos al iniciar la pantalla (se ejecuta 1 vez al entrar)
    LaunchedEffect(Unit) {
        vm.loadFavorites()
    }

    // Lista actual de favoritos (viene del ViewModel / Room)
    val list = vm.favorites

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Favoritos") },

                // Acción: borrar TODOS los favoritos (Room: DELETE FROM...)
                // Más adelante lo haremos con confirmación en Settings.
                actions = {
                    IconButton(onClick = { vm.deleteAll() }) {
                        Icon(Icons.Default.Delete, contentDescription = "Eliminar todos")
                    }
                }
            )
        }
    ) { padding ->

        // Contenido principal de la pantalla (debajo de la TopAppBar)
        if (list.isEmpty()) {
            // Estado vacío: aún no hay pelis guardadas como favoritas
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                Text("No hay favoritos todavía", Modifier.padding(16.dp))
            }
        } else {
            // Estado con datos: pintamos la lista de favoritos
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                // ✅ OPCIÓN B: usamos el composable FavoriteItem para cada elemento
                items(list) { fav ->
                    FavoriteItem(
                        film = fav,
                        // Eliminar 1 favorito: llama al ViewModel → Repository → DAO → Room
                        onDelete = { vm.removeFavorite(fav) }
                    )
                }
            }
        }
    }
}

@Composable
private fun FavoriteItem(
    film: FavoriteFilmEntity,
    onDelete: () -> Unit
) {
    // Item visual de 1 favorito (1 fila)
    ListItem(
        leadingContent = {
            // Imagen de la peli (URL guardada en Room)
            AsyncImage(
                model = film.image,
                contentDescription = film.title,
                modifier = Modifier.size(56.dp)
            )
        },
        headlineContent = {
            // Título
            Text(film.title)
        },
        supportingContent = {
            // Info corta (en la lista no ponemos el “parrafón”)
            Text("Director: ${film.director} (${film.year})")
        },
        trailingContent = {
            // Botón para eliminar SOLO este favorito
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar")
            }
        }
    )

    // Separador entre items (HorizontalDivider es el reemplazo moderno de Divider que está deprecated)
    HorizontalDivider()
}

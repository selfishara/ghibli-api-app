package com.example.apilistapp.ui.screen.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.apilistapp.data.model.Film
import com.example.apilistapp.ui.viewmodel.FilmViewModel
import com.example.apilistapp.ui.viewmodel.SettingsViewModel
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmListScreen(
    settingsVm: SettingsViewModel,
    viewModel: FilmViewModel = viewModel(),
    onFilmClick: (String) -> Unit
) { // observamos el estado del ViewModel
    val films = viewModel.filmList
    val loading = viewModel.isLoading
    val error = viewModel.errorMessage

    var query by remember { mutableStateOf("") }

    //FILTRADO segun lo que se escriba
    val filteredFilms = remember(films, query) {
        if (query.isBlank()) films
        else films.filter { it.title.contains(query, ignoreCase = true) }
    }

    Scaffold(
        topBar = {  Column {
            TopAppBar(title = { Text("Studio Ghibli") })

            OutlinedTextField(
                value = query,
                onValueChange = { query = it }, // filtra
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                placeholder = { Text("Buscar por título…") },
                singleLine = true
            )
        }
}
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when {
                loading -> CircularProgressIndicator(Modifier.padding(16.dp))
                error.isNotEmpty() -> Text(error, Modifier.padding(16.dp))
                else -> {

                    if (settingsVm.showMode == "grid") {
                        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                            items(filteredFilms) { film ->
                                FilmGridItem(film) { onFilmClick(film.id) }
                            }
                        }
                    } else {
                        LazyColumn {
                            items(filteredFilms) { film ->
                                FilmItem(film) { onFilmClick(film.id) }
                            }
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FilmItem(
    film: Film,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        onClick = onClick,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(Modifier.padding(12.dp)) {
            AsyncImage(
                model = film.image,
                contentDescription = film.title,
                modifier = Modifier.size(72.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(film.title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                Text("Director: ${film.director}", style = MaterialTheme.typography.bodySmall)
                Text("Año: ${film.release_date}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}



            @OptIn(ExperimentalMaterial3Api::class)
            @Composable
            fun FilmGridItem(
                film: Film,
                onClick: () -> Unit
            ) {
                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth(),
                    onClick = onClick
                ) {
                    Column(Modifier.padding(8.dp)) {
                        AsyncImage(
                            model = film.image,
                            contentDescription = film.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            film.title,
                            style = MaterialTheme.typography.titleSmall,
                            maxLines = 1
                        )
                        Text(
                            film.director,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1
                        )
                    }
                }
            }




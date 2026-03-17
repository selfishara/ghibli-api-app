package com.example.apilistapp.ui.viewmodel

/**
 * ViewModel para manejar la lógica de detalles de películas,
 * incluyendo la carga de detalles y la gestión de favoritos.
 */

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apilistapp.data.local.entity.FavoriteFilmEntity
import com.example.apilistapp.data.model.Film
import com.example.apilistapp.data.remote.FilmRepository
import com.example.apilistapp.data.repository.FavoriteRepository
import kotlinx.coroutines.launch

class FilmDetailViewModel : ViewModel(){
    private val apiRepo = FilmRepository()
    private val favRepo = FavoriteRepository()

    var film by mutableStateOf<Film?>(null)
    private set

    var isFavorite by mutableStateOf(false)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set


    fun loadFilm(id: String){
        // carga los detalles de la película y verifica si es favorita.
        viewModelScope.launch {
            isLoading = true
            try {
                // Verificar si es favorita
                val fav = favRepo.isFavorite(id)
                isFavorite = fav != null

                val res = apiRepo.getFilmById(id)
                if (res.isSuccessful){
                    film = res.body()
            }else{
                // Error en la respuesta
            errorMessage = "Error ${res.code()}"
            }
            }catch (e: Exception){
                errorMessage = e.message ?: "Error desconocido"
            } finally {
                isLoading = false
            }
        }
    }

    fun toggleFavorite(){
        // Añade o elimina la película de favoritos según su estado actual.
        val current = film ?: return
        viewModelScope.launch {
            val entity = FavoriteFilmEntity(
                id = current.id,
                title = current.title,
                image = current.image,
                director = current.director,
                year = current.release_date
            )
            if (isFavorite){
                favRepo.deleteFavorite(entity)
                isFavorite=false
            }else{
                favRepo.addFavorite(entity)
                isFavorite= true
            }
        }
    }
}
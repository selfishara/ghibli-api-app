package com.example.apilistapp.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apilistapp.data.model.Film
import com.example.apilistapp.data.remote.FilmRepository
import kotlinx.coroutines.launch

class FilmViewModel : ViewModel() {

    private val repository = FilmRepository()

    var filmList by mutableStateOf<List<Film>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set

    init { fetchFilms() } // llama a fetchFilms al inicializar el ViewModel

    private fun fetchFilms() { //actualiza las variables de estado (filmList, IsLoading y errorMessage)
        viewModelScope.launch {
            isLoading = true
            try {
                val response = repository.getFilms()  //pide los datos al repositorio
                if (response.isSuccessful) {
                    filmList = response.body().orEmpty()
                } else {
                    errorMessage = "Error ${response.code()}"
                }
            } catch (e: Exception) {
                errorMessage = e.message ?: "Error desconocido"
            } finally {
                isLoading = false //actaluiza el estado porque ya tiene los datos o ha habido un error
            }
        }
    }
}

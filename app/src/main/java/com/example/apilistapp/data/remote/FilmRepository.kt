package com.example.apilistapp.data.remote

import com.example.apilistapp.data.model.Film
import retrofit2.Response

/**
 * Clase repositorio que maneja la obtención de datos desde la API REST
 */
class FilmRepository {
    suspend fun getFilms(): Response<List<Film>> {
        return RetrofitInstance.api.getFilms() // Llamada al endpoint /films y lo convierte en lista de Film
    }
    suspend fun getFilmById(id: String): Response<Film> =
        RetrofitInstance.api.getFilmId(id)
}
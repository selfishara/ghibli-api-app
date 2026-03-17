package com.example.apilistapp.data.remote

import com.example.apilistapp.data.model.Film
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Interfaz que define los endpoints de la API REST
 */
interface ApiService{

    // Endpoint: /films
    @GET("films") //va al endpoint /films
    suspend fun getFilms(): Response<List<Film>>

    @GET("films/{id}")
    suspend fun getFilmId(@Path("id") id: String): Response<Film>
}
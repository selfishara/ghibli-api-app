package com.example.apilistapp.data.model

/**
 * Data class que representa UNA pelicula devuelta por /films
 */
data class Film(
    val id: String,
    val title: String,
    val original_title: String,
    val description: String,
    val director: String,
    val producer: String,
    val release_date: String,
    val running_time: String,
    val rt_score: String,
    val image: String,
    val movie_banner: String

)
package com.example.apilistapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad de Room que representa una película favorita en la base de datos local.
 */
@Entity(tableName = "favorite_films")
data class FavoriteFilmEntity (
@PrimaryKey
val id: String,
val title: String,
val image: String,
val director: String,
val year : String
)

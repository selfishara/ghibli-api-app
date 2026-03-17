package com.example.apilistapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.apilistapp.data.local.entity.FavoriteFilmEntity

@Dao
interface FavoriteFilmDao {
    @Query("SELECT * FROM favorite_films")
    suspend fun getFavorites(): List<FavoriteFilmEntity>

    @Query("SELECT * FROM favorite_films WHERE id = :filmId")
    suspend fun getById(filmId: String): FavoriteFilmEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(film: FavoriteFilmEntity)

    @Delete
    suspend fun deleteFavorite(film: FavoriteFilmEntity)

    @Query("DELETE FROM favorite_films")
    suspend fun deleteAll()

}
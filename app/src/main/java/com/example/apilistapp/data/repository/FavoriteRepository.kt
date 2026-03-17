package com.example.apilistapp.data.repository

import com.example.apilistapp.AppApplication
import com.example.apilistapp.data.local.entity.FavoriteFilmEntity

/**
 * Repositorio para manejar las operaciones relacionadas con las películas favoritas.
 */
class FavoriteRepository {
    private val dao = AppApplication.db.favoriteFilmDao()

    suspend fun addFavorite(film: FavoriteFilmEntity) = dao.addFavorite(film)
    suspend fun deleteFavorite(film: FavoriteFilmEntity) = dao.deleteFavorite(film)
    suspend fun getFavorites(): List<FavoriteFilmEntity> = dao.getFavorites()
    suspend fun isFavorite(id: String): FavoriteFilmEntity? = dao.getById(id)
    suspend fun deleteAll() = dao.deleteAll()
}
package com.example.apilistapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.apilistapp.data.local.dao.FavoriteFilmDao
import com.example.apilistapp.data.local.entity.FavoriteFilmEntity

@Database(entities = [FavoriteFilmEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteFilmDao(): FavoriteFilmDao
}
package com.example.apilistapp.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apilistapp.data.local.entity.FavoriteFilmEntity
import com.example.apilistapp.data.repository.FavoriteRepository
import kotlinx.coroutines.launch

class FavoriteViewModel : ViewModel(){
private val repo = FavoriteRepository()

    // Lista de favoritos
    var favorites by mutableStateOf<List<FavoriteFilmEntity>>(emptyList())
        private set

    fun loadFavorites(){
        viewModelScope.launch{
            favorites = repo.getFavorites()
        }
    }

    fun deleteAll(){
        viewModelScope.launch {
            repo.deleteAll()
            loadFavorites()
        }
    }

    //borra un favorito
    fun removeFavorite(film: FavoriteFilmEntity) {
        viewModelScope.launch {
            repo.deleteFavorite(film)
            loadFavorites()
        }
    }

}
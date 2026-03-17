package com.example.apilistapp.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.apilistapp.data.local.preferences.AppPreferences

open class SettingsViewModel(app: Application) : AndroidViewModel(app) {

    var darkMode by mutableStateOf(AppPreferences.getDarkMode(app))
        private set

    var showMode by mutableStateOf(AppPreferences.getShowMode(app))
        private set

    fun updateDarkMode(value: Boolean) {
        darkMode = value
        AppPreferences.setDarkMode(getApplication(), value)
    }

    fun updateShowMode(value: String) {
        showMode = value
        AppPreferences.setShowMode(getApplication(), value)
    }
}

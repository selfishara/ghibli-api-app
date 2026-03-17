package com.example.apilistapp.data.local.preferences


import android.app.Application
import android.content.Context

object AppPreferences {
    private const val PREFS_NAME = "api_list_prefs"
    private const val KEY_DARK_MODE = "dark_mode"
    private const val KEY_SHOW_MODE = "show_mode" // "list" o "grid"

    private fun prefs(app: Application) =
        app.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getDarkMode(app: Application): Boolean =
        prefs(app).getBoolean(KEY_DARK_MODE, false)

    fun setDarkMode(app: Application, value: Boolean) {
        prefs(app).edit().putBoolean(KEY_DARK_MODE, value).apply()
    }

fun getShowMode(app: Application): String =
    prefs(app).getString(KEY_SHOW_MODE, "list") ?: "list"

fun setShowMode(app: Application, value: String) {
    prefs(app).edit().putString(KEY_SHOW_MODE, value).apply()
}

}
package com.example.apilistapp

import android.app.Application
import androidx.room.Room
import com.example.apilistapp.data.local.database.AppDatabase

class AppApplication : Application(){
    companion object {
        lateinit var db: AppDatabase
    }

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "api_list_db"
        ).build()
    }

}
package com.example.apilistapp.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    //URL de la API
    private const val BASE_URL = "https://ghibliapi.vercel.app/"

    private val client = OkHttpClient.Builder()
        // Ver peticiones/respuestas en Logcat (útil para depurar)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)                       // raíz de la API
            .client(client)
            .addConverterFactory(GsonConverterFactory.create()) // JSON → Kotlin
            .build()
            .create(ApiService::class.java)
    }
}

package com.example.test.ui.notifications
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object GetRetrofitObject {
    val baseUrl = "https://lichess.org/api/"

    fun getInstance(): Retrofit {
        return Retrofit.Builder().baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}
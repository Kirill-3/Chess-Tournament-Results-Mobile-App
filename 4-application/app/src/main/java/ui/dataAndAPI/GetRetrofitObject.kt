package com.example.test.ui.notifications

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton object for creating and providing a Retrofit instance.
 *
 * This object is used to configure and obtain a Retrofit instance
 * for making API requests to the Lichess API.
 **/
object GetRetrofitObject {
    val baseUrl = "https://lichess.org/api/"

    fun getInstance(): Retrofit {
        return Retrofit.Builder().baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}
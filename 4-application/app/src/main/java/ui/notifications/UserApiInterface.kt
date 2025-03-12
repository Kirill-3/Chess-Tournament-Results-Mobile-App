package com.example.test.ui.notifications

import com.example.test.ui.notifications.BroadcastTop
import retrofit2.Response
import retrofit2.http.GET

interface UserApiInterface {
    @GET("broadcast/top")
    suspend fun getUserData() : Response<BroadcastTop>
}
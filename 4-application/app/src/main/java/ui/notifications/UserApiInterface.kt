package com.example.test.ui.notifications

import com.example.test.ui.notifications.BroadcastTop
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface UserApiInterface {
    @GET("broadcast/top")
    suspend fun getUserData() : Response<BroadcastTop>

    @GET("broadcast/{tournamentId}")
    suspend fun getTournamentData(@Path("tournamentId") tournamentId: String) :
            Response<TournamentDataResponse>

    @GET("/api/broadcast/{tournamentSlug}/{roundSlug}/{roundId}")
    suspend fun getRoundGames(
        @Path("tournamentSlug") tournamentSlug: String,
        @Path("roundSlug") roundSlug: String,
        @Path("roundId") roundId: String
    ): Response<RoundGamesResponse>
}
package com.example.test.ui.notifications

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Retrofit interface defining API endpoints for fetching tournament and game data from Lichess.
 **/
interface UserApiInterface {
    @GET("broadcast/top")
    suspend fun getTournaments() : Response<BroadcastTop>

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
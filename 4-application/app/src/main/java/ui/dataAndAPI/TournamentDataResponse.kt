package com.example.test.ui.notifications

data class TournamentDataResponse(
    val tour: TourDetails?,
    val rounds: List<RoundInfo>
)

data class TourDetails(
    val id: String,
    val name: String,
    val slug: String,
    val info: TourInfo?,
    val createdAt: Long,
    val url: String,
    val tier: Int,
    val dates: List<Long>,
    val image: String
)

data class TourInfo(
    val website: String?,
    val players: String?,
    val location: String?,
    val tc: String?,
    val fideTc: String?,
    val timeZone: String?,
    val standings: String?,
    val format: String?
)
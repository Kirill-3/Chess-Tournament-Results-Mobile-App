package com.example.test.ui.notifications

data class BroadcastTop(
    val active: List<ActiveItem>?,
    val upcoming: List<UpcomingItem>?,
    val past: Past?
)

data class ActiveItem(
    val tour: TourActive
)

data class UpcomingItem(
    val tour: TourActive
)

data class TourActive(
    val id: String,
    val name: String,
    val slug: String,
    val info: InfoActive,
    val createdAt: Long,
    val url: String,
    val tier: Int,
    val dates: List<Long>,
    val image: String,
    val round: RoundActive
)

data class InfoActive(
    val website: String,
    val players: String,
    val location: String,
    val tc: String,
    val fideTc: String,
    val timeZone: String,
    val standings: String,
    val format: String
)

data class RoundActive(
    val id: String,
    val name: String,
    val slug: String,
    val createdAt: Long,
    val startsAt: Long
)

data class TournamentInfo(
    val id: String,
    val name: String,
    val dates: List<Long>,
    val location: String
)

// past object of the response

data class Past(
    val currentPage: Int,
    val maxPerPage: Int,
    val currentPageResults: List<CurrentPageResult>,
    val previousPage: Int?,
    val nextPage: Int?
)

data class CurrentPageResult(
    val tour: TourPast,
    val round: RoundPast,
    val group: String
)

data class TourPast(
    val id: String,
    val name: String,
    val slug: String,
    val info: InfoPast,
    val createdAt: Long,
    val url: String,
    val tier: Int,
    val dates: List<Long>,
    val image: String,
    val teamTable: Boolean? // Optional field
)

data class InfoPast(
    val website: String,
    val location: String,
    val tc: String,
    val fideTc: String,
    val timeZone: String,
    val standings: String,
    val format: String
)

data class RoundPast(
    val id: String,
    val name: String,
    val slug: String,
    val createdAt: Long,
    val finishedAt: Long?,
    val finished: Boolean,
    val startsAt: Long,
    val url: String
)

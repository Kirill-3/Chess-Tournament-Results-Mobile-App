package com.example.test.ui.notifications

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class RoundGamesResponse(
    val round: Round,
    val tour: Tour,
    val study: Study,
    val games: List<Game>
)

data class Round(
    val id: String,
    val name: String,
    val slug: String,
    val createdAt: Long,
    val finishedAt: Long,
    val finished: Boolean,
    val startsAt: Long,
    val url: String,
    val delay: Int
)

data class Tour(
    val id: String,
    val name: String,
    val slug: String,
    val info: Info,
    val createdAt: Long,
    val url: String,
    val tier: Int,
    val dates: List<Long>,
    val image: String
)

data class Info(
    val website: String,
    val players: String,
    val location: String,
    val tc: String,
    val fideTc: String,
    val timeZone: String,
    val standings: String,
    val format: String
)

data class Study(
    val writeable: Boolean
)

data class Game(
    val id: String,
    val name: String,
    val fen: String,
    val players: List<Player>,
    val lastMove: String,
    val status: String
)

@Parcelize
data class Player(
    val name: String,
    val title: String?,
    val rating: Int,
    val fideId: Int,
    val fed: String,
    val clock: Int
) : Parcelable
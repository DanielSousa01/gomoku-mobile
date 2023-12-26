package isel.leic.pdm.gomoku.domain.user

import isel.leic.pdm.gomoku.domain.game.GameHistory

data class UserDetailsModel(
    val userId: Int,
    val username: String,
    val wins: Int,
    val losses: Int,
    val draws: Int,
    val total: Int,
    val score: Int,
    val history: GameHistory
)

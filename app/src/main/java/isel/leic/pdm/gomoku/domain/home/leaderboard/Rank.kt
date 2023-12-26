package isel.leic.pdm.gomoku.domain.home.leaderboard

data class Rank(
    val userId: Int,
    val username: String,
    val wins: Int,
    val losses: Int,
    val draws: Int,
    val total: Int,
    val score: Int
)
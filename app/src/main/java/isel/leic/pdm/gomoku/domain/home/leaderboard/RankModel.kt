package isel.leic.pdm.gomoku.domain.home.leaderboard

data class RankModel(
    val userId: Int,
    val userName: String,
    val wins: Int,
    val losses: Int,
    val draws: Int,
    val total: Int,
    val score: Int
)

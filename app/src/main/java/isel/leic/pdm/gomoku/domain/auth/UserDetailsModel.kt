package isel.leic.pdm.gomoku.domain.auth

data class UserDetailsModel(
    val id: Int,
    val username: String,
    val wins: Int,
    val losses: Int,
    val draws: Int,
    val total: Int,
    val score: Int,
    val history: GameHistoryModel
)

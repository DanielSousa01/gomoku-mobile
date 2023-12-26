package isel.leic.pdm.gomoku.domain.game

data class GameResult(
    val idA: Int,
    val nameA: String,
    val idB: Int,
    val nameB: String,
    val winner: String
)

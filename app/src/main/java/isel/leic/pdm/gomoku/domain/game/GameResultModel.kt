package isel.leic.pdm.gomoku.domain.game

data class GameResultModel(
    val idA: Int,
    val nameA: String,
    val idB: Int,
    val nameB: String,
    val winner: String
)

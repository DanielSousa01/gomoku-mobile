package isel.leic.pdm.gomoku.domain.game

data class GameDetails(
    val id: String,
    val rules: GameRules?,
    val status: String?,
    val black: Int?,
    val white: Int?,
    val currPlayer: Player?,
    val moves: List<MoveDetails>?
)

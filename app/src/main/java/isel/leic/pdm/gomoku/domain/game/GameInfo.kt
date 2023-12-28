package isel.leic.pdm.gomoku.domain.game

data class GameInfo(
    val id: String,
    val rules: GameRules? = null,
    val status: String? = null,
    val black: Int? = null,
    val white: Int? = null,
    val currPlayer: String? = null,
    val moves: List<MoveDetails>? = null,
)

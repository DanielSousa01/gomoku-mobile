package isel.leic.pdm.gomoku.domain.game.setup

import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.domain.game.play.GameRules

data class LobbyDetails(
    val id: String,
    val rules: GameRules? = null,
    val status: String? = null,
    val black: Int? = null,
    val white: Int? = null,
    val currPlayer: String? = null,
    val moves: List<MoveDetails>? = null,
)

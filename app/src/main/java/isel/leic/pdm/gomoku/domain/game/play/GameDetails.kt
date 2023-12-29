package isel.leic.pdm.gomoku.domain.game.play

import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.domain.game.Player
import java.util.UUID

data class GameDetails(
    val id: UUID,
    val rules: GameRules,
    val status: String,
    val black: Int,
    val white: Int,
    val currPlayer: Player,
    val moves: List<MoveDetails>
)

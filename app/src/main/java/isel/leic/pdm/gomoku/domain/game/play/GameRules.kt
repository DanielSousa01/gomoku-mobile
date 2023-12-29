package isel.leic.pdm.gomoku.domain.game.play

data class GameRules(
    val opening: String,
    val variant: String,
    val boardSize: Int,
    val timeLimit: Int
)

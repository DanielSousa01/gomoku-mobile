package isel.leic.pdm.gomoku.domain.game

data class JoinGame(
    val variant: String?,
    val opening: String?,
    val boardSize: Int?,
    val timeLimit: Int?
)
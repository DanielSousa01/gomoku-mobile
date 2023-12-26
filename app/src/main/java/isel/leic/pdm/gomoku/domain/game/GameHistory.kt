package isel.leic.pdm.gomoku.domain.game

data class GameHistory(
    val history: List<GameResult>,
    val totalResults: Int
)

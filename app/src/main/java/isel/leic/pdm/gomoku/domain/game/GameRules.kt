package isel.leic.pdm.gomoku.domain.game

data class GameRules(
    val variants: List<String>,
    val openings: List<String>,
    val timeLimits: List<Int>,
    val boardSizes: List<Int>
)

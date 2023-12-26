package isel.leic.pdm.gomoku.domain.game

data class GameRules(
    val variants: List<GameVariant>,
    val openings: List<GameOpening>,
    val timeLimits: List<Int>,
    val boardSizes: List<Int>
)

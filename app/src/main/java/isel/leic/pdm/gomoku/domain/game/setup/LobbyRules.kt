package isel.leic.pdm.gomoku.domain.game.setup

data class LobbyRules(
    val variants: List<String>,
    val openings: List<String>,
    val timeLimits: List<Int>,
    val boardSizes: List<Int>
)

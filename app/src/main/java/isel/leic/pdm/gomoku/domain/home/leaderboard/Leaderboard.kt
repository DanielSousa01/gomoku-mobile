package isel.leic.pdm.gomoku.domain.home.leaderboard

data class Leaderboard(
    val totalResults: Int,
    val ranks: List<Rank>
)

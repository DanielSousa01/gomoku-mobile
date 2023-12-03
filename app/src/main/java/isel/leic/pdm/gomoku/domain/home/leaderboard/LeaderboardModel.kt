package isel.leic.pdm.gomoku.domain.home.leaderboard

data class LeaderboardModel(
    val totalResults: Int,
    val ranks: List<RankModel>
)

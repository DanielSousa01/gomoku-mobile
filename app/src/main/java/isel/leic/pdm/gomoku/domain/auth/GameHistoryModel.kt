package isel.leic.pdm.gomoku.domain.auth

import isel.leic.pdm.gomoku.domain.game.GameResultModel

data class GameHistoryModel(
    val history: List<GameResultModel>,
    val totalResults: Int
)

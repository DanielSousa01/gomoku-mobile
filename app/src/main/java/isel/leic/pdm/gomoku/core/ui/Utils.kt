package isel.leic.pdm.gomoku.core.ui

import isel.leic.pdm.gomoku.core.ui.theme.rankColors

object Utils {

    object UIConfig {
        var board_size = 15
    }

    fun getRankColor(rank: Int) = rankColors.getOrNull(rank - 1) ?: rankColors.last()
}



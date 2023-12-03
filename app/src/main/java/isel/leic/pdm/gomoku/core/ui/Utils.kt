package isel.leic.pdm.gomoku.core.ui

import android.os.Build
import android.view.WindowManager
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.Color
import isel.leic.pdm.gomoku.core.ui.theme.rankColors

object Utils {

    object UIConfig {
        var board_size = 15
    }

    fun getRankColor(rank: Int) = rankColors.getOrNull(rank - 1) ?: rankColors.last()
}



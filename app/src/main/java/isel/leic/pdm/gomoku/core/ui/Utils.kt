package isel.leic.pdm.gomoku.core.ui

import android.os.Build
import android.view.WindowManager
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.Color

object Utils {
    @RequiresApi(Build.VERSION_CODES.R)
    fun getMetrics(windowManager: WindowManager): ScreenRes {
        val bounds = windowManager.currentWindowMetrics.bounds
        return  ScreenRes(bounds.width(), bounds.height())
    }

    object UIConfig {
        var board_size = 15
    }

    data class ScreenRes(val width: Int, val height: Int)

    private val rankColors = listOf(
        Color(0xFFF49C2D),
        Color(0xFFBEBDBC),
        Color(0xFFB04E16),
        Color(0xFF571010)
    )
    fun getRankColor(rank: Int) = rankColors.getOrNull(rank - 1) ?: rankColors.last()
}



package isel.leic.pdm.gomoku.ui

import android.os.Build
import android.view.WindowManager
import androidx.annotation.RequiresApi

object UIUtils {
    @RequiresApi(Build.VERSION_CODES.R)
    fun getMetrics(windowManager: WindowManager): ScreenRes {
        val bounds = windowManager.currentWindowMetrics.bounds
        return  ScreenRes(bounds.width(), bounds.height())
    }
}

object UIConfig {
    var board_size = 15
}

data class ScreenRes(val width: Int, val height: Int)

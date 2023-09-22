package isel.leic.pdm.gomoku.ui.utils

import android.os.Build
import android.view.WindowManager
import androidx.annotation.RequiresApi

object UiUtils {
    @RequiresApi(Build.VERSION_CODES.R)
    fun getMetrics(windowManager: WindowManager): ScreenRes {
        val bounds = windowManager.currentWindowMetrics.bounds
        return  ScreenRes(bounds.width(), bounds.height())
    }
}
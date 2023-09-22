package isel.leic.pdm.gomoku.utils

import android.os.Build
import android.util.DisplayMetrics
import android.util.Log
import android.view.WindowManager
import androidx.annotation.RequiresApi
import isel.leic.pdm.gomoku.ui.ScreenRes

object UiUtils {
    @RequiresApi(Build.VERSION_CODES.R)
    fun getMetrics(windowManager: WindowManager): ScreenRes {
        val metrics = DisplayMetrics()
        val bounds = windowManager.currentWindowMetrics.bounds
        return  ScreenRes(bounds.width(), bounds.height())
    }
}
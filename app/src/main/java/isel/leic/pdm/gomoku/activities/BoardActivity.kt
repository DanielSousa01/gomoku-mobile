package isel.leic.pdm.gomoku.activities

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.DisplayMetrics
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import isel.leic.pdm.gomoku.ui.ScreenRes
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.ui.views.boardView

class BoardActivity : ComponentActivity() {

    companion object {
        fun navigate(context: Context) {
            with(context) {
                val intent = Intent(this, BoardActivity::class.java)
                startActivity(intent)
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GomokuTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    boardView(metrics = getMetrics())
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.R)
    fun getMetrics(): ScreenRes {
        val metrics = DisplayMetrics()
        val bounds = windowManager.currentWindowMetrics.bounds
        return  ScreenRes(bounds.width(), bounds.height())
    }
}

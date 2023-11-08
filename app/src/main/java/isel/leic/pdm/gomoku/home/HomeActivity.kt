package isel.leic.pdm.gomoku.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.game.play.BoardActivity
import isel.leic.pdm.gomoku.home.options.OptionsActivity

class HomeActivity : ComponentActivity() {

    companion object {
        fun navigate(context: Context) {
            with(context) {
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(android.view.Window.FEATURE_NO_TITLE)

        setContent {
            GomokuTheme {
                MainView(::navigateToBoard, ::navigateToOptions)
            }
        }
    }

//    Temporary name
    private fun navigateToBoard() {
        //BoardActivity.navigate(this)
    }

    private fun navigateToOptions() {
        OptionsActivity.navigate(this)
    }
}





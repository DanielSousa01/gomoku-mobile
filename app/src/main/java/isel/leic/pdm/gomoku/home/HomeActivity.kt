package isel.leic.pdm.gomoku.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import isel.leic.pdm.gomoku.session.game.BoardActivity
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
        setContent {
            MainView(::navigateToBoard, ::navigateToOptions)
        }
    }

//    Temporary name
    private fun navigateToBoard() {
        BoardActivity.navigate(this)
    }

    private fun navigateToOptions() {
        OptionsActivity.navigate(this)
    }
}





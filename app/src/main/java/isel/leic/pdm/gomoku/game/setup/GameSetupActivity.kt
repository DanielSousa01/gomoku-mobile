package isel.leic.pdm.gomoku.game.setup

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import isel.leic.pdm.gomoku.core.AppActivity

class GameSetupActivity : AppActivity() {
    private val gameSetupViewModel by buildViewModel(::GameSetupViewModel)

    companion object {
        fun navigate(context: Context) {
            with(context) {
                val intent = Intent(this, GameSetupActivity::class.java)
                startActivity(intent)
            }
        }
    }


    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        super.onCreate(savedInstanceState, persistentState)
        setContent {
            //SessionView()
        }
    }

}
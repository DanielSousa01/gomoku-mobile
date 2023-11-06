package isel.leic.pdm.gomoku.game.setup

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels

class GameSetupActivity : ComponentActivity() {
    private val gameSetupViewModel by viewModels<GameSetupViewModel>()

    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        super.onCreate(savedInstanceState, persistentState)
        setContent {
            //SessionView()
        }
    }

}
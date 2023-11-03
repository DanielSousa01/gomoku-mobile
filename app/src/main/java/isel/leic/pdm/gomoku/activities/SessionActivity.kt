package isel.leic.pdm.gomoku.activities

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import isel.leic.pdm.gomoku.ui.views.SessionView
import isel.leic.pdm.gomoku.viewmodels.SessionViewModel

class SessionActivity : ComponentActivity() {
    private val sessionViewModel by viewModels<SessionViewModel>()

    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        super.onCreate(savedInstanceState, persistentState)
        setContent {
            SessionView(sessionViewModel)
        }
    }




}
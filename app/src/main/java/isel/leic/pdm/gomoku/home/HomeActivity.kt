package isel.leic.pdm.gomoku.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import isel.leic.pdm.gomoku.auth.AuthActivity
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.game.setup.GameSetupActivity
import isel.leic.pdm.gomoku.home.options.OptionsActivity

const val HomeTestTag = "Home Test Tag"
class HomeActivity : AppActivity() {

    private val viewModel by buildViewModel(::HomeViewModel)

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
        Log.v(HomeTestTag, "Home Test Tag")
        setContent {
            GomokuTheme {
                MainView (
                    viewModel = viewModel, // TODO : Change to actual view model
                    onPlay = ::navigateToGameSetup,
                    onLogin = ::navigateToLogin,
                    onSettings = ::navigateToOptions
                )
            }
        }
    }

    private fun navigateToGameSetup() {
        GameSetupActivity.navigate(this)
    }

    private fun navigateToLogin() {
        AuthActivity.navigate(this)
    }

    private fun navigateToOptions() {
        OptionsActivity.navigate(this)
    }
}





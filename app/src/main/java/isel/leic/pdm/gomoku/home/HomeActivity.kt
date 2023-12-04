package isel.leic.pdm.gomoku.home

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import isel.leic.pdm.gomoku.auth.AuthActivity
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.game.setup.GameSetupActivity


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

        viewModel.fetchAbout()
        viewModel.fetchLeaderboard()

        setContent {
            val aboutState by viewModel.about.collectAsState(initial = idle())
            val leaderboardState by viewModel.leaderboard.collectAsState(initial = idle())
            GomokuTheme {
                HomeView(
                    ownUserId = 1,
                    aboutState = aboutState,
                    leaderboardState = leaderboardState,
                    refreshLeaderboard = {
                        viewModel.resetToIdle("leaderboard")
                        viewModel.fetchLeaderboard()
                    },
                    onPlay = ::navigateToGameSetup,
                    onLogin = ::navigateToLogin,
                    onSettings = ::navigateToOptions,
                    onSendEmail = ::onSendEmail
                )
            }
        }
    }

    private fun onSendEmail(email: String) {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            }

            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast
                .makeText(
                    this,
                    "There are no email clients installed.",
                    Toast.LENGTH_LONG
                )
                .show()
        }
    }

    private fun navigateToGameSetup() {
        GameSetupActivity.navigate(this)
    }

    private fun navigateToLogin() {
        AuthActivity.navigate(this)
    }

    private fun navigateToOptions() {
        TODO()
    }

    private fun refreshLeaderboard() {

    }
}





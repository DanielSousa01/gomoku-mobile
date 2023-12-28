package isel.leic.pdm.gomoku.ui.home

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.ui.auth.AuthActivity
import isel.leic.pdm.gomoku.ui.game.setup.GameSetupActivity
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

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
        setContent {
            val aboutState by viewModel.about.collectAsStateWithLifecycle(idle())
            val leaderboardState by viewModel.leaderboard.collectAsStateWithLifecycle(idle())
            val userInfo by viewModel.userInfo

            if (userInfo == null) viewModel.getUserInfo()
            if (userInfo != null) viewModel.validateToken()

            if (aboutState is Idle) viewModel.fetchAbout()
            if (leaderboardState is Idle) viewModel.fetchLeaderboard()

            GomokuTheme {
                HomeView(
                    userInfo = userInfo,
                    aboutState = aboutState,
                    leaderboardState = leaderboardState,
                    fetchAbout = viewModel::fetchAbout,
                    refreshLeaderboard = viewModel::refreshLeaderboard,
                    onPlay = {
                        viewModel.validateToken(
                            redirectSuccess = { navigateToGameSetup() },
                            redirectFailure = { navigateToLogin() }
                        )
                    },
                    onLogin = ::navigateToLogin,
                    onLogout = viewModel::logout,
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

}





package isel.leic.pdm.gomoku.auth

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import isel.leic.pdm.gomoku.auth.ui.AuthView
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.home.HomeActivity

const val AuthTestTag = "Auth Test Tag"

class AuthActivity : AppActivity() {

    private val viewModel by buildViewModel(::AuthViewModel)

    companion object {
        fun navigate(activity: ComponentActivity) {
            with(activity) {
                val intent = Intent(this, AuthActivity::class.java)
                startActivity(intent)
                Log.v(AuthTestTag, "Activity started")
            }
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GomokuTheme {
                AuthView(
                    authState = viewModel.state,
                    onLogin = { username, password ->
                        viewModel.login(username, password)
                    },
                    onSignUp = { username, password ->
                        viewModel.signUp(username, password)
                    },
                    navigateToHome = ::navigateToHome,
                    resetAuthState = viewModel::resetStateToIdle
                )
            }
        }
    }

    private fun navigateToHome() {
        HomeActivity.navigate(this)
        finish()
    }
}

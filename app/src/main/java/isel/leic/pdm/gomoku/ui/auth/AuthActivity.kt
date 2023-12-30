package isel.leic.pdm.gomoku.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.ui.home.HomeActivity
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

const val AuthTestTag = "Auth Test Tag"

class AuthActivity : AppActivity() {

    private val viewModel by buildViewModel(::AuthViewModel)

    companion object {
        fun navigate(activity: ComponentActivity) {
            with(activity) {
                val intent = Intent(this, AuthActivity::class.java)
                startActivity(intent)
            }
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GomokuTheme {
                AuthView(
                    authState = viewModel.state,
                    username = viewModel.username,
                    password = viewModel.password,
                    passwordConfirmation = viewModel.passwordConfirmation,
                    isSignUp = viewModel.isSignUp,
                    submitLogin = viewModel.submitLogin,
                    setUsername = { viewModel.username = it },
                    setPassword = { viewModel.password = it },
                    setPasswordConfirmation = { viewModel.passwordConfirmation = it },
                    setIsSignUp = { viewModel.isSignUp = it },
                    setSubmitLogin = { viewModel.submitLogin = it },
                    onLogin = { username, password ->
                        viewModel.login(username, password)
                    },
                    onSignUp = { username, password ->
                        viewModel.signUp(username, password)
                    },
                    navigateToHome = ::navigateToHome,
                )
            }
        }
    }

    private fun navigateToHome() {
        HomeActivity.navigate(this)
        finish()
    }
}

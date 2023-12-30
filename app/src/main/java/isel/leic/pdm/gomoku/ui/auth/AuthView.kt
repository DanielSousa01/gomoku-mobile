package isel.leic.pdm.gomoku.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.ui.UiUtils
import isel.leic.pdm.gomoku.ui.app.features.LoadingScreen
import isel.leic.pdm.gomoku.ui.auth.components.AuthContainer
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

const val AuthViewTestTag = "AuthViewTestTag"

@Composable
fun AuthView(
    authState: IOState<Any> = idle(),
    username: String = "",
    password: String = "",
    passwordConfirmation: String = "",
    isSignUp: Boolean = false,
    submitLogin: Boolean = false,
    setUsername: (String) -> Unit = {},
    setPassword: (String) -> Unit = {},
    setPasswordConfirmation: (String) -> Unit = {},
    setIsSignUp: (Boolean) -> Unit = {},
    setSubmitLogin: (Boolean) -> Unit = {},
    onLogin: (String, String) -> Unit = { _, _ -> },
    onSignUp: (String, String) -> Unit = { _, _ -> },
    navigateToHome: () -> Unit = {},
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .testTag(AuthViewTestTag),
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AuthContainer(
                username = username,
                password = password,
                passwordConfirmation = passwordConfirmation,
                isSignUp = isSignUp,
                setUsername = { setUsername(it) },
                setPassword = { setPassword(it) },
                setPasswordConfirmation = { setPasswordConfirmation(it) },
                setIsSignUp = { setIsSignUp(it) },
                setSubmitLogin = { setSubmitLogin(it) },
                onLogin = onLogin,
                onSignUp = onSignUp
            )
        }
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            UiUtils.handleLoadedState(
                state = authState,
                onLoaded = {
                    if (isSignUp) setIsSignUp(false)
                    else if (submitLogin) navigateToHome()
                },
                onLoading = { LoadingScreen() },
                onErrorTitle = "Error encountered while authenticating",
                onErrorRetry = {
                    if (isSignUp) onSignUp(username, password)
                    else onLogin(username, password)
                },
            )
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = false)
fun AuthViewPreview() {
    GomokuTheme {
        AuthView()
    }
}
package isel.leic.pdm.gomoku.auth.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

const val AuthViewTestTag = "AuthViewTestTag"

@Composable
fun AuthView(
    onLogin: (String, String) -> Unit = { _, _ -> },
    onSignUp: (String, String) -> Unit = { _, _ -> }
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        var username by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var passwordConfirmation by remember { mutableStateOf("") }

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
                setUsername = { username = it },
                setPassword = { password = it },
                setPasswordConfirmation = { passwordConfirmation = it },
                onLogin = onLogin,
                onSignUp = onSignUp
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
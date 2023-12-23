package isel.leic.pdm.gomoku.auth.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
internal fun AuthContainer(
    username: String,
    password: String,
    passwordConfirmation: String,
    setUsername: (String) -> Unit,
    setPassword: (String) -> Unit,
    setPasswordConfirmation: (String) -> Unit,
    onLogin: (String, String) -> Unit = { _, _ -> },
    onSignUp: (String, String) -> Unit = { _, _ -> }
) {
    var isSignUp by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxWidth(0.85f)
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(25.dp),
                spotColor = Color(0x40000000)
            )
            .background(
                color = Color.White,
                shape = RoundedCornerShape(size = 25.dp)
            ),
        contentAlignment = Alignment.Center,

        ) {
        AuthSection(
            isSignUp = isSignUp,
            username = username,
            password = password,
            passwordConfirmation = passwordConfirmation,
            setIsSignUp = { isSignUp = it },
            setUsername = setUsername,
            setPassword = setPassword,
            setPasswordConfirmation = setPasswordConfirmation,
            onLogin = onLogin,
            onSignUp = onSignUp
        )
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = false)
fun AuthContainerPreview() {
    GomokuTheme {
        AuthContainer(
            username = "",
            password = "",
            passwordConfirmation = "",
            setUsername = {},
            setPassword = {},
            setPasswordConfirmation = {}
        )
    }

}
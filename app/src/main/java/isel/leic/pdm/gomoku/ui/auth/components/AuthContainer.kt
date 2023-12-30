package isel.leic.pdm.gomoku.ui.auth.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
internal fun AuthContainer(
    username: String,
    password: String,
    passwordConfirmation: String,
    isSignUp: Boolean = false,
    setUsername: (String) -> Unit,
    setPassword: (String) -> Unit,
    setPasswordConfirmation: (String) -> Unit,
    setIsSignUp: (Boolean) -> Unit = {},
    setSubmitLogin: (Boolean) -> Unit = {},
    onLogin: (String, String) -> Unit = { _, _ -> },
    onSignUp: (String, String) -> Unit = { _, _ -> }
) {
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
            setUsername = setUsername,
            setPassword = setPassword,
            setPasswordConfirmation = setPasswordConfirmation,
            setIsSignUp = { setIsSignUp(it) },
            setSubmitLogin = { setSubmitLogin(it) },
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
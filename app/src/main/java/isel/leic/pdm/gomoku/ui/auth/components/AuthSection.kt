package isel.leic.pdm.gomoku.ui.auth.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.app.components.buttons.LabeledButton
import isel.leic.pdm.gomoku.ui.app.components.text.TextButton

@Composable
internal fun AuthSection(
    isSignUp: Boolean,
    username: String,
    password: String,
    passwordConfirmation: String,
    setUsername: (String) -> Unit,
    setPassword: (String) -> Unit,
    setPasswordConfirmation: (String) -> Unit,
    setIsSignUp: (Boolean) -> Unit,
    setSubmitLogin: (Boolean) -> Unit = {},
    onLogin: (String, String) -> Unit = { _, _ -> },
    onSignUp: (String, String) -> Unit = { _, _ -> }
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (isSignUp) "Sign Up" else "Log In",
            color = MaterialTheme.colorScheme.background,
            fontFamily = FontFamily(Font(R.font.fonts)),
            fontSize = 50.sp
        )

        AuthFields(
            username = username,
            setUsername = setUsername,
            password = password,
            setPassword = setPassword,
            isSignUp = isSignUp,
            passwordConfirmation = passwordConfirmation,
            setPasswordConfirmation = setPasswordConfirmation
        )

        LabeledButton(
            modifier = Modifier
                .fillMaxWidth(0.70f),
            enabled =
            username.isNotEmpty() && password.isNotEmpty()
                    && (!isSignUp || password == passwordConfirmation),
            onClick = {
                if (isSignUp) onSignUp(username, password)
                else {
                    onLogin(username, password)
                    setSubmitLogin(true)
                }
            },
            buttonColors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.background,
                disabledContainerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.1f),
            ),
            text = if (isSignUp) "Sign Up" else "Log In",
            fontSize = 25.sp
        )

        TextButton(isSignUp, setPasswordConfirmation, setIsSignUp)

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Preview
@Composable
fun AuthSectionPreview() {
    AuthSection(
        isSignUp = false,
        username = "",
        password = "",
        passwordConfirmation = "",
        setIsSignUp = {},
        setUsername = {},
        setPassword = {},
        setPasswordConfirmation = {}
    )
}




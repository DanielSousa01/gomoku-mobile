package isel.leic.pdm.gomoku.core.ui.components.text

import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import isel.leic.pdm.gomoku.R

@Composable
fun TextButton(
    isSignUp: Boolean,
    setPasswordConfirmation: (String) -> Unit,
    setIsSignUp: (Boolean) -> Unit
) {
    Text(
        modifier = Modifier.clickable {
            if (isSignUp) {
                setPasswordConfirmation("")
            }
            setIsSignUp(!isSignUp)
        },
        text = if (isSignUp) "Log In" else "Sign Up",
        color = MaterialTheme.colorScheme.background,
        fontFamily = FontFamily(Font(R.font.fonts))
    )
}
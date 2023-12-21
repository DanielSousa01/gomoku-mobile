import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.core.model.UserData
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme


const val ToLoginButtonTag = "To Login Button"
@Composable
internal fun LandingContent(
    userData: UserData? = null,
    onPlay : () -> Unit = {},
    onLogin : () -> Unit = {},
    onSettings : () -> Unit = {}
) {
    
}

@Preview
@Composable
fun LandingContentPreview() {
    GomokuTheme {
        LandingContent()
    }
}



package isel.leic.pdm.gomoku.home.ui.landing

import LandingContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.core.model.UserData
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

const val LandingViewTag = "Landing View Tag"
@Composable
fun LandingView(
    userData: UserData? = null,
    onPlay : () -> Unit = {},
    onLogin : () -> Unit = {},
    onSettings : () -> Unit = {}
) {

   LandingContent(userData, onPlay, onLogin, onSettings)
}


@Preview
@Composable
private fun LandingViewPreview() {
    GomokuTheme {
        LandingView(null)
    }
}
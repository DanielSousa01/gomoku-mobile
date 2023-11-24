
package isel.leic.pdm.gomoku.home.ui.landing

import LandingContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.R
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
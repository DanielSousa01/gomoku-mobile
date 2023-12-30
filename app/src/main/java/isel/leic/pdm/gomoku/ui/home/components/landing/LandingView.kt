package isel.leic.pdm.gomoku.ui.home.components.landing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.home.leaderboard.Rank
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.ui.app.components.HomeLogo
import isel.leic.pdm.gomoku.ui.app.components.buttons.LabeledButton
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

const val LandingViewTag = "Landing View Tag"

const val ToLoginButtonTag = "To Login Button"

@Composable
fun LandingView(
    userInfo: UserInfo? = null,
    rejoinGame: Boolean = false,
    onPlay: () -> Unit = {},
    onLogin: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(5.dp)
            .testTag(LandingViewTag),
        verticalArrangement = Arrangement.spacedBy(100.dp, Alignment.Top),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LandingTopBar(userInfo, onLogout)

        HomeLogo()

        LabeledButton(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(72.dp)
                .clip(shape = RoundedCornerShape(50.dp))
                .shadow(
                    elevation = 2.dp, shape = RoundedCornerShape(50.dp),
                    spotColor = Color(0x40000000), ambientColor = Color(0x40000000)
                )
                .testTag(ToLoginButtonTag),
            text = if (userInfo == null) "LOGIN"
            else if (rejoinGame) "REJOIN GAME"
            else "PLAY",
            fontSize = 50.sp,
            family = FontFamily(Font(R.font.fonts)),
            fontWeight = FontWeight(400),
            textColor = Color(0xFFFCF3F3),
            buttonColors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA2D0B)),
            onClick = if (userInfo != null) onPlay else onLogin
        )
    }
}


@Preview
@Composable
private fun LandingViewPreview() {
    GomokuTheme {
        LandingView(null)
    }
}
package isel.leic.pdm.gomoku.home.ui.landing

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.components.buttons.LabeledButton
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.user.UserInfo

const val SettingsButtonTag = "Settings Button Test Tag"

@Composable
internal fun LandingTopBar(
    userInfo: UserInfo? = null,
    onLogout: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(50.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {

        PlayerInfo(
            modifier = Modifier
                .fillMaxWidth()
                .weight(3.25f / 4f),
            name = userInfo?.username ?: "Guest",
            trophies = 0,
            profileImg = R.drawable.cog
        )

        if(userInfo!=null) {

            LabeledButton(
                modifier = Modifier
                    .fillMaxWidth(0.28f)
                    .height(72.dp)
                    .clip(shape = RoundedCornerShape(50.dp))
                    .shadow(
                        elevation = 2.dp, shape = RoundedCornerShape(50.dp),
                        spotColor = Color(0x40000000), ambientColor = Color(0x40000000)
                    )
                    .testTag(ToLoginButtonTag),
                text = "LOGOUT",
                fontSize = 15.sp,
                family = FontFamily(Font(R.font.fonts)),
                fontWeight = FontWeight(400),
                textColor = Color(0xFFFCF3F3),
                buttonColors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA2D0B)),
                onClick = onLogout
            )



        }
    }
}

@Preview
@Composable
private fun HomeTopBarPreview() {
    GomokuTheme {
        LandingTopBar()
    }
}
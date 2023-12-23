package isel.leic.pdm.gomoku.home.ui.landing

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.user.UserInfo

const val SettingsButtonTag = "Settings Button Test Tag"

@Composable
internal fun LandingTopBar(
    userInfo: UserInfo? = null,
    onSettings: () -> Unit = {}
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

        Image(
            painter = painterResource(id = R.drawable.cog),
            contentDescription = "Settings Icon",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.75f / 4f)
                .clickable(onClick = onSettings)
                .testTag(SettingsButtonTag)
        )
    }
}

@Preview
@Composable
private fun HomeTopBarPreview() {
    GomokuTheme {
        LandingTopBar()
    }
}
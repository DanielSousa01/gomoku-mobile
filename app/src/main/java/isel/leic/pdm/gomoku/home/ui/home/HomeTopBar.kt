package isel.leic.pdm.gomoku.home.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun HomeTopBar(
    name : String = "",
    trophies : Int = 0,
    profileImg : Int = R.drawable.cog,
    onSettings: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
       PlayerInfo(
            modifier = Modifier
                .fillMaxWidth()
                .weight(3.25f / 4f),
           name = name , trophies = trophies,
           profileImg = profileImg
       )
        Image(
            painter = painterResource(id = R.drawable.cog),
            contentDescription = "Settings Icon",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.75f / 4f)
                .clickable(onClick = onSettings)
        )
    }
}

@Preview
@Composable
private fun HomeTopBarPreview() {
    GomokuTheme {
        HomeTopBar("Daniel The Goat", 0, onSettings = {} )
    }
}
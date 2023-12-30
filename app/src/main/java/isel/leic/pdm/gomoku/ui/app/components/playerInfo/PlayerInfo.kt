package isel.leic.pdm.gomoku.ui.app.components.playerInfo

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun PlayerInfo(
    modifier: Modifier = Modifier,
    name: String,
    trophies: Int? = null,
    isSelf: Boolean = false,
    profileImg: Int = R.drawable.cog
) {
    Box(modifier.padding(vertical = 5.dp), contentAlignment = Alignment.CenterStart)
    {
        PlayerInfoLabel(
            Modifier.padding(horizontal = 10.dp),
            isSelf,
            name,
            trophies
        )
        ImagePlaceholder(profileImg)
    }
}

@Composable
@Preview
fun PlayerInfoPreview() {
    GomokuTheme {
        PlayerInfo(name = "João Carvalho", trophies = 3700)
    }
}
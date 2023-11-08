
package isel.leic.pdm.gomoku.home.ui.home

import HomeContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun HomeView(
    name : String = "",
    trophies : Int = 0,
    profileImg : Int = R.drawable.cog,
    onPlay : () -> Unit = {},
    onSettings : () -> Unit = {}
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ){
        Image(
            painter = painterResource(id = R.drawable.menu_board_background),
            contentDescription = "Board Background",
            contentScale = ContentScale.FillBounds
        )
        HomeContent(name, trophies, profileImg, onPlay, onSettings)
    }
}


@Preview
@Composable
private fun HomeViewPreview() {
    GomokuTheme {
        HomeView(name = "Daniel The Goat", trophies = 0, profileImg = R.drawable.cog)
    }
}
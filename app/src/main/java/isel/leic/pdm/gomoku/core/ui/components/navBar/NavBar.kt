package isel.leic.pdm.gomoku.core.ui.components.navBar


import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Leaderboard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

enum class NavBarSelectedItem { Leaderboard, Main, About}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NavBar(
    modifier: Modifier = Modifier,
    pagerState: PagerState
) {
    val icons = listOf(
        R.drawable.leaderboard_icon,
        R.drawable.gomoku_logo_icon,
        R.drawable.about_icon
    )
    val pages = listOf("Leaderboard", "Main", "About")
    val coroutineScope = rememberCoroutineScope()

    TabRow(
        modifier = modifier.fillMaxWidth().border(3.dp, Color.Black),
        selectedTabIndex = pagerState.currentPage,
        containerColor = MaterialTheme.colorScheme.background
    ) {
        icons.forEachIndexed{ idx, icon -> NavTab(icon, idx, pages, pagerState, coroutineScope) }
    }
}



@OptIn(ExperimentalFoundationApi::class)
@Preview
@Composable
fun NavBarPreview(){
    val pagerState = rememberPagerState(
        initialPage = 1,
        initialPageOffsetFraction = 0f
    ) { 3 }
    GomokuTheme {
        NavBar(pagerState = pagerState)
    }
}





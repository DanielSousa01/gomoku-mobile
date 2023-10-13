package isel.leic.pdm.gomoku.ui.components


import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Leaderboard
import androidx.compose.material3.Icon
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import kotlinx.coroutines.launch

enum class NavBarSelectedItem { Leaderboard, Main, About}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NavBar(pagerState: PagerState) {
    val pages = listOf("LeaderBoard", "Menu", "About")
    val icons = listOf(
        Icons.Rounded.Leaderboard,
        Icons.Rounded.Apps,
        Icons.Rounded.Info
        )
    val coroutineScope = rememberCoroutineScope()

    TabRow(
        selectedTabIndex = pagerState.currentPage,
        modifier = Modifier.fillMaxWidth(),
    ) {
        pages.forEachIndexed { index, title ->
            Tab(
                text = {
                    Text(
                        modifier = Modifier.padding(8.dp),
                        text = title,
                        color = Color.White
                    )
                },
                icon = {
                    Icon(imageVector = icons[index],
                        contentDescription = pages[index],
                        tint = Color.White
                    )
                },
                selected = pagerState.currentPage == index,
                onClick = {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(index)
                    }
                }
            )
        }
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





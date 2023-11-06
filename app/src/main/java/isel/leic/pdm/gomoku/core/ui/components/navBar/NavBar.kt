package isel.leic.pdm.gomoku.core.ui.components.navBar


import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import kotlinx.coroutines.CoroutineScope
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
        modifier = Modifier.fillMaxWidth(),
        selectedTabIndex = pagerState.currentPage,
        containerColor = MaterialTheme.colorScheme.background,
        indicator =  {tabPositions ->
             TabRowDefaults.Indicator(
                modifier = Modifier
                    .tabIndicatorOffset(tabPositions[pagerState.currentPage])
                    .clip(CircleShape)
                    .width(10.dp),
                color = MaterialTheme.colorScheme.primary,
                height = 2.dp
             )
        }
    )
    {
        pages.forEachIndexed { index, title ->
            NavTab(title, icons, index, pages, pagerState, coroutineScope)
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





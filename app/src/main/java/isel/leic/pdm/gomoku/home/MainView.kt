@file:OptIn(ExperimentalFoundationApi::class)

package isel.leic.pdm.gomoku.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.core.ui.components.navBar.NavBar
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.home.ui.about.AboutView
import isel.leic.pdm.gomoku.home.ui.home.HomeView
import isel.leic.pdm.gomoku.home.ui.LeaderBoardView


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MainView(onPlay: () -> Unit = {}, onSettings: () -> Unit = {}) {
    val pagerState = rememberPagerState(
        initialPage = 1,
        initialPageOffsetFraction = 0f,
        pageCount = {3}
    )
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { NavBar(pagerState = pagerState) }
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .consumeWindowInsets(it)
        ) { page ->
            when (page) {
                0 -> LeaderBoardView()
                1 -> HomeView(onPlay = onPlay, onSettings =  onSettings)
                2 -> AboutView()
            }
        }
    }
}


@Composable
@Preview(showBackground = true, showSystemUi = false)
fun MainViewPreview() {
    GomokuTheme {
        MainView()
    }
}
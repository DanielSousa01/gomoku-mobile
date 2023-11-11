@file:OptIn(ExperimentalFoundationApi::class)

package isel.leic.pdm.gomoku.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.google.gson.Gson
import isel.leic.pdm.gomoku.core.ui.components.navBar.NavBar
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.home.ui.about.AboutView
import isel.leic.pdm.gomoku.home.ui.landing.LandingView
import isel.leic.pdm.gomoku.home.ui.leaderboard.LeaderBoardView


@OptIn(
    ExperimentalFoundationApi::class
)
@Composable
fun MainView(
    viewModel: HomeViewModel,
    onPlay: () -> Unit = {},
    onLogin : () -> Unit = {},
    onSettings: () -> Unit = {}
) {
    val pagerState =
        rememberPagerState(initialPage = 1, initialPageOffsetFraction = 0f, pageCount = {3})

    Scaffold(modifier = Modifier.fillMaxSize(), bottomBar = { NavBar(pagerState = pagerState) }) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .consumeWindowInsets(it)
        ) { page ->
            when (page) {
                0 -> LeaderBoardView(viewModel.users) { viewModel.refreshLeaderboard() }
                1 -> LandingView (
                    onPlay = onPlay,
                    onLogin = onLogin,
                    onSettings =  onSettings
                )
                2 -> AboutView()
            }
        }
    }
}
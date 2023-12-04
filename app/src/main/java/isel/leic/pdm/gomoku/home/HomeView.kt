@file:OptIn(ExperimentalFoundationApi::class)

package isel.leic.pdm.gomoku.home

import android.util.Log
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.components.navBar.NavBar
import isel.leic.pdm.gomoku.core.ui.features.AppErrorScreen
import isel.leic.pdm.gomoku.core.ui.features.LoadingScreen
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.Loaded
import isel.leic.pdm.gomoku.domain.getOrNull
import isel.leic.pdm.gomoku.domain.home.about.AboutModel
import isel.leic.pdm.gomoku.domain.home.leaderboard.LeaderboardModel
import isel.leic.pdm.gomoku.home.ui.about.AboutView
import isel.leic.pdm.gomoku.home.ui.landing.LandingView
import isel.leic.pdm.gomoku.home.ui.leaderboard.LeaderBoardView


@OptIn(
    ExperimentalFoundationApi::class
)
@Composable
fun HomeView(
    ownUserId: Int,
    aboutState: IOState<AboutModel?>,
    leaderboardState: IOState<LeaderboardModel?>,
    resetToIdle: (target: String) -> Unit = {},
    refreshLeaderboard: () -> Unit = {},
    onPlay: () -> Unit = {},
    onLogin: () -> Unit = {},
    onSettings: () -> Unit = {},
    onSendEmail: (String) -> Unit = {}
) {
    val pagerState =
        rememberPagerState(initialPage = 1, initialPageOffsetFraction = 0f, pageCount = { 3 })

    Scaffold(modifier = Modifier.fillMaxSize(), bottomBar = { NavBar(pagerState = pagerState) }) {
        Image(
            modifier = Modifier.fillMaxSize(),
            painter = painterResource(id = R.drawable.menu_board_background),
            contentDescription = "Board Background",
            contentScale = ContentScale.FillBounds
        )
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .consumeWindowInsets(it)
        ) { page ->
            when (page) {
                0 -> {
                    if (leaderboardState is Loaded) {

                        leaderboardState.value.onSuccess {
                            val leaderboard = checkNotNull(leaderboardState.getOrNull()) {
                                "The leaderboard is null."
                            }
                            LeaderBoardView(ownUserId, leaderboard.ranks) { refreshLeaderboard() }
                        }

                        leaderboardState.value.onFailure {
                            Log.e("HomeView", "Error loading leaderboard")
                            LeaderBoardView(ownUserId = -1, users = emptyList()) {
                                refreshLeaderboard()
                            }
                        }
                        //resetToIdle("leaderboard")
                    } else {
                        LandingView(
                            onPlay = onPlay,
                            onLogin = onLogin,
                            onSettings = onSettings
                        )
                    }
                }

                1 -> LandingView(
                    onPlay = onPlay,
                    onLogin = onLogin,
                    onSettings = onSettings
                )

                2 -> {
                    if (aboutState is Loaded) {

                        aboutState.value.onSuccess {
                            Log.i("HomeView", "Success loading about")
                            val about =
                                checkNotNull(aboutState.getOrNull()) { "The about info is null." }
                            AboutView(about = about, onSendEmail = onSendEmail)
                        }

                        aboutState.value.onFailure {
                            Log.e("HomeView", "Error loading about")
                            AboutView(about = AboutModel("0.0.0", emptyList()))
                        }
                        resetToIdle("about")
                    } else {
                        LoadingScreen()
                    }
                }
            }
        }
    }
    if (leaderboardState is Loaded) {
        leaderboardState.value.onFailure {
            AppErrorScreen()
        }
    }
}

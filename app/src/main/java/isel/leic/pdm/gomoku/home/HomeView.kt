package isel.leic.pdm.gomoku.home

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
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.UiUtils
import isel.leic.pdm.gomoku.core.ui.components.navBar.NavBar
import isel.leic.pdm.gomoku.core.ui.features.LoadingScreen
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.getOrNull
import isel.leic.pdm.gomoku.domain.home.about.AboutModel
import isel.leic.pdm.gomoku.domain.home.leaderboard.LeaderboardModel
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.home.ui.about.AboutView
import isel.leic.pdm.gomoku.home.ui.landing.LandingView
import isel.leic.pdm.gomoku.home.ui.leaderboard.LeaderBoardView


@OptIn(
    ExperimentalFoundationApi::class
)
@Composable
fun HomeView(
    userInfo: UserInfo?,
    aboutState: IOState<AboutModel?>,
    fetchAbout: () -> Unit = {},
    refreshLeaderboard: () -> Unit = {},
    leaderboardState: IOState<LeaderboardModel?>,
    resetToIdle: (target: String) -> Unit = {},
    onPlay: () -> Unit = {},
    onLogin: () -> Unit = {},
    onLogout: () -> Unit = {},
    onSendEmail: (String) -> Unit = {}
) {
//  TODO: to be removed
    val pagerState =
        rememberPagerState(
            initialPage = 1,
            initialPageOffsetFraction = 0f,
            pageCount = { 3 }
        )
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { NavBar(pagerState = pagerState) }) {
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
                0 -> UiUtils.handleLoadedState(
                    state = leaderboardState,
                    onLoaded = {
                        val leaderboard = checkNotNull(leaderboardState.getOrNull()) {
                            "The leaderboard is null."
                        }

                        LeaderBoardView(leaderboard,
                            userInfo
                        ){refreshLeaderboard()}


                    },
                    onLoading = { LoadingScreen() },
                    onErrorTitle = "Error loading leaderboard",
                    onErrorRetry = { refreshLeaderboard() },
                    resetToIdle = { resetToIdle("leaderboard") },
                    fallbackUi = {
                        LeaderBoardView(
                            LeaderboardModel(0,emptyList()),
                            userInfo){refreshLeaderboard()}
                    }
                )

                1 -> LandingView(
                    userInfo = userInfo,
                    onPlay = onPlay,
                    onLogin = onLogin,
                    onLogout = onLogout
                )

                2 -> UiUtils.handleLoadedState(
                    state = aboutState,
                    onLoaded = {
                        val about = checkNotNull(aboutState.getOrNull()) {
                            "The about is null."
                        }
                        AboutView(about, onSendEmail)
                    },
                    onLoading = { LoadingScreen() },
                    onErrorTitle = "Error loading about",
                    onErrorRetry = { fetchAbout() },
                    resetToIdle = { resetToIdle("about") },
                    fallbackUi = {
                        val aboutModel = AboutModel("1.0.0", emptyList())
                        AboutView(aboutModel, onSendEmail)
                    }
                )
            }
        }
    }
}

@Composable
@Preview
fun HomeViewPreview() {
    GomokuTheme {
        HomeView(
            userInfo = null,
            aboutState = idle(),
            fetchAbout = {},
            refreshLeaderboard = {},
            leaderboardState = idle(),
            resetToIdle = {},
            onPlay = {},
            onLogin = {},
            onLogout = {},
            onSendEmail = {}
        )
    }
}


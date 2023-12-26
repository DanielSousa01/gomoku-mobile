package isel.leic.pdm.gomoku.home.ui.leaderboard

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.home.leaderboard.LeaderboardModel
import isel.leic.pdm.gomoku.domain.home.leaderboard.RankModel
import isel.leic.pdm.gomoku.domain.user.UserInfo


const val LeaderBoardViewTag = "Leaderboard View Tag"


@OptIn(ExperimentalMaterialApi::class)
@Composable
fun LeaderBoardView(
    leaderboard: LeaderboardModel,
    userInfo : UserInfo?,
    refreshLeaderboard: () -> Unit = {},
) {
    var ownUserInfo : RankModel? = null
    if (userInfo != null) {
        ownUserInfo = leaderboard.ranks.find { it.userId == userInfo.id }
    }


    RankModel(-1, "Guest", 0, 0, 0, 0, 0)
    var isRefreshing by remember {mutableStateOf(false)}
    val context = LocalContext.current
    val pullRefreshState =
        rememberPullRefreshState(refreshing = isRefreshing, onRefresh = {
            isRefreshing = true
            refreshLeaderboard()
            Toast.makeText(context, "Refreshing", Toast.LENGTH_SHORT).show()
            isRefreshing = false
        })


    Column(
        modifier = Modifier
            .testTag(LeaderBoardViewTag)
            .fillMaxSize()
            .pullRefresh(pullRefreshState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PullRefreshIndicator(refreshing = isRefreshing , state = pullRefreshState,
            modifier = Modifier
                .align(Alignment.CenterHorizontally))

        if(userInfo != null && ownUserInfo != null) {
            Box(
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxWidth(),
                contentAlignment = Alignment.CenterStart
            ) {
                PlayerInfo(
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .padding(5.dp),
                    name = ownUserInfo.username,
                    trophies = ownUserInfo.score
                )
            }
        }

        LazyColumn{
            item{
                LeaderboardContainer(leaderboard.ranks)
            }
        }





    }
}


@Preview
@Composable
fun LeaderBoardPreview() {
    GomokuTheme {
        LeaderBoardView(
            LeaderboardModel(
                totalResults = 10,
                ranks = listOf(
                    RankModel(
                        userId = 1,
                        username = "User 1",
                        wins = 2,
                        losses = 1,
                        draws = 0,
                        total = 3,
                        score = 10
                    ),
                    RankModel(
                        userId = 1,
                        username = "User 2",
                        wins = 3,
                        losses = 1,
                        draws = 0,
                        total = 4,
                        score = 20
                    ),
                )
            ),
            userInfo = null,
            refreshLeaderboard = {},
        )
    }
}



package isel.leic.pdm.gomoku.home.ui.leaderboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.home.leaderboard.RankModel

const val LeaderBoardViewTag = "Leaderboard View Tag"


@Composable
fun LeaderBoardView(
    ownUserId: Int?,
    users: List<RankModel>,
    fetchLeaderboard: () -> Unit = {},
    onRefresh: () -> Unit = {},
) {
    val ownUserInfo = users.firstOrNull { user -> user.userId == ownUserId }
    LaunchedEffect(key1 = Unit) {
        fetchLeaderboard()
    }
    Column(
        modifier = Modifier
            .testTag(LeaderBoardViewTag)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        if (ownUserInfo != null) {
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
        LeaderboardContainer(users, onRefresh)
    }
}

@Preview
@Composable
fun LeaderBoardPreview() {
    GomokuTheme {
        LeaderBoardView(
            1, users = listOf(
                RankModel(1, "João Carvalho", 3, 3, 1, 1, 1),
                RankModel(2, "João Carvalho", 3, 3, 2, 1, 2)
            )
        )
    }
}

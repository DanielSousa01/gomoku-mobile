package isel.leic.pdm.gomoku.home.ui.leaderboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.model.UserData
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.home.LeaderboardModel
import isel.leic.pdm.gomoku.domain.home.RanksModel

const val LeaderBoardViewTag = "Leaderboard View Tag"


@Composable
fun LeaderBoardView(
    ownUserId: Int,
    users: List<RanksModel>?,
    onRefresh: () -> Unit = {}
){
    val ownUserInfo = users.firstOrNull { user -> user.id == ownUserId }

    Column(
        modifier = Modifier
            .testTag(LeaderBoardViewTag)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (ownUserInfo != null) {
            PlayerInfo(
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .padding(5.dp),
                name = ownUserInfo.name,
                trophies = ownUserInfo.points
            )
        }
        LeaderboardContainer(users = users, onRefresh = onRefresh)
    }
}

@Preview
@Composable
fun LeaderBoardPreview(){
   GomokuTheme {
       LeaderBoardView(1,users = emptyList())
   }
}

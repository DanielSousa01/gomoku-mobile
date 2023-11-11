package isel.leic.pdm.gomoku.home.ui.leaderboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.model.UserData
import isel.leic.pdm.gomoku.core.ui.features.PullRefreshIndicator
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun LeaderBoardView(
    users: List<UserData>,
    onRefresh: () -> Unit = {}
){
    val ownUserInfo = users.firstOrNull { it.isUser }

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (ownUserInfo != null) {
            PlayerInfo(
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .padding(5.dp),
                name = ownUserInfo.name,
                trophies = ownUserInfo.score
            )
        }
        LeaderboardContainer(users = users, onRefresh = onRefresh)
    }
}

@Preview
@Composable
fun LeaderBoardPreview(){
   GomokuTheme {
       LeaderBoardView(users = emptyList())
   }
}

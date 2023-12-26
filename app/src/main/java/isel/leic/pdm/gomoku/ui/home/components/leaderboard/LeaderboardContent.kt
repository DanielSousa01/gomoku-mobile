package isel.leic.pdm.gomoku.ui.home.components.leaderboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import isel.leic.pdm.gomoku.domain.home.leaderboard.Rank
import isel.leic.pdm.gomoku.ui.app.components.playerInfo.PlayerInfo

@Composable
fun LeaderboardContent(users: List<Rank>) {
    Column(
        modifier = Modifier.fillMaxWidth(0.9f),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        users.forEach { userData ->
            PlayerInfo(
                modifier = Modifier
                    .fillMaxWidth(0.9f),
                name = userData.username,
                trophies = userData.score,
            )
        }
    }
}
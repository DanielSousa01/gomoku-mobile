package isel.leic.pdm.gomoku.home.ui.leaderboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import isel.leic.pdm.gomoku.core.model.UserData
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.domain.home.RanksModel

@Composable
fun LeaderboardContent(users : List<RanksModel>) {
    Column(
        modifier = Modifier.fillMaxWidth(0.9f),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
      users.forEach { userData ->
          PlayerInfo(
              modifier = Modifier
                  .fillMaxWidth(0.9f),
              name = userData.name,
              trophies = userData.points,
          )
      }
    }
}
package isel.leic.pdm.gomoku.home.ui.leaderboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import isel.leic.pdm.gomoku.core.model.UserData
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo

@Composable
fun LeaderboardContent(users : List<UserData>) {
    Column(
        modifier = Modifier.fillMaxWidth(0.9f),
    ){
      users.forEach { userData ->
          PlayerInfo(
              modifier = Modifier
                  .fillMaxWidth(0.9f),
              name = userData.name,
              trophies = userData.score,
          )
      }
    }
}
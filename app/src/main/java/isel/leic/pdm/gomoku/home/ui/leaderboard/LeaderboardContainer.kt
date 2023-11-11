package isel.leic.pdm.gomoku.home.ui.leaderboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.model.UserData
import isel.leic.pdm.gomoku.core.ui.components.FormattedText
import isel.leic.pdm.gomoku.core.ui.features.PullRefreshIndicator
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun LeaderboardContainer(users: List<UserData>, onRefresh: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxWidth(0.95f)
            .fillMaxHeight(0.93f)
            .padding(20.dp)
            .clip(RoundedCornerShape(30.dp))
            .border(
                width = 2.dp,
                MaterialTheme.colorScheme.onSurface,
                RoundedCornerShape(30.dp)
            )
            .background(MaterialTheme.colorScheme.secondary),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.leaderboard_header),
            contentDescription = "Leaderboard Text Container",
            modifier = Modifier.padding(20.dp)
        )
        PullRefreshIndicator(
            modifier = Modifier.fillMaxSize(),
            onRefresh = onRefresh
        ) {
            if (users.isEmpty()) {
                FormattedText(
                    text = "No users available",
                    modifier = Modifier.padding(20.dp),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 20.sp
                )
            } else {
                LeaderboardContent(users = users)
            }
        }
    }
}



@Preview
@Composable
private fun LeaderboardContainerPreview() {
    GomokuTheme {
        LeaderboardContainer(emptyList())
    }
}



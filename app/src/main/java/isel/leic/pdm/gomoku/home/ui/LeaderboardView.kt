package isel.leic.pdm.gomoku.home.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.model.UserData
import isel.leic.pdm.gomoku.core.ui.components.playerInfo.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun LeaderBoardView(users : List<UserData>){
    val ownUserInfo = users.firstOrNull { it.isUser }
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.secondary),
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp),
            horizontalArrangement = Arrangement.Start
        ){
            if (ownUserInfo != null) {
                PlayerInfo(name = ownUserInfo.name, trophies = ownUserInfo.score)
            }
        }
        Row(horizontalArrangement = Arrangement.Center){
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.93f)
                    .clip(
                        RoundedCornerShape(
                            topStart = 30.dp,
                            topEnd = 30.dp,
                            bottomStart = 30.dp,
                            bottomEnd = 30.dp
                        )
                    )
                    .border(
                        2.dp, Color(0xFFF49C2D),
                        RoundedCornerShape(
                            topStart = 30.dp,
                            topEnd = 30.dp,
                            bottomStart = 30.dp,
                            bottomEnd = 30.dp
                        )
                    )
                    .background(Color(0xFF468C98)),
                contentAlignment = Alignment.TopCenter
            ) {
                Column (
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally)
                {
                    Row {
                        Image(
                            painter = painterResource(id = R.drawable.leaderboard_header),
                            contentDescription = "Leaderboard Text Container",
                            modifier = Modifier.padding(20.dp)
                        )
                    }

                    if(users.isEmpty()){
                        Text(
                                "No users registered yet."
                        )
                    }

                    LazyColumn(modifier = Modifier.fillMaxWidth(0.9f), userScrollEnabled = true, content = {
                        items(
                            count = users.size,
                            key = null /*TODO*/
                        ){index ->
                            PlayerInfo(
                                name = users[index].name ,
                                trophies = users[index].score,
                                isSelf = users[index].isUser
                            )
                        }
                    })
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun LeaderBoardViewPreview() {
    GomokuTheme {
        LeaderBoardView(emptyList())
    }
}

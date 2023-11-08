package isel.leic.pdm.gomoku.home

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.components.playerInfoContainer.PlayerInfo
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme



@Composable
@Preview(showBackground = true, showSystemUi = true)
fun LeaderBoardViewPreview() {
    GomokuTheme {
        LeaderBoardView( )
    }
}


@Composable
fun LeaderBoardView(/*userData:Data*/){
    val leaderBoardData = listOf<Pair<String, Int>>(Pair("Joao Carvalho",3000),
        Pair("Daniel Cristo",3000),
        Pair("Joao Carvalho",3000),
        Pair("Joao Carvalho",3000),
        Pair("Joao Carvalho",3000),
        Pair("Joao Carvalho",3000),
        Pair("Joao Carvalho",3000),
        Pair("Joao Carvalho",3000))
    val ownUserInfo = Pair("Daniel Cristo", 3000)
    Column (
        Modifier
            .fillMaxSize()
            .background(Color(0xFF2E2E2E)), horizontalAlignment = Alignment.CenterHorizontally){
        Row(Modifier.fillMaxWidth(),horizontalArrangement = Arrangement.Start){
            PlayerInfo(name = ownUserInfo.first, trophies = ownUserInfo.second)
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
                Column (verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally){


                    Row() {
                        Image(
                            painter = painterResource(id = R.drawable.leaderboard_header),
                            contentDescription = "Leaderboard Text Container",
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                    Text(
                        text = "Top 6",
                        style = TextStyle(
                            fontSize = 36.sp,
                            fontFamily = FontFamily(Font(R.font.lilitaone)),
                            fontWeight = FontWeight(400),
                            color = Color(0xFFFFFFFF),
                        )
                    )

                    LazyColumn(modifier = Modifier.fillMaxWidth(0.9f), userScrollEnabled = true, content = {
                        items(leaderBoardData.size){index ->
                            val isSelf = ownUserInfo == leaderBoardData[index]
                            PlayerInfo(name = leaderBoardData[index].first ,
                                trophies = leaderBoardData[index].second,
                                isSelf = isSelf)
                        }



                    })
                }
            }
        }
    }
}
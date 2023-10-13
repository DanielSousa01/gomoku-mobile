package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.components.PlayerInfoContainer
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme



@Composable
@Preview(showBackground = true, showSystemUi = true)
fun LeaderBoardViewPreview() {
    GomokuTheme {
        LeaderBoardView( )
    }
}


@Composable
fun LeaderBoardView(/*userData:Data*/){
    Column (
        Modifier
            .fillMaxSize()
            .background(Color(0xFF2E2E2E)), horizontalAlignment = Alignment.CenterHorizontally){
        Row(Modifier.fillMaxWidth(),horizontalArrangement = Arrangement.Start){
            PlayerInfoContainer(name = "Daniel Sousa", 3000)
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
                            painter = painterResource(id = R.drawable.leaderboard_text),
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
                    Column ( verticalArrangement = Arrangement.SpaceBetween) {
                        PlayerInfoContainer(name = "João Carvalho", trophies = 3000)
                        PlayerInfoContainer(name = "Daniel Sousa", trophies = 2800, true)
                        PlayerInfoContainer(name = "Ricardo Costa", trophies = 2578)
                        PlayerInfoContainer(name = "Pedro Macedo", trophies = 2570)
                        PlayerInfoContainer(name = "Guilherme Ferreira", trophies = 2430)
                        PlayerInfoContainer(name = "Hugo Camposana", trophies = 2340)
                    }
                }
            }
        }
    }
}
package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

//@Composable
//fun LeaderBoardView(/*userData:Data*/){
//    Column (
//        modifier = Modifier.fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//
//        Row{
//            Text(text = "Leaderboard", fontSize = 40.sp, color = Color.White)
//        }
//
//        Spacer(modifier = Modifier.size(30.dp))
//
//        LazyColumn(
//            modifier = Modifier
//                .fillMaxHeight()
//                .padding(bottom = 45.dp),
//            userScrollEnabled = true
//        ) {
//            item {
//                LeaderBoardUser(rank = 1 , pName = "Daniel Cristo", nWins = 10 , nLosses = 3)
//                LeaderBoardUser(rank = 2 , pName = "Manuel Santos", nWins = 8 , nLosses = 5)
//                LeaderBoardUser(rank = 3 , pName = "Jaquim Carvalho", nWins = 5 , nLosses = 6)
//                LeaderBoardUser(rank = 4 , pName = "Maria Silva", nWins = 3 , nLosses = 8)
//                LeaderBoardUser(rank = 5 , pName = "Joana Santos", nWins = 1 , nLosses = 10)
//                LeaderBoardUser(rank = 6 , pName = "Joana Santos", nWins = 1 , nLosses = 10)
//                LeaderBoardUser(rank = 7 , pName = "Joana Santos", nWins = 1 , nLosses = 10)
//                LeaderBoardUser(rank = 8 , pName = "Joana Santos", nWins = 1 , nLosses = 10)
//                LeaderBoardUser(rank = 9 , pName = "Joana Santos", nWins = 1 , nLosses = 10)
//                LeaderBoardUser(rank = 10 , pName = "Joana Santos", nWins = 1 , nLosses = 10)
//            }
//        }
//    }
//}

//@Composable
//fun LeaderBoardUser(rank :Int, pName: String, nWins:Int, nLosses : Int ) {
//
//    Row(
//        modifier = Modifier
//            .background(Color(131, 105, 83), shape = CircleShape)
//            .padding(vertical = 10.dp)
//            .fillMaxWidth(0.95f),
//        horizontalArrangement = Arrangement.SpaceEvenly
//    ) {
//        Column(modifier = Modifier, verticalArrangement = Arrangement.Center) {
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceEvenly,
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                Box(
//                    modifier = Modifier
//                        .size(50.dp)
//                        .aspectRatio(1f)
//                        .background(Color(223, 199, 167), shape = CircleShape),
//                    contentAlignment = Alignment.Center
//                ){
//                    Text(text = "$rank", color = Color.White)
//                }
//
//                //Image(modifier = Modifier,painter = painterResource(id = R.mipmap.ic_launcher_round),contentDescription = null)
//                Text(text = pName, color = Color.White)
//                Text(text = "Wins : $nWins", color = Color.White)
//                Text(text = "Losses : $nLosses", color = Color.White)
//            }
//        }
//    }
//    Spacer(modifier = Modifier.size(15.dp))
//}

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
            userInfoContainer(name = "Daniel Sousa", wins = 10, losses = 3)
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
                        lbPlayerInfo(name = "João Carvalho", trophies = 3000)
                        lbPlayerInfo(name = "Daniel Cabrita", trophies = 2800)
                        lbPlayerInfo(name = "Ricardo Costa", trophies = 2578)
                        lbPlayerInfo(name = "Pedro Macedo", trophies = 2570)
                        lbPlayerInfo(name = "Guilherme Ferreira", trophies = 2430)
                        lbPlayerInfo(name = "Hugo Camposana", trophies = 2340)
                    }


                }
            }


        }
    }
}
//Color Codes
// DarkBrown - Color(89, 62, 49)
// MediumDarkBrown - Color(131, 105, 83)
// Light Brown - Color(223, 199, 167)

@Composable
fun lbPlayerInfo(name: String, trophies : Int ){
    var textSize by remember { mutableStateOf(22.sp) }
    val nameFormatted = name.split(" ")
    Box (
        Modifier
            .width(342.dp)
            .height(73.dp)
        , contentAlignment = Alignment.CenterStart)
    {

        Box (modifier = Modifier
            .width(342.dp)
            .height(57.dp)
            .background(color = Color(0xFFD9D9D9), shape = RoundedCornerShape(size = 30.dp))
            ,
            contentAlignment = Alignment.Center)
        {
            Row(
                Modifier
                    .width(342.dp)
                    .height(57.dp)
                    .padding(start = 40.dp),
                horizontalArrangement = Arrangement.Center
                ,verticalAlignment = Alignment.CenterVertically)
            {
                Column (Modifier.width(220.dp),verticalArrangement = Arrangement.SpaceEvenly){
                    AdjustableText(inputText = "${nameFormatted[0]} ${nameFormatted[1]}", isName = true)
                    Spacer(modifier = Modifier.width(25.dp))
                    Row (verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween){
                        AdjustableText(inputText = "$trophies", isName = false)

                        Image(
                            painter = painterResource(id = R.drawable.trophy_svgrepo_com),
                            contentDescription = " Trophie Icon",
                            modifier = Modifier.size(40.dp)
                        )
                    }

                }

                }
            }
        Box(modifier = Modifier
            .size(73.dp)
            .background(Color.DarkGray, shape = CircleShape)
            .border(
                width = 3.dp, shape = CircleShape, color = Color(0xFFf49c2d)
            )
            , contentAlignment = Alignment.BottomCenter)
        {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier
                        .background(Color.Black, shape = CircleShape)
                        .size(15.dp)){
                }
                Spacer(modifier = Modifier.height(height = 5.dp))
                Box(
                    Modifier
                        .background(
                            Color.Black,
                            shape = RoundedCornerShape(
                                topStart = 10.dp,
                                topEnd = 10.dp,
                                bottomStart = 13.dp,
                                bottomEnd = 13.dp
                            )
                        )
                        .size(30.dp)){
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(5.dp))
}

@Composable
fun AdjustableText(inputText: String, isName:Boolean) {

    val fontSize =

    Text(
        text = inputText,
        fontSize = if(isName) 22.sp else 16.sp,
        fontFamily = FontFamily(Font(R.font.lilitaone)),
        textAlign = TextAlign.Center,
        fontWeight = FontWeight(400),
        color = if(isName) Color.Black else Color(0xFFc09842) // You can change the text color as needed
    )
}
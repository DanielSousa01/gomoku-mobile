package isel.leic.pdm.gomoku.ui.views

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Preview
@Composable
fun GetLeaderBoard(/*userData:Data*/){

    GomokuTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(89, 62, 49)
        ) {

            Column (modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {

                Row(){
                    Text(text = "Leaderboard", fontSize = 40.sp, color = Color.White)
                }


                Spacer(modifier = Modifier.size(30.dp))

                LeaderBoardUser(rank = 1 , pName = "Daniel Cristo", nWins = 10 , nLosses = 3)
                LeaderBoardUser(rank = 2 , pName = "Manuel Santos", nWins = 8 , nLosses = 5)
                LeaderBoardUser(rank = 3 , pName = "Jaquim Carvalho", nWins = 5 , nLosses = 6)

            }
        }
    }

}


@Composable
fun LeaderBoardUser(rank :Int, pName: String, nWins:Int, nLosses : Int ) {

    Row(modifier = Modifier
        .background(Color(131, 105, 83), shape = CircleShape)
        .padding(vertical = 10.dp)
        .fillMaxWidth(0.95f), horizontalArrangement = Arrangement.SpaceEvenly) {
        Column(modifier = Modifier, verticalArrangement = Arrangement.Center) {
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier
                    .size(50.dp)
                    .aspectRatio(1f)
                    .background(Color(223, 199, 167), shape = CircleShape),
                    Alignment.Center){
                    Text(text = "$rank", color = Color.White)
                }

                //Image(modifier = Modifier,painter = painterResource(id = R.mipmap.ic_launcher_round),contentDescription = null)
                Text(text = pName, color = Color.White)


                Text(text = "Wins : $nWins", color = Color.White)
                Text(text = "Losses : $nLosses", color = Color.White)
            }

        }

    }
    Spacer(modifier = Modifier.size(15.dp))

}

//Color Codes
// DarkBrown - Color(89, 62, 49)
// MediumDarkBrown - Color(131, 105, 83)
// Light Brown - Color(223, 199, 167)

package isel.leic.pdm.gomoku.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import isel.leic.pdm.gomoku.ui.theme.EngineeringOrangeColor

@Composable
fun PlayerInfoContainer(
    name: String,
    trophies : Int,
    isSelf : Boolean = false,
    profileImg : Int = R.drawable.cog
) {
    val nameFormatted = name.split(" ")
    Box(
        Modifier
            .width(342.dp)
            .height(73.dp),
        contentAlignment = Alignment.CenterStart
    )
    {
        PlayerInfo(isSelf, nameFormatted, trophies)
        ImagePlaceholder(profileImg)
    }
}

@Composable
private fun PlayerInfo(
    isSelf: Boolean,
    nameFormatted: List<String>,
    trophies: Int
) {
    Row(
        Modifier
            .fillMaxWidth()
            .height(57.dp)
            .background(
                color = Color(0xFFD9D9D9),
                shape = RoundedCornerShape(size = 30.dp)
            )
            .border(
                if (isSelf) 3.dp else 0.dp,
                EngineeringOrangeColor,
                RoundedCornerShape(size = 30.dp)
            ),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    )
    {
        Spacer(modifier = Modifier.weight(25 / 10f))
        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(75 / 10f),
            verticalArrangement = Arrangement.Center
        )
        {
            Text(
                text = "${nameFormatted[0]} ${nameFormatted[1]}",
                style = TextStyle(
                    fontSize = 28.sp,
                    fontFamily = FontFamily(Font(R.font.fonts)),
                    fontWeight = FontWeight(400),
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                ),
                overflow = TextOverflow.Clip
            )
            TrophyPlaceholder(trophies)
        }
    }
}

@Composable
private fun TrophyPlaceholder(trophies: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "$trophies",
            style = TextStyle(
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.lilitaone)),
                fontWeight = FontWeight(400),
                color = Color(0xFFc09842),
            )
        )
        Image(
            modifier = Modifier
                .size(20.dp)
                .padding(2.dp),
            painter = painterResource(id = R.drawable.trophy_svgrepo_com),
            contentDescription = "trophies",
        )
    }
}

@Composable
private fun ImagePlaceholder(profileImg: Int) {
    Box(
        modifier = Modifier
            .size(73.dp)
            .background(Color.DarkGray, shape = CircleShape)
            .border(width = 3.dp, shape = CircleShape, color = Color(0xFFf49c2d)),
        contentAlignment = Alignment.Center
    )
    {
        Image(painter = painterResource(id = profileImg), contentDescription = "profile-pic")
    }

}




@Composable
@Preview
fun PlayerInfoPreview(){
    PlayerInfoContainer(name = "João Carvalho", trophies = 3700 )
}
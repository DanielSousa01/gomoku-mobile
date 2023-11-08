package isel.leic.pdm.gomoku.home.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun AboutView() {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally)
    {

        Image(modifier = Modifier.padding(vertical = 20.dp),
            painter = painterResource(id = R.drawable.gomoku_icon),
            contentDescription = "Gomoku Icon")
        Spacer(modifier = Modifier.height(20.dp))

        DevsInfo()


    }
}

@Composable
fun DevsInfo(){
    Box(modifier = Modifier
        .shadow(elevation = 4.dp, spotColor = Color(0x40000000))
        .fillMaxWidth(0.9f)
        .fillMaxHeight(0.9f)
        .background(color = Color(0xFFBA2D0B), shape = RoundedCornerShape(size = 25.dp))
    )
    {
        Column(Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally)
        {

            Text(text = "App Design" , modifier = Modifier.padding(10.dp),
                fontFamily = FontFamily(Font(R.font.fonts)),
                fontSize = 39.sp, color = Color.White
            )
            Image(modifier = Modifier
                .height(2.dp)
                .fillMaxWidth(0.8f),
                painter = painterResource(id = R.drawable.horizontal_line_svgrepo_com),
                contentDescription = "Horizontal line",
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(10.dp))

            DevsName(names = listOf("Pedro Macedo", "Guilherme Ferreira") )

            Spacer(modifier = Modifier.height(30.dp))

            Text(text = "Programmers" , modifier = Modifier.padding(10.dp),
                fontFamily = FontFamily(Font(R.font.fonts)),
                fontSize = 39.sp, color = Color.White
            )
            Image(modifier = Modifier
                .height(2.dp)
                .fillMaxWidth(0.8f),
                painter = painterResource(id = R.drawable.horizontal_line_svgrepo_com),
                contentDescription = "Horizontal line",
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(10.dp))

            DevsName(names = listOf("Pedro Macedo", "Guilherme Ferreira", "Daniel Sousa"))

            Spacer(modifier = Modifier.height(20.dp))
            
            AppInfo("2024", "V1")

        }
    }
}

@Composable
fun DevsName(names: List<String>){
    for (name in names){
        Text(text = name , modifier = Modifier.padding(5.dp),
            fontFamily = FontFamily(Font(R.font.fonts)),
            fontSize = 30.sp, color = Color.White
        )
    }

}

@Composable
fun AppInfo(year: String, version:String){
    Row(Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically){
        Text(text = year , modifier = Modifier
            .padding(10.dp),
            fontFamily = FontFamily(Font(R.font.fonts)),
            fontSize = 30.sp, color = Color.White
        )
        Spacer(modifier = Modifier.fillMaxWidth(0.70f))
        Text(text = version , modifier = Modifier
            .padding(10.dp),
            fontFamily = FontFamily(Font(R.font.fonts)),
            fontSize = 30.sp, color = Color.White
        )
    }
}


@Composable
@Preview(showBackground = true, showSystemUi = true)
fun AboutViewPreview() {
    GomokuTheme {
        AboutView()
    }
}

package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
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
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

//@Composable
//fun MenuView(navigateToBoard: () -> Unit = {}, navigateToOptions: () -> Unit = {}) {
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text(text = "Gomoku", fontSize = MaterialTheme.typography.displayLarge.fontSize)
//        Button(onClick = navigateToBoard) {
//            Text(text = "Play")
//        }
//        Button(onClick = navigateToOptions){
//            Text(text = "Options")
//        }
//    }
//}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun MenuViewPreview() {
    GomokuTheme {
        MenuView()
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuView(modifier: Modifier = Modifier) {
GomokuTheme {
    Surface(){
       Column(modifier = Modifier.fillMaxSize()) {
            Row(){
                Box (
                    Modifier
                        .padding(horizontal = 5.dp)
                        .width(227.36475.dp)
                        .height(99.34393.dp)
                    , contentAlignment = Alignment.CenterStart)
                     {

                    Box (modifier = Modifier
                        .width(218.dp)
                        .height(57.dp)
                        .background(color = Color(0xFFBA2D0B), shape = RoundedCornerShape(30.dp)),
                        contentAlignment = Alignment.Center)
                        {
                            Row(horizontalArrangement = Arrangement.SpaceBetween
                                ,verticalAlignment = Alignment.CenterVertically){
                                Column {
                                    Spacer(Modifier.width(40.dp))
                                }
                                Column(Modifier.padding(horizontal = 25.dp)) {
                                    Text(
                                        text = "João\n Carvalho",
                                        style = TextStyle(
                                            fontSize = 13.sp,
                                            fontFamily = FontFamily(Font(R.font.fonts)),
                                            fontWeight = FontWeight(400),
                                            color = Color(0xFFFFFFFF),
                                            textAlign = TextAlign.Center,
                                        )
                                    )
                                }
                                Column(modifier = Modifier
                                    .padding(horizontal = 5.dp)
                                    .height(30.dp), verticalArrangement = Arrangement.Bottom) {
                                    Text(
                                        text = "10",
                                        style = TextStyle(
                                            fontSize = 9.sp,
                                            fontFamily = FontFamily(Font(R.font.fonts)),
                                            fontWeight = FontWeight(400),
                                            color = Color(0xFFD9D9D9),
                                        )
                                    )
                                }
                                Column(modifier = Modifier
                                    .padding(horizontal = 5.dp)
                                    .height(30.dp), verticalArrangement = Arrangement.Bottom) {
                                    Text(
                                        text = "3",
                                        style = TextStyle(
                                            fontSize = 9.sp,
                                            fontFamily = FontFamily(Font(R.font.fonts)),
                                            fontWeight = FontWeight(400),
                                            color = Color(0xFFD9D9D9),
                                        )
                                    )
                                }

                            }

                    }
                    Box(modifier = Modifier
                        .size(73.dp)
                        .background(Color.DarkGray, shape = CircleShape)){}
                }
                Column {

                }
            }
           Row {

           }
           Row(modifier = Modifier.fillMaxWidth(),
               horizontalArrangement = Arrangement.Center){
            Box(
                Modifier
                    .padding(0.dp)
                    .width(325.dp)
                    .height(72.dp)
                    .background(color = Color(0xFFBA2D0B), shape = RoundedCornerShape(50.dp))
                    .shadow(
                        elevation = 2.dp, shape = RoundedCornerShape(50.dp),
                        spotColor = Color(0x40000000), ambientColor = Color(0x40000000)
                    ), contentAlignment = Alignment.Center
            ){
                Text(
                    text = "PLAY",
                    style = TextStyle(
                        fontSize = 50.sp,
                        fontFamily = FontFamily(Font(R.font.fonts)),
                        fontWeight = FontWeight(400),
                        color = Color(0xFFFCF3F3),
                    )
                )
            }
           }
       }
    }
    }
}

@Preview(widthDp = 401, heightDp = 852)
@Composable
private fun HomePagePreview() {
    MenuView(Modifier)
}

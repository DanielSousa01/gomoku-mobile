
package isel.leic.pdm.gomoku.ui.views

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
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


@Composable
fun MenuView(modifier: Modifier = Modifier) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF468C98)
    ){
        Image(painter = painterResource(id = R.drawable.menu_board_background), contentDescription = "Board Background", contentScale = ContentScale.FillBounds)
       Column(modifier = Modifier.fillMaxSize(),) {
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically){
                PlayerInfoContainer(name = "Daniel Sousa", 100)

                //Settings Button
                Button(onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF468C98)))
                {
                        Image(painter = painterResource(id = R.drawable.cog), contentDescription = "Settings button" )
                }
            }
           Spacer(modifier = Modifier.height(100.dp))
           Row(
               Modifier
                   .fillMaxWidth()
                   .padding(30.dp), horizontalArrangement = Arrangement.Center) {
                Image(painter = painterResource(id = R.drawable.board_logo), contentDescription = "Board Container",
                   contentScale =  ContentScale.Crop, // Adjust the scaling mode as needed
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(20.dp)) // Optional: Clip the image with rounded corners
                        .shadow(
                            elevation = 10.dp, // Adjust the shadow elevation as needed
                            shape = RoundedCornerShape(
                                topStart = 100.dp,
                                topEnd = 100.dp,
                                bottomStart = 150.dp,
                                bottomEnd = 95.dp
                            ), // Shape of the shadow
                            clip = false // Set to true if you want to clip the shadow to the shape
                        ))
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
                            color = Color( 0xFFFCF3F3),
                        )
                    )
                }
           }
       }
    }
}

@Preview(widthDp = 401, heightDp = 852)
@Composable
private fun HomePagePreview() {
    GomokuTheme {
        MenuView(Modifier)
    }
}
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Preview
@Composable
fun SessionSetup(){

    GomokuTheme {
        Column(Modifier.fillMaxSize(1f), verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally){
            Column(modifier = Modifier
                .background(Color(0xFFBA2D0B), RoundedCornerShape(10.dp))
                .fillMaxWidth(0.8f)
                .fillMaxHeight(0.5f)
                .border(
                    width = 3.dp,
                    color = Color(0xFFF49C2D),
                    shape = RoundedCornerShape(size = 10.dp)
                ), verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){

                Row( Modifier.fillMaxWidth(0.9f),
                    Arrangement.End,
                    Alignment.CenterVertically){
                    Image(painter = painterResource(id = R.drawable.xclosebutton),
                        contentDescription = "Close Button")
                }
                Row {
                    Text(text ="Session Setup",
                        fontSize = 30.sp, fontFamily = FontFamily(Font(R.font.fonts)),
                        color = Color.White
                    )
                }

                Column(Modifier.fillMaxSize(0.9f),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Row(
                        Modifier
                            .fillMaxHeight(0.3f)
                            .fillMaxWidth(0.8f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ){
                        Box(
                            Modifier
                                .border(
                                    width = 3.dp,
                                    color = Color(0xFFF49C2D),
                                    shape = RoundedCornerShape(size = 10.dp)
                                )
                                .weight(1 / 2f)
                                .fillMaxHeight(1f),
                            contentAlignment = Alignment.Center

                        ){
                            Text(text = "hello")
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Box(
                            Modifier
                                .border(
                                    width = 3.dp,
                                    color = Color(0xFFF49C2D),
                                    shape = RoundedCornerShape(size = 10.dp)
                                )
                                .fillMaxHeight(1f)
                                .weight(1 / 2f),
                            contentAlignment = Alignment.Center

                        ){
                            Text(text = "hello")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        Modifier
                            .fillMaxHeight(0.43f)
                            .fillMaxWidth(0.8f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ){
                        Box(
                            Modifier
                                .border(
                                    width = 3.dp,
                                    color = Color(0xFFF49C2D),
                                    shape = RoundedCornerShape(size = 10.dp)
                                )
                                .weight(1 / 2f)
                                .fillMaxHeight(1f),
                            contentAlignment = Alignment.Center

                        ){
                            Text(text = "hello")
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Box(
                            Modifier
                                .border(
                                    width = 3.dp,
                                    color = Color(0xFFF49C2D),
                                    shape = RoundedCornerShape(size = 10.dp)
                                )
                                .fillMaxHeight(1f)
                                .weight(1 / 2f),
                            contentAlignment = Alignment.Center

                        ){
                            Text(text = "hello")
                        }
                    }
                    Spacer(modifier = Modifier.height(30.dp))

                    Box(modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .fillMaxHeight(0.4f)
                        .background(Color(0xFFF49C2D), RoundedCornerShape(20.dp)),
                        contentAlignment = Alignment.Center
                    ){
                        Text(text = "Search Games", fontFamily = FontFamily(Font(R.font.fonts)),
                            fontSize = 28.sp, color = Color.White)
                    }

                }


            }
        }
    }


}
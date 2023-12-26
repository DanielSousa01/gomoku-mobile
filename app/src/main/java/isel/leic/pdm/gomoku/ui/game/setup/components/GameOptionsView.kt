package isel.leic.pdm.gomoku.ui.game.setup.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
fun GameOptionsView(/* name : String */) {

    GomokuTheme {
        Column(
            Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .border(
                        width = 3.dp,
                        color = Color(0xFFF49C2D),
                        shape = RoundedCornerShape(size = 10.dp)
                    )
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.30f)
                    .background(color = Color(0xFFBA2D0B), RoundedCornerShape(10.dp))
            )
            {

                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(1f)
                            .padding(vertical = 15.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = /*"$name" */ "Option Name",
                            fontSize = 30.sp, fontFamily = FontFamily(Font(R.font.fonts)),
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.fillMaxWidth(0.3f))
                        Image(
                            painter = painterResource(id = R.drawable.xclosebutton),
                            contentDescription = "Board Options Close Button"
                        )
                    }

                    Spacer(modifier = Modifier.fillMaxHeight(0.1f))

                    Box(
                        modifier = Modifier
                            .background(Color(0xFF3D3C3C), RoundedCornerShape(10.dp))
                            .fillMaxWidth(0.92f)
                            .fillMaxHeight(0.8f)
                    ) {
                        Row(
                            Modifier
                                .fillMaxSize(1f)
                                .padding(horizontal = 15.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OptionContainer(name = "FRSTL")
                            OptionContainer(name = "RANJO")
                            OptionContainer(name = "CARO")
                        }
                    }
                }

            }

        }
    }
}


@Composable
fun RowScope.OptionContainer(name: String) {

    Box(
        modifier = Modifier
            .background(Color(0xFFD9D9D9), RoundedCornerShape(10.dp))
            .fillMaxWidth(0.28f)
            .fillMaxHeight(0.7f)
            .weight(1f),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = name,
            fontSize = 25.sp, fontFamily = FontFamily(Font(R.font.fonts)),
        )
    }

}

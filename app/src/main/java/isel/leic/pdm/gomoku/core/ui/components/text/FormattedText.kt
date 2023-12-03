package isel.leic.pdm.gomoku.core.ui.components.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R

@Composable
fun FormattedText(
    modifier : Modifier = Modifier,
    text : String = "",
    fontSize : TextUnit = 30.sp,
    family: FontFamily = FontFamily(Font(R.font.fonts)),
    fontWeight : FontWeight = FontWeight(400),
    color : Color = Color.White
){
    Text(
        text,
        modifier,
        style = TextStyle(
            fontFamily = family,
            fontSize = fontSize,
            fontWeight = fontWeight,
            color = color
        )
    )
}
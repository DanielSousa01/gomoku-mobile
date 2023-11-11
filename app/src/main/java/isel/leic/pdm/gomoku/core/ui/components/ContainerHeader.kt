package isel.leic.pdm.gomoku.core.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R

@Composable
fun ContainerHeader(
    modifier : Modifier = Modifier,
    text : String,
    size : TextUnit = 30.sp,
    family: FontFamily,
    color : Color = Color.White
){
    Row {
        Text(
            text = text,
            fontSize = size, fontFamily = family,
            color = color
        )
    }
}
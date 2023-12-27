package isel.leic.pdm.gomoku.ui.app.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
fun ContainerHeader(
    modifier: Modifier = Modifier,
    text: String,
    size: TextUnit = 30.sp,
    family: FontFamily,
    color: Color = Color.White
) {
    Row(modifier = modifier) {
        Text(
            text = text,
            fontSize = size, fontFamily = family,
            color = color
        )
    }
}
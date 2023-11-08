package isel.leic.pdm.gomoku.core.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
fun LabeledButton(
    modifier: Modifier = Modifier,
    text : String,
    textSize : TextUnit = 30.sp,
    family: FontFamily,
    textColor : Color = Color.White,
    buttonColors: ButtonColors = ButtonDefaults.buttonColors(),
    onClick : () -> Unit){
    Button(
        modifier = modifier,
        colors = buttonColors,
        onClick = onClick
    ) {
        Text(
            text = text,
            fontSize = textSize,
            fontFamily = family,
            color = textColor
        )
    }
}
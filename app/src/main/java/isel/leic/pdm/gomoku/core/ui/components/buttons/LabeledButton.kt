package isel.leic.pdm.gomoku.core.ui.components.buttons

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.components.text.FormattedText
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun LabeledButton(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    text : String = "",
    fontSize : TextUnit = 50.sp,
    family: FontFamily = FontFamily(Font(R.font.fonts)),
    fontWeight: FontWeight = FontWeight(400),
    textColor : Color = Color.White,
    buttonColors: ButtonColors = ButtonDefaults.buttonColors(),
    onClick : () -> Unit){
    Button(
        modifier = modifier,
        enabled = enabled,
        colors = buttonColors,
        onClick = onClick
    ) {
        FormattedText(
            text = text,
            fontSize = fontSize,
            family = family,
            fontWeight = fontWeight,
            color = textColor
        )
    }
}

@Preview
@Composable
fun LabeledButtonPreview() {
    GomokuTheme {
        LabeledButton(
            text = "Play",
            onClick = {}
        )
    }
}
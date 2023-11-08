package isel.leic.pdm.gomoku.game.setup.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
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
import isel.leic.pdm.gomoku.core.ui.components.CloseButton
import isel.leic.pdm.gomoku.core.ui.components.ContainerHeader
import isel.leic.pdm.gomoku.core.ui.components.LabeledButton
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

val testOptions = listOf<String>("variant", "Openings", "BoardSize", "TurnTime")
@Composable
fun GameSetupContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color(0xFFBA2D0B), RoundedCornerShape(10.dp))
            .border(
                width = 3.dp,
                color = Color(0xFFF49C2D),
                shape = RoundedCornerShape(size = 10.dp)
            ),
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CloseButton()

        ContainerHeader(
           text = "Session Setup",
           size = 40.sp,
           family = FontFamily(Font(R.font.fonts))
        )

        OptionsContainer(testOptions)

        LabeledButton(
            modifier = Modifier.
            fillMaxWidth(0.8f),
            text = "Play" ,
            family = FontFamily(Font(R.font.fonts)),
            textSize = 30.sp,
            textColor = Color.White,
            buttonColors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.onSurface,
            ),
            onClick = {}
        )
    }
}

@Preview
@Composable
fun GameSetupContentPreview() {
    GomokuTheme {
        GameSetupContent()
    }
}

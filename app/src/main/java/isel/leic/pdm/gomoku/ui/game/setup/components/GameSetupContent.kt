package isel.leic.pdm.gomoku.ui.game.setup.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.GameOption
import isel.leic.pdm.gomoku.ui.app.components.ContainerHeader
import isel.leic.pdm.gomoku.ui.app.components.buttons.CloseButton
import isel.leic.pdm.gomoku.ui.app.components.buttons.LabeledButton
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun GameSetupContent(modifier: Modifier = Modifier, options: List<GameOption>) {
    Column(
        modifier = modifier
            .background(Color(0xFFBA2D0B), RoundedCornerShape(10.dp))
            .border(
                width = 3.dp,
                color = Color(0xFFF49C2D),
                shape = RoundedCornerShape(size = 10.dp)
            ),
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.Top),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CloseButton(modifier = Modifier.weight(0.25f / 7f))

        ContainerHeader(
            modifier = Modifier.weight(1 / 7f),
            text = "Session Setup",
            size = 40.sp,
            family = FontFamily(Font(R.font.fonts))
        )

        OptionsContainer(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .weight(1 / 7f),
            options = options
        )

        LabeledButton(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .weight(0.25f / 7f)
                .padding(30.dp),
            text = "Play",
            family = FontFamily(Font(R.font.fonts)),
            fontSize = 30.sp,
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
        GameSetupContent(
            options = listOf(
                GameOption("Option 1", listOf("1", "2", "3")),
                GameOption("Option 2", listOf("1", "2", "3")),
                GameOption("Option 3", listOf("1", "2", "3")),
                GameOption("Option 4", listOf("1", "2", "3")),
            )
        )
    }
}

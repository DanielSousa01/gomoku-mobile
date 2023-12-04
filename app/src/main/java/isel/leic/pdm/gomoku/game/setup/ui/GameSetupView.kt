package isel.leic.pdm.gomoku.game.setup.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.core.model.GameOption
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun GameSetupView(options: List<GameOption>) {
    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        GameSetupContent(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.6f),
            options = options
        )
    }
}

@Preview
@Composable
fun GameSetupViewPreview() {
    GomokuTheme {
        GameSetupView(
            options = listOf(
                GameOption("Option 1", listOf("1", "2", "3")),
                GameOption("Option 2", listOf("1", "2", "3")),
                GameOption("Option 3", listOf("1", "2", "3")),
                GameOption("Option 4", listOf("1", "2", "3")),
            )
        )
    }
}
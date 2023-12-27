package isel.leic.pdm.gomoku.ui.game.setup.components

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
import isel.leic.pdm.gomoku.domain.game.GameRules
import isel.leic.pdm.gomoku.domain.game.JoinGame
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun GameSetupView(
    options: GameRules,
    onPlay: (JoinGame) -> Unit
) {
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
            options = options,
            onPlay = onPlay
        )
    }
}

@Preview
@Composable
fun GameSetupViewPreview() {
    GomokuTheme {
        GameSetupView(
            options = GameRules(
                variants = listOf("1", "2", "3"),
                openings = listOf("1", "2", "3"),
                boardSizes = listOf(1, 2, 3),
                timeLimits = listOf(1, 2, 3)
            ),
        ) {}
    }
}
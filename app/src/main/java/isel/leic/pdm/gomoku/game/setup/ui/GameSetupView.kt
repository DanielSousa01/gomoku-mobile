package isel.leic.pdm.gomoku.game.setup.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.core.model.GameOption
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.game.setup.GameSetupViewModel

@Composable
fun SessionView(
    gameOptions: List<GameOption>,
    onSearch : () -> Unit = {},
) {
    Box(modifier = Modifier.fillMaxSize()
        .background(color = MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center){
        GameSetupContainer(gameOptions)
    }
}

@Preview
@Composable
fun SessionViewPreview() {
    val mockViewModel = GameSetupViewModel()
    GomokuTheme {
        SessionView(mockViewModel.gameOptions)
    }
}
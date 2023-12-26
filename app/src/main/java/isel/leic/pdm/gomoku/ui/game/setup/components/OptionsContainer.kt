package isel.leic.pdm.gomoku.ui.game.setup.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.GameOption
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun OptionsContainer(modifier: Modifier = Modifier, options: List<GameOption>) {
    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Adaptive(minSize = 128.dp),
        horizontalArrangement =
        Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.Top)
    ) {
        items(options.size) { option ->
            OptionItem(option = options[option], image = R.drawable.cog)
        }
    }
}

@Preview
@Composable
fun OptionsContainerPreview() {
    GomokuTheme {
        OptionsContainer(
            options = listOf(
                GameOption("Option 1", listOf("1", "2", "3")),
                GameOption("Option 2", listOf("1", "2", "3")),
                GameOption("Option 3", listOf("1", "2", "3")),
                GameOption("Option 4", listOf("1", "2", "3")),
            )
        )
    }
}

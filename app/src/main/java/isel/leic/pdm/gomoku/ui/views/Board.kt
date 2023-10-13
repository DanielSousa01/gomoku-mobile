package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.utils.UIConfig

@Composable
fun BoardView(boardSize: Int = UIConfig.board_size) {

    GomokuTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .fillMaxHeight(0.52f),
                    contentAlignment = Alignment.Center
                ) {
                    // Display grid
                    BoardGrid(boardSize)
                }
            }
        }
    }
}

@Composable
fun BoardGrid(boardSize: Int) {
    val intersectionImage = painterResource(id = R.drawable.intersection)

    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        repeat(boardSize) { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
            ) {
                repeat(boardSize) { col ->
                    Box(
                        modifier = Modifier
                            .clickable(
                                interactionSource = MutableInteractionSource(),
                                indication = rememberRipple(radius = 100.dp)
                            ) { }
                            .background(MaterialTheme.colorScheme.surface)
                            .weight(1f)
                    ) {
                        Image(
                            modifier = Modifier.rotate(0f),
                            painter = intersectionImage,
                            contentDescription = "grid intersection"
                        )
                    }
                }
            }
        }
    }
}


@Composable
@Preview
fun BoardViewPreview() {
    BoardView()
}

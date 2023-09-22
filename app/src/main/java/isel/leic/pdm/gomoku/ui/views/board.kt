package isel.leic.pdm.gomoku.ui.views

import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.AbsoluteRoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.ScreenRes
import isel.leic.pdm.gomoku.ui.UIConfig
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import kotlin.math.sqrt


@Composable
fun BoardView(metrics: ScreenRes, boardSize: Int = UIConfig.BOARD_SIZE) {
    val cellSize = UIConfig.getCellSize(metrics)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.57f),
            contentAlignment = Alignment.Center
        ) {
            // Display grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(boardSize),
                horizontalArrangement = Arrangement.Center
            ) {
                items(boardSize * boardSize) {
                    BoardCell((it / boardSize) % boardSize, it % boardSize, cellSize.dp)
                }
            }
        }
    }
}

@Composable
fun BoardCell(row: Int, col: Int, cellSize: Dp) {
    val image = "" // Fetch correct image to render [ corner / normal cells]
    Box(
        modifier = Modifier
            .clickable { Log.v("GOMOKU", "Got clicked!!!!!!!!!!!1")}
            //.border(2.dp, MaterialTheme.colorScheme.onSurface)
            .requiredSize(cellSize)
            //.weight(1f)
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Image(
            modifier = Modifier.rotate(0f),
            painter = painterResource(id = R.drawable.intersection),
            contentDescription = "grid intersection"
        )
    }
}

@Composable
@Preview
fun BoardViewPreview(){
    GomokuTheme { BoardView(ScreenRes(1080,2220)) }
}

package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.ui.ScreenRes
import isel.leic.pdm.gomoku.ui.UIConfig
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme


@Composable
fun BoardView(metrics: ScreenRes, boardSize: Int = UIConfig.BOARD_SIZE) {
    val cellSize = UIConfig.getCellSize(metrics)
    Box(modifier = Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.57f)) {

            // Display grid
            LazyVerticalGrid(
                modifier = Modifier.border(4.dp, Color.Black),
                columns = GridCells.Fixed(boardSize),
                horizontalArrangement = Arrangement.Center
            ) {
                items(boardSize * boardSize) {
                    BoardCell((it / boardSize) % boardSize, it % boardSize, cellSize.dp)
                }
            }

            // Playable position grid
            LazyHorizontalGrid(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(cellSize.dp / 2),
                rows = GridCells.Fixed(boardSize - 1),
            ){
                items((boardSize- 1) * (boardSize-1)){
                    PlaySpot(radius = cellSize / 2, cellSize = cellSize.dp)
                }
            }
        }
    }
}

@Composable
fun BoardCell(row: Int, col: Int, cellSize: Dp) {
    Box(
        modifier = Modifier
            .border(2.dp, MaterialTheme.colorScheme.onSurface)
            .size(cellSize)

            //.weight(1f)
            .background(MaterialTheme.colorScheme.surface)
    ) {
        //Text("($row, $col)")
    }
}

@Composable
fun PlaySpot(radius : Float, cellSize: Dp){
    val theme = Color(0xff95653c)
    Canvas(modifier = Modifier
        .requiredSize(cellSize / 2)
        .border(0.5.dp, Color.Black)
        .padding(horizontal = cellSize * 2)
    ){ /*drawCircle(theme, radius)*/ }
}

@Composable
@Preview
fun BoardViewPreview(){
    GomokuTheme { BoardView(ScreenRes(1080,2220)) }
}

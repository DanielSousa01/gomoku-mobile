package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.ui.ScreenRes
import isel.leic.pdm.gomoku.ui.UIConfig


@Composable
fun boardView(metrics: ScreenRes, boardSize: Int = UIConfig.BOARD_SIZE) {
    Box(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.onSurface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            repeat(boardSize) { colIdx ->
                Row {
                    repeat(boardSize) { rowIdx ->
                        this@Row.boardCell(row = rowIdx, col = colIdx, metrics)
                    }
                }
            }
        }
    }
}

@Composable
fun RowScope.boardCell(row: Int, col: Int, screenRes: ScreenRes) {
    Box(
        modifier = Modifier
            .border(2.dp, Color.Black)
            .size(UIConfig.getCellSize(screenRes).dp)
            .weight(1f)
            .background(MaterialTheme.colorScheme.background)
    ) {
    }
}

//@Composable
//@Preview
//fun boardViewPreview(){
//    GomokuTheme {
//        boardView()
//    }
//}

/*

@Composable
fun Board(boardSize : Int = UIConfig.BOARD_SIZE){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.5f)
        ) {
            for (i in 1..boardSize) {
                LazyColumn(modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)){
                    for (i in 1..boardSize) {
                        Box(modifier = Modifier.fillMaxWidth().weight(1f).border(3.dp, Color.Black)) {

                        }
                    }
                }
            }
        }

    }
}

@Composable
@Preview
fun BoardPreview(){
    Board()
}*/


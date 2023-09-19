package com.isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.isel.leic.pdm.gomoku.ui.UIConfig
import com.isel.leic.pdm.gomoku.ui.theme.GomokuTheme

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


@Composable
fun BoardView(boardSize : Int  = UIConfig.BOARD_SIZE) {
    Box(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.onSurface),
        contentAlignment = Alignment.Center
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            items(boardSize) { colIdx ->
                LazyRow {
                    items(boardSize) { rowIdx ->
                        BoardCell(row = rowIdx, col = colIdx)
                    }
                }
            }
        }
    }
}


@Composable
fun BoardCell(row: Int, col: Int) {
    Box(
        modifier = Modifier
            .border(2.dp, Color.Black)
            .size(30.dp)
            .background(MaterialTheme.colorScheme.background)
    ) {
    }
}

@Composable
@Preview
fun boardViewPreview(){
    GomokuTheme {
        BoardView()
    }
}


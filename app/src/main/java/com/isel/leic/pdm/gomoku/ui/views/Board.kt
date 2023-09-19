package com.isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.isel.leic.pdm.gomoku.ui.UIConfig

@Composable
fun Board(boardSize : Int = UIConfig.BOARD_SIZE){
    Box{
        for(i in 1..boardSize){
            Column(
                modifier = Modifier.weight(1f)
            ) {

            }
        }
    }
}
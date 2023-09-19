package com.isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview

import com.isel.leic.pdm.gomoku.BoardActivity
import com.isel.leic.pdm.gomoku.MenuActivity


@Composable
fun menuView(menuActivity: MenuActivity) {
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        Text(text = "Gomoku", fontSize = MaterialTheme.typography.displayLarge.fontSize)
        Button(onClick = { BoardActivity.navigate(menuActivity) }) {
            Text(text = "Play")
        }
    }
}
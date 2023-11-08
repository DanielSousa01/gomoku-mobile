package isel.leic.pdm.gomoku.home.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun AboutView() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Gomoku",
            fontSize = MaterialTheme.typography.displayLarge.fontSize,
            color = Color.Black)

        Text(text = "Version: 1.0",
            fontSize = MaterialTheme.typography.displaySmall.fontSize,
            color = Color.Black)
    }

    Column(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Made by: ",
            fontSize = MaterialTheme.typography.displaySmall.fontSize,
            color = Color.Black)
        Text(text = "...", color = Color.Black)
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun AboutViewPreview() {
    GomokuTheme {
        AboutView()
    }
}
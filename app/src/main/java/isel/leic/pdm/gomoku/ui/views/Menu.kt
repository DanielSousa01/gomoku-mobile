package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import isel.leic.pdm.gomoku.ui.activities.About
import isel.leic.pdm.gomoku.ui.activities.Board
import isel.leic.pdm.gomoku.ui.activities.Menu
import isel.leic.pdm.gomoku.ui.activities.Options
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun MenuView(menuActivity: Menu) {
    GomokuTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {

                Text(text = "Gomoku", fontSize = MaterialTheme.typography.displayLarge.fontSize)
                Button(onClick = { Board.navigate(menuActivity) }) {
                    Text(text = "Play")
                }

                Button(onClick = { Options.navigate(menuActivity) }) {
                    Text(text = "Options")
                }

                Button(onClick = { About.navigate(menuActivity) }) {
                    Text(text = "About")
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun MenuViewPreview() {
    MenuView(Menu())
}
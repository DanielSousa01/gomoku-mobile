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
import isel.leic.pdm.gomoku.activities.AboutActivity
import isel.leic.pdm.gomoku.activities.BoardActivity
import isel.leic.pdm.gomoku.activities.MenuActivity
import isel.leic.pdm.gomoku.activities.OptionsActivity
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun MenuView(menuActivity: MenuActivity) {
    GomokuTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {

                Text(text = "Gomoku", fontSize = MaterialTheme.typography.displayLarge.fontSize)
                Button(onClick = { BoardActivity.navigate(menuActivity) }) {
                    Text(text = "Play")
                }

                Button(onClick = { OptionsActivity.navigate(menuActivity) }) {
                    Text(text = "Options")
                }

                Button(onClick = { AboutActivity.navigate(menuActivity) }) {
                    Text(text = "About")
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun MenuViewPreview() {
    MenuView(MenuActivity())
}
package isel.leic.pdm.gomoku.ui.home.components.options

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.ui.UiUtils
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun SettingsView() {
    var expanded by remember { mutableStateOf(false) }

    GomokuTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.DarkGray), Arrangement.Top, Alignment.CenterHorizontally
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Text(text = "Options", fontSize = 30.sp, color = Color.White)
                }

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Board Size", fontSize = 20.sp, color = Color.White)
                    IconButton(onClick = {
                        expanded = !expanded
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "More", tint = Color.White
                        )
                    }

                    DropdownMenu(modifier = Modifier.border(2.dp, Color.DarkGray),
                        expanded = expanded, onDismissRequest = { expanded = false }) {
                        DropdownMenuItem(
                            text = { Text(text = "Size = 15") },
                            enabled = UiUtils.UIConfig.board_size != 15,
                            onClick = {
                                UiUtils.UIConfig.board_size = 15
                                expanded = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(text = "Size = 19") },
                            enabled = UiUtils.UIConfig.board_size != 19,
                            onClick = {
                                UiUtils.UIConfig.board_size = 19
                                expanded = false
                            }
                        )
                    }
                }
            }
        }
    }
}


@Composable
@Preview(showBackground = true, showSystemUi = true)
fun OptionsViewPreview() {
    SettingsView()
}
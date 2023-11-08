package isel.leic.pdm.gomoku.game.setup.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun OptionsContainer(options : List<String>){
    Row(
        Modifier
            .fillMaxHeight(0.3f)
            .fillMaxWidth(0.8f),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Box(
            Modifier
                .border(
                    width = 3.dp,
                    color = Color(0xFFF49C2D),
                    shape = RoundedCornerShape(size = 10.dp)
                )
                .weight(1 / 2f)
                .fillMaxHeight(1f),
            contentAlignment = Alignment.Center

        ) {
            Text(text = "hello")
        }

        Spacer(modifier = Modifier.width(10.dp))

        Box(
            Modifier
                .border(
                    width = 3.dp,
                    color = Color(0xFFF49C2D),
                    shape = RoundedCornerShape(size = 10.dp)
                )
                .fillMaxHeight(1f)
                .weight(1 / 2f),
            contentAlignment = Alignment.Center

        ) {
            Text(text = "hello")
        }
    }
}
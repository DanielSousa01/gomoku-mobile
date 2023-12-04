package isel.leic.pdm.gomoku.core.ui.components.buttons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R

@Composable
fun CloseButton(modifier: Modifier = Modifier) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(15.dp),
        Arrangement.End,
        Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.xclosebutton),
            contentDescription = "Close Button"
        )
    }
}
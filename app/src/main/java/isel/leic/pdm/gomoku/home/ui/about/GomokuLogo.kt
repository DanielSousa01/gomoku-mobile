package isel.leic.pdm.gomoku.home.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R

@Composable
fun ColumnScope.GomokuLogo(modifier: Modifier = Modifier){
    Image(
        modifier = modifier
            .clip(CircleShape)
            .padding(20.dp)
            .weight(1.5f / 5f),
        painter = painterResource(id = R.drawable.gomoku_logo_icon),
        contentScale = ContentScale.Crop,
        contentDescription = "Gomoku Icon"
    )
}
package isel.leic.pdm.gomoku.home.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R

@Composable
fun HomeLogo(){
    Row(
        Modifier
            .fillMaxWidth()
            .padding(30.dp), horizontalArrangement = Arrangement.Center
    ) {
        Image(
            modifier = Modifier
                .clip(shape = RoundedCornerShape(20.dp))
                .shadow(
                    elevation = 10.dp,
                    shape = RoundedCornerShape(
                        topStart = 100.dp,
                        topEnd = 100.dp,
                        bottomStart = 150.dp,
                        bottomEnd = 95.dp
                    ),
                    clip = false
                ),
            painter = painterResource(id = R.drawable.board_logo),
            contentDescription = "Board Logo",
            contentScale = ContentScale.Crop
        )
    }
}
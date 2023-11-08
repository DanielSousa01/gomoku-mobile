package isel.leic.pdm.gomoku.core.ui.components.playerInfoContainer

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.ui.Utils


@Composable
internal fun ImagePlaceholder(profileImg: Int, rank : Int = 1) {
    Box(
        modifier = Modifier
            .size(73.dp)
            .background(MaterialTheme.colorScheme.secondary, shape = CircleShape)
            .border(width = 3.dp, shape = CircleShape, color = Utils.getRankColor(rank)),
        contentAlignment = Alignment.Center
    )
    {
        Image(painter = painterResource(id = profileImg), contentDescription = "profile-pic")
    }

}
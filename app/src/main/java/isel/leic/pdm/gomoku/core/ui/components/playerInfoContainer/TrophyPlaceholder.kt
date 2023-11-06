package isel.leic.pdm.gomoku.core.ui.components.playerInfoContainer

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R


@Composable
internal fun TrophyPlaceholder(trophies: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "$trophies",
            style = TextStyle(
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.lilitaone)),
                fontWeight = FontWeight(400),
                color = MaterialTheme.colorScheme.onSurface,
            )
        )
        Image(
            modifier = Modifier
                .size(20.dp)
                .padding(2.dp),
            painter = painterResource(id = R.drawable.trophy_icon),
            contentDescription = "trophies",
        )
    }
}
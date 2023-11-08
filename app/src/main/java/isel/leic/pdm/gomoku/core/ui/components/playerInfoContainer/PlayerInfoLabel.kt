package isel.leic.pdm.gomoku.core.ui.components.playerInfoContainer

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R


@Composable
internal fun PlayerInfoLabel(
    isSelf: Boolean,
    nameFormatted: List<String>,
    trophies: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(57.dp)
            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(size = 30.dp))
            .border(
                width = if (isSelf) 3.dp else 0.dp,
                MaterialTheme.colorScheme.surface,
                RoundedCornerShape(size = 30.dp)
            ),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    )
    {
        Spacer(modifier = Modifier.weight(25 / 10f))
        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(75 / 10f),
            verticalArrangement = Arrangement.Center
        )
        {
            Text(
                text = "${nameFormatted[0]} ${nameFormatted[1]}",
                style = TextStyle(
                    fontSize = 28.sp,
                    fontFamily = FontFamily(Font(R.font.fonts)),
                    fontWeight = FontWeight(400),
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center,
                ),
                overflow = TextOverflow.Clip
            )
            TrophyPlaceholder(trophies)
        }
    }
}
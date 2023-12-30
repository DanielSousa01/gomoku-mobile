package isel.leic.pdm.gomoku.ui.app.components.playerInfo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme


@Composable
internal fun PlayerInfoLabel(
    modifier: Modifier = Modifier,
    isSelf: Boolean,
    name: String,
    trophies: Int? = null
) {
    Row(
        modifier = modifier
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 75.dp),
            verticalArrangement = Arrangement.Center
        )
        {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = name,
                style = TextStyle(
                    fontSize = 20.sp,
                    fontFamily = FontFamily(Font(R.font.fonts)),
                    fontWeight = FontWeight(400),
                    color = Color.Black,
                    textAlign = TextAlign.Start,
                ),
                overflow = TextOverflow.Clip
            )
            if (trophies != null)
                TrophyPlaceholder(trophies)
        }
    }
}

@Preview
@Composable
private fun PlayerInfoLabelPreview() {
    GomokuTheme {
        PlayerInfoLabel(
            isSelf = true,
            name = "Daniel The Goat",
            trophies = 0
        )

    }
}
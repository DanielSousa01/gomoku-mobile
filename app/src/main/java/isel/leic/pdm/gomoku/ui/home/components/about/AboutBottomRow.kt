package isel.leic.pdm.gomoku.ui.home.components.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme


@Composable
fun AboutBottomRow(year: String, version: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    )
    {
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            text = year,
            fontFamily = FontFamily(Font(R.font.fonts)),
            fontSize = 20.sp,
            textAlign = TextAlign.Start,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            text = version,
            fontFamily = FontFamily(Font(R.font.fonts)),
            fontSize = 20.sp,
            textAlign = TextAlign.End,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview
@Composable
fun AboutBottomRowPreview() {
    GomokuTheme {
        AboutBottomRow(year = "2024", version = "1.0.0")
    }
}
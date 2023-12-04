package isel.leic.pdm.gomoku.home.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.home.about.DevInfoModel


@Composable
fun AboutSection(
    title: String,
    devsNames: List<DevInfoModel>,
    onSendEmail: (String) -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterVertically)
    ) {
        Text(
            modifier = Modifier.padding(vertical = 10.dp),
            text = title,
            color = MaterialTheme.colorScheme.onSurface,
            fontFamily = FontFamily(Font(R.font.fonts)),
            textAlign = TextAlign.Center,
            softWrap = true,
            fontSize = 30.sp
        )

        Image(
            modifier = Modifier
                .height(2.dp)
                .fillMaxWidth(0.8f),
            painter = painterResource(id = R.drawable.horizontal_line_svgrepo_com),
            contentDescription = "Horizontal line",
            contentScale = ContentScale.Crop
        )
        devsNames.forEach { devInfo ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(15.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier.padding(2.dp),
                    text = devInfo.name,
                    fontFamily = FontFamily(Font(R.font.fonts)),
                    fontSize = 26.sp, color = Color.White
                )
                Icon(
                    imageVector = Icons.Rounded.Mail,
                    contentDescription = "Email",
                    tint = Color.White,
                    modifier = Modifier.clickable {
                        onSendEmail(devInfo.email)
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun AboutSectionPreview() {
    GomokuTheme {
        AboutSection(
            title = "Test",
            devsNames = listOf(
                DevInfoModel("João Silva", "")
            )
        )
    }
}
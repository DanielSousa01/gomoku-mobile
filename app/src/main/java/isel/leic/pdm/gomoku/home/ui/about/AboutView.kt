package isel.leic.pdm.gomoku.home.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import java.nio.file.WatchEvent

@Composable
fun AboutView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.7f)
                .padding(20.dp)
                .weight(1.5f / 5f),
            painter = painterResource(id = R.drawable.gomoku_logo_icon),
            contentScale = ContentScale.FillBounds,
            contentDescription = "Gomoku Icon"
        )

        AboutContainer(
            modifier = Modifier
                .fillMaxHeight(0.9f)
                .fillMaxWidth(0.85f)
                .weight(3.25f / 5f),
            designers = AppConfig.DESIGNERS,
            programmers = listOf("Daniel", "João", "Ricardo"),
            apiVersion = "1.0.0"
        )

        Spacer(modifier = Modifier.fillMaxHeight().weight(0.25f/5f))
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = false)
fun AboutViewPreview() {
    GomokuTheme {
        AboutView()
    }
}
package isel.leic.pdm.gomoku.home.ui.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.home.about.AboutModel

const val AboutViewTag = "About View Tag"

@Composable
fun AboutView(
    about: AboutModel,
    fetchAbout: () -> Unit = {},
    onSendEmail: (String) -> Unit = {}
) {

    LaunchedEffect(key1 = Unit) {
        fetchAbout()
    }

    Column(
        modifier = Modifier
            .testTag(AboutViewTag)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GomokuLogo()

        AboutContainer(
            modifier = Modifier
                .fillMaxHeight(0.9f)
                .fillMaxWidth(0.85f)
                .weight(3.25f / 5f),
            about = about,
            onSendEmail = onSendEmail
        )

        Spacer(
            modifier = Modifier
                .fillMaxHeight()
                .weight(0.15f / 5f)
        )
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = false)
fun AboutViewPreview() {
    GomokuTheme {
        AboutView(
            about = AboutModel(
                version = "1.0.0",
                authors = AppConfig.APP_DEVS,
            )
        )
    }
}
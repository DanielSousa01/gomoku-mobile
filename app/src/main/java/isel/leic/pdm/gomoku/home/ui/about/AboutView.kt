package isel.leic.pdm.gomoku.home.ui.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.home.about.AboutModel
import isel.leic.pdm.gomoku.domain.home.about.DevInfoModel

const val AboutViewTag = "About View Tag"
@Composable
fun AboutView(
    about: AboutModel
) {

    Column(
        modifier = Modifier
            .testTag(AboutViewTag)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        GomokuLogo()

//      TODO: add email redirect
        AboutContainer(
            modifier = Modifier
                .fillMaxHeight(0.9f)
                .fillMaxWidth(0.85f)
                .weight(3.25f / 5f),
            appDevelopers = AppConfig.DEVELOPERS,
            programmers = about.authors,
            apiVersion = about.version,
        )

        Spacer(modifier = Modifier
            .fillMaxHeight()
            .weight(0.25f / 5f))
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = false)
fun AboutViewPreview() {
    GomokuTheme {
        AboutView(
            about = AboutModel(
                version = "1.0.0",
                authors = listOf(DevInfoModel("João Silva", "")),
            )
        )
    }
}
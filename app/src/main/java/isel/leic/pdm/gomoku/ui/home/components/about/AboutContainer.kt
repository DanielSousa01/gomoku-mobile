package isel.leic.pdm.gomoku.ui.home.components.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.domain.home.about.About
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun AboutContainer(
    modifier: Modifier = Modifier,
    about: About,
    onSendEmail: (String) -> Unit = {}
) {
    Column(
        modifier
            .fillMaxHeight(0.9f)
            .fillMaxWidth()
            .shadow(elevation = 4.dp, spotColor = Color(0x40000000))
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(size = 25.dp)
            )
            .clip(RoundedCornerShape(size = 25.dp))
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        AboutSection("App Developers", AppConfig.APP_DEVS, onSendEmail)

        AboutBottomRow("2024", AppConfig.APP_VERSION)

        Spacer(modifier = Modifier.height(20.dp))

        AboutSection("API Developers", about.authors, onSendEmail)

        Spacer(modifier = Modifier.height(20.dp))

        AboutBottomRow("2024", about.version)
    }
}

@Preview
@Composable
fun AboutContainerPreview() {
    GomokuTheme {
        AboutContainer(
            about = About(
                version = "1.0.0",
                authors = AppConfig.APP_DEVS,
            ),
        )
    }
}

package isel.leic.pdm.gomoku.ui.app.features

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.ui.app.components.text.FormattedText
import isel.leic.pdm.gomoku.ui.home.components.landing.LandingView
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

@Composable
fun AppErrorScreen(
    title: String = "",
    message: String = "",
    onRetry: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0f, 0f, 0f, 0.7f))
            .blur(1000.dp)
    ) {
        AlertDialog(
            icon = { },
            onDismissRequest = onRetry,
            title = {
                FormattedText(
                    text = title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                FormattedText(
                    text = message,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal

                )
            },
            confirmButton = {
                FormattedText(
                    text = "Retry",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        onRetry()
                    }
                )
            },
            dismissButton = {
                FormattedText(
                    text = "Back",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        onBack()
                    }
                )
            }
        )
    }
}


@Preview
@Composable
fun AppErrorPreview() {
    GomokuTheme {

        LandingView()
        AppErrorScreen(
            title = "Error",
            message = "Something went wrong",
            onRetry = {}
        )

    }
}
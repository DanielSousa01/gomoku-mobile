import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.ui.components.LabeledButton
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.home.ui.home.HomeLogo
import isel.leic.pdm.gomoku.home.ui.home.HomeTopBar


@Composable
fun HomeContent(
    name : String = "",
    trophies : Int = 0,
    profileImg : Int = R.drawable.cog,
    onPlay : () -> Unit = {}, onSettings : () -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(5.dp),
        verticalArrangement = Arrangement.spacedBy(100.dp, Alignment.Top),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        HomeTopBar(name, trophies, profileImg, onSettings)

        HomeLogo()

        LabeledButton (
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(72.dp)
                .clip(shape = RoundedCornerShape(50.dp))
                .shadow(
                    elevation = 2.dp, shape = RoundedCornerShape(50.dp),
                    spotColor = Color(0x40000000), ambientColor = Color(0x40000000)
                ),
            text = "PLAY",
            fontSize = 50.sp,
            family = FontFamily(Font(R.font.fonts)),
            fontWeight = FontWeight(400),
            textColor = Color(0xFFFCF3F3),
            buttonColors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA2D0B)),
            onClick = onPlay
        )
    }
}

@Preview
@Composable
fun HomeContentPreview() {
    GomokuTheme {
        HomeContent()
    }
}


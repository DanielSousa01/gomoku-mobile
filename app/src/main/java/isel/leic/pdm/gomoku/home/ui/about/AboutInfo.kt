package isel.leic.pdm.gomoku.home.ui.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun AboutContainer(
    modifier : Modifier = Modifier,
    designers : List<String>,
    programmers : List<String>,
    apiVersion : String)
{
    Box(modifier = modifier
        .shadow(elevation = 4.dp, spotColor = Color(0x40000000))
        .fillMaxSize()
        .background(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(size = 25.dp)
        ),
        contentAlignment = Alignment.Center
    )
    {
        Column(
            Modifier
                .fillMaxHeight(0.9f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally)
        {

            AboutSection("App Design", designers)

            Spacer(modifier = Modifier.height(30.dp))

            AboutSection("API Development", programmers)

            Spacer(modifier = Modifier.height(20.dp))

            AboutBottomRow("2024", apiVersion)

        }
    }
}


@Preview
@Composable
fun AboutInfoPreview(){
    GomokuTheme {
        AboutContainer(
            designers = listOf("Pedro", "Daniel", "Guilherme"),
            programmers = listOf("Daniel", "Guilherme", "Pedro"),
            apiVersion = "V1.0.0" )
    }
}
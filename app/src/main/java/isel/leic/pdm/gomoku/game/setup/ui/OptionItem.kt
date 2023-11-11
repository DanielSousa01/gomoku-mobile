package isel.leic.pdm.gomoku.game.setup.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.core.model.GameOption
import isel.leic.pdm.gomoku.core.ui.components.FormattedText
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme

@Composable
fun OptionItem( modifier: Modifier = Modifier, option : GameOption, image : Int){
    Box(
        modifier = modifier.clip(RoundedCornerShape(size = 10.dp)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.border(
                width = 2.dp,
                color = Color(0xFFF49C2D),
                shape = RoundedCornerShape(size = 10.dp)
            ),
            painter = painterResource(id = image),
            colorFilter = ColorFilter.tint(
                Color(0f, 0f, 0f, 0.35f),
                blendMode = BlendMode.Darken
            ),
            contentDescription = "",
            contentScale = ContentScale.Crop
        )
        FormattedText(
            modifier = Modifier.padding(vertical = 20.dp),
            text = option.label,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview
@Composable
fun OptionItemPreview(){
    GomokuTheme {
        OptionItem(
            option = GameOption("Option 1", listOf("1", "2", "3")),
            image = R.drawable.cog)
    }
}
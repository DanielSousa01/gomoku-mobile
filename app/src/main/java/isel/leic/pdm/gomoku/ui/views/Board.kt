package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.components.PlayerInfoContainer
import isel.leic.pdm.gomoku.ui.theme.GambogeColor
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.utils.ScreenRes
import isel.leic.pdm.gomoku.utils.UIConfig


@Composable
fun BoardView(boardSize: Int = UIConfig.board_size) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Board container + players info
        Column(
            modifier = Modifier
                .fillMaxHeight(0.9f)
                .fillMaxWidth()
                .weight(7 / 9f)
                .padding(horizontal = 10.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally)
            {
                // Opponent info
                Row(Modifier.fillMaxWidth()
                    .weight(1/6f),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically){
                    PlayerInfoContainer(name = "João Carvalho", trophies = 3700 )
                }

                BoardGrid(boardSize = boardSize)

                // Player info
                Row(Modifier
                    .fillMaxWidth()
                    .weight(1/6f)
                    .padding(20.dp), horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically){
                    PlayerInfoContainer(name = "Daniel Sousa", trophies = 3000, true
                    )
                }
            }
            // Bottom container
            Row(modifier = Modifier
                .fillMaxSize()
                .weight(2 / 9f)
                .background(color = Color(0xFFD9D9D9))
            ){

//                    Button(onClick = ){}
            }
        }
}



@Composable
fun ColumnScope.BoardGrid(boardSize: Int) {
    val intersectionImage = painterResource(id = R.drawable.intersection)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .weight(3/6f)
            .border(width = 5.dp, Color.Black, shape = RoundedCornerShape(15.dp))
            .clip(RoundedCornerShape(15.dp)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            repeat(boardSize) { row ->
                Row(modifier = Modifier.fillMaxSize().weight(1f)) {
                    repeat(boardSize) {col ->
                        BoardCell(row, col, intersectionImage)
                    }
                }
            }
        }
    }
}

@Composable
private fun RowScope.BoardCell(
    row : Int,
    col :Int,
    intersectionImage: Painter
) {
    Box(Modifier
        .clickable(
            interactionSource = MutableInteractionSource(),
            indication = rememberRipple(radius = 100.dp)
        ) { }
        .background(GambogeColor)
        .weight(1f)
        .padding(0.dp)
    ) {
        Image(
            modifier = Modifier.rotate(0f),
            contentScale = ContentScale.FillBounds,
            painter = intersectionImage,
            contentDescription = "grid intersection"
        )
    }
}

@Composable
@Preview
fun BoardViewPreview(){
    GomokuTheme {
        BoardView()
    }
}

@Composable
fun DrawPiece(pieceSize : Int){
    Box(modifier = Modifier
        .background(color = Color.Black, shape = CircleShape)
        .size(pieceSize.dp)){}
}

@Composable
fun DrawIndicator(size : Int){

}

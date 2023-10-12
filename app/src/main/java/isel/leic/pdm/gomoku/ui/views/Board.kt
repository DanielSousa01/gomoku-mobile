package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Button
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.utils.ScreenRes
import isel.leic.pdm.gomoku.utils.UIConfig
import java.nio.file.WatchEvent


@Composable
fun BoardView(metrics: ScreenRes, boardSize: Int = UIConfig.board_size) {
    val cellSize = UIConfig.getCellSize(metrics)

    GomokuTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF468C98)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally)
            {
                Column (verticalArrangement = Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally)
                {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(20.dp), horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically){
                        playerInfoContainer(name = "João Carvalho", trophies = 3700 )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .fillMaxHeight(0.52f)
                            .border(width = 5.dp, Color.Black, shape = RoundedCornerShape(15.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        // Display grid
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(boardSize),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            items(boardSize * boardSize) {
                                BoardCell((it / boardSize) % boardSize, it % boardSize, cellSize.dp)
                            }
                        }
                    }


                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(20.dp), horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically){
                        playerInfoContainer(name = "Daniel Sousa", trophies = 3000, true)
                    }
                }



                Row(modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .background(color = Color(0xFFD9D9D9))
                ){

//                    Button(onClick = ){}
                }

            }
        }
    }
}

@Composable
fun BoardCell(row: Int, col: Int, cellSize: Dp) {
    var drawPiece by remember { mutableStateOf(false) }
    var pointerIndicator by remember {
        mutableStateOf(false)
    }
    val image = "" // Fetch correct image to render [ corner / normal cells]
    Box(
        modifier = Modifier
            .clickable(
                interactionSource = MutableInteractionSource(),
                indication = rememberRipple(radius = 100.dp),
                onClick = { pointerIndicator = true }
            )
            .requiredSize(cellSize)
            .background(MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.Center
    ) {
        if(drawPiece){
            DrawPiece((cellSize.value/1.60).toInt())
        }
        if(pointerIndicator) {
            Image(painter = painterResource(id = R.drawable.pointer)
                , contentDescription = "Place the piece pointer",
            modifier = Modifier.size((cellSize.value*0.55).dp))
        }
        Image(
            modifier = Modifier
                .rotate(0f)
                .clip(shape = RoundedCornerShape(15.dp)),
            painter = painterResource(id = R.drawable.intersection),
            contentDescription = "grid intersection",

            )
    }
}

@Composable
@Preview
fun BoardViewPreview(){
    BoardView(ScreenRes(1080,2220))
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

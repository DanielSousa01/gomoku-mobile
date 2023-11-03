package isel.leic.pdm.gomoku.ui.views

import android.media.Image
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
import androidx.compose.foundation.layout.size

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.ui.components.PlayerInfoContainer
import isel.leic.pdm.gomoku.ui.theme.GambogeColor
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.ui.UIConfig

data class Piece(val row : Int, val col : Int, val isBlack : Boolean)

@Composable
fun BoardView(boardSize: Int = UIConfig.board_size) {
    var selectedPiece: Piece? by remember { mutableStateOf(null) }
    var pieces: List<Piece> by remember { mutableStateOf(emptyList<Piece>()) }
    var isBlackTurn: Boolean by remember { mutableStateOf(true) }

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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
                // Opponent info
                Row(
                    Modifier
                        .fillMaxWidth()
                        .weight(1 / 6f),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    PlayerInfoContainer(name = "João Carvalho", trophies = 3700 )
                }

                BoardGrid(
                    boardSize = boardSize,
                    selectPiece = { selectedPiece = it },
                    isPieceSelected = { selectedPiece?.equals(it) ?: false },
                    getPieceColor = { row, col -> pieces.firstOrNull {
                        it.row == row && it.col == col
                    }?.isBlack },
                    isBlackTurn = isBlackTurn
                )

                // Player info
                Row(
                    Modifier
                        .fillMaxWidth()
                        .weight(1 / 6f)
                        .padding(20.dp), horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    PlayerInfoContainer(name = "Daniel Sousa", trophies = 3000, true)
                }

                // Bottom container
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(2 / 9f)
                        .background(color = Color(0xFFD9D9D9)),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Button(onClick = {
                        selectedPiece.let {
                            if (it != null) {
                                pieces += it
                                selectedPiece = null
                                isBlackTurn = !isBlackTurn
                            }
                        }
                    }) {
                        Text(text = "Play")
                    }
                }
        }
    }
}

@Composable
fun ColumnScope.BoardGrid(
    boardSize: Int,
    selectPiece: (Piece) -> Unit,
    isPieceSelected: (Piece) -> Boolean,
    getPieceColor: (Int, Int) -> Boolean?,
    isBlackTurn: Boolean
) {
    val boardCellImage = painterResource(id = R.drawable.board_cell)
    val tBoardCellImage = painterResource(id = R.drawable.board_cell_t)
    val cornerBoardCellImage = painterResource(id = R.drawable.board_cell_corner)
    val pointerImage = painterResource(id = R.drawable.pointer)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .weight(3 / 6f)
            .border(width = 5.dp, Color.Black, shape = RoundedCornerShape(15.dp))
            .clip(RoundedCornerShape(15.dp)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            repeat(boardSize) { row ->
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                ) {
                    repeat(boardSize) {col ->
                        // Get current cell image and rotation
                        val (currImage, currRotation) = getCurrCell(
                            row,
                            col,
                            cornerBoardCellImage,
                            tBoardCellImage,
                            boardCellImage,
                            boardSize)
                        // Draw cell
                        BoardCell(
                            row = row,
                            col = col,
                            imagePainter = currImage,
                            imageRotation = currRotation,
                            pointerImage = pointerImage,
                            isBlackTurn = isBlackTurn,
                            selectPiece = selectPiece,
                            isPieceSelected = isPieceSelected,
                            getPieceColor = getPieceColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RowScope.BoardCell(
    row: Int,
    col: Int,
    imagePainter : Painter,
    imageRotation : Float,
    pointerImage: Painter,
    isBlackTurn: Boolean,
    selectPiece: (Piece) -> Unit,
    isPieceSelected: (Piece) -> Boolean,
    getPieceColor: (Int, Int) -> Boolean?
){
    val pieceColor = getPieceColor(row, col)
    Box(Modifier
        .clickable(
            interactionSource = MutableInteractionSource(),
            indication = rememberRipple(radius = 100.dp),
            enabled = pieceColor == null
        ) { selectPiece(Piece(row, col, isBlackTurn)) }
        .background(GambogeColor)
        .weight(1f)
    ) {
        Image(
            modifier = Modifier.rotate(imageRotation),
            contentScale = ContentScale.FillBounds,
            painter = imagePainter,
            contentDescription = "grid intersection"
        )
        when {
            isPieceSelected(Piece(row, col, isBlackTurn)) -> {
                Box {
                    Image(
                        modifier = Modifier
                            .size(50.dp)
                            .align(Alignment.Center),
                        painter = pointerImage,
                        contentDescription = "pointer"
                    )
                }
            }
            pieceColor != null -> {
                DrawPiece(50, isBlack = pieceColor)
            }
        }
    }
}

/* TODO : Calculations may be wrong*/
private fun getCurrCell(
    row: Int,
    col: Int,
    cornerBoardCell: Painter,
    tBoardCell: Painter,
    boardCellImage: Painter,
    boardSize: Int = UIConfig.board_size
): Pair<Painter, Float> {
    val isCorner = row % (boardSize - 1) == 0 && col % (boardSize - 1) == 0
    val isT = row % (boardSize - 1) == 0 || col % (boardSize - 1) == 0

    val currCell : Painter = when{
        isCorner -> cornerBoardCell
        isT-> tBoardCell
        else -> boardCellImage
    }

    val currRotation : Float = when{
        isCorner -> when{
            row == 0 && col == 0 -> 0f
            row == 0 && col == boardSize - 1 -> 90f
            row == boardSize - 1 && col == 0 -> 270f
            row == boardSize - 1 && col == boardSize - 1 -> 180f
            else -> 0f
        }
        isT -> when{
            row == 0 -> 0f
            col == boardSize - 1 -> 90f
            row == boardSize - 1 -> 180f
            col == 0 -> 270f
            else -> 0f
        }
        else -> 0f
    }

    return Pair(currCell, currRotation)
}


@Composable
fun DrawPiece(pieceSize : Int, isBlack : Boolean){
    Box(modifier = Modifier
        .background(color = if (isBlack) Color.Black else Color.White, shape = CircleShape)
        .size(pieceSize.dp)){}
}

@Composable
@Preview
fun BoardViewPreview(){
    GomokuTheme {
        BoardView()
    }
}


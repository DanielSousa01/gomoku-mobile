package isel.leic.pdm.gomoku.ui.game.play.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.ui.UiUtils


@Composable
fun ColumnScope.BoardGrid(
    boardSize: Int,
    selectPiece: (MoveDetails) -> Unit,
    isPieceSelected: (MoveDetails) -> Boolean,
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
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    repeat(boardSize) { col ->
                        val (currImage, currRotation) = getCurrCell(
                            row,
                            col,
                            cornerBoardCellImage,
                            tBoardCellImage,
                            boardCellImage,
                            boardSize
                        )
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

/* TODO : Calculations may be wrong*/
private fun getCurrCell(
    row: Int,
    col: Int,
    cornerBoardCell: Painter,
    tBoardCell: Painter,
    boardCellImage: Painter,
    boardSize: Int = UiUtils.UIConfig.board_size
): Pair<Painter, Float> {
    val isCorner = row % (boardSize - 1) == 0 && col % (boardSize - 1) == 0
    val isT = row % (boardSize - 1) == 0 || col % (boardSize - 1) == 0

    val currCell: Painter = when {
        isCorner -> cornerBoardCell
        isT -> tBoardCell
        else -> boardCellImage
    }

    val currRotation: Float = when {
        isCorner -> when {
            row == 0 && col == 0 -> 0f
            row == 0 && col == boardSize - 1 -> 90f
            row == boardSize - 1 && col == 0 -> 270f
            row == boardSize - 1 && col == boardSize - 1 -> 180f
            else -> 0f
        }

        isT -> when {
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

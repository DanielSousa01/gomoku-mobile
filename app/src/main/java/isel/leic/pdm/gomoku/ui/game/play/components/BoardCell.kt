package isel.leic.pdm.gomoku.ui.game.play.components

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.size
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.domain.game.Player
import isel.leic.pdm.gomoku.ui.theme.GambogeColor

@Composable
@SuppressLint("UnrememberedMutableInteractionSource")
fun RowScope.BoardCell(
    row: Int,
    col: Int,
    imagePainter: Painter,
    imageRotation: Float,
    pointerImage: Painter,
    isBlackTurn: Boolean,
    selectPiece: (MoveDetails) -> Unit,
    isPieceSelected: (MoveDetails) -> Boolean,
    getPieceColor: (Int, Int) -> Boolean?
) {
    val pieceColor = getPieceColor(row, col)

    Box(
        Modifier
            .clickable(
                interactionSource = MutableInteractionSource(),
                indication = rememberRipple(radius = 100.dp),
                enabled = pieceColor == null
            ) {
                selectPiece(MoveDetails(row, col, Player.BLACK))
            }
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
            isPieceSelected(MoveDetails(row, col, Player.BLACK)) -> {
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
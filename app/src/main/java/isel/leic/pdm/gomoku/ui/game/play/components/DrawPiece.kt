package isel.leic.pdm.gomoku.ui.game.play.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun DrawPiece(pieceSize: Int, isBlack: Boolean) {
    Box(
        modifier = Modifier
            .background(color = if (isBlack) Color.Black else Color.White, shape = CircleShape)
            .size(pieceSize.dp)
    ) {}
}
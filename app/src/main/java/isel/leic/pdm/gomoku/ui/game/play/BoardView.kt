package isel.leic.pdm.gomoku.ui.game.play

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.domain.game.Player
import isel.leic.pdm.gomoku.ui.game.play.components.GameInfo


@Composable
fun BoardView(
    boardSize: Int,
    turn: Player,
    moves: List<MoveDetails>,
    side: Player,
    selectedPiece: MoveDetails?,
    onSelectPiece: (MoveDetails) -> Unit = {},
    onPlay: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GameInfo(
            boardSize = boardSize,
            isBlackTurn = turn == Player.BLACK,
            pieces = moves,
            onSelectPiece = onSelectPiece,
            selectedPiece = selectedPiece
        )
        Row(
            modifier = Modifier
                .fillMaxSize()
                .weight(2 / 9f)
                .background(color = Color(0xFFD9D9D9)),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = onPlay) {
                Text(text = "Play")
            }
        }
    }
}

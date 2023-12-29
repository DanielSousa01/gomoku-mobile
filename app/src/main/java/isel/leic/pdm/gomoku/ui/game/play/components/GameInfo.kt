package isel.leic.pdm.gomoku.ui.game.play.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.domain.game.Player
import isel.leic.pdm.gomoku.ui.app.components.playerInfo.PlayerInfo

@Composable
fun ColumnScope.GameInfo(
    boardSize: Int,
    isBlackTurn: Boolean,
    pieces: List<MoveDetails> = emptyList(),
    onSelectPiece: (MoveDetails) -> Unit,
    selectedPiece: MoveDetails?
) {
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
        ) {
            PlayerInfo(name = "João Carvalho", trophies = 3700)
        }

        BoardGrid(
            boardSize = boardSize,
            selectPiece = onSelectPiece,
            isPieceSelected = { selectedPiece?.equals(it) ?: false },
            getPieceColor = { row, col ->
                pieces.firstOrNull { it.x == row && it.y == col }?.player == Player.BLACK
            },
            isBlackTurn = isBlackTurn
        )

        // Player info
        Row(
            Modifier
                .fillMaxWidth()
                .weight(1 / 6f)
                .padding(20.dp), horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            PlayerInfo(name = "Daniel Sousa", trophies = 3000, isSelf = true)
        }
    }
}

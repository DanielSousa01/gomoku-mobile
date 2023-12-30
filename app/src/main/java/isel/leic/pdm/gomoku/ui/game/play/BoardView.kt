package isel.leic.pdm.gomoku.ui.game.play

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.domain.game.Player
import isel.leic.pdm.gomoku.domain.game.play.PlayMove
import isel.leic.pdm.gomoku.domain.game.play.PlayerDetails
import isel.leic.pdm.gomoku.ui.game.play.components.GameInfo
import isel.leic.pdm.gomoku.ui.theme.WhiteSmokeColor


@Composable
fun BoardView(
    boardSize: Int,
    playersDetails: List<PlayerDetails>,
    isWin: Boolean,
    winner: Player?,
    turn: Player,
    moves: List<MoveDetails>,
    side: Player,
    selectedPiece: PlayMove?,
    onSelectPiece: (PlayMove) -> Unit = {},
    onPlay: () -> Unit = {},
    onResign: () -> Unit = {},
    navigateToHome: () -> Unit = {}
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
            playersDetails = playersDetails,
            isWin = isWin,
            side = side,
            winner = winner,
            pieces = moves,
            onSelectPiece = onSelectPiece,
            selectedPiece = selectedPiece
        )
        Row(
            modifier = Modifier
                .fillMaxSize()
                .weight(2 / 9f)
                .background(color = MaterialTheme.colorScheme.background),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (!isWin) {
                Button(
                    colors = ButtonDefaults.buttonColors(WhiteSmokeColor),
                    modifier = Modifier,
                    enabled = side == turn,
                    onClick = {
                        if (selectedPiece != null)
                            onPlay()
                    }) {
                    Text(
                        text = "Play",
                        fontFamily = FontFamily(Font(R.font.lilitaone)),
                        fontSize = 25.sp,
                        textAlign = TextAlign.Start,
                        color = Color.Black
                    )
                }

                Button(
                    onClick = { onResign() },
                    colors = ButtonDefaults.buttonColors(Color.Red)
                ) {
                    Text(
                        text = "Resign",
                        fontFamily = FontFamily(Font(R.font.lilitaone)),
                        fontSize = 25.sp,
                        textAlign = TextAlign.Start,
                        color = Color.White
                    )
                }
            } else {
                Button(onClick = { navigateToHome() }) {
                    Text(
                        text = "Go To Lobby",
                        fontFamily = FontFamily(Font(R.font.lilitaone)),
                        fontSize = 25.sp,
                        textAlign = TextAlign.Start,
                        color = Color.Black
                    )
                }
            }
        }
    }
}

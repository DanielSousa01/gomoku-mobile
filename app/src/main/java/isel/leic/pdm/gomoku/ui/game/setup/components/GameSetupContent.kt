package isel.leic.pdm.gomoku.ui.game.setup.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.setup.JoinGame
import isel.leic.pdm.gomoku.domain.game.setup.LobbyRules
import isel.leic.pdm.gomoku.ui.app.components.ContainerHeader
import isel.leic.pdm.gomoku.ui.app.components.buttons.LabeledButton

@Composable
fun GameSetupContent(
    options: LobbyRules,
    onPlay: (JoinGame) -> Unit = { _ -> }
) {
    val variant: MutableState<String> = remember { mutableStateOf(options.variants.first()) }
    val opening: MutableState<String> = remember { mutableStateOf(options.openings.first()) }
    val timeLimit: MutableState<Int> = remember { mutableStateOf(options.timeLimits.first()) }
    val boardSize: MutableState<Int> = remember { mutableStateOf(options.boardSizes.first()) }

    Column(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .fillMaxHeight(0.8f)
            .background(
                Color(0xFFBA2D0B),
                RoundedCornerShape(10.dp)
            )
            .border(
                width = 3.dp,
                color = Color(0xFFF49C2D),
                shape = RoundedCornerShape(size = 10.dp)
            ),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ContainerHeader(
            text = "Game Setup",
            family = FontFamily(Font(R.font.lilitaone))
        )

        OptionsGrid(
            options = options,
            variant = variant.value,
            opening = opening.value,
            timeLimit = timeLimit.value,
            boardSize = boardSize.value,
            setVariant = { variant.value = it },
            setOpening = { opening.value = it },
            setTimeLimit = { timeLimit.value = it },
            setBoardSize = { boardSize.value = it }
        )

        LabeledButton(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .fillMaxHeight(0.25f)
                .padding(30.dp),
            text = "Play",
            family = FontFamily(Font(R.font.fonts)),
            fontSize = 30.sp,
            textColor = Color.White,
            buttonColors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.onSurface,
            ),
            onClick = {
                onPlay(
                    JoinGame(
                        variant = variant.value,
                        opening = opening.value,
                        boardSize = boardSize.value,
                        timeLimit = timeLimit.value,
                    )
                )
            }
        )
    }
}

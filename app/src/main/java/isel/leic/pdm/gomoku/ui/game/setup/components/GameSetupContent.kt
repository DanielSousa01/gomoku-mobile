package isel.leic.pdm.gomoku.ui.game.setup.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.GameOption
import isel.leic.pdm.gomoku.domain.game.GameRules
import isel.leic.pdm.gomoku.domain.game.JoinGame
import isel.leic.pdm.gomoku.ui.app.components.ContainerHeader
import isel.leic.pdm.gomoku.ui.app.components.buttons.LabeledButton

@Composable
fun GameSetupContent(
    modifier: Modifier,
    options: GameRules?,
    onPlay: (JoinGame) -> Unit = { _, -> }
) {


    var variant : MutableState<String?> =  remember { mutableStateOf(null) }
    var opening : MutableState<String?> = remember { mutableStateOf(null) }
    var timeLimit : MutableState<Int?> = remember { mutableStateOf(null) }
    var boardSize : MutableState<Int?> = remember { mutableStateOf(null) }


    options?.let {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.8f)
                .background(Color(0xFFBA2D0B), RoundedCornerShape(10.dp))
                .border(
                    width = 3.dp,
                    color = Color(0xFFF49C2D),
                    shape = RoundedCornerShape(size = 10.dp)
                ),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContainerHeader(
                Modifier,
                text = "Game Setup",
                family = FontFamily(Font(R.font.lilitaone))
            )
            Row(
                Modifier
                    .fillMaxWidth(0.9f), horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OptionItem(
                    Modifier
                        .weight(1f)
                        .padding(5.dp),
                    GameOption("Variants", options.variants),
                    setVariant = { variant.value = it },
                    setOpening = { opening } ,
                    setBoardSize = { boardSize }
                )
                OptionItem(
                    Modifier
                        .weight(1f)
                        .padding(5.dp), GameOption("Openings", options.openings),
                    setVariant = { variant } ,
                    setOpening = { opening.value = it },
                    setBoardSize = { boardSize }
                )
            }
            Row(
                Modifier
                    .fillMaxWidth(0.9f), horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OptionItem(
                    Modifier
                        .weight(1f)
                        .padding(5.dp), GameOption("BoardSize", options.boardSizes),
                    setVariant = { variant } ,
                    setOpening = { opening } ,
                    setBoardSize = { boardSize.value = it }
                )
                TimeLimitItem(
                    Modifier
                        .weight(1f)
                        .padding(5.dp), GameOption("TimeLimit", options.timeLimits),
                    setTimeLimit = { timeLimit.value = it }
                )
            }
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
                onClick = { onPlay(
                    JoinGame(
                        variant.value,
                        opening.value,
                        timeLimit.value,
                        boardSize.value
                    )
                )}
            )
        }
    }
}

//@Preview
//@Composable
//fun GameSetupContentPreview() {
//    GomokuTheme {
//        GameSetupContent(
//            options = GameRules(
//                variants = listOf("1", "2", "3"),
//                openings = listOf("1", "2", "3"),
//                boardSizes = listOf(1, 2, 3),
//                timeLimits = listOf(1, 2, 3)
//            )
//        )
//    }
//}

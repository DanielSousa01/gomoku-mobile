package isel.leic.pdm.gomoku.ui.game.setup.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import isel.leic.pdm.gomoku.domain.game.setup.GameOption
import isel.leic.pdm.gomoku.domain.game.setup.LobbyRules

@Composable
fun OptionsGrid(
    options: LobbyRules,
    variant: String,
    opening: String,
    timeLimit: Int,
    boardSize: Int,
    setVariant: (String) -> Unit,
    setOpening: (String) -> Unit,
    setTimeLimit: (Int) -> Unit,
    setBoardSize: (Int) -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth(0.9f), horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        OptionItem(
            option = GameOption("Variants", options.variants),
            optionValue = variant,
            setOptionValue = { setVariant(it) }
        )

        OptionItem(
            option = GameOption("Openings", options.openings),
            optionValue = opening,
            setOptionValue = { setOpening(it) }
        )
    }
    Row(
        Modifier
            .fillMaxWidth(0.9f), horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        OptionItem(
            option = GameOption("BoardSize", options.boardSizes),
            optionValue = boardSize,
            setOptionValue = { setBoardSize(it) }
        )

        TimeLimitItem(
            option = GameOption("TimeLimit", options.timeLimits),
            timeValue = timeLimit,
            setTimeLimit = { setTimeLimit(it) },
            timeValidator = { it in options.timeLimits.first()..options.timeLimits.last() }
        )
    }
}
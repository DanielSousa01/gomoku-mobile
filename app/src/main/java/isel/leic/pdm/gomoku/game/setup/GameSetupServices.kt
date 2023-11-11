package isel.leic.pdm.gomoku.game.setup

import com.google.gson.Gson
import isel.leic.pdm.gomoku.core.model.GameOption

class GameSetupServices(gson : Gson) {

    fun fetchGameOptions(): List<GameOption> {
        return listOf(
            GameOption("Board Size", listOf("9x9", "13x13", "19x19")),
            GameOption("Handicap", listOf("0", "1", "2", "3", "4", "5", "6", "7", "8", "9")),
            GameOption("Komi", listOf("0.5", "1.5", "2.5", "3.5", "4.5", "5.5", "6.5"))
        )
    }
}
package isel.leic.pdm.gomoku.game.setup

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import isel.leic.pdm.gomoku.core.AppServices
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.model.GameOption

class GameSetupViewModel(services: AppServices) : AppViewModel(services) {

    var gameOptions : List<GameOption> by mutableStateOf(listOf())
        private set

    fun fetchGameOptions(services : GameSetupServices){
        gameOptions = services.fetchGameOptions()
    }

}
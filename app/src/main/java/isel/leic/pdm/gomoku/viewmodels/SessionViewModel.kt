package isel.leic.pdm.gomoku.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import isel.leic.pdm.gomoku.dtos.GameOption
import isel.leic.pdm.gomoku.services.SessionServices

class SessionViewModel : ViewModel() {

    var gameOptions : List<GameOption> by mutableStateOf(listOf())
        private set

    fun fetchGameOptions(services : SessionServices){
        gameOptions = services.fetchGameOptions()
    }

}
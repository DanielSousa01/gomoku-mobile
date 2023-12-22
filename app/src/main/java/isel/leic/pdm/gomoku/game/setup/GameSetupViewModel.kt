package isel.leic.pdm.gomoku.game.setup

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import isel.leic.pdm.gomoku.core.GomokuViewModel
import isel.leic.pdm.gomoku.core.model.GameOption
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository

class GameSetupViewModel(
    private val services: AppServices,
    private val userInfoRepository: UserInfoRepository
) : GomokuViewModel() {

    private var gameOptions: List<GameOption> by mutableStateOf(listOf())

    fun fetchGameOptions(services: GameSetupServices) {
        gameOptions = services.fetchGameOptions()
    }

}
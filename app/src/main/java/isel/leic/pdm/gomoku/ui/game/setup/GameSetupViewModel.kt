package isel.leic.pdm.gomoku.ui.game.setup

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.domain.game.GameOption
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import isel.leic.pdm.gomoku.service.AppServices
import isel.leic.pdm.gomoku.service.GameServices

class GameSetupViewModel(
    private val services: AppServices,
    private val userInfoRepository: UserInfoRepository
) : AppViewModel() {

    private var gameOptions: List<GameOption> by mutableStateOf(listOf())

    fun fetchGameOptions(services: GameServices) {
//        gameOptions = services.fetchGameInfo()
    }

}
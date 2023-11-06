package isel.leic.pdm.gomoku.game.play.services

import isel.leic.pdm.gomoku.game.play.model.GameInfoDTO
import isel.leic.pdm.gomoku.game.setup.model.SetupInfo

class WebBoardServices {

    suspend fun fetchGameInfo(setupInfo: SetupInfo) : GameInfoDTO {
        return GameInfoDTO(listOf(), true)
    }
}
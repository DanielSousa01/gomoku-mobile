package isel.leic.pdm.gomoku.session.game.services

import isel.leic.pdm.gomoku.session.game.model.GameInfoDTO
import isel.leic.pdm.gomoku.session.model.SetupInfo

class WebBoardServices {

    suspend fun fetchGameInfo(setupInfo: SetupInfo) : GameInfoDTO {
        return GameInfoDTO(listOf(), true)
    }
}
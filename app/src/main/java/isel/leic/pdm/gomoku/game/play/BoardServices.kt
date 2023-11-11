package isel.leic.pdm.gomoku.game.play

import com.google.gson.Gson
import isel.leic.pdm.gomoku.core.AppServices
import isel.leic.pdm.gomoku.game.play.model.GameInfoDTO
import isel.leic.pdm.gomoku.game.setup.model.SetupInfo

class BoardServices(gson: Gson) {

    suspend fun fetchGameInfo(setupInfo: SetupInfo) : GameInfoDTO {
        return GameInfoDTO(listOf(), true)
    }
}
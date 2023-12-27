package isel.leic.pdm.gomoku.service

import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig.Uris
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.game.GameRules
import isel.leic.pdm.gomoku.service.utils.RequestGenerator
import isel.leic.pdm.gomoku.ui.game.play.model.GameInfoDTO
import isel.leic.pdm.gomoku.ui.game.setup.model.SetupInfo

class GameServices(
    private val requestGenerator: RequestGenerator
) {

    companion object {
        private val gameOptionsHttpResponseType =
            object : TypeToken<HttpResponse<GameRules>>() {}.type
    }


    //  TODO: to be removed
    suspend fun fetchGameInfo(setupInfo: SetupInfo): GameInfoDTO {
        return GameInfoDTO(listOf(), true)
    }

    suspend fun getGameOptions(): GameRules {
        val request = requestGenerator.generateRequest(
            url = Uris.Game.GET_LOBBY_OPTIONS
        )

        val response: HttpResponse<GameRules> =
            requestGenerator.fetchRequest(request, gameOptionsHttpResponseType)

        return response.details
    }

//    suspend fun joinGame(
//        token: String,
//        variant: GameVariant?,
//        opening: GameOpening?,
//        timeLimit: Int?,
//        boardSize: Int?
//    ): GameDetails {
//        val queryMap = mutableMapOf<String, String>()
//        variant?.let { queryMap["variant"] = it.name }
//        opening?.let { queryMap["opening"] = it.name }
//        timeLimit?.let { queryMap["timeLimit"] = it.toString() }
//        boardSize?.let { queryMap["boardSize"] = it.toString() }
//
//        val request = requestGenerator.generateRequest(
//            url = Uris.Game.JOIN_GAME,
//            method = RequestMethod.POST,
//            headersMap = mapOf(
//                "Authorization" to "Bearer $token"
//            ),
//            queryMap = queryMap,
//        )
//
//        return requestGenerator.fetchRequest(request)
//    }

    suspend fun getLobbyInfo() {
//      TODO: implement
    }

    suspend fun getGameInfo() {
//      TODO: implement
    }

    //  TODO: change to parameter x and y to move object in future
//    suspend fun playMove(
//        token: String,
//        gameId: String,
//        x: Int,
//        y: Int
//    ) {
//        val request = requestGenerator.generateRequest(
//            url = Uris.Game.PLAY_MOVE.setId(gameId),
//            method = RequestMethod.PUT,
//            headersMap = mapOf(
//                "Authorization" to "Bearer $token"
//            ),
//            bodyMap = mapOf(
//                "move" to mapOf(
//                    "x" to x,
//                    "y" to y
//                )
//            )
//        )
//
//        return requestGenerator.fetchRequest(request)
//    }

//    suspend fun resign(token: String, gameId: String) {
//        val request = requestGenerator.generateRequest(
//            url = Uris.Game.RESIGN.setId(gameId),
//            method = RequestMethod.PUT,
//            headersMap = mapOf(
//                "Authorization" to "Bearer $token"
//            )
//        )
//        return requestGenerator.fetchRequest(request)
//    }

}
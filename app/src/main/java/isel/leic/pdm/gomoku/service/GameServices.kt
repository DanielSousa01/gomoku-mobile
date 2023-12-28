package isel.leic.pdm.gomoku.service

import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig.Uris
import isel.leic.pdm.gomoku.core.AppConfig.Uris.setId
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.game.GameInfo
import isel.leic.pdm.gomoku.domain.game.GameRules
import isel.leic.pdm.gomoku.domain.game.JoinGame
import isel.leic.pdm.gomoku.domain.user.AuthUser
import isel.leic.pdm.gomoku.service.utils.RequestGenerator
import isel.leic.pdm.gomoku.service.utils.RequestMethod
import isel.leic.pdm.gomoku.ui.game.play.model.GameInfoDTO
import isel.leic.pdm.gomoku.ui.game.setup.model.SetupInfo
import java.util.UUID

class GameServices(
    private val requestGenerator: RequestGenerator
) {

    companion object {
        private val gameOptionsHttpResponseType =
            object : TypeToken<HttpResponse<GameRules>>() {}.type

        private val joinGameHttpResponseType =
            object : TypeToken<HttpResponse<GameInfo.GameDetails>>() {}.type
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

    suspend fun joinGame(
        token: String,
        joinGame: JoinGame
    ): GameInfo.GameDetails {
        val queryMap = mutableMapOf<String, String>()
        joinGame.variant?.let { queryMap["variant"] = it }
        joinGame.opening?.let { queryMap["opening"] = it }
        joinGame.timeLimit?.let { queryMap["timeLimit"] = it.toString() }
        joinGame.boardSize?.let { queryMap["boardSize"] = it.toString() }

        val request = requestGenerator.generateRequest(
            url = Uris.Game.JOIN_GAME,
            method = RequestMethod.POST,
            headersMap = mapOf(
                "Authorization" to token
            ),
            queryMap = queryMap,
        )

        val response: HttpResponse<GameInfo.GameDetails> =
            requestGenerator.fetchRequest(request, joinGameHttpResponseType)
        return response.details
    }

    suspend fun getLobbyInfo() {
//      TODO: implement
    }

    suspend fun getGameInfo(gameId: String): GameInfo.GameDetails {
        val request = requestGenerator.generateRequest(
            url = Uris.Game.GET_GAME_INFO.setId(gameId),
            method = RequestMethod.GET,
        )

        val response: HttpResponse<GameInfo.GameDetails> =
            requestGenerator.fetchRequest(request, joinGameHttpResponseType)

        return response.details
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
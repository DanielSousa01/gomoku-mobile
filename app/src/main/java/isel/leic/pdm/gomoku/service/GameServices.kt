package isel.leic.pdm.gomoku.service

import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig.Uris
import isel.leic.pdm.gomoku.core.AppConfig.Uris.setId
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.game.GameInfo
import isel.leic.pdm.gomoku.domain.game.GameRules
import isel.leic.pdm.gomoku.domain.game.JoinGame
import isel.leic.pdm.gomoku.domain.game.SetupInfo
import isel.leic.pdm.gomoku.service.utils.RequestGenerator
import isel.leic.pdm.gomoku.service.utils.RequestMethod
import isel.leic.pdm.gomoku.ui.game.play.model.GameInfoDTO

class GameServices(
    private val requestGenerator: RequestGenerator
) {

    companion object {
        private val gameOptionsHttpResponseType =
            object : TypeToken<HttpResponse<GameRules>>() {}.type

        private val joinGameHttpResponseType =
            object : TypeToken<HttpResponse<GameInfo>>() {}.type

        private val gameInfoHttpResponseType =
            object : TypeToken<HttpResponse<GameInfo?>>() {}.type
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
    ): GameInfo {
        val queryMap = mutableMapOf(
            "variant" to joinGame.variant,
            "opening" to joinGame.opening,
            "timeLimit" to joinGame.timeLimit.toString(),
            "boardSize" to joinGame.boardSize.toString()
        )

        val request = requestGenerator.generateRequest(
            url = Uris.Game.JOIN_GAME,
            method = RequestMethod.POST,
            headersMap = mapOf(
                "Authorization" to token
            ),
            queryMap = queryMap,
        )

        val response: HttpResponse<GameInfo> =
            requestGenerator.fetchRequest(request, joinGameHttpResponseType)
        return response.details
    }

    suspend fun getLobbyInfo(
        token: String,
        gameId: String
    ): GameInfo? {
        val request = requestGenerator.generateRequest(
            url = Uris.Game.GET_LOBBY_INFO.setId(gameId),
            headersMap = mapOf(
                "Authorization" to token
            )
        )

        val response: HttpResponse<GameInfo?> =
            requestGenerator.fetchRequest(request, gameInfoHttpResponseType)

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
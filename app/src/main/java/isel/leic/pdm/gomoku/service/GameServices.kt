package isel.leic.pdm.gomoku.service

import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig.Uris
import isel.leic.pdm.gomoku.core.AppConfig.Uris.setId
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.game.play.GameDetails
import isel.leic.pdm.gomoku.domain.game.play.PlayerDetails
import isel.leic.pdm.gomoku.domain.game.setup.JoinGame
import isel.leic.pdm.gomoku.domain.game.setup.LobbyDetails
import isel.leic.pdm.gomoku.domain.game.setup.LobbyRules
import isel.leic.pdm.gomoku.service.utils.RequestGenerator
import isel.leic.pdm.gomoku.service.utils.RequestMethod

class GameServices(
    private val requestGenerator: RequestGenerator
) {

    companion object {
        private val lobbyRulesHttpResponseType =
            object : TypeToken<HttpResponse<LobbyRules>>() {}.type

        private val lobbyDetailsHttpResponseType =
            object : TypeToken<HttpResponse<LobbyDetails>>() {}.type

        private val gameDetailsHttpResponseType =
            object : TypeToken<HttpResponse<GameDetails>>() {}.type

        private val playerDetailsHttpResponseType =
            object : TypeToken<HttpResponse<PlayerDetails>>() {}.type

        private val emptyHttpResponseType =
            object : TypeToken<HttpResponse<Any?>>() {}.type
    }

    suspend fun getGameOptions(): LobbyRules {
        val request = requestGenerator.generateRequest(
            url = Uris.Game.GET_LOBBY_OPTIONS
        )

        val response: HttpResponse<LobbyRules> =
            requestGenerator.fetchRequest(request, lobbyRulesHttpResponseType)

        return response.details
    }

    suspend fun joinGame(
        token: String,
        joinGame: JoinGame
    ): LobbyDetails {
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

        val response: HttpResponse<LobbyDetails> =
            requestGenerator.fetchRequest(request, lobbyDetailsHttpResponseType)
        return response.details
    }

    suspend fun getLobbyInfo(
        token: String,
        gameId: String
    ): LobbyDetails? {
        val request = requestGenerator.generateRequest(
            url = Uris.Game.GET_LOBBY_INFO.setId(gameId),
            headersMap = mapOf(
                "Authorization" to token
            )
        )

        val response: HttpResponse<LobbyDetails?> =
            requestGenerator.fetchRequest(request, lobbyDetailsHttpResponseType)

        return response.details
    }

    suspend fun getGameDetails(
        token: String,
        gameId: String
    ): GameDetails {
        val request = requestGenerator.generateRequest(
            url = Uris.Game.GET_GAME_INFO.setId(gameId),
            headersMap = mapOf(
                "Authorization" to token
            )
        )

        val response: HttpResponse<GameDetails> =
            requestGenerator.fetchRequest(request, gameDetailsHttpResponseType)

        return response.details
    }

    suspend fun playMove(
        token: String,
        gameId: String,
        x: Int,
        y: Int
    ): String {
        val request = requestGenerator.generateRequest(
            url = Uris.Game.PLAY_MOVE.setId(gameId),
            method = RequestMethod.PUT,
            headersMap = mapOf(
                "Authorization" to token
            ),
            bodyMap = mapOf(
                "x" to x,
                "y" to y
            )
        )
        val response: HttpResponse<Any?> =
            requestGenerator.fetchRequest(request, emptyHttpResponseType)
        return response.message
    }

    suspend fun resign(token: String, gameId: String): String {
        val request = requestGenerator.generateRequest(
            url = Uris.Game.RESIGN.setId(gameId),
            method = RequestMethod.PUT,
            headersMap = mapOf(
                "Authorization" to token
            )
        )
        val response: HttpResponse<Any?> =
            requestGenerator.fetchRequest(request, emptyHttpResponseType)
        return response.message
    }

    suspend fun getPlayersDetails(playerId : Int): PlayerDetails {
        val request = requestGenerator.generateRequest(
            url = Uris.Users.GET_USER_DETAILS.setId(playerId.toString()),
            method = RequestMethod.GET,
        )
        val response: HttpResponse<PlayerDetails> =
            requestGenerator.fetchRequest(request, playerDetailsHttpResponseType )
        return response.details
    }



}
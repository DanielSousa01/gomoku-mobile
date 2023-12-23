package isel.leic.pdm.gomoku.home

import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.core.services.RequestGenerator
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.home.about.AboutModel
import isel.leic.pdm.gomoku.domain.home.leaderboard.LeaderboardModel

class HomeServices(
    private val requestGenerator: RequestGenerator
) {
    companion object {
        private val leaderboardHttpResponseType =
            object : TypeToken<HttpResponse<LeaderboardModel>>() {}.type

        private val aboutHttpResponseType =
            object : TypeToken<HttpResponse<AboutModel>>() {}.type
    }

    suspend fun getAbout(): AboutModel {
        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Misc.ABOUT,
            headersMap = mapOf("accept" to "application/json")
        )

        return requestGenerator.fetchRequest(request, aboutHttpResponseType)
    }

    suspend fun getLeaderboard(): LeaderboardModel {
        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Misc.LEADERBOARD,
            headersMap = mapOf("accept" to "application/json")
        )

        return requestGenerator.fetchRequest(request, leaderboardHttpResponseType)
    }
}












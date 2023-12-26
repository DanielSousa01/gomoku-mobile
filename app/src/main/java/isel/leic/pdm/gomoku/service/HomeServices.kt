package isel.leic.pdm.gomoku.service

import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.home.about.About
import isel.leic.pdm.gomoku.domain.home.leaderboard.Leaderboard
import isel.leic.pdm.gomoku.service.utils.RequestGenerator

class HomeServices(
    private val requestGenerator: RequestGenerator
) {
    companion object {
        private val leaderboardHttpResponseType =
            object : TypeToken<HttpResponse<Leaderboard>>() {}.type

        private val aboutHttpResponseType =
            object : TypeToken<HttpResponse<About>>() {}.type
    }

    suspend fun getAbout(): About {
        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Misc.ABOUT,
        )

        return requestGenerator.fetchRequest(request, aboutHttpResponseType)
    }

    suspend fun getLeaderboard(): Leaderboard {
        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Misc.LEADERBOARD,
        )

        return requestGenerator.fetchRequest(request, leaderboardHttpResponseType)
    }
}












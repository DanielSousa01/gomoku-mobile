package isel.leic.pdm.gomoku.core.services

import com.google.gson.Gson
import isel.leic.pdm.gomoku.auth.AuthServices
import isel.leic.pdm.gomoku.game.play.BoardServices
import isel.leic.pdm.gomoku.game.setup.GameSetupServices
import isel.leic.pdm.gomoku.home.HomeServices
import okhttp3.OkHttpClient

open class AppServices(client: OkHttpClient, gson: Gson) {

    private val requestGenerator = RequestGenerator(gson, client)

    val homeServices = HomeServices(requestGenerator)
    val authServices = AuthServices(requestGenerator)

    val boardServices = BoardServices(gson)
    val gameSetupServices = GameSetupServices(gson)
    val webBoardServices = BoardServices(gson)
}
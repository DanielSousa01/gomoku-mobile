package isel.leic.pdm.gomoku.core.services

import com.google.gson.Gson
import isel.leic.pdm.gomoku.game.play.BoardServices
import isel.leic.pdm.gomoku.game.setup.GameSetupServices
import isel.leic.pdm.gomoku.home.HomeServices
import okhttp3.OkHttpClient

open class AppServices(client: OkHttpClient, gson: Gson) {

    val boardServices = BoardServices(gson)
    val gameSetupServices = GameSetupServices(gson)
    val homeServices = HomeServices(gson, client)
    val webBoardServices = BoardServices(gson)
}
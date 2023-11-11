package isel.leic.pdm.gomoku.core

import com.google.gson.Gson
import isel.leic.pdm.gomoku.game.play.BoardServices
import isel.leic.pdm.gomoku.game.setup.GameSetupServices
import isel.leic.pdm.gomoku.home.HomeServices

open class AppServices(gson: Gson){

    val boardServices = BoardServices(gson)
    val gameSetupServices = GameSetupServices(gson)
    val homeServices = HomeServices(gson)
    val webBoardServices = BoardServices(gson)
}
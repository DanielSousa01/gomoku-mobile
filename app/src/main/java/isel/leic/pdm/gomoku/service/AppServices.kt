package isel.leic.pdm.gomoku.service

import com.google.gson.Gson
import isel.leic.pdm.gomoku.service.utils.RequestGenerator
import okhttp3.OkHttpClient

open class AppServices(client: OkHttpClient, gson: Gson) {

    private val requestGenerator = RequestGenerator(gson, client)

    val homeServices = HomeServices(requestGenerator)
    val userServices = UserServices(requestGenerator)
    val gameServices = GameServices(requestGenerator)

}
package isel.leic.pdm.gomoku

import android.app.Application
import com.google.gson.Gson
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.core.DependenciesContainer
import okhttp3.OkHttpClient

class GomokuApplication : DependenciesContainer, Application()   {
    override val gson: Gson = Gson()

    override val client = OkHttpClient.Builder().build()

    override val services: AppServices = AppServices(client, gson)
}
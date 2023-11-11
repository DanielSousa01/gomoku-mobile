package isel.leic.pdm.gomoku

import android.app.Application
import com.google.gson.Gson
import isel.leic.pdm.gomoku.core.AppServices
import isel.leic.pdm.gomoku.core.DependenciesContainer

class GomokuApplication : DependenciesContainer, Application()   {
    override val gson: Gson = Gson()

    override val services: AppServices = AppServices(gson = gson)
}
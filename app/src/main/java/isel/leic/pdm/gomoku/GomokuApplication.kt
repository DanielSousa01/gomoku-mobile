package isel.leic.pdm.gomoku

import android.app.Application
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import isel.leic.pdm.gomoku.core.DependenciesContainer
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import isel.leic.pdm.gomoku.infrastructure.UserInfoDataStore
import okhttp3.OkHttpClient

class GomokuApplication : DependenciesContainer, Application() {

    private val dataStore: DataStore<Preferences> by preferencesDataStore(
        name = "user_info"
    )

    override val gson: Gson = Gson()

    override val client = OkHttpClient.Builder().build()

    override val services: AppServices = AppServices(client, gson)

    override val userInfoRepository: UserInfoRepository
        get() = UserInfoDataStore(dataStore)
}
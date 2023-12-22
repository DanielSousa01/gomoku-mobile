package isel.leic.pdm.gomoku.core

import com.google.gson.Gson
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import okhttp3.OkHttpClient

interface DependenciesContainer {
    val gson: Gson
    val client: OkHttpClient
    val services: AppServices
    val userInfoRepository: UserInfoRepository
}
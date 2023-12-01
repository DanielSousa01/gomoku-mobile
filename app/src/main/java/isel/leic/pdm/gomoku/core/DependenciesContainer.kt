package isel.leic.pdm.gomoku.core

import com.google.gson.Gson
import okhttp3.OkHttpClient

interface DependenciesContainer {
    val gson : Gson
    val client : OkHttpClient
    val services: AppServices
}
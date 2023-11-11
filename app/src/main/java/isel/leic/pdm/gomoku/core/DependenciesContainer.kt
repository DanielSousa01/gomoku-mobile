package isel.leic.pdm.gomoku.core

import com.google.gson.Gson

interface DependenciesContainer {
    val gson : Gson
    val services: AppServices
}
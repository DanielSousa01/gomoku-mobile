package isel.leic.pdm.gomoku.home

import androidx.compose.runtime.mutableStateListOf
import isel.leic.pdm.gomoku.core.model.UserData

class HomeViewModel {
    val users = mutableStateListOf<UserData>()
}

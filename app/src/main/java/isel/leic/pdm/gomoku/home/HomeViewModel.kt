package isel.leic.pdm.gomoku.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.AppServices
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.model.UserData
import kotlinx.coroutines.launch

class HomeViewModel(services: AppServices) : AppViewModel(services) {
    var users by mutableStateOf(emptyList<UserData>())

    fun refreshLeaderboard() {
        viewModelScope.launch {
            users += UserData("User 1", (1..3000).random(), false)
        }
    }
}

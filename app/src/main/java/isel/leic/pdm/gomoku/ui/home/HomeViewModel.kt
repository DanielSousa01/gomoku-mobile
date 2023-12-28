package isel.leic.pdm.gomoku.ui.home

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.SessionInfoRepository
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.Loaded
import isel.leic.pdm.gomoku.domain.home.about.About
import isel.leic.pdm.gomoku.domain.home.leaderboard.Leaderboard
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.domain.loaded
import isel.leic.pdm.gomoku.domain.loading
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.service.AppServices
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val services: AppServices,
    private val sessionInfoRepository: SessionInfoRepository
) : AppViewModel() {

    private val _aboutFlow: MutableStateFlow<IOState<About?>> = MutableStateFlow(idle())
    private val _leaderboardFlow: MutableStateFlow<IOState<Leaderboard?>> =
        MutableStateFlow(idle())

    val userInfo: MutableState<UserInfo?> = mutableStateOf(null)
    val about: Flow<IOState<About?>> get() = _aboutFlow.asStateFlow()
    val leaderboard: Flow<IOState<Leaderboard?>> get() = _leaderboardFlow.asStateFlow()


    fun fetchAbout() {
        check(_aboutFlow.value is Idle) { "The view model is not in the idle state." }

        _aboutFlow.value = loading()
        viewModelScope.launch {
            val aboutResult = runCatching { services.homeServices.getAbout() }
            _aboutFlow.value = loaded(aboutResult)
        }
    }


    fun refreshLeaderboard() {
        check(_leaderboardFlow.value is Loaded) { "The view model is not loaded yet." }

        _leaderboardFlow.value = loading()
        viewModelScope.launch {
            val leaderboardResult = runCatching { services.homeServices.getLeaderboard() }
            _leaderboardFlow.value = loaded(leaderboardResult)
        }
    }

    fun fetchLeaderboard() {
        check(_leaderboardFlow.value is Idle) { "The view model is not in the idle state." }

        _leaderboardFlow.value = loading()
        viewModelScope.launch {
            val leaderboardResult = runCatching { services.homeServices.getLeaderboard() }
            _leaderboardFlow.value = loaded(leaderboardResult)
        }
    }

    fun getUserInfo() {
        viewModelScope.launch {
            val userInfoResult = runCatching { sessionInfoRepository.getUserInfo() }
            userInfo.value = userInfoResult.getOrNull()
        }
    }

    fun logout() {
        val internalUserInfo = checkNotNull(userInfo.value) { "The user is not logged in." }

        viewModelScope.launch {

            runCatching {
                services.userServices.logout(internalUserInfo.accessToken)
            }
                .onSuccess {
                    sessionInfoRepository.clearUserInfo()
                    userInfo.value = null
                }
                .onFailure {
//                  TODO: Handle error
                    Log.e("HomeViewModel", "Failed to logout user.", it)
                }
        }
    }

    fun validateToken(redirectSuccess: () -> Unit = {}, redirectFailure: () -> Unit = {}) {
        val internalUserInfo = checkNotNull(userInfo.value) { "The user is not logged in." }

        viewModelScope.launch {
            runCatching {
                services.userServices.validateToken(internalUserInfo.accessToken)
            }
                .onSuccess {
                    redirectSuccess()
                }
                .onFailure {
                    sessionInfoRepository.clearUserInfo()
                    redirectFailure()
                }
        }
    }
}

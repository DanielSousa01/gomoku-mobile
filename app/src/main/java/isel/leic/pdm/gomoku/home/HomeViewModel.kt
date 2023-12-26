package isel.leic.pdm.gomoku.home

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.GomokuViewModel
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.Loaded
import isel.leic.pdm.gomoku.domain.home.about.AboutModel
import isel.leic.pdm.gomoku.domain.home.leaderboard.LeaderboardModel
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.domain.loaded
import isel.leic.pdm.gomoku.domain.loading
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val services: AppServices,
    private val userInfoRepository: UserInfoRepository
) : GomokuViewModel() {

    private val _aboutFlow: MutableStateFlow<IOState<AboutModel?>> = MutableStateFlow(idle())
    private val _leaderboardFlow: MutableStateFlow<IOState<LeaderboardModel?>> =
        MutableStateFlow(idle())


    val about: Flow<IOState<AboutModel?>> get() = _aboutFlow.asStateFlow()
    val leaderboard: Flow<IOState<LeaderboardModel?>> get() = _leaderboardFlow.asStateFlow()

    val userInfo: MutableState<UserInfo?> = mutableStateOf(null)



    fun fetchAbout() {
        check(_aboutFlow.value is Idle) { "The view model is not in the idle state." }

        _aboutFlow.value = loading()
        viewModelScope.launch {
            val aboutResult = runCatching { services.homeServices.getAbout() }
            _aboutFlow.value = loaded(aboutResult)
        }
    }


    fun refreshLeaderboard(){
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
          val userInfoResult =  runCatching { userInfoRepository.getUserInfo() }
            //TODO(Check if this is the correct way to handle this)
            userInfo.value = userInfoResult.getOrNull()
        }
    }

    fun resetToIdle(target: String) {
        when (target) {
            "about" -> {
                check(_aboutFlow.value is Loaded) { "The view model is not loaded yet." }
                _aboutFlow.value = idle()
            }

            "leaderboard" -> {
                check(_leaderboardFlow.value is Loaded) { "The view model is not loaded yet." }
                _leaderboardFlow.value = idle()
            }

        }
    }

    fun logout() {

        viewModelScope.launch {
//            userInfoRepository.clearUserInfo()
//            userInfo.value = null

           val userInfoTemp = checkNotNull(userInfo.value) {"The user is not logged in."}

            val logoutResult = runCatching {
                services.authServices.logout(userInfoTemp.accessToken)
            }
            logoutResult.fold(
                onSuccess = {
                    userInfoRepository.clearUserInfo()
                    userInfo.value = null
                },
                onFailure = {
                    //TODO: Handle error
                }
            )
        }
    }





}

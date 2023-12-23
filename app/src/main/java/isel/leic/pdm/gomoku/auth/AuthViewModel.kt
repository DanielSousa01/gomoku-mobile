package isel.leic.pdm.gomoku.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.GomokuViewModel
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import kotlinx.coroutines.launch

class AuthViewModel(
    private val services: AppServices,
    private val userInfoRepository: UserInfoRepository
) : GomokuViewModel() {
    private var _state by mutableStateOf(AuthState.IDLE)

    val state get() = _state

    fun login(username: String, password: String) {
        check(_state == AuthState.IDLE) { "The view model is not in the idle state." }

        _state = AuthState.LOADING
        viewModelScope.launch {
            val loginResult = runCatching {
                services.authServices.login(username, password)
            }
            loginResult.fold(
                onSuccess = {
//                  TODO: check the way we store the username
                    val userInfo = UserInfo(
                        id = it.userId,
                        username = username,
                        accessToken = it.token
                    )

                    userInfoRepository.setUserInfo(userInfo)
                    _state = AuthState.LOADED
                },
                onFailure = {
//                   TODO: Handle error
                }
            )
        }
    }

    fun signUp(username: String, password: String) {
        check(_state == AuthState.IDLE) { "The view model is not in the idle state." }

        _state = AuthState.LOADING
        viewModelScope.launch {
            val signUpResult = runCatching {
                services.authServices.signUp(username, password)
            }
            signUpResult.fold(
                onSuccess = {
                    _state = AuthState.LOADED
                },
                onFailure = {
//                   TODO: Handle error
                }
            )
        }
    }

    //  TODO: check if this is the correct module to implement logout maybe it should be in the home module
    fun logout() {
        check(_state == AuthState.IDLE) { "The view model is not in the idle state." }

        _state = AuthState.LOADING
        viewModelScope.launch {
            val userInfo = userInfoRepository.getUserInfo()

            checkNotNull(userInfo) { "User info is null" }

            val logoutResult = runCatching {
                services.authServices.logout(userInfo.accessToken)
            }
            logoutResult.fold(
                onSuccess = {
                    userInfoRepository.clearUserInfo()
                    _state = AuthState.LOADED
                },
                onFailure = {
//                   TODO: Handle error
                }
            )
        }
    }

//  TODO: implement validate token
//  TODO: implement get user details

    fun resetStateToIdle() {
        check(_state != AuthState.IDLE) { "The view model is already in the idle state." }

        _state = AuthState.IDLE
    }

    //   TODO: check states
    enum class AuthState {
        IDLE, LOADING, LOADED
    }

}
package isel.leic.pdm.gomoku.auth

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.GomokuViewModel
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.domain.loaded
import isel.leic.pdm.gomoku.domain.loading
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import kotlinx.coroutines.launch

class AuthViewModel(
    private val services: AppServices,
    private val userInfoRepository: UserInfoRepository
) : GomokuViewModel() {
    private var _state: MutableState<IOState<Unit>> = mutableStateOf(idle())

    val state get() = _state.value

    fun login(username: String, password: String) {
        check(_state.value is Idle) { "The view model is not in the idle state." }

        _state.value = loading()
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
                    _state.value = loaded(Result.success(Unit))
                },
                onFailure = {
                    _state.value = loaded(Result.failure(it))
                }
            )
        }
    }

    fun signUp(username: String, password: String) {
        check(_state.value is Idle) { "The view model is not in the idle state." }

        _state.value = loading()
        viewModelScope.launch {
            val signUpResult = runCatching {
                services.authServices.signUp(username, password)
            }
            signUpResult.fold(
                onSuccess = {
                    _state.value = loaded(Result.success(Unit))
                },
                onFailure = {
                    _state.value = loaded(Result.failure(it))
                }
            )
        }
    }

    //  TODO: check if this is the correct module to implement logout maybe it should be in the home module
    fun logout() {
        check(_state.value is Idle) { "The view model is not in the idle state." }

        _state.value = loading()
        viewModelScope.launch {
            val userInfo = userInfoRepository.getUserInfo()

            checkNotNull(userInfo) { "User info is null" }

            val logoutResult = runCatching {
                services.authServices.logout(userInfo.accessToken)
            }
            logoutResult.fold(
                onSuccess = {
                    userInfoRepository.clearUserInfo()
                    _state.value = loaded(Result.success(Unit))
                },
                onFailure = {
                    _state.value = loaded(Result.failure(it))
                }
            )
        }
    }

//  TODO: implement validate token
//  TODO: implement get user details

    fun resetStateToIdle() {
        check(_state.value !is Idle) { "The view model is already in the idle state." }

        _state.value = idle()
    }
}
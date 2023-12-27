package isel.leic.pdm.gomoku.ui.auth

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.SessionInfoRepository
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.domain.loaded
import isel.leic.pdm.gomoku.domain.loading
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.service.AppServices
import kotlinx.coroutines.launch

class AuthViewModel(
    private val services: AppServices,
    private val sessionInfoRepository: SessionInfoRepository
) : AppViewModel() {
    private var _state: MutableState<IOState<Unit>> = mutableStateOf(idle())

    val state get() = _state.value

    fun login(username: String, password: String) {
        check(_state.value is Idle) { "The view model is not in the idle state." }

        _state.value = loading()
        viewModelScope.launch {
            val loginResult = runCatching {
                services.userServices.login(username, password)
            }
            loginResult.fold(
                onSuccess = {
                    val userInfo = UserInfo(
                        id = it.userId,
                        username = username,
                        accessToken = it.token
                    )

                    sessionInfoRepository.setUserInfo(userInfo)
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
                services.userServices.signUp(username, password)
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

//  TODO: implement validate token

    fun resetStateToIdle() {
        check(_state.value !is Idle) { "The view model is already in the idle state." }

        _state.value = idle()
    }
}
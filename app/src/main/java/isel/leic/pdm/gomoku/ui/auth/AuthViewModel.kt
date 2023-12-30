package isel.leic.pdm.gomoku.ui.auth

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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
    var state: IOState<Unit> by mutableStateOf(idle())
        private set

    var username by mutableStateOf("")
    var password by mutableStateOf("")
    var passwordConfirmation by mutableStateOf("")
    var isSignUp by mutableStateOf(false)


    fun login(username: String, password: String) {
        check(state is Idle) { "The view model is not in the idle state." }

        state = loading()
        viewModelScope.launch {
            runCatching {
                services.userServices.login(username, password)
            }
                .onSuccess {
                    sessionInfoRepository.setUserInfo(
                        UserInfo(
                            id = it.userId,
                            username = username,
                            accessToken = it.token
                        )
                    )
                    state = loaded(Result.success(Unit))
                }
                .onFailure {
                    state = loaded(Result.failure(it))
                    Log.e("AuthViewModel", "Error logging in.", it)
                }
        }
    }

    fun signUp(username: String, password: String) {
        check(state is Idle) { "The view model is not in the idle state." }

        state = loading()
        viewModelScope.launch {
            runCatching {
                services.userServices.signUp(username, password)
            }
                .onSuccess { state = loaded(Result.success(Unit)) }
                .onFailure {
                    state = loaded(Result.failure(it))
                    Log.e("AuthViewModel", "Error signing up.", it)
                }
        }
    }

    fun resetStateToIdle() {
        check(state !is Idle) { "The view model is already in the idle state." }

        state = idle()
    }
}
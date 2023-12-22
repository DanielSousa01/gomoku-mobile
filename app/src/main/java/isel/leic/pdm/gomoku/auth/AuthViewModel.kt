package isel.leic.pdm.gomoku.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.GomokuViewModel
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.core.session.SessionManager
import kotlinx.coroutines.launch

class AuthViewModel(
    private val services: AppServices,
    private val sessionManager: SessionManager
) : GomokuViewModel(services) {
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
                    sessionManager.setSession(it.token, it.userId, "tempUsername")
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
//                  TODO: check if is correct way to handle this
                    _state = AuthState.IDLE
                },
                onFailure = {
//                   TODO: Handle error
                }
            )
        }
    }

    //  TODO: Check if we pass the token correctly in the params
    fun logout(token: String) {
        check(_state == AuthState.IDLE) { "The view model is not in the idle state." }

        _state = AuthState.LOADING
        viewModelScope.launch {
            val logoutResult = runCatching {
                services.authServices.logout(token)
            }
            logoutResult.fold(
                onSuccess = {
                    sessionManager.clearSession()
                    _state = AuthState.IDLE
                },
                onFailure = {
//                   TODO: Handle error
                }
            )
        }
    }

//  TODO: implement validate token
//  TODO: implement get user details

    enum class AuthState {
        IDLE, LOADING, LOADED
    }

}
package isel.leic.pdm.gomoku.ui.game.setup

import android.util.Log
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.SessionInfoRepository
import isel.leic.pdm.gomoku.domain.GomokuExceptions.AuthenticationException
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.game.Player.BLACK
import isel.leic.pdm.gomoku.domain.game.Player.WHITE
import isel.leic.pdm.gomoku.domain.game.setup.JoinGame
import isel.leic.pdm.gomoku.domain.game.setup.LobbyRules
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.domain.loaded
import isel.leic.pdm.gomoku.domain.loading
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.service.AppServices
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GameSetupViewModel(
    private val services: AppServices,
    private val sessionInfoRepository: SessionInfoRepository
) : AppViewModel() {

    private val _gameOptions: MutableStateFlow<IOState<LobbyRules?>> = MutableStateFlow(idle())
    private val _gameState: MutableStateFlow<IOState<Unit>> =
        MutableStateFlow(idle())

    val gameOptions: Flow<IOState<LobbyRules?>> get() = _gameOptions.asStateFlow()
    val gameState: Flow<IOState<Unit>> get() = _gameState.asStateFlow()

    fun getOptions() {
        check(_gameOptions.value is Idle) { "The view model is not in the idle state." }

        _gameOptions.value = loading()
        viewModelScope.launch {
            val gameOptionsResult = runCatching { services.gameServices.getGameOptions() }
            _gameOptions.value = loaded(gameOptionsResult)
        }
    }

    fun joinGame(joinGame: JoinGame) {
        check(_gameState.value is Idle) { "The view model is not in the idle state." }

        _gameState.value = loading()
        viewModelScope.launch {
            val userInfo =
                sessionInfoRepository.getUserInfo() ?: throw AuthenticationException()

            runCatching {
                services.gameServices.joinGame(userInfo.accessToken, joinGame)
            }
                .onSuccess {
                    if (it.rules == null) {
                        sessionInfoRepository.setGameId(it.id)
                        getLobbyInfo(userInfo, it.id)
                    } else {
                        sessionInfoRepository.setGameId(it.id)
                        if (it.black == userInfo.id) sessionInfoRepository.setGameSide(BLACK)
                        else sessionInfoRepository.setGameSide(WHITE)
                    }
                    _gameState.value = loaded(Result.success(Unit))
                }
                .onFailure {
                    Log.e("GameServices", "fetchJoinGame: $it")
                    _gameState.value = loaded(Result.failure(it))
                }
        }
    }

    fun resetGameState() {
        _gameState.value = idle()
    }

    private suspend fun getLobbyInfo(userInfo: UserInfo, gameId: String) {
        var polling = true
        while (polling) {
            runCatching {
                services.gameServices.getLobbyInfo(userInfo.accessToken, gameId)
            }
                .onSuccess { gameInfo ->
                    if (gameInfo != null) {
                        if (gameInfo.black == userInfo.id)
                            sessionInfoRepository.setGameSide(BLACK)
                        else
                            sessionInfoRepository.setGameSide(WHITE)
                        polling = false
                    }
                }
                .onFailure {
                    Log.e("GameServices", "fetchLobbyInfo: $it")
                    _gameState.value = loaded(Result.failure(it))
                }
            delay(2000)
        }
    }


}
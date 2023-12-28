package isel.leic.pdm.gomoku.ui.game.setup

import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.SessionInfoRepository
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.game.GameInfo
import isel.leic.pdm.gomoku.domain.game.GamePlayerInfo
import isel.leic.pdm.gomoku.domain.game.GameRules
import isel.leic.pdm.gomoku.domain.game.JoinGame
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.domain.loaded
import isel.leic.pdm.gomoku.domain.loading
import isel.leic.pdm.gomoku.service.AppServices
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GameSetupViewModel(
    private val services: AppServices,
    private val sessionInfoRepository: SessionInfoRepository
) : AppViewModel() {

    private val _gameOptions: MutableStateFlow<IOState<GameRules?>> = MutableStateFlow(idle())
    private val _gameDetails: MutableStateFlow<IOState<GameInfo.GameDetails?>> = MutableStateFlow(idle())

    val gameOptions: Flow<IOState<GameRules?>> get() = _gameOptions.asStateFlow()
    val gameDetails: Flow<IOState<GameInfo.GameDetails?>> get() = _gameDetails.asStateFlow()
    fun fetchOptions() {
        check(_gameOptions.value is Idle) { "The view model is not in the idle state." }

        _gameOptions.value = loading()
        viewModelScope.launch {
            val gameOptionsResult = runCatching { services.gameServices.getGameOptions() }
            _gameOptions.value = loaded(gameOptionsResult)
        }
    }

    fun fetchJoinGame(
        joinGame: JoinGame
    ) {
        check(_gameDetails.value is Idle) { "The view model is not in the idle state." }
        _gameDetails.value = loading()
        viewModelScope.launch {
            val userInfo = checkNotNull(sessionInfoRepository.getUserInfo() )
            val gameOptionsResult = runCatching {

                services.gameServices.joinGame(userInfo.accessToken,joinGame)
            }
            gameOptionsResult.fold(
                onSuccess = {

                    if(it.black == userInfo.id) {
                        sessionInfoRepository.setGameInfo(GamePlayerInfo(it.id, 'B'))
                    }else {
                        sessionInfoRepository.setGameInfo(GamePlayerInfo(it.id, 'W'))
                    }

                    _gameDetails.value = loaded(Result.success(it))

                },
                onFailure = {
                    _gameDetails.value = loaded(Result.failure(it))
                }
            )
        }
    }


    fun getGameDetails() {
        _gameDetails.value = loading()
        viewModelScope.launch {
            val gameOptionsResult = runCatching {
                val gameId = checkNotNull(sessionInfoRepository.getGameInfo()?.id)

                services.gameServices.getGameInfo(gameId)
            }
            gameOptionsResult.fold(
                onSuccess = {
                    if (it.black!=null && it.white!=null) {
                        _gameDetails.value = loaded(Result.success(it))
                    }
                },
                onFailure = {
                    _gameDetails.value = loaded(Result.failure(it))
                }
            )
        }
    }

}
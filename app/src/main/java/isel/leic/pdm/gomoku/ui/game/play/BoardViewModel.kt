package isel.leic.pdm.gomoku.ui.game.play

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.SessionInfoRepository
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.game.GamePlayerInfo
import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.domain.game.Player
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

class BoardViewModel(
    private val services: AppServices,
    private val sessionInfoRepository: SessionInfoRepository
) : AppViewModel() {

    var userInfo: UserInfo? by mutableStateOf(null)
        private set
    var gameInfo: GamePlayerInfo? by mutableStateOf(null)
        private set

    private var _gameDetailsState: MutableStateFlow<IOState<Unit>> = MutableStateFlow(idle())
    val gameDetailsState: Flow<IOState<Unit>> get() = _gameDetailsState.asStateFlow()

    private var polling = true

    var boardSize: Int? = null
        private set
    var turn: Player? by mutableStateOf(null)
        private set
    var moves: List<MoveDetails> by mutableStateOf(mutableListOf())
        private set
    var selectedPiece: MoveDetails? by mutableStateOf(null)
        private set

    fun updateSelectedPiece(piece: MoveDetails) {
        selectedPiece = piece
    }

    fun getSessionInfo() {
        viewModelScope.launch {
            userInfo = sessionInfoRepository.getUserInfo()
            gameInfo = sessionInfoRepository.getGameInfo()
        }
    }

    fun getGameDetails() {
        val userInfo = checkNotNull(userInfo) { "User info is null." }
        val gameInfo = checkNotNull(gameInfo) { "Game info is null." }

        _gameDetailsState.value = loading()
        viewModelScope.launch {
            while (polling) {
                runCatching {
                    services.gameServices.getGameDetails(userInfo.accessToken, gameInfo.id)
                }
                    .onSuccess {
                        if (boardSize == null) boardSize = it.rules.boardSize
                        if (turn != it.currPlayer) turn = it.currPlayer
                        moves = it.moves
                        _gameDetailsState.value = loaded(Result.success(Unit))
                    }
                    .onFailure {
//                      TODO: Handle failure
                        polling = false
                        _gameDetailsState.value = loaded(Result.failure(it))
                    }
                delay(2000)
            }
        }
    }

    fun playMove() {
        if (selectedPiece != null) {
            moves + selectedPiece
            selectedPiece = null
        }
    }

}
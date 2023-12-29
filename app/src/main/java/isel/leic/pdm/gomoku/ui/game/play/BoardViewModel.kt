package isel.leic.pdm.gomoku.ui.game.play

import android.util.Log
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
import isel.leic.pdm.gomoku.domain.game.play.GameDetails
import isel.leic.pdm.gomoku.domain.getOrNull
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


    private var _gameDetailsState: MutableStateFlow<IOState<Unit>> = MutableStateFlow(idle())
    val gameDetailsState: Flow<IOState<Unit>> get() = _gameDetailsState.asStateFlow()

    private var polling = true

    var boardSize: Int? = null
        private set
    var side: Player? = null
        private set
    var isWin: Boolean = false
        private set
    var winner: Player? by mutableStateOf(null)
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
    fun resetGameInfo (){
        viewModelScope.launch{
            sessionInfoRepository.clearGameInfo()
        }

    }


    fun getGameDetails() {
        _gameDetailsState.value = loading()
        viewModelScope.launch {
            val userInfo = checkNotNull(sessionInfoRepository.getUserInfo()) { "User info is null." }
            val gameInfo = checkNotNull(sessionInfoRepository.getGameInfo()) { "Game info is null." }
            while (polling && !isWin) {
                runCatching {
                    services.gameServices.getGameDetails(userInfo.accessToken, gameInfo.id)
                }
                    .onSuccess {
                        if (boardSize == null) boardSize = it.rules.boardSize
                        if (turn != it.currPlayer) turn = it.currPlayer
                        if (side == null) side = gameInfo.side
                        isWin(it)
                        Log.v("Winner", winner.toString())
                        Log.v("isWin", isWin.toString())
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
        viewModelScope.launch {
            val userInfo =
                checkNotNull(sessionInfoRepository.getUserInfo()) { "User info is null." }
            val gameInfo =
                checkNotNull(sessionInfoRepository.getGameInfo()) { "Game info is null." }
            runCatching {
               val move = selectedPiece
                if(move != null)
                    services.gameServices.playMove(userInfo.accessToken,gameInfo.id,move.x,move.y)
            }
                .onSuccess {
                    //TODO: Corrigir
                    moves + selectedPiece
                    selectedPiece = null
                }
                .onFailure {
                    //TODO: Handle failure
            }
        }
    }

    private fun isWin(gameDetails : GameDetails){
        isWin = gameDetails.status.contains("WON")
        if(isWin){
            winner = if(gameDetails.status.substringBefore("_WON")
                .contains("BLACK"))
                Player.BLACK
            else
                Player.WHITE
        }
    }

    fun resignGame() {
        viewModelScope.launch {
            val userInfo =
                checkNotNull(sessionInfoRepository.getUserInfo()) { "User info is null." }
            val gameInfo =
                checkNotNull(sessionInfoRepository.getGameInfo()) { "Game info is null." }
            runCatching {
                services.gameServices.resign(userInfo.accessToken, gameInfo.id)
            }
                .onSuccess {
                    sessionInfoRepository.clearGameInfo()
                }
                .onFailure {
                    //Todo: Handle failure
                }
        }
    }

}
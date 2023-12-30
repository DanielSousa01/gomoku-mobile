package isel.leic.pdm.gomoku.ui.game.play

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.SessionInfoRepository
import isel.leic.pdm.gomoku.domain.GomokuExceptions.AuthenticationException
import isel.leic.pdm.gomoku.domain.GomokuExceptions.InvalidGameException
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.game.MoveDetails
import isel.leic.pdm.gomoku.domain.game.Player
import isel.leic.pdm.gomoku.domain.game.play.GameDetails
import isel.leic.pdm.gomoku.domain.game.play.PlayMove
import isel.leic.pdm.gomoku.domain.game.play.PlayerDetails
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.domain.loaded
import isel.leic.pdm.gomoku.domain.loading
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

    private var _ownUserDetailsState: MutableStateFlow<PlayerDetails?> = MutableStateFlow(null)

    private var _oppntUserDetailsState: MutableStateFlow<PlayerDetails?> = MutableStateFlow(null)
    val playerADetailsState: Flow<PlayerDetails?> get() = _ownUserDetailsState.asStateFlow()
    val playerBDetailsState: Flow<PlayerDetails?> get() = _oppntUserDetailsState.asStateFlow()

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
    var selectedPiece: PlayMove? by mutableStateOf(null)
        private set
    private var gamePlayersIDs: List<Int> by mutableStateOf(mutableListOf())


    fun updateSelectedPiece(piece: PlayMove) {
        selectedPiece = piece
    }


    fun cleanGameInfo() {
        viewModelScope.launch {
            sessionInfoRepository.clearGameInfo()
        }
    }

    fun getGameDetails() {
        _gameDetailsState.value = loading()
        viewModelScope.launch {
            val userInfo =
                sessionInfoRepository.getUserInfo() ?: throw AuthenticationException()
            val gameInfo =
                sessionInfoRepository.getGameInfo() ?: throw InvalidGameException()
            while (polling && !isWin) {
                runCatching {
                    services.gameServices.getGameDetails(userInfo.accessToken, gameInfo.id)
                }
                    .onSuccess {
                        if (boardSize == null) boardSize = it.rules.boardSize
                        if (turn != it.currPlayer) turn = it.currPlayer
                        if (side == null) side = gameInfo.side
                        isWin(it)
                        updatePlayersInfoIDs(it)
                        getGamePlayersInfo()

                        if (it.moves.firstOrNull { move -> move.x == selectedPiece?.x && move.y == selectedPiece?.y } != null)
                            selectedPiece = null

                        moves = it.moves
                        _gameDetailsState.value = loaded(Result.success(Unit))
                    }
                    .onFailure {
                        polling = false
                        _gameDetailsState.value = loaded(Result.failure(it))
                        Log.e("BoardViewModel", "Failed to get game details.", it)
                    }
                delay(2000)
            }
        }
    }

    fun playMove() {
        viewModelScope.launch {
            val userInfo =
                sessionInfoRepository.getUserInfo() ?: throw AuthenticationException()
            val gameInfo =
                sessionInfoRepository.getGameInfo() ?: throw InvalidGameException()
            runCatching {
                val move = selectedPiece
                if (move != null)
                    services.gameServices.playMove(
                        userInfo.accessToken,
                        gameInfo.id,
                        move.x,
                        move.y
                    )
            }
                .onSuccess {
                    moves + selectedPiece
                    selectedPiece = null
                }
                .onFailure {
                    Log.e("BoardViewModel", "Failed to play move.", it)
                }
        }
    }

    private fun isWin(gameDetails: GameDetails) {
        isWin = gameDetails.status.contains("WON")
        if (isWin) {
            winner = if (gameDetails.status.substringBefore("_WON")
                    .contains("BLACK")
            )
                Player.BLACK
            else
                Player.WHITE
        }
    }

    fun resignGame() {
        viewModelScope.launch {
            val userInfo =
                sessionInfoRepository.getUserInfo() ?: throw AuthenticationException()
            val gameInfo =
                sessionInfoRepository.getGameInfo() ?: throw InvalidGameException()
            runCatching {
                services.gameServices.resign(userInfo.accessToken, gameInfo.id)
            }
                .onSuccess {
                    sessionInfoRepository.clearGameInfo()
                }
                .onFailure {
                    Log.e("BoardViewModel", "Failed to resign game.", it)
                }
        }
    }

    private fun updatePlayersInfoIDs(gameDetails: GameDetails) {
        gameDetails.black.let {
            gamePlayersIDs += it
        }
        gameDetails.white.let {
            gamePlayersIDs += it
        }
    }

    private suspend fun getGamePlayersInfo() {
        val userInfo =
            checkNotNull(sessionInfoRepository.getUserInfo()) { "User info is null." }
        val playerDetails = runCatching {
            if (userInfo.id == gamePlayersIDs.first())
                services.gameServices.getPlayersDetails(gamePlayersIDs.first())
            else
                services.gameServices.getPlayersDetails(gamePlayersIDs.last())
        }
        _ownUserDetailsState.value = playerDetails.getOrNull()

        val playerBDetails = runCatching {
            if (userInfo.id != gamePlayersIDs.first())
                services.gameServices.getPlayersDetails(gamePlayersIDs.first())
            else
                services.gameServices.getPlayersDetails(gamePlayersIDs.last())
        }
        _oppntUserDetailsState.value = playerBDetails.getOrNull()
    }

}
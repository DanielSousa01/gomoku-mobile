package isel.leic.pdm.gomoku.ui.game.play

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.AppViewModel
import isel.leic.pdm.gomoku.core.SessionInfoRepository
import isel.leic.pdm.gomoku.service.AppServices
import isel.leic.pdm.gomoku.ui.game.play.model.Piece
import isel.leic.pdm.gomoku.ui.game.setup.model.SetupInfo
import kotlinx.coroutines.launch

class BoardViewModel(
    private val services: AppServices,
    private val sessionInfoRepository: SessionInfoRepository
) : AppViewModel() {

    var selectedPiece: Piece? by mutableStateOf(null)
        private set
    var pieces: List<Piece> by mutableStateOf(emptyList())
        private set
    var isBlackTurn: Boolean by mutableStateOf(true)
        private set

    fun fetchGameInfo(setupInfo: SetupInfo) {
        viewModelScope.launch {
            val gameInfo = services.gameServices.fetchGameInfo(setupInfo)
            pieces = gameInfo.pieces
            isBlackTurn = false
        }
    }

    fun updateSelectedPiece(piece: Piece) {
        selectedPiece = piece
    }


    fun play() {
        if (selectedPiece != null) {
            pieces = pieces + selectedPiece!!
            selectedPiece = null
            isBlackTurn = !isBlackTurn
        }
    }

}
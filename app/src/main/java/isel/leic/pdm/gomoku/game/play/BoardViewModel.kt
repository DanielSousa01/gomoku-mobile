package isel.leic.pdm.gomoku.game.play

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import isel.leic.pdm.gomoku.core.GomokuViewModel
import isel.leic.pdm.gomoku.core.services.AppServices
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import isel.leic.pdm.gomoku.game.play.model.Piece
import isel.leic.pdm.gomoku.game.setup.model.SetupInfo
import kotlinx.coroutines.launch

class BoardViewModel(
    private val services: AppServices,
    private val userInfoRepository: UserInfoRepository
) : GomokuViewModel() {

    var selectedPiece: Piece? by mutableStateOf(null)
        private set
    var pieces: List<Piece> by mutableStateOf(emptyList())
        private set
    var isBlackTurn: Boolean by mutableStateOf(true)
        private set

    fun fetchGameInfo(setupInfo: SetupInfo) {
        viewModelScope.launch {
            val gameInfo = services.webBoardServices.fetchGameInfo(setupInfo)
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
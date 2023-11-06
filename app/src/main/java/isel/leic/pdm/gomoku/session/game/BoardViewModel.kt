package isel.leic.pdm.gomoku.session.game

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import isel.leic.pdm.gomoku.session.game.model.Piece
import isel.leic.pdm.gomoku.session.game.services.WebBoardServices
import isel.leic.pdm.gomoku.session.model.SetupInfo
import kotlinx.coroutines.launch

class BoardViewModel(private val services: WebBoardServices) : ViewModel() {

    companion object {
        fun factory(services: WebBoardServices) = viewModelFactory {
            initializer {
                BoardViewModel(services)
            }
        }
    }

    var selectedPiece: Piece? by mutableStateOf(null)
        private set
    var pieces: List<Piece> by mutableStateOf(emptyList<Piece>())
        private set
    var isBlackTurn: Boolean by mutableStateOf(true)
        private set
    fun fetchGameInfo(setupInfo : SetupInfo ) {
        viewModelScope.launch {
            val gameInfo = services.fetchGameInfo(setupInfo)
            pieces = gameInfo.pieces
            isBlackTurn = false
        }
    }

    fun updateSelectedPiece(piece: Piece){
        selectedPiece = piece
    }


    fun play(){
        if(selectedPiece != null){
            pieces = pieces + selectedPiece!!
            selectedPiece = null
            isBlackTurn = !isBlackTurn
        }
    }

}
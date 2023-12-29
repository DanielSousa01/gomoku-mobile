package isel.leic.pdm.gomoku.ui.game.play

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.ui.UiUtils
import isel.leic.pdm.gomoku.ui.app.features.LoadingScreen

class BoardActivity : AppActivity() {

    private val viewModel by buildViewModel(::BoardViewModel)

    companion object {
        fun navigate(context: Context) {
            with(context) {
                val intent = Intent(this, BoardActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val gameDetails by viewModel.gameDetailsState.collectAsStateWithLifecycle(idle())

            val selectedPiece = viewModel.selectedPiece

            val userInfo = viewModel.userInfo
            val gameInfo = viewModel.gameInfo

            if (userInfo == null && gameInfo == null) viewModel.getSessionInfo()
            if (userInfo != null && gameInfo != null) viewModel.getGameDetails()

            UiUtils.handleLoadedState(
                state = gameDetails,
                onLoaded = {
                    val boardSize = checkNotNull(viewModel.boardSize) { "Board size is null." }
                    val turn = checkNotNull(viewModel.turn) { "Turn is null." }
                    val moves = viewModel.moves

                    BoardView(
                        boardSize = boardSize,
                        turn = turn,
                        moves = moves,
                        side = checkNotNull(gameInfo?.side) { "Side is null." },
                        selectedPiece = selectedPiece,
                        onSelectPiece = viewModel::updateSelectedPiece
                    )
                },
                onLoading = {
                    LoadingScreen()
                },
                onErrorTitle = "Error loading game details",
                onErrorRetry = { viewModel.getGameDetails() }
            ) {

            }

        }
    }

}




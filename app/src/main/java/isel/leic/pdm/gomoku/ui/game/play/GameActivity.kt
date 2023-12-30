package isel.leic.pdm.gomoku.ui.game.play

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.ui.UiUtils
import isel.leic.pdm.gomoku.ui.app.features.LoadingScreen
import isel.leic.pdm.gomoku.ui.home.HomeActivity
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

class GameActivity : AppActivity() {

    private val viewModel by buildViewModel(::BoardViewModel)

    companion object {
        fun navigate(context: Context) {
            with(context) {
                val intent = Intent(this, GameActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val gameDetailsState by viewModel.gameDetailsState.collectAsStateWithLifecycle(idle())
            val ownUserDetailsState by viewModel.playerADetailsState.collectAsStateWithLifecycle(
                null
            )
            val opponentDetailsState by viewModel.playerBDetailsState.collectAsStateWithLifecycle(
                null
            )
            val selectedPiece = viewModel.selectedPiece
            if (gameDetailsState is Idle) {
                viewModel.getGameDetails()
            }

            GomokuTheme {
                UiUtils.handleLoadedState(
                    state = gameDetailsState,
                    onLoaded = {
                        val boardSize = checkNotNull(viewModel.boardSize) { "Board size is null." }
                        val turn = checkNotNull(viewModel.turn) { "Turn is null." }
                        val moves = viewModel.moves

                        val ownDetails = checkNotNull(ownUserDetailsState) {
                            "The player A details are null."
                        }
                        val opponentDetails = checkNotNull(opponentDetailsState) {
                            "The player B details are null."
                        }

                        Log.v("BoardActivity", "ownDetails: $ownDetails")
                        Log.v("BoardActivity", "opponentDetails: $opponentDetails")
                        val playersDetails = listOf(ownDetails, opponentDetails)

                        BoardView(
                            boardSize = boardSize,
                            playersDetails = playersDetails,
                            isWin = viewModel.isWin,
                            winner = viewModel.winner,
                            turn = turn,
                            moves = moves,
                            side = checkNotNull(viewModel.side) { "Side is null." },
                            selectedPiece = selectedPiece,
                            onSelectPiece = viewModel::updateSelectedPiece,
                            onPlay = viewModel::playMove,
                            onResign = {
                                viewModel.resignGame()
                                navigateToLobby()
                            },
                            navigateToHome = {
                                navigateToLobby()
                                viewModel.cleanGameInfo()
                            }
                        )

                    },
                    onLoading = {
                        LoadingScreen()
                    },
                    onErrorTitle = "Error loading game details",
                    onErrorRetry = { viewModel.getGameDetails() }
                )
            }
        }
    }

    private fun navigateToLobby() {
        HomeActivity.navigate(this)
    }

}

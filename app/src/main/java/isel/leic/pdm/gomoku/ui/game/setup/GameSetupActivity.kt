package isel.leic.pdm.gomoku.ui.game.setup

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.domain.getOrNull
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.ui.UiUtils
import isel.leic.pdm.gomoku.ui.app.features.LoadingScreen
import isel.leic.pdm.gomoku.ui.game.play.BoardActivity
import isel.leic.pdm.gomoku.ui.game.setup.components.GameSetupView
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

class GameSetupActivity : AppActivity() {
    private val gameSetupViewModel by buildViewModel(::GameSetupViewModel)


    companion object {
        fun navigate(context: Context) {
            with(context) {
                val intent = Intent(this, GameSetupActivity::class.java)
                startActivity(intent)
            }
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContent {
            val gameOptionState by gameSetupViewModel.gameOptions.collectAsStateWithLifecycle(idle())
            val gameDetailsState by gameSetupViewModel.gameDetails.collectAsStateWithLifecycle(idle())
            gameSetupViewModel.fetchOptions()

            GomokuTheme {

                UiUtils.handleLoadedState(
                    state = gameOptionState,
                    onLoaded = {

                        val gameOptions = checkNotNull(gameOptionState.getOrNull()) {
                            "The GameOptions are null."
                        }
                        GameSetupView(
                            options = gameOptions,
                            onPlay = {joinGame ->
                                gameSetupViewModel.fetchJoinGame(joinGame)
                            }
                        )
                    },
                    onLoading = {
                        LoadingScreen()
                    },
                    onErrorTitle = "Error loading game options",
                    onErrorRetry = { gameSetupViewModel.fetchOptions() },
                    fallbackUi = {
                    }
                )
            }
        }
    }



}
package isel.leic.pdm.gomoku.ui.game.setup

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.domain.Idle
import isel.leic.pdm.gomoku.domain.getOrNull
import isel.leic.pdm.gomoku.domain.idle
import isel.leic.pdm.gomoku.ui.UiUtils
import isel.leic.pdm.gomoku.ui.app.features.LoadingScreen
import isel.leic.pdm.gomoku.ui.game.play.BoardActivity
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme

class GameSetupActivity : AppActivity() {

    private val viewModel by buildViewModel(::GameSetupViewModel)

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
            val gameOptionState by viewModel.gameOptions.collectAsStateWithLifecycle(idle())
            val gameState by viewModel.gameState.collectAsStateWithLifecycle(idle())

            if (gameOptionState is Idle) viewModel.getOptions()

            GomokuTheme {
                UiUtils.handleLoadedState(
                    state = gameOptionState,
                    onLoaded = {

                        val gameOptions = checkNotNull(gameOptionState.getOrNull()) {
                            "The GameOptions are null."
                        }
                        GameSetupView(
                            options = gameOptions,
                            onPlay = { joinGame ->
                                viewModel.joinGame(joinGame)
                            }
                        )
                    },
                    onLoading = {
                        LoadingScreen()
                    },
                    onErrorTitle = "Error loading game options",
                    onErrorRetry = { viewModel.getOptions() },
                )

                UiUtils.handleLoadedState(
                    state = gameState,
                    onLoaded = { /*TODO*/ },
                    onLoading = { LoadingScreen() },
                    onErrorRetry = { navigateToGame() },
                    onErrorTitle = "Error joining game"
                )


            }
        }
    }

    private fun navigateToGame() {
        BoardActivity.navigate(this)
    }


}
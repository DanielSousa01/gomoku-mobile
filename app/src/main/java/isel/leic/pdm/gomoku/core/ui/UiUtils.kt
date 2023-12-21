package isel.leic.pdm.gomoku.core.ui

import androidx.compose.runtime.Composable
import isel.leic.pdm.gomoku.core.ui.features.AppErrorScreen
import isel.leic.pdm.gomoku.core.ui.theme.rankColors
import isel.leic.pdm.gomoku.domain.IOState
import isel.leic.pdm.gomoku.domain.Loaded
import isel.leic.pdm.gomoku.domain.Loading

object UiUtils {

    object UIConfig {
        var board_size = 15
    }

    fun getRankColor(rank: Int) = rankColors.getOrNull(rank - 1) ?: rankColors.last()



    @Composable
    fun <T> handleLoadedState(
        state: IOState<T>,
        onLoaded: @Composable () -> Unit,
        onLoading: @Composable () -> Unit,
        onErrorTitle: String,
        onErrorRetry: () -> Unit,
        resetToIdle: () -> Unit = {},
        fallbackUi: @Composable () -> Unit = {}
    ) {
        when (state) {
            is Loaded -> {
                state.value.onSuccess {
                    onLoaded()
                }

                state.value.onFailure {
                    AppErrorScreen(
                        title = onErrorTitle,
                        onRetry = onErrorRetry
                    )
                }
                resetToIdle()
            }

            Loading -> onLoading()
            else -> fallbackUi()
        }
    }




}



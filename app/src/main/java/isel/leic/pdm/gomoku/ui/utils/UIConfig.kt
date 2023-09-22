package isel.leic.pdm.gomoku.ui.utils

/**
 * Saves Configuration for UI
 *
 */
object UIConfig {
    var board_size = 15

    fun getCellSize(displayMetrics: ScreenRes) : Float {
        return (displayMetrics.width/ board_size) / 2.5f
    }

}
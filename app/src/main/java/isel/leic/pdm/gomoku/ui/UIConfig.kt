package isel.leic.pdm.gomoku.ui

/**
 * Saves Configuration for UI
 *
 */
object UIConfig {
    const val BOARD_SIZE = 19

    fun getCellSize(displayMetrics: ScreenRes) : Float {
        return (displayMetrics.with / BOARD_SIZE) / 2.5f
    }

}
package isel.leic.pdm.gomoku.domain.game

enum class Player(val pc: Char) {
    BLACK('B'),
    WHITE('W');

    companion object {
        fun fromChar(pc: Char?): Player? = entries.firstOrNull { it.pc == pc }
    }
}
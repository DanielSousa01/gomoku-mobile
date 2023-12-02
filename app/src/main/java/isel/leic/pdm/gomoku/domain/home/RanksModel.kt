package isel.leic.pdm.gomoku.domain.home

data class RanksModel(
    val id : Int,
    val name: String,
    val wins : Int,
    val draws: Int,
    val losses : Int,
    val points : Int,
    val total : Int
)
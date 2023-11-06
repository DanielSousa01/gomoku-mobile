package isel.leic.pdm.gomoku.game.play.services

import isel.leic.pdm.gomoku.game.play.model.GameInfoDTO

interface BoardServices {

    suspend fun fetchGameInfo() : GameInfoDTO
}
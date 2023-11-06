package isel.leic.pdm.gomoku.session.game.services

import isel.leic.pdm.gomoku.session.game.model.GameInfoDTO

interface BoardServices {

    suspend fun fetchGameInfo() : GameInfoDTO
}
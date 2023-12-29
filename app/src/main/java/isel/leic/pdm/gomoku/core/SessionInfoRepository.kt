package isel.leic.pdm.gomoku.core

import isel.leic.pdm.gomoku.domain.game.GamePlayerInfo
import isel.leic.pdm.gomoku.domain.game.Player
import isel.leic.pdm.gomoku.domain.user.UserInfo

interface SessionInfoRepository {
    //  USER
    suspend fun getUserInfo(): UserInfo?
    suspend fun setUserInfo(userInfo: UserInfo)
    suspend fun clearUserInfo()

    //  GAME
    suspend fun getGameInfo(): GamePlayerInfo?
    suspend fun setGameId(gameId: String)
    suspend fun setGameSide(gameSide: Player)
    suspend fun clearGameInfo()

}
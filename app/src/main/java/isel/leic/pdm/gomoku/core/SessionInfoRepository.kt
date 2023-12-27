package isel.leic.pdm.gomoku.core

import isel.leic.pdm.gomoku.domain.game.GameInfo
import isel.leic.pdm.gomoku.domain.user.UserInfo

interface SessionInfoRepository {
    //  USER
    suspend fun getUserInfo(): UserInfo?
    suspend fun setUserInfo(userInfo: UserInfo)
    suspend fun clearUserInfo()

    //  GAME
    suspend fun getGameInfo(): GameInfo?
    suspend fun setGameInfo(gameInfo: GameInfo)
    suspend fun clearGameInfo()

}
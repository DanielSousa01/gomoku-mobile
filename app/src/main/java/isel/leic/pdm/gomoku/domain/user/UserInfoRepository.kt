package isel.leic.pdm.gomoku.domain.user

interface UserInfoRepository {
    suspend fun getUserInfo(): UserInfo?
    suspend fun setUserInfo(userInfo: UserInfo)
    suspend fun clearUserInfo()
}
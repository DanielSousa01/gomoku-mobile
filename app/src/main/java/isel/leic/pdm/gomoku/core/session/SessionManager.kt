package isel.leic.pdm.gomoku.core.session

//TODO: Check if we store more user information
interface SessionManager {
    val accessToken: String?
    val userId: Int?
    val username: String?

    fun isUserLoggedIn(): Boolean = accessToken != null

    fun setSession(accessToken: String, userId: Int, username: String)

    fun clearSession()
}
package isel.leic.pdm.gomoku.domain.user

data class AuthUser(
    val id: Int,
    val accessToken: String,
    val expirationDate: Long
)
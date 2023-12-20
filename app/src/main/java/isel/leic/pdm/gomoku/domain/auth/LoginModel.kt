package isel.leic.pdm.gomoku.domain.auth

data class LoginModel(
    val userId: Int,
    val token: String,
    val createdAt: Long,
    val lastUsedAt: Long
)

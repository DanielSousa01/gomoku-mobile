package isel.leic.pdm.gomoku.core.session

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class SessionManagerMemory : SessionManager {
    private var _accessToken: String? by mutableStateOf(null)
    private var _userId: Int? by mutableStateOf(null)
    private var _username: String? by mutableStateOf(null)

    override val accessToken: String?
        get() = _accessToken

    override val userId: Int?
        get() = _userId

    override val username: String?
        get() = _username

    override fun setSession(accessToken: String, userId: Int, username: String) {
        _accessToken = accessToken
        _userId = userId
        _username = username
    }

    override fun clearSession() {
        _accessToken = null
        _userId = null
        _username = null
    }
}


package isel.leic.pdm.gomoku.core

import isel.leic.pdm.gomoku.domain.home.about.DevInfoModel

object AppConfig {
    object Uris {
        private const val BASE_URI =
            "https://2335-2001-818-dd42-b100-a5f1-a88e-a0a9-3324.ngrok-free.app"
        private const val API_URI = "$BASE_URI/api"

        object Misc {
            const val ABOUT = "$API_URI/about"
            const val LEADERBOARD = "$API_URI/leaderboard"
        }

        object Users {
            private const val AUTH_PREFIX = "$API_URI/auth"
            const val GET_USER_DETAILS = "$API_URI/user/{id}"
            const val SIGNUP = "$AUTH_PREFIX/signup"
            const val LOGIN = "$AUTH_PREFIX/login"
            const val LOGOUT = "$AUTH_PREFIX/logout"
            const val VALIDATE_TOKEN = "$AUTH_PREFIX/validate"
        }

        object Game {
            private const val GAME_PREFIX = "$API_URI/game"
            const val JOIN_GAME = "$GAME_PREFIX/join"
            const val GET_LOBBY_RULES = "$GAME_PREFIX/options"
            const val GET_LOBBY_INFO = "$GAME_PREFIX/lobby/{id}"
            const val RESIGN = "$GAME_PREFIX/{id}/resign"
            const val GET_GAME_INFO = "$GAME_PREFIX/{id}"
            const val PLAY_MOVE = "$GAME_PREFIX/{id}/move"
        }

        fun String.setId(id: Int) = replace("{id}", id.toString())
    }


    val APP_DEVS
        get() = listOf(
            DevInfoModel("João Silva", ""),
            DevInfoModel("João Silva", ""),
            DevInfoModel("João Silva", ""),
        )
    val APP_VERSION get() = "1.0.0"
}


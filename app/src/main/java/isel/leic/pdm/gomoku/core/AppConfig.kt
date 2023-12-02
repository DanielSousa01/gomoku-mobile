package isel.leic.pdm.gomoku.core

object AppConfig {
    object Uris {
        private const val NGROK_URI =
            "https://7107-2001-818-dd42-b100-b12a-5407-9e66-6cf0.ngrok-free.app"
        private const val BASE_URI = "$NGROK_URI/api"

        object Misc {
            const val ABOUT = "$BASE_URI/about"
            const val LEADERBOARD = "$BASE_URI/leaderboard"
        }

        object Users {
            private const val AUTH_PREFIX = "$BASE_URI/auth"
            const val GET_USER_DETAILS = "$BASE_URI/user/{id}"
            const val SIGNUP = "$AUTH_PREFIX/signup"
            const val LOGIN = "$AUTH_PREFIX/login"
            const val LOGOUT = "$AUTH_PREFIX/logout"
            const val VALIDATE_TOKEN = "$AUTH_PREFIX/validate"
        }

        object Game {
            private const val GAME_PREFIX = "$BASE_URI/game"
            const val JOIN_GAME = "$GAME_PREFIX/join"
            const val GET_LOBBY_RULES = "$GAME_PREFIX/options"
            const val GET_LOBBY_INFO = "$GAME_PREFIX/lobby/{id}"
            const val RESIGN = "$GAME_PREFIX/{id}/resign"
            const val GET_GAME_INFO = "$GAME_PREFIX/{id}"
            const val PLAY_MOVE = "$GAME_PREFIX/{id}/move"
        }

    }
    val DEVELOPERS get() = listOf("Pedro Macedo", "Guilherme Ferreira", "Daniel Sousa")
}


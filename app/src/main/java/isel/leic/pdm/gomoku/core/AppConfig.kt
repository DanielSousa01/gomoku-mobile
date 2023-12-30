package isel.leic.pdm.gomoku.core

import isel.leic.pdm.gomoku.domain.home.about.DevInfo

object AppConfig {
    object Uris {
        private const val BASE_URI =
            "https://ecd5-2001-818-dd42-b100-7c08-7d37-7a6e-6fc6.ngrok-free.app"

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
            private const val LOBBY_PREFIX = "$API_URI/lobby"
            const val JOIN_GAME = "$LOBBY_PREFIX/join"
            const val GET_LOBBY_INFO = "$LOBBY_PREFIX/{id}"
            const val GET_LOBBY_OPTIONS = "$GAME_PREFIX/options"
            const val RESIGN = "$GAME_PREFIX/{id}/resign"
            const val GET_GAME_INFO = "$GAME_PREFIX/{id}"
            const val PLAY_MOVE = "$GAME_PREFIX/{id}/move"
        }

        fun String.setId(id: String) = replace("{id}", id)

    }


    val APP_DEVS
        get() = listOf(
            DevInfo("Daniel Sousa", "a48642@alunos.isel.pt"),
            DevInfo("Pedro Macedo", "a49471@alunos.isel.pt"),
            DevInfo("Guilherme Ferreira", "a49472@alunos.isel.pt")
        )
    val APP_VERSION get() = "1.0.0"
}


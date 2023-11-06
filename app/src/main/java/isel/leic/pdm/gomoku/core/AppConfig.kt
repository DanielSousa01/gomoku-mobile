package isel.leic.pdm.gomoku.core

object AppConfig {
    object ApiUrl {
        const val BASE_URL = "http://localhost:8080/api"
        const val ABOUT_URL = "$BASE_URL/about"
        const val LEADERBOARD_URL = "$BASE_URL/leaderboard"
    }
}
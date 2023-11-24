package isel.leic.pdm.gomoku.core

object AppConfig {
    object Uris {
        private const val NGROK_URI = ""
        private const val BASE_URI = "$NGROK_URI/api"
        const val ABOUT = "$BASE_URI/about"
        const val LEADERBOARD = "$BASE_URI/leaderboard"
    }
    val DESIGNERS get() = listOf("Pedro Macedo", "Guilherme Ferreira")
    val YEAR : String get() = "2024"
}
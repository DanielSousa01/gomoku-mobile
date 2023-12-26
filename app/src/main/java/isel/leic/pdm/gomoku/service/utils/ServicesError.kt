package isel.leic.pdm.gomoku.service.utils

sealed class ServicesError(override val message: String?) : Throwable() {

    data object UnknownError : ServicesError("Unknown error")
    data object NoServerConnection : ServicesError("No server connection")
}
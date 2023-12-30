package isel.leic.pdm.gomoku.domain

class GomokuExceptions {
    class AuthenticationException : Exception("The user is not authenticated.")
    class InvalidGameException : Exception("The Game is invalid.")
}
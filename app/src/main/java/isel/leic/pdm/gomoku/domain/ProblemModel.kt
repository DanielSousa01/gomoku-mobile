package isel.leic.pdm.gomoku.domain

import java.net.URI

data class ProblemModel(
    val type: URI,
    val title: String,
    val status: Int,
    val detail: String? = null,
    val instance: URI? = null
) : Throwable() {
    override val message: String
        get() = title
}
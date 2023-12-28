package isel.leic.pdm.gomoku.domain.game

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class SetupInfo(
    val id: Int, val playerA: String, val playerB: String,
    val boardSize: Int,
) : Parcelable

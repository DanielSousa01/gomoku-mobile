package isel.leic.pdm.gomoku.ui.game.setup.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class SetupInfo(
    val id: Int, val playerA: String, val playerB: String,
    val boardSize: Int,
) : Parcelable

package isel.leic.pdm.gomoku.ui.game.play

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.ui.game.play.components.BoardView
import isel.leic.pdm.gomoku.ui.game.setup.model.SetupInfo

class BoardActivity : AppActivity() {

    private val viewModel by buildViewModel(::BoardViewModel)

    companion object {
        fun navigate(context: Context, setupInfo: SetupInfo) {
            with(context) {
                val intent = Intent(this, BoardActivity::class.java)
                intent.putExtra(SETUP_INFO_EXTRA, setupInfo)
                startActivity(intent)
            }
        }
    }


    @Suppress("DEPRECATION")
    private fun getSetupInfoExtra() =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
            intent.getParcelableExtra(SETUP_INFO_EXTRA, SetupInfo::class.java)
        else
            intent.getParcelableExtra(SETUP_INFO_EXTRA)


    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        getSetupInfoExtra()?.let {
            viewModel.fetchGameInfo(it)
            setContent {

                 //BoardView(it.boardSize,true, emptyList(),null)
            }
        }

    }
}


private const val SETUP_INFO_EXTRA = "SETUP_INFO_EXTRA"



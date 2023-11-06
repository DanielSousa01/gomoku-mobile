package isel.leic.pdm.gomoku.session.game

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import isel.leic.pdm.gomoku.session.model.SetupInfo
import isel.leic.pdm.gomoku.session.game.services.WebBoardServices
import isel.leic.pdm.gomoku.session.game.ui.BoardView

class BoardActivity : ComponentActivity() {

    companion object {
        fun navigate(context: Context, setupInfo: SetupInfo) {
            with(context) {
                val intent = Intent(this, BoardActivity::class.java)
                intent.putExtra(SETUP_INFO_EXTRA, setupInfo)
                startActivity(intent)
            }
        }
    }

    private val viewModel by viewModels<BoardViewModel> {
        BoardViewModel.factory(WebBoardServices())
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

               /* BoardView(

                )*/
            }
        }

    }
}




private const val SETUP_INFO_EXTRA = "SETUP_INFO_EXTRA"



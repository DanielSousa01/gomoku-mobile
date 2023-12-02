package isel.leic.pdm.gomoku.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import isel.leic.pdm.gomoku.auth.AuthActivity
import isel.leic.pdm.gomoku.core.AppActivity
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.domain.Loaded
import isel.leic.pdm.gomoku.domain.Loading
import isel.leic.pdm.gomoku.game.setup.GameSetupActivity
import isel.leic.pdm.gomoku.home.options.OptionsActivity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch


const val HomeTestTag = "Home Test Tag"
class HomeActivity : AppActivity() {

    private val viewModel by buildViewModel(::HomeViewModel)

    companion object {
        fun navigate(context: Context) {
            with(context) {
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.v(HomeTestTag, "Home Test Tag")
        
        viewModel.fetchAbout()
        lifecycleScope.launch {
            viewModel.about.collectLatest {
                if(it is Loading){

                }

                if (it is Loaded && it.value.isSuccess) {
                    val aboutInfo = checkNotNull(it.value.getOrNull()) { "About info is null" }
                    setContent{
                        GomokuTheme {
                            HomeView(
                                viewModel = viewModel, // TODO : Remove this
                                aboutInfo = aboutInfo,
                                onPlay = ::navigateToGameSetup,
                                onLogin = ::navigateToLogin,
                                onSettings = ::navigateToOptions
                            )
                        }
                    }
                }
            }
        }
    }

    private fun navigateToGameSetup() {
        GameSetupActivity.navigate(this)
    }

    private fun navigateToLogin() {
        AuthActivity.navigate(this)
    }

    private fun navigateToOptions() {
        OptionsActivity.navigate(this)
    }
}





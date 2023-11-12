package isel.leic.pdm.gomoku.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import isel.leic.pdm.gomoku.auth.ui.AuthView
import isel.leic.pdm.gomoku.core.AppActivity

class AuthActivity : AppActivity() {

    private val viewModel by buildViewModel (::AuthViewModel)

    companion object {
        fun navigate(activity: ComponentActivity) {
            with(activity) {
                val intent = Intent(this, AuthActivity::class.java)
                startActivity(intent)
            }
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AuthView()
        }
    }
}

package isel.leic.pdm.gomoku.ui.screens

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.ui.views.menuView

class MenuActivity : ComponentActivity() {

    companion object {
        fun navigate(context: MenuActivity) {
            with(context) {
                val intent = Intent(this, MenuActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GomokuTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    menuView(this@MenuActivity)
                }
            }
        }
    }

}





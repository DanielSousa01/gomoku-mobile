package isel.leic.pdm.gomoku.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import isel.leic.pdm.gomoku.ui.views.MenuView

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
            MenuView(this@MenuActivity)
        }
    }

}





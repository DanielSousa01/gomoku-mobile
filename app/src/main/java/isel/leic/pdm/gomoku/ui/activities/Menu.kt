package isel.leic.pdm.gomoku.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import isel.leic.pdm.gomoku.ui.views.MenuView

class Menu : ComponentActivity() {

    companion object {
        fun navigate(context: Menu) {
            with(context) {
                val intent = Intent(this, Menu::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MenuView(this@Menu)
        }
    }

}





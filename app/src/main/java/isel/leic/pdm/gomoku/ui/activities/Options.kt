package isel.leic.pdm.gomoku.ui.activities

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import isel.leic.pdm.gomoku.ui.views.OptionsView

class Options : ComponentActivity() {

    companion object{
        fun navigate(context: Context){
            with(context){
                val intent = Intent(this, Options::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OptionsView()
        }
    }
}
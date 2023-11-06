package isel.leic.pdm.gomoku.home.options

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class OptionsActivity : ComponentActivity() {

    companion object{
        fun navigate(context: Context){
            with(context){
                val intent = Intent(this, OptionsActivity::class.java)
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
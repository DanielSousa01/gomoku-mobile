package isel.leic.pdm.gomoku.home.options

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent


const val SettingsTag = "Settings Test Tag"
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
            Log.v(SettingsTag, "Options Test Tag")
            OptionsView()
        }
    }
}
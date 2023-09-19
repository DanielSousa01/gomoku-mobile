package com.isel.leic.pdm.gomoku

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.tooling.preview.Preview
import com.isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import com.isel.leic.pdm.gomoku.ui.views.boardView

class BoardActivity : ComponentActivity() {

    companion object {
        fun navigate(context: Context) {
            with(context) {
               val intent = Intent(this, BoardActivity::class.java)
                startActivity(intent)
            }
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GomokuTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    boardView()
                }
            }
        }
    }
}

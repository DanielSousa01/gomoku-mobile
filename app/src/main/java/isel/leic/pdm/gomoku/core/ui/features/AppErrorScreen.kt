package isel.leic.pdm.gomoku.core.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.home.ui.landing.LandingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppErrorScreen(
    title : String = "",
    message : String = "",
    onDismiss : () -> Unit = {}
){
   AlertDialog(
       modifier = Modifier
           .fillMaxSize().blur(1000.dp,),
       onDismissRequest = { /*TODO*/ })
   {
      AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = title) },
        text = { Text(text = message) },
        confirmButton = { /*TODO*/ },
        dismissButton = { /*TODO*/ }
      )

   }

}

@Preview
@Composable
fun AppErrorPreview(){
    GomokuTheme {
        Box(modifier = Modifier.fillMaxSize()){
            LandingView()
            AppErrorScreen(
                title = "Error",
                message = "Something went wrong",
                onDismiss = {}
            )
        }
    }
}
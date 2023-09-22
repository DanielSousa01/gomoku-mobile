package isel.leic.pdm.gomoku.ui.views

import android.graphics.BitmapFactory.Options
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private var expanded = mutableStateOf(false)
@Composable
fun OptionsView() {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.DarkGray), Arrangement.Top, Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Text(text = "Options", fontSize = 30.sp, color = Color.White)
        }

        Column (verticalArrangement = Arrangement.Top){
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Text(text = "Board Size", fontSize = 20.sp, color = Color.White)
                IconButton(onClick = {
                    expanded.value = !expanded.value
                }

                ) {
                    Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "More", tint = Color.White)
                }

                DropdownMenu(modifier = Modifier.border(2.dp, Color.DarkGray),
                    expanded = expanded.value, onDismissRequest = { expanded.value = false }) {
                    DropdownMenuItem(text = { Text(text = "Size = 15") }, onClick = { /*TODO*/ })
                    DropdownMenuItem(text = { Text(text = "Size = 19") }, onClick = { /*TODO*/ })

                }

            }
        }


    }
}



@Composable
@Preview(showBackground = true, showSystemUi = true)
fun OptionsViewPreview() {
    OptionsView()
}
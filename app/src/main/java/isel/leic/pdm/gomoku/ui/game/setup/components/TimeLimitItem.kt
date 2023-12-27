package isel.leic.pdm.gomoku.ui.game.setup.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.GameOption

@Composable
fun TimeLimitItem(
    modifier: Modifier,
    option: GameOption<Int>,
    setTimeLimit: (Int?) -> Unit
) {
    Log.v("TimeLimitItem", option.values.toString())
    val options = option.values
    var optionValue by remember { mutableStateOf(options[0]) }


    Column(
        modifier = modifier.background(
            MaterialTheme.colorScheme.background,
            shape = RoundedCornerShape(10.dp)
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    )
    {
        Text(
            modifier = Modifier.padding(5.dp),
            text = option.label,
            fontSize = 23.sp,
            color = Color.White,
            fontFamily = FontFamily(Font(R.font.lilitaone))
        )

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    if (optionValue - 1 in options[0]..options[options.size - 1]) {
                        optionValue--
                        setTimeLimit(optionValue)
                    }
                })
            {
                Icon(Icons.Default.Remove, contentDescription = "Plus One")
            }
            Text(
                text = "$optionValue", fontSize = 20.sp, color = Color.White,
                fontFamily = FontFamily(Font(R.font.lilitaone))
            )
            IconButton(
                onClick = {
                    if (optionValue + 1 in options[0]..options[options.size - 1]) {
                        optionValue++
                        setTimeLimit(optionValue)
                    }
                })
            {
                Icon(Icons.Default.Add, contentDescription = "Plus One")
            }


        }

    }


}
package isel.leic.pdm.gomoku.ui.game.setup.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.setup.GameOption

@Composable
fun RowScope.TimeLimitItem(
    option: GameOption<Int>,
    timeValue: Int,
    setTimeLimit: (Int) -> Unit,
    timeValidator: (Int) -> Boolean
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .padding(5.dp)
            .background(
                color = MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(10.dp)
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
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
                    if (timeValidator(timeValue - 1)) {
                        setTimeLimit(timeValue - 1)
                    }
                }
            ) {
                Icon(Icons.Default.Remove, contentDescription = "Plus One")
            }

            Text(
                text = "$timeValue", fontSize = 20.sp, color = Color.White,
                fontFamily = FontFamily(Font(R.font.lilitaone))
            )

            IconButton(
                onClick = {
                    if (timeValidator(timeValue + 1)) {
                        setTimeLimit(timeValue + 1)
                    }
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Plus One")
            }


        }

    }


}
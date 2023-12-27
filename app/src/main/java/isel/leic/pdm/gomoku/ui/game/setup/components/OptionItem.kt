package isel.leic.pdm.gomoku.ui.game.setup.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.requiredSizeIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import isel.leic.pdm.gomoku.R
import isel.leic.pdm.gomoku.domain.game.GameOption

@Composable
fun <T> OptionItem(
    modifier: Modifier,
    option: GameOption<T>,
    setVariant: (T?) -> Unit,
    setOpening: (T?) -> Unit,
    setBoardSize: (T?) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }
    var optionValue by remember { mutableStateOf("") }


    Button(
        onClick = { expanded = true },
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.background),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        )
        {
            Text(
                text = option.label, fontSize = 23.sp, color = Color.White,
                fontFamily = FontFamily(Font(R.font.lilitaone))
            )
            if (optionValue != "") {
                Text(
                    text = optionValue, fontSize = 20.sp, color = Color.White,
                    fontFamily = FontFamily(Font(R.font.lilitaone))
                )
            }
            DropdownMenu(
                expanded = expanded, onDismissRequest = { expanded = false },
                modifier = Modifier
                    .requiredSizeIn(maxHeight = 100.dp)
                    .background(MaterialTheme.colorScheme.background),
                offset = DpOffset((-20).dp, (25).dp)
            ) {

                option.values.forEach { it ->
                    DropdownMenuItem(text = {
                        Text(
                            text = it.toString(),
                            fontFamily = FontFamily(Font(R.font.lilitaone)),
                            fontSize = 15.sp,
                            color = Color.White
                        )
                    }, onClick = {
                        setVariant(it)
                        setOpening(it)
                        setBoardSize(it)
                        optionValue = it.toString()
                        expanded = false
                    })

                }
            }
        }
    }

}
//
//@Preview
//@Composable
//fun OptionItemPreview() {
//    GomokuTheme {
//        OptionItem(
//            option = GameOption("Option 1", listOf("1", "2", "3")),
//            image = R.drawable.cog
//        )
//    }
//}
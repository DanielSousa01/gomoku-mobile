package isel.leic.pdm.gomoku.core.ui.components.text

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.R

@Composable
fun TextInputField(
    text: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    isError: Boolean = false
) {
    Column {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.background,
            fontFamily = FontFamily(Font(R.font.fonts))
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            shape = RoundedCornerShape(size = 50.dp),
            keyboardOptions = keyboardOptions,
            visualTransformation = visualTransformation,
            textStyle = MaterialTheme.typography.bodyMedium
                .copy(
                    color = MaterialTheme.colorScheme.background
                ),
            isError = isError,
            colors = TextFieldDefaults.colors(
                cursorColor = MaterialTheme.colorScheme.background,
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White,
                focusedIndicatorColor = MaterialTheme.colorScheme.background,
                errorIndicatorColor = Color.Red,
                errorContainerColor = Color.White
            )
        )
    }
}
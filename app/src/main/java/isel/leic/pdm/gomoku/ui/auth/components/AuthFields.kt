package isel.leic.pdm.gomoku.ui.auth.components

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import isel.leic.pdm.gomoku.ui.app.components.text.TextInputField

@Composable
internal fun AuthFields(
    username: String,
    setUsername: (String) -> Unit,
    password: String,
    setPassword: (String) -> Unit,
    isSignUp: Boolean,
    passwordConfirmation: String,
    setPasswordConfirmation: (String) -> Unit
) {
    TextInputField(
        text = "Username",
        value = username,
        onValueChange = setUsername
    )

    TextInputField(
        text = "Password",
        value = password,
        onValueChange = setPassword,
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Password
        ),
        visualTransformation = PasswordVisualTransformation(),
        isError = password.length < 8 && password.isNotEmpty()
    )

    if (isSignUp) {
        TextInputField(
            text = "Password Confirmation",
            value = passwordConfirmation,
            onValueChange = setPasswordConfirmation,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = PasswordVisualTransformation(),
            isError = password.isNotEmpty() && passwordConfirmation.isNotEmpty()
                    && password != passwordConfirmation
        )
    }
}
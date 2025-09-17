package com.example.cartshare.core.presentation.components.input

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation

@Composable
fun PasswordInput(
    modifier: Modifier = Modifier,
    value: String,
    hint: String = "Password",
    onValueChange: (String) -> Unit,
    isError: Boolean = false,
) {
    val focusManager = LocalFocusManager.current
    AuthInput(
        hint = hint,
        onValueChange = onValueChange,
        value = value,
        keyboardOptions =
            KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
            ),
        visualTransformation = PasswordVisualTransformation(),
        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
        modifier =
            modifier.semantics {
                contentType = ContentType.Password
            },
        isError = isError,
    )
}

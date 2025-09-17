package com.example.cartshare.core.presentation.components.input

import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun AuthInput(
    hint: String,
    modifier: Modifier = Modifier,
    onValueChange: (String) -> Unit = {},
    value: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions(),
    keyboardActions: KeyboardActions = KeyboardActions(),
    visualTransformation: VisualTransformation = VisualTransformation.None,
    isError: Boolean = false,
) {
    TextInput(
        modifier = modifier.width(300.dp),
        value = value,
        onValueChange = onValueChange,
        hint = hint,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        maxLines = 1,
        visualTransformation = visualTransformation,
        isError = isError,
    )
}

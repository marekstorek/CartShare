package com.example.cartshare.core.presentation.components

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun EmailInput() {
    var value by remember { mutableStateOf("") }
    AuthTextInput(
        hint = "E-mail",
        onValueChange = { value = it },
        value = value,
        keyboardOptions =
            KeyboardOptions(
                imeAction = ImeAction.Next,
                keyboardType = KeyboardType.Email,
            ),
        modifier =
            Modifier.semantics {
                contentType = ContentType.EmailAddress + ContentType.NewUsername
            },
    )
}

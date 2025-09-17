package com.example.cartshare.core.presentation.components.text

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun TextError(text: String) {
    Text(
        text,
        color = MaterialTheme.colorScheme.error,
        fontSize = MaterialTheme.typography.bodyMedium.fontSize,
    )
}

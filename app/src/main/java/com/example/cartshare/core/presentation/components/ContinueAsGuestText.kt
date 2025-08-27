package com.example.cartshare.core.presentation.components

import androidx.compose.runtime.Composable

@Composable
fun ContinueAsGuestText(onClick: () -> Unit) {
    ClickableText(
        text = "Continue as guest",
        onClick = onClick,
    )
}

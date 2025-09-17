package com.example.cartshare.core.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    text: String,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    isLoading: Boolean = false,
    enabled: Boolean = true,
    icon: (@Composable () -> Unit)? = null,
) {
    Button(
        onClick = onClick,
        modifier = modifier.widthIn(min = 140.dp),
        shape = RoundedCornerShape(6.dp),
        colors = colors,
        enabled = enabled && !isLoading,
    ) {
        AnimatedVisibility(visible = isLoading) {
            CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 3.dp)
            Spacer(Modifier.width(8.dp))
        }

        if (icon != null && !isLoading) {
            icon()
            Spacer(Modifier.width(8.dp))
        }
        Text(text = text, modifier = Modifier.padding(6.dp))
    }
}

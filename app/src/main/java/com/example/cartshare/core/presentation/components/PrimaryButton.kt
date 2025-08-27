package com.example.cartshare.core.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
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
    icon: @Composable () -> Unit = {},
) {
    Button(
        onClick = onClick,
        modifier =
            modifier
                .widthIn(min = 140.dp),
        shape = RoundedCornerShape(6.dp),
        colors =
        colors,
    ) {
        icon()
        Text(text = text, modifier = Modifier.padding(6.dp))
    }
}

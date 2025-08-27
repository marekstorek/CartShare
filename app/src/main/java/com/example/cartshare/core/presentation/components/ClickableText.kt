package com.example.cartshare.core.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@Composable
fun ClickableText(
    text: String,
    onClick: () -> Unit,
) {
    Text(
        text = text,
        textDecoration = TextDecoration.Underline,
        color = Color.Blue,
        modifier =
            Modifier
                .clip(RoundedCornerShape(16.dp))
                .clickable(onClick = {
                    onClick()
                })
                .padding(4.dp),
    )
}

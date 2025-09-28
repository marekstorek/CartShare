package com.example.cartshare.core.presentation.components.text

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.cartshare.core.Resource

@Composable
fun TextError(resource: Resource<Any>?) {
    var text by remember { mutableStateOf("") }
    if (resource is Resource.Error) {
        text = resource.message ?: "Unknown error"
    }
    AnimatedVisibility(
        visible = resource is Resource.Error,
        enter = fadeIn() + expandVertically(),
        exit = shrinkVertically() + fadeOut(),
        modifier = Modifier.padding(horizontal = 10.dp),
    ) {
        Text(
            text,
            color = MaterialTheme.colorScheme.error,
            fontSize = MaterialTheme.typography.bodyMedium.fontSize,
            textAlign = TextAlign.Center,
        )
    }
}

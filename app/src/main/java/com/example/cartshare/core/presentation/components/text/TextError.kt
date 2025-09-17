package com.example.cartshare.core.presentation.components.text

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.cartshare.core.Resource

@Composable
fun TextError(resource: Resource<Any>?) {
    val text =
        if (resource is Resource.Error)
            {
                resource.message ?: "Unknown error"
            } else {
            ""
        }
    Text(
        text,
        color = MaterialTheme.colorScheme.error,
        fontSize = MaterialTheme.typography.bodyMedium.fontSize,
    )
}

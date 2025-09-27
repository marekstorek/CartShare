package com.example.cartshare.core.presentation.components

import android.R.attr.data
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun SnackbarHost(
    snackbarHostState: SnackbarHostState,
    isError: Boolean = false,
    isSuccess: Boolean = false,
) {
    if (isError && isSuccess) {
        throw IllegalArgumentException("Cannot have both isError and isSuccess set to true")
    }

    SnackbarHost(hostState = snackbarHostState) { data ->
        val containerColor =
            if (isError) {
                Color.Red
            } else if (isSuccess) {
                Color.Green
            } else {
                SnackbarDefaults.color
            }

        Snackbar(
            snackbarData = data,
            containerColor = containerColor,
            contentColor = Color.White,
        )
    }
}

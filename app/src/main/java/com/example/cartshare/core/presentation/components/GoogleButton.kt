package com.example.cartshare.core.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.cartshare.R

@Composable
fun GoogleButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    PrimaryButton(
        modifier = modifier.border(1.dp, Color.White, RoundedCornerShape(6.dp)),
        onClick = onClick,
        text = "Sign in with Google",
        colors =
            ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White,
            ),
        icon = {
            Image(
                painter = painterResource(R.drawable.ic_google_24),
                contentDescription = "",
            )
        },
    )
}

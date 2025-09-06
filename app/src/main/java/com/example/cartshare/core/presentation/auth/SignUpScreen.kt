package com.example.cartshare.core.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.core.presentation.components.AuthInput
import com.example.cartshare.core.presentation.components.EmailInput
import com.example.cartshare.core.presentation.components.PasswordInput
import com.example.cartshare.core.presentation.components.PrimaryButton

@Composable
fun SignUpScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
        },
    ) {
        Box(Modifier.fillMaxSize()) {
            Column(
                Modifier.padding(it).width(IntrinsicSize.Max).align(Alignment.TopCenter).padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AuthInput("First Name", Modifier, {}, "")
                AuthInput("Last Name", Modifier, {}, "")
                EmailInput(value = email, onValueChange = { email = it })
                PasswordInput(value = password, onValueChange = { password = it })
                PasswordInput(value = confirmPassword, onValueChange = { confirmPassword = it })
                Spacer(Modifier.height(16.dp))
                PrimaryButton(text = "Sign Up", onClick = {})
            }
        }
    }
}

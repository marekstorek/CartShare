package com.example.cartshare.core.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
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
import com.example.cartshare.core.presentation.components.EmailInput
import com.example.cartshare.core.presentation.components.KeepSignedIn
import com.example.cartshare.core.presentation.components.PasswordInput
import com.example.cartshare.core.presentation.components.PrimaryButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogInScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            // BackTopBar({navController.navigateUp()}, "Log In")
        },
    ) { pv ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(pv),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically),
        ) {
            EmailInput(value = email, onValueChange = { email = it })
            PasswordInput(value = password, onValueChange = { password = it })
            KeepSignedIn()
            Spacer(Modifier)
            Spacer(Modifier)
            // TODO - navigate to home screen
            PrimaryButton(text = "Sign In", onClick = {
            })
            // TODO - biometry
        }
    }
}

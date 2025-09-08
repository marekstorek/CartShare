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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.core.presentation.components.AuthInput
import com.example.cartshare.core.presentation.components.EmailInput
import com.example.cartshare.core.presentation.components.PasswordInput
import com.example.cartshare.core.presentation.components.PrimaryButton
import org.koin.androidx.compose.koinViewModel

@Composable
fun SignUpScreen(
    navController: NavController,
    viewModel: SignUpViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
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
                AuthInput(hint = "First Name", onValueChange = { viewModel.onFirstNameChanged(it) }, value = uiState.firstName)
                AuthInput(hint = "Last Name", onValueChange = { viewModel.onLastNameChanged(it) }, value = uiState.lastName)
                EmailInput(value = uiState.email, onValueChange = { viewModel.onEmailChanged(it) })
                PasswordInput(value = uiState.password, onValueChange = { viewModel.onPasswordChanged(it) })
                PasswordInput(value = uiState.passwordConfirm, onValueChange = { viewModel.onPasswordConfirmChanged(it) })
                Spacer(Modifier.height(16.dp))
                PrimaryButton(text = "Sign Up", onClick = {
                    viewModel.onSignUpClick()
                })
            }
        }
        if (uiState.isSuccess) {
            LaunchedEffect(Unit) {
                navController.navigate(Screen.Home.route)
            }
        }
    }
}

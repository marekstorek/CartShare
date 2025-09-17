package com.example.cartshare.core.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.core.Resource
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.PrimaryButton
import com.example.cartshare.core.presentation.components.input.AuthInput
import com.example.cartshare.core.presentation.components.input.EmailInput
import com.example.cartshare.core.presentation.components.input.PasswordInput
import com.example.cartshare.core.presentation.components.text.TextError
import org.koin.androidx.compose.koinViewModel

@Composable
fun SignUpScreen(
    navController: NavController,
    viewModel: SignUpViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    Scaffold(
        topBar = {
            BackTopBar(
                title = "Sign Up",
                onBackClick = { navController.navigateUp() },
            )
        },
        modifier = Modifier.imePadding()
    ) { pv ->
            Column(
                Modifier.fillMaxSize().padding(pv),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                // TODO properly address error to problematic TextInput
                // e.g. empty first name means first name input should be red
                AuthInput(
                    hint = "First Name",
                    onValueChange = { viewModel.onFirstNameChanged(it) },
                    value = uiState.firstName,
                    modifier = Modifier.padding(4.dp),
                )
                AuthInput(
                    hint = "Last Name",
                    onValueChange = { viewModel.onLastNameChanged(it) },
                    value = uiState.lastName,
                    modifier = Modifier.padding(4.dp),
                )
                EmailInput(
                    value = uiState.email,
                    onValueChange = { viewModel.onEmailChanged(it) },
                    modifier = Modifier.padding(4.dp),
                )
                PasswordInput(
                    value = uiState.password,
                    onValueChange = { viewModel.onPasswordChanged(it) },
                    modifier = Modifier.padding(4.dp),
                )
                PasswordInput(
                    value = uiState.passwordConfirm,
                    onValueChange = { viewModel.onPasswordConfirmChanged(it) },
                    hint = "Confirm Password",
                    modifier = Modifier.padding(4.dp),
                )
                val errorText =
                    if (uiState.signUpResource is Resource.Error) {
                        "Error: ${(uiState.signUpResource as Resource.Error).message ?: "Unknown Error"}"
                    } else {
                        ""
                    }
                TextError(errorText)
                Spacer(modifier = Modifier.height(16.dp))
                PrimaryButton(
                    text = "Sign Up",
                    onClick = {
                        viewModel.onSignUpClick()
                    },
                    isLoading = uiState.signUpResource is Resource.Loading,
                )
            }
        if (uiState.signUpResource is Resource.Success) {
            LaunchedEffect(Unit) {
                navController.navigate(Screen.Home.route)
            }
        }
    }
}

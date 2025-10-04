package com.example.cartshare.features.auth.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.example.cartshare.core.Resource
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.features.auth.presentation.viewmodel.SignInViewModel
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.KeepSignedIn
import com.example.cartshare.core.presentation.components.PrimaryButton
import com.example.cartshare.core.presentation.components.input.EmailInput
import com.example.cartshare.core.presentation.components.input.PasswordInput
import com.example.cartshare.core.presentation.components.text.TextError
import org.koin.androidx.compose.koinViewModel

@Composable
fun LogInScreen(
    navController: NavController,
    viewModel: SignInViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    Scaffold(
        topBar = {
            BackTopBar(title = "Log In", onBackClick = { navController.navigateUp() })
        },
        modifier = Modifier.imePadding(),
    ) { pv ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(pv),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            EmailInput(
                modifier = Modifier.padding(8.dp),
                value = uiState.email,
                onValueChange = { viewModel.onEmailChanged(it) },
                isError = uiState.signInResource is Resource.Error,
            )
            PasswordInput(
                modifier = Modifier.padding(8.dp),
                value = uiState.password,
                onValueChange = { viewModel.onPasswordChanged(it) },
                isError = uiState.signInResource is Resource.Error,
            )
            TextError(uiState.signInResource)
            KeepSignedIn(checked = uiState.keepSignedIn, onCheckedChange = { viewModel.onKeepSignedInChanged(it) })
            Spacer(Modifier.size(20.dp))

            PrimaryButton(
                text = "Sign In",
                onClick = {
                    viewModel.onSignInClick()
                },
                isLoading = uiState.signInResource is Resource.Loading,
            )
            if (uiState.signInResource is Resource.Success) {
                LaunchedEffect(Unit) {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                    }
                }
            }
            // TODO - biometry
        }
    }
}

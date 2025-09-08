package com.example.cartshare.core.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.EmailInput
import com.example.cartshare.core.presentation.components.KeepSignedIn
import com.example.cartshare.core.presentation.components.PasswordInput
import com.example.cartshare.core.presentation.components.PrimaryButton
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
    ) { pv ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(pv),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically),
        ) {
            EmailInput(value = uiState.email, onValueChange = { viewModel.onEmailChanged(it) })
            PasswordInput(value = uiState.password, onValueChange = { viewModel.onPasswordChanged(it) })
            KeepSignedIn(checked = uiState.keepSignedIn, onCheckedChange = { viewModel.onKeepSignedInChanged(it) })
            Spacer(Modifier)
            Spacer(Modifier)
            PrimaryButton(text = "Sign In", onClick = {
                viewModel.onSignInClick()
            })
            // TODO - biometry
        }
    }
    if (uiState.isSuccess) {
        LaunchedEffect(Unit) {
            // TODO navController.navigate(Screen.Home.route)
        }
    }
}

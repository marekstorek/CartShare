package com.example.cartshare.core.presentation.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.cartshare.R
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.core.presentation.components.ContinueAsGuestText
import com.example.cartshare.core.presentation.components.GoogleButton
import com.example.cartshare.core.presentation.components.PrimaryButton

@Composable
fun WelcomeScreen(navController: NavHostController) {
    Scaffold { pv ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(pv),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically),
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = null,
            )
            Spacer(Modifier.height(100.dp))

            PrimaryButton(text = "Log In", onClick = {
                navController.navigate(Screen.Login.route)
            })
            PrimaryButton(
                text = "Sign Up",
                onClick = {
                    navController.navigate(Screen.SignUp.route)
                },
            )
            GoogleButton(onClick = {})
            Spacer(Modifier)

            // TODO navigate to main screen
            ContinueAsGuestText(onClick = {})
        }
    }
}

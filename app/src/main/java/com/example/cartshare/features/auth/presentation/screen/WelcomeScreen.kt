package com.example.cartshare.features.auth.presentation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        ) {
            Text(
                buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, fontFamily = FontFamily.Cursive, fontSize = 35.sp)) {
                        append("Welcome to\n\n\n")
                    }
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, fontFamily = FontFamily.Cursive, fontSize = 60.sp)) {
                        append("CartShare\n")
                    }
                },
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(20.dp))
            Image(
                painter = painterResource(R.drawable.shopping_cart_logo),
                contentDescription = null,
            )
            Spacer(Modifier.height(40.dp))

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
            Spacer(Modifier.height(40.dp))
        }
    }
}

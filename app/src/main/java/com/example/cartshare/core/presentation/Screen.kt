package com.example.cartshare.core.presentation

sealed class Screen(val route: String, val title: String) {
    object Welcome : Screen("welcome", "Welcome")

    object Login : Screen("login", "Log In")

    object SignUp : Screen("signup", "Sign Up")

    object Home : Screen("home", "Home")
}

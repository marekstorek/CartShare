package com.example.cartshare.core.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cartshare.features.auth.presentation.screen.LogInScreen
import com.example.cartshare.features.auth.presentation.screen.SignUpScreen
import com.example.cartshare.features.auth.presentation.screen.WelcomeScreen
import com.example.cartshare.features.group.presentation.AddShoppingListItemScreen
import com.example.cartshare.features.group.presentation.CreateNewGroupScreen
import com.example.cartshare.features.group.presentation.GroupDetailScreen
import com.example.cartshare.features.group.presentation.GroupSettingsScreen
import com.example.cartshare.features.group.presentation.home.HomeScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Welcome.route) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(navController)
        }
        composable(Screen.Login.route) {
            LogInScreen(navController)
        }
        composable(Screen.SignUp.route) {
            SignUpScreen(navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.GroupDetail.route) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getString("groupId") ?: ""
            GroupDetailScreen(navController, groupId)
        }
        composable(Screen.AddShoppingListItem.route) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getString("groupId") ?: ""
            AddShoppingListItemScreen(navController, groupId = groupId)
        }
        composable(Screen.CreateGroup.route) {
            CreateNewGroupScreen(navController)
        }
        composable(Screen.GroupSettings.route) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getString("groupId") ?: ""
            GroupSettingsScreen(navController, groupId = groupId)
        }
    }
}

package com.example.cartshare.features.group.presentation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.cartshare.core.presentation.components.BackTopBar
import org.koin.androidx.compose.koinViewModel

@Composable
fun GroupSettingsScreen(
    navController: NavController,
    viewModel: GroupSettingsViewModel = koinViewModel()
) {
    Scaffold(
        topBar = {
            BackTopBar(
                title = "Group Settings",
                onBackClick = { navController.popBackStack() },
            )
        }
    ) {
        it.toString()
    }
}
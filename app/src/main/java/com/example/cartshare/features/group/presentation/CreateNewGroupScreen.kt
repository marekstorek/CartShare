package com.example.cartshare.features.group.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.PrimaryButton
import com.example.cartshare.core.presentation.components.input.TextInput
import org.koin.androidx.compose.koinViewModel

@Composable
fun CreateNewGroupScreen(
    navController: NavController,
    viewModel: CreateNewGroupViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            BackTopBar(
                title = "Create New Group",
                onBackClick = { navController.navigateUp() },
            )
        },
    ) { pv ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(pv)
                    .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            TextInput(
                hint = "Group Name",
                modifier = Modifier.fillMaxWidth(),
                onValueChange = { viewModel.onGroupNameChange(it) },
                value = uiState.groupName,
            )
            Spacer(Modifier.height(8.dp))
            PrimaryButton(
                text = "Create Group",
                onClick = { viewModel.createGroup() },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }

    if (uiState.isSuccess) {
        LaunchedEffect(Unit) {
            navController.navigateUp()
        }
    }
}

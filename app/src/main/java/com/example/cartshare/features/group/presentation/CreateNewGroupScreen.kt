package com.example.cartshare.features.group.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.cartshare.core.presentation.components.input.TextInput
import com.example.cartshare.core.presentation.components.text.TextError
import com.example.cartshare.features.group.domain.model.Group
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
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            TextInput(
                hint = "Group Name",
                modifier = Modifier.fillMaxWidth(),
                onValueChange = { viewModel.onGroupNameChange(it) },
                value = uiState.groupName,
            )
            TextError(uiState.createGroupResource)
            PrimaryButton(
                text = "Create Group",
                onClick = { viewModel.createGroup() },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                isLoading = uiState.createGroupResource is Resource.Loading,
            )
        }
    }

    if (uiState.createGroupResource is Resource.Success) {
        LaunchedEffect(Unit) {
            val groupId = (uiState.createGroupResource as Resource.Success<Group>).data.id
            navController.navigate(Screen.GroupDetail.createRoute(groupId)) {
                popUpTo(Screen.CreateGroup.route) { inclusive = true }
            }
        }
    }
}

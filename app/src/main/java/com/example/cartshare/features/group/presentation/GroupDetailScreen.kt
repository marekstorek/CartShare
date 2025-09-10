package com.example.cartshare.features.group.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.ShoppingListItemCard
import com.example.cartshare.features.group.presentation.components.GroupInfoHeader
import com.example.cartshare.features.group.presentation.components.InviteDialog
import com.example.cartshare.features.group.presentation.components.MembersDialog
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun GroupDetailScreen(
    navController: NavController,
    groupId: String,
    viewModel: GroupDetailViewModel = koinViewModel(parameters = { parametersOf(groupId) }),
) {
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.group == null) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(16.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "Group not found",
                style = MaterialTheme.typography.headlineMedium,
            )
        }
        return
    }

    Scaffold(
        topBar = {
            BackTopBar(
                title = uiState.group?.name ?: "Group",
                onBackClick = { navController.navigateUp() },
                actions = {
                    IconButton(onClick = { viewModel.onMenuClick() }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Menu",
                        )
                    }

                    DropdownMenu(
                        expanded = uiState.showMenu,
                        onDismissRequest = { viewModel.dismissMenu() },
                    ) {
                        DropdownMenuItem(
                            text = { Text("View Members") },
                            onClick = {
                                viewModel.dismissMenu()
                                viewModel.showMembersDialog()
                            },
                        )
                        DropdownMenuItem(
                            text = { Text("Share Invite") },
                            onClick = {
                                viewModel.dismissMenu()
                                viewModel.showInviteDialog()
                            },
                        )
                    }
                },
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.AddShoppingListItem.createRoute(groupId))
                },
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add item",
                )
            }
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                GroupInfoHeader(group = uiState.group!!)
            }

            items(uiState.group!!.listItems) { item ->
                ShoppingListItemCard(
                    item = item,
                    onClick = {
                        // TODO: Handle item click (mark as purchased, edit, etc.)
                    },
                )
            }
        }
    }

    if (uiState.showMembersDialog) {
        MembersDialog(
            group = uiState.group!!,
            onDismiss = { viewModel.dismissMembersDialog() },
        )
    }

    if (uiState.showInviteDialog) {
        InviteDialog(
            inviteCode = uiState.group!!.inviteCode,
            groupName = uiState.group!!.name,
            onDismiss = { viewModel.dismissInviteDialog() },
        )
    }
}

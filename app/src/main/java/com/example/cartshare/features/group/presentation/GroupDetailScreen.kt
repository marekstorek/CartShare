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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.core.data.MockData
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.ShoppingListItemCard
import com.example.cartshare.features.group.presentation.components.GroupInfoHeader
import com.example.cartshare.features.group.presentation.components.InviteDialog
import com.example.cartshare.features.group.presentation.components.MembersDialog

@Composable
fun GroupDetailScreen(
    navController: NavController,
    groupId: String,
) {
    val group = MockData.mockGroups.find { it.id == groupId }

    var showMenu by remember { mutableStateOf(false) }
    var showMembersDialog by remember { mutableStateOf(false) }
    var showInviteDialog by remember { mutableStateOf(false) }

    if (group == null) {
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
                title = group.name,
                onBackClick = { navController.navigateUp() },
                actions = {
                    IconButton(onClick = { showMenu = true }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Menu",
                        )
                    }

                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false },
                    ) {
                        DropdownMenuItem(
                            text = { Text("View Members") },
                            onClick = {
                                showMenu = false
                                showMembersDialog = true
                            },
                        )
                        DropdownMenuItem(
                            text = { Text("Share Invite") },
                            onClick = {
                                showMenu = false
                                showInviteDialog = true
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
                GroupInfoHeader(group = group)
            }

            items(group.listItems) { item ->
                ShoppingListItemCard(
                    item = item,
                    onClick = {
                        // TODO: Handle item click (mark as purchased, edit, etc.)
                    },
                )
            }
        }
    }

    if (showMembersDialog) {
        MembersDialog(
            group = group,
            onDismiss = { showMembersDialog = false },
        )
    }

    if (showInviteDialog) {
        InviteDialog(
            inviteCode = group.inviteCode,
            groupName = group.name,
            onDismiss = { showInviteDialog = false },
        )
    }
}

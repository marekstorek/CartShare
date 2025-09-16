package com.example.cartshare.features.group.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.R
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.ShoppingListItemCard
import com.example.cartshare.features.group.presentation.components.GroupInfoHeader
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
                title = if (uiState.isInShoppingMode) "Shopping Mode" else uiState.group?.name ?: throw Exception("Group not found"),
                onBackClick = {
                    if (uiState.isInShoppingMode) {
                        // TODO nothing yet
                    } else {
                        navController.navigateUp()
                    }
                },
                actions = {
                    if (uiState.isInShoppingMode == false) {
                        IconButton(onClick = {
                            navController.navigate(
                                Screen.GroupSettings.createRoute(
                                    groupId,
                                ),
                            )
                        }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_tune_24),
                                contentDescription = "Menu",
                            )
                        }
                    }
                },
            )
        },
        floatingActionButton = {
            if (!uiState.isInShoppingMode) {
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
            }
        },
    ) { paddingValues ->
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
        ) {
            val allItems = uiState.shoppingListItems
            val activeItems = allItems.filter { !it.isPurchased }
            val inactiveItems = allItems.filter { it.isPurchased }
            LazyColumn(
                // modifier = Modifier.padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item {
                    GroupInfoHeader(group = uiState.group!!)
                }
                items(activeItems) { item ->
                    // TODO implement sticky headers to divide items by categories
                    val onClick: (() -> Unit)? =
                        if (uiState.isInShoppingMode) {
                            { viewModel.onItemClickedInShoppingMode(item) }
                        } else {
                            null
                        }
                    ShoppingListItemCard(
                        item = item,
                        isGrayedOut = if (uiState.isInShoppingMode) uiState.itemsIdsMarkedAsBought.contains(item.id) else false,
                        onClick = onClick,
                    )
                }
                if (!uiState.isInShoppingMode) {
                    item {
                        // TODO sticky header
                        Text("Purchased Items")
                    }
                    items(inactiveItems) { item ->
                        ShoppingListItemCard(
                            item = item,
                            isGrayedOut = true,
                        )
                    }
                }
            }
            ExtendedFloatingActionButton(
                text = { Text(text = if (uiState.isInShoppingMode) "Finish" else "Start shopping") },
                icon = {
                    Icon(
                        imageVector = if (uiState.isInShoppingMode) Icons.Filled.Done else Icons.Filled.ShoppingCart,
                        contentDescription = null,
                    )
                },
                onClick = {
                    if (uiState.isInShoppingMode) {
                        viewModel.onFinishShoppingClicked()
                    } else {
                        viewModel.onStartShoppingClicked()
                    }
                },
                containerColor =
                    if (uiState.isInShoppingMode) {
                        MaterialTheme.colorScheme.errorContainer
                    } else {
                        MaterialTheme.colorScheme.primaryContainer
                    },
                contentColor =
                    if (uiState.isInShoppingMode) {
                        MaterialTheme.colorScheme.onErrorContainer
                    } else {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    },
                modifier =
                    Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp),
            )
        }
    }
}

package com.example.cartshare.features.group.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.cartshare.R
import com.example.cartshare.core.Resource
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.ShoppingListItemCard
import com.example.cartshare.core.presentation.components.SnackbarHost
import com.example.cartshare.core.presentation.components.text.TextError
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.presentation.components.GroupInfoHeader
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun GroupDetailScreen(
    navController: NavController,
    groupId: String,
    viewModel: GroupDetailViewModel = koinViewModel(parameters = { parametersOf(groupId) }),
) {
    val uiState by viewModel.uiState.collectAsState()
    val shoppingListResource = uiState.shoppingListResource
    val groupResource = uiState.groupResource
    val purchaseItemsResource = uiState.purchaseItemsResource
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            BackTopBar(
                title = uiState.title,
                onBackClick = {
                    if (uiState.isInShoppingMode) {
                        // TODO nothing yet
                    } else {
                        navController.navigateUp()
                    }
                },
                actions = {
                    if (!uiState.isInShoppingMode && uiState.isSuccess) {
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
            if (!uiState.isInShoppingMode && uiState.isSuccess) {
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
        snackbarHost = {
            SnackbarHost(
                snackbarHostState = snackbarHostState,
                isError = purchaseItemsResource is Resource.Error,
                isSuccess = purchaseItemsResource is Resource.Success,
            )
        },
    ) { pv ->
        if (groupResource is Resource.Error || shoppingListResource is Resource.Error) {
            Box(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .padding(pv),
                contentAlignment = Alignment.Center,
            ) {
                val resource =
                    if (uiState.groupResource is Resource.Error) {
                        uiState.groupResource
                    } else {
                        shoppingListResource
                    }
                TextError(resource)
            }
        } else if (groupResource is Resource.Loading || shoppingListResource is Resource.Loading) {
            Box(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .padding(pv),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
        } else if (groupResource is Resource.Success && shoppingListResource is Resource.Success) {
            GroupDetails(
                modifier = Modifier.padding(pv),
                uiState = uiState,
                snackbarHostState = snackbarHostState,
                onItemClickedInShoppingMode = viewModel::onItemClickedInShoppingMode,
                onStartShoppingClick = viewModel::onStartShoppingClicked,
                onFinishShoppingClick = viewModel::onFinishShoppingClicked,
            )
        } else {
            throw IllegalStateException("Invalid state")
        }
    }
}

@Composable
private fun GroupDetails(
    modifier: Modifier = Modifier,
    uiState: GroupDetailUiState,
    snackbarHostState: SnackbarHostState,
    onItemClickedInShoppingMode: (ShoppingListItem) -> Unit,
    onStartShoppingClick: () -> Unit,
    onFinishShoppingClick: () -> Unit,
) {
    val groupResource = uiState.groupResource as Resource.Success
    val shoppingListResource = uiState.shoppingListResource as Resource.Success
    val purchaseItemsResource = uiState.purchaseItemsResource
    val scope = rememberCoroutineScope()

    Box(modifier = modifier.fillMaxSize()) {
        val allItems = shoppingListResource.data
        val activeItems = allItems.filter { !it.isPurchased }
        val inactiveItems = allItems.filter { it.isPurchased }

        when (purchaseItemsResource) {
            is Resource.Error -> {
                LaunchedEffect(Unit) {
                    showSnackbar(
                        snackbarHostState = snackbarHostState,
                        scope = scope,
                        message = purchaseItemsResource.message ?: "Unknown Error",
                    )
                }
            }
            is Resource.Success -> {
                LaunchedEffect(Unit) {
                    showSnackbar(
                        snackbarHostState = snackbarHostState,
                        scope = scope,
                        message = "Changes succesfully saved",
                    )
                }
            }
            is Resource.Loading -> {
                Dialog(onDismissRequest = {}) {
                    CircularProgressIndicator()
                }
            }
            null -> {
                // no need to do anything
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                GroupInfoHeader(group = groupResource.data)
            }
            items(activeItems) { item ->
                // TODO implement sticky headers to divide items by categories
                val onClick: (() -> Unit)? =
                    if (uiState.isInShoppingMode) {
                        { onItemClickedInShoppingMode(item) }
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
            onClick =
                if (uiState.isInShoppingMode) {
                    onFinishShoppingClick
                } else {
                    onStartShoppingClick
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

private fun showSnackbar(
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope,
    message: String,
) {
    scope.launch {
        snackbarHostState.currentSnackbarData?.dismiss()
        snackbarHostState.showSnackbar(message)
    }
}

package com.example.cartshare.features.group.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.cartshare.core.Resource
import com.example.cartshare.core.presentation.Screen
import com.example.cartshare.core.presentation.components.GroupCard
import com.example.cartshare.core.presentation.components.HomeTopBar
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                // TODO Add Drawer Menu Items
            }
        },
    ) {
        Scaffold(
            topBar = {
                HomeTopBar(onClick = {
                    scope.launch {
                        drawerState.apply {
                            if (isClosed) open() else close()
                        }
                    }
                })
            },
            floatingActionButton = {
                FloatingActionButton(onClick = {
                    navController.navigate(Screen.CreateGroup.route)
                }) {
                    Icon(imageVector = Icons.Default.Add, null)
                }
            },
        ) {
            when (val groupsResource = uiState.groupsResource) {
                is Resource.Loading -> {
                    Box(Modifier.fillMaxSize().padding(it), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is Resource.Error -> {
                    Box(Modifier.fillMaxSize().padding(it), contentAlignment = Alignment.Center) {
                        Text("Error: ${groupsResource.message ?: "Unknown Error"}")
                    }
                }
                is Resource.Success -> {
                    LazyColumn(
                        modifier = Modifier.padding(it),
                        contentPadding = PaddingValues(start = 12.dp, end = 12.dp, bottom = 80.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        items(groupsResource.data) { group ->
                            GroupCard(
                                group = group,
                                onClick = {
                                    navController.navigate(Screen.GroupDetail.createRoute(group.id))
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Preview(
    showBackground = true,
    device = "spec:width=1080px,height=2340px,dpi=440,cutout=punch_hole",
    showSystemUi = false,
)
fun HomePreview() {
    HomeScreen(rememberNavController())
}

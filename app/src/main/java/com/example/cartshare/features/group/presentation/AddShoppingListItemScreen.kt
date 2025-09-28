package com.example.cartshare.features.group.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.PrimaryButton
import com.example.cartshare.core.presentation.components.input.DropDownTextInput
import com.example.cartshare.core.presentation.components.input.NumberInput
import com.example.cartshare.core.presentation.components.input.TextInput
import org.koin.androidx.compose.koinViewModel

@Composable
fun AddShoppingListItemScreen(
    navController: NavController,
    viewModel: AddShoppingListItemViewModel = koinViewModel(),
    groupId: String = "",
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            BackTopBar(
                title = "Add New Item",
                onBackClick = {
                    navController.navigateUp()
                },
            )
        },
    ) { paddingValues ->
        Column(
            modifier =
                Modifier
                    .padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
        ) {
            DropDownTextInput(
                expanded = uiState.isProductDropdownExpanded,
                onDismiss = viewModel::onProductDropdownDismiss,
                onExpandedChange = viewModel::onProductDropdownExpandedChanged,
                onValueChange = viewModel::onItemNameChanged,
                readOnly = false,
                modifier = Modifier.fillMaxWidth(),
                value = uiState.itemName,
                hint = "Item Name",
                menuItems = {
                    uiState.productsDropdown.forEach {
                        DropdownMenuItem(
                            text = { Text(it.name) },
                            onClick = { viewModel.onProductSelected(it) },
                        )
                    }
                },
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                NumberInput(
                    value = uiState.quantity,
                    onValueChange = { viewModel.onQuantityChanged(it) },
                    hint = "Quantity*",
                    modifier = Modifier.weight(1f),
                )

                DropDownTextInput(
                    expanded = uiState.isMeasurementDropdownExpanded,
                    onDismiss = viewModel::onMeasurementDropdownDismiss,
                    onExpandedChange = viewModel::onMeasurementDropdownExpandedChanged,
                    modifier = Modifier.weight(1f),
                    value = uiState.selectedMeasurementType?.name ?: "",
                    onValueChange = {},
                    readOnly = true,
                    hint = "Select an option",
                    menuItems = {
                        uiState.measurementTypes.forEach { measurement ->
                            DropdownMenuItem(
                                text = { Text(measurement.name) },
                                onClick = {
                                    viewModel.onMeasurementTypeSelected(measurement)
                                },
                            )
                        }
                        DropdownMenuItem(
                            text = { Text("None") },
                            onClick = {
                                viewModel.onMeasurementTypeSelected(null)
                            },
                        )
                    },
                )
            }

            TextInput(
                hint = "Note",
                modifier = Modifier.fillMaxWidth(),
                onValueChange = { viewModel.onNoteChanged(it) },
                value = uiState.note,
                maxLines = 5,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(
                    checked = uiState.isUrgent,
                    onCheckedChange = { viewModel.onIsUrgentChanged(it) },
                )
                Text(
                    text = "Mark as Urgent",
                    modifier = Modifier.padding(start = 8.dp),
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(
                    checked = uiState.isOptional,
                    onCheckedChange = { viewModel.onIsOptionalChanged(it) },
                )
                Text(
                    text = "Mark as Optional",
                    modifier = Modifier.padding(start = 8.dp),
                )
            }

            PrimaryButton(
                text = "Add Item",
                onClick = {
                    viewModel.addShoppingListItem(groupId)
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
    if (uiState.isItemAddedSuccessfully) {
        LaunchedEffect(Unit) {
            navController.navigateUp()
        }
    }
}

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.DropDownTextInput
import com.example.cartshare.core.presentation.components.NumberInput
import com.example.cartshare.core.presentation.components.PrimaryButton
import com.example.cartshare.core.presentation.components.TextInput
import com.example.cartshare.core.presentation.home.MockData
import com.example.cartshare.features.product.domain.model.MeasurementType

@Composable
fun AddShoppingListItemScreen(
    navController: NavController,
    onItemAdded: () -> Unit,
) {
    var itemName by remember { mutableStateOf("") }

    var quantity by remember { mutableStateOf("1") }

    val measurementTypes = MockData.measurementTypes

    var selectedMeasurementType by remember { mutableStateOf<MeasurementType?>(null) }
    var measurementDropdownExpanded by remember { mutableStateOf(false) }

    var note by remember { mutableStateOf("") }
    var isUrgent by remember { mutableStateOf(false) }
    var isOptional by remember { mutableStateOf(false) }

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
            // TODO make it DropDownTextInput
            TextInput(
                value = itemName,
                onValueChange = { itemName = it },
                hint = "Item Name",
                modifier = Modifier.fillMaxWidth(),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                NumberInput(
                    value = quantity,
                    onValueChange = { quantity = it },
                    hint = "Quantity*",
                    modifier = Modifier.weight(1f),
                )

                DropDownTextInput(
                    expanded = measurementDropdownExpanded,
                    onDismiss = { measurementDropdownExpanded = false },
                    onExpandedChange = {
                        measurementDropdownExpanded = !measurementDropdownExpanded
                    },
                    modifier = Modifier.weight(1f),
                    value = selectedMeasurementType?.name ?: "",
                    menuItems = {
                        measurementTypes.forEach { measurement ->
                            DropdownMenuItem(
                                text = { Text(measurement.name) },
                                onClick = {
                                    selectedMeasurementType = measurement
                                    measurementDropdownExpanded = false
                                    // TODO viewmodel action
                                },
                            )
                        }
                        DropdownMenuItem(
                            text = { Text("None") },
                            onClick = {
                                selectedMeasurementType = null
                                measurementDropdownExpanded = false
                                // TODO viewmodel action
                            },
                        )
                    },
                )
            }

            TextInput(
                hint = "Note",
                modifier = Modifier.fillMaxWidth(),
                onValueChange = { note = it },
                value = note,
                maxLines = 5,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(
                    checked = isUrgent,
                    onCheckedChange = { isUrgent = it },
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
                    checked = isOptional,
                    onCheckedChange = { isOptional = it },
                )
                Text(
                    text = "Mark as Optional",
                    modifier = Modifier.padding(start = 8.dp),
                )
            }

            PrimaryButton(
                text = "Add Item",
                onClick = {
                    onItemAdded()
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

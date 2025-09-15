package com.example.cartshare.core.presentation.components.input

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.MenuAnchorType
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropDownTextInput(
    expanded: Boolean,
    onDismiss: () -> Unit,
    onExpandedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    value: String,
    menuItems: @Composable ColumnScope.() -> Unit = {},
) {
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = onExpandedChange,
        modifier = modifier.width(300.dp),
    ) {
        TextInput(
            hint = "Select an option",
            modifier = modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable, true),
            onValueChange = {},
            value = value,
            readOnly = true,
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = onDismiss,
            content = menuItems,
        )
    }
}

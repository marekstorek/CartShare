package com.example.cartshare.features.group.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InviteUserDialog(
    isVisible: Boolean,
    value: String,
    onValueChange: (String) -> Unit,
    onInviteClick: () -> Unit,
    onDismiss: () -> Unit,
) {
    if (isVisible) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Invite User") },
            text = {
                Column {
                    Text("Enter the email or username of the user you want to invite.")
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = value,
                        onValueChange = onValueChange,
                        label = { Text("Email or Username") },
                        singleLine = true,
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = onInviteClick,
                    enabled = value.isNotBlank(),
                ) {
                    Text("Send Invite")
                }
            },
            dismissButton = {
                TextButton(onClick = onDismiss) {
                    Text("Cancel")
                }
            },
        )
    }
}

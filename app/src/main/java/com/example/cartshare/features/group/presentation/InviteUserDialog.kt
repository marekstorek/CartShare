package com.example.cartshare.features.group.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import com.example.cartshare.core.Resource
import com.example.cartshare.core.presentation.components.text.TextError

@Composable
fun InviteUserDialog(
    isVisible: Boolean,
    value: String,
    inviteUserResource: Resource<Unit>?,
    onValueChange: (String) -> Unit,
    onInviteClick: () -> Unit,
    onDismiss: () -> Unit,
) {
    val focusRequester = remember { FocusRequester() }
    if (isVisible) {

        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Invite User") },
            text = {
                Column {
                    Text("Enter the email or username of the user you want to invite.")
                    Spacer(Modifier.height(8.dp))
                    TextError(inviteUserResource)
                    OutlinedTextField(
                        value = value,
                        onValueChange = onValueChange,
                        label = { Text("Email or Username") },
                        singleLine = true,
                        modifier = Modifier.focusRequester(focusRequester)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = onInviteClick,
                    enabled = value.isNotBlank() && inviteUserResource !is Resource.Loading,
                ) {
                    AnimatedVisibility(visible = inviteUserResource is Resource.Loading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp).padding(end = 5.dp),
                            strokeWidth = 1.5.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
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

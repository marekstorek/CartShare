package com.example.cartshare.features.group.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cartshare.features.group.domain.model.Group

@Composable
fun GroupInfoHeader(group: Group) {
    Column(
        modifier = Modifier.padding(bottom = 16.dp),
    ) {
        Text(
            text = "Members: ${group.members.joinToString(", ") { "${it.firstName} ${it.lastName}" }}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = "Invite Code: ${group.inviteCode}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp),
        )
        Text(
            text = "${group.listItems.size} items • ${group.listItems.count { !it.isPurchased }} remaining",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 4.dp),
        )
    }
}

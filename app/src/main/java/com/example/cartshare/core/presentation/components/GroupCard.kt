package com.example.cartshare.core.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem

@Composable
fun GroupCard(
    group: Group,
    onClick: () -> Unit = {},
) {
    Card(modifier = Modifier.clickable(onClick = onClick)) {
        Text(group.name, Modifier.padding(8.dp), fontSize = 20.sp)
        HorizontalDivider(thickness = 1.dp)

        val comparator =
            compareBy<ShoppingListItem> {
                it.isPurchased
            }.thenByDescending { it.urgent }.thenBy { it.optional }.thenByDescending { it.addedAt }
        val items = group.listItems.sortedWith(comparator)
        val previewItems =
            if (items.size > 3) {
                items.subList(0, 3)
            } else {
                items
            }
        Column(Modifier.padding(8.dp)) {
            previewItems.forEach {
                ShoppingListItemCard(it, isGrayedOut = it.isPurchased)
            }
        }
        HorizontalDivider(thickness = 1.dp)
        Text(
            "created by ${group.owner.firstName} ${group.owner.lastName}",
            textAlign = TextAlign.End,
            modifier =
                Modifier
                    .padding(horizontal = 8.dp, vertical = 2.dp)
                    .fillMaxWidth(),
            fontSize = 10.sp,
            color = Color.Gray,
        )
    }
}

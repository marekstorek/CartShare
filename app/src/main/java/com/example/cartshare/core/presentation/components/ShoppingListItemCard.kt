package com.example.cartshare.core.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cartshare.R
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun ShoppingListItemCard(
    item: ShoppingListItem,
    isGrayedOut: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    val modifier = // Make sure that item doesn't consume onClick event when it is not supposed to
        if (onClick != null) {
            Modifier
                .alpha(if (isGrayedOut) 0.5f else 1f)
                .clickable(onClick = { onClick?.invoke() })
                .padding(vertical = 8.dp)
        } else {
            Modifier
                .alpha(if (isGrayedOut) 0.5f else 1f)
                .padding(vertical = 8.dp)
        }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Image(
            painter = painterResource(R.drawable.ic_launcher_background),
            contentDescription = null,
            modifier =
                Modifier
                    .size(40.dp).padding(2.dp).clip(RoundedCornerShape(4.dp)),
        )
        if (item.urgent) {
            Icon(imageVector = Icons.Default.Warning, tint = Color(0xFF_FF_CC_00), contentDescription = null)
        } else if (item.optional) {
            Icon(painter = painterResource(R.drawable.ic_question_mark_24), contentDescription = null)
        }
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault())
        val formattedTime = formatter.format(item.addedAt)

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.name,
                fontSize = 16.sp,
                maxLines = 1,
                lineHeight = 10.sp,
                overflow = TextOverflow.Ellipsis,
                textDecoration = if (isGrayedOut) TextDecoration.LineThrough else TextDecoration.None,
            )
            Text(
                "${item.addedByUser.firstName} ${item.addedByUser.lastName} $formattedTime",
                maxLines = 1,
                lineHeight = 10.sp,
                fontSize = 10.sp,
                overflow = TextOverflow.Ellipsis,
            )
        }
        // Spacer(Modifier.weight(1f))
        Text(
            "${if (item.quantity % 1 < 0.01f) {
                item.quantity.toInt()
            } else {
                String.format(
                    "%.1f",
                    item.quantity,
                )
            }} ${item.measurementType?.abbreviation}",
        )
        Icon(imageVector = Icons.Default.MoreVert, null)
    }
}

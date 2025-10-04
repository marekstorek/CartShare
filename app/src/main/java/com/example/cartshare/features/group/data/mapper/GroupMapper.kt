package com.example.cartshare.features.group.data.mapper

import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.group.data.model.GroupDto
import com.example.cartshare.features.group.data.model.ShoppingListItemDto
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product
import com.google.firebase.Timestamp
import java.time.Instant

fun GroupDto.toGroup(
    members: List<User>,
    owner: User,
    listItems: List<ShoppingListItem>,
): Group {
    return Group(
        id = id,
        name = name,
        members = members,
        inviteCode = inviteCode,
        owner = owner,
        listItems = listItems,
    )
}

fun Group.toGroupDto(): GroupDto {
    return GroupDto(
        id = id,
        name = name,
        membersIds = members.map { it.id },
        inviteCode = inviteCode,
        ownerId = owner.id,
    )
}

fun ShoppingListItemDto.toShoppingListItem(
    product: Product?,
    addedByUser: User,
    purchasedByUser: User?,
    measurementType: MeasurementType?,
): ShoppingListItem {
    return ShoppingListItem(
        id = id,
        product = product,
        name = name,
        quantity = quantity,
        measurementType = measurementType,
        note = note,
        isPurchased = isPurchased,
        addedByUser = addedByUser,
        purchasedByUser = purchasedByUser,
        addedAt = addedAtTimestamp.toInstant(),
        purchasedAt = purchasedAtTimestamp?.toInstant(),
        urgent = urgent,
        optional = optional,
    )
}

fun ShoppingListItem.toShoppingListItemDto(): ShoppingListItemDto {
    return ShoppingListItemDto(
        id = id,
        productId = product?.id,
        name = name,
        quantity = quantity,
        measurementTypeId = measurementType?.id,
        note = note,
        isPurchased = isPurchased,
        addedByUserId = addedByUser.id,
        purchasedByUserId = purchasedByUser?.id,
        addedAtTimestamp = addedAt.toTimestamp(),
        purchasedAtTimestamp = purchasedAt?.toTimestamp(),
        urgent = urgent,
        optional = optional,
    )
}

fun Instant.toTimestamp(): Timestamp {
    return Timestamp(this.epochSecond, this.nano)
}

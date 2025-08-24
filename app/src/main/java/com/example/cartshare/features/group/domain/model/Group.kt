package com.example.cartshare.features.group.domain.model

import com.example.cartshare.core.domain.model.User
import com.example.cartshare.features.shoppinglist.domain.model.ShoppingListItem

data class Group(
    val id: String,
    val name: String,
    val members: List<User>,
    var listItems: List<ShoppingListItem>,
    val inviteCode: String,
    val owner: User,
)

package com.example.cartshare.core.data

import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import java.time.Instant
import java.time.temporal.ChronoUnit

object MockData {
    // Mock Users
    val user1 =
        User(
            id = "1",
            firstName = "Alice",
            lastName = "Johnson",
            photoUrl = null,
            email = "alice@example.com",
            fcmToken = null,
            friendsIds = listOf("2", "3"),
        )

    val user2 =
        User(
            id = "2",
            firstName = "Bob",
            lastName = "Smith",
            photoUrl = null,
            email = "bob@example.com",
            fcmToken = null,
            friendsIds = listOf("1", "3"),
        )

    val user3 =
        User(
            id = "3",
            firstName = "Charlie",
            lastName = "Brown",
            photoUrl = null,
            email = "charlie@example.com",
            fcmToken = null,
            friendsIds = listOf("1", "2"),
        )
    var currentUser: User? = null
    var users = listOf(user1, user2, user3)

    // Mock Categories
    val groceryCategory = Category("1", "Grocery")
    val electronicsCategory = Category("2", "Electronics")
    var categories = listOf(groceryCategory, electronicsCategory)

    // Mock Measurement Types
    val piecesType = MeasurementType("1", "pieces", "pcs")
    val kilogramsType = MeasurementType("2", "kilograms", "kg")
    val litersType = MeasurementType("3", "liters", "L")
    var measurementTypes = listOf(piecesType, kilogramsType, litersType)

    // Mock Products
    val milkProduct = Product("1", "Milk", null, groceryCategory, litersType)
    val breadProduct = Product("2", "Bread", null, groceryCategory, piecesType)
    val applesProduct = Product("3", "Apples", null, groceryCategory, kilogramsType)
    val batteriesProduct = Product("4", "AA Batteries", null, electronicsCategory, piecesType)
    var products = listOf(milkProduct, breadProduct, applesProduct, batteriesProduct)

    // Mock Shopping List Items
    val milkItem =
        ShoppingListItem(
            id = "1",
            product = milkProduct,
            name = "Organic Milk",
            quantity = 2f,
            measurementType = litersType,
            note = "Low fat if available",
            isPurchased = false,
            addedByUser = user1,
            purchasedByUser = null,
            addedAt = Instant.now().minus(2, ChronoUnit.HOURS),
            purchasedAt = null,
            urgent = true,
            optional = false,
        )

    val breadItem =
        ShoppingListItem(
            id = "2",
            product = breadProduct,
            name = "Whole Wheat Bread",
            quantity = 1f,
            measurementType = piecesType,
            note = null,
            isPurchased = true,
            addedByUser = user2,
            purchasedByUser = user1,
            addedAt = Instant.now().minus(5, ChronoUnit.HOURS),
            purchasedAt = Instant.now().minus(1, ChronoUnit.HOURS),
            urgent = false,
            optional = false,
        )

    val applesItem =
        ShoppingListItem(
            id = "3",
            product = applesProduct,
            name = "Red Apples",
            quantity = 1.5f,
            measurementType = kilogramsType,
            note = "For apple pie",
            isPurchased = false,
            addedByUser = user3,
            purchasedByUser = null,
            addedAt = Instant.now().minus(1, ChronoUnit.DAYS),
            purchasedAt = null,
            urgent = false,
            optional = true,
        )

    val batteriesItem =
        ShoppingListItem(
            id = "4",
            product = batteriesProduct,
            name = "AA Batteries",
            quantity = 8f,
            measurementType = piecesType,
            note = "For remote control",
            isPurchased = false,
            addedByUser = user2,
            purchasedByUser = null,
            addedAt = Instant.now().minus(3, ChronoUnit.HOURS),
            purchasedAt = null,
            urgent = true,
            optional = false,
        )

    val cheeseItem =
        ShoppingListItem(
            id = "5",
            product = null,
            name = "Cheddar Cheese",
            quantity = 200f,
            measurementType = MeasurementType("4", "grams", "g"),
            note = "Sharp cheddar preferred",
            isPurchased = false,
            addedByUser = user1,
            purchasedByUser = null,
            addedAt = Instant.now().minus(6, ChronoUnit.HOURS),
            purchasedAt = null,
            urgent = false,
            optional = false,
        )

    // Mock Groups
    val familyGroup =
        Group(
            id = "1",
            name = "Family Shopping",
            members = listOf(user1, user2, user3),
            listItems = listOf(milkItem, breadItem, applesItem),
            inviteCode = "FAM123",
            owner = user1,
        )

    val officeGroup =
        Group(
            id = "2",
            name = "Office Supplies",
            members = listOf(user2, user3),
            listItems = listOf(batteriesItem, cheeseItem),
            inviteCode = "OFF456",
            owner = user2,
        )

    val weekendGroup =
        Group(
            id = "3",
            name = "Weekend BBQ",
            members = listOf(user1, user2),
            listItems =
                listOf(
                    milkItem.copy(id = "6", name = "BBQ Sauce", urgent = false),
                    applesItem.copy(
                        id = "7",
                        name = "Ground Beef",
                        quantity = 2f,
                        measurementType = kilogramsType,
                        urgent = true,
                    ),
                ),
            inviteCode = "BBQ789",
            owner = user1,
        )

    private val _mockGroups = MutableStateFlow(listOf(familyGroup, officeGroup, weekendGroup))
    val mockGroups: StateFlow<List<Group>> = _mockGroups

    fun addMockGroup(group: Group) {
        _mockGroups.update { currentGroups ->
            currentGroups + group
        }
    }

    fun updateMockGroup(group: Group) {
        _mockGroups.update { currentGroups ->
            currentGroups.map { if (it.id == group.id) group else it }
        }
    }

    fun deleteMockGroup(groupId: String) {
        _mockGroups.update { currentGroups ->
            currentGroups.filter { it.id != groupId }
        }
    }
}

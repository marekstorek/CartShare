package com.example.cartshare.core.presentation

sealed class Screen(val route: String, val title: String) {

    object Welcome : Screen("welcome", "Welcome")

    object Login : Screen("login", "Log In")

    object SignUp : Screen("signup", "Sign Up")

    object Home : Screen("home", "Home")

    object GroupDetail : Screen("group_detail/{groupId}", "Group Detail") {
        fun createRoute(groupId: String) = "group_detail/$groupId"
    }

    object AddShoppingListItem : Screen("new_shopping_list_item/{groupId}", "New List Item") {
        fun createRoute(groupId: String) = "new_shopping_list_item/$groupId"
    }

    object CreateGroup : Screen("create_group", "Create Group")

    object GroupSettings: Screen("group_settings/{groupId}", "Group Settings") {
        fun createRoute(groupId: String) = "group_settings/$groupId"
    }
}

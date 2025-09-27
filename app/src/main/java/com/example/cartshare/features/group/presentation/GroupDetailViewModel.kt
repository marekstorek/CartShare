package com.example.cartshare.features.group.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.core.Resource
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.usecase.GetGroupByIdUseCase
import com.example.cartshare.features.group.domain.usecase.GetGroupShoppingListUseCase
import com.example.cartshare.features.group.domain.usecase.PurchaseShoppingListItemsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GroupDetailUiState(
    val showMenu: Boolean = false,
    val isInShoppingMode: Boolean = false,
    val itemsIdsMarkedAsBought: List<String> = emptyList(),
    val groupResource: Resource<Group> = Resource.Loading,
    val shoppingListResource: Resource<List<ShoppingListItem>> = Resource.Loading,
    val purchaseItemsResource: Resource<Unit>? = null,
) {
    val title: String
        get() {
            return if (isInShoppingMode) {
                "Shopping Mode"
            } else if (groupResource is Resource.Success) {
                groupResource.data.name
            } else {
                "Error"
            }
        }
    val isSuccess: Boolean
        get() {
            return groupResource is Resource.Success && shoppingListResource is Resource.Success
        }
}

class GroupDetailViewModel(
    private val getGroupByIdUseCase: GetGroupByIdUseCase,
    private val getShoppingListItemsUseCase: GetGroupShoppingListUseCase,
    private val purchaseShoppingListItemsUseCase: PurchaseShoppingListItemsUseCase,
    private val groupId: String,
) : ViewModel() {
    private val _uiState = MutableStateFlow(GroupDetailUiState())
    val uiState: StateFlow<GroupDetailUiState> = _uiState

    init {
        observeGroup()
        observeShoppingList()
    }

    fun onItemClickedInShoppingMode(item: ShoppingListItem) {
        val wasChecked = _uiState.value.itemsIdsMarkedAsBought.contains(item.id)
        if (wasChecked) {
            _uiState.update { it.copy(itemsIdsMarkedAsBought = it.itemsIdsMarkedAsBought - item.id) }
        } else {
            _uiState.update { it.copy(itemsIdsMarkedAsBought = it.itemsIdsMarkedAsBought + item.id) }
        }
    }

    fun onFinishShoppingClicked() {
        _uiState.update { it.copy(purchaseItemsResource = Resource.Loading) }
        viewModelScope.launch {
            val resource = purchaseShoppingListItemsUseCase(groupId, _uiState.value.itemsIdsMarkedAsBought)
            _uiState.update { it.copy(purchaseItemsResource = resource) }
            if (resource is Resource.Success) {
                _uiState.update { it.copy(isInShoppingMode = false) }
            }
        }
    }

    fun onStartShoppingClicked() {
        _uiState.update { it.copy(isInShoppingMode = true) }
    }

    private fun observeGroup() {
        getGroupByIdUseCase(groupId)
            .catch { e ->
                _uiState.update { it.copy(groupResource = Resource.Error(e.message ?: "Failed to load group")) }
            }
            .onEach { groupData ->
                val resource =
                    if (groupData == null) {
                        Resource.Error("Group not found")
                    } else {
                        Resource.Success(groupData)
                    }

                _uiState.update {
                    it.copy(groupResource = resource)
                }
            }
            .launchIn(viewModelScope)
    }

    private fun observeShoppingList() {
        getShoppingListItemsUseCase(groupId)
            .catch { e ->
                _uiState.update { it.copy(shoppingListResource = Resource.Error(e.message ?: "Failed to load shopping list")) }
            }
            .onEach { shoppingListItems ->
                val resource = Resource.Success(shoppingListItems)
                _uiState.update { it.copy(shoppingListResource = resource) }
            }
            .launchIn(viewModelScope)
    }
}

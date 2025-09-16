package com.example.cartshare.features.group.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
    val group: Group? = null,
    val shoppingListItems: List<ShoppingListItem> = emptyList(),
    val showMenu: Boolean = false,
    val isInShoppingMode: Boolean = false,
    val itemsIdsMarkedAsBought: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
)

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
        _uiState.update { it.copy(isInShoppingMode = false) }
        viewModelScope.launch {
            try {
                Log.d("GroupDetailViewModel", "Purchasing items: ${_uiState.value.itemsIdsMarkedAsBought}")
                purchaseShoppingListItemsUseCase(groupId, _uiState.value.itemsIdsMarkedAsBought)
            } catch (e: Exception) {
                Log.e("GroupDetailViewModel", "Failed to purchase items", e)
            }
        }
        // TODO save changes via use case
    }

    fun onStartShoppingClicked() {
        _uiState.update { it.copy(isInShoppingMode = true) }
    }

    private fun observeGroup() {
        getGroupByIdUseCase(groupId)
            .catch { e ->
                _uiState.update { it.copy(error = e.message ?: "Failed to load group", isLoading = false) }
            }
            .onEach { groupData ->
                _uiState.update {
                    it.copy(
                        group = groupData,
                        isLoading = false,
                        error = if (groupData == null && !it.isLoading) "Group not found" else null,
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    private fun observeShoppingList() {
        getShoppingListItemsUseCase(groupId)
            .catch { e ->
                _uiState.update { it.copy(error = e.message ?: "Failed to load shopping list", isLoading = false) }
            }
            .onEach { shoppingListItems ->
                _uiState.update {
                    it.copy(
                        shoppingListItems = shoppingListItems,
                        isLoading = false,
                        // TODO this doesn't make sense. Once either group or its items are loaded,
                        // isLoading is set to false. Each of these two should have its own loading
                        // state
                        error = if (shoppingListItems.isEmpty() && !it.isLoading) "Shopping list is empty" else null,
                    )
                }
            }
            .launchIn(viewModelScope)
    }
}

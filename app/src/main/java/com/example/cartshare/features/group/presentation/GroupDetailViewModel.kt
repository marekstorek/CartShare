package com.example.cartshare.features.group.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.usecase.GetGroupByIdUseCase
import com.example.cartshare.features.group.domain.usecase.GetGroupShoppingListUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class GroupDetailUiState(
    val group: Group? = null,
    val shoppingListItems: List<ShoppingListItem> = emptyList(),
    val showMenu: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
)

class GroupDetailViewModel(
    private val getGroupByIdUseCase: GetGroupByIdUseCase,
    private val getShoppingListItemsUseCase: GetGroupShoppingListUseCase,
    private val groupId: String,
) : ViewModel() {
    private val groupFlow: Flow<Group?> =
        getGroupByIdUseCase(groupId)
            .catch {
                emit(null)
            }
    private val shoppingListItemsFlow: Flow<List<ShoppingListItem>> =
        getShoppingListItemsUseCase(groupId)
            .catch {
                emit(emptyList())
            }

    val uiState: StateFlow<GroupDetailUiState> =
        combine(groupFlow, shoppingListItemsFlow) { group, items ->
            GroupDetailUiState(
                group = group,
                shoppingListItems = items,
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = GroupDetailUiState(isLoading = true),
        )
}

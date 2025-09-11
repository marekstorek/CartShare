package com.example.cartshare.features.group.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.usecase.GetGroupsForCurrentUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class HomeUiState(
    val groups: List<Group> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
)

class HomeViewModel(private val getGroupsForCurrentUserUseCase: GetGroupsForCurrentUserUseCase) : ViewModel() {

    val uiState: StateFlow<HomeUiState> =
        getGroupsForCurrentUserUseCase()
            .map { groups ->
                HomeUiState(groups = groups, isLoading = false)
            }
            .catch { e ->
                emit(HomeUiState(error = e.message, isLoading = false))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = HomeUiState(isLoading = true),
            )
}

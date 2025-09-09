package com.example.cartshare.features.group.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.usecase.GetGroupsForCurrentUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val groups: List<Group> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
)

class HomeViewModel(private val getGroupsForCurrentUserUseCase: GetGroupsForCurrentUserUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        fetchGroups()
    }

    private fun fetchGroups() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val groups = getGroupsForCurrentUserUseCase()
                _uiState.update { it.copy(groups = groups, isLoading = false, isSuccess = true, error = null) }
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message, isLoading = false, isSuccess = false) }
            }
        }
    }
}

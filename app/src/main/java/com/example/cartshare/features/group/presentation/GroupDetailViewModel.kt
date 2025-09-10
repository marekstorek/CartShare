package com.example.cartshare.features.group.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.usecase.GetGroupByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GroupDetailUiState(
    val group: Group? = null,
    val showMenu: Boolean = false,
    val showMembersDialog: Boolean = false,
    val showInviteDialog: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
)

class GroupDetailViewModel(private val getGroupByIdUseCase: GetGroupByIdUseCase, private val groupId: String) : ViewModel() {
    private val _uiState = MutableStateFlow(GroupDetailUiState())
    val uiState: StateFlow<GroupDetailUiState> = _uiState

    init {
        getGroupById(groupId)
    }

    fun onMenuClick() {
        _uiState.update { it.copy(showMenu = true) }
    }

    fun dismissMenu() {
        _uiState.update { it.copy(showMenu = false) }
    }

    fun showMembersDialog() {
        _uiState.update { it.copy(showMembersDialog = true) }
    }

    fun dismissMembersDialog() {
        _uiState.update { it.copy(showMembersDialog = false) }
    }

    fun showInviteDialog() {
        _uiState.update { it.copy(showInviteDialog = true) }
    }

    fun dismissInviteDialog() {
        _uiState.update { it.copy(showInviteDialog = false) }
    }

    private fun getGroupById(groupId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val group = getGroupByIdUseCase(groupId)
                _uiState.update { it.copy(group = group, isLoading = false, isSuccess = true) }
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message, isLoading = false, isSuccess = false) }
            }
        }
    }
}

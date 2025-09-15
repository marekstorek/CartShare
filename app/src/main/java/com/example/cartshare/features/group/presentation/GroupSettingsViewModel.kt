package com.example.cartshare.features.group.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.usecase.GetGroupByIdUseCase
import com.example.cartshare.features.group.domain.usecase.InviteUserToGroupUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GroupSettingsUiState(
    val group: Group? = null,
    val showInviteUserDialog: Boolean = false,
    val inviteUserEmail: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
)

class GroupSettingsViewModel(
    private val getGroupByIdUseCase: GetGroupByIdUseCase,
    private val inviteUserToGroupUseCase: InviteUserToGroupUseCase,
    private val groupId: String,
) : ViewModel() {
    private val _uiState = MutableStateFlow(GroupSettingsUiState())
    val uiState: StateFlow<GroupSettingsUiState> = _uiState

    init {
        getGroupById(groupId)
    }

    fun onShowInviteUserDialog() {
        _uiState.update { it.copy(showInviteUserDialog = true) }
    }

    fun onDismissInviteUserDialog() {
        _uiState.update { it.copy(showInviteUserDialog = false) }
    }

    fun onInviteUserEmailChange(email: String) {
        _uiState.update { it.copy(inviteUserEmail = email) }
    }

    fun onInviteUserClick() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                inviteUserToGroupUseCase(groupId, _uiState.value.inviteUserEmail)
                _uiState.update { it.copy(isSuccess = true, isLoading = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }

    private fun getGroupById(groupId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val group = getGroupByIdUseCase(groupId).first() ?: throw Exception("Group not found")
                _uiState.update { it.copy(group = group, isLoading = false, isSuccess = true) }
                Log.d("GroupSettingsViewModel", "Group loaded: ${group.name}")
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message, isLoading = false) }
                Log.e("GroupSettingsViewModel", "Error loading group: ${e.message}")
            }
        }
    }
}

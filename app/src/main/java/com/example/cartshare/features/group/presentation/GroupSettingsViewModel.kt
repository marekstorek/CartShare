package com.example.cartshare.features.group.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.core.Resource
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.usecase.GetGroupByIdUseCase
import com.example.cartshare.features.group.domain.usecase.InviteUserToGroupUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GroupSettingsUiState(
    val showInviteUserDialog: Boolean = false,
    val inviteUserEmail: String = "",
    val groupResource: Resource<Group> = Resource.Loading,
    val inviteUserResource: Resource<Unit>? = null,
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
        _uiState.update { it.copy(showInviteUserDialog = false, inviteUserEmail = "", inviteUserResource = null) }
    }

    fun onInviteUserEmailChange(email: String) {
        _uiState.update { it.copy(inviteUserEmail = email) }
    }

    fun onInviteUserClick() {
        viewModelScope.launch {
            _uiState.update { it.copy(inviteUserResource = Resource.Loading) }
            val result = inviteUserToGroupUseCase(groupId, _uiState.value.inviteUserEmail)
            _uiState.update { it.copy(inviteUserResource = result) }
            if (result is Resource.Success) {
                _uiState.update { it.copy(showInviteUserDialog = false) }
            }
        }
    }

    private fun getGroupById(groupId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy( groupResource = Resource.Loading ) }
            try {
                val group = getGroupByIdUseCase(groupId).first() ?: throw Exception("Group not found")
                _uiState.update { it.copy(groupResource = Resource.Success(group)) }
            } catch (e: Exception) {
                _uiState.update { it.copy(groupResource = Resource.Error(e.message ?: "Error loading group")) }
            }
        }
    }
}

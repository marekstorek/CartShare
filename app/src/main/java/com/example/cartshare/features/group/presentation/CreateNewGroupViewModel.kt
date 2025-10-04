package com.example.cartshare.features.group.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.core.Resource
import com.example.cartshare.features.auth.domain.usecase.GetCurrentUserUseCase
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.usecase.CreateGroupUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CreateNewGroupUiState(
    val groupName: String = "",
    val createGroupResource: Resource<Group>? = null,
)

class CreateNewGroupViewModel(
    private val createGroupUseCase: CreateGroupUseCase,
    private val currentUserUseCase: GetCurrentUserUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(CreateNewGroupUiState())
    val uiState: StateFlow<CreateNewGroupUiState> = _uiState

    fun onGroupNameChange(name: String) {
        _uiState.update { it.copy(groupName = name) }
    }

    fun createGroup() {
        _uiState.update { it.copy() }
        viewModelScope.launch {
            _uiState.update { it.copy(createGroupResource = Resource.Loading) }
            try {
                val owner = currentUserUseCase() ?: throw Exception("User not found")
                _uiState.update {
                    it.copy(
                        createGroupResource = createGroupUseCase(name = _uiState.value.groupName, ownerId = owner.id),
                    )
                }
                Log.d("CreateNewGroupViewModel", "Group created successfully")
            } catch (e: Exception) {
                _uiState.update { it.copy(createGroupResource = Resource.Error(e.message ?: "An unexpected error occurred")) }
                Log.e("CreateNewGroupViewModel", "Error creating group", e)
            }
        }
    }
}

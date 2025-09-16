package com.example.cartshare.features.group.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.core.Resource
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.usecase.GetGroupsForCurrentUserUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val groupsResource: Resource<List<Group>> = Resource.Loading,
)

class HomeViewModel(private val getGroupsForCurrentUserUseCase: GetGroupsForCurrentUserUseCase) : ViewModel() {
    val uiState: StateFlow<HomeUiState> =
        getGroupsForCurrentUserUseCase()
            .map { groups ->
                HomeUiState(groupsResource = Resource.Success(groups))
            }
            .onStart {
                emit(HomeUiState(groupsResource = Resource.Loading))
            }
            .catch { e ->
                emit(HomeUiState(groupsResource = Resource.Error(e.message ?: "An unexpected error occurred")))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = HomeUiState(groupsResource = Resource.Loading),
            )
}

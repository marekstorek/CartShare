package com.example.cartshare.features.group.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.core.Result
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.usecase.GetGroupsForCurrentUserUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val groupsResult: Result<List<Group>> = Result.Loading,
)

class HomeViewModel(private val getGroupsForCurrentUserUseCase: GetGroupsForCurrentUserUseCase) : ViewModel() {
    val uiState: StateFlow<HomeUiState> =
        getGroupsForCurrentUserUseCase()
            .map { groups ->
                HomeUiState(groupsResult = Result.Success(groups))
            }
            .onStart {
                emit(HomeUiState(groupsResult = Result.Loading))
            }
            .catch { e ->
                emit(HomeUiState(groupsResult = Result.Error(e.message ?: "An unexpected error occurred")))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = HomeUiState(groupsResult = Result.Loading),
            )
}

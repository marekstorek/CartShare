package com.example.cartshare.features.group.di

import com.example.cartshare.features.group.data.repository.FakeGroupRepositoryImpl
import com.example.cartshare.features.group.domain.repository.GroupRepository
import com.example.cartshare.features.group.domain.usecase.AddShoppingListItemUseCase
import com.example.cartshare.features.group.domain.usecase.AddUserToGroupUseCase
import com.example.cartshare.features.group.domain.usecase.CreateGroupUseCase
import com.example.cartshare.features.group.domain.usecase.DeleteGroupUseCase
import com.example.cartshare.features.group.domain.usecase.GetAllGroupsUseCase
import com.example.cartshare.features.group.domain.usecase.GetGroupByIdUseCase
import com.example.cartshare.features.group.domain.usecase.GetGroupShoppingListUseCase
import com.example.cartshare.features.group.domain.usecase.GetGroupsForCurrentUserUseCase
import com.example.cartshare.features.group.domain.usecase.InviteUserToGroupUseCase
import com.example.cartshare.features.group.domain.usecase.PurchaseShoppingListItemsUseCase
import com.example.cartshare.features.group.domain.usecase.RemoveShoppingListItemUseCase
import com.example.cartshare.features.group.domain.usecase.RemoveUserFromGroupUseCase
import com.example.cartshare.features.group.presentation.AddShoppingListItemViewModel
import com.example.cartshare.features.group.presentation.CreateNewGroupViewModel
import com.example.cartshare.features.group.presentation.GroupDetailViewModel
import com.example.cartshare.features.group.presentation.GroupSettingsViewModel
import com.example.cartshare.features.group.presentation.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val groupModule =
    module {
        single<GroupRepository> {
            // GroupRepositoryImpl(get(), get(), get(), get())
            FakeGroupRepositoryImpl()
        }
        factory { AddShoppingListItemUseCase(get()) }
        factory { AddUserToGroupUseCase(get()) }
        factory { CreateGroupUseCase(get()) }
        factory { DeleteGroupUseCase(get()) }
        factory { GetAllGroupsUseCase(get()) }
        factory { GetGroupByIdUseCase(get()) }
        factory { GetGroupsForCurrentUserUseCase(get()) }
        factory { GetGroupShoppingListUseCase(get()) }
        factory { InviteUserToGroupUseCase(get()) }
        factory { PurchaseShoppingListItemsUseCase(get()) }
        factory { RemoveShoppingListItemUseCase(get()) }
        factory { RemoveUserFromGroupUseCase(get()) }

        viewModel {
            HomeViewModel(get())
        }
        viewModel {
            AddShoppingListItemViewModel(get(), get(), get(), get())
        }
        viewModel { (groupId: String) ->
            GroupDetailViewModel(get(), get(), get(), groupId = groupId)
        }
        viewModel {
            CreateNewGroupViewModel(get(), get())
        }
        viewModel { (groupId: String) ->
            GroupSettingsViewModel(get(), get(), groupId = groupId)
        }
    }

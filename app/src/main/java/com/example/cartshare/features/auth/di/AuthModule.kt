package com.example.cartshare.features.auth.di

import com.example.cartshare.features.auth.data.repository.FakeUserRepositoryImpl
import com.example.cartshare.features.auth.domain.repository.UserRepository
import com.example.cartshare.features.auth.domain.usecase.GetAllUsersUseCase
import com.example.cartshare.features.auth.domain.usecase.GetCurrentUserUseCase
import com.example.cartshare.features.auth.domain.usecase.GetUserUseCase
import com.example.cartshare.features.auth.domain.usecase.SignInUserUseCase
import com.example.cartshare.features.auth.domain.usecase.SignUpUserUseCase
import com.example.cartshare.features.auth.domain.usecase.UpdateUserUseCase
import com.example.cartshare.features.auth.presentation.viewmodel.SignInViewModel
import com.example.cartshare.features.auth.presentation.viewmodel.SignUpViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val authModule =
    module {
        single<UserRepository> {
            // UserRepositoryImpl(get())
            FakeUserRepositoryImpl()
        }
        factory {
            GetAllUsersUseCase(get())
        }
        factory {
            GetUserUseCase(get())
        }
        factory {
            SignUpUserUseCase(get())
        }
        factory {
            SignInUserUseCase(get())
        }
        factory {
            UpdateUserUseCase(get())
        }
        factory {
            GetCurrentUserUseCase(get())
        }
        viewModel {
            SignInViewModel(get())
        }
        viewModel {
            SignUpViewModel(get())
        }
    }

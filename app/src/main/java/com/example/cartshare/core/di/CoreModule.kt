package com.example.cartshare.core.di

import com.example.cartshare.core.data.firebase.FirebaseService
import com.example.cartshare.core.data.repository.FakeUserRepositoryImpl
import com.example.cartshare.core.domain.repository.UserRepository
import com.example.cartshare.core.domain.usecase.GetAllUsersUseCase
import com.example.cartshare.core.domain.usecase.GetCurrentUserUseCase
import com.example.cartshare.core.domain.usecase.GetUserUseCase
import com.example.cartshare.core.domain.usecase.SignInUserUseCase
import com.example.cartshare.core.domain.usecase.SignUpUserUseCase
import com.example.cartshare.core.domain.usecase.UpdateUserUseCase
import com.example.cartshare.core.presentation.auth.SignInViewModel
import com.example.cartshare.core.presentation.auth.SignUpViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val coreModule =
    module {
        single {
            FirebaseService(FirebaseFirestore.getInstance(), auth = FirebaseAuth.getInstance())
        }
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

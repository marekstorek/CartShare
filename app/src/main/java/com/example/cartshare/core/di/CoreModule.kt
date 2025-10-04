package com.example.cartshare.core.di

import com.example.cartshare.core.data.firebase.FirebaseService
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.dsl.module

val coreModule =
    module {
        single {
            FirebaseService(FirebaseFirestore.getInstance(), auth = FirebaseAuth.getInstance())
        }
    }

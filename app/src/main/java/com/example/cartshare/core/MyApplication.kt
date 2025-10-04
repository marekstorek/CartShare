package com.example.cartshare.core

import android.app.Application
import com.example.cartshare.core.di.coreModule
import com.example.cartshare.features.auth.di.authModule
import com.example.cartshare.features.group.di.groupModule
import com.example.cartshare.features.product.di.productModule
import com.google.firebase.FirebaseApp
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
        startKoin {
            androidLogger()
            androidContext(this@MyApplication)
            modules(coreModule, authModule, productModule, groupModule)
        }
    }
}

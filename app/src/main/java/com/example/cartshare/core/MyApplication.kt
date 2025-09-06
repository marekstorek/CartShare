package com.example.cartshare.core

import android.app.Application
import com.example.cartshare.core.di.coreModule
import com.example.cartshare.features.group.di.groupModule
import com.example.cartshare.features.product.di.productModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@MyApplication)
            modules(coreModule, productModule, groupModule)
        }
    }
}

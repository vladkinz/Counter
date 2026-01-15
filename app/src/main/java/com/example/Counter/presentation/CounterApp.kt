package com.example.Counter.presentation

import android.app.Application
import com.example.Counter.di.dataModule
import com.example.Counter.di.domainModule
import com.example.Counter.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class CounterApp: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@CounterApp)
            androidLogger(Level.DEBUG)
            modules(
                dataModule,
                domainModule,
                presentationModule
            )
        }
    }
}
package com.focuspulse

import android.app.Application
import com.focuspulse.di.appModules
import com.focuspulse.di.androidModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class FocusPulseApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@FocusPulseApplication)
            modules(appModules + androidModule)
        }
    }
}

package com.focuspulse

import com.focuspulse.di.appModules
import com.focuspulse.di.iosModule
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(appModules + iosModule)
    }
}

package com.focuspulse.di

import com.focuspulse.data.local.DatabaseDriverFactory
import com.focuspulse.data.remote.GoogleAuthProvider
import org.koin.dsl.module

val iosModule = module {
    single { GoogleAuthProvider() }
    single { DatabaseDriverFactory() }
}

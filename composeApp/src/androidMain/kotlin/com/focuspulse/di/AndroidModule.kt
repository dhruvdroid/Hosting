package com.focuspulse.di

import com.focuspulse.data.local.DatabaseDriverFactory
import com.focuspulse.data.remote.GoogleAuthProvider
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidModule = module {
    single { GoogleAuthProvider() }
    single { DatabaseDriverFactory(androidContext()) }
}

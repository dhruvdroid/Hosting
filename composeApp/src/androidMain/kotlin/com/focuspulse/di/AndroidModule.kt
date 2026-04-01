package com.focuspulse.di

import com.focuspulse.data.remote.GoogleAuthProvider
import org.koin.dsl.module

val androidModule = module {
    single { GoogleAuthProvider() }
}

package com.focuspulse.di

import com.focuspulse.data.local.LocalDataSource
import com.focuspulse.data.remote.GoogleCalendarApi
import com.focuspulse.data.repository.CalendarRepository
import com.focuspulse.data.repository.CategoryRepository
import com.focuspulse.domain.categorizer.EventCategorizer
import com.focuspulse.domain.usecase.GetDailySummaryUseCase
import com.focuspulse.domain.usecase.GetWeeklySummaryUseCase
import com.focuspulse.domain.usecase.SyncCalendarUseCase
import com.focuspulse.ui.screens.auth.AuthViewModel
import com.focuspulse.ui.screens.detail.EventDetailViewModel
import com.focuspulse.ui.screens.settings.SettingsViewModel
import com.focuspulse.ui.screens.today.TodayViewModel
import com.focuspulse.ui.screens.week.WeeklySummaryViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val networkModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                    prettyPrint = false
                })
            }
            install(Logging) {
                level = LogLevel.BODY
            }
        }
    }

    singleOf(::GoogleCalendarApi)
}

val databaseModule = module {
    singleOf(::LocalDataSource)
}

val repositoryModule = module {
    singleOf(::CalendarRepository)
    singleOf(::CategoryRepository)
}

val domainModule = module {
    singleOf(::EventCategorizer)
    factoryOf(::SyncCalendarUseCase)
    factoryOf(::GetDailySummaryUseCase)
    factoryOf(::GetWeeklySummaryUseCase)
}

val viewModelModule = module {
    factoryOf(::AuthViewModel)
    factoryOf(::TodayViewModel)
    factoryOf(::WeeklySummaryViewModel)
    factoryOf(::EventDetailViewModel)
    factoryOf(::SettingsViewModel)
}

val appModules = listOf(
    networkModule,
    databaseModule,
    repositoryModule,
    domainModule,
    viewModelModule,
)

package com.focuspulse.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.focuspulse.ui.screens.auth.AuthScreen
import com.focuspulse.ui.screens.detail.EventDetailScreen
import com.focuspulse.ui.screens.settings.SettingsScreen
import com.focuspulse.ui.screens.today.TodayScreen
import com.focuspulse.ui.screens.week.WeeklySummaryScreen

object Routes {
    const val AUTH = "auth"
    const val TODAY = "today"
    const val WEEKLY = "weekly"
    const val EVENT_DETAIL = "event_detail/{eventId}"
    const val SETTINGS = "settings"

    fun eventDetail(eventId: String) = "event_detail/$eventId"
}

@Composable
fun FocusPulseNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.AUTH
    ) {
        composable(Routes.AUTH) {
            AuthScreen(
                onAuthSuccess = {
                    navController.navigate(Routes.TODAY) {
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.TODAY) {
            TodayScreen(
                onEventClick = { eventId ->
                    navController.navigate(Routes.eventDetail(eventId))
                },
                onWeeklyClick = {
                    navController.navigate(Routes.WEEKLY)
                },
                onSettingsClick = {
                    navController.navigate(Routes.SETTINGS)
                }
            )
        }

        composable(Routes.WEEKLY) {
            WeeklySummaryScreen(
                onBackClick = { navController.popBackStack() },
                onSettingsClick = { navController.navigate(Routes.SETTINGS) }
            )
        }

        composable(Routes.EVENT_DETAIL) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId") ?: return@composable
            EventDetailScreen(
                eventId = eventId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

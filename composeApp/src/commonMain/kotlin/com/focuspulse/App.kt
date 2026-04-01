package com.focuspulse

import androidx.compose.runtime.Composable
import com.focuspulse.ui.navigation.FocusPulseNavHost
import com.focuspulse.ui.theme.FocusPulseTheme
import org.koin.compose.KoinContext

@Composable
fun App() {
    KoinContext {
        FocusPulseTheme {
            FocusPulseNavHost()
        }
    }
}

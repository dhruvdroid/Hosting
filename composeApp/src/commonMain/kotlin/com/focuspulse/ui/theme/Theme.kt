package com.focuspulse.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PrimaryLight = Color(0xFF1B6EF3)
val OnPrimaryLight = Color(0xFFFFFFFF)
val PrimaryContainerLight = Color(0xFFD6E3FF)
val SecondaryLight = Color(0xFF565E71)
val TertiaryLight = Color(0xFF6E5676)
val BackgroundLight = Color(0xFFFAF9FD)
val SurfaceLight = Color(0xFFFAF9FD)
val ErrorLight = Color(0xFFBA1A1A)

val PrimaryDark = Color(0xFFAAC7FF)
val OnPrimaryDark = Color(0xFF002F6C)
val PrimaryContainerDark = Color(0xFF00458A)
val SecondaryDark = Color(0xFFBEC6DC)
val TertiaryDark = Color(0xFFD9BDE2)
val BackgroundDark = Color(0xFF1A1B1F)
val SurfaceDark = Color(0xFF1A1B1F)
val ErrorDark = Color(0xFFFFB4AB)

// Category colors
val CategoryTechFocus = Color(0xFF4CAF50)
val CategoryProduct = Color(0xFF2196F3)
val CategoryAdHoc = Color(0xFFFF9800)
val CategoryOther = Color(0xFF9C27B0)
val CategoryUnassigned = Color(0xFF9E9E9E)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    primaryContainer = PrimaryContainerLight,
    secondary = SecondaryLight,
    tertiary = TertiaryLight,
    background = BackgroundLight,
    surface = SurfaceLight,
    error = ErrorLight,
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    secondary = SecondaryDark,
    tertiary = TertiaryDark,
    background = BackgroundDark,
    surface = SurfaceDark,
    error = ErrorDark,
)

@Composable
fun FocusPulseTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

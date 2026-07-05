package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = DarkMinimalPrimary,
    onPrimary = MinimalPrimary,
    primaryContainer = DarkMinimalAccentContainer,
    onPrimaryContainer = DarkMinimalPrimary,
    secondary = DarkMinimalTextSecondary,
    onSecondary = DarkMinimalTextPrimary,
    background = DarkMinimalBackground,
    onBackground = DarkMinimalTextPrimary,
    surface = DarkMinimalSurface,
    onSurface = DarkMinimalTextPrimary,
    outline = DarkMinimalOutline,
    surfaceVariant = DarkMinimalSurfaceVariant,
    onSurfaceVariant = DarkMinimalTextPrimary
  )

private val LightColorScheme =
  lightColorScheme(
    primary = MinimalPrimary,
    onPrimary = Color.White,
    primaryContainer = MinimalAccentContainer,
    onPrimaryContainer = MinimalPrimary,
    secondary = MinimalTextSecondary,
    onSecondary = MinimalTextPrimary,
    background = MinimalBackground,
    onBackground = MinimalTextPrimary,
    surface = MinimalSurface,
    onSurface = MinimalTextPrimary,
    outline = MinimalOutline,
    surfaceVariant = MinimalSurfaceVariant,
    onSurfaceVariant = MinimalTextSecondary
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disable dynamicColor by default to guarantee our Clean Minimalism aesthetic runs precisely
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

package ru.mks14.playlistmaker.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryColor,
    onPrimary = onPrimaryColor,
    background = BackgroundColorDark,
    onBackground = onBackgroundColorDark,
    secondary = Color.White,

    surface = BackgroundColorDark,
    onSurface = onBackgroundColorDark,
    surfaceVariant = BackgroundColorDark,
    onSurfaceVariant = onBackgroundColorDark,
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = onPrimaryColor,
    background = BackgroundColor,
    onBackground = onBackgroundColor,
    secondary = Gray,

    surface = BackgroundColor,
    onSurface = onBackgroundColor,
    surfaceVariant = BackgroundColor,
    onSurfaceVariant = onBackgroundColor,
)

data class AppColorScheme(
    val searchBackground: Color,
    val onSearch: Color
)

private val appLightColors = AppColorScheme(
    searchBackground = LightGray,
    onSearch = Gray
)

private val appDarkColors = AppColorScheme(
    searchBackground = Color.White,
    onSearch = onBackgroundColor
)

data class ApplicationSettings(
    val isDark: Boolean = false,
    val switchDarkMode: () -> Unit
)

object AppTheme {
    val colorScheme
        @Composable get() = LocalAppColorScheme.current

    val appSettings
        @Composable get() = LocalAppSettings.current
}


val LocalAppSettings = staticCompositionLocalOf<ApplicationSettings> {
    ApplicationSettings(false, {})
}

val LocalAppColorScheme = staticCompositionLocalOf<AppColorScheme> {
    appLightColors
}

@Composable
fun PlaylistTheme(
    darkTheme: Boolean,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val appColorScheme: AppColorScheme = when {
        darkTheme -> appDarkColors
        else -> appLightColors
    }


    CompositionLocalProvider(LocalAppColorScheme provides appColorScheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
package com.example.moodtracker.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat

// 1. Data class to hold custom mood colors, now with a member function
data class MoodColors(
    val happy: Color = Color(0xFF4CAF50),
    val sad: Color = Color(0xFF2196F3),
    val angry: Color = Color(0xFFF44336),
    val tired: Color = Color(0xFF607D8B),
    val excited: Color = Color(0xFFFFEB3B),
    val calm: Color = Color(0xFF00BCD4),
    val anxious: Color = Color(0xFF9C27B0),
    val default: Color = Color.Gray
) {
    fun getColor(mood: String): Color {
        return when {
            mood.contains("Happy") -> happy
            mood.contains("Sad") -> sad
            mood.contains("Angry") -> angry
            mood.contains("Tired") -> tired
            mood.contains("Excited") -> excited
            mood.contains("Calm") -> calm
            mood.contains("Anxious") -> anxious
            else -> default
        }
    }
}

// 2. CompositionLocal to provide MoodColors
private val LocalMoodColors = staticCompositionLocalOf { MoodColors() }

// 3. Custom theme object for easy access
object MoodTrackerTheme {
    val moodColors: MoodColors
        @Composable
        @ReadOnlyComposable
        get() = LocalMoodColors.current
}

// --- Standard Theme Code ---

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFD0BCFF),
    secondary = Color(0xFFCCC2DC),
    tertiary = Color(0xFFEFB8C8)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF6650a4),
    secondary = Color(0xFF625b71),
    tertiary = Color(0xFF7D5260)
)

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)

@Composable
fun MoodTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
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
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    // 4. Provide the custom colors to the composition
    CompositionLocalProvider(LocalMoodColors provides MoodColors()) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

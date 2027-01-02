package me.saiskitchen.app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Pahi's Kitchen: chili orange on warm cream, leaf green hero, maroon accents, thick ink outlines. */
object Brand {
    val primary = Color(0xFFFF5A1F)     // chili
    val secondary = Color(0xFF8E1B3D)   // maroon
    val success = Color(0xFF178A4A)     // leaf green
    val info = Color(0xFF3B6FE0)
    val error = Color(0xFFD92D20)
    val yellow = Color(0xFFFFC72C)      // haldi
    val green = Color(0xFF178A4A)
    val ink = Color(0xFF1C1410)
    val cream = Color(0xFFFFF1D6)
}

private val Light = lightColorScheme(
    primary = Brand.primary, onPrimary = Brand.ink, secondary = Brand.secondary,
    background = Brand.cream, surface = Color(0xFFFFFBF2), onSurface = Brand.ink, onBackground = Brand.ink,
    surfaceVariant = Color(0xFFFFE3A3), onSurfaceVariant = Color(0xFF5E5246), outlineVariant = Color(0xFFE6D6B8),
    primaryContainer = Color(0xFFFFC72C), onPrimaryContainer = Brand.ink, secondaryContainer = Color(0xFFFFC72C), onSecondaryContainer = Brand.ink,
    error = Brand.error,
)
private val Dark = darkColorScheme(
    primary = Color(0xFFFF6A33), onPrimary = Brand.ink, secondary = Color(0xFFFF8FA9),
    background = Color(0xFF15110E), surface = Color(0xFF211B16), onSurface = Brand.cream, onBackground = Brand.cream,
    surfaceVariant = Color(0xFF332A22), onSurfaceVariant = Color(0xFFC9BBA6), outlineVariant = Color(0xFF4A3F35),
    primaryContainer = Color(0xFFFFC72C), onPrimaryContainer = Brand.ink, secondaryContainer = Color(0xFFFFC72C), onSecondaryContainer = Brand.ink,
    error = Color(0xFFFF6B5E),
)

private val Shapes = Shapes(
    extraSmall = RoundedCornerShape(12.dp), small = RoundedCornerShape(16.dp), medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp), extraLarge = RoundedCornerShape(32.dp),
)

private val Type = Typography(
    headlineLarge = TextStyle(fontWeight = FontWeight.Black, fontSize = 34.sp, letterSpacing = (-1).sp),
    headlineMedium = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 28.sp, letterSpacing = (-0.5).sp),
    titleLarge = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 22.sp, letterSpacing = (-0.3).sp),
    titleMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 16.sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.Medium, fontSize = 16.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 14.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 12.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 11.sp),
)

@Composable
fun SaiTheme(mode: ThemeMode, content: @Composable () -> Unit) {
    val dark = when (mode) { ThemeMode.Light -> false; ThemeMode.Dark -> true; ThemeMode.Auto -> isSystemInDarkTheme() }
    MaterialTheme(colorScheme = if (dark) Dark else Light, shapes = Shapes, typography = Type, content = content)
}

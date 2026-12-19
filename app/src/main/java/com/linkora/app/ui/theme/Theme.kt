package com.linkora.app.ui.theme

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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// iOS-inspired palette
object LinkoraColors {
    val Blue = Color(0xFF007AFF)
    val BlueDark = Color(0xFF0A84FF)
    val Green = Color(0xFF34C759)
    val Red = Color(0xFFFF3B30)

    val BackgroundLight = Color(0xFFF2F2F7)
    val CardLight = Color(0xFFFFFFFF)
    val LabelLight = Color(0xFF000000)
    val SecondaryLabelLight = Color(0xFF8E8E93)
    val SeparatorLight = Color(0xFFD1D1D6)

    val BackgroundDark = Color(0xFF000000)
    val CardDark = Color(0xFF1C1C1E)
    val LabelDark = Color(0xFFFFFFFF)
    val SecondaryLabelDark = Color(0xFF8E8E93)
    val SeparatorDark = Color(0xFF38383A)
}

private val LightScheme = lightColorScheme(
    primary = LinkoraColors.Blue,
    background = LinkoraColors.BackgroundLight,
    surface = LinkoraColors.CardLight,
    onBackground = LinkoraColors.LabelLight,
    onSurface = LinkoraColors.LabelLight,
    onSurfaceVariant = LinkoraColors.SecondaryLabelLight,
    outlineVariant = LinkoraColors.SeparatorLight,
)

private val DarkScheme = darkColorScheme(
    primary = LinkoraColors.BlueDark,
    background = LinkoraColors.BackgroundDark,
    surface = LinkoraColors.CardDark,
    onBackground = LinkoraColors.LabelDark,
    onSurface = LinkoraColors.LabelDark,
    onSurfaceVariant = LinkoraColors.SecondaryLabelDark,
    outlineVariant = LinkoraColors.SeparatorDark,
)

private val font = FontFamily.SansSerif

private val LinkoraTypography = Typography(
    displayLarge = TextStyle(fontFamily = font, fontWeight = FontWeight.Bold, fontSize = 34.sp, lineHeight = 41.sp),
    titleLarge = TextStyle(fontFamily = font, fontWeight = FontWeight.SemiBold, fontSize = 20.sp),
    titleMedium = TextStyle(fontFamily = font, fontWeight = FontWeight.SemiBold, fontSize = 17.sp),
    bodyLarge = TextStyle(fontFamily = font, fontWeight = FontWeight.Normal, fontSize = 17.sp, lineHeight = 22.sp),
    bodyMedium = TextStyle(fontFamily = font, fontWeight = FontWeight.Normal, fontSize = 15.sp),
    labelSmall = TextStyle(fontFamily = font, fontWeight = FontWeight.Normal, fontSize = 13.sp),
)

private val LinkoraShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
)

@Composable
fun LinkoraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkScheme else LightScheme,
        typography = LinkoraTypography,
        shapes = LinkoraShapes,
        content = content,
    )
}

package com.example.expensetracker.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * نفس بالِت الألوان اللي في values/colors.xml، بس بشكل متاح للـ Compose.
 */
object AppColors {
    val NavyDeep = Color(0xFF1E1B4B)

    val Indigo500 = Color(0xFF6366F1)
    val Indigo600 = Color(0xFF4F46E5)
    val IndigoCardStart = Color(0xFF6558F5)
    val IndigoCardEnd = Color(0xFF4F46E5)
    val IndigoSoft = Color(0xFFEEF0FE)
    val PurpleButton = Color(0xFF7C6BF5)

    val Slate900 = Color(0xFF0F172A)
    val Slate700 = Color(0xFF334155)
    val Slate500 = Color(0xFF64748B)
    val Slate400 = Color(0xFF94A3B8)
    val Slate300 = Color(0xFFCBD5E1)

    val BgScreen = Color(0xFFF7F8FC)
    val CardStroke = Color(0xFFEEF1F6)

    val Red500 = Color(0xFFEF4444)
    val Red600 = Color(0xFFDC2626)
    val Red200 = Color(0xFFFECACA)
    val Red100 = Color(0xFFFEE2E2)
    val Green500 = Color(0xFF22C55E)

    val TextOnCard = Color(0xFFDDDBFF)
}

private val LightColors = lightColorScheme(
    primary = AppColors.Indigo500,
    onPrimary = Color.White,
    primaryContainer = AppColors.IndigoSoft,
    onPrimaryContainer = AppColors.Indigo600,
    secondary = AppColors.PurpleButton,
    onSecondary = Color.White,
    background = AppColors.BgScreen,
    onBackground = AppColors.Slate900,
    surface = Color.White,
    onSurface = AppColors.Slate900,
    error = AppColors.Red500,
    onError = Color.White,
    outline = AppColors.Slate300
)

/**
 * الثيم الوحيد للتطبيق: Light دايمًا، لأن شاشة الدخول مكتوبة بألوان ثابتة.
 */
@Composable
fun ExpenseTrackerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        content = content
    )
}

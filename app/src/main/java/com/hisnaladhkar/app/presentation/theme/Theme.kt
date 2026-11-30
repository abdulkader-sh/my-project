package com.hisnaladhkar.app.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.isSystemInDarkTheme

private val LightColors = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = IvorySurface,
    primaryContainer = EmeraldPrimaryContainer,
    onPrimaryContainer = EmeraldPrimary,
    secondary = GoldSecondary,
    onSecondary = WarmOnBackground,
    secondaryContainer = GoldSecondaryContainer,
    onSecondaryContainer = WarmOnBackground,
    background = IvoryBackground,
    surface = IvorySurface,
    onBackground = WarmOnBackground,
    onSurface = WarmOnBackground,
    error = ErrorColor
)

private val DarkColors = darkColorScheme(
    primary = GoldDarkPrimary,
    onPrimary = NavyDarkBackground,
    primaryContainer = NavyDarkSurface,
    onPrimaryContainer = GoldDarkPrimary,
    secondary = EmeraldDarkSecondary,
    onSecondary = NavyDarkBackground,
    secondaryContainer = NavyDarkSurface,
    onSecondaryContainer = IvoryOnDarkBackground,
    background = NavyDarkBackground,
    surface = NavyDarkSurface,
    onBackground = IvoryOnDarkBackground,
    onSurface = IvoryOnDarkBackground,
    error = ErrorColor
)

/**
 * الهوية "زمردي + ذهبي + عاجي" الإسلامية. لا تُستخدم الألوان الديناميكية لكل جهاز
 * (Material You) عمداً، للحفاظ على هوية بصرية موحّدة بغضّ النظر عن خلفية هاتف المستخدم.
 */
@Composable
fun HisnAlAdhkarTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}

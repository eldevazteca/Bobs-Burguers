package com.eldevazteca.bobsburguers.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val BobsBurguersColorScheme = lightColorScheme(
    primary = YellowMain,
    onPrimary = DarkBrown,
    primaryContainer = MustardBrown,
    onPrimaryContainer = CreamLight,
    secondary = RedMain,
    onSecondary = CreamLight,
    secondaryContainer = WarmPink,
    onSecondaryContainer = DarkBrown,
    tertiary = SoftBlue,
    onTertiary = CreamLight,
    background = CreamLight,
    onBackground = DarkBrown,
    surface = CreamLight,
    onSurface = DarkBrown,
    surfaceVariant = MustardBrown,
    onSurfaceVariant = DarkGray,
    error = RedMain,
    onError = CreamLight
)

@Composable
fun BobsBurguersTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BobsBurguersColorScheme,
        typography = Typography,
        content = content
    )
}
